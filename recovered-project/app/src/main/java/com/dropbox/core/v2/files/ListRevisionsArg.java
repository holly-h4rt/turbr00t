package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.ListRevisionsMode;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListRevisionsArg {
    protected final long limit;
    protected final ListRevisionsMode mode;
    protected final String path;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected long limit;
        protected ListRevisionsMode mode;
        protected final String path;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'path' is null");
                throw null;
            }
            if (!Pattern.matches("/(.|[\\r\\n])*|id:.*|(ns:[0-9]+(/.*)?)", str)) {
                jk.m6316("String 'path' does not match pattern");
                throw null;
            }
            this.path = str;
            this.mode = ListRevisionsMode.PATH;
            this.limit = 10L;
        }

        public ListRevisionsArg build() {
            return new ListRevisionsArg(this.path, this.mode, this.limit);
        }

        public Builder withLimit(Long l) {
            String str;
            if (l.longValue() < 1) {
                str = "Number 'limit' is smaller than 1L";
            } else {
                if (l.longValue() <= 100) {
                    this.limit = l.longValue();
                    return this;
                }
                str = "Number 'limit' is larger than 100L";
            }
            jk.m6316(str);
            return null;
        }

        public Builder withMode(ListRevisionsMode listRevisionsMode) {
            if (listRevisionsMode == null) {
                listRevisionsMode = ListRevisionsMode.PATH;
            }
            this.mode = listRevisionsMode;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListRevisionsArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListRevisionsArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListRevisionsArg listRevisionsArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ListRevisionsMode listRevisionsMode = ListRevisionsMode.PATH;
                Long l = 10L;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("mode".equals(mo4081)) {
                        listRevisionsMode = ListRevisionsMode.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("limit".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    listRevisionsArg = new ListRevisionsArg(str2, listRevisionsMode, l.longValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(listRevisionsArg, listRevisionsArg.toStringMultiline());
                    return listRevisionsArg;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listRevisionsArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListRevisionsArg listRevisionsArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) listRevisionsArg.path, w51Var);
            w51Var.mo5803("mode");
            ListRevisionsMode.Serializer.INSTANCE.serialize(listRevisionsArg.mode, w51Var);
            w51Var.mo5803("limit");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(listRevisionsArg.limit), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListRevisionsArg(String str) {
        this(str, ListRevisionsMode.PATH, 10L);
    }

    public ListRevisionsArg(String str, ListRevisionsMode listRevisionsMode, long j) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("/(.|[\\r\\n])*|id:.*|(ns:[0-9]+(/.*)?)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (listRevisionsMode == null) {
            jk.m6316("Required value for 'mode' is null");
            throw null;
        }
        this.mode = listRevisionsMode;
        if (j < 1) {
            jk.m6316("Number 'limit' is smaller than 1L");
            throw null;
        }
        if (j <= 100) {
            this.limit = j;
        } else {
            jk.m6316("Number 'limit' is larger than 100L");
            throw null;
        }
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        ListRevisionsArg listRevisionsArg;
        String str;
        String str2;
        ListRevisionsMode listRevisionsMode;
        ListRevisionsMode listRevisionsMode2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (listRevisionsArg = (ListRevisionsArg) obj).path) || str.equals(str2)) && (((listRevisionsMode = this.mode) == (listRevisionsMode2 = listRevisionsArg.mode) || listRevisionsMode.equals(listRevisionsMode2)) && this.limit == listRevisionsArg.limit);
        }
        return true;
    }

    public long getLimit() {
        return this.limit;
    }

    public ListRevisionsMode getMode() {
        return this.mode;
    }

    public String getPath() {
        return this.path;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.mode, Long.valueOf(this.limit)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
