package com.dropbox.core.v2.common;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.common.TeamRootInfo;
import com.dropbox.core.v2.common.UserRootInfo;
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
public class RootInfo {
    protected final String homeNamespaceId;
    protected final String rootNamespaceId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RootInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("".equals(r1) != false) goto L6;
         */
        /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public RootInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RootInfo deserialize;
            RootInfo rootInfo = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("root_namespace_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("home_namespace_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"root_namespace_id\" missing.";
                } else if (str3 != null) {
                    rootInfo = new RootInfo(str2, str3);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(rootInfo, rootInfo.toStringMultiline());
                } else {
                    m5288 = "Required field \"home_namespace_id\" missing.";
                }
                hb1.m5791(m5288, f61Var);
            } else {
                if ("".equals(str)) {
                    deserialize = INSTANCE.deserialize(f61Var, true);
                } else if ("team".equals(str)) {
                    deserialize = TeamRootInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                } else if ("user".equals(str)) {
                    deserialize = UserRootInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                } else {
                    m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
                    hb1.m5791(m5288, f61Var);
                }
                rootInfo = deserialize;
                if (!z) {
                }
                StoneDeserializerLogger.log(rootInfo, rootInfo.toStringMultiline());
            }
            return rootInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RootInfo rootInfo, w51 w51Var, boolean z) {
            if (rootInfo instanceof TeamRootInfo) {
                TeamRootInfo.Serializer.INSTANCE.serialize((TeamRootInfo) rootInfo, w51Var, z);
                return;
            }
            if (rootInfo instanceof UserRootInfo) {
                UserRootInfo.Serializer.INSTANCE.serialize((UserRootInfo) rootInfo, w51Var, z);
                return;
            }
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("root_namespace_id");
            zw1.m10459(StoneSerializers.string(), rootInfo.rootNamespaceId, w51Var, "home_namespace_id").serialize((StoneSerializer) rootInfo.homeNamespaceId, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RootInfo(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'rootNamespaceId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            jk.m6316("String 'rootNamespaceId' does not match pattern");
            throw null;
        }
        this.rootNamespaceId = str;
        if (str2 == null) {
            jk.m6316("Required value for 'homeNamespaceId' is null");
            throw null;
        }
        if (Pattern.matches("[-_0-9a-zA-Z:]+", str2)) {
            this.homeNamespaceId = str2;
        } else {
            jk.m6316("String 'homeNamespaceId' does not match pattern");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        RootInfo rootInfo;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.rootNamespaceId) == (str2 = (rootInfo = (RootInfo) obj).rootNamespaceId) || str.equals(str2)) && ((str3 = this.homeNamespaceId) == (str4 = rootInfo.homeNamespaceId) || str3.equals(str4));
        }
        return true;
    }

    public String getHomeNamespaceId() {
        return this.homeNamespaceId;
    }

    public String getRootNamespaceId() {
        return this.rootNamespaceId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.rootNamespaceId, this.homeNamespaceId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
