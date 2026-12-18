package com.dropbox.core.v2.filerequests;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.filerequests.FileRequest;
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
public class DeleteAllClosedFileRequestsResult {
    protected final List<FileRequest> fileRequests;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<DeleteAllClosedFileRequestsResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeleteAllClosedFileRequestsResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DeleteAllClosedFileRequestsResult deleteAllClosedFileRequestsResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("file_requests", f61Var)) {
                        list = (List) StoneSerializers.list(FileRequest.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    deleteAllClosedFileRequestsResult = new DeleteAllClosedFileRequestsResult(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(deleteAllClosedFileRequestsResult, deleteAllClosedFileRequestsResult.toStringMultiline());
                    return deleteAllClosedFileRequestsResult;
                }
                m5288 = "Required field \"file_requests\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return deleteAllClosedFileRequestsResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeleteAllClosedFileRequestsResult deleteAllClosedFileRequestsResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("file_requests");
            StoneSerializers.list(FileRequest.Serializer.INSTANCE).serialize((StoneSerializer) deleteAllClosedFileRequestsResult.fileRequests, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeleteAllClosedFileRequestsResult(List<FileRequest> list) {
        if (list == null) {
            jk.m6316("Required value for 'fileRequests' is null");
            throw null;
        }
        Iterator<FileRequest> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'fileRequests' is null");
                throw null;
            }
        }
        this.fileRequests = list;
    }

    public boolean equals(Object obj) {
        List<FileRequest> list;
        List<FileRequest> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.fileRequests) == (list2 = ((DeleteAllClosedFileRequestsResult) obj).fileRequests) || list.equals(list2));
        }
        return true;
    }

    public List<FileRequest> getFileRequests() {
        return this.fileRequests;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.fileRequests});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
