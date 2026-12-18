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
public enum DeleteFileRequestError {
    DISABLED_FOR_TEAM,
    OTHER,
    NOT_FOUND,
    NOT_A_FOLDER,
    APP_LACKS_ACCESS,
    NO_PERMISSION,
    EMAIL_UNVERIFIED,
    VALIDATION_ERROR,
    FILE_REQUEST_OPEN;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.filerequests.DeleteFileRequestError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError;

        static {
            int[] iArr = new int[DeleteFileRequestError.values().length];
            $SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError = iArr;
            try {
                iArr[DeleteFileRequestError.DISABLED_FOR_TEAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError[DeleteFileRequestError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError[DeleteFileRequestError.NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError[DeleteFileRequestError.NOT_A_FOLDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError[DeleteFileRequestError.APP_LACKS_ACCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError[DeleteFileRequestError.NO_PERMISSION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError[DeleteFileRequestError.EMAIL_UNVERIFIED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError[DeleteFileRequestError.VALIDATION_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError[DeleteFileRequestError.FILE_REQUEST_OPEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<DeleteFileRequestError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DeleteFileRequestError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            DeleteFileRequestError deleteFileRequestError;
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
                    deleteFileRequestError = DeleteFileRequestError.DISABLED_FOR_TEAM;
                } else if ("other".equals(readTag)) {
                    deleteFileRequestError = DeleteFileRequestError.OTHER;
                } else if ("not_found".equals(readTag)) {
                    deleteFileRequestError = DeleteFileRequestError.NOT_FOUND;
                } else if ("not_a_folder".equals(readTag)) {
                    deleteFileRequestError = DeleteFileRequestError.NOT_A_FOLDER;
                } else if ("app_lacks_access".equals(readTag)) {
                    deleteFileRequestError = DeleteFileRequestError.APP_LACKS_ACCESS;
                } else if ("no_permission".equals(readTag)) {
                    deleteFileRequestError = DeleteFileRequestError.NO_PERMISSION;
                } else if ("email_unverified".equals(readTag)) {
                    deleteFileRequestError = DeleteFileRequestError.EMAIL_UNVERIFIED;
                } else if ("validation_error".equals(readTag)) {
                    deleteFileRequestError = DeleteFileRequestError.VALIDATION_ERROR;
                } else if ("file_request_open".equals(readTag)) {
                    deleteFileRequestError = DeleteFileRequestError.FILE_REQUEST_OPEN;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return deleteFileRequestError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return deleteFileRequestError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(DeleteFileRequestError deleteFileRequestError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$filerequests$DeleteFileRequestError[deleteFileRequestError.ordinal()]) {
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
                case 9:
                    str = "file_request_open";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(deleteFileRequestError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
