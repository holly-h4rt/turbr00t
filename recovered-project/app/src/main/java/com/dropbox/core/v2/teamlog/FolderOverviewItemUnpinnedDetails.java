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
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FolderOverviewItemUnpinnedDetails {
    protected final long folderOverviewLocationAsset;
    protected final List<Long> pinnedItemsAssetIndices;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FolderOverviewItemUnpinnedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FolderOverviewItemUnpinnedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FolderOverviewItemUnpinnedDetails folderOverviewItemUnpinnedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("folder_overview_location_asset".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("pinned_items_asset_indices".equals(mo4081)) {
                        list = (List) StoneSerializers.list(StoneSerializers.uInt64()).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l == null) {
                    m5288 = "Required field \"folder_overview_location_asset\" missing.";
                } else {
                    if (list != null) {
                        folderOverviewItemUnpinnedDetails = new FolderOverviewItemUnpinnedDetails(l.longValue(), list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(folderOverviewItemUnpinnedDetails, folderOverviewItemUnpinnedDetails.toStringMultiline());
                        return folderOverviewItemUnpinnedDetails;
                    }
                    m5288 = "Required field \"pinned_items_asset_indices\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return folderOverviewItemUnpinnedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FolderOverviewItemUnpinnedDetails folderOverviewItemUnpinnedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("folder_overview_location_asset");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(folderOverviewItemUnpinnedDetails.folderOverviewLocationAsset), w51Var);
            w51Var.mo5803("pinned_items_asset_indices");
            StoneSerializers.list(StoneSerializers.uInt64()).serialize((StoneSerializer) folderOverviewItemUnpinnedDetails.pinnedItemsAssetIndices, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FolderOverviewItemUnpinnedDetails(long j, List<Long> list) {
        this.folderOverviewLocationAsset = j;
        if (list == null) {
            jk.m6316("Required value for 'pinnedItemsAssetIndices' is null");
            throw null;
        }
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'pinnedItemsAssetIndices' is null");
                throw null;
            }
        }
        this.pinnedItemsAssetIndices = list;
    }

    public boolean equals(Object obj) {
        List<Long> list;
        List<Long> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            FolderOverviewItemUnpinnedDetails folderOverviewItemUnpinnedDetails = (FolderOverviewItemUnpinnedDetails) obj;
            if (this.folderOverviewLocationAsset == folderOverviewItemUnpinnedDetails.folderOverviewLocationAsset && ((list = this.pinnedItemsAssetIndices) == (list2 = folderOverviewItemUnpinnedDetails.pinnedItemsAssetIndices) || list.equals(list2))) {
                return true;
            }
        }
        return false;
    }

    public long getFolderOverviewLocationAsset() {
        return this.folderOverviewLocationAsset;
    }

    public List<Long> getPinnedItemsAssetIndices() {
        return this.pinnedItemsAssetIndices;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.folderOverviewLocationAsset), this.pinnedItemsAssetIndices});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
