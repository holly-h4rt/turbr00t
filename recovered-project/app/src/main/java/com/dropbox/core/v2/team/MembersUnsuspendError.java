package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.vk0;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum MembersUnsuspendError {
    USER_NOT_FOUND,
    USER_NOT_IN_TEAM,
    OTHER,
    UNSUSPEND_NON_SUSPENDED_MEMBER,
    TEAM_LICENSE_LIMIT;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersUnsuspendError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersUnsuspendError;

        static {
            int[] iArr = new int[MembersUnsuspendError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersUnsuspendError = iArr;
            try {
                iArr[MembersUnsuspendError.USER_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersUnsuspendError[MembersUnsuspendError.USER_NOT_IN_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersUnsuspendError[MembersUnsuspendError.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersUnsuspendError[MembersUnsuspendError.UNSUSPEND_NON_SUSPENDED_MEMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersUnsuspendError[MembersUnsuspendError.TEAM_LICENSE_LIMIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersUnsuspendError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersUnsuspendError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            MembersUnsuspendError membersUnsuspendError;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag != null) {
                if ("user_not_found".equals(readTag)) {
                    membersUnsuspendError = MembersUnsuspendError.USER_NOT_FOUND;
                } else if ("user_not_in_team".equals(readTag)) {
                    membersUnsuspendError = MembersUnsuspendError.USER_NOT_IN_TEAM;
                } else if ("other".equals(readTag)) {
                    membersUnsuspendError = MembersUnsuspendError.OTHER;
                } else if ("unsuspend_non_suspended_member".equals(readTag)) {
                    membersUnsuspendError = MembersUnsuspendError.UNSUSPEND_NON_SUSPENDED_MEMBER;
                } else if ("team_license_limit".equals(readTag)) {
                    membersUnsuspendError = MembersUnsuspendError.TEAM_LICENSE_LIMIT;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return membersUnsuspendError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return membersUnsuspendError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersUnsuspendError membersUnsuspendError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersUnsuspendError[membersUnsuspendError.ordinal()];
            if (i2 == 1) {
                str = "user_not_found";
            } else if (i2 == 2) {
                str = "user_not_in_team";
            } else if (i2 == 3) {
                str = "other";
            } else if (i2 == 4) {
                str = "unsuspend_non_suspended_member";
            } else {
                if (i2 != 5) {
                    vk0.m9707(membersUnsuspendError, "Unrecognized tag: ");
                    return;
                }
                str = "team_license_limit";
            }
            w51Var.mo5811(str);
        }
    }
}
