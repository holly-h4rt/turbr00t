package com.dropbox.core.v2.users;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.OfficeAddInPolicy;
import com.dropbox.core.v2.teampolicies.TeamSharingPolicies;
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
public class FullTeam extends Team {
    protected final OfficeAddInPolicy officeAddinPolicy;
    protected final TeamSharingPolicies sharingPolicies;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FullTeam> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FullTeam deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FullTeam fullTeam = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                TeamSharingPolicies teamSharingPolicies = null;
                OfficeAddInPolicy officeAddInPolicy = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("sharing_policies".equals(mo4081)) {
                        teamSharingPolicies = TeamSharingPolicies.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("office_addin_policy".equals(mo4081)) {
                        officeAddInPolicy = OfficeAddInPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (teamSharingPolicies == null) {
                    m5288 = "Required field \"sharing_policies\" missing.";
                } else {
                    if (officeAddInPolicy != null) {
                        fullTeam = new FullTeam(str2, str3, teamSharingPolicies, officeAddInPolicy);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fullTeam, fullTeam.toStringMultiline());
                        return fullTeam;
                    }
                    m5288 = "Required field \"office_addin_policy\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fullTeam;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FullTeam fullTeam, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            zw1.m10459(StoneSerializers.string(), fullTeam.id, w51Var, "name").serialize((StoneSerializer) fullTeam.name, w51Var);
            w51Var.mo5803("sharing_policies");
            TeamSharingPolicies.Serializer.INSTANCE.serialize((TeamSharingPolicies.Serializer) fullTeam.sharingPolicies, w51Var);
            w51Var.mo5803("office_addin_policy");
            OfficeAddInPolicy.Serializer.INSTANCE.serialize(fullTeam.officeAddinPolicy, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FullTeam(String str, String str2, TeamSharingPolicies teamSharingPolicies, OfficeAddInPolicy officeAddInPolicy) {
        super(str, str2);
        if (teamSharingPolicies == null) {
            jk.m6316("Required value for 'sharingPolicies' is null");
            throw null;
        }
        this.sharingPolicies = teamSharingPolicies;
        if (officeAddInPolicy != null) {
            this.officeAddinPolicy = officeAddInPolicy;
        } else {
            jk.m6316("Required value for 'officeAddinPolicy' is null");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.users.Team
    public boolean equals(Object obj) {
        FullTeam fullTeam;
        String str;
        String str2;
        String str3;
        String str4;
        TeamSharingPolicies teamSharingPolicies;
        TeamSharingPolicies teamSharingPolicies2;
        OfficeAddInPolicy officeAddInPolicy;
        OfficeAddInPolicy officeAddInPolicy2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.id) == (str2 = (fullTeam = (FullTeam) obj).id) || str.equals(str2)) && (((str3 = this.name) == (str4 = fullTeam.name) || str3.equals(str4)) && (((teamSharingPolicies = this.sharingPolicies) == (teamSharingPolicies2 = fullTeam.sharingPolicies) || teamSharingPolicies.equals(teamSharingPolicies2)) && ((officeAddInPolicy = this.officeAddinPolicy) == (officeAddInPolicy2 = fullTeam.officeAddinPolicy) || officeAddInPolicy.equals(officeAddInPolicy2))));
        }
        return true;
    }

    @Override // com.dropbox.core.v2.users.Team
    public String getId() {
        return this.id;
    }

    @Override // com.dropbox.core.v2.users.Team
    public String getName() {
        return this.name;
    }

    public OfficeAddInPolicy getOfficeAddinPolicy() {
        return this.officeAddinPolicy;
    }

    public TeamSharingPolicies getSharingPolicies() {
        return this.sharingPolicies;
    }

    @Override // com.dropbox.core.v2.users.Team
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.sharingPolicies, this.officeAddinPolicy});
    }

    @Override // com.dropbox.core.v2.users.Team
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.users.Team
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
