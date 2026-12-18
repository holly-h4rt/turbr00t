package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.fileproperties.InvalidPropertyGroupError;
import com.dropbox.core.v2.files.UploadSessionLookupError;
import com.dropbox.core.v2.files.WriteError;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class UploadSessionFinishError {
    private Tag _tag;
    private UploadSessionLookupError lookupFailedValue;
    private WriteError pathValue;
    private InvalidPropertyGroupError propertiesErrorValue;
    public static final UploadSessionFinishError TOO_MANY_SHARED_FOLDER_TARGETS = new UploadSessionFinishError().withTag(Tag.TOO_MANY_SHARED_FOLDER_TARGETS);
    public static final UploadSessionFinishError TOO_MANY_WRITE_OPERATIONS = new UploadSessionFinishError().withTag(Tag.TOO_MANY_WRITE_OPERATIONS);
    public static final UploadSessionFinishError CONCURRENT_SESSION_DATA_NOT_ALLOWED = new UploadSessionFinishError().withTag(Tag.CONCURRENT_SESSION_DATA_NOT_ALLOWED);
    public static final UploadSessionFinishError CONCURRENT_SESSION_NOT_CLOSED = new UploadSessionFinishError().withTag(Tag.CONCURRENT_SESSION_NOT_CLOSED);
    public static final UploadSessionFinishError CONCURRENT_SESSION_MISSING_DATA = new UploadSessionFinishError().withTag(Tag.CONCURRENT_SESSION_MISSING_DATA);
    public static final UploadSessionFinishError PAYLOAD_TOO_LARGE = new UploadSessionFinishError().withTag(Tag.PAYLOAD_TOO_LARGE);
    public static final UploadSessionFinishError CONTENT_HASH_MISMATCH = new UploadSessionFinishError().withTag(Tag.CONTENT_HASH_MISMATCH);
    public static final UploadSessionFinishError OTHER = new UploadSessionFinishError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.UploadSessionFinishError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag = iArr;
            try {
                iArr[Tag.LOOKUP_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[Tag.PATH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[Tag.PROPERTIES_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[Tag.TOO_MANY_SHARED_FOLDER_TARGETS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[Tag.TOO_MANY_WRITE_OPERATIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[Tag.CONCURRENT_SESSION_DATA_NOT_ALLOWED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[Tag.CONCURRENT_SESSION_NOT_CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[Tag.CONCURRENT_SESSION_MISSING_DATA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[Tag.PAYLOAD_TOO_LARGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[Tag.CONTENT_HASH_MISMATCH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[Tag.OTHER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UploadSessionFinishError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UploadSessionFinishError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            UploadSessionFinishError uploadSessionFinishError;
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
            if ("lookup_failed".equals(readTag)) {
                StoneSerializer.expectField("lookup_failed", f61Var);
                uploadSessionFinishError = UploadSessionFinishError.lookupFailed(UploadSessionLookupError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("path".equals(readTag)) {
                StoneSerializer.expectField("path", f61Var);
                uploadSessionFinishError = UploadSessionFinishError.path(WriteError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("properties_error".equals(readTag)) {
                StoneSerializer.expectField("properties_error", f61Var);
                uploadSessionFinishError = UploadSessionFinishError.propertiesError(InvalidPropertyGroupError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                uploadSessionFinishError = "too_many_shared_folder_targets".equals(readTag) ? UploadSessionFinishError.TOO_MANY_SHARED_FOLDER_TARGETS : "too_many_write_operations".equals(readTag) ? UploadSessionFinishError.TOO_MANY_WRITE_OPERATIONS : "concurrent_session_data_not_allowed".equals(readTag) ? UploadSessionFinishError.CONCURRENT_SESSION_DATA_NOT_ALLOWED : "concurrent_session_not_closed".equals(readTag) ? UploadSessionFinishError.CONCURRENT_SESSION_NOT_CLOSED : "concurrent_session_missing_data".equals(readTag) ? UploadSessionFinishError.CONCURRENT_SESSION_MISSING_DATA : "payload_too_large".equals(readTag) ? UploadSessionFinishError.PAYLOAD_TOO_LARGE : "content_hash_mismatch".equals(readTag) ? UploadSessionFinishError.CONTENT_HASH_MISMATCH : UploadSessionFinishError.OTHER;
            }
            if (z) {
                return uploadSessionFinishError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return uploadSessionFinishError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UploadSessionFinishError uploadSessionFinishError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[uploadSessionFinishError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("lookup_failed", w51Var);
                    w51Var.mo5803("lookup_failed");
                    UploadSessionLookupError.Serializer.INSTANCE.serialize(uploadSessionFinishError.lookupFailedValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("path", w51Var);
                    w51Var.mo5803("path");
                    WriteError.Serializer.INSTANCE.serialize(uploadSessionFinishError.pathValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 3:
                    w51Var.mo5816();
                    writeTag("properties_error", w51Var);
                    w51Var.mo5803("properties_error");
                    InvalidPropertyGroupError.Serializer.INSTANCE.serialize(uploadSessionFinishError.propertiesErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 4:
                    str = "too_many_shared_folder_targets";
                    break;
                case 5:
                    str = "too_many_write_operations";
                    break;
                case 6:
                    str = "concurrent_session_data_not_allowed";
                    break;
                case 7:
                    str = "concurrent_session_not_closed";
                    break;
                case 8:
                    str = "concurrent_session_missing_data";
                    break;
                case 9:
                    str = "payload_too_large";
                    break;
                case 10:
                    str = "content_hash_mismatch";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        LOOKUP_FAILED,
        PATH,
        PROPERTIES_ERROR,
        TOO_MANY_SHARED_FOLDER_TARGETS,
        TOO_MANY_WRITE_OPERATIONS,
        CONCURRENT_SESSION_DATA_NOT_ALLOWED,
        CONCURRENT_SESSION_NOT_CLOSED,
        CONCURRENT_SESSION_MISSING_DATA,
        PAYLOAD_TOO_LARGE,
        CONTENT_HASH_MISMATCH,
        OTHER
    }

    private UploadSessionFinishError() {
    }

    public static UploadSessionFinishError lookupFailed(UploadSessionLookupError uploadSessionLookupError) {
        if (uploadSessionLookupError != null) {
            return new UploadSessionFinishError().withTagAndLookupFailed(Tag.LOOKUP_FAILED, uploadSessionLookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UploadSessionFinishError path(WriteError writeError) {
        if (writeError != null) {
            return new UploadSessionFinishError().withTagAndPath(Tag.PATH, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UploadSessionFinishError propertiesError(InvalidPropertyGroupError invalidPropertyGroupError) {
        if (invalidPropertyGroupError != null) {
            return new UploadSessionFinishError().withTagAndPropertiesError(Tag.PROPERTIES_ERROR, invalidPropertyGroupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UploadSessionFinishError withTag(Tag tag) {
        UploadSessionFinishError uploadSessionFinishError = new UploadSessionFinishError();
        uploadSessionFinishError._tag = tag;
        return uploadSessionFinishError;
    }

    private UploadSessionFinishError withTagAndLookupFailed(Tag tag, UploadSessionLookupError uploadSessionLookupError) {
        UploadSessionFinishError uploadSessionFinishError = new UploadSessionFinishError();
        uploadSessionFinishError._tag = tag;
        uploadSessionFinishError.lookupFailedValue = uploadSessionLookupError;
        return uploadSessionFinishError;
    }

    private UploadSessionFinishError withTagAndPath(Tag tag, WriteError writeError) {
        UploadSessionFinishError uploadSessionFinishError = new UploadSessionFinishError();
        uploadSessionFinishError._tag = tag;
        uploadSessionFinishError.pathValue = writeError;
        return uploadSessionFinishError;
    }

    private UploadSessionFinishError withTagAndPropertiesError(Tag tag, InvalidPropertyGroupError invalidPropertyGroupError) {
        UploadSessionFinishError uploadSessionFinishError = new UploadSessionFinishError();
        uploadSessionFinishError._tag = tag;
        uploadSessionFinishError.propertiesErrorValue = invalidPropertyGroupError;
        return uploadSessionFinishError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UploadSessionFinishError)) {
            UploadSessionFinishError uploadSessionFinishError = (UploadSessionFinishError) obj;
            Tag tag = this._tag;
            if (tag == uploadSessionFinishError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishError$Tag[tag.ordinal()]) {
                    case 1:
                        UploadSessionLookupError uploadSessionLookupError = this.lookupFailedValue;
                        UploadSessionLookupError uploadSessionLookupError2 = uploadSessionFinishError.lookupFailedValue;
                        if (uploadSessionLookupError == uploadSessionLookupError2 || uploadSessionLookupError.equals(uploadSessionLookupError2)) {
                            return true;
                        }
                        break;
                    case 2:
                        WriteError writeError = this.pathValue;
                        WriteError writeError2 = uploadSessionFinishError.pathValue;
                        if (writeError == writeError2 || writeError.equals(writeError2)) {
                            return true;
                        }
                        break;
                    case 3:
                        InvalidPropertyGroupError invalidPropertyGroupError = this.propertiesErrorValue;
                        InvalidPropertyGroupError invalidPropertyGroupError2 = uploadSessionFinishError.propertiesErrorValue;
                        if (invalidPropertyGroupError == invalidPropertyGroupError2 || invalidPropertyGroupError.equals(invalidPropertyGroupError2)) {
                            return true;
                        }
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        return true;
                }
            }
        }
        return false;
    }

    public UploadSessionLookupError getLookupFailedValue() {
        Tag tag = this._tag;
        if (tag == Tag.LOOKUP_FAILED) {
            return this.lookupFailedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.LOOKUP_FAILED, but was Tag.");
        return null;
    }

    public WriteError getPathValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH) {
            return this.pathValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public InvalidPropertyGroupError getPropertiesErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.PROPERTIES_ERROR) {
            return this.propertiesErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PROPERTIES_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.lookupFailedValue, this.pathValue, this.propertiesErrorValue});
    }

    public boolean isConcurrentSessionDataNotAllowed() {
        return this._tag == Tag.CONCURRENT_SESSION_DATA_NOT_ALLOWED;
    }

    public boolean isConcurrentSessionMissingData() {
        return this._tag == Tag.CONCURRENT_SESSION_MISSING_DATA;
    }

    public boolean isConcurrentSessionNotClosed() {
        return this._tag == Tag.CONCURRENT_SESSION_NOT_CLOSED;
    }

    public boolean isContentHashMismatch() {
        return this._tag == Tag.CONTENT_HASH_MISMATCH;
    }

    public boolean isLookupFailed() {
        return this._tag == Tag.LOOKUP_FAILED;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public boolean isPayloadTooLarge() {
        return this._tag == Tag.PAYLOAD_TOO_LARGE;
    }

    public boolean isPropertiesError() {
        return this._tag == Tag.PROPERTIES_ERROR;
    }

    public boolean isTooManySharedFolderTargets() {
        return this._tag == Tag.TOO_MANY_SHARED_FOLDER_TARGETS;
    }

    public boolean isTooManyWriteOperations() {
        return this._tag == Tag.TOO_MANY_WRITE_OPERATIONS;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
