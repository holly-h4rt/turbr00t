package com.dropbox.core.v2.filerequests;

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
public enum DeleteAllClosedFileRequestsError {
    DISABLED_FOR_TEAM,
    OTHER,
    NOT_FOUND,
    NOT_A_FOLDER,
    APP_LACKS_ACCESS,
    NO_PERMISSION,
    EMAIL_UNVERIFIED,
    VALIDATION_ERROR;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.filerequests.DeleteAllClosedFileRequestsError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$filerequests$DeleteAllClosedFileRequestsError;

        static {
            int[] iArr = new int[DeleteAllClosedFileRequestsError.values().length];
            $SwitchMap$com$dropbox$core$v2$filerequests$DeleteAllClosedFileRequestsError = iArr;
            try {
                iArr[DeleteAllClosedFileRequestsError.DISABLED_FOR_TEAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteAllClosedFileRequestsError[DeleteAllClosedFileRequestsError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteAllClosedFileRequestsError[DeleteAllClosedFileRequestsError.NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteAllClosedFileRequestsError[DeleteAllClosedFileRequestsError.NOT_A_FOLDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteAllClosedFileRequestsError[DeleteAllClosedFileRequestsError.APP_LACKS_ACCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteAllClosedFileRequestsError[DeleteAllClosedFileRequestsError.NO_PERMISSION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteAllClosedFileRequestsError[DeleteAllClosedFileRequestsError.EMAIL_UNVERIFIED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteAllClosedFileRequestsError[DeleteAllClosedFileRequestsError.VALIDATION_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<DeleteAllClosedFileRequestsError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DeleteAllClosedFileRequestsError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            DeleteAllClosedFileRequestsError deleteAllClosedFileRequestsError;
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
                if ("disabled_for_team".equals(readTag)) {
                    deleteAllClosedFileRequestsError = DeleteAllClosedFileRequestsError.DISABLED_FOR_TEAM;
                } else if ("other".equals(readTag)) {
                    deleteAllClosedFileRequestsError = DeleteAllClosedFileRequestsError.OTHER;
                } else if ("not_found".equals(readTag)) {
                    deleteAllClosedFileRequestsError = DeleteAllClosedFileRequestsError.NOT_FOUND;
                } else if ("not_a_folder".equals(readTag)) {
                    deleteAllClosedFileRequestsError = DeleteAllClosedFileRequestsError.NOT_A_FOLDER;
                } else if ("app_lacks_access".equals(readTag)) {
                    deleteAllClosedFileRequestsError = DeleteAllClosedFileRequestsError.APP_LACKS_ACCESS;
                } else if ("no_permission".equals(readTag)) {
                    deleteAllClosedFileRequestsError = DeleteAllClosedFileRequestsError.NO_PERMISSION;
                } else if ("email_unverified".equals(readTag)) {
                    deleteAllClosedFileRequestsError = DeleteAllClosedFileRequestsError.EMAIL_UNVERIFIED;
                } else if ("validation_error".equals(readTag)) {
                    deleteAllClosedFileRequestsError = DeleteAllClosedFileRequestsError.VALIDATION_ERROR;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return deleteAllClosedFileRequestsError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return deleteAllClosedFileRequestsError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(DeleteAllClosedFileRequestsError deleteAllClosedFileRequestsError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$filerequests$DeleteAllClosedFileRequestsError[deleteAllClosedFileRequestsError.ordinal()]) {
                case 1:
                    str = "disabled_for_team";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "not_found";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "not_a_folder";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "app_lacks_access";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "no_permission";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "email_unverified";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "validation_error";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(deleteAllClosedFileRequestsError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
