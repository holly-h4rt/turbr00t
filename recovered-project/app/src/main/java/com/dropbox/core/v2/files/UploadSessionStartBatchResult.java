package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UploadSessionStartBatchResult {
    protected final List<String> sessionIds;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UploadSessionStartBatchResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UploadSessionStartBatchResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UploadSessionStartBatchResult uploadSessionStartBatchResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("session_ids", f61Var)) {
                        list = (List) vs1.O(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    uploadSessionStartBatchResult = new UploadSessionStartBatchResult(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(uploadSessionStartBatchResult, uploadSessionStartBatchResult.toStringMultiline());
                    return uploadSessionStartBatchResult;
                }
                m5288 = "Required field \"session_ids\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return uploadSessionStartBatchResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UploadSessionStartBatchResult uploadSessionStartBatchResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("session_ids", w51Var).serialize((StoneSerializer) uploadSessionStartBatchResult.sessionIds, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UploadSessionStartBatchResult(List<String> list) {
        if (list == null) {
            jk.m6316("Required value for 'sessionIds' is null");
            throw null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'sessionIds' is null");
                throw null;
            }
        }
        this.sessionIds = list;
    }

    public boolean equals(Object obj) {
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.sessionIds) == (list2 = ((UploadSessionStartBatchResult) obj).sessionIds) || list.equals(list2));
        }
        return true;
    }

    public List<String> getSessionIds() {
        return this.sessionIds;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sessionIds});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
