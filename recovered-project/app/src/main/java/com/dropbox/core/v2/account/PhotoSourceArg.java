package com.dropbox.core.v2.account;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PhotoSourceArg {
    public static final PhotoSourceArg OTHER = new PhotoSourceArg().withTag(Tag.OTHER);
    private Tag _tag;
    private String base64DataValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.account.PhotoSourceArg$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$account$PhotoSourceArg$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$account$PhotoSourceArg$Tag = iArr;
            try {
                iArr[Tag.BASE64_DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$account$PhotoSourceArg$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PhotoSourceArg> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PhotoSourceArg deserialize(f61 f61Var) {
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
            PhotoSourceArg base64Data = "base64_data".equals(readTag) ? PhotoSourceArg.base64Data((String) f30.m5273("base64_data", f61Var, f61Var)) : PhotoSourceArg.OTHER;
            if (z) {
                return base64Data;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return base64Data;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PhotoSourceArg photoSourceArg, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$account$PhotoSourceArg$Tag[photoSourceArg.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("base64_data", w51Var);
            w51Var.mo5803("base64_data");
            StoneSerializers.string().serialize((StoneSerializer<String>) photoSourceArg.base64DataValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        BASE64_DATA,
        OTHER
    }

    private PhotoSourceArg() {
    }

    public static PhotoSourceArg base64Data(String str) {
        if (str != null) {
            return new PhotoSourceArg().withTagAndBase64Data(Tag.BASE64_DATA, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    private PhotoSourceArg withTag(Tag tag) {
        PhotoSourceArg photoSourceArg = new PhotoSourceArg();
        photoSourceArg._tag = tag;
        return photoSourceArg;
    }

    private PhotoSourceArg withTagAndBase64Data(Tag tag, String str) {
        PhotoSourceArg photoSourceArg = new PhotoSourceArg();
        photoSourceArg._tag = tag;
        photoSourceArg.base64DataValue = str;
        return photoSourceArg;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof PhotoSourceArg)) {
            PhotoSourceArg photoSourceArg = (PhotoSourceArg) obj;
            Tag tag = this._tag;
            if (tag == photoSourceArg._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$account$PhotoSourceArg$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.base64DataValue;
                    String str2 = photoSourceArg.base64DataValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getBase64DataValue() {
        Tag tag = this._tag;
        if (tag == Tag.BASE64_DATA) {
            return this.base64DataValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.BASE64_DATA, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.base64DataValue});
    }

    public boolean isBase64Data() {
        return this._tag == Tag.BASE64_DATA;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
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
