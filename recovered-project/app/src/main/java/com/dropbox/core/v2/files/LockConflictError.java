package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.FileLock;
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
public class LockConflictError {
    protected final FileLock lock;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LockConflictError> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LockConflictError deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LockConflictError lockConflictError = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FileLock fileLock = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("lock", f61Var)) {
                        fileLock = FileLock.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fileLock != null) {
                    lockConflictError = new LockConflictError(fileLock);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(lockConflictError, lockConflictError.toStringMultiline());
                    return lockConflictError;
                }
                m5288 = "Required field \"lock\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return lockConflictError;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LockConflictError lockConflictError, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("lock");
            FileLock.Serializer.INSTANCE.serialize((FileLock.Serializer) lockConflictError.lock, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LockConflictError(FileLock fileLock) {
        if (fileLock != null) {
            this.lock = fileLock;
        } else {
            jk.m6316("Required value for 'lock' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        FileLock fileLock;
        FileLock fileLock2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((fileLock = this.lock) == (fileLock2 = ((LockConflictError) obj).lock) || fileLock.equals(fileLock2));
        }
        return true;
    }

    public FileLock getLock() {
        return this.lock;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.lock});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
