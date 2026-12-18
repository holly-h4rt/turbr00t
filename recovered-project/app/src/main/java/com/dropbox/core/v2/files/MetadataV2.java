package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.Metadata;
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
public final class MetadataV2 {
    public static final MetadataV2 OTHER = new MetadataV2().withTag(Tag.OTHER);
    private Tag _tag;
    private Metadata metadataValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.MetadataV2$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$MetadataV2$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$MetadataV2$Tag = iArr;
            try {
                iArr[Tag.METADATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$MetadataV2$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MetadataV2> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MetadataV2 deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            MetadataV2 metadataV2;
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
            if ("metadata".equals(readTag)) {
                StoneSerializer.expectField("metadata", f61Var);
                metadataV2 = MetadataV2.metadata(Metadata.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                metadataV2 = MetadataV2.OTHER;
            }
            if (z) {
                return metadataV2;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return metadataV2;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MetadataV2 metadataV2, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$MetadataV2$Tag[metadataV2.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("metadata", w51Var);
            w51Var.mo5803("metadata");
            Metadata.Serializer.INSTANCE.serialize((Metadata.Serializer) metadataV2.metadataValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        METADATA,
        OTHER
    }

    private MetadataV2() {
    }

    public static MetadataV2 metadata(Metadata metadata) {
        if (metadata != null) {
            return new MetadataV2().withTagAndMetadata(Tag.METADATA, metadata);
        }
        jk.m6316("Value is null");
        return null;
    }

    private MetadataV2 withTag(Tag tag) {
        MetadataV2 metadataV2 = new MetadataV2();
        metadataV2._tag = tag;
        return metadataV2;
    }

    private MetadataV2 withTagAndMetadata(Tag tag, Metadata metadata) {
        MetadataV2 metadataV2 = new MetadataV2();
        metadataV2._tag = tag;
        metadataV2.metadataValue = metadata;
        return metadataV2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof MetadataV2)) {
            MetadataV2 metadataV2 = (MetadataV2) obj;
            Tag tag = this._tag;
            if (tag == metadataV2._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$MetadataV2$Tag[tag.ordinal()];
                if (i2 == 1) {
                    Metadata metadata = this.metadataValue;
                    Metadata metadata2 = metadataV2.metadataValue;
                    if (metadata == metadata2 || metadata.equals(metadata2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public Metadata getMetadataValue() {
        Tag tag = this._tag;
        if (tag == Tag.METADATA) {
            return this.metadataValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.METADATA, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.metadataValue});
    }

    public boolean isMetadata() {
        return this._tag == Tag.METADATA;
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
