package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.RelocateAssetReferencesLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FileSaveCopyReferenceDetails {
    protected final List<RelocateAssetReferencesLogInfo> relocateActionDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileSaveCopyReferenceDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileSaveCopyReferenceDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileSaveCopyReferenceDetails fileSaveCopyReferenceDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("relocate_action_details", f61Var)) {
                        list = (List) StoneSerializers.list(RelocateAssetReferencesLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    fileSaveCopyReferenceDetails = new FileSaveCopyReferenceDetails(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(fileSaveCopyReferenceDetails, fileSaveCopyReferenceDetails.toStringMultiline());
                    return fileSaveCopyReferenceDetails;
                }
                m5288 = "Required field \"relocate_action_details\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileSaveCopyReferenceDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileSaveCopyReferenceDetails fileSaveCopyReferenceDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("relocate_action_details");
            StoneSerializers.list(RelocateAssetReferencesLogInfo.Serializer.INSTANCE).serialize((StoneSerializer) fileSaveCopyReferenceDetails.relocateActionDetails, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileSaveCopyReferenceDetails(List<RelocateAssetReferencesLogInfo> list) {
        if (list == null) {
            jk.m6316("Required value for 'relocateActionDetails' is null");
            throw null;
        }
        Iterator<RelocateAssetReferencesLogInfo> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'relocateActionDetails' is null");
                throw null;
            }
        }
        this.relocateActionDetails = list;
    }

    public boolean equals(Object obj) {
        List<RelocateAssetReferencesLogInfo> list;
        List<RelocateAssetReferencesLogInfo> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.relocateActionDetails) == (list2 = ((FileSaveCopyReferenceDetails) obj).relocateActionDetails) || list.equals(list2));
        }
        return true;
    }

    public List<RelocateAssetReferencesLogInfo> getRelocateActionDetails() {
        return this.relocateActionDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.relocateActionDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
