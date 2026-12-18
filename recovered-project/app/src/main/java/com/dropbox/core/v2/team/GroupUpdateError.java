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
public enum GroupUpdateError {
    GROUP_NOT_FOUND,
    OTHER,
    SYSTEM_MANAGED_GROUP_DISALLOWED,
    GROUP_NAME_ALREADY_USED,
    GROUP_NAME_INVALID,
    EXTERNAL_ID_ALREADY_IN_USE;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.GroupUpdateError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$GroupUpdateError;

        static {
            int[] iArr = new int[GroupUpdateError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$GroupUpdateError = iArr;
            try {
                iArr[GroupUpdateError.GROUP_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupUpdateError[GroupUpdateError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupUpdateError[GroupUpdateError.SYSTEM_MANAGED_GROUP_DISALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupUpdateError[GroupUpdateError.GROUP_NAME_ALREADY_USED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupUpdateError[GroupUpdateError.GROUP_NAME_INVALID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupUpdateError[GroupUpdateError.EXTERNAL_ID_ALREADY_IN_USE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GroupUpdateError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupUpdateError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupUpdateError groupUpdateError;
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
                    groupUpdateError = GroupUpdateError.GROUP_NOT_FOUND;
                } else if ("other".equals(readTag)) {
                    groupUpdateError = GroupUpdateError.OTHER;
                } else if ("system_managed_group_disallowed".equals(readTag)) {
                    groupUpdateError = GroupUpdateError.SYSTEM_MANAGED_GROUP_DISALLOWED;
                } else if ("group_name_already_used".equals(readTag)) {
                    groupUpdateError = GroupUpdateError.GROUP_NAME_ALREADY_USED;
                } else if ("group_name_invalid".equals(readTag)) {
                    groupUpdateError = GroupUpdateError.GROUP_NAME_INVALID;
                } else if ("external_id_already_in_use".equals(readTag)) {
                    groupUpdateError = GroupUpdateError.EXTERNAL_ID_ALREADY_IN_USE;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return groupUpdateError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return groupUpdateError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupUpdateError groupUpdateError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupUpdateError[groupUpdateError.ordinal()]) {
                case 1:
                    str = "group_not_found";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "system_managed_group_disallowed";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "group_name_already_used";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "group_name_invalid";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "external_id_already_in_use";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(groupUpdateError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
