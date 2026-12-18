package com.dropbox.core.android.internal;

import com.dropbox.core.DbxPKCEManager;
import com.dropbox.core.IncludeGrantedScopes;
import com.dropbox.core.TokenAccessType;
import i.jk;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J3\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/dropbox/core/android/internal/QueryParamsUtil;", "", "()V", "createExtraQueryParams", "", "tokenAccessType", "Lcom/dropbox/core/TokenAccessType;", "scope", "includeGrantedScopes", "Lcom/dropbox/core/IncludeGrantedScopes;", "pkceManagerCodeChallenge", "createExtraQueryParams$android_release", "android_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class QueryParamsUtil {
    public static final QueryParamsUtil INSTANCE = new QueryParamsUtil();

    private QueryParamsUtil() {
    }

    public final String createExtraQueryParams$android_release(TokenAccessType tokenAccessType, String scope, IncludeGrantedScopes includeGrantedScopes, String pkceManagerCodeChallenge) {
        pkceManagerCodeChallenge.getClass();
        if (tokenAccessType == null) {
            jk.m6318("Extra Query Param should only be used in short live token flow.");
            return null;
        }
        Locale locale = Locale.US;
        String format = String.format(locale, "%s=%s&%s=%s&%s=%s&%s=%s", Arrays.copyOf(new Object[]{"code_challenge", pkceManagerCodeChallenge, "code_challenge_method", DbxPKCEManager.CODE_CHALLENGE_METHODS, "token_access_type", tokenAccessType.toString(), "response_type", "code"}, 8));
        if (scope != null) {
            format = format.concat(String.format(locale, "&%s=%s", Arrays.copyOf(new Object[]{"scope", scope}, 2)));
        }
        return includeGrantedScopes != null ? format.concat(String.format(locale, "&%s=%s", Arrays.copyOf(new Object[]{"include_granted_scopes", includeGrantedScopes.toString()}, 2))) : format;
    }
}
