package com.dropbox.core.v2.filerequests;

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
/* loaded from: classes.dex */
public class CountFileRequestsResult {
    protected final long fileRequestCount;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<CountFileRequestsResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public CountFileRequestsResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            CountFileRequestsResult countFileRequestsResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("file_request_count", f61Var)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l != null) {
                    countFileRequestsResult = new CountFileRequestsResult(l.longValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(countFileRequestsResult, countFileRequestsResult.toStringMultiline());
                    return countFileRequestsResult;
                }
                m5288 = "Required field \"file_request_count\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return countFileRequestsResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(CountFileRequestsResult countFileRequestsResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("file_request_count");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(countFileRequestsResult.fileRequestCount), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public CountFileRequestsResult(long j) {
        this.fileRequestCount = j;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && this.fileRequestCount == ((CountFileRequestsResult) obj).fileRequestCount;
        }
        return true;
    }

    public long getFileRequestCount() {
        return this.fileRequestCount;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.fileRequestCount)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
