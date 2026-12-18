package com.dropbox.core.v2.files;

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
public class PaperUpdateResult {
    protected final long paperRevision;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperUpdateResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperUpdateResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperUpdateResult paperUpdateResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("paper_revision", f61Var)) {
                        l = StoneSerializers.int64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l != null) {
                    paperUpdateResult = new PaperUpdateResult(l.longValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(paperUpdateResult, paperUpdateResult.toStringMultiline());
                    return paperUpdateResult;
                }
                m5288 = "Required field \"paper_revision\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperUpdateResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperUpdateResult paperUpdateResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("paper_revision");
            StoneSerializers.int64().serialize((StoneSerializer<Long>) Long.valueOf(paperUpdateResult.paperRevision), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperUpdateResult(long j) {
        this.paperRevision = j;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && this.paperRevision == ((PaperUpdateResult) obj).paperRevision;
        }
        return true;
    }

    public long getPaperRevision() {
        return this.paperRevision;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.paperRevision)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
