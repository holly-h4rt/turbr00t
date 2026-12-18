package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.Metadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RelocationResult extends FileOpsResult {
    protected final Metadata metadata;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RelocationResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RelocationResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RelocationResult relocationResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Metadata metadata = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("metadata", f61Var)) {
                        metadata = Metadata.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (metadata != null) {
                    relocationResult = new RelocationResult(metadata);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(relocationResult, relocationResult.toStringMultiline());
                    return relocationResult;
                }
                m5288 = "Required field \"metadata\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return relocationResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RelocationResult relocationResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("metadata");
            Metadata.Serializer.INSTANCE.serialize((Metadata.Serializer) relocationResult.metadata, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RelocationResult(Metadata metadata) {
        if (metadata != null) {
            this.metadata = metadata;
        } else {
            jk.m6316("Required value for 'metadata' is null");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.files.FileOpsResult
    public boolean equals(Object obj) {
        Metadata metadata;
        Metadata metadata2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((metadata = this.metadata) == (metadata2 = ((RelocationResult) obj).metadata) || metadata.equals(metadata2));
        }
        return true;
    }

    public Metadata getMetadata() {
        return this.metadata;
    }

    @Override // com.dropbox.core.v2.files.FileOpsResult
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.metadata});
    }

    @Override // com.dropbox.core.v2.files.FileOpsResult
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.files.FileOpsResult
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
