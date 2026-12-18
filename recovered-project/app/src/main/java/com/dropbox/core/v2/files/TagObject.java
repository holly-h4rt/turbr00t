package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.UserGeneratedTag;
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
public final class TagObject {
    public static final TagObject OTHER = new TagObject().withTag(Tag.OTHER);
    private Tag _tag;
    private UserGeneratedTag userGeneratedTagValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.TagObject$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$TagObject$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$TagObject$Tag = iArr;
            try {
                iArr[Tag.USER_GENERATED_TAG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$TagObject$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TagObject> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TagObject deserialize(f61 f61Var) {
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
            TagObject userGeneratedTag = "user_generated_tag".equals(readTag) ? TagObject.userGeneratedTag(UserGeneratedTag.Serializer.INSTANCE.deserialize(f61Var, true)) : TagObject.OTHER;
            if (z) {
                return userGeneratedTag;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return userGeneratedTag;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TagObject tagObject, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$TagObject$Tag[tagObject.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("user_generated_tag", w51Var);
            UserGeneratedTag.Serializer.INSTANCE.serialize(tagObject.userGeneratedTagValue, w51Var, true);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        USER_GENERATED_TAG,
        OTHER
    }

    private TagObject() {
    }

    public static TagObject userGeneratedTag(UserGeneratedTag userGeneratedTag) {
        if (userGeneratedTag != null) {
            return new TagObject().withTagAndUserGeneratedTag(Tag.USER_GENERATED_TAG, userGeneratedTag);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TagObject withTag(Tag tag) {
        TagObject tagObject = new TagObject();
        tagObject._tag = tag;
        return tagObject;
    }

    private TagObject withTagAndUserGeneratedTag(Tag tag, UserGeneratedTag userGeneratedTag) {
        TagObject tagObject = new TagObject();
        tagObject._tag = tag;
        tagObject.userGeneratedTagValue = userGeneratedTag;
        return tagObject;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TagObject)) {
            TagObject tagObject = (TagObject) obj;
            Tag tag = this._tag;
            if (tag == tagObject._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$TagObject$Tag[tag.ordinal()];
                if (i2 == 1) {
                    UserGeneratedTag userGeneratedTag = this.userGeneratedTagValue;
                    UserGeneratedTag userGeneratedTag2 = tagObject.userGeneratedTagValue;
                    if (userGeneratedTag == userGeneratedTag2 || userGeneratedTag.equals(userGeneratedTag2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public UserGeneratedTag getUserGeneratedTagValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER_GENERATED_TAG) {
            return this.userGeneratedTagValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER_GENERATED_TAG, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.userGeneratedTagValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isUserGeneratedTag() {
        return this._tag == Tag.USER_GENERATED_TAG;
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
