package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.FileLockContent;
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
public class FileLock {
    protected final FileLockContent content;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<FileLock> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileLock deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileLock fileLock = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FileLockContent fileLockContent = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("content", f61Var)) {
                        fileLockContent = FileLockContent.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fileLockContent != null) {
                    fileLock = new FileLock(fileLockContent);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(fileLock, fileLock.toStringMultiline());
                    return fileLock;
                }
                m5288 = "Required field \"content\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileLock;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileLock fileLock, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("content");
            FileLockContent.Serializer.INSTANCE.serialize(fileLock.content, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileLock(FileLockContent fileLockContent) {
        if (fileLockContent != null) {
            this.content = fileLockContent;
        } else {
            jk.m6316("Required value for 'content' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        FileLockContent fileLockContent;
        FileLockContent fileLockContent2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((fileLockContent = this.content) == (fileLockContent2 = ((FileLock) obj).content) || fileLockContent.equals(fileLockContent2));
        }
        return true;
    }

    public FileLockContent getContent() {
        return this.content;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.content});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
