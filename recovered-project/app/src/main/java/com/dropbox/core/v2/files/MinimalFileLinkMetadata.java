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
public class MinimalFileLinkMetadata {
    protected final String id;
    protected final String path;
    protected final String rev;
    protected final String url;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String id;
        protected String path;
        protected final String rev;
        protected final String url;

        public Builder(String str, String str2) {
            if (str == null) {
                jk.m6316("Required value for 'url' is null");
                throw null;
            }
            this.url = str;
            if (str2 == null) {
                jk.m6316("Required value for 'rev' is null");
                throw null;
            }
            if (str2.length() < 9) {
                jk.m6316("String 'rev' is shorter than 9");
                throw null;
            }
            if (!Pattern.matches("[0-9a-f]+", str2)) {
                jk.m6316("String 'rev' does not match pattern");
                throw null;
            }
            this.rev = str2;
            this.id = null;
            this.path = null;
        }

        public MinimalFileLinkMetadata build() {
            return new MinimalFileLinkMetadata(this.url, this.rev, this.id, this.path);
        }

        public Builder withId(String str) {
            if (str == null || str.length() >= 1) {
                this.id = str;
                return this;
            }
            jk.m6316("String 'id' is shorter than 1");
            return null;
        }

        public Builder withPath(String str) {
            this.path = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MinimalFileLinkMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MinimalFileLinkMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MinimalFileLinkMetadata minimalFileLinkMetadata = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("url".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("rev".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("id".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("path".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"url\" missing.";
                } else {
                    if (str3 != null) {
                        minimalFileLinkMetadata = new MinimalFileLinkMetadata(str2, str3, str4, str5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(minimalFileLinkMetadata, minimalFileLinkMetadata.toStringMultiline());
                        return minimalFileLinkMetadata;
                    }
                    m5288 = "Required field \"rev\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return minimalFileLinkMetadata;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MinimalFileLinkMetadata minimalFileLinkMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("url");
            zw1.m10459(StoneSerializers.string(), minimalFileLinkMetadata.url, w51Var, "rev").serialize((StoneSerializer) minimalFileLinkMetadata.rev, w51Var);
            if (minimalFileLinkMetadata.id != null) {
                zw1.m10447("id", w51Var).serialize((StoneSerializer) minimalFileLinkMetadata.id, w51Var);
            }
            if (minimalFileLinkMetadata.path != null) {
                zw1.m10447("path", w51Var).serialize((StoneSerializer) minimalFileLinkMetadata.path, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MinimalFileLinkMetadata(String str, String str2) {
        this(str, str2, null, null);
    }

    public MinimalFileLinkMetadata(String str, String str2, String str3, String str4) {
        if (str == null) {
            jk.m6316("Required value for 'url' is null");
            throw null;
        }
        this.url = str;
        if (str3 != null && str3.length() < 1) {
            jk.m6316("String 'id' is shorter than 1");
            throw null;
        }
        this.id = str3;
        this.path = str4;
        if (str2 == null) {
            jk.m6316("Required value for 'rev' is null");
            throw null;
        }
        if (str2.length() < 9) {
            jk.m6316("String 'rev' is shorter than 9");
            throw null;
        }
        if (Pattern.matches("[0-9a-f]+", str2)) {
            this.rev = str2;
        } else {
            jk.m6316("String 'rev' does not match pattern");
            throw null;
        }
    }

    public static Builder newBuilder(String str, String str2) {
        return new Builder(str, str2);
    }

    public boolean equals(Object obj) {
        MinimalFileLinkMetadata minimalFileLinkMetadata;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.url) == (str2 = (minimalFileLinkMetadata = (MinimalFileLinkMetadata) obj).url) || str.equals(str2)) && (((str3 = this.rev) == (str4 = minimalFileLinkMetadata.rev) || str3.equals(str4)) && ((str5 = this.id) == (str6 = minimalFileLinkMetadata.id) || (str5 != null && str5.equals(str6)))))) {
            String str7 = this.path;
            String str8 = minimalFileLinkMetadata.path;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public String getId() {
        return this.id;
    }

    public String getPath() {
        return this.path;
    }

    public String getRev() {
        return this.rev;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.id, this.path, this.rev});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
