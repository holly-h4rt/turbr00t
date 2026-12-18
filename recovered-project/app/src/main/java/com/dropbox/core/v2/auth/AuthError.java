package com.dropbox.core.v2.auth;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.auth.TokenScopeError;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AuthError {
    private Tag _tag;
    private TokenScopeError missingScopeValue;
    public static final AuthError INVALID_ACCESS_TOKEN = new AuthError().withTag(Tag.INVALID_ACCESS_TOKEN);
    public static final AuthError INVALID_SELECT_USER = new AuthError().withTag(Tag.INVALID_SELECT_USER);
    public static final AuthError INVALID_SELECT_ADMIN = new AuthError().withTag(Tag.INVALID_SELECT_ADMIN);
    public static final AuthError USER_SUSPENDED = new AuthError().withTag(Tag.USER_SUSPENDED);
    public static final AuthError EXPIRED_ACCESS_TOKEN = new AuthError().withTag(Tag.EXPIRED_ACCESS_TOKEN);
    public static final AuthError ROUTE_ACCESS_DENIED = new AuthError().withTag(Tag.ROUTE_ACCESS_DENIED);
    public static final AuthError OTHER = new AuthError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.auth.AuthError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag = iArr;
            try {
                iArr[Tag.INVALID_ACCESS_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag[Tag.INVALID_SELECT_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag[Tag.INVALID_SELECT_ADMIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag[Tag.USER_SUSPENDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag[Tag.EXPIRED_ACCESS_TOKEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag[Tag.MISSING_SCOPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag[Tag.ROUTE_ACCESS_DENIED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag[Tag.OTHER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<AuthError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AuthError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                hb1.m5791("Required field missing: .tag", f61Var);
                return null;
            }
            AuthError missingScope = "invalid_access_token".equals(readTag) ? AuthError.INVALID_ACCESS_TOKEN : "invalid_select_user".equals(readTag) ? AuthError.INVALID_SELECT_USER : "invalid_select_admin".equals(readTag) ? AuthError.INVALID_SELECT_ADMIN : "user_suspended".equals(readTag) ? AuthError.USER_SUSPENDED : "expired_access_token".equals(readTag) ? AuthError.EXPIRED_ACCESS_TOKEN : "missing_scope".equals(readTag) ? AuthError.missingScope(TokenScopeError.Serializer.INSTANCE.deserialize(f61Var, true)) : "route_access_denied".equals(readTag) ? AuthError.ROUTE_ACCESS_DENIED : AuthError.OTHER;
            if (z) {
                return missingScope;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return missingScope;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AuthError authError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag[authError.tag().ordinal()]) {
                case 1:
                    str = "invalid_access_token";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "invalid_select_user";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "invalid_select_admin";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "user_suspended";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "expired_access_token";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    w51Var.mo5816();
                    writeTag("missing_scope", w51Var);
                    TokenScopeError.Serializer.INSTANCE.serialize(authError.missingScopeValue, w51Var, true);
                    w51Var.mo5798();
                    return;
                case 7:
                    str = "route_access_denied";
                    w51Var.mo5811(str);
                    return;
                default:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        INVALID_ACCESS_TOKEN,
        INVALID_SELECT_USER,
        INVALID_SELECT_ADMIN,
        USER_SUSPENDED,
        EXPIRED_ACCESS_TOKEN,
        MISSING_SCOPE,
        ROUTE_ACCESS_DENIED,
        OTHER
    }

    private AuthError() {
    }

    public static AuthError missingScope(TokenScopeError tokenScopeError) {
        if (tokenScopeError != null) {
            return new AuthError().withTagAndMissingScope(Tag.MISSING_SCOPE, tokenScopeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private AuthError withTag(Tag tag) {
        AuthError authError = new AuthError();
        authError._tag = tag;
        return authError;
    }

    private AuthError withTagAndMissingScope(Tag tag, TokenScopeError tokenScopeError) {
        AuthError authError = new AuthError();
        authError._tag = tag;
        authError.missingScopeValue = tokenScopeError;
        return authError;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof AuthError)) {
            AuthError authError = (AuthError) obj;
            Tag tag = this._tag;
            if (tag == authError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$auth$AuthError$Tag[tag.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                    case 8:
                        return true;
                    case 6:
                        TokenScopeError tokenScopeError = this.missingScopeValue;
                        TokenScopeError tokenScopeError2 = authError.missingScopeValue;
                        if (tokenScopeError == tokenScopeError2 || tokenScopeError.equals(tokenScopeError2)) {
                            return true;
                        }
                        break;
                    default:
                        return false;
                }
            }
        }
        return false;
    }

    public TokenScopeError getMissingScopeValue() {
        Tag tag = this._tag;
        if (tag == Tag.MISSING_SCOPE) {
            return this.missingScopeValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.MISSING_SCOPE, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.missingScopeValue});
    }

    public boolean isExpiredAccessToken() {
        return this._tag == Tag.EXPIRED_ACCESS_TOKEN;
    }

    public boolean isInvalidAccessToken() {
        return this._tag == Tag.INVALID_ACCESS_TOKEN;
    }

    public boolean isInvalidSelectAdmin() {
        return this._tag == Tag.INVALID_SELECT_ADMIN;
    }

    public boolean isInvalidSelectUser() {
        return this._tag == Tag.INVALID_SELECT_USER;
    }

    public boolean isMissingScope() {
        return this._tag == Tag.MISSING_SCOPE;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isRouteAccessDenied() {
        return this._tag == Tag.ROUTE_ACCESS_DENIED;
    }

    public boolean isUserSuspended() {
        return this._tag == Tag.USER_SUSPENDED;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
