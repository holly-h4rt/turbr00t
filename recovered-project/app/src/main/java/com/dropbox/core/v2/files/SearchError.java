package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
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
public final class SearchError {
    public static final SearchError INTERNAL_ERROR = new SearchError().withTag(Tag.INTERNAL_ERROR);
    public static final SearchError OTHER = new SearchError().withTag(Tag.OTHER);
    private Tag _tag;
    private String invalidArgumentValue;
    private LookupError pathValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.SearchError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$SearchError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$SearchError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchError$Tag[Tag.INVALID_ARGUMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchError$Tag[Tag.INTERNAL_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchError$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SearchError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SearchError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            SearchError searchError;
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
            SearchError searchError2 = null;
            String str = null;
            if (readTag != null) {
                if ("path".equals(readTag)) {
                    StoneSerializer.expectField("path", f61Var);
                    searchError = SearchError.path(LookupError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("invalid_argument".equals(readTag)) {
                    if (cu1Var.f3865 != o61.f10575) {
                        StoneSerializer.expectField("invalid_argument", f61Var);
                        str = (String) StoneSerializers.nullable(StoneSerializers.string()).deserialize(f61Var);
                    }
                    searchError = str == null ? SearchError.invalidArgument() : SearchError.invalidArgument(str);
                } else {
                    searchError = "internal_error".equals(readTag) ? SearchError.INTERNAL_ERROR : SearchError.OTHER;
                }
                searchError2 = searchError;
                if (!z) {
                    StoneSerializer.skipFields(f61Var);
                    StoneSerializer.expectEndObject(f61Var);
                }
            } else {
                hb1.m5791("Required field missing: .tag", f61Var);
            }
            return searchError2;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SearchError searchError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SearchError$Tag[searchError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("path", w51Var);
                w51Var.mo5803("path");
                LookupError.Serializer.INSTANCE.serialize(searchError.pathValue, w51Var);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811(i2 != 3 ? "other" : "internal_error");
                    return;
                }
                w51Var.mo5816();
                writeTag("invalid_argument", w51Var);
                w51Var.mo5803("invalid_argument");
                StoneSerializers.nullable(StoneSerializers.string()).serialize((StoneSerializer) searchError.invalidArgumentValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        INVALID_ARGUMENT,
        INTERNAL_ERROR,
        OTHER
    }

    private SearchError() {
    }

    public static SearchError invalidArgument() {
        return invalidArgument(null);
    }

    public static SearchError invalidArgument(String str) {
        return new SearchError().withTagAndInvalidArgument(Tag.INVALID_ARGUMENT, str);
    }

    public static SearchError path(LookupError lookupError) {
        if (lookupError != null) {
            return new SearchError().withTagAndPath(Tag.PATH, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private SearchError withTag(Tag tag) {
        SearchError searchError = new SearchError();
        searchError._tag = tag;
        return searchError;
    }

    private SearchError withTagAndInvalidArgument(Tag tag, String str) {
        SearchError searchError = new SearchError();
        searchError._tag = tag;
        searchError.invalidArgumentValue = str;
        return searchError;
    }

    private SearchError withTagAndPath(Tag tag, LookupError lookupError) {
        SearchError searchError = new SearchError();
        searchError._tag = tag;
        searchError.pathValue = lookupError;
        return searchError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof SearchError)) {
            SearchError searchError = (SearchError) obj;
            Tag tag = this._tag;
            if (tag == searchError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SearchError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LookupError lookupError = this.pathValue;
                    LookupError lookupError2 = searchError.pathValue;
                    if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    String str = this.invalidArgumentValue;
                    String str2 = searchError.invalidArgumentValue;
                    if (str == str2) {
                        return true;
                    }
                    if (str != null && str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 3 || i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getInvalidArgumentValue() {
        Tag tag = this._tag;
        if (tag == Tag.INVALID_ARGUMENT) {
            return this.invalidArgumentValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.INVALID_ARGUMENT, but was Tag.");
        return null;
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
        return Arrays.hashCode(new Object[]{this._tag, this.pathValue, this.invalidArgumentValue});
    }

    public boolean isInternalError() {
        return this._tag == Tag.INTERNAL_ERROR;
    }

    public boolean isInvalidArgument() {
        return this._tag == Tag.INVALID_ARGUMENT;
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
