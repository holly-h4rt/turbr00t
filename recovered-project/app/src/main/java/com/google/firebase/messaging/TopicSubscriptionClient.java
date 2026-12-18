package com.google.firebase.messaging;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import i.ab2;
import i.vk0;
import i.zw1;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class TopicSubscriptionClient {
    static final String ERROR_INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";
    static final String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    private static final long RPC_TIMEOUT_SEC = 30;
    private static HttpConnectionFactory connectionFactory = new ab2(11);
    private final FirebaseApp firebaseApp;
    private final FirebaseInstallationsApi firebaseInstallationsApi;
    private final FirebaseMessaging firebaseMessaging;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public interface HttpConnectionFactory {
        HttpURLConnection createConnection(URL url);
    }

    public TopicSubscriptionClient(FirebaseApp firebaseApp, FirebaseMessaging firebaseMessaging, FirebaseInstallationsApi firebaseInstallationsApi) {
        this.firebaseInstallationsApi = firebaseInstallationsApi;
        this.firebaseApp = firebaseApp;
        this.firebaseMessaging = firebaseMessaging;
    }

    private static <T> T awaitTask(Task<T> task) {
        try {
            return (T) Tasks.await(task, RPC_TIMEOUT_SEC, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e) {
            throw new IOException(ERROR_SERVICE_NOT_AVAILABLE, e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e2);
        }
    }

    private static void closeQuietly(HttpURLConnection httpURLConnection) {
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            if (errorStream != null) {
                errorStream.close();
            }
        } catch (IOException unused2) {
        }
    }

    public static boolean isDebugLogEnabled() {
        return Log.isLoggable(Constants.TAG, 3);
    }

    public static /* synthetic */ HttpURLConnection lambda$setConnectionFactoryForTesting$1(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    public static /* synthetic */ HttpURLConnection lambda$static$0(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    private void performTopicOperation(String str, String str2, String str3, String str4) {
        String str5;
        if (str2 == null || str3 == null) {
            str5 = "FIS auth token or FIS ID is empty";
        } else {
            String projectId = this.firebaseApp.getOptions().getProjectId();
            String apiKey = this.firebaseApp.getOptions().getApiKey();
            if (projectId != null) {
                URL url = new URL(zw1.m10438(zw1.m10437("https://fcmregistrations.googleapis.com/v1/projects/", projectId, "/registrations/", str3, "/topicSubscriptions/"), str, ":", str4));
                if (isDebugLogEnabled()) {
                    url.toString();
                }
                HttpURLConnection createConnection = createConnection(url);
                createConnection.setRequestMethod("POST");
                createConnection.setRequestProperty("x-goog-api-key", apiKey);
                createConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
                createConnection.setDoOutput(false);
                try {
                    try {
                        int responseCode = createConnection.getResponseCode();
                        String responseMessage = createConnection.getResponseMessage();
                        closeQuietly(createConnection);
                        createConnection.disconnect();
                        if (responseCode >= 200 && responseCode < 300) {
                            isDebugLogEnabled();
                            return;
                        } else {
                            if (responseCode == 404 || responseCode == 403) {
                                isDebugLogEnabled();
                                throw new IOException(ab2.AnonymousClass0.m("Topic ", str4, " failed: ", responseMessage));
                            }
                            str5 = responseCode >= 500 ? ERROR_INTERNAL_SERVER_ERROR : zw1.m10445("Topic ", str4, " failed with status: ", responseCode);
                        }
                    } catch (IOException e) {
                        throw new IOException(ERROR_SERVICE_NOT_AVAILABLE, e);
                    }
                } catch (Throwable th) {
                    closeQuietly(createConnection);
                    createConnection.disconnect();
                    throw th;
                }
            } else {
                str5 = "Project ID or API Key is missing";
            }
        }
        vk0.m9708(str5);
    }

    public static void setConnectionFactoryForTesting(HttpConnectionFactory httpConnectionFactory) {
        if (httpConnectionFactory == null) {
            httpConnectionFactory = new ab2(12);
        }
        connectionFactory = httpConnectionFactory;
    }

    public HttpURLConnection createConnection(URL url) {
        return connectionFactory.createConnection(url);
    }

    public void subscribe(String str) {
        String token = ((InstallationTokenResult) awaitTask(this.firebaseInstallationsApi.getToken(false))).getToken();
        this.firebaseMessaging.blockingRegister(false);
        performTopicOperation(str, token, (String) awaitTask(this.firebaseInstallationsApi.getId()), "subscribe");
    }

    public void unsubscribe(String str) {
        String token = ((InstallationTokenResult) awaitTask(this.firebaseInstallationsApi.getToken(false))).getToken();
        this.firebaseMessaging.blockingRegister(false);
        performTopicOperation(str, token, (String) awaitTask(this.firebaseInstallationsApi.getId()), "unsubscribe");
    }
}
