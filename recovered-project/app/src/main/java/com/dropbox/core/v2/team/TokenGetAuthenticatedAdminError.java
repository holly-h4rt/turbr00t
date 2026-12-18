package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum TokenGetAuthenticatedAdminError {
    MAPPING_NOT_FOUND,
    ADMIN_NOT_ACTIVE,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.TokenGetAuthenticatedAdminError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$TokenGetAuthenticatedAdminError;

        static {
            int[] iArr = new int[TokenGetAuthenticatedAdminError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$TokenGetAuthenticatedAdminError = iArr;
            try {
                iArr[TokenGetAuthenticatedAdminError.MAPPING_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TokenGetAuthenticatedAdminError[TokenGetAuthenticatedAdminError.ADMIN_NOT_ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TokenGetAuthenticatedAdminError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TokenGetAuthenticatedAdminError deserialize(f61 f61Var) {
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
            TokenGetAuthenticatedAdminError tokenGetAuthenticatedAdminError = "mapping_not_found".equals(readTag) ? TokenGetAuthenticatedAdminError.MAPPING_NOT_FOUND : "admin_not_active".equals(readTag) ? TokenGetAuthenticatedAdminError.ADMIN_NOT_ACTIVE : TokenGetAuthenticatedAdminError.OTHER;
            if (z) {
                return tokenGetAuthenticatedAdminError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return tokenGetAuthenticatedAdminError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TokenGetAuthenticatedAdminError tokenGetAuthenticatedAdminError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TokenGetAuthenticatedAdminError[tokenGetAuthenticatedAdminError.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? "other" : "admin_not_active" : "mapping_not_found");
        }
    }
}
