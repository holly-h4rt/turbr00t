package com.dropbox.core.v2.sharing;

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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetSharedLinkMetadataArg {
    protected final String linkPassword;
    protected final String path;
    protected final String url;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String linkPassword;
        protected String path;
        protected final String url;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'url' is null");
                throw null;
            }
            this.url = str;
            this.path = null;
            this.linkPassword = null;
        }

        public GetSharedLinkMetadataArg build() {
            return new GetSharedLinkMetadataArg(this.url, this.path, this.linkPassword);
        }

        public Builder withLinkPassword(String str) {
            this.linkPassword = str;
            return this;
        }

        public Builder withPath(String str) {
            if (str == null || Pattern.matches("/(.|[\\r\\n])*", str)) {
                this.path = str;
                return this;
            }
            jk.m6316("String 'path' does not match pattern");
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetSharedLinkMetadataArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetSharedLinkMetadataArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GetSharedLinkMetadataArg getSharedLinkMetadataArg = null;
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
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("url".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("path".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("link_password".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    getSharedLinkMetadataArg = new GetSharedLinkMetadataArg(str2, str3, str4);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(getSharedLinkMetadataArg, getSharedLinkMetadataArg.toStringMultiline());
                    return getSharedLinkMetadataArg;
                }
                m5288 = "Required field \"url\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return getSharedLinkMetadataArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetSharedLinkMetadataArg getSharedLinkMetadataArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("url");
            StoneSerializers.string().serialize((StoneSerializer<String>) getSharedLinkMetadataArg.url, w51Var);
            if (getSharedLinkMetadataArg.path != null) {
                zw1.m10447("path", w51Var).serialize((StoneSerializer) getSharedLinkMetadataArg.path, w51Var);
            }
            if (getSharedLinkMetadataArg.linkPassword != null) {
                zw1.m10447("link_password", w51Var).serialize((StoneSerializer) getSharedLinkMetadataArg.linkPassword, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetSharedLinkMetadataArg(String str) {
        this(str, null, null);
    }

    public GetSharedLinkMetadataArg(String str, String str2, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'url' is null");
            throw null;
        }
        this.url = str;
        if (str2 != null && !Pattern.matches("/(.|[\\r\\n])*", str2)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str2;
        this.linkPassword = str3;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        GetSharedLinkMetadataArg getSharedLinkMetadataArg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.url) == (str2 = (getSharedLinkMetadataArg = (GetSharedLinkMetadataArg) obj).url) || str.equals(str2)) && ((str3 = this.path) == (str4 = getSharedLinkMetadataArg.path) || (str3 != null && str3.equals(str4))))) {
            String str5 = this.linkPassword;
            String str6 = getSharedLinkMetadataArg.linkPassword;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public String getLinkPassword() {
        return this.linkPassword;
    }

    public String getPath() {
        return this.path;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.path, this.linkPassword});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
