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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SymlinkInfo {
    protected final String target;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SymlinkInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SymlinkInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SymlinkInfo symlinkInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("target", f61Var)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    symlinkInfo = new SymlinkInfo(str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(symlinkInfo, symlinkInfo.toStringMultiline());
                    return symlinkInfo;
                }
                m5288 = "Required field \"target\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return symlinkInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SymlinkInfo symlinkInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("target");
            StoneSerializers.string().serialize((StoneSerializer<String>) symlinkInfo.target, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SymlinkInfo(String str) {
        if (str != null) {
            this.target = str;
        } else {
            jk.m6316("Required value for 'target' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.target) == (str2 = ((SymlinkInfo) obj).target) || str.equals(str2));
        }
        return true;
    }

    public String getTarget() {
        return this.target;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.target});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
