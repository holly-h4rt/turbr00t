package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.FileLock;
import com.dropbox.core.v2.files.Metadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LockFileResult {
    protected final FileLock lock;
    protected final Metadata metadata;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LockFileResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LockFileResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LockFileResult lockFileResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Metadata metadata = null;
                FileLock fileLock = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("metadata".equals(mo4081)) {
                        metadata = Metadata.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("lock".equals(mo4081)) {
                        fileLock = FileLock.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (metadata == null) {
                    m5288 = "Required field \"metadata\" missing.";
                } else {
                    if (fileLock != null) {
                        lockFileResult = new LockFileResult(metadata, fileLock);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(lockFileResult, lockFileResult.toStringMultiline());
                        return lockFileResult;
                    }
                    m5288 = "Required field \"lock\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return lockFileResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LockFileResult lockFileResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("metadata");
            Metadata.Serializer.INSTANCE.serialize((Metadata.Serializer) lockFileResult.metadata, w51Var);
            w51Var.mo5803("lock");
            FileLock.Serializer.INSTANCE.serialize((FileLock.Serializer) lockFileResult.lock, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LockFileResult(Metadata metadata, FileLock fileLock) {
        if (metadata == null) {
            jk.m6316("Required value for 'metadata' is null");
            throw null;
        }
        this.metadata = metadata;
        if (fileLock != null) {
            this.lock = fileLock;
        } else {
            jk.m6316("Required value for 'lock' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        LockFileResult lockFileResult;
        Metadata metadata;
        Metadata metadata2;
        FileLock fileLock;
        FileLock fileLock2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((metadata = this.metadata) == (metadata2 = (lockFileResult = (LockFileResult) obj).metadata) || metadata.equals(metadata2)) && ((fileLock = this.lock) == (fileLock2 = lockFileResult.lock) || fileLock.equals(fileLock2));
        }
        return true;
    }

    public FileLock getLock() {
        return this.lock;
    }

    public Metadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.metadata, this.lock});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
