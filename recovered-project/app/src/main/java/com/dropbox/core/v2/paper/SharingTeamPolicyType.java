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
public enum SharingTeamPolicyType {
    PEOPLE_WITH_LINK_CAN_EDIT,
    PEOPLE_WITH_LINK_CAN_VIEW_AND_COMMENT,
    INVITE_ONLY;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.paper.SharingTeamPolicyType$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$paper$SharingTeamPolicyType;

        static {
            int[] iArr = new int[SharingTeamPolicyType.values().length];
            $SwitchMap$com$dropbox$core$v2$paper$SharingTeamPolicyType = iArr;
            try {
                iArr[SharingTeamPolicyType.PEOPLE_WITH_LINK_CAN_EDIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$SharingTeamPolicyType[SharingTeamPolicyType.PEOPLE_WITH_LINK_CAN_VIEW_AND_COMMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$SharingTeamPolicyType[SharingTeamPolicyType.INVITE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SharingTeamPolicyType> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SharingTeamPolicyType deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            SharingTeamPolicyType sharingTeamPolicyType;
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
                    sharingTeamPolicyType = SharingTeamPolicyType.PEOPLE_WITH_LINK_CAN_EDIT;
                } else if ("people_with_link_can_view_and_comment".equals(readTag)) {
                    sharingTeamPolicyType = SharingTeamPolicyType.PEOPLE_WITH_LINK_CAN_VIEW_AND_COMMENT;
                } else if ("invite_only".equals(readTag)) {
                    sharingTeamPolicyType = SharingTeamPolicyType.INVITE_ONLY;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return sharingTeamPolicyType;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return sharingTeamPolicyType;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SharingTeamPolicyType sharingTeamPolicyType, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$SharingTeamPolicyType[sharingTeamPolicyType.ordinal()];
            if (i2 == 1) {
                str = "people_with_link_can_edit";
            } else if (i2 == 2) {
                str = "people_with_link_can_view_and_comment";
            } else {
                if (i2 != 3) {
                    vk0.m9707(sharingTeamPolicyType, "Unrecognized tag: ");
                    return;
                }
                str = "invite_only";
            }
            w51Var.mo5811(str);
        }
    }
}
