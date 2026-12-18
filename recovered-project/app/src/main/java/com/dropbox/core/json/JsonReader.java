package com.dropbox.core.json;

import com.dropbox.core.util.IOUtil;
import com.dropbox.core.util.LangUtil;
import i.cu1;
import i.d61;
import i.f30;
import i.f61;
import i.g01;
import i.ig;
import i.jk;
import i.o61;
import i.t51;
import i.tl;
import i.u12;
import i.vs1;
import i.z51;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class JsonReader<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final JsonReader<Long> UnsignedLongReader = new JsonReader<Long>() { // from class: com.dropbox.core.json.JsonReader.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public Long read(f61 f61Var) {
            return Long.valueOf(JsonReader.readUnsignedLong(f61Var));
        }
    };
    public static final JsonReader<Long> Int64Reader = new JsonReader<Long>() { // from class: com.dropbox.core.json.JsonReader.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public Long read(f61 f61Var) {
            long mo4083 = f61Var.mo4083();
            f61Var.mo5318();
            return Long.valueOf(mo4083);
        }
    };
    public static final JsonReader<Integer> Int32Reader = new JsonReader<Integer>() { // from class: com.dropbox.core.json.JsonReader.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public Integer read(f61 f61Var) {
            int mo4084 = f61Var.mo4084();
            f61Var.mo5318();
            return Integer.valueOf(mo4084);
        }
    };
    public static final JsonReader<Long> UInt64Reader = new JsonReader<Long>() { // from class: com.dropbox.core.json.JsonReader.4
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public Long read(f61 f61Var) {
            return Long.valueOf(JsonReader.readUnsignedLong(f61Var));
        }
    };
    public static final JsonReader<Long> UInt32Reader = new JsonReader<Long>() { // from class: com.dropbox.core.json.JsonReader.5
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public Long read(f61 f61Var) {
            long readUnsignedLong = JsonReader.readUnsignedLong(f61Var);
            if (readUnsignedLong < 4294967296L) {
                return Long.valueOf(readUnsignedLong);
            }
            throw new JsonReadException(f30.m5270(readUnsignedLong, "expecting a 32-bit unsigned integer, got: "), f61Var.mo5317());
        }
    };
    public static final JsonReader<Double> Float64Reader = new JsonReader<Double>() { // from class: com.dropbox.core.json.JsonReader.6
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public Double read(f61 f61Var) {
            double mo4080 = f61Var.mo4080();
            f61Var.mo5318();
            return Double.valueOf(mo4080);
        }
    };
    public static final JsonReader<Float> Float32Reader = new JsonReader<Float>() { // from class: com.dropbox.core.json.JsonReader.7
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public Float read(f61 f61Var) {
            float mo4082 = f61Var.mo4082();
            f61Var.mo5318();
            return Float.valueOf(mo4082);
        }
    };
    public static final JsonReader<String> StringReader = new JsonReader<String>() { // from class: com.dropbox.core.json.JsonReader.8
        @Override // com.dropbox.core.json.JsonReader
        public String read(f61 f61Var) {
            try {
                String mo5314 = f61Var.mo5314();
                f61Var.mo5318();
                return mo5314;
            } catch (d61 e) {
                throw JsonReadException.fromJackson(e);
            }
        }
    };
    public static final JsonReader<byte[]> BinaryReader = new JsonReader<byte[]>() { // from class: com.dropbox.core.json.JsonReader.9
        @Override // com.dropbox.core.json.JsonReader
        public byte[] read(f61 f61Var) {
            try {
                f61Var.getClass();
                byte[] mo5313 = f61Var.mo5313(ig.f7248);
                f61Var.mo5318();
                return mo5313;
            } catch (d61 e) {
                throw JsonReadException.fromJackson(e);
            }
        }
    };
    public static final JsonReader<Boolean> BooleanReader = new JsonReader<Boolean>() { // from class: com.dropbox.core.json.JsonReader.10
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public Boolean read(f61 f61Var) {
            return Boolean.valueOf(JsonReader.readBoolean(f61Var));
        }
    };
    public static final JsonReader<Object> VoidReader = new JsonReader<Object>() { // from class: com.dropbox.core.json.JsonReader.11
        @Override // com.dropbox.core.json.JsonReader
        public Object read(f61 f61Var) {
            JsonReader.skipValue(f61Var);
            return null;
        }
    };
    static final t51 jsonFactory = new t51();

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class FieldMapping {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        public final HashMap<String, Integer> fields;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static final class Builder {
            private HashMap<String, Integer> fields = new HashMap<>();

            public void add(String str, int i2) {
                String str2;
                HashMap<String, Integer> hashMap = this.fields;
                if (hashMap != null) {
                    int size = hashMap.size();
                    if (i2 != size) {
                        str2 = vs1.m9735(i2, size, "expectedIndex = ", ", actual = ");
                    } else if (this.fields.put(str, Integer.valueOf(size)) == null) {
                        return;
                    } else {
                        str2 = f30.m5288("duplicate field name: \"", str, "\"");
                    }
                } else {
                    str2 = "already called build(); can't call add() anymore";
                }
                jk.m6318(str2);
            }

            public FieldMapping build() {
                HashMap<String, Integer> hashMap = this.fields;
                if (hashMap != null) {
                    this.fields = null;
                    return new FieldMapping(hashMap);
                }
                jk.m6318("already called build(); can't call build() again");
                return null;
            }
        }

        private FieldMapping(HashMap<String, Integer> hashMap) {
            this.fields = hashMap;
        }

        public int get(String str) {
            Integer num = this.fields.get(str);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static abstract class FileLoadException extends Exception {
        private static final long serialVersionUID = 0;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static final class IOError extends FileLoadException {
            private static final long serialVersionUID = 0;
            public final IOException reason;

            public IOError(File file, IOException iOException) {
                super("unable to read file \"" + file.getPath() + "\": " + iOException.getMessage());
                this.reason = iOException;
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static final class JsonError extends FileLoadException {
            private static final long serialVersionUID = 0;
            public final JsonReadException reason;

            public JsonError(File file, JsonReadException jsonReadException) {
                super(file.getPath() + ": " + jsonReadException.getMessage());
                this.reason = jsonReadException;
            }
        }

        public FileLoadException(String str) {
            super(str);
        }
    }

    public static z51 expectArrayEnd(f61 f61Var) {
        if (((cu1) f61Var).f3865 != o61.f10574) {
            throw new JsonReadException("expecting the end of an array (\"[\")", f61Var.mo5317());
        }
        z51 mo5317 = f61Var.mo5317();
        nextToken(f61Var);
        return mo5317;
    }

    public static z51 expectArrayStart(f61 f61Var) {
        if (((cu1) f61Var).f3865 != o61.f10573) {
            throw new JsonReadException("expecting the start of an array (\"[\")", f61Var.mo5317());
        }
        z51 mo5317 = f61Var.mo5317();
        nextToken(f61Var);
        return mo5317;
    }

    public static void expectObjectEnd(f61 f61Var) {
        if (((cu1) f61Var).f3865 != o61.f10575) {
            throw new JsonReadException("expecting the end of an object (\"}\")", f61Var.mo5317());
        }
        nextToken(f61Var);
    }

    public static z51 expectObjectStart(f61 f61Var) {
        if (((cu1) f61Var).f3865 != o61.f10581) {
            throw new JsonReadException("expecting the start of an object (\"{\")", f61Var.mo5317());
        }
        z51 mo5317 = f61Var.mo5317();
        nextToken(f61Var);
        return mo5317;
    }

    public static boolean isArrayEnd(f61 f61Var) {
        return ((cu1) f61Var).f3865 == o61.f10574;
    }

    public static boolean isArrayStart(f61 f61Var) {
        return ((cu1) f61Var).f3865 == o61.f10573;
    }

    public static o61 nextToken(f61 f61Var) {
        try {
            return f61Var.mo5318();
        } catch (d61 e) {
            throw JsonReadException.fromJackson(e);
        }
    }

    public static boolean readBoolean(f61 f61Var) {
        try {
            boolean m5312 = f61Var.m5312();
            f61Var.mo5318();
            return m5312;
        } catch (d61 e) {
            throw JsonReadException.fromJackson(e);
        }
    }

    public static double readDouble(f61 f61Var) {
        try {
            double mo4080 = f61Var.mo4080();
            f61Var.mo5318();
            return mo4080;
        } catch (d61 e) {
            throw JsonReadException.fromJackson(e);
        }
    }

    public static <T> T readEnum(f61 f61Var, HashMap<String, T> hashMap, T t) {
        String mo5314;
        o61 o61Var = ((cu1) f61Var).f3865;
        if (o61Var == o61.f10581) {
            f61Var.mo5318();
            String[] readTags = readTags(f61Var);
            if (readTags != null && ((cu1) f61Var).f3865 == o61.f10575) {
                mo5314 = readTags[0];
            } else {
                if (((cu1) f61Var).f3865 != o61.f10578) {
                    throw new JsonReadException("expecting a field name", f61Var.mo5317());
                }
                mo5314 = f61Var.mo5314();
                f61Var.mo5318();
                skipValue(f61Var);
            }
            T t2 = hashMap.get(mo5314);
            if (t2 != null) {
                t = t2;
            }
            if (t == null) {
                throw new JsonReadException("Expected one of " + hashMap + ", got: " + mo5314, f61Var.mo5317());
            }
            expectObjectEnd(f61Var);
        } else {
            if (o61Var != o61.f10576) {
                throw new JsonReadException("Expected a string value", f61Var.mo5317());
            }
            String mo53142 = f61Var.mo5314();
            T t3 = hashMap.get(mo53142);
            if (t3 != null) {
                t = t3;
            }
            if (t == null) {
                throw new JsonReadException("Expected one of " + hashMap + ", got: " + mo53142, f61Var.mo5317());
            }
            f61Var.mo5318();
        }
        return t;
    }

    public static String[] readTags(f61 f61Var) {
        if (((cu1) f61Var).f3865 != o61.f10578 || !".tag".equals(f61Var.mo4081())) {
            return null;
        }
        f61Var.mo5318();
        if (((cu1) f61Var).f3865 != o61.f10576) {
            throw new JsonReadException("expected a string value for .tag field", f61Var.mo5317());
        }
        String mo5314 = f61Var.mo5314();
        f61Var.mo5318();
        return mo5314.split("\\.");
    }

    public static long readUnsignedLong(f61 f61Var) {
        try {
            long mo4083 = f61Var.mo4083();
            if (mo4083 >= 0) {
                f61Var.mo5318();
                return mo4083;
            }
            throw new JsonReadException("expecting a non-negative number, got: " + mo4083, f61Var.mo5317());
        } catch (d61 e) {
            throw JsonReadException.fromJackson(e);
        }
    }

    public static long readUnsignedLongField(f61 f61Var, String str, long j) {
        if (j < 0) {
            return readUnsignedLong(f61Var);
        }
        throw new JsonReadException(f30.m5288("duplicate field \"", str, "\""), f61Var.mo5311());
    }

    public static void skipValue(f61 f61Var) {
        try {
            f61Var.mo4095();
            f61Var.mo5318();
        } catch (d61 e) {
            throw JsonReadException.fromJackson(e);
        }
    }

    public abstract T read(f61 f61Var);

    public final T readField(f61 f61Var, String str, Object obj) {
        if (obj == null) {
            return read(f61Var);
        }
        throw new JsonReadException(f30.m5288("duplicate field \"", str, "\""), f61Var.mo5317());
    }

    public T readFields(f61 f61Var) {
        return null;
    }

    public T readFromFile(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                return readFully(fileInputStream);
            } finally {
                IOUtil.closeInput(fileInputStream);
            }
        } catch (JsonReadException e) {
            throw new FileLoadException.JsonError(file, e);
        } catch (IOException e2) {
            throw new FileLoadException.IOError(file, e2);
        }
    }

    public T readFromFile(String str) {
        return readFromFile(new File(str));
    }

    public T readFromTags(String[] strArr, f61 f61Var) {
        return null;
    }

    public T readFully(f61 f61Var) {
        f61Var.mo5318();
        T read = read(f61Var);
        cu1 cu1Var = (cu1) f61Var;
        if (cu1Var.f3865 == null) {
            validate(read);
            return read;
        }
        StringBuilder sb = new StringBuilder("The JSON library should ensure there's no tokens after the main value: ");
        sb.append(cu1Var.f3865);
        z51 mo5311 = f61Var.mo5311();
        sb.append("@");
        sb.append(mo5311);
        throw new AssertionError(sb.toString());
    }

    public T readFully(InputStream inputStream) {
        try {
            t51 t51Var = jsonFactory;
            g01 m9229 = t51Var.m9229(t51.m9226(inputStream), false);
            try {
                return readFully(new tl(m9229, inputStream).m9346(t51Var.f13823, t51Var.f13822, t51Var.f13821, t51Var.f13824));
            } catch (IOException | RuntimeException e) {
                if (m9229.f5849) {
                    try {
                        inputStream.close();
                    } catch (Exception e2) {
                        e.addSuppressed(e2);
                    }
                }
                throw e;
            }
        } catch (d61 e3) {
            throw JsonReadException.fromJackson(e3);
        }
    }

    public T readFully(String str) {
        try {
            u12 m9227 = jsonFactory.m9227(str);
            try {
                return readFully(m9227);
            } finally {
                m9227.close();
            }
        } catch (d61 e) {
            throw JsonReadException.fromJackson(e);
        } catch (IOException e2) {
            throw LangUtil.mkAssert("IOException reading from String", e2);
        }
    }

    public T readFully(byte[] bArr) {
        try {
            cu1 m9228 = jsonFactory.m9228(bArr);
            try {
                return readFully(m9228);
            } finally {
                m9228.close();
            }
        } catch (d61 e) {
            throw JsonReadException.fromJackson(e);
        } catch (IOException e2) {
            throw LangUtil.mkAssert("IOException reading from byte[]", e2);
        }
    }

    public final T readOptional(f61 f61Var) {
        if (((cu1) f61Var).f3865 != o61.f10569) {
            return read(f61Var);
        }
        f61Var.mo5318();
        return null;
    }

    public void validate(T t) {
    }
}
