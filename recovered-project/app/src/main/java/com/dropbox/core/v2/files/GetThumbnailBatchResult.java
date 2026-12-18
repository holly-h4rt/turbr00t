package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.GetThumbnailBatchResultEntry;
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
/* loaded from: classes.dex */
public class GetThumbnailBatchResult {
    protected final List<GetThumbnailBatchResultEntry> entries;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetThumbnailBatchResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetThumbnailBatchResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GetThumbnailBatchResult getThumbnailBatchResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("entries", f61Var)) {
                        list = (List) StoneSerializers.list(GetThumbnailBatchResultEntry.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    getThumbnailBatchResult = new GetThumbnailBatchResult(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(getThumbnailBatchResult, getThumbnailBatchResult.toStringMultiline());
                    return getThumbnailBatchResult;
                }
                m5288 = "Required field \"entries\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return getThumbnailBatchResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetThumbnailBatchResult getThumbnailBatchResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("entries");
            StoneSerializers.list(GetThumbnailBatchResultEntry.Serializer.INSTANCE).serialize((StoneSerializer) getThumbnailBatchResult.entries, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetThumbnailBatchResult(List<GetThumbnailBatchResultEntry> list) {
        if (list == null) {
            jk.m6316("Required value for 'entries' is null");
            throw null;
        }
        Iterator<GetThumbnailBatchResultEntry> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'entries' is null");
                throw null;
            }
        }
        this.entries = list;
    }

    public boolean equals(Object obj) {
        List<GetThumbnailBatchResultEntry> list;
        List<GetThumbnailBatchResultEntry> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.entries) == (list2 = ((GetThumbnailBatchResult) obj).entries) || list.equals(list2));
        }
        return true;
    }

    public List<GetThumbnailBatchResultEntry> getEntries() {
        return this.entries;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.entries});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
