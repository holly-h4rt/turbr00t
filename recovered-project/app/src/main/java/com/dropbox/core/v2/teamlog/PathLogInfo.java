package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.NamespaceRelativePathLogInfo;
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
/* loaded from: classes2.dex */
public class PathLogInfo {
    protected final String contextual;
    protected final NamespaceRelativePathLogInfo namespaceRelative;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PathLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PathLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PathLogInfo pathLogInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                NamespaceRelativePathLogInfo namespaceRelativePathLogInfo = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("namespace_relative".equals(mo4081)) {
                        namespaceRelativePathLogInfo = NamespaceRelativePathLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("contextual".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (namespaceRelativePathLogInfo != null) {
                    pathLogInfo = new PathLogInfo(namespaceRelativePathLogInfo, str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(pathLogInfo, pathLogInfo.toStringMultiline());
                    return pathLogInfo;
                }
                m5288 = "Required field \"namespace_relative\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return pathLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PathLogInfo pathLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("namespace_relative");
            NamespaceRelativePathLogInfo.Serializer.INSTANCE.serialize((NamespaceRelativePathLogInfo.Serializer) pathLogInfo.namespaceRelative, w51Var);
            if (pathLogInfo.contextual != null) {
                zw1.m10447("contextual", w51Var).serialize((StoneSerializer) pathLogInfo.contextual, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PathLogInfo(NamespaceRelativePathLogInfo namespaceRelativePathLogInfo) {
        this(namespaceRelativePathLogInfo, null);
    }

    public PathLogInfo(NamespaceRelativePathLogInfo namespaceRelativePathLogInfo, String str) {
        this.contextual = str;
        if (namespaceRelativePathLogInfo != null) {
            this.namespaceRelative = namespaceRelativePathLogInfo;
        } else {
            jk.m6316("Required value for 'namespaceRelative' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PathLogInfo pathLogInfo;
        NamespaceRelativePathLogInfo namespaceRelativePathLogInfo;
        NamespaceRelativePathLogInfo namespaceRelativePathLogInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((namespaceRelativePathLogInfo = this.namespaceRelative) == (namespaceRelativePathLogInfo2 = (pathLogInfo = (PathLogInfo) obj).namespaceRelative) || namespaceRelativePathLogInfo.equals(namespaceRelativePathLogInfo2))) {
            String str = this.contextual;
            String str2 = pathLogInfo.contextual;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String getContextual() {
        return this.contextual;
    }

    public NamespaceRelativePathLogInfo getNamespaceRelative() {
        return this.namespaceRelative;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.contextual, this.namespaceRelative});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
