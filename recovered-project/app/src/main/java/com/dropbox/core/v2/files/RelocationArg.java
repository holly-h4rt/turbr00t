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
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RelocationArg extends RelocationPath {
    protected final boolean allowOwnershipTransfer;
    protected final boolean allowSharedFolder;
    protected final boolean autorename;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected boolean allowOwnershipTransfer;
        protected boolean allowSharedFolder;
        protected boolean autorename;
        protected final String fromPath;
        protected final String toPath;

        public Builder(String str, String str2) {
            if (str == null) {
                jk.m6316("Required value for 'fromPath' is null");
                throw null;
            }
            if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
                jk.m6316("String 'fromPath' does not match pattern");
                throw null;
            }
            this.fromPath = str;
            if (str2 == null) {
                jk.m6316("Required value for 'toPath' is null");
                throw null;
            }
            if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str2)) {
                jk.m6316("String 'toPath' does not match pattern");
                throw null;
            }
            this.toPath = str2;
            this.allowSharedFolder = false;
            this.autorename = false;
            this.allowOwnershipTransfer = false;
        }

        public RelocationArg build() {
            return new RelocationArg(this.fromPath, this.toPath, this.allowSharedFolder, this.autorename, this.allowOwnershipTransfer);
        }

        public Builder withAllowOwnershipTransfer(Boolean bool) {
            this.allowOwnershipTransfer = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withAllowSharedFolder(Boolean bool) {
            this.allowSharedFolder = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withAutorename(Boolean bool) {
            this.autorename = bool != null ? bool.booleanValue() : false;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RelocationArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RelocationArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                String str3 = null;
                Boolean bool2 = bool;
                Boolean bool3 = bool2;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("from_path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("to_path".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("allow_shared_folder".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("autorename".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("allow_ownership_transfer".equals(mo4081)) {
                        bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"from_path\" missing.";
                } else {
                    if (str3 != null) {
                        RelocationArg relocationArg = new RelocationArg(str2, str3, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(relocationArg, relocationArg.toStringMultiline());
                        return relocationArg;
                    }
                    m5288 = "Required field \"to_path\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RelocationArg relocationArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("from_path");
            vs1.m9744(relocationArg.autorename, vs1.m9744(relocationArg.allowSharedFolder, zw1.m10443(zw1.m10459(StoneSerializers.string(), relocationArg.fromPath, w51Var, "to_path"), relocationArg.toPath, w51Var, "allow_shared_folder"), w51Var, "autorename"), w51Var, "allow_ownership_transfer").serialize((StoneSerializer) Boolean.valueOf(relocationArg.allowOwnershipTransfer), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RelocationArg(String str, String str2) {
        this(str, str2, false, false, false);
    }

    public RelocationArg(String str, String str2, boolean z, boolean z2, boolean z3) {
        super(str, str2);
        this.allowSharedFolder = z;
        this.autorename = z2;
        this.allowOwnershipTransfer = z3;
    }

    public static Builder newBuilder(String str, String str2) {
        return new Builder(str, str2);
    }

    @Override // com.dropbox.core.v2.files.RelocationPath
    public boolean equals(Object obj) {
        RelocationArg relocationArg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.fromPath) == (str2 = (relocationArg = (RelocationArg) obj).fromPath) || str.equals(str2)) && (((str3 = this.toPath) == (str4 = relocationArg.toPath) || str3.equals(str4)) && this.allowSharedFolder == relocationArg.allowSharedFolder && this.autorename == relocationArg.autorename && this.allowOwnershipTransfer == relocationArg.allowOwnershipTransfer);
        }
        return true;
    }

    public boolean getAllowOwnershipTransfer() {
        return this.allowOwnershipTransfer;
    }

    public boolean getAllowSharedFolder() {
        return this.allowSharedFolder;
    }

    public boolean getAutorename() {
        return this.autorename;
    }

    @Override // com.dropbox.core.v2.files.RelocationPath
    public String getFromPath() {
        return this.fromPath;
    }

    @Override // com.dropbox.core.v2.files.RelocationPath
    public String getToPath() {
        return this.toPath;
    }

    @Override // com.dropbox.core.v2.files.RelocationPath
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{Boolean.valueOf(this.allowSharedFolder), Boolean.valueOf(this.autorename), Boolean.valueOf(this.allowOwnershipTransfer)});
    }

    @Override // com.dropbox.core.v2.files.RelocationPath
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.files.RelocationPath
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
