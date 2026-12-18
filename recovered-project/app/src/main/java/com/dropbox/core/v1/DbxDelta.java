package com.dropbox.core.v1;

import com.dropbox.core.json.JsonArrayReader;
import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.util.DumpWriter;
import com.dropbox.core.util.Dumpable;
import com.dropbox.core.util.StringUtil;
import i.cu1;
import i.f61;
import i.mw;
import i.o61;
import i.z51;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DbxDelta<MD extends Dumpable> extends Dumpable {
    public final String cursor;
    public final List<Entry<MD>> entries;
    public final boolean hasMore;
    public final boolean reset;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Entry<MD extends Dumpable> extends Dumpable {
        public final String lcPath;
        public final MD metadata;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static final class Reader<MD extends Dumpable> extends JsonReader<Entry<MD>> {
            public final JsonReader<MD> metadataReader;

            public Reader(JsonReader<MD> jsonReader) {
                this.metadataReader = jsonReader;
            }

            public static <MD extends Dumpable> Entry<MD> read(f61 f61Var, JsonReader<MD> jsonReader) {
                z51 expectArrayStart = JsonReader.expectArrayStart(f61Var);
                if (JsonReader.isArrayEnd(f61Var)) {
                    mw.m7329("expecting a two-element array of [path, metadata], found a zero-element array", expectArrayStart);
                    return null;
                }
                try {
                    String read = JsonReader.StringReader.read(f61Var);
                    if (JsonReader.isArrayEnd(f61Var)) {
                        throw new JsonReadException("expecting a two-element array of [path, metadata], found a one-element array: " + StringUtil.jq(read), expectArrayStart);
                    }
                    try {
                        MD readOptional = jsonReader.readOptional(f61Var);
                        if (JsonReader.isArrayEnd(f61Var)) {
                            f61Var.mo5318();
                            return new Entry<>(read, readOptional);
                        }
                        throw new JsonReadException("expecting a two-element array of [path, metadata], found non \"]\" token after the two elements: " + ((cu1) f61Var).f3865, expectArrayStart);
                    } catch (JsonReadException e) {
                        throw e.addArrayContext(1);
                    }
                } catch (JsonReadException e2) {
                    throw e2.addArrayContext(0);
                }
            }

            @Override // com.dropbox.core.json.JsonReader
            public Entry<MD> read(f61 f61Var) {
                return read(f61Var, this.metadataReader);
            }
        }

        public Entry(String str, MD md) {
            this.lcPath = str;
            this.metadata = md;
        }

        @Override // com.dropbox.core.util.Dumpable
        public void dumpFields(DumpWriter dumpWriter) {
            dumpWriter.f("lcPath").v(this.lcPath);
            dumpWriter.f("metadata").v(this.metadata);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Reader<MD extends Dumpable> extends JsonReader<DbxDelta<MD>> {
        private static final JsonReader.FieldMapping FM;
        private static final int FM_cursor = 2;
        private static final int FM_entries = 1;
        private static final int FM_has_more = 3;
        private static final int FM_reset = 0;
        public final JsonReader<MD> metadataReader;

        static {
            JsonReader.FieldMapping.Builder builder = new JsonReader.FieldMapping.Builder();
            builder.add("reset", 0);
            builder.add("entries", 1);
            builder.add("cursor", 2);
            builder.add("has_more", 3);
            FM = builder.build();
        }

        public Reader(JsonReader<MD> jsonReader) {
            this.metadataReader = jsonReader;
        }

        public static <MD extends Dumpable> DbxDelta<MD> read(f61 f61Var, JsonReader<MD> jsonReader) {
            String str;
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            Boolean bool = null;
            List list = null;
            String str2 = null;
            Boolean bool2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                JsonReader.nextToken(f61Var);
                int i2 = FM.get(mo4081);
                if (i2 == -1) {
                    try {
                        JsonReader.skipValue(f61Var);
                    } catch (JsonReadException e) {
                        throw e.addFieldContext(mo4081);
                    }
                } else if (i2 == 0) {
                    bool = JsonReader.BooleanReader.readField(f61Var, mo4081, bool);
                } else if (i2 == 1) {
                    list = (List) JsonArrayReader.mk(new Entry.Reader(jsonReader)).readField(f61Var, mo4081, list);
                } else if (i2 == 2) {
                    str2 = JsonReader.StringReader.readField(f61Var, mo4081, str2);
                } else {
                    if (i2 != 3) {
                        throw new AssertionError("bad index: " + i2 + ", field = \"" + mo4081 + "\"");
                    }
                    bool2 = JsonReader.BooleanReader.readField(f61Var, mo4081, bool2);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (bool == null) {
                str = "missing field \"path\"";
            } else if (list == null) {
                str = "missing field \"entries\"";
            } else if (str2 == null) {
                str = "missing field \"cursor\"";
            } else {
                if (bool2 != null) {
                    return new DbxDelta<>(bool.booleanValue(), list, str2, bool2.booleanValue());
                }
                str = "missing field \"has_more\"";
            }
            mw.m7329(str, expectObjectStart);
            return null;
        }

        @Override // com.dropbox.core.json.JsonReader
        public DbxDelta<MD> read(f61 f61Var) {
            return read(f61Var, this.metadataReader);
        }
    }

    public DbxDelta(boolean z, List<Entry<MD>> list, String str, boolean z2) {
        this.reset = z;
        this.entries = list;
        this.cursor = str;
        this.hasMore = z2;
    }

    @Override // com.dropbox.core.util.Dumpable
    public void dumpFields(DumpWriter dumpWriter) {
        dumpWriter.f("reset").v(this.reset);
        dumpWriter.f("hasMore").v(this.hasMore);
        dumpWriter.f("cursor").v(this.cursor);
        dumpWriter.f("entries").v(this.entries);
    }
}
