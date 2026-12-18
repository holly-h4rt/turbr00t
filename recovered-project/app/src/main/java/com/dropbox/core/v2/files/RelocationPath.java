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
public class RelocationPath {
    protected final String fromPath;
    protected final String toPath;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RelocationPath> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RelocationPath deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RelocationPath relocationPath = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("from_path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("to_path".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"from_path\" missing.";
                } else {
                    if (str3 != null) {
                        relocationPath = new RelocationPath(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(relocationPath, relocationPath.toStringMultiline());
                        return relocationPath;
                    }
                    m5288 = "Required field \"to_path\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return relocationPath;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RelocationPath relocationPath, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("from_path");
            zw1.m10459(StoneSerializers.string(), relocationPath.fromPath, w51Var, "to_path").serialize((StoneSerializer) relocationPath.toPath, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RelocationPath(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'fromPath' is null");
            throw null;
        }
        if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
            jk.m6316("String 'fromPath' does not match pattern");
            throw null;
        }
        this.fromPath = str;
        if (str2 == null) {
            jk.m6316("Required value for 'toPath' is null");
            throw null;
        }
        if (Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str2)) {
            this.toPath = str2;
        } else {
            jk.m6316("String 'toPath' does not match pattern");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        RelocationPath relocationPath;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.fromPath) == (str2 = (relocationPath = (RelocationPath) obj).fromPath) || str.equals(str2)) && ((str3 = this.toPath) == (str4 = relocationPath.toPath) || str3.equals(str4));
        }
        return true;
    }

    public String getFromPath() {
        return this.fromPath;
    }

    public String getToPath() {
        return this.toPath;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.fromPath, this.toPath});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
