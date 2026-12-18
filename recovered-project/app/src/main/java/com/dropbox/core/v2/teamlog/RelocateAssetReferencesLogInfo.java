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
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class RelocateAssetReferencesLogInfo {
    protected final long destAssetIndex;
    protected final long srcAssetIndex;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<RelocateAssetReferencesLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RelocateAssetReferencesLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RelocateAssetReferencesLogInfo relocateAssetReferencesLogInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                Long l2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("src_asset_index".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("dest_asset_index".equals(mo4081)) {
                        l2 = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l == null) {
                    m5288 = "Required field \"src_asset_index\" missing.";
                } else {
                    if (l2 != null) {
                        relocateAssetReferencesLogInfo = new RelocateAssetReferencesLogInfo(l.longValue(), l2.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(relocateAssetReferencesLogInfo, relocateAssetReferencesLogInfo.toStringMultiline());
                        return relocateAssetReferencesLogInfo;
                    }
                    m5288 = "Required field \"dest_asset_index\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return relocateAssetReferencesLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RelocateAssetReferencesLogInfo relocateAssetReferencesLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("src_asset_index");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(relocateAssetReferencesLogInfo.srcAssetIndex), w51Var);
            w51Var.mo5803("dest_asset_index");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(relocateAssetReferencesLogInfo.destAssetIndex), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RelocateAssetReferencesLogInfo(long j, long j2) {
        this.srcAssetIndex = j;
        this.destAssetIndex = j2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            RelocateAssetReferencesLogInfo relocateAssetReferencesLogInfo = (RelocateAssetReferencesLogInfo) obj;
            if (this.srcAssetIndex == relocateAssetReferencesLogInfo.srcAssetIndex && this.destAssetIndex == relocateAssetReferencesLogInfo.destAssetIndex) {
                return true;
            }
        }
        return false;
    }

    public long getDestAssetIndex() {
        return this.destAssetIndex;
    }

    public long getSrcAssetIndex() {
        return this.srcAssetIndex;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.srcAssetIndex), Long.valueOf(this.destAssetIndex)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
