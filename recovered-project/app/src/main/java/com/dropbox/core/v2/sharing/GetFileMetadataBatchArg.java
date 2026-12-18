package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.FileAction;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetFileMetadataBatchArg {
    protected final List<FileAction> actions;
    protected final List<String> files;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetFileMetadataBatchArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetFileMetadataBatchArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GetFileMetadataBatchArg getFileMetadataBatchArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                List list2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("files".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("actions".equals(mo4081)) {
                        list2 = (List) StoneSerializers.nullable(StoneSerializers.list(FileAction.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    getFileMetadataBatchArg = new GetFileMetadataBatchArg(list, list2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(getFileMetadataBatchArg, getFileMetadataBatchArg.toStringMultiline());
                    return getFileMetadataBatchArg;
                }
                m5288 = "Required field \"files\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return getFileMetadataBatchArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetFileMetadataBatchArg getFileMetadataBatchArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("files", w51Var).serialize((StoneSerializer) getFileMetadataBatchArg.files, w51Var);
            if (getFileMetadataBatchArg.actions != null) {
                w51Var.mo5803("actions");
                StoneSerializers.nullable(StoneSerializers.list(FileAction.Serializer.INSTANCE)).serialize((StoneSerializer) getFileMetadataBatchArg.actions, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetFileMetadataBatchArg(List<String> list) {
        this(list, null);
    }

    public GetFileMetadataBatchArg(List<String> list, List<FileAction> list2) {
        if (list == null) {
            jk.m6316("Required value for 'files' is null");
            throw null;
        }
        if (list.size() > 100) {
            jk.m6316("List 'files' has more than 100 items");
            throw null;
        }
        for (String str : list) {
            if (str == null) {
                jk.m6316("An item in list 'files' is null");
                throw null;
            }
            if (str.length() < 1) {
                jk.m6316("Stringan item in list 'files' is shorter than 1");
                throw null;
            }
            if (!Pattern.matches("((/|id:).*|nspath:[0-9]+:.*)|ns:[0-9]+(/.*)?", str)) {
                jk.m6316("Stringan item in list 'files' does not match pattern");
                throw null;
            }
        }
        this.files = list;
        if (list2 != null) {
            Iterator<FileAction> it = list2.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'actions' is null");
                    throw null;
                }
            }
        }
        this.actions = list2;
    }

    public boolean equals(Object obj) {
        GetFileMetadataBatchArg getFileMetadataBatchArg;
        List<String> list;
        List<String> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((list = this.files) == (list2 = (getFileMetadataBatchArg = (GetFileMetadataBatchArg) obj).files) || list.equals(list2))) {
            List<FileAction> list3 = this.actions;
            List<FileAction> list4 = getFileMetadataBatchArg.actions;
            if (list3 == list4) {
                return true;
            }
            if (list3 != null && list3.equals(list4)) {
                return true;
            }
        }
        return false;
    }

    public List<FileAction> getActions() {
        return this.actions;
    }

    public List<String> getFiles() {
        return this.files;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.files, this.actions});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
