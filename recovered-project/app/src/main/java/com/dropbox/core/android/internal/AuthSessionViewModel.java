package com.dropbox.core.android.internal;

import acr.browser.lightning.view.Barcode;
import android.content.Intent;
import com.dropbox.core.DbxHost;
import com.dropbox.core.DbxPKCEManager;
import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.IncludeGrantedScopes;
import com.dropbox.core.TokenAccessType;
import i.g10;
import i.xf0;
import i.y21;
import java.util.List;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/dropbox/core/android/internal/AuthSessionViewModel;", "", "()V", "Companion", "State", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AuthSessionViewModel {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static State _state = new State(0 == true ? 1 : 0, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    private static boolean authInProgress;

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0003R\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/dropbox/core/android/internal/AuthSessionViewModel$Companion;", "", "<init>", "()V", "", "isAuthInProgress", "()Z", "Lcom/dropbox/core/android/internal/AuthSessionViewModel$State;", "state", "Li/zw2;", "startAuthSession", "(Lcom/dropbox/core/android/internal/AuthSessionViewModel$State;)V", "endAuthSession", "getState", "()Lcom/dropbox/core/android/internal/AuthSessionViewModel$State;", "_state", "Lcom/dropbox/core/android/internal/AuthSessionViewModel$State;", "authInProgress", "Z", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        public final void endAuthSession() {
            AuthSessionViewModel.authInProgress = false;
            AuthSessionViewModel._state = new State(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }

        public final State getState() {
            return AuthSessionViewModel._state;
        }

        public final boolean isAuthInProgress() {
            return AuthSessionViewModel.authInProgress;
        }

        public final void startAuthSession(State state) {
            state.getClass();
            AuthSessionViewModel.authInProgress = true;
            AuthSessionViewModel._state = state;
        }
    }

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u0000 V2\u00020\u0001:\u0001VB£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0007HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\t0\u000eHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\tHÆ\u0003J§\u0001\u0010O\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001J\u0013\u0010P\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010S\u001a\u00020THÖ\u0001J\t\u0010U\u001a\u00020\tHÖ\u0001R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001d\"\u0004\b9\u0010\u001fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006W"}, d2 = {"Lcom/dropbox/core/android/internal/AuthSessionViewModel$State;", "", "mHost", "Lcom/dropbox/core/DbxHost;", "result", "Landroid/content/Intent;", "mPKCEManager", "Lcom/dropbox/core/DbxPKCEManager;", "mAuthStateNonce", "", "mAppKey", "mApiType", "mDesiredUid", "mAlreadyAuthedUids", "", "mSessionId", "mTokenAccessType", "Lcom/dropbox/core/TokenAccessType;", "mRequestConfig", "Lcom/dropbox/core/DbxRequestConfig;", "mScope", "mIncludeGrantedScopes", "Lcom/dropbox/core/IncludeGrantedScopes;", "(Lcom/dropbox/core/DbxHost;Landroid/content/Intent;Lcom/dropbox/core/DbxPKCEManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/dropbox/core/TokenAccessType;Lcom/dropbox/core/DbxRequestConfig;Ljava/lang/String;Lcom/dropbox/core/IncludeGrantedScopes;)V", "getMAlreadyAuthedUids", "()Ljava/util/List;", "setMAlreadyAuthedUids", "(Ljava/util/List;)V", "getMApiType", "()Ljava/lang/String;", "setMApiType", "(Ljava/lang/String;)V", "getMAppKey", "setMAppKey", "getMAuthStateNonce", "setMAuthStateNonce", "getMDesiredUid", "setMDesiredUid", "getMHost", "()Lcom/dropbox/core/DbxHost;", "setMHost", "(Lcom/dropbox/core/DbxHost;)V", "getMIncludeGrantedScopes", "()Lcom/dropbox/core/IncludeGrantedScopes;", "setMIncludeGrantedScopes", "(Lcom/dropbox/core/IncludeGrantedScopes;)V", "getMPKCEManager", "()Lcom/dropbox/core/DbxPKCEManager;", "setMPKCEManager", "(Lcom/dropbox/core/DbxPKCEManager;)V", "getMRequestConfig", "()Lcom/dropbox/core/DbxRequestConfig;", "setMRequestConfig", "(Lcom/dropbox/core/DbxRequestConfig;)V", "getMScope", "setMScope", "getMSessionId", "setMSessionId", "getMTokenAccessType", "()Lcom/dropbox/core/TokenAccessType;", "setMTokenAccessType", "(Lcom/dropbox/core/TokenAccessType;)V", "getResult", "()Landroid/content/Intent;", "setResult", "(Landroid/content/Intent;)V", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final /* data */ class State {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private List<String> mAlreadyAuthedUids;
        private String mApiType;
        private String mAppKey;
        private String mAuthStateNonce;
        private String mDesiredUid;
        private DbxHost mHost;
        private IncludeGrantedScopes mIncludeGrantedScopes;
        private DbxPKCEManager mPKCEManager;
        private DbxRequestConfig mRequestConfig;
        private String mScope;
        private String mSessionId;
        private TokenAccessType mTokenAccessType;
        private Intent result;

        /* compiled from: RBMods */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/dropbox/core/android/internal/AuthSessionViewModel$State$Companion;", "", "()V", "fromAuthParams", "Lcom/dropbox/core/android/internal/AuthSessionViewModel$State;", "sAuthParams", "Lcom/dropbox/core/android/internal/AuthParameters;", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(g10 g10Var) {
                this();
            }

            public final State fromAuthParams(AuthParameters sAuthParams) {
                String str;
                String str2;
                String str3;
                List<String> list;
                DbxHost dbxHost;
                String str4;
                TokenAccessType tokenAccessType;
                DbxRequestConfig dbxRequestConfig;
                String str5;
                IncludeGrantedScopes includeGrantedScopes;
                if (sAuthParams != null) {
                    str = sAuthParams.getSAppKey();
                    str2 = sAuthParams.getSApiType();
                    str3 = sAuthParams.getSDesiredUid();
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                if (sAuthParams == null || (list = sAuthParams.getSAlreadyAuthedUids()) == null) {
                    list = xf0.f16260;
                }
                List<String> list2 = list;
                if (sAuthParams != null) {
                    String sSessionId = sAuthParams.getSSessionId();
                    TokenAccessType sTokenAccessType = sAuthParams.getSTokenAccessType();
                    str4 = sSessionId;
                    tokenAccessType = sTokenAccessType;
                    dbxRequestConfig = sAuthParams.getSRequestConfig();
                    dbxHost = sAuthParams.getSHost();
                    str5 = sAuthParams.getSScope();
                    includeGrantedScopes = sAuthParams.getSIncludeGrantedScopes();
                } else {
                    dbxHost = null;
                    str4 = null;
                    tokenAccessType = null;
                    dbxRequestConfig = null;
                    str5 = null;
                    includeGrantedScopes = null;
                }
                return new State(dbxHost, null, null, null, str, str2, str3, list2, str4, tokenAccessType, dbxRequestConfig, str5, includeGrantedScopes, 14, null);
            }
        }

        public State() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }

        public State(DbxHost dbxHost, Intent intent, DbxPKCEManager dbxPKCEManager, String str, String str2, String str3, String str4, List<String> list, String str5, TokenAccessType tokenAccessType, DbxRequestConfig dbxRequestConfig, String str6, IncludeGrantedScopes includeGrantedScopes) {
            dbxPKCEManager.getClass();
            list.getClass();
            this.mHost = dbxHost;
            this.result = intent;
            this.mPKCEManager = dbxPKCEManager;
            this.mAuthStateNonce = str;
            this.mAppKey = str2;
            this.mApiType = str3;
            this.mDesiredUid = str4;
            this.mAlreadyAuthedUids = list;
            this.mSessionId = str5;
            this.mTokenAccessType = tokenAccessType;
            this.mRequestConfig = dbxRequestConfig;
            this.mScope = str6;
            this.mIncludeGrantedScopes = includeGrantedScopes;
        }

        public /* synthetic */ State(DbxHost dbxHost, Intent intent, DbxPKCEManager dbxPKCEManager, String str, String str2, String str3, String str4, List list, String str5, TokenAccessType tokenAccessType, DbxRequestConfig dbxRequestConfig, String str6, IncludeGrantedScopes includeGrantedScopes, int i2, g10 g10Var) {
            this((i2 & 1) != 0 ? null : dbxHost, (i2 & 2) != 0 ? null : intent, (i2 & 4) != 0 ? new DbxPKCEManager() : dbxPKCEManager, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? xf0.f16260 : list, (i2 & Barcode.QR_CODE) != 0 ? null : str5, (i2 & 512) != 0 ? null : tokenAccessType, (i2 & Barcode.UPC_E) != 0 ? null : dbxRequestConfig, (i2 & 2048) != 0 ? null : str6, (i2 & 4096) != 0 ? null : includeGrantedScopes);
        }

        public static /* synthetic */ State copy$default(State state, DbxHost dbxHost, Intent intent, DbxPKCEManager dbxPKCEManager, String str, String str2, String str3, String str4, List list, String str5, TokenAccessType tokenAccessType, DbxRequestConfig dbxRequestConfig, String str6, IncludeGrantedScopes includeGrantedScopes, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dbxHost = state.mHost;
            }
            return state.copy(dbxHost, (i2 & 2) != 0 ? state.result : intent, (i2 & 4) != 0 ? state.mPKCEManager : dbxPKCEManager, (i2 & 8) != 0 ? state.mAuthStateNonce : str, (i2 & 16) != 0 ? state.mAppKey : str2, (i2 & 32) != 0 ? state.mApiType : str3, (i2 & 64) != 0 ? state.mDesiredUid : str4, (i2 & 128) != 0 ? state.mAlreadyAuthedUids : list, (i2 & Barcode.QR_CODE) != 0 ? state.mSessionId : str5, (i2 & 512) != 0 ? state.mTokenAccessType : tokenAccessType, (i2 & Barcode.UPC_E) != 0 ? state.mRequestConfig : dbxRequestConfig, (i2 & 2048) != 0 ? state.mScope : str6, (i2 & 4096) != 0 ? state.mIncludeGrantedScopes : includeGrantedScopes);
        }

        /* renamed from: component1, reason: from getter */
        public final DbxHost getMHost() {
            return this.mHost;
        }

        /* renamed from: component10, reason: from getter */
        public final TokenAccessType getMTokenAccessType() {
            return this.mTokenAccessType;
        }

        /* renamed from: component11, reason: from getter */
        public final DbxRequestConfig getMRequestConfig() {
            return this.mRequestConfig;
        }

        /* renamed from: component12, reason: from getter */
        public final String getMScope() {
            return this.mScope;
        }

        /* renamed from: component13, reason: from getter */
        public final IncludeGrantedScopes getMIncludeGrantedScopes() {
            return this.mIncludeGrantedScopes;
        }

        /* renamed from: component2, reason: from getter */
        public final Intent getResult() {
            return this.result;
        }

        /* renamed from: component3, reason: from getter */
        public final DbxPKCEManager getMPKCEManager() {
            return this.mPKCEManager;
        }

        /* renamed from: component4, reason: from getter */
        public final String getMAuthStateNonce() {
            return this.mAuthStateNonce;
        }

        /* renamed from: component5, reason: from getter */
        public final String getMAppKey() {
            return this.mAppKey;
        }

        /* renamed from: component6, reason: from getter */
        public final String getMApiType() {
            return this.mApiType;
        }

        /* renamed from: component7, reason: from getter */
        public final String getMDesiredUid() {
            return this.mDesiredUid;
        }

        public final List<String> component8() {
            return this.mAlreadyAuthedUids;
        }

        /* renamed from: component9, reason: from getter */
        public final String getMSessionId() {
            return this.mSessionId;
        }

        public final State copy(DbxHost mHost, Intent result, DbxPKCEManager mPKCEManager, String mAuthStateNonce, String mAppKey, String mApiType, String mDesiredUid, List<String> mAlreadyAuthedUids, String mSessionId, TokenAccessType mTokenAccessType, DbxRequestConfig mRequestConfig, String mScope, IncludeGrantedScopes mIncludeGrantedScopes) {
            mPKCEManager.getClass();
            mAlreadyAuthedUids.getClass();
            return new State(mHost, result, mPKCEManager, mAuthStateNonce, mAppKey, mApiType, mDesiredUid, mAlreadyAuthedUids, mSessionId, mTokenAccessType, mRequestConfig, mScope, mIncludeGrantedScopes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof State) {
                State state = (State) other;
                if (y21.m9980(this.mHost, state.mHost) && y21.m9980(this.result, state.result) && y21.m9980(this.mPKCEManager, state.mPKCEManager) && y21.m9980(this.mAuthStateNonce, state.mAuthStateNonce) && y21.m9980(this.mAppKey, state.mAppKey) && y21.m9980(this.mApiType, state.mApiType) && y21.m9980(this.mDesiredUid, state.mDesiredUid) && y21.m9980(this.mAlreadyAuthedUids, state.mAlreadyAuthedUids) && y21.m9980(this.mSessionId, state.mSessionId) && this.mTokenAccessType == state.mTokenAccessType && y21.m9980(this.mRequestConfig, state.mRequestConfig) && y21.m9980(this.mScope, state.mScope) && this.mIncludeGrantedScopes == state.mIncludeGrantedScopes) {
                    return true;
                }
            }
            return false;
        }

        public final List<String> getMAlreadyAuthedUids() {
            return this.mAlreadyAuthedUids;
        }

        public final String getMApiType() {
            return this.mApiType;
        }

        public final String getMAppKey() {
            return this.mAppKey;
        }

        public final String getMAuthStateNonce() {
            return this.mAuthStateNonce;
        }

        public final String getMDesiredUid() {
            return this.mDesiredUid;
        }

        public final DbxHost getMHost() {
            return this.mHost;
        }

        public final IncludeGrantedScopes getMIncludeGrantedScopes() {
            return this.mIncludeGrantedScopes;
        }

        public final DbxPKCEManager getMPKCEManager() {
            return this.mPKCEManager;
        }

        public final DbxRequestConfig getMRequestConfig() {
            return this.mRequestConfig;
        }

        public final String getMScope() {
            return this.mScope;
        }

        public final String getMSessionId() {
            return this.mSessionId;
        }

        public final TokenAccessType getMTokenAccessType() {
            return this.mTokenAccessType;
        }

        public final Intent getResult() {
            return this.result;
        }

        public int hashCode() {
            DbxHost dbxHost = this.mHost;
            int hashCode = (dbxHost == null ? 0 : dbxHost.hashCode()) * 31;
            Intent intent = this.result;
            int hashCode2 = (this.mPKCEManager.hashCode() + ((hashCode + (intent == null ? 0 : intent.hashCode())) * 31)) * 31;
            String str = this.mAuthStateNonce;
            int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.mAppKey;
            int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.mApiType;
            int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.mDesiredUid;
            int hashCode6 = (this.mAlreadyAuthedUids.hashCode() + ((hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
            String str5 = this.mSessionId;
            int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            TokenAccessType tokenAccessType = this.mTokenAccessType;
            int hashCode8 = (hashCode7 + (tokenAccessType == null ? 0 : tokenAccessType.hashCode())) * 31;
            DbxRequestConfig dbxRequestConfig = this.mRequestConfig;
            int hashCode9 = (hashCode8 + (dbxRequestConfig == null ? 0 : dbxRequestConfig.hashCode())) * 31;
            String str6 = this.mScope;
            int hashCode10 = (hashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
            IncludeGrantedScopes includeGrantedScopes = this.mIncludeGrantedScopes;
            return hashCode10 + (includeGrantedScopes != null ? includeGrantedScopes.hashCode() : 0);
        }

        public final void setMAlreadyAuthedUids(List<String> list) {
            list.getClass();
            this.mAlreadyAuthedUids = list;
        }

        public final void setMApiType(String str) {
            this.mApiType = str;
        }

        public final void setMAppKey(String str) {
            this.mAppKey = str;
        }

        public final void setMAuthStateNonce(String str) {
            this.mAuthStateNonce = str;
        }

        public final void setMDesiredUid(String str) {
            this.mDesiredUid = str;
        }

        public final void setMHost(DbxHost dbxHost) {
            this.mHost = dbxHost;
        }

        public final void setMIncludeGrantedScopes(IncludeGrantedScopes includeGrantedScopes) {
            this.mIncludeGrantedScopes = includeGrantedScopes;
        }

        public final void setMPKCEManager(DbxPKCEManager dbxPKCEManager) {
            dbxPKCEManager.getClass();
            this.mPKCEManager = dbxPKCEManager;
        }

        public final void setMRequestConfig(DbxRequestConfig dbxRequestConfig) {
            this.mRequestConfig = dbxRequestConfig;
        }

        public final void setMScope(String str) {
            this.mScope = str;
        }

        public final void setMSessionId(String str) {
            this.mSessionId = str;
        }

        public final void setMTokenAccessType(TokenAccessType tokenAccessType) {
            this.mTokenAccessType = tokenAccessType;
        }

        public final void setResult(Intent intent) {
            this.result = intent;
        }

        public String toString() {
            return "State(mHost=" + this.mHost + ", result=" + this.result + ", mPKCEManager=" + this.mPKCEManager + ", mAuthStateNonce=" + this.mAuthStateNonce + ", mAppKey=" + this.mAppKey + ", mApiType=" + this.mApiType + ", mDesiredUid=" + this.mDesiredUid + ", mAlreadyAuthedUids=" + this.mAlreadyAuthedUids + ", mSessionId=" + this.mSessionId + ", mTokenAccessType=" + this.mTokenAccessType + ", mRequestConfig=" + this.mRequestConfig + ", mScope=" + this.mScope + ", mIncludeGrantedScopes=" + this.mIncludeGrantedScopes + ')';
        }
    }
}
