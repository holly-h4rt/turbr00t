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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RemoveTagArg {
    protected final String path;
    protected final String tagText;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RemoveTagArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RemoveTagArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RemoveTagArg removeTagArg = null;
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
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("tag_text".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"path\" missing.";
                } else {
                    if (str3 != null) {
                        removeTagArg = new RemoveTagArg(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(removeTagArg, removeTagArg.toStringMultiline());
                        return removeTagArg;
                    }
                    m5288 = "Required field \"tag_text\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return removeTagArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RemoveTagArg removeTagArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            zw1.m10459(StoneSerializers.string(), removeTagArg.path, w51Var, "tag_text").serialize((StoneSerializer) removeTagArg.tagText, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RemoveTagArg(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("/(.|[\\r\\n])*", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (str2 == null) {
            jk.m6316("Required value for 'tagText' is null");
            throw null;
        }
        if (str2.length() < 1) {
            jk.m6316("String 'tagText' is shorter than 1");
            throw null;
        }
        if (str2.length() > 32) {
            jk.m6316("String 'tagText' is longer than 32");
            throw null;
        }
        if (Pattern.matches("[\\w]+", str2)) {
            this.tagText = str2;
        } else {
            jk.m6316("String 'tagText' does not match pattern");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        RemoveTagArg removeTagArg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (removeTagArg = (RemoveTagArg) obj).path) || str.equals(str2)) && ((str3 = this.tagText) == (str4 = removeTagArg.tagText) || str3.equals(str4));
        }
        return true;
    }

    public String getPath() {
        return this.path;
    }

    public String getTagText() {
        return this.tagText;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.tagText});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
