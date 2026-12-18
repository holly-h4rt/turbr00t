package com.dropbox.core.v2.paper;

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
public class Folder {
    protected final String id;
    protected final String name;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<Folder> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public Folder deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            Folder folder = null;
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
                    if ("id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"id\" missing.";
                } else {
                    if (str3 != null) {
                        folder = new Folder(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(folder, folder.toStringMultiline());
                        return folder;
                    }
                    m5288 = "Required field \"name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return folder;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(Folder folder, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            zw1.m10459(StoneSerializers.string(), folder.id, w51Var, "name").serialize((StoneSerializer) folder.name, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public Folder(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        this.id = str;
        if (str2 != null) {
            this.name = str2;
        } else {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        Folder folder;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.id) == (str2 = (folder = (Folder) obj).id) || str.equals(str2)) && ((str3 = this.name) == (str4 = folder.name) || str3.equals(str4));
        }
        return true;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.name});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
