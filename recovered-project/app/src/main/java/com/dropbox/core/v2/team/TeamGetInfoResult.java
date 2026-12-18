package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.TeamMemberPolicies;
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
public class TeamGetInfoResult {
    protected final String name;
    protected final long numLicensedUsers;
    protected final long numProvisionedUsers;
    protected final long numUsedLicenses;
    protected final TeamMemberPolicies policies;
    protected final String teamId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamGetInfoResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamGetInfoResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = 0L;
                Long l2 = null;
                String str2 = null;
                String str3 = null;
                Long l3 = null;
                TeamMemberPolicies teamMemberPolicies = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("team_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("num_licensed_users".equals(mo4081)) {
                        l2 = StoneSerializers.uInt32().deserialize(f61Var);
                    } else if ("num_provisioned_users".equals(mo4081)) {
                        l3 = StoneSerializers.uInt32().deserialize(f61Var);
                    } else if ("policies".equals(mo4081)) {
                        teamMemberPolicies = TeamMemberPolicies.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("num_used_licenses".equals(mo4081)) {
                        l = StoneSerializers.uInt32().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"team_id\" missing.";
                } else if (l2 == null) {
                    m5288 = "Required field \"num_licensed_users\" missing.";
                } else if (l3 == null) {
                    m5288 = "Required field \"num_provisioned_users\" missing.";
                } else {
                    if (teamMemberPolicies != null) {
                        TeamGetInfoResult teamGetInfoResult = new TeamGetInfoResult(str2, str3, l2.longValue(), l3.longValue(), teamMemberPolicies, l.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamGetInfoResult, teamGetInfoResult.toStringMultiline());
                        return teamGetInfoResult;
                    }
                    m5288 = "Required field \"policies\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamGetInfoResult teamGetInfoResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("name");
            zw1.m10459(StoneSerializers.string(), teamGetInfoResult.name, w51Var, "team_id").serialize((StoneSerializer) teamGetInfoResult.teamId, w51Var);
            w51Var.mo5803("num_licensed_users");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(teamGetInfoResult.numLicensedUsers), w51Var);
            w51Var.mo5803("num_provisioned_users");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(teamGetInfoResult.numProvisionedUsers), w51Var);
            w51Var.mo5803("policies");
            TeamMemberPolicies.Serializer.INSTANCE.serialize((TeamMemberPolicies.Serializer) teamGetInfoResult.policies, w51Var);
            w51Var.mo5803("num_used_licenses");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(teamGetInfoResult.numUsedLicenses), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamGetInfoResult(String str, String str2, long j, long j2, TeamMemberPolicies teamMemberPolicies) {
        this(str, str2, j, j2, teamMemberPolicies, 0L);
    }

    public TeamGetInfoResult(String str, String str2, long j, long j2, TeamMemberPolicies teamMemberPolicies, long j3) {
        if (str == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str;
        if (str2 == null) {
            jk.m6316("Required value for 'teamId' is null");
            throw null;
        }
        this.teamId = str2;
        this.numLicensedUsers = j;
        this.numProvisionedUsers = j2;
        this.numUsedLicenses = j3;
        if (teamMemberPolicies != null) {
            this.policies = teamMemberPolicies;
        } else {
            jk.m6316("Required value for 'policies' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamGetInfoResult teamGetInfoResult;
        String str;
        String str2;
        String str3;
        String str4;
        TeamMemberPolicies teamMemberPolicies;
        TeamMemberPolicies teamMemberPolicies2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.name) == (str2 = (teamGetInfoResult = (TeamGetInfoResult) obj).name) || str.equals(str2)) && (((str3 = this.teamId) == (str4 = teamGetInfoResult.teamId) || str3.equals(str4)) && this.numLicensedUsers == teamGetInfoResult.numLicensedUsers && this.numProvisionedUsers == teamGetInfoResult.numProvisionedUsers && (((teamMemberPolicies = this.policies) == (teamMemberPolicies2 = teamGetInfoResult.policies) || teamMemberPolicies.equals(teamMemberPolicies2)) && this.numUsedLicenses == teamGetInfoResult.numUsedLicenses));
        }
        return true;
    }

    public String getName() {
        return this.name;
    }

    public long getNumLicensedUsers() {
        return this.numLicensedUsers;
    }

    public long getNumProvisionedUsers() {
        return this.numProvisionedUsers;
    }

    public long getNumUsedLicenses() {
        return this.numUsedLicenses;
    }

    public TeamMemberPolicies getPolicies() {
        return this.policies;
    }

    public String getTeamId() {
        return this.teamId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.teamId, Long.valueOf(this.numLicensedUsers), Long.valueOf(this.numProvisionedUsers), Long.valueOf(this.numUsedLicenses), this.policies});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
