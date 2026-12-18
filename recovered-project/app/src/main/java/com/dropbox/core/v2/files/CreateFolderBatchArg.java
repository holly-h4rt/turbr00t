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
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateFolderBatchArg {
    protected final boolean autorename;
    protected final boolean forceAsync;
    protected final List<String> paths;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected boolean autorename;
        protected boolean forceAsync;
        protected final List<String> paths;

        public Builder(List<String> list) {
            if (list == null) {
                jk.m6316("Required value for 'paths' is null");
                throw null;
            }
            if (list.size() > 10000) {
                jk.m6316("List 'paths' has more than 10000 items");
                throw null;
            }
            for (String str : list) {
                if (str == null) {
                    jk.m6316("An item in list 'paths' is null");
                    throw null;
                }
                if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)", str)) {
                    jk.m6316("Stringan item in list 'paths' does not match pattern");
                    throw null;
                }
            }
            this.paths = list;
            this.autorename = false;
            this.forceAsync = false;
        }

        public CreateFolderBatchArg build() {
            return new CreateFolderBatchArg(this.paths, this.autorename, this.forceAsync);
        }

        public Builder withAutorename(Boolean bool) {
            this.autorename = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withForceAsync(Boolean bool) {
            this.forceAsync = bool != null ? bool.booleanValue() : false;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<CreateFolderBatchArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public CreateFolderBatchArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            CreateFolderBatchArg createFolderBatchArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                List list = null;
                Boolean bool2 = bool;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("paths".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("autorename".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("force_async".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    createFolderBatchArg = new CreateFolderBatchArg(list, bool.booleanValue(), bool2.booleanValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(createFolderBatchArg, createFolderBatchArg.toStringMultiline());
                    return createFolderBatchArg;
                }
                m5288 = "Required field \"paths\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return createFolderBatchArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(CreateFolderBatchArg createFolderBatchArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9744(createFolderBatchArg.autorename, vs1.m9739(vs1.m9753("paths", w51Var), createFolderBatchArg.paths, w51Var, "autorename"), w51Var, "force_async").serialize((StoneSerializer) Boolean.valueOf(createFolderBatchArg.forceAsync), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public CreateFolderBatchArg(List<String> list) {
        this(list, false, false);
    }

    public CreateFolderBatchArg(List<String> list, boolean z, boolean z2) {
        if (list == null) {
            jk.m6316("Required value for 'paths' is null");
            throw null;
        }
        if (list.size() > 10000) {
            jk.m6316("List 'paths' has more than 10000 items");
            throw null;
        }
        for (String str : list) {
            if (str == null) {
                jk.m6316("An item in list 'paths' is null");
                throw null;
            }
            if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)", str)) {
                jk.m6316("Stringan item in list 'paths' does not match pattern");
                throw null;
            }
        }
        this.paths = list;
        this.autorename = z;
        this.forceAsync = z2;
    }

    public static Builder newBuilder(List<String> list) {
        return new Builder(list);
    }

    public boolean equals(Object obj) {
        CreateFolderBatchArg createFolderBatchArg;
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.paths) == (list2 = (createFolderBatchArg = (CreateFolderBatchArg) obj).paths) || list.equals(list2)) && this.autorename == createFolderBatchArg.autorename && this.forceAsync == createFolderBatchArg.forceAsync;
        }
        return true;
    }

    public boolean getAutorename() {
        return this.autorename;
    }

    public boolean getForceAsync() {
        return this.forceAsync;
    }

    public List<String> getPaths() {
        return this.paths;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.paths, Boolean.valueOf(this.autorename), Boolean.valueOf(this.forceAsync)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
