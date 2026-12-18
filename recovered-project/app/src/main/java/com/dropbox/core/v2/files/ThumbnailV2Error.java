package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LookupError;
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
public final class ThumbnailV2Error {
    private Tag _tag;
    private LookupError pathValue;
    public static final ThumbnailV2Error UNSUPPORTED_EXTENSION = new ThumbnailV2Error().withTag(Tag.UNSUPPORTED_EXTENSION);
    public static final ThumbnailV2Error UNSUPPORTED_IMAGE = new ThumbnailV2Error().withTag(Tag.UNSUPPORTED_IMAGE);
    public static final ThumbnailV2Error CONVERSION_ERROR = new ThumbnailV2Error().withTag(Tag.CONVERSION_ERROR);
    public static final ThumbnailV2Error ACCESS_DENIED = new ThumbnailV2Error().withTag(Tag.ACCESS_DENIED);
    public static final ThumbnailV2Error NOT_FOUND = new ThumbnailV2Error().withTag(Tag.NOT_FOUND);
    public static final ThumbnailV2Error OTHER = new ThumbnailV2Error().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.ThumbnailV2Error$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$ThumbnailV2Error$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$ThumbnailV2Error$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailV2Error$Tag[Tag.UNSUPPORTED_EXTENSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailV2Error$Tag[Tag.UNSUPPORTED_IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailV2Error$Tag[Tag.CONVERSION_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailV2Error$Tag[Tag.ACCESS_DENIED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailV2Error$Tag[Tag.NOT_FOUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailV2Error$Tag[Tag.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ThumbnailV2Error> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ThumbnailV2Error deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            ThumbnailV2Error thumbnailV2Error;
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
                StoneSerializer.expectField("path", f61Var);
                thumbnailV2Error = ThumbnailV2Error.path(LookupError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                thumbnailV2Error = "unsupported_extension".equals(readTag) ? ThumbnailV2Error.UNSUPPORTED_EXTENSION : "unsupported_image".equals(readTag) ? ThumbnailV2Error.UNSUPPORTED_IMAGE : "conversion_error".equals(readTag) ? ThumbnailV2Error.CONVERSION_ERROR : "access_denied".equals(readTag) ? ThumbnailV2Error.ACCESS_DENIED : "not_found".equals(readTag) ? ThumbnailV2Error.NOT_FOUND : ThumbnailV2Error.OTHER;
            }
            if (z) {
                return thumbnailV2Error;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return thumbnailV2Error;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ThumbnailV2Error thumbnailV2Error, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$ThumbnailV2Error$Tag[thumbnailV2Error.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("path", w51Var);
                    w51Var.mo5803("path");
                    LookupError.Serializer.INSTANCE.serialize(thumbnailV2Error.pathValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    str = "unsupported_extension";
                    break;
                case 3:
                    str = "unsupported_image";
                    break;
                case 4:
                    str = "conversion_error";
                    break;
                case 5:
                    str = "access_denied";
                    break;
                case 6:
                    str = "not_found";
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
        PATH,
        UNSUPPORTED_EXTENSION,
        UNSUPPORTED_IMAGE,
        CONVERSION_ERROR,
        ACCESS_DENIED,
        NOT_FOUND,
        OTHER
    }

    private ThumbnailV2Error() {
    }

    public static ThumbnailV2Error path(LookupError lookupError) {
        if (lookupError != null) {
            return new ThumbnailV2Error().withTagAndPath(Tag.PATH, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ThumbnailV2Error withTag(Tag tag) {
        ThumbnailV2Error thumbnailV2Error = new ThumbnailV2Error();
        thumbnailV2Error._tag = tag;
        return thumbnailV2Error;
    }

    private ThumbnailV2Error withTagAndPath(Tag tag, LookupError lookupError) {
        ThumbnailV2Error thumbnailV2Error = new ThumbnailV2Error();
        thumbnailV2Error._tag = tag;
        thumbnailV2Error.pathValue = lookupError;
        return thumbnailV2Error;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ThumbnailV2Error)) {
            ThumbnailV2Error thumbnailV2Error = (ThumbnailV2Error) obj;
            Tag tag = this._tag;
            if (tag == thumbnailV2Error._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$ThumbnailV2Error$Tag[tag.ordinal()]) {
                    case 1:
                        LookupError lookupError = this.pathValue;
                        LookupError lookupError2 = thumbnailV2Error.pathValue;
                        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                            return true;
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                }
            }
        }
        return false;
    }

    public LookupError getPathValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH) {
            return this.pathValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.pathValue});
    }

    public boolean isAccessDenied() {
        return this._tag == Tag.ACCESS_DENIED;
    }

    public boolean isConversionError() {
        return this._tag == Tag.CONVERSION_ERROR;
    }

    public boolean isNotFound() {
        return this._tag == Tag.NOT_FOUND;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public boolean isUnsupportedExtension() {
        return this._tag == Tag.UNSUPPORTED_EXTENSION;
    }

    public boolean isUnsupportedImage() {
        return this._tag == Tag.UNSUPPORTED_IMAGE;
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
