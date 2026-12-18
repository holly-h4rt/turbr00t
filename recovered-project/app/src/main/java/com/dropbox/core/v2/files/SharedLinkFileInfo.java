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
public class SharedLinkFileInfo {
    protected final String password;
    protected final String path;
    protected final String url;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String password;
        protected String path;
        protected final String url;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'url' is null");
                throw null;
            }
            this.url = str;
            this.path = null;
            this.password = null;
        }

        public SharedLinkFileInfo build() {
            return new SharedLinkFileInfo(this.url, this.path, this.password);
        }

        public Builder withPassword(String str) {
            this.password = str;
            return this;
        }

        public Builder withPath(String str) {
            this.path = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SharedLinkFileInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedLinkFileInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedLinkFileInfo sharedLinkFileInfo = null;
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
                    } else if ("password".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    sharedLinkFileInfo = new SharedLinkFileInfo(str2, str3, str4);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedLinkFileInfo, sharedLinkFileInfo.toStringMultiline());
                    return sharedLinkFileInfo;
                }
                m5288 = "Required field \"url\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedLinkFileInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedLinkFileInfo sharedLinkFileInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("url");
            StoneSerializers.string().serialize((StoneSerializer<String>) sharedLinkFileInfo.url, w51Var);
            if (sharedLinkFileInfo.path != null) {
                zw1.m10447("path", w51Var).serialize((StoneSerializer) sharedLinkFileInfo.path, w51Var);
            }
            if (sharedLinkFileInfo.password != null) {
                zw1.m10447("password", w51Var).serialize((StoneSerializer) sharedLinkFileInfo.password, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedLinkFileInfo(String str) {
        this(str, null, null);
    }

    public SharedLinkFileInfo(String str, String str2, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'url' is null");
            throw null;
        }
        this.url = str;
        this.path = str2;
        this.password = str3;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        SharedLinkFileInfo sharedLinkFileInfo;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.url) == (str2 = (sharedLinkFileInfo = (SharedLinkFileInfo) obj).url) || str.equals(str2)) && ((str3 = this.path) == (str4 = sharedLinkFileInfo.path) || (str3 != null && str3.equals(str4))))) {
            String str5 = this.password;
            String str6 = sharedLinkFileInfo.password;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public String getPassword() {
        return this.password;
    }

    public String getPath() {
        return this.path;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.path, this.password});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
