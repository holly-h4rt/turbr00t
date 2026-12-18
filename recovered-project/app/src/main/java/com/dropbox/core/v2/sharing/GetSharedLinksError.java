package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class GetSharedLinksError {
    public static final GetSharedLinksError OTHER = new GetSharedLinksError().withTag(Tag.OTHER);
    private Tag _tag;
    private String pathValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.GetSharedLinksError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$GetSharedLinksError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$GetSharedLinksError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$GetSharedLinksError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GetSharedLinksError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GetSharedLinksError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            GetSharedLinksError getSharedLinksError;
            cu1 cu1Var = (cu1) f61Var;
            if (cu1Var.f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            GetSharedLinksError getSharedLinksError2 = null;
            String str = null;
            if (readTag != null) {
                if ("path".equals(readTag)) {
                    if (cu1Var.f3865 != o61.f10575) {
                        StoneSerializer.expectField("path", f61Var);
                        str = (String) StoneSerializers.nullable(StoneSerializers.string()).deserialize(f61Var);
                    }
                    getSharedLinksError = str == null ? GetSharedLinksError.path() : GetSharedLinksError.path(str);
                } else {
                    getSharedLinksError = GetSharedLinksError.OTHER;
                }
                getSharedLinksError2 = getSharedLinksError;
                if (!z) {
                    StoneSerializer.skipFields(f61Var);
                    StoneSerializer.expectEndObject(f61Var);
                }
            } else {
                hb1.m5791("Required field missing: .tag", f61Var);
            }
            return getSharedLinksError2;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GetSharedLinksError getSharedLinksError, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$GetSharedLinksError$Tag[getSharedLinksError.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("path", w51Var);
            w51Var.mo5803("path");
            StoneSerializers.nullable(StoneSerializers.string()).serialize((StoneSerializer) getSharedLinksError.pathValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        OTHER
    }

    private GetSharedLinksError() {
    }

    public static GetSharedLinksError path() {
        return path(null);
    }

    public static GetSharedLinksError path(String str) {
        return new GetSharedLinksError().withTagAndPath(Tag.PATH, str);
    }

    private GetSharedLinksError withTag(Tag tag) {
        GetSharedLinksError getSharedLinksError = new GetSharedLinksError();
        getSharedLinksError._tag = tag;
        return getSharedLinksError;
    }

    private GetSharedLinksError withTagAndPath(Tag tag, String str) {
        GetSharedLinksError getSharedLinksError = new GetSharedLinksError();
        getSharedLinksError._tag = tag;
        getSharedLinksError.pathValue = str;
        return getSharedLinksError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof GetSharedLinksError)) {
            GetSharedLinksError getSharedLinksError = (GetSharedLinksError) obj;
            Tag tag = this._tag;
            if (tag == getSharedLinksError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$GetSharedLinksError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.pathValue;
                    String str2 = getSharedLinksError.pathValue;
                    if (str == str2) {
                        return true;
                    }
                    if (str != null && str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getPathValue() {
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

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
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
