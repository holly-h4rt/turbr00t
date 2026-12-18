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
public enum GroupsPollError {
    INVALID_ASYNC_JOB_ID,
    INTERNAL_ERROR,
    OTHER,
    ACCESS_DENIED;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.GroupsPollError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$GroupsPollError;

        static {
            int[] iArr = new int[GroupsPollError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$GroupsPollError = iArr;
            try {
                iArr[GroupsPollError.INVALID_ASYNC_JOB_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupsPollError[GroupsPollError.INTERNAL_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupsPollError[GroupsPollError.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupsPollError[GroupsPollError.ACCESS_DENIED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GroupsPollError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupsPollError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupsPollError groupsPollError;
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
                if ("invalid_async_job_id".equals(readTag)) {
                    groupsPollError = GroupsPollError.INVALID_ASYNC_JOB_ID;
                } else if ("internal_error".equals(readTag)) {
                    groupsPollError = GroupsPollError.INTERNAL_ERROR;
                } else if ("other".equals(readTag)) {
                    groupsPollError = GroupsPollError.OTHER;
                } else if ("access_denied".equals(readTag)) {
                    groupsPollError = GroupsPollError.ACCESS_DENIED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return groupsPollError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return groupsPollError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupsPollError groupsPollError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupsPollError[groupsPollError.ordinal()];
            if (i2 == 1) {
                str = "invalid_async_job_id";
            } else if (i2 == 2) {
                str = "internal_error";
            } else if (i2 == 3) {
                str = "other";
            } else {
                if (i2 != 4) {
                    vk0.m9707(groupsPollError, "Unrecognized tag: ");
                    return;
                }
                str = "access_denied";
            }
            w51Var.mo5811(str);
        }
    }
}
