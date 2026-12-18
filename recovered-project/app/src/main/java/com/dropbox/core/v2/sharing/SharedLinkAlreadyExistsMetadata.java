package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.SharedLinkMetadata;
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
public final class SharedLinkAlreadyExistsMetadata {
    public static final SharedLinkAlreadyExistsMetadata OTHER = new SharedLinkAlreadyExistsMetadata().withTag(Tag.OTHER);
    private Tag _tag;
    private SharedLinkMetadata metadataValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.SharedLinkAlreadyExistsMetadata$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$SharedLinkAlreadyExistsMetadata$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$SharedLinkAlreadyExistsMetadata$Tag = iArr;
            try {
                iArr[Tag.METADATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharedLinkAlreadyExistsMetadata$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SharedLinkAlreadyExistsMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SharedLinkAlreadyExistsMetadata deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsMetadata;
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
                sharedLinkAlreadyExistsMetadata = SharedLinkAlreadyExistsMetadata.metadata(SharedLinkMetadata.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                sharedLinkAlreadyExistsMetadata = SharedLinkAlreadyExistsMetadata.OTHER;
            }
            if (z) {
                return sharedLinkAlreadyExistsMetadata;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return sharedLinkAlreadyExistsMetadata;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsMetadata, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$SharedLinkAlreadyExistsMetadata$Tag[sharedLinkAlreadyExistsMetadata.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("metadata", w51Var);
            w51Var.mo5803("metadata");
            SharedLinkMetadata.Serializer.INSTANCE.serialize((SharedLinkMetadata.Serializer) sharedLinkAlreadyExistsMetadata.metadataValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        METADATA,
        OTHER
    }

    private SharedLinkAlreadyExistsMetadata() {
    }

    public static SharedLinkAlreadyExistsMetadata metadata(SharedLinkMetadata sharedLinkMetadata) {
        if (sharedLinkMetadata != null) {
            return new SharedLinkAlreadyExistsMetadata().withTagAndMetadata(Tag.METADATA, sharedLinkMetadata);
        }
        jk.m6316("Value is null");
        return null;
    }

    private SharedLinkAlreadyExistsMetadata withTag(Tag tag) {
        SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsMetadata = new SharedLinkAlreadyExistsMetadata();
        sharedLinkAlreadyExistsMetadata._tag = tag;
        return sharedLinkAlreadyExistsMetadata;
    }

    private SharedLinkAlreadyExistsMetadata withTagAndMetadata(Tag tag, SharedLinkMetadata sharedLinkMetadata) {
        SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsMetadata = new SharedLinkAlreadyExistsMetadata();
        sharedLinkAlreadyExistsMetadata._tag = tag;
        sharedLinkAlreadyExistsMetadata.metadataValue = sharedLinkMetadata;
        return sharedLinkAlreadyExistsMetadata;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof SharedLinkAlreadyExistsMetadata)) {
            SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsMetadata = (SharedLinkAlreadyExistsMetadata) obj;
            Tag tag = this._tag;
            if (tag == sharedLinkAlreadyExistsMetadata._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$SharedLinkAlreadyExistsMetadata$Tag[tag.ordinal()];
                if (i2 == 1) {
                    SharedLinkMetadata sharedLinkMetadata = this.metadataValue;
                    SharedLinkMetadata sharedLinkMetadata2 = sharedLinkAlreadyExistsMetadata.metadataValue;
                    if (sharedLinkMetadata == sharedLinkMetadata2 || sharedLinkMetadata.equals(sharedLinkMetadata2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public SharedLinkMetadata getMetadataValue() {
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
