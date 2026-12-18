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
public final class GetCopyReferenceError {
    public static final GetCopyReferenceError OTHER = new GetCopyReferenceError().withTag(Tag.OTHER);
    private Tag _tag;
    private LookupError pathValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.GetCopyReferenceError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$GetCopyReferenceError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$GetCopyReferenceError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$GetCopyReferenceError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GetCopyReferenceError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GetCopyReferenceError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            GetCopyReferenceError getCopyReferenceError;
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
                getCopyReferenceError = GetCopyReferenceError.path(LookupError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                getCopyReferenceError = GetCopyReferenceError.OTHER;
            }
            if (z) {
                return getCopyReferenceError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return getCopyReferenceError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GetCopyReferenceError getCopyReferenceError, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$GetCopyReferenceError$Tag[getCopyReferenceError.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("path", w51Var);
            w51Var.mo5803("path");
            LookupError.Serializer.INSTANCE.serialize(getCopyReferenceError.pathValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        OTHER
    }

    private GetCopyReferenceError() {
    }

    public static GetCopyReferenceError path(LookupError lookupError) {
        if (lookupError != null) {
            return new GetCopyReferenceError().withTagAndPath(Tag.PATH, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private GetCopyReferenceError withTag(Tag tag) {
        GetCopyReferenceError getCopyReferenceError = new GetCopyReferenceError();
        getCopyReferenceError._tag = tag;
        return getCopyReferenceError;
    }

    private GetCopyReferenceError withTagAndPath(Tag tag, LookupError lookupError) {
        GetCopyReferenceError getCopyReferenceError = new GetCopyReferenceError();
        getCopyReferenceError._tag = tag;
        getCopyReferenceError.pathValue = lookupError;
        return getCopyReferenceError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof GetCopyReferenceError)) {
            GetCopyReferenceError getCopyReferenceError = (GetCopyReferenceError) obj;
            Tag tag = this._tag;
            if (tag == getCopyReferenceError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$GetCopyReferenceError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LookupError lookupError = this.pathValue;
                    LookupError lookupError2 = getCopyReferenceError.pathValue;
                    if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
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
