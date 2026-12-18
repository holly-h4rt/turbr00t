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
public enum MembersRecoverError {
    USER_NOT_FOUND,
    USER_UNRECOVERABLE,
    USER_NOT_IN_TEAM,
    TEAM_LICENSE_LIMIT,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersRecoverError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersRecoverError;

        static {
            int[] iArr = new int[MembersRecoverError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersRecoverError = iArr;
            try {
                iArr[MembersRecoverError.USER_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRecoverError[MembersRecoverError.USER_UNRECOVERABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRecoverError[MembersRecoverError.USER_NOT_IN_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRecoverError[MembersRecoverError.TEAM_LICENSE_LIMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersRecoverError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersRecoverError deserialize(f61 f61Var) {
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
            MembersRecoverError membersRecoverError = "user_not_found".equals(readTag) ? MembersRecoverError.USER_NOT_FOUND : "user_unrecoverable".equals(readTag) ? MembersRecoverError.USER_UNRECOVERABLE : "user_not_in_team".equals(readTag) ? MembersRecoverError.USER_NOT_IN_TEAM : "team_license_limit".equals(readTag) ? MembersRecoverError.TEAM_LICENSE_LIMIT : MembersRecoverError.OTHER;
            if (z) {
                return membersRecoverError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return membersRecoverError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersRecoverError membersRecoverError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersRecoverError[membersRecoverError.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "team_license_limit" : "user_not_in_team" : "user_unrecoverable" : "user_not_found");
        }
    }
}
