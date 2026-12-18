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
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FolderOverviewDescriptionChangedDetails {
    protected final long folderOverviewLocationAsset;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FolderOverviewDescriptionChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FolderOverviewDescriptionChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FolderOverviewDescriptionChangedDetails folderOverviewDescriptionChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("folder_overview_location_asset", f61Var)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l != null) {
                    folderOverviewDescriptionChangedDetails = new FolderOverviewDescriptionChangedDetails(l.longValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(folderOverviewDescriptionChangedDetails, folderOverviewDescriptionChangedDetails.toStringMultiline());
                    return folderOverviewDescriptionChangedDetails;
                }
                m5288 = "Required field \"folder_overview_location_asset\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return folderOverviewDescriptionChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FolderOverviewDescriptionChangedDetails folderOverviewDescriptionChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("folder_overview_location_asset");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(folderOverviewDescriptionChangedDetails.folderOverviewLocationAsset), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FolderOverviewDescriptionChangedDetails(long j) {
        this.folderOverviewLocationAsset = j;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && this.folderOverviewLocationAsset == ((FolderOverviewDescriptionChangedDetails) obj).folderOverviewLocationAsset;
        }
        return true;
    }

    public long getFolderOverviewLocationAsset() {
        return this.folderOverviewLocationAsset;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.folderOverviewLocationAsset)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
