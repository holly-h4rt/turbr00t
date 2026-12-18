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
public enum MembersSuspendError {
    USER_NOT_FOUND,
    USER_NOT_IN_TEAM,
    OTHER,
    SUSPEND_INACTIVE_USER,
    SUSPEND_LAST_ADMIN,
    TEAM_LICENSE_LIMIT;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersSuspendError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersSuspendError;

        static {
            int[] iArr = new int[MembersSuspendError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersSuspendError = iArr;
            try {
                iArr[MembersSuspendError.USER_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSuspendError[MembersSuspendError.USER_NOT_IN_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSuspendError[MembersSuspendError.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSuspendError[MembersSuspendError.SUSPEND_INACTIVE_USER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSuspendError[MembersSuspendError.SUSPEND_LAST_ADMIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSuspendError[MembersSuspendError.TEAM_LICENSE_LIMIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersSuspendError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersSuspendError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            MembersSuspendError membersSuspendError;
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
                    membersSuspendError = MembersSuspendError.USER_NOT_FOUND;
                } else if ("user_not_in_team".equals(readTag)) {
                    membersSuspendError = MembersSuspendError.USER_NOT_IN_TEAM;
                } else if ("other".equals(readTag)) {
                    membersSuspendError = MembersSuspendError.OTHER;
                } else if ("suspend_inactive_user".equals(readTag)) {
                    membersSuspendError = MembersSuspendError.SUSPEND_INACTIVE_USER;
                } else if ("suspend_last_admin".equals(readTag)) {
                    membersSuspendError = MembersSuspendError.SUSPEND_LAST_ADMIN;
                } else if ("team_license_limit".equals(readTag)) {
                    membersSuspendError = MembersSuspendError.TEAM_LICENSE_LIMIT;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return membersSuspendError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return membersSuspendError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersSuspendError membersSuspendError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersSuspendError[membersSuspendError.ordinal()]) {
                case 1:
                    str = "user_not_found";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "user_not_in_team";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "suspend_inactive_user";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "suspend_last_admin";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "team_license_limit";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(membersSuspendError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
