package com.dropbox.core.v2.teamlog;

import com.dropbox.core.oauth.DbxOAuthError;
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
public enum ExternalDriveBackupStatus {
    BROKEN,
    CREATED,
    CREATED_OR_BROKEN,
    DELETED,
    EMPTY,
    UNKNOWN,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.ExternalDriveBackupStatus$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$ExternalDriveBackupStatus;

        static {
            int[] iArr = new int[ExternalDriveBackupStatus.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$ExternalDriveBackupStatus = iArr;
            try {
                iArr[ExternalDriveBackupStatus.BROKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ExternalDriveBackupStatus[ExternalDriveBackupStatus.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ExternalDriveBackupStatus[ExternalDriveBackupStatus.CREATED_OR_BROKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ExternalDriveBackupStatus[ExternalDriveBackupStatus.DELETED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ExternalDriveBackupStatus[ExternalDriveBackupStatus.EMPTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ExternalDriveBackupStatus[ExternalDriveBackupStatus.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<ExternalDriveBackupStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ExternalDriveBackupStatus deserialize(f61 f61Var) {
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
            ExternalDriveBackupStatus externalDriveBackupStatus = "broken".equals(readTag) ? ExternalDriveBackupStatus.BROKEN : "created".equals(readTag) ? ExternalDriveBackupStatus.CREATED : "created_or_broken".equals(readTag) ? ExternalDriveBackupStatus.CREATED_OR_BROKEN : "deleted".equals(readTag) ? ExternalDriveBackupStatus.DELETED : "empty".equals(readTag) ? ExternalDriveBackupStatus.EMPTY : DbxOAuthError.UNKNOWN.equals(readTag) ? ExternalDriveBackupStatus.UNKNOWN : ExternalDriveBackupStatus.OTHER;
            if (z) {
                return externalDriveBackupStatus;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return externalDriveBackupStatus;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ExternalDriveBackupStatus externalDriveBackupStatus, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$ExternalDriveBackupStatus[externalDriveBackupStatus.ordinal()]) {
                case 1:
                    str = "broken";
                    break;
                case 2:
                    str = "created";
                    break;
                case 3:
                    str = "created_or_broken";
                    break;
                case 4:
                    str = "deleted";
                    break;
                case 5:
                    str = "empty";
                    break;
                case 6:
                    str = DbxOAuthError.UNKNOWN;
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
