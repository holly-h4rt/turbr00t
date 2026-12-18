package com.dropbox.core.android;

import acr.browser.lightning.view.Barcode;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.dropbox.core.DbxHost;
import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.IncludeGrantedScopes;
import com.dropbox.core.TokenAccessType;
import com.dropbox.core.android.AuthActivity;
import com.dropbox.core.android.internal.DropboxAuthIntent;
import com.dropbox.core.oauth.DbxCredential;
import com.dropbox.core.util.StringUtil;
import i.g10;
import i.jk;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/dropbox/core/android/Auth;", "", "()V", "Companion", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Auth {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008d\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\b\u0002\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u001aJE\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u001bJ?\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\b\u0002\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u001c\u0010\u001eJG\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001fJQ\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u001c\u0010 JO\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0018\u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b$\u0010#J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0007¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b(\u0010#¨\u0006)"}, d2 = {"Lcom/dropbox/core/android/Auth$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "appKey", "desiredUid", "", "alreadyAuthedUids", "sessionId", "webHost", "Lcom/dropbox/core/TokenAccessType;", "tokenAccessType", "Lcom/dropbox/core/DbxRequestConfig;", "requestConfig", "Lcom/dropbox/core/DbxHost;", "host", "", "scope", "Lcom/dropbox/core/IncludeGrantedScopes;", "includeGrantedScopes", "Li/zw2;", "startOAuth2Authentication", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/dropbox/core/TokenAccessType;Lcom/dropbox/core/DbxRequestConfig;Lcom/dropbox/core/DbxHost;Ljava/util/Collection;Lcom/dropbox/core/IncludeGrantedScopes;)V", "(Landroid/content/Context;Ljava/lang/String;)V", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V", "startOAuth2PKCE", "(Landroid/content/Context;Ljava/lang/String;Lcom/dropbox/core/DbxRequestConfig;Ljava/util/Collection;)V", "(Landroid/content/Context;Ljava/lang/String;Lcom/dropbox/core/DbxRequestConfig;Lcom/dropbox/core/DbxHost;)V", "(Landroid/content/Context;Ljava/lang/String;Lcom/dropbox/core/DbxRequestConfig;Lcom/dropbox/core/DbxHost;Ljava/util/Collection;)V", "(Landroid/content/Context;Ljava/lang/String;Lcom/dropbox/core/DbxRequestConfig;Lcom/dropbox/core/DbxHost;Ljava/util/Collection;Lcom/dropbox/core/IncludeGrantedScopes;)V", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOAuth2Token", "()Ljava/lang/String;", "getUid", "Lcom/dropbox/core/oauth/DbxCredential;", "getDbxCredential", "()Lcom/dropbox/core/oauth/DbxCredential;", "getScope", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        private final void startOAuth2Authentication(Context context, String appKey, String desiredUid, String[] alreadyAuthedUids, String sessionId, String webHost, TokenAccessType tokenAccessType, DbxRequestConfig requestConfig, DbxHost host, Collection<String> scope, IncludeGrantedScopes includeGrantedScopes) {
            String str;
            AuthActivity.Companion companion = AuthActivity.INSTANCE;
            appKey.getClass();
            if (companion.checkAppBeforeAuth(context, appKey, true)) {
                if (alreadyAuthedUids != null) {
                    str = desiredUid;
                    if (Arrays.asList(Arrays.copyOf(alreadyAuthedUids, alreadyAuthedUids.length)).contains(str)) {
                        jk.m6316("desiredUid cannot be present in alreadyAuthedUids");
                        return;
                    }
                } else {
                    str = desiredUid;
                }
                Intent makeIntent$android_release = companion.makeIntent$android_release(context, appKey, str, alreadyAuthedUids, sessionId, webHost, HomeTabInfo.ALL_FRAG_POS, tokenAccessType, requestConfig, host, scope != null ? StringUtil.join(scope, " ") : null, includeGrantedScopes);
                if (!(context instanceof Activity)) {
                    makeIntent$android_release.addFlags(268435456);
                }
                context.startActivity(makeIntent$android_release);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void startOAuth2Authentication$default(Companion companion, Context context, String str, String str2, String[] strArr, String str3, String str4, TokenAccessType tokenAccessType, DbxRequestConfig dbxRequestConfig, DbxHost dbxHost, Collection collection, IncludeGrantedScopes includeGrantedScopes, int i2, Object obj) {
            if ((i2 & 512) != 0) {
                collection = null;
            }
            if ((i2 & Barcode.UPC_E) != 0) {
                includeGrantedScopes = null;
            }
            companion.startOAuth2Authentication(context, str, str2, strArr, str3, str4, tokenAccessType, dbxRequestConfig, dbxHost, collection, includeGrantedScopes);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void startOAuth2PKCE$default(Companion companion, Context context, String str, DbxRequestConfig dbxRequestConfig, Collection collection, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                collection = null;
            }
            companion.startOAuth2PKCE(context, str, dbxRequestConfig, (Collection<String>) collection);
        }

        public final DbxCredential getDbxCredential() {
            Intent intent = AuthActivity.result;
            if (intent == null) {
                return null;
            }
            String stringExtra = intent.getStringExtra(DropboxAuthIntent.EXTRA_ACCESS_TOKEN);
            String stringExtra2 = intent.getStringExtra(DropboxAuthIntent.EXTRA_ACCESS_SECRET);
            String stringExtra3 = intent.getStringExtra(DropboxAuthIntent.EXTRA_UID);
            if (stringExtra == null || "".equals(stringExtra) || stringExtra2 == null || "".equals(stringExtra2) || stringExtra3 == null || "".equals(stringExtra3)) {
                return null;
            }
            String stringExtra4 = intent.getStringExtra(DropboxAuthIntent.EXTRA_CONSUMER_KEY);
            String stringExtra5 = intent.getStringExtra(DropboxAuthIntent.EXTRA_REFRESH_TOKEN);
            long longExtra = intent.getLongExtra(DropboxAuthIntent.EXTRA_EXPIRES_AT, -1L);
            return new DbxCredential(stringExtra2, longExtra >= 0 ? Long.valueOf(longExtra) : null, stringExtra5, stringExtra4);
        }

        public final String getOAuth2Token() {
            DbxCredential dbxCredential = getDbxCredential();
            if (dbxCredential == null) {
                return null;
            }
            return dbxCredential.getAccessToken();
        }

        public final String getScope() {
            Intent intent = AuthActivity.result;
            if (intent == null) {
                return null;
            }
            return intent.getStringExtra(DropboxAuthIntent.EXTRA_SCOPE);
        }

        public final String getUid() {
            if (getDbxCredential() == null) {
                return null;
            }
            Intent intent = AuthActivity.result;
            intent.getClass();
            return intent.getStringExtra(DropboxAuthIntent.EXTRA_UID);
        }

        public final void startOAuth2Authentication(Context context, String appKey) {
            context.getClass();
            startOAuth2Authentication(context, appKey, null, null, null);
        }

        public final void startOAuth2Authentication(Context context, String appKey, String desiredUid, String[] alreadyAuthedUids, String sessionId) {
            context.getClass();
            startOAuth2Authentication(context, appKey, desiredUid, alreadyAuthedUids, sessionId, "www.dropbox.com");
        }

        public final void startOAuth2Authentication(Context context, String appKey, String desiredUid, String[] alreadyAuthedUids, String sessionId, String webHost) {
            context.getClass();
            startOAuth2Authentication$default(this, context, appKey, desiredUid, alreadyAuthedUids, sessionId, webHost, null, null, null, null, null, 1536, null);
        }

        public final void startOAuth2PKCE(Context context, String str, DbxRequestConfig dbxRequestConfig) {
            context.getClass();
            startOAuth2PKCE$default(this, context, str, dbxRequestConfig, null, 8, null);
        }

        public final void startOAuth2PKCE(Context context, String appKey, DbxRequestConfig requestConfig, DbxHost host) {
            context.getClass();
            if (requestConfig != null) {
                startOAuth2Authentication$default(this, context, appKey, null, null, null, null, TokenAccessType.OFFLINE, requestConfig, host, null, null, 1536, null);
            } else {
                jk.m6316("Invalid Dbx requestConfig for PKCE flow.");
            }
        }

        public final void startOAuth2PKCE(Context context, String appKey, DbxRequestConfig requestConfig, DbxHost host, Collection<String> scope) {
            context.getClass();
            if (requestConfig != null) {
                startOAuth2Authentication(context, appKey, null, null, null, null, TokenAccessType.OFFLINE, requestConfig, host, scope, null);
            } else {
                jk.m6316("Invalid Dbx requestConfig for PKCE flow.");
            }
        }

        public final void startOAuth2PKCE(Context context, String appKey, DbxRequestConfig requestConfig, DbxHost host, Collection<String> scope, IncludeGrantedScopes includeGrantedScopes) {
            String str;
            context.getClass();
            if (requestConfig == null) {
                str = "Invalid Dbx requestConfig for PKCE flow.";
            } else {
                if (includeGrantedScopes == null || scope != null) {
                    startOAuth2Authentication(context, appKey, null, null, null, null, TokenAccessType.OFFLINE, requestConfig, host, scope, includeGrantedScopes);
                    return;
                }
                str = "If you are using includeGrantedScope, you must ask for specific new scopes";
            }
            jk.m6316(str);
        }

        public final void startOAuth2PKCE(Context context, String appKey, DbxRequestConfig requestConfig, Collection<String> scope) {
            context.getClass();
            startOAuth2PKCE(context, appKey, requestConfig, null, scope);
        }
    }

    public static final DbxCredential getDbxCredential() {
        return INSTANCE.getDbxCredential();
    }

    public static final String getOAuth2Token() {
        return INSTANCE.getOAuth2Token();
    }

    public static final String getScope() {
        return INSTANCE.getScope();
    }

    public static final String getUid() {
        return INSTANCE.getUid();
    }

    public static final void startOAuth2Authentication(Context context, String str) {
        INSTANCE.startOAuth2Authentication(context, str);
    }

    public static final void startOAuth2Authentication(Context context, String str, String str2, String[] strArr, String str3) {
        INSTANCE.startOAuth2Authentication(context, str, str2, strArr, str3);
    }

    public static final void startOAuth2Authentication(Context context, String str, String str2, String[] strArr, String str3, String str4) {
        INSTANCE.startOAuth2Authentication(context, str, str2, strArr, str3, str4);
    }

    public static final void startOAuth2PKCE(Context context, String str, DbxRequestConfig dbxRequestConfig) {
        INSTANCE.startOAuth2PKCE(context, str, dbxRequestConfig);
    }

    public static final void startOAuth2PKCE(Context context, String str, DbxRequestConfig dbxRequestConfig, DbxHost dbxHost) {
        INSTANCE.startOAuth2PKCE(context, str, dbxRequestConfig, dbxHost);
    }

    public static final void startOAuth2PKCE(Context context, String str, DbxRequestConfig dbxRequestConfig, DbxHost dbxHost, Collection<String> collection) {
        INSTANCE.startOAuth2PKCE(context, str, dbxRequestConfig, dbxHost, collection);
    }

    public static final void startOAuth2PKCE(Context context, String str, DbxRequestConfig dbxRequestConfig, DbxHost dbxHost, Collection<String> collection, IncludeGrantedScopes includeGrantedScopes) {
        INSTANCE.startOAuth2PKCE(context, str, dbxRequestConfig, dbxHost, collection, includeGrantedScopes);
    }

    public static final void startOAuth2PKCE(Context context, String str, DbxRequestConfig dbxRequestConfig, Collection<String> collection) {
        INSTANCE.startOAuth2PKCE(context, str, dbxRequestConfig, collection);
    }
}
