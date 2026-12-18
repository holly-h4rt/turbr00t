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
public class PaperContentAddToFolderDetails {
    protected final String eventUuid;
    protected final long parentAssetIndex;
    protected final long targetAssetIndex;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperContentAddToFolderDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperContentAddToFolderDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                String str2 = null;
                Long l2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("event_uuid".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("target_asset_index".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("parent_asset_index".equals(mo4081)) {
                        l2 = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"event_uuid\" missing.";
                } else if (l == null) {
                    m5288 = "Required field \"target_asset_index\" missing.";
                } else {
                    if (l2 != null) {
                        PaperContentAddToFolderDetails paperContentAddToFolderDetails = new PaperContentAddToFolderDetails(str2, l.longValue(), l2.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperContentAddToFolderDetails, paperContentAddToFolderDetails.toStringMultiline());
                        return paperContentAddToFolderDetails;
                    }
                    m5288 = "Required field \"parent_asset_index\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperContentAddToFolderDetails paperContentAddToFolderDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("event_uuid");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperContentAddToFolderDetails.eventUuid, w51Var);
            w51Var.mo5803("target_asset_index");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(paperContentAddToFolderDetails.targetAssetIndex), w51Var);
            w51Var.mo5803("parent_asset_index");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(paperContentAddToFolderDetails.parentAssetIndex), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperContentAddToFolderDetails(String str, long j, long j2) {
        if (str == null) {
            jk.m6316("Required value for 'eventUuid' is null");
            throw null;
        }
        this.eventUuid = str;
        this.targetAssetIndex = j;
        this.parentAssetIndex = j2;
    }

    public boolean equals(Object obj) {
        PaperContentAddToFolderDetails paperContentAddToFolderDetails;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.eventUuid) == (str2 = (paperContentAddToFolderDetails = (PaperContentAddToFolderDetails) obj).eventUuid) || str.equals(str2)) && this.targetAssetIndex == paperContentAddToFolderDetails.targetAssetIndex && this.parentAssetIndex == paperContentAddToFolderDetails.parentAssetIndex;
        }
        return true;
    }

    public String getEventUuid() {
        return this.eventUuid;
    }

    public long getParentAssetIndex() {
        return this.parentAssetIndex;
    }

    public long getTargetAssetIndex() {
        return this.targetAssetIndex;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.eventUuid, Long.valueOf(this.targetAssetIndex), Long.valueOf(this.parentAssetIndex)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
