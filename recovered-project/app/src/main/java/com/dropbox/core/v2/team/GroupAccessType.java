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
public enum GroupAccessType {
    MEMBER,
    OWNER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.GroupAccessType$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$GroupAccessType;

        static {
            int[] iArr = new int[GroupAccessType.values().length];
            $SwitchMap$com$dropbox$core$v2$team$GroupAccessType = iArr;
            try {
                iArr[GroupAccessType.MEMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupAccessType[GroupAccessType.OWNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GroupAccessType> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupAccessType deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupAccessType groupAccessType;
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
                if ("member".equals(readTag)) {
                    groupAccessType = GroupAccessType.MEMBER;
                } else if ("owner".equals(readTag)) {
                    groupAccessType = GroupAccessType.OWNER;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return groupAccessType;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return groupAccessType;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupAccessType groupAccessType, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupAccessType[groupAccessType.ordinal()];
            if (i2 == 1) {
                str = "member";
            } else {
                if (i2 != 2) {
                    vk0.m9707(groupAccessType, "Unrecognized tag: ");
                    return;
                }
                str = "owner";
            }
            w51Var.mo5811(str);
        }
    }
}
