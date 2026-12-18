package com.dropbox.core.v2.paper;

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
public enum SharingPublicPolicyType {
    PEOPLE_WITH_LINK_CAN_EDIT,
    PEOPLE_WITH_LINK_CAN_VIEW_AND_COMMENT,
    INVITE_ONLY,
    DISABLED;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.paper.SharingPublicPolicyType$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$paper$SharingPublicPolicyType;

        static {
            int[] iArr = new int[SharingPublicPolicyType.values().length];
            $SwitchMap$com$dropbox$core$v2$paper$SharingPublicPolicyType = iArr;
            try {
                iArr[SharingPublicPolicyType.PEOPLE_WITH_LINK_CAN_EDIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$SharingPublicPolicyType[SharingPublicPolicyType.PEOPLE_WITH_LINK_CAN_VIEW_AND_COMMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$SharingPublicPolicyType[SharingPublicPolicyType.INVITE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$SharingPublicPolicyType[SharingPublicPolicyType.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SharingPublicPolicyType> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SharingPublicPolicyType deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            SharingPublicPolicyType sharingPublicPolicyType;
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
                if ("people_with_link_can_edit".equals(readTag)) {
                    sharingPublicPolicyType = SharingPublicPolicyType.PEOPLE_WITH_LINK_CAN_EDIT;
                } else if ("people_with_link_can_view_and_comment".equals(readTag)) {
                    sharingPublicPolicyType = SharingPublicPolicyType.PEOPLE_WITH_LINK_CAN_VIEW_AND_COMMENT;
                } else if ("invite_only".equals(readTag)) {
                    sharingPublicPolicyType = SharingPublicPolicyType.INVITE_ONLY;
                } else if ("disabled".equals(readTag)) {
                    sharingPublicPolicyType = SharingPublicPolicyType.DISABLED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return sharingPublicPolicyType;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return sharingPublicPolicyType;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SharingPublicPolicyType sharingPublicPolicyType, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$SharingPublicPolicyType[sharingPublicPolicyType.ordinal()];
            if (i2 == 1) {
                str = "people_with_link_can_edit";
            } else if (i2 == 2) {
                str = "people_with_link_can_view_and_comment";
            } else if (i2 == 3) {
                str = "invite_only";
            } else {
                if (i2 != 4) {
                    vk0.m9707(sharingPublicPolicyType, "Unrecognized tag: ");
                    return;
                }
                str = "disabled";
            }
            w51Var.mo5811(str);
        }
    }
}
