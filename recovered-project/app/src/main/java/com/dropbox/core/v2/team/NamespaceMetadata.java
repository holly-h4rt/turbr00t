package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.NamespaceType;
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
public class NamespaceMetadata {
    protected final String name;
    protected final String namespaceId;
    protected final NamespaceType namespaceType;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<NamespaceMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public NamespaceMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            NamespaceMetadata namespaceMetadata = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                NamespaceType namespaceType = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("namespace_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("namespace_type".equals(mo4081)) {
                        namespaceType = NamespaceType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("team_member_id".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"namespace_id\" missing.";
                } else {
                    if (namespaceType != null) {
                        namespaceMetadata = new NamespaceMetadata(str2, str3, namespaceType, str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(namespaceMetadata, namespaceMetadata.toStringMultiline());
                        return namespaceMetadata;
                    }
                    m5288 = "Required field \"namespace_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return namespaceMetadata;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(NamespaceMetadata namespaceMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("name");
            zw1.m10459(StoneSerializers.string(), namespaceMetadata.name, w51Var, "namespace_id").serialize((StoneSerializer) namespaceMetadata.namespaceId, w51Var);
            w51Var.mo5803("namespace_type");
            NamespaceType.Serializer.INSTANCE.serialize(namespaceMetadata.namespaceType, w51Var);
            if (namespaceMetadata.teamMemberId != null) {
                zw1.m10447("team_member_id", w51Var).serialize((StoneSerializer) namespaceMetadata.teamMemberId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public NamespaceMetadata(String str, String str2, NamespaceType namespaceType) {
        this(str, str2, namespaceType, null);
    }

    public NamespaceMetadata(String str, String str2, NamespaceType namespaceType, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str;
        if (str2 == null) {
            jk.m6316("Required value for 'namespaceId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str2)) {
            jk.m6316("String 'namespaceId' does not match pattern");
            throw null;
        }
        this.namespaceId = str2;
        if (namespaceType == null) {
            jk.m6316("Required value for 'namespaceType' is null");
            throw null;
        }
        this.namespaceType = namespaceType;
        this.teamMemberId = str3;
    }

    public boolean equals(Object obj) {
        NamespaceMetadata namespaceMetadata;
        String str;
        String str2;
        String str3;
        String str4;
        NamespaceType namespaceType;
        NamespaceType namespaceType2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.name) == (str2 = (namespaceMetadata = (NamespaceMetadata) obj).name) || str.equals(str2)) && (((str3 = this.namespaceId) == (str4 = namespaceMetadata.namespaceId) || str3.equals(str4)) && ((namespaceType = this.namespaceType) == (namespaceType2 = namespaceMetadata.namespaceType) || namespaceType.equals(namespaceType2))))) {
            String str5 = this.teamMemberId;
            String str6 = namespaceMetadata.teamMemberId;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    public String getNamespaceId() {
        return this.namespaceId;
    }

    public NamespaceType getNamespaceType() {
        return this.namespaceType;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.namespaceId, this.namespaceType, this.teamMemberId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
