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
public class DeleteArg {
    protected final String parentRev;
    protected final String path;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<DeleteArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeleteArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DeleteArg deleteArg = null;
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
                    } else if ("parent_rev".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    deleteArg = new DeleteArg(str2, str3);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(deleteArg, deleteArg.toStringMultiline());
                    return deleteArg;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return deleteArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeleteArg deleteArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) deleteArg.path, w51Var);
            if (deleteArg.parentRev != null) {
                zw1.m10447("parent_rev", w51Var).serialize((StoneSerializer) deleteArg.parentRev, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeleteArg(String str) {
        this(str, null);
    }

    public DeleteArg(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (str2 != null) {
            if (str2.length() < 9) {
                jk.m6316("String 'parentRev' is shorter than 9");
                throw null;
            }
            if (!Pattern.matches("[0-9a-f]+", str2)) {
                jk.m6316("String 'parentRev' does not match pattern");
                throw null;
            }
        }
        this.parentRev = str2;
    }

    public boolean equals(Object obj) {
        DeleteArg deleteArg;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (deleteArg = (DeleteArg) obj).path) || str.equals(str2))) {
            String str3 = this.parentRev;
            String str4 = deleteArg.parentRev;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getParentRev() {
        return this.parentRev;
    }

    public String getPath() {
        return this.path;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.parentRev});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
