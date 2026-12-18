package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LookupError;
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
public final class AddTagError {
    public static final AddTagError OTHER = new AddTagError().withTag(Tag.OTHER);
    public static final AddTagError TOO_MANY_TAGS = new AddTagError().withTag(Tag.TOO_MANY_TAGS);
    private Tag _tag;
    private LookupError pathValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.AddTagError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$AddTagError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$AddTagError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$AddTagError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$AddTagError$Tag[Tag.TOO_MANY_TAGS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<AddTagError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AddTagError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            AddTagError addTagError;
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
                if ("path".equals(readTag)) {
                    StoneSerializer.expectField("path", f61Var);
                    addTagError = AddTagError.path(LookupError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("other".equals(readTag)) {
                    addTagError = AddTagError.OTHER;
                } else if ("too_many_tags".equals(readTag)) {
                    addTagError = AddTagError.TOO_MANY_TAGS;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return addTagError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return addTagError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AddTagError addTagError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$AddTagError$Tag[addTagError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("path", w51Var);
                w51Var.mo5803("path");
                LookupError.Serializer.INSTANCE.serialize(addTagError.pathValue, w51Var);
                w51Var.mo5798();
                return;
            }
            if (i2 == 2) {
                str = "other";
            } else {
                if (i2 != 3) {
                    ab2.m3406(addTagError.tag(), "Unrecognized tag: ");
                    return;
                }
                str = "too_many_tags";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        OTHER,
        TOO_MANY_TAGS
    }

    private AddTagError() {
    }

    public static AddTagError path(LookupError lookupError) {
        if (lookupError != null) {
            return new AddTagError().withTagAndPath(Tag.PATH, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private AddTagError withTag(Tag tag) {
        AddTagError addTagError = new AddTagError();
        addTagError._tag = tag;
        return addTagError;
    }

    private AddTagError withTagAndPath(Tag tag, LookupError lookupError) {
        AddTagError addTagError = new AddTagError();
        addTagError._tag = tag;
        addTagError.pathValue = lookupError;
        return addTagError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof AddTagError)) {
            AddTagError addTagError = (AddTagError) obj;
            Tag tag = this._tag;
            if (tag == addTagError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$AddTagError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LookupError lookupError = this.pathValue;
                    LookupError lookupError2 = addTagError.pathValue;
                    if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                        return true;
                    }
                } else if (i2 == 2 || i2 == 3) {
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.pathValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public boolean isTooManyTags() {
        return this._tag == Tag.TOO_MANY_TAGS;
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
