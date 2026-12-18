package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.MediaMetadata;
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
public final class MediaInfo {
    public static final MediaInfo PENDING = new MediaInfo().withTag(Tag.PENDING);
    private Tag _tag;
    private MediaMetadata metadataValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.MediaInfo$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$MediaInfo$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$MediaInfo$Tag = iArr;
            try {
                iArr[Tag.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$MediaInfo$Tag[Tag.METADATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MediaInfo> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MediaInfo deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            MediaInfo metadata;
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
                if ("pending".equals(readTag)) {
                    metadata = MediaInfo.PENDING;
                } else if ("metadata".equals(readTag)) {
                    StoneSerializer.expectField("metadata", f61Var);
                    metadata = MediaInfo.metadata(MediaMetadata.Serializer.INSTANCE.deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return metadata;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return metadata;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MediaInfo mediaInfo, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$MediaInfo$Tag[mediaInfo.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5811("pending");
                return;
            }
            if (i2 != 2) {
                ab2.m3406(mediaInfo.tag(), "Unrecognized tag: ");
                return;
            }
            w51Var.mo5816();
            writeTag("metadata", w51Var);
            w51Var.mo5803("metadata");
            MediaMetadata.Serializer.INSTANCE.serialize((MediaMetadata.Serializer) mediaInfo.metadataValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PENDING,
        METADATA
    }

    private MediaInfo() {
    }

    public static MediaInfo metadata(MediaMetadata mediaMetadata) {
        if (mediaMetadata != null) {
            return new MediaInfo().withTagAndMetadata(Tag.METADATA, mediaMetadata);
        }
        jk.m6316("Value is null");
        return null;
    }

    private MediaInfo withTag(Tag tag) {
        MediaInfo mediaInfo = new MediaInfo();
        mediaInfo._tag = tag;
        return mediaInfo;
    }

    private MediaInfo withTagAndMetadata(Tag tag, MediaMetadata mediaMetadata) {
        MediaInfo mediaInfo = new MediaInfo();
        mediaInfo._tag = tag;
        mediaInfo.metadataValue = mediaMetadata;
        return mediaInfo;
    }

    public boolean equals(Object obj) {
        MediaMetadata mediaMetadata;
        MediaMetadata mediaMetadata2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof MediaInfo)) {
            MediaInfo mediaInfo = (MediaInfo) obj;
            Tag tag = this._tag;
            if (tag == mediaInfo._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$MediaInfo$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2 && ((mediaMetadata = this.metadataValue) == (mediaMetadata2 = mediaInfo.metadataValue) || mediaMetadata.equals(mediaMetadata2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public MediaMetadata getMetadataValue() {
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

    public boolean isPending() {
        return this._tag == Tag.PENDING;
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
