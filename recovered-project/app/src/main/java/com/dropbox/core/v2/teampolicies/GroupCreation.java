package com.dropbox.core.v2.teampolicies;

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
/* loaded from: classes2.dex */
public enum GroupCreation {
    ADMINS_AND_MEMBERS,
    ADMINS_ONLY;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teampolicies.GroupCreation$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teampolicies$GroupCreation;

        static {
            int[] iArr = new int[GroupCreation.values().length];
            $SwitchMap$com$dropbox$core$v2$teampolicies$GroupCreation = iArr;
            try {
                iArr[GroupCreation.ADMINS_AND_MEMBERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teampolicies$GroupCreation[GroupCreation.ADMINS_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<GroupCreation> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupCreation deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupCreation groupCreation;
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
                if ("admins_and_members".equals(readTag)) {
                    groupCreation = GroupCreation.ADMINS_AND_MEMBERS;
                } else if ("admins_only".equals(readTag)) {
                    groupCreation = GroupCreation.ADMINS_ONLY;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return groupCreation;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return groupCreation;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupCreation groupCreation, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teampolicies$GroupCreation[groupCreation.ordinal()];
            if (i2 == 1) {
                str = "admins_and_members";
            } else {
                if (i2 != 2) {
                    vk0.m9707(groupCreation, "Unrecognized tag: ");
                    return;
                }
                str = "admins_only";
            }
            w51Var.mo5811(str);
        }
    }
}
