package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public enum FileCommentNotificationPolicy {
    DISABLED,
    ENABLED,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.FileCommentNotificationPolicy$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$FileCommentNotificationPolicy;

        static {
            int[] iArr = new int[FileCommentNotificationPolicy.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$FileCommentNotificationPolicy = iArr;
            try {
                iArr[FileCommentNotificationPolicy.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FileCommentNotificationPolicy[FileCommentNotificationPolicy.ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<FileCommentNotificationPolicy> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FileCommentNotificationPolicy deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                hb1.m5791("Required field missing: .tag", f61Var);
                return null;
            }
            FileCommentNotificationPolicy fileCommentNotificationPolicy = "disabled".equals(readTag) ? FileCommentNotificationPolicy.DISABLED : "enabled".equals(readTag) ? FileCommentNotificationPolicy.ENABLED : FileCommentNotificationPolicy.OTHER;
            if (z) {
                return fileCommentNotificationPolicy;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return fileCommentNotificationPolicy;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FileCommentNotificationPolicy fileCommentNotificationPolicy, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$FileCommentNotificationPolicy[fileCommentNotificationPolicy.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? "other" : "enabled" : "disabled");
        }
    }
}
