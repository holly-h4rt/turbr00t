package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class PaperContentRemoveFromFolderDetails {
    protected final String eventUuid;
    protected final Long parentAssetIndex;
    protected final Long targetAssetIndex;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final String eventUuid;
        protected Long parentAssetIndex;
        protected Long targetAssetIndex;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'eventUuid' is null");
                throw null;
            }
            this.eventUuid = str;
            this.targetAssetIndex = null;
            this.parentAssetIndex = null;
        }

        public PaperContentRemoveFromFolderDetails build() {
            return new PaperContentRemoveFromFolderDetails(this.eventUuid, this.targetAssetIndex, this.parentAssetIndex);
        }

        public Builder withParentAssetIndex(Long l) {
            this.parentAssetIndex = l;
            return this;
        }

        public Builder withTargetAssetIndex(Long l) {
            this.targetAssetIndex = l;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperContentRemoveFromFolderDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperContentRemoveFromFolderDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperContentRemoveFromFolderDetails paperContentRemoveFromFolderDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                Long l = null;
                Long l2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("event_uuid".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("target_asset_index".equals(mo4081)) {
                        l = (Long) StoneSerializers.nullable(StoneSerializers.uInt64()).deserialize(f61Var);
                    } else if ("parent_asset_index".equals(mo4081)) {
                        l2 = (Long) StoneSerializers.nullable(StoneSerializers.uInt64()).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    paperContentRemoveFromFolderDetails = new PaperContentRemoveFromFolderDetails(str2, l, l2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(paperContentRemoveFromFolderDetails, paperContentRemoveFromFolderDetails.toStringMultiline());
                    return paperContentRemoveFromFolderDetails;
                }
                m5288 = "Required field \"event_uuid\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperContentRemoveFromFolderDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperContentRemoveFromFolderDetails paperContentRemoveFromFolderDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("event_uuid");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperContentRemoveFromFolderDetails.eventUuid, w51Var);
            if (paperContentRemoveFromFolderDetails.targetAssetIndex != null) {
                w51Var.mo5803("target_asset_index");
                StoneSerializers.nullable(StoneSerializers.uInt64()).serialize((StoneSerializer) paperContentRemoveFromFolderDetails.targetAssetIndex, w51Var);
            }
            if (paperContentRemoveFromFolderDetails.parentAssetIndex != null) {
                w51Var.mo5803("parent_asset_index");
                StoneSerializers.nullable(StoneSerializers.uInt64()).serialize((StoneSerializer) paperContentRemoveFromFolderDetails.parentAssetIndex, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperContentRemoveFromFolderDetails(String str) {
        this(str, null, null);
    }

    public PaperContentRemoveFromFolderDetails(String str, Long l, Long l2) {
        if (str == null) {
            jk.m6316("Required value for 'eventUuid' is null");
            throw null;
        }
        this.eventUuid = str;
        this.targetAssetIndex = l;
        this.parentAssetIndex = l2;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        PaperContentRemoveFromFolderDetails paperContentRemoveFromFolderDetails;
        String str;
        String str2;
        Long l;
        Long l2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.eventUuid) == (str2 = (paperContentRemoveFromFolderDetails = (PaperContentRemoveFromFolderDetails) obj).eventUuid) || str.equals(str2)) && ((l = this.targetAssetIndex) == (l2 = paperContentRemoveFromFolderDetails.targetAssetIndex) || (l != null && l.equals(l2))))) {
            Long l3 = this.parentAssetIndex;
            Long l4 = paperContentRemoveFromFolderDetails.parentAssetIndex;
            if (l3 == l4) {
                return true;
            }
            if (l3 != null && l3.equals(l4)) {
                return true;
            }
        }
        return false;
    }

    public String getEventUuid() {
        return this.eventUuid;
    }

    public Long getParentAssetIndex() {
        return this.parentAssetIndex;
    }

    public Long getTargetAssetIndex() {
        return this.targetAssetIndex;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.eventUuid, this.targetAssetIndex, this.parentAssetIndex});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
