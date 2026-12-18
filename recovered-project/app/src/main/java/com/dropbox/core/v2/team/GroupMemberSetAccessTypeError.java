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
public enum GroupMemberSetAccessTypeError {
    GROUP_NOT_FOUND,
    OTHER,
    SYSTEM_MANAGED_GROUP_DISALLOWED,
    MEMBER_NOT_IN_GROUP,
    USER_CANNOT_BE_MANAGER_OF_COMPANY_MANAGED_GROUP;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.GroupMemberSetAccessTypeError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$GroupMemberSetAccessTypeError;

        static {
            int[] iArr = new int[GroupMemberSetAccessTypeError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$GroupMemberSetAccessTypeError = iArr;
            try {
                iArr[GroupMemberSetAccessTypeError.GROUP_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMemberSetAccessTypeError[GroupMemberSetAccessTypeError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMemberSetAccessTypeError[GroupMemberSetAccessTypeError.SYSTEM_MANAGED_GROUP_DISALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMemberSetAccessTypeError[GroupMemberSetAccessTypeError.MEMBER_NOT_IN_GROUP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMemberSetAccessTypeError[GroupMemberSetAccessTypeError.USER_CANNOT_BE_MANAGER_OF_COMPANY_MANAGED_GROUP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GroupMemberSetAccessTypeError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupMemberSetAccessTypeError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupMemberSetAccessTypeError groupMemberSetAccessTypeError;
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
                if ("group_not_found".equals(readTag)) {
                    groupMemberSetAccessTypeError = GroupMemberSetAccessTypeError.GROUP_NOT_FOUND;
                } else if ("other".equals(readTag)) {
                    groupMemberSetAccessTypeError = GroupMemberSetAccessTypeError.OTHER;
                } else if ("system_managed_group_disallowed".equals(readTag)) {
                    groupMemberSetAccessTypeError = GroupMemberSetAccessTypeError.SYSTEM_MANAGED_GROUP_DISALLOWED;
                } else if ("member_not_in_group".equals(readTag)) {
                    groupMemberSetAccessTypeError = GroupMemberSetAccessTypeError.MEMBER_NOT_IN_GROUP;
                } else if ("user_cannot_be_manager_of_company_managed_group".equals(readTag)) {
                    groupMemberSetAccessTypeError = GroupMemberSetAccessTypeError.USER_CANNOT_BE_MANAGER_OF_COMPANY_MANAGED_GROUP;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return groupMemberSetAccessTypeError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return groupMemberSetAccessTypeError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupMemberSetAccessTypeError groupMemberSetAccessTypeError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupMemberSetAccessTypeError[groupMemberSetAccessTypeError.ordinal()];
            if (i2 == 1) {
                str = "group_not_found";
            } else if (i2 == 2) {
                str = "other";
            } else if (i2 == 3) {
                str = "system_managed_group_disallowed";
            } else if (i2 == 4) {
                str = "member_not_in_group";
            } else {
                if (i2 != 5) {
                    vk0.m9707(groupMemberSetAccessTypeError, "Unrecognized tag: ");
                    return;
                }
                str = "user_cannot_be_manager_of_company_managed_group";
            }
            w51Var.mo5811(str);
        }
    }
}
