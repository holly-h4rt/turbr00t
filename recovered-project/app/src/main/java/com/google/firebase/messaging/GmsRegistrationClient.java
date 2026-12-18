package com.google.firebase.messaging;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.cloudmessaging.CloudMessaging;
import com.google.android.gms.cloudmessaging.CloudMessagingClient;
import com.google.android.gms.cloudmessaging.RegisterRequest;
import com.google.android.gms.cloudmessaging.UnregisterRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GmsRegistrationClient {
    private static final String FCM_SDK_VERSION_PREFIX = "fcm-";
    private static final int GMS_VERSION_Y2026W12 = 261200000;
    static final String MANIFEST_METADATA_FIREBASE_MESSAGING_INSTALLATION_ID_ENABLED = "firebase_messaging_installation_id_enabled";
    private final FirebaseApp app;
    private final CloudMessagingClient client;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final GmsRpc gmsRpc;
    private final Metadata metadata;

    public GmsRegistrationClient(Context context, FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, GmsRpc gmsRpc, Metadata metadata) {
        this(firebaseApp, firebaseInstallationsApi, gmsRpc, CloudMessaging.getClient(context), metadata);
    }

    public GmsRegistrationClient(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, GmsRpc gmsRpc, CloudMessagingClient cloudMessagingClient, Metadata metadata) {
        this.client = cloudMessagingClient;
        this.app = firebaseApp;
        this.firebaseInstallations = firebaseInstallationsApi;
        this.gmsRpc = gmsRpc;
        this.metadata = metadata;
    }

    private Task<Pair<String, String>> fetchFidCredentials(ExecutorService executorService) {
        return this.firebaseInstallations.getToken(false).continueWithTask(executorService, new i(this, executorService, 0));
    }

    private Exception getOrCreateException(Task<?> task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    private boolean haveV1RegistrationSupport() {
        return this.metadata.getGmsVersionCode() >= GMS_VERSION_Y2026W12;
    }

    private static boolean isFidAlreadyUsedException(Exception exc) {
        return (exc == null || TextUtils.isEmpty(exc.getMessage()) || !exc.getMessage().contains("FID_ALREADY_USED:")) ? false : true;
    }

    public /* synthetic */ Task lambda$fetchFidCredentials$0(String str, Task task) {
        return !task.isSuccessful() ? Tasks.forException(getOrCreateException(task)) : Tasks.forResult(new Pair((String) task.getResult(), str));
    }

    public /* synthetic */ Task lambda$fetchFidCredentials$1(ExecutorService executorService, Task task) {
        if (!task.isSuccessful()) {
            return Tasks.forException(getOrCreateException(task));
        }
        return this.firebaseInstallations.getId().continueWithTask(executorService, new h(((InstallationTokenResult) task.getResult()).getToken(), 0, this));
    }

    public /* synthetic */ Task lambda$register$2(Task task) {
        if (task.isSuccessful() || !isFidAlreadyUsedException(task.getException())) {
            return task;
        }
        this.firebaseInstallations.clearFidCache();
        return registerInternal();
    }

    public static /* synthetic */ String lambda$registerInternal$3(String str, Task task) {
        if (!task.isSuccessful()) {
            throw new ExecutionException(task.getException());
        }
        String str2 = (String) task.getResult();
        if (TextUtils.isEmpty(str2) || !str2.endsWith(str)) {
            throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
        }
        return str;
    }

    public /* synthetic */ Task lambda$registerInternal$4(ExecutorService executorService, Task task) {
        if (!task.isSuccessful()) {
            return Tasks.forException(getOrCreateException(task));
        }
        String str = (String) ((Pair) task.getResult()).first;
        return registerOverV1(str, (String) ((Pair) task.getResult()).second).continueWith(executorService, new b(str, 2));
    }

    public /* synthetic */ Task lambda$unregisterOverV1$5(Task task) {
        if (!task.isSuccessful()) {
            return Tasks.forException(getOrCreateException(task));
        }
        String str = (String) ((Pair) task.getResult()).first;
        String str2 = (String) ((Pair) task.getResult()).second;
        return this.client.unregister(new UnregisterRequest(Metadata.getDefaultSenderId(this.app), this.app.getOptions().getApiKey(), str, str2));
    }

    private Task<String> registerInternal() {
        boolean isV1RegistrationEnabled = isV1RegistrationEnabled();
        if (!isV1RegistrationEnabled || !haveV1RegistrationSupport()) {
            return this.gmsRpc.getToken(isV1RegistrationEnabled);
        }
        ExecutorService newNetworkIOExecutor = FcmExecutors.newNetworkIOExecutor();
        return fetchFidCredentials(newNetworkIOExecutor).continueWithTask(newNetworkIOExecutor, new i(this, newNetworkIOExecutor, 1));
    }

    private Task<String> registerOverV1(String str, String str2) {
        String apiKey = this.app.getOptions().getApiKey();
        return this.client.register(new RegisterRequest(Metadata.getDefaultSenderId(this.app), this.app.getOptions().getApplicationId(), apiKey, str, str2, "fcm-26.0.0"));
    }

    private Task<Void> unregisterOverV1() {
        ExecutorService newNetworkIOExecutor = FcmExecutors.newNetworkIOExecutor();
        return fetchFidCredentials(newNetworkIOExecutor).continueWithTask(newNetworkIOExecutor, new g(this, 0));
    }

    public boolean isV1RegistrationEnabled() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context applicationContext = this.app.getApplicationContext();
        try {
            PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager != null && (bundle = (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)).metaData) != null && bundle.containsKey(MANIFEST_METADATA_FIREBASE_MESSAGING_INSTALLATION_ID_ENABLED)) {
                return applicationInfo.metaData.getBoolean(MANIFEST_METADATA_FIREBASE_MESSAGING_INSTALLATION_ID_ENABLED);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public Task<String> register() {
        return registerInternal().continueWithTask(FcmExecutors.newTaskExecutor(), new g(this, 1));
    }

    public Task<?> unregister() {
        boolean isV1RegistrationEnabled = isV1RegistrationEnabled();
        return (isV1RegistrationEnabled && haveV1RegistrationSupport()) ? unregisterOverV1() : this.gmsRpc.deleteToken(isV1RegistrationEnabled);
    }
}
