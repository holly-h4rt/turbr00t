package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.UploadSessionOffsetError;
import i.ab2;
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
public final class UploadSessionAppendError {
    private Tag _tag;
    private UploadSessionOffsetError incorrectOffsetValue;
    public static final UploadSessionAppendError NOT_FOUND = new UploadSessionAppendError().withTag(Tag.NOT_FOUND);
    public static final UploadSessionAppendError CLOSED = new UploadSessionAppendError().withTag(Tag.CLOSED);
    public static final UploadSessionAppendError NOT_CLOSED = new UploadSessionAppendError().withTag(Tag.NOT_CLOSED);
    public static final UploadSessionAppendError TOO_LARGE = new UploadSessionAppendError().withTag(Tag.TOO_LARGE);
    public static final UploadSessionAppendError CONCURRENT_SESSION_INVALID_OFFSET = new UploadSessionAppendError().withTag(Tag.CONCURRENT_SESSION_INVALID_OFFSET);
    public static final UploadSessionAppendError CONCURRENT_SESSION_INVALID_DATA_SIZE = new UploadSessionAppendError().withTag(Tag.CONCURRENT_SESSION_INVALID_DATA_SIZE);
    public static final UploadSessionAppendError PAYLOAD_TOO_LARGE = new UploadSessionAppendError().withTag(Tag.PAYLOAD_TOO_LARGE);
    public static final UploadSessionAppendError OTHER = new UploadSessionAppendError().withTag(Tag.OTHER);
    public static final UploadSessionAppendError CONTENT_HASH_MISMATCH = new UploadSessionAppendError().withTag(Tag.CONTENT_HASH_MISMATCH);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.UploadSessionAppendError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag = iArr;
            try {
                iArr[Tag.NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[Tag.INCORRECT_OFFSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[Tag.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[Tag.NOT_CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[Tag.TOO_LARGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[Tag.CONCURRENT_SESSION_INVALID_OFFSET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[Tag.CONCURRENT_SESSION_INVALID_DATA_SIZE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[Tag.PAYLOAD_TOO_LARGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[Tag.OTHER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[Tag.CONTENT_HASH_MISMATCH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UploadSessionAppendError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UploadSessionAppendError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            UploadSessionAppendError uploadSessionAppendError;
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
                if ("not_found".equals(readTag)) {
                    uploadSessionAppendError = UploadSessionAppendError.NOT_FOUND;
                } else if ("incorrect_offset".equals(readTag)) {
                    uploadSessionAppendError = UploadSessionAppendError.incorrectOffset(UploadSessionOffsetError.Serializer.INSTANCE.deserialize(f61Var, true));
                } else if ("closed".equals(readTag)) {
                    uploadSessionAppendError = UploadSessionAppendError.CLOSED;
                } else if ("not_closed".equals(readTag)) {
                    uploadSessionAppendError = UploadSessionAppendError.NOT_CLOSED;
                } else if ("too_large".equals(readTag)) {
                    uploadSessionAppendError = UploadSessionAppendError.TOO_LARGE;
                } else if ("concurrent_session_invalid_offset".equals(readTag)) {
                    uploadSessionAppendError = UploadSessionAppendError.CONCURRENT_SESSION_INVALID_OFFSET;
                } else if ("concurrent_session_invalid_data_size".equals(readTag)) {
                    uploadSessionAppendError = UploadSessionAppendError.CONCURRENT_SESSION_INVALID_DATA_SIZE;
                } else if ("payload_too_large".equals(readTag)) {
                    uploadSessionAppendError = UploadSessionAppendError.PAYLOAD_TOO_LARGE;
                } else if ("other".equals(readTag)) {
                    uploadSessionAppendError = UploadSessionAppendError.OTHER;
                } else if ("content_hash_mismatch".equals(readTag)) {
                    uploadSessionAppendError = UploadSessionAppendError.CONTENT_HASH_MISMATCH;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return uploadSessionAppendError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return uploadSessionAppendError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UploadSessionAppendError uploadSessionAppendError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[uploadSessionAppendError.tag().ordinal()]) {
                case 1:
                    str = "not_found";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("incorrect_offset", w51Var);
                    UploadSessionOffsetError.Serializer.INSTANCE.serialize(uploadSessionAppendError.incorrectOffsetValue, w51Var, true);
                    w51Var.mo5798();
                    return;
                case 3:
                    str = "closed";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "not_closed";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "too_large";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "concurrent_session_invalid_offset";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "concurrent_session_invalid_data_size";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "payload_too_large";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 10:
                    str = "content_hash_mismatch";
                    w51Var.mo5811(str);
                    return;
                default:
                    ab2.m3406(uploadSessionAppendError.tag(), "Unrecognized tag: ");
                    return;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        NOT_FOUND,
        INCORRECT_OFFSET,
        CLOSED,
        NOT_CLOSED,
        TOO_LARGE,
        CONCURRENT_SESSION_INVALID_OFFSET,
        CONCURRENT_SESSION_INVALID_DATA_SIZE,
        PAYLOAD_TOO_LARGE,
        OTHER,
        CONTENT_HASH_MISMATCH
    }

    private UploadSessionAppendError() {
    }

    public static UploadSessionAppendError incorrectOffset(UploadSessionOffsetError uploadSessionOffsetError) {
        if (uploadSessionOffsetError != null) {
            return new UploadSessionAppendError().withTagAndIncorrectOffset(Tag.INCORRECT_OFFSET, uploadSessionOffsetError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UploadSessionAppendError withTag(Tag tag) {
        UploadSessionAppendError uploadSessionAppendError = new UploadSessionAppendError();
        uploadSessionAppendError._tag = tag;
        return uploadSessionAppendError;
    }

    private UploadSessionAppendError withTagAndIncorrectOffset(Tag tag, UploadSessionOffsetError uploadSessionOffsetError) {
        UploadSessionAppendError uploadSessionAppendError = new UploadSessionAppendError();
        uploadSessionAppendError._tag = tag;
        uploadSessionAppendError.incorrectOffsetValue = uploadSessionOffsetError;
        return uploadSessionAppendError;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UploadSessionAppendError)) {
            UploadSessionAppendError uploadSessionAppendError = (UploadSessionAppendError) obj;
            Tag tag = this._tag;
            if (tag == uploadSessionAppendError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadSessionAppendError$Tag[tag.ordinal()]) {
                    case 1:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        return true;
                    case 2:
                        UploadSessionOffsetError uploadSessionOffsetError = this.incorrectOffsetValue;
                        UploadSessionOffsetError uploadSessionOffsetError2 = uploadSessionAppendError.incorrectOffsetValue;
                        if (uploadSessionOffsetError == uploadSessionOffsetError2 || uploadSessionOffsetError.equals(uploadSessionOffsetError2)) {
                            return true;
                        }
                        break;
                    default:
                        return false;
                }
            }
        }
        return false;
    }

    public UploadSessionOffsetError getIncorrectOffsetValue() {
        Tag tag = this._tag;
        if (tag == Tag.INCORRECT_OFFSET) {
            return this.incorrectOffsetValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.INCORRECT_OFFSET, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.incorrectOffsetValue});
    }

    public boolean isClosed() {
        return this._tag == Tag.CLOSED;
    }

    public boolean isConcurrentSessionInvalidDataSize() {
        return this._tag == Tag.CONCURRENT_SESSION_INVALID_DATA_SIZE;
    }

    public boolean isConcurrentSessionInvalidOffset() {
        return this._tag == Tag.CONCURRENT_SESSION_INVALID_OFFSET;
    }

    public boolean isContentHashMismatch() {
        return this._tag == Tag.CONTENT_HASH_MISMATCH;
    }

    public boolean isIncorrectOffset() {
        return this._tag == Tag.INCORRECT_OFFSET;
    }

    public boolean isNotClosed() {
        return this._tag == Tag.NOT_CLOSED;
    }

    public boolean isNotFound() {
        return this._tag == Tag.NOT_FOUND;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPayloadTooLarge() {
        return this._tag == Tag.PAYLOAD_TOO_LARGE;
    }

    public boolean isTooLarge() {
        return this._tag == Tag.TOO_LARGE;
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
