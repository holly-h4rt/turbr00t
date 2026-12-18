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
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LockFileArg {
    protected final String path;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LockFileArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LockFileArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LockFileArg lockFileArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("path", f61Var)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    lockFileArg = new LockFileArg(str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(lockFileArg, lockFileArg.toStringMultiline());
                    return lockFileArg;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return lockFileArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LockFileArg lockFileArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) lockFileArg.path, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LockFileArg(String str) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
            this.path = str;
        } else {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = ((LockFileArg) obj).path) || str.equals(str2));
        }
        return true;
    }

    public String getPath() {
        return this.path;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
