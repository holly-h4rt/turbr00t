package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.fileproperties.InvalidPropertyGroupError;
import com.dropbox.core.v2.files.UploadWriteFailed;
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
public final class UploadError {
    private Tag _tag;
    private UploadWriteFailed pathValue;
    private InvalidPropertyGroupError propertiesErrorValue;
    public static final UploadError PAYLOAD_TOO_LARGE = new UploadError().withTag(Tag.PAYLOAD_TOO_LARGE);
    public static final UploadError CONTENT_HASH_MISMATCH = new UploadError().withTag(Tag.CONTENT_HASH_MISMATCH);
    public static final UploadError OTHER = new UploadError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.UploadError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$UploadError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$UploadError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadError$Tag[Tag.PROPERTIES_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadError$Tag[Tag.PAYLOAD_TOO_LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadError$Tag[Tag.CONTENT_HASH_MISMATCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadError$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UploadError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UploadError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            UploadError uploadError;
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
            if ("path".equals(readTag)) {
                uploadError = UploadError.path(UploadWriteFailed.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("properties_error".equals(readTag)) {
                StoneSerializer.expectField("properties_error", f61Var);
                uploadError = UploadError.propertiesError(InvalidPropertyGroupError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                uploadError = "payload_too_large".equals(readTag) ? UploadError.PAYLOAD_TOO_LARGE : "content_hash_mismatch".equals(readTag) ? UploadError.CONTENT_HASH_MISMATCH : UploadError.OTHER;
            }
            if (z) {
                return uploadError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return uploadError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UploadError uploadError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadError$Tag[uploadError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("path", w51Var);
                UploadWriteFailed.Serializer.INSTANCE.serialize(uploadError.pathValue, w51Var, true);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811(i2 != 3 ? i2 != 4 ? "other" : "content_hash_mismatch" : "payload_too_large");
                    return;
                }
                w51Var.mo5816();
                writeTag("properties_error", w51Var);
                w51Var.mo5803("properties_error");
                InvalidPropertyGroupError.Serializer.INSTANCE.serialize(uploadError.propertiesErrorValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        PROPERTIES_ERROR,
        PAYLOAD_TOO_LARGE,
        CONTENT_HASH_MISMATCH,
        OTHER
    }

    private UploadError() {
    }

    public static UploadError path(UploadWriteFailed uploadWriteFailed) {
        if (uploadWriteFailed != null) {
            return new UploadError().withTagAndPath(Tag.PATH, uploadWriteFailed);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UploadError propertiesError(InvalidPropertyGroupError invalidPropertyGroupError) {
        if (invalidPropertyGroupError != null) {
            return new UploadError().withTagAndPropertiesError(Tag.PROPERTIES_ERROR, invalidPropertyGroupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UploadError withTag(Tag tag) {
        UploadError uploadError = new UploadError();
        uploadError._tag = tag;
        return uploadError;
    }

    private UploadError withTagAndPath(Tag tag, UploadWriteFailed uploadWriteFailed) {
        UploadError uploadError = new UploadError();
        uploadError._tag = tag;
        uploadError.pathValue = uploadWriteFailed;
        return uploadError;
    }

    private UploadError withTagAndPropertiesError(Tag tag, InvalidPropertyGroupError invalidPropertyGroupError) {
        UploadError uploadError = new UploadError();
        uploadError._tag = tag;
        uploadError.propertiesErrorValue = invalidPropertyGroupError;
        return uploadError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UploadError)) {
            UploadError uploadError = (UploadError) obj;
            Tag tag = this._tag;
            if (tag == uploadError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    UploadWriteFailed uploadWriteFailed = this.pathValue;
                    UploadWriteFailed uploadWriteFailed2 = uploadError.pathValue;
                    if (uploadWriteFailed == uploadWriteFailed2 || uploadWriteFailed.equals(uploadWriteFailed2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    InvalidPropertyGroupError invalidPropertyGroupError = this.propertiesErrorValue;
                    InvalidPropertyGroupError invalidPropertyGroupError2 = uploadError.propertiesErrorValue;
                    if (invalidPropertyGroupError == invalidPropertyGroupError2 || invalidPropertyGroupError.equals(invalidPropertyGroupError2)) {
                        return true;
                    }
                } else if (i2 == 3 || i2 == 4 || i2 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public UploadWriteFailed getPathValue() {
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
        return Arrays.hashCode(new Object[]{this._tag, this.pathValue, this.propertiesErrorValue});
    }

    public boolean isContentHashMismatch() {
        return this._tag == Tag.CONTENT_HASH_MISMATCH;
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
