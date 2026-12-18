package com.dropbox.core.v2.common;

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
public class TeamRootInfo extends RootInfo {
    protected final String homePath;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamRootInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("team".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public TeamRootInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamRootInfo teamRootInfo = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("root_namespace_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("home_namespace_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("home_path".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"root_namespace_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"home_namespace_id\" missing.";
                } else {
                    if (str4 != null) {
                        teamRootInfo = new TeamRootInfo(str2, str3, str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamRootInfo, teamRootInfo.toStringMultiline());
                        return teamRootInfo;
                    }
                    m5288 = "Required field \"home_path\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamRootInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamRootInfo teamRootInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("team", w51Var);
            w51Var.mo5803("root_namespace_id");
            zw1.m10459(zw1.m10459(StoneSerializers.string(), teamRootInfo.rootNamespaceId, w51Var, "home_namespace_id"), teamRootInfo.homeNamespaceId, w51Var, "home_path").serialize((StoneSerializer) teamRootInfo.homePath, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamRootInfo(String str, String str2, String str3) {
        super(str, str2);
        if (str3 != null) {
            this.homePath = str3;
        } else {
            jk.m6316("Required value for 'homePath' is null");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.common.RootInfo
    public boolean equals(Object obj) {
        TeamRootInfo teamRootInfo;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.rootNamespaceId) == (str2 = (teamRootInfo = (TeamRootInfo) obj).rootNamespaceId) || str.equals(str2)) && (((str3 = this.homeNamespaceId) == (str4 = teamRootInfo.homeNamespaceId) || str3.equals(str4)) && ((str5 = this.homePath) == (str6 = teamRootInfo.homePath) || str5.equals(str6)));
        }
        return true;
    }

    @Override // com.dropbox.core.v2.common.RootInfo
    public String getHomeNamespaceId() {
        return this.homeNamespaceId;
    }

    public String getHomePath() {
        return this.homePath;
    }

    @Override // com.dropbox.core.v2.common.RootInfo
    public String getRootNamespaceId() {
        return this.rootNamespaceId;
    }

    @Override // com.dropbox.core.v2.common.RootInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.homePath});
    }

    @Override // com.dropbox.core.v2.common.RootInfo
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.common.RootInfo
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
