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
public enum GroupDeleteError {
    GROUP_NOT_FOUND,
    OTHER,
    SYSTEM_MANAGED_GROUP_DISALLOWED,
    GROUP_ALREADY_DELETED;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.GroupDeleteError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$GroupDeleteError;

        static {
            int[] iArr = new int[GroupDeleteError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$GroupDeleteError = iArr;
            try {
                iArr[GroupDeleteError.GROUP_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupDeleteError[GroupDeleteError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupDeleteError[GroupDeleteError.SYSTEM_MANAGED_GROUP_DISALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupDeleteError[GroupDeleteError.GROUP_ALREADY_DELETED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GroupDeleteError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupDeleteError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupDeleteError groupDeleteError;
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
                    groupDeleteError = GroupDeleteError.GROUP_NOT_FOUND;
                } else if ("other".equals(readTag)) {
                    groupDeleteError = GroupDeleteError.OTHER;
                } else if ("system_managed_group_disallowed".equals(readTag)) {
                    groupDeleteError = GroupDeleteError.SYSTEM_MANAGED_GROUP_DISALLOWED;
                } else if ("group_already_deleted".equals(readTag)) {
                    groupDeleteError = GroupDeleteError.GROUP_ALREADY_DELETED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return groupDeleteError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return groupDeleteError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupDeleteError groupDeleteError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupDeleteError[groupDeleteError.ordinal()];
            if (i2 == 1) {
                str = "group_not_found";
            } else if (i2 == 2) {
                str = "other";
            } else if (i2 == 3) {
                str = "system_managed_group_disallowed";
            } else {
                if (i2 != 4) {
                    vk0.m9707(groupDeleteError, "Unrecognized tag: ");
                    return;
                }
                str = "group_already_deleted";
            }
            w51Var.mo5811(str);
        }
    }
}
