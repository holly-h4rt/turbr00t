package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LookupError;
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
public final class RestoreError {
    public static final RestoreError INVALID_REVISION = new RestoreError().withTag(Tag.INVALID_REVISION);
    public static final RestoreError IN_PROGRESS = new RestoreError().withTag(Tag.IN_PROGRESS);
    public static final RestoreError OTHER = new RestoreError().withTag(Tag.OTHER);
    private Tag _tag;
    private LookupError pathLookupValue;
    private WriteError pathWriteValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.RestoreError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$RestoreError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$RestoreError$Tag = iArr;
            try {
                iArr[Tag.PATH_LOOKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RestoreError$Tag[Tag.PATH_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RestoreError$Tag[Tag.INVALID_REVISION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RestoreError$Tag[Tag.IN_PROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RestoreError$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RestoreError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RestoreError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            RestoreError restoreError;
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
            if ("path_lookup".equals(readTag)) {
                StoneSerializer.expectField("path_lookup", f61Var);
                restoreError = RestoreError.pathLookup(LookupError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("path_write".equals(readTag)) {
                StoneSerializer.expectField("path_write", f61Var);
                restoreError = RestoreError.pathWrite(WriteError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                restoreError = "invalid_revision".equals(readTag) ? RestoreError.INVALID_REVISION : "in_progress".equals(readTag) ? RestoreError.IN_PROGRESS : RestoreError.OTHER;
            }
            if (z) {
                return restoreError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return restoreError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RestoreError restoreError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RestoreError$Tag[restoreError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("path_lookup", w51Var);
                w51Var.mo5803("path_lookup");
                LookupError.Serializer.INSTANCE.serialize(restoreError.pathLookupValue, w51Var);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811(i2 != 3 ? i2 != 4 ? "other" : "in_progress" : "invalid_revision");
                    return;
                }
                w51Var.mo5816();
                writeTag("path_write", w51Var);
                w51Var.mo5803("path_write");
                WriteError.Serializer.INSTANCE.serialize(restoreError.pathWriteValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH_LOOKUP,
        PATH_WRITE,
        INVALID_REVISION,
        IN_PROGRESS,
        OTHER
    }

    private RestoreError() {
    }

    public static RestoreError pathLookup(LookupError lookupError) {
        if (lookupError != null) {
            return new RestoreError().withTagAndPathLookup(Tag.PATH_LOOKUP, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RestoreError pathWrite(WriteError writeError) {
        if (writeError != null) {
            return new RestoreError().withTagAndPathWrite(Tag.PATH_WRITE, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RestoreError withTag(Tag tag) {
        RestoreError restoreError = new RestoreError();
        restoreError._tag = tag;
        return restoreError;
    }

    private RestoreError withTagAndPathLookup(Tag tag, LookupError lookupError) {
        RestoreError restoreError = new RestoreError();
        restoreError._tag = tag;
        restoreError.pathLookupValue = lookupError;
        return restoreError;
    }

    private RestoreError withTagAndPathWrite(Tag tag, WriteError writeError) {
        RestoreError restoreError = new RestoreError();
        restoreError._tag = tag;
        restoreError.pathWriteValue = writeError;
        return restoreError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RestoreError)) {
            RestoreError restoreError = (RestoreError) obj;
            Tag tag = this._tag;
            if (tag == restoreError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RestoreError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LookupError lookupError = this.pathLookupValue;
                    LookupError lookupError2 = restoreError.pathLookupValue;
                    if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    WriteError writeError = this.pathWriteValue;
                    WriteError writeError2 = restoreError.pathWriteValue;
                    if (writeError == writeError2 || writeError.equals(writeError2)) {
                        return true;
                    }
                } else if (i2 == 3 || i2 == 4 || i2 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public LookupError getPathLookupValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH_LOOKUP) {
            return this.pathLookupValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH_LOOKUP, but was Tag.");
        return null;
    }

    public WriteError getPathWriteValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH_WRITE) {
            return this.pathWriteValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH_WRITE, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.pathLookupValue, this.pathWriteValue});
    }

    public boolean isInProgress() {
        return this._tag == Tag.IN_PROGRESS;
    }

    public boolean isInvalidRevision() {
        return this._tag == Tag.INVALID_REVISION;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPathLookup() {
        return this._tag == Tag.PATH_LOOKUP;
    }

    public boolean isPathWrite() {
        return this._tag == Tag.PATH_WRITE;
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
