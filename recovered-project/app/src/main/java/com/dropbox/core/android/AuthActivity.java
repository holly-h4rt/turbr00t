package com.dropbox.core.android;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import com.dropbox.core.DbxAuthFinish;
import com.dropbox.core.DbxHost;
import com.dropbox.core.DbxPKCEManager;
import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.DbxRequestUtil;
import com.dropbox.core.IncludeGrantedScopes;
import com.dropbox.core.TokenAccessType;
import com.dropbox.core.android.DbxOfficialAppConnector;
import com.dropbox.core.android.internal.AuthParameters;
import com.dropbox.core.android.internal.AuthSessionViewModel;
import com.dropbox.core.android.internal.AuthUtils;
import com.dropbox.core.android.internal.DropboxAuthIntent;
import com.dropbox.core.android.internal.QueryParamsUtil;
import com.dropbox.core.android.internal.TokenRequestAsyncTask;
import com.dropbox.core.android.internal.TokenType;
import i.ab2;
import i.ao1;
import i.g10;
import i.ja;
import i.jk;
import i.mr;
import i.o7;
import i.xf0;
import i.y21;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\bR\u0016\u0010\u0018\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/dropbox/core/android/AuthActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/content/Intent;", "authResult", "Li/zw2;", "authFinished", "(Landroid/content/Intent;)V", "", "state", "startWebAuth", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "onTop", "onTopResumedActivityChanged", "(Z)V", "intent", "onNewIntent", "mActivityDispatchHandlerPosted", "Z", "Lcom/dropbox/core/android/internal/AuthSessionViewModel$State;", "getMState", "()Lcom/dropbox/core/android/internal/AuthSessionViewModel$State;", "mState", "Companion", "SecurityProvider", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public class AuthActivity extends Activity {
    public static final String ACTION_AUTHENTICATE_V1 = "com.dropbox.android.AUTHENTICATE_V1";
    public static final String ACTION_AUTHENTICATE_V2 = "com.dropbox.android.AUTHENTICATE_V2";
    public static final String AUTH_PATH_CONNECT = "/connect";
    public static final int AUTH_VERSION = 1;
    public static Intent result;
    private static AuthParameters sAuthParams;
    private boolean mActivityDispatchHandlerPosted;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = AuthActivity.class.getName();
    private static SecurityProvider sSecurityProvider = new SecurityProvider() { // from class: com.dropbox.core.android.AuthActivity$Companion$sSecurityProvider$1
        @Override // com.dropbox.core.android.AuthActivity.SecurityProvider
        public SecureRandom getSecureRandom() {
            return new SecureRandom();
        }
    };
    private static final Object sSecurityProviderLock = new Object();

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJE\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u0011J;\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u0013J\u0083\u0001\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\"\u0010#J[\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\"\u0010$J\u008d\u0001\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0004H\u0007¢\u0006\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010/R\u0014\u00101\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010/R\u0014\u00103\u001a\u0002028\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00106\u001a\n 5*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010/R\u0018\u00107\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010>\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lcom/dropbox/core/android/AuthActivity$Companion;", "", "<init>", "()V", "Lcom/dropbox/core/android/AuthActivity$SecurityProvider;", "getSecurityProvider", "()Lcom/dropbox/core/android/AuthActivity$SecurityProvider;", "", "appKey", "desiredUid", "", "alreadyAuthedUids", "Li/zw2;", "setAuthParams", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "webHost", "apiType", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "sessionId", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V", "Lcom/dropbox/core/TokenAccessType;", "tokenAccessType", "Lcom/dropbox/core/DbxRequestConfig;", "requestConfig", "Lcom/dropbox/core/DbxHost;", "host", "scope", "Lcom/dropbox/core/IncludeGrantedScopes;", "includeGrantedScopes", "setAuthParams$android_release", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/dropbox/core/TokenAccessType;Lcom/dropbox/core/DbxRequestConfig;Lcom/dropbox/core/DbxHost;Ljava/lang/String;Lcom/dropbox/core/IncludeGrantedScopes;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "makeIntent", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "makeIntent$android_release", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/dropbox/core/TokenAccessType;Lcom/dropbox/core/DbxRequestConfig;Lcom/dropbox/core/DbxHost;Ljava/lang/String;Lcom/dropbox/core/IncludeGrantedScopes;)Landroid/content/Intent;", "", "alertUser", "checkAppBeforeAuth", "(Landroid/content/Context;Ljava/lang/String;Z)Z", "prov", "setSecurityProvider", "(Lcom/dropbox/core/android/AuthActivity$SecurityProvider;)V", "ACTION_AUTHENTICATE_V1", "Ljava/lang/String;", "ACTION_AUTHENTICATE_V2", "AUTH_PATH_CONNECT", "", "AUTH_VERSION", "I", "kotlin.jvm.PlatformType", "TAG", "result", "Landroid/content/Intent;", "Lcom/dropbox/core/android/internal/AuthParameters;", "sAuthParams", "Lcom/dropbox/core/android/internal/AuthParameters;", "sSecurityProvider", "Lcom/dropbox/core/android/AuthActivity$SecurityProvider;", "sSecurityProviderLock", "Ljava/lang/Object;", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        public final SecurityProvider getSecurityProvider() {
            SecurityProvider securityProvider;
            synchronized (AuthActivity.sSecurityProviderLock) {
                securityProvider = AuthActivity.sSecurityProvider;
            }
            return securityProvider;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v7, types: [android.content.DialogInterface$OnClickListener, java.lang.Object] */
        public final boolean checkAppBeforeAuth(Context context, String appKey, boolean alertUser) {
            context.getClass();
            appKey.getClass();
            Intent intent = new Intent("android.intent.action.VIEW");
            String concat = "db-".concat(appKey);
            intent.setData(Uri.parse(concat.concat("://1/connect")));
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            queryIntentActivities.getClass();
            if (queryIntentActivities.size() == 0) {
                throw new IllegalStateException(ab2.AnonymousClass0.m("URI scheme in your app's manifest is not set up correctly. You should have a ", AuthActivity.class.getName(), " with the scheme: ", concat).toString());
            }
            if (queryIntentActivities.size() <= 1) {
                ResolveInfo resolveInfo = queryIntentActivities.get(0);
                if ((resolveInfo != null ? resolveInfo.activityInfo : null) != null && y21.m9980(context.getPackageName(), resolveInfo.activityInfo.packageName)) {
                    return true;
                }
                ao1.m3529(AuthActivity.class.getName(), " within your app's package registered for your URI scheme (", concat, "). However, it appears that an activity in a different package is registered for that scheme instead. If you have multiple apps that all want to use the same accesstoken pair, designate one of them to do authentication and have the other apps launch it and then retrieve the token pair from it.", "There must be a ");
                return false;
            }
            if (!alertUser) {
                String unused = AuthActivity.TAG;
                return false;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Security alert");
            builder.setMessage("Another app on your phone may be trying to pose as the app you are currently using. The malicious app can't access your account, but linking to Dropbox has been disabled as a precaution. Please contact support@dropbox.com.");
            builder.setPositiveButton("OK", (DialogInterface.OnClickListener) new Object());
            builder.show();
            return false;
        }

        public final Intent makeIntent(Context context, String appKey, String webHost, String apiType) {
            return makeIntent$android_release(context, appKey, null, null, null, webHost, apiType, null, null, null, null, null);
        }

        public final Intent makeIntent(Context context, String appKey, String desiredUid, String[] alreadyAuthedUids, String sessionId, String webHost, String apiType) {
            if (appKey != null) {
                setAuthParams$android_release(appKey, desiredUid, alreadyAuthedUids, sessionId, webHost, apiType, null, null, null, null, null);
                return new Intent(context, (Class<?>) AuthActivity.class);
            }
            jk.m6316("'appKey' can't be null");
            return null;
        }

        public final Intent makeIntent$android_release(Context context, String appKey, String desiredUid, String[] alreadyAuthedUids, String sessionId, String webHost, String apiType, TokenAccessType tokenAccessType, DbxRequestConfig requestConfig, DbxHost host, String scope, IncludeGrantedScopes includeGrantedScopes) {
            if (appKey != null) {
                setAuthParams$android_release(appKey, desiredUid, alreadyAuthedUids, sessionId, webHost, apiType, tokenAccessType, requestConfig, host, scope, includeGrantedScopes);
                return new Intent(context, (Class<?>) AuthActivity.class);
            }
            jk.m6316("'appKey' can't be null");
            return null;
        }

        public final void setAuthParams(String appKey, String desiredUid, String[] alreadyAuthedUids) {
            setAuthParams(appKey, desiredUid, alreadyAuthedUids, null);
        }

        public final void setAuthParams(String appKey, String desiredUid, String[] alreadyAuthedUids, String sessionId) {
            setAuthParams$android_release(appKey, desiredUid, alreadyAuthedUids, sessionId, null, null, null, null, null, null, null);
        }

        public final void setAuthParams(String appKey, String desiredUid, String[] alreadyAuthedUids, String webHost, String apiType) {
            setAuthParams$android_release(appKey, desiredUid, alreadyAuthedUids, null, null, null, null, null, null, null, null);
        }

        public final void setAuthParams$android_release(String appKey, String desiredUid, String[] alreadyAuthedUids, String sessionId, String webHost, String apiType, TokenAccessType tokenAccessType, DbxRequestConfig requestConfig, DbxHost host, String scope, IncludeGrantedScopes includeGrantedScopes) {
            List m6218 = alreadyAuthedUids != null ? ja.m6218(alreadyAuthedUids) : xf0.f16260;
            if (host == null) {
                if (webHost != null) {
                    DbxHost dbxHost = DbxHost.DEFAULT;
                    host = new DbxHost(dbxHost.getApi(), dbxHost.getContent(), webHost, dbxHost.getNotify());
                } else {
                    host = DbxHost.DEFAULT;
                }
            }
            AuthActivity.sAuthParams = new AuthParameters(appKey, apiType, desiredUid, m6218, sessionId, tokenAccessType, requestConfig, host, scope, includeGrantedScopes);
        }

        public final void setSecurityProvider(SecurityProvider prov) {
            prov.getClass();
            synchronized (AuthActivity.sSecurityProviderLock) {
                AuthActivity.sSecurityProvider = prov;
            }
        }
    }

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/dropbox/core/android/AuthActivity$SecurityProvider;", "", "secureRandom", "Ljava/security/SecureRandom;", "getSecureRandom", "()Ljava/security/SecureRandom;", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface SecurityProvider {
        SecureRandom getSecureRandom();
    }

    private final void authFinished(Intent authResult) {
        result = authResult;
        AuthSessionViewModel.INSTANCE.endAuthSession();
        finish();
    }

    public static final boolean checkAppBeforeAuth(Context context, String str, boolean z) {
        return INSTANCE.checkAppBeforeAuth(context, str, z);
    }

    private final AuthSessionViewModel.State getMState() {
        return AuthSessionViewModel.INSTANCE.getState();
    }

    public static final Intent makeIntent(Context context, String str, String str2, String str3) {
        return INSTANCE.makeIntent(context, str, str2, str3);
    }

    public static final Intent makeIntent(Context context, String str, String str2, String[] strArr, String str3, String str4, String str5) {
        return INSTANCE.makeIntent(context, str, str2, strArr, str3, str4, str5);
    }

    /* renamed from: onTopResumedActivityChanged$lambda-0 */
    public static final void m2707onTopResumedActivityChanged$lambda0(AuthActivity authActivity, Intent intent, String str) {
        authActivity.getClass();
        intent.getClass();
        str.getClass();
        try {
            DbxOfficialAppConnector.Companion companion = DbxOfficialAppConnector.INSTANCE;
            Context applicationContext = authActivity.getApplicationContext();
            applicationContext.getClass();
            if (companion.getDropboxAppPackage$android_release(applicationContext, intent) != null) {
                authActivity.startActivity(intent);
            } else {
                authActivity.startWebAuth(str);
            }
            authActivity.getMState().setMAuthStateNonce(str);
        } catch (ActivityNotFoundException unused) {
            authActivity.finish();
        }
    }

    public static final void setSecurityProvider(SecurityProvider securityProvider) {
        INSTANCE.setSecurityProvider(securityProvider);
    }

    private final void startWebAuth(String state) {
        Locale locale = Locale.getDefault();
        Locale locale2 = new Locale(locale.getLanguage(), locale.getCountry());
        ArrayList m7315 = mr.m7315("k", getMState().getMAppKey(), "n", !getMState().getMAlreadyAuthedUids().isEmpty() ? getMState().getMAlreadyAuthedUids().get(0) : "0", "api", getMState().getMApiType(), "state", state);
        if (getMState().getMTokenAccessType() != null) {
            m7315.add("extra_query_params");
            QueryParamsUtil queryParamsUtil = QueryParamsUtil.INSTANCE;
            TokenAccessType mTokenAccessType = getMState().getMTokenAccessType();
            String mScope = getMState().getMScope();
            IncludeGrantedScopes mIncludeGrantedScopes = getMState().getMIncludeGrantedScopes();
            String codeChallenge = getMState().getMPKCEManager().getCodeChallenge();
            codeChallenge.getClass();
            m7315.add(queryParamsUtil.createExtraQueryParams$android_release(mTokenAccessType, mScope, mIncludeGrantedScopes, codeChallenge));
        }
        String locale3 = locale2.toString();
        DbxHost mHost = getMState().getMHost();
        mHost.getClass();
        String web = mHost.getWeb();
        Object[] array = m7315.toArray(new String[0]);
        if (array != null) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(DbxRequestUtil.buildUrlWithParams(locale3, web, "1/connect", (String[]) array))));
        } else {
            jk.m6313("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ void m2708(AuthActivity authActivity, Intent intent, String str) {
        m2707onTopResumedActivityChanged$lambda0(authActivity, intent, str);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        AuthSessionViewModel.Companion companion = AuthSessionViewModel.INSTANCE;
        if (!companion.isAuthInProgress()) {
            companion.startAuthSession(AuthSessionViewModel.State.INSTANCE.fromAuthParams(sAuthParams));
        }
        setTheme(R.style.Theme.Translucent.NoTitleBar);
        super.onCreate(savedInstanceState);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006b  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNewIntent(Intent intent) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        intent.getClass();
        Intent intent2 = null;
        if (getMState().getMAuthStateNonce() != null) {
            if (intent.hasExtra(DropboxAuthIntent.EXTRA_ACCESS_TOKEN)) {
                str2 = intent.getStringExtra(DropboxAuthIntent.EXTRA_ACCESS_TOKEN);
                str5 = intent.getStringExtra(DropboxAuthIntent.EXTRA_ACCESS_SECRET);
                str6 = intent.getStringExtra(DropboxAuthIntent.EXTRA_UID);
                str = intent.getStringExtra(DropboxAuthIntent.EXTRA_AUTH_STATE);
            } else {
                Uri data = intent.getData();
                if (data == null || !AUTH_PATH_CONNECT.equals(data.getPath())) {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                } else {
                    try {
                        str2 = data.getQueryParameter("oauth_token");
                    } catch (UnsupportedOperationException unused) {
                        str2 = null;
                    }
                    try {
                        str5 = data.getQueryParameter("oauth_token_secret");
                        try {
                            str6 = data.getQueryParameter("uid");
                            try {
                                str = data.getQueryParameter("state");
                            } catch (UnsupportedOperationException unused2) {
                                String str7 = str6;
                                str4 = str5;
                                str3 = str7;
                                str = null;
                                if (str2 != null) {
                                }
                                authFinished(intent2);
                            }
                        } catch (UnsupportedOperationException unused3) {
                            str6 = null;
                        }
                    } catch (UnsupportedOperationException unused4) {
                        str5 = null;
                        str6 = null;
                        String str72 = str6;
                        str4 = str5;
                        str3 = str72;
                        str = null;
                        if (str2 != null) {
                        }
                        authFinished(intent2);
                    }
                }
                if (str2 != null && !str2.equals("") && str4 != null && !str4.equals("") && str3 != null && !str3.equals("") && str != null && !str.equals("") && y21.m9980(getMState().getMAuthStateNonce(), str)) {
                    if (!str2.equals(TokenType.OAUTH2.getString())) {
                        intent2 = new Intent();
                        intent2.putExtra(DropboxAuthIntent.EXTRA_ACCESS_TOKEN, str2);
                        intent2.putExtra(DropboxAuthIntent.EXTRA_ACCESS_SECRET, str4);
                        intent2.putExtra(DropboxAuthIntent.EXTRA_UID, str3);
                    } else if (str2.equals(TokenType.OAUTH2CODE.getString())) {
                        DbxPKCEManager mPKCEManager = getMState().getMPKCEManager();
                        DbxRequestConfig mRequestConfig = getMState().getMRequestConfig();
                        mRequestConfig.getClass();
                        String mAppKey = getMState().getMAppKey();
                        mAppKey.getClass();
                        DbxHost mHost = getMState().getMHost();
                        mHost.getClass();
                        try {
                            DbxAuthFinish dbxAuthFinish = new TokenRequestAsyncTask(str4, mPKCEManager, mRequestConfig, mAppKey, mHost).execute(new Void[0]).get();
                            if (dbxAuthFinish != null) {
                                Intent intent3 = new Intent();
                                intent3.putExtra(DropboxAuthIntent.EXTRA_ACCESS_TOKEN, dbxAuthFinish.getAccessToken());
                                intent3.putExtra(DropboxAuthIntent.EXTRA_ACCESS_SECRET, dbxAuthFinish.getAccessToken());
                                intent3.putExtra(DropboxAuthIntent.EXTRA_REFRESH_TOKEN, dbxAuthFinish.getRefreshToken());
                                Long expiresAt = dbxAuthFinish.getExpiresAt();
                                expiresAt.getClass();
                                intent3.putExtra(DropboxAuthIntent.EXTRA_EXPIRES_AT, expiresAt.longValue());
                                intent3.putExtra(DropboxAuthIntent.EXTRA_UID, dbxAuthFinish.getUserId());
                                intent3.putExtra(DropboxAuthIntent.EXTRA_CONSUMER_KEY, getMState().getMAppKey());
                                intent3.putExtra(DropboxAuthIntent.EXTRA_SCOPE, dbxAuthFinish.getScope());
                                intent2 = intent3;
                            }
                        } catch (Exception unused5) {
                        }
                    }
                }
            }
            String str8 = str6;
            str4 = str5;
            str3 = str8;
            if (str2 != null) {
                if (!str2.equals(TokenType.OAUTH2.getString())) {
                }
            }
        }
        authFinished(intent2);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    public void onTopResumedActivityChanged(boolean onTop) {
        String createStateNonce;
        if (isFinishing() || !onTop) {
            return;
        }
        if (getMState().getMAuthStateNonce() != null || getMState().getMAppKey() == null) {
            authFinished(null);
            return;
        }
        result = null;
        if (this.mActivityDispatchHandlerPosted) {
            return;
        }
        if (getMState().getMTokenAccessType() != null) {
            String codeChallenge = getMState().getMPKCEManager().getCodeChallenge();
            codeChallenge.getClass();
            createStateNonce = AuthUtils.createPKCEStateNonce(codeChallenge, String.valueOf(getMState().getMTokenAccessType()), getMState().getMScope(), getMState().getMIncludeGrantedScopes());
        } else {
            createStateNonce = AuthUtils.createStateNonce(INSTANCE.getSecurityProvider());
        }
        runOnUiThread(new o7(this, DropboxAuthIntent.INSTANCE.buildOfficialAuthIntent(getMState(), createStateNonce, this), createStateNonce, 3));
        this.mActivityDispatchHandlerPosted = true;
    }
}
