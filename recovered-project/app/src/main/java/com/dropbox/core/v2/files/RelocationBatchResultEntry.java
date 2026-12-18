package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.Metadata;
import com.dropbox.core.v2.files.RelocationBatchErrorEntry;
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
public final class RelocationBatchResultEntry {
    public static final RelocationBatchResultEntry OTHER = new RelocationBatchResultEntry().withTag(Tag.OTHER);
    private Tag _tag;
    private RelocationBatchErrorEntry failureValue;
    private Metadata successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.RelocationBatchResultEntry$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$RelocationBatchResultEntry$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$RelocationBatchResultEntry$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchResultEntry$Tag[Tag.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchResultEntry$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RelocationBatchResultEntry> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RelocationBatchResultEntry deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            RelocationBatchResultEntry relocationBatchResultEntry;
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
            if ("success".equals(readTag)) {
                StoneSerializer.expectField("success", f61Var);
                relocationBatchResultEntry = RelocationBatchResultEntry.success(Metadata.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("failure".equals(readTag)) {
                StoneSerializer.expectField("failure", f61Var);
                relocationBatchResultEntry = RelocationBatchResultEntry.failure(RelocationBatchErrorEntry.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                relocationBatchResultEntry = RelocationBatchResultEntry.OTHER;
            }
            if (z) {
                return relocationBatchResultEntry;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return relocationBatchResultEntry;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RelocationBatchResultEntry relocationBatchResultEntry, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchResultEntry$Tag[relocationBatchResultEntry.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                w51Var.mo5803("success");
                Metadata.Serializer.INSTANCE.serialize((Metadata.Serializer) relocationBatchResultEntry.successValue, w51Var);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("failure", w51Var);
                w51Var.mo5803("failure");
                RelocationBatchErrorEntry.Serializer.INSTANCE.serialize(relocationBatchResultEntry.failureValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        SUCCESS,
        FAILURE,
        OTHER
    }

    private RelocationBatchResultEntry() {
    }

    public static RelocationBatchResultEntry failure(RelocationBatchErrorEntry relocationBatchErrorEntry) {
        if (relocationBatchErrorEntry != null) {
            return new RelocationBatchResultEntry().withTagAndFailure(Tag.FAILURE, relocationBatchErrorEntry);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RelocationBatchResultEntry success(Metadata metadata) {
        if (metadata != null) {
            return new RelocationBatchResultEntry().withTagAndSuccess(Tag.SUCCESS, metadata);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RelocationBatchResultEntry withTag(Tag tag) {
        RelocationBatchResultEntry relocationBatchResultEntry = new RelocationBatchResultEntry();
        relocationBatchResultEntry._tag = tag;
        return relocationBatchResultEntry;
    }

    private RelocationBatchResultEntry withTagAndFailure(Tag tag, RelocationBatchErrorEntry relocationBatchErrorEntry) {
        RelocationBatchResultEntry relocationBatchResultEntry = new RelocationBatchResultEntry();
        relocationBatchResultEntry._tag = tag;
        relocationBatchResultEntry.failureValue = relocationBatchErrorEntry;
        return relocationBatchResultEntry;
    }

    private RelocationBatchResultEntry withTagAndSuccess(Tag tag, Metadata metadata) {
        RelocationBatchResultEntry relocationBatchResultEntry = new RelocationBatchResultEntry();
        relocationBatchResultEntry._tag = tag;
        relocationBatchResultEntry.successValue = metadata;
        return relocationBatchResultEntry;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RelocationBatchResultEntry)) {
            RelocationBatchResultEntry relocationBatchResultEntry = (RelocationBatchResultEntry) obj;
            Tag tag = this._tag;
            if (tag == relocationBatchResultEntry._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchResultEntry$Tag[tag.ordinal()];
                if (i2 == 1) {
                    Metadata metadata = this.successValue;
                    Metadata metadata2 = relocationBatchResultEntry.successValue;
                    if (metadata == metadata2 || metadata.equals(metadata2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    RelocationBatchErrorEntry relocationBatchErrorEntry = this.failureValue;
                    RelocationBatchErrorEntry relocationBatchErrorEntry2 = relocationBatchResultEntry.failureValue;
                    if (relocationBatchErrorEntry == relocationBatchErrorEntry2 || relocationBatchErrorEntry.equals(relocationBatchErrorEntry2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public RelocationBatchErrorEntry getFailureValue() {
        Tag tag = this._tag;
        if (tag == Tag.FAILURE) {
            return this.failureValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FAILURE, but was Tag.");
        return null;
    }

    public Metadata getSuccessValue() {
        Tag tag = this._tag;
        if (tag == Tag.SUCCESS) {
            return this.successValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SUCCESS, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.successValue, this.failureValue});
    }

    public boolean isFailure() {
        return this._tag == Tag.FAILURE;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isSuccess() {
        return this._tag == Tag.SUCCESS;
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
