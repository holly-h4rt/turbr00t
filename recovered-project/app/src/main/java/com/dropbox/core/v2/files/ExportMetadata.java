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
public class ExportMetadata {
    protected final String exportHash;
    protected final String name;
    protected final Long paperRevision;
    protected final long size;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String exportHash;
        protected final String name;
        protected Long paperRevision;
        protected final long size;

        public Builder(String str, long j) {
            if (str == null) {
                jk.m6316("Required value for 'name' is null");
                throw null;
            }
            this.name = str;
            this.size = j;
            this.exportHash = null;
            this.paperRevision = null;
        }

        public ExportMetadata build() {
            return new ExportMetadata(this.name, this.size, this.exportHash, this.paperRevision);
        }

        public Builder withExportHash(String str) {
            String str2;
            if (str != null) {
                if (str.length() >= 64) {
                    str2 = str.length() > 64 ? "String 'exportHash' is longer than 64" : "String 'exportHash' is shorter than 64";
                }
                jk.m6316(str2);
                return null;
            }
            this.exportHash = str;
            return this;
        }

        public Builder withPaperRevision(Long l) {
            this.paperRevision = l;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ExportMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ExportMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                String str2 = null;
                String str3 = null;
                Long l2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("size".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("export_hash".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("paper_revision".equals(mo4081)) {
                        l2 = (Long) StoneSerializers.nullable(StoneSerializers.int64()).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (l != null) {
                        ExportMetadata exportMetadata = new ExportMetadata(str2, l.longValue(), str3, l2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(exportMetadata, exportMetadata.toStringMultiline());
                        return exportMetadata;
                    }
                    m5288 = "Required field \"size\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ExportMetadata exportMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("name");
            StoneSerializers.string().serialize((StoneSerializer<String>) exportMetadata.name, w51Var);
            w51Var.mo5803("size");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(exportMetadata.size), w51Var);
            if (exportMetadata.exportHash != null) {
                zw1.m10447("export_hash", w51Var).serialize((StoneSerializer) exportMetadata.exportHash, w51Var);
            }
            if (exportMetadata.paperRevision != null) {
                w51Var.mo5803("paper_revision");
                StoneSerializers.nullable(StoneSerializers.int64()).serialize((StoneSerializer) exportMetadata.paperRevision, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ExportMetadata(String str, long j) {
        this(str, j, null, null);
    }

    public ExportMetadata(String str, long j, String str2, Long l) {
        if (str == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str;
        this.size = j;
        if (str2 != null) {
            if (str2.length() < 64) {
                jk.m6316("String 'exportHash' is shorter than 64");
                throw null;
            }
            if (str2.length() > 64) {
                jk.m6316("String 'exportHash' is longer than 64");
                throw null;
            }
        }
        this.exportHash = str2;
        this.paperRevision = l;
    }

    public static Builder newBuilder(String str, long j) {
        return new Builder(str, j);
    }

    public boolean equals(Object obj) {
        ExportMetadata exportMetadata;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.name) == (str2 = (exportMetadata = (ExportMetadata) obj).name) || str.equals(str2)) && this.size == exportMetadata.size && ((str3 = this.exportHash) == (str4 = exportMetadata.exportHash) || (str3 != null && str3.equals(str4))))) {
            Long l = this.paperRevision;
            Long l2 = exportMetadata.paperRevision;
            if (l == l2) {
                return true;
            }
            if (l != null && l.equals(l2)) {
                return true;
            }
        }
        return false;
    }

    public String getExportHash() {
        return this.exportHash;
    }

    public String getName() {
        return this.name;
    }

    public Long getPaperRevision() {
        return this.paperRevision;
    }

    public long getSize() {
        return this.size;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, Long.valueOf(this.size), this.exportHash, this.paperRevision});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
