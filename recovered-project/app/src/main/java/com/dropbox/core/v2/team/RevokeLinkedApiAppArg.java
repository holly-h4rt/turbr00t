package com.dropbox.core.v2.team;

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
public class RevokeLinkedApiAppArg {
    protected final String appId;
    protected final boolean keepAppFolder;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RevokeLinkedApiAppArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RevokeLinkedApiAppArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RevokeLinkedApiAppArg revokeLinkedApiAppArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.TRUE;
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("app_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("team_member_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("keep_app_folder".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"app_id\" missing.";
                } else {
                    if (str3 != null) {
                        revokeLinkedApiAppArg = new RevokeLinkedApiAppArg(str2, str3, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(revokeLinkedApiAppArg, revokeLinkedApiAppArg.toStringMultiline());
                        return revokeLinkedApiAppArg;
                    }
                    m5288 = "Required field \"team_member_id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return revokeLinkedApiAppArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RevokeLinkedApiAppArg revokeLinkedApiAppArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("app_id");
            zw1.m10443(zw1.m10459(StoneSerializers.string(), revokeLinkedApiAppArg.appId, w51Var, "team_member_id"), revokeLinkedApiAppArg.teamMemberId, w51Var, "keep_app_folder").serialize((StoneSerializer) Boolean.valueOf(revokeLinkedApiAppArg.keepAppFolder), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RevokeLinkedApiAppArg(String str, String str2) {
        this(str, str2, true);
    }

    public RevokeLinkedApiAppArg(String str, String str2, boolean z) {
        if (str == null) {
            jk.m6316("Required value for 'appId' is null");
            throw null;
        }
        this.appId = str;
        if (str2 == null) {
            jk.m6316("Required value for 'teamMemberId' is null");
            throw null;
        }
        this.teamMemberId = str2;
        this.keepAppFolder = z;
    }

    public boolean equals(Object obj) {
        RevokeLinkedApiAppArg revokeLinkedApiAppArg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.appId) == (str2 = (revokeLinkedApiAppArg = (RevokeLinkedApiAppArg) obj).appId) || str.equals(str2)) && (((str3 = this.teamMemberId) == (str4 = revokeLinkedApiAppArg.teamMemberId) || str3.equals(str4)) && this.keepAppFolder == revokeLinkedApiAppArg.keepAppFolder);
        }
        return true;
    }

    public String getAppId() {
        return this.appId;
    }

    public boolean getKeepAppFolder() {
        return this.keepAppFolder;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.appId, this.teamMemberId, Boolean.valueOf(this.keepAppFolder)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
