package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class NamespaceRelativePathLogInfo {
    protected final Boolean isSharedNamespace;
    protected final String nsId;
    protected final String relativePath;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String nsId = null;
        protected String relativePath = null;
        protected Boolean isSharedNamespace = null;

        public NamespaceRelativePathLogInfo build() {
            return new NamespaceRelativePathLogInfo(this.nsId, this.relativePath, this.isSharedNamespace);
        }

        public Builder withIsSharedNamespace(Boolean bool) {
            this.isSharedNamespace = bool;
            return this;
        }

        public Builder withNsId(String str) {
            this.nsId = str;
            return this;
        }

        public Builder withRelativePath(String str) {
            this.relativePath = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<NamespaceRelativePathLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public NamespaceRelativePathLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String str2 = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            String str3 = null;
            Boolean bool = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("ns_id".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("relative_path".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else if ("is_shared_namespace".equals(mo4081)) {
                    bool = (Boolean) zw1.m10456(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            NamespaceRelativePathLogInfo namespaceRelativePathLogInfo = new NamespaceRelativePathLogInfo(str2, str3, bool);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(namespaceRelativePathLogInfo, namespaceRelativePathLogInfo.toStringMultiline());
            return namespaceRelativePathLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(NamespaceRelativePathLogInfo namespaceRelativePathLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (namespaceRelativePathLogInfo.nsId != null) {
                zw1.m10447("ns_id", w51Var).serialize((StoneSerializer) namespaceRelativePathLogInfo.nsId, w51Var);
            }
            if (namespaceRelativePathLogInfo.relativePath != null) {
                zw1.m10447("relative_path", w51Var).serialize((StoneSerializer) namespaceRelativePathLogInfo.relativePath, w51Var);
            }
            if (namespaceRelativePathLogInfo.isSharedNamespace != null) {
                zw1.m10453("is_shared_namespace", w51Var).serialize((StoneSerializer) namespaceRelativePathLogInfo.isSharedNamespace, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public NamespaceRelativePathLogInfo() {
        this(null, null, null);
    }

    public NamespaceRelativePathLogInfo(String str, String str2, Boolean bool) {
        this.nsId = str;
        this.relativePath = str2;
        this.isSharedNamespace = bool;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        NamespaceRelativePathLogInfo namespaceRelativePathLogInfo;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.nsId) == (str2 = (namespaceRelativePathLogInfo = (NamespaceRelativePathLogInfo) obj).nsId) || (str != null && str.equals(str2))) && ((str3 = this.relativePath) == (str4 = namespaceRelativePathLogInfo.relativePath) || (str3 != null && str3.equals(str4))))) {
            Boolean bool = this.isSharedNamespace;
            Boolean bool2 = namespaceRelativePathLogInfo.isSharedNamespace;
            if (bool == bool2) {
                return true;
            }
            if (bool != null && bool.equals(bool2)) {
                return true;
            }
        }
        return false;
    }

    public Boolean getIsSharedNamespace() {
        return this.isSharedNamespace;
    }

    public String getNsId() {
        return this.nsId;
    }

    public String getRelativePath() {
        return this.relativePath;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.nsId, this.relativePath, this.isSharedNamespace});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
