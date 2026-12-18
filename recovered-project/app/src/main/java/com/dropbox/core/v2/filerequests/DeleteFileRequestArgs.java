package com.dropbox.core.v2.filerequests;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DeleteFileRequestArgs {
    protected final List<String> ids;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<DeleteFileRequestArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeleteFileRequestArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DeleteFileRequestArgs deleteFileRequestArgs = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("ids", f61Var)) {
                        list = (List) vs1.O(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    deleteFileRequestArgs = new DeleteFileRequestArgs(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(deleteFileRequestArgs, deleteFileRequestArgs.toStringMultiline());
                    return deleteFileRequestArgs;
                }
                m5288 = "Required field \"ids\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return deleteFileRequestArgs;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeleteFileRequestArgs deleteFileRequestArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("ids", w51Var).serialize((StoneSerializer) deleteFileRequestArgs.ids, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeleteFileRequestArgs(List<String> list) {
        if (list == null) {
            jk.m6316("Required value for 'ids' is null");
            throw null;
        }
        for (String str : list) {
            if (str == null) {
                jk.m6316("An item in list 'ids' is null");
                throw null;
            }
            if (str.length() < 1) {
                jk.m6316("Stringan item in list 'ids' is shorter than 1");
                throw null;
            }
            if (!Pattern.matches("[-_0-9a-zA-Z]+", str)) {
                jk.m6316("Stringan item in list 'ids' does not match pattern");
                throw null;
            }
        }
        this.ids = list;
    }

    public boolean equals(Object obj) {
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.ids) == (list2 = ((DeleteFileRequestArgs) obj).ids) || list.equals(list2));
        }
        return true;
    }

    public List<String> getIds() {
        return this.ids;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.ids});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
