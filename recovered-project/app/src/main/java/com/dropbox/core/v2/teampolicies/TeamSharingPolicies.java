package com.dropbox.core.v2.teampolicies;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.GroupCreation;
import com.dropbox.core.v2.teampolicies.SharedFolderBlanketLinkRestrictionPolicy;
import com.dropbox.core.v2.teampolicies.SharedFolderJoinPolicy;
import com.dropbox.core.v2.teampolicies.SharedFolderMemberPolicy;
import com.dropbox.core.v2.teampolicies.SharedLinkCreatePolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class TeamSharingPolicies {
    protected final GroupCreation groupCreationPolicy;
    protected final SharedFolderJoinPolicy sharedFolderJoinPolicy;
    protected final SharedFolderBlanketLinkRestrictionPolicy sharedFolderLinkRestrictionPolicy;
    protected final SharedFolderMemberPolicy sharedFolderMemberPolicy;
    protected final SharedLinkCreatePolicy sharedLinkCreatePolicy;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamSharingPolicies> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamSharingPolicies deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SharedFolderMemberPolicy sharedFolderMemberPolicy = null;
                SharedFolderJoinPolicy sharedFolderJoinPolicy = null;
                SharedLinkCreatePolicy sharedLinkCreatePolicy = null;
                GroupCreation groupCreation = null;
                SharedFolderBlanketLinkRestrictionPolicy sharedFolderBlanketLinkRestrictionPolicy = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_folder_member_policy".equals(mo4081)) {
                        sharedFolderMemberPolicy = SharedFolderMemberPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("shared_folder_join_policy".equals(mo4081)) {
                        sharedFolderJoinPolicy = SharedFolderJoinPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("shared_link_create_policy".equals(mo4081)) {
                        sharedLinkCreatePolicy = SharedLinkCreatePolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("group_creation_policy".equals(mo4081)) {
                        groupCreation = GroupCreation.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("shared_folder_link_restriction_policy".equals(mo4081)) {
                        sharedFolderBlanketLinkRestrictionPolicy = SharedFolderBlanketLinkRestrictionPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (sharedFolderMemberPolicy == null) {
                    m5288 = "Required field \"shared_folder_member_policy\" missing.";
                } else if (sharedFolderJoinPolicy == null) {
                    m5288 = "Required field \"shared_folder_join_policy\" missing.";
                } else if (sharedLinkCreatePolicy == null) {
                    m5288 = "Required field \"shared_link_create_policy\" missing.";
                } else if (groupCreation == null) {
                    m5288 = "Required field \"group_creation_policy\" missing.";
                } else {
                    if (sharedFolderBlanketLinkRestrictionPolicy != null) {
                        TeamSharingPolicies teamSharingPolicies = new TeamSharingPolicies(sharedFolderMemberPolicy, sharedFolderJoinPolicy, sharedLinkCreatePolicy, groupCreation, sharedFolderBlanketLinkRestrictionPolicy);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamSharingPolicies, teamSharingPolicies.toStringMultiline());
                        return teamSharingPolicies;
                    }
                    m5288 = "Required field \"shared_folder_link_restriction_policy\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamSharingPolicies teamSharingPolicies, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_folder_member_policy");
            SharedFolderMemberPolicy.Serializer.INSTANCE.serialize(teamSharingPolicies.sharedFolderMemberPolicy, w51Var);
            w51Var.mo5803("shared_folder_join_policy");
            SharedFolderJoinPolicy.Serializer.INSTANCE.serialize(teamSharingPolicies.sharedFolderJoinPolicy, w51Var);
            w51Var.mo5803("shared_link_create_policy");
            SharedLinkCreatePolicy.Serializer.INSTANCE.serialize(teamSharingPolicies.sharedLinkCreatePolicy, w51Var);
            w51Var.mo5803("group_creation_policy");
            GroupCreation.Serializer.INSTANCE.serialize(teamSharingPolicies.groupCreationPolicy, w51Var);
            w51Var.mo5803("shared_folder_link_restriction_policy");
            SharedFolderBlanketLinkRestrictionPolicy.Serializer.INSTANCE.serialize(teamSharingPolicies.sharedFolderLinkRestrictionPolicy, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamSharingPolicies(SharedFolderMemberPolicy sharedFolderMemberPolicy, SharedFolderJoinPolicy sharedFolderJoinPolicy, SharedLinkCreatePolicy sharedLinkCreatePolicy, GroupCreation groupCreation, SharedFolderBlanketLinkRestrictionPolicy sharedFolderBlanketLinkRestrictionPolicy) {
        if (sharedFolderMemberPolicy == null) {
            jk.m6316("Required value for 'sharedFolderMemberPolicy' is null");
            throw null;
        }
        this.sharedFolderMemberPolicy = sharedFolderMemberPolicy;
        if (sharedFolderJoinPolicy == null) {
            jk.m6316("Required value for 'sharedFolderJoinPolicy' is null");
            throw null;
        }
        this.sharedFolderJoinPolicy = sharedFolderJoinPolicy;
        if (sharedLinkCreatePolicy == null) {
            jk.m6316("Required value for 'sharedLinkCreatePolicy' is null");
            throw null;
        }
        this.sharedLinkCreatePolicy = sharedLinkCreatePolicy;
        if (groupCreation == null) {
            jk.m6316("Required value for 'groupCreationPolicy' is null");
            throw null;
        }
        this.groupCreationPolicy = groupCreation;
        if (sharedFolderBlanketLinkRestrictionPolicy != null) {
            this.sharedFolderLinkRestrictionPolicy = sharedFolderBlanketLinkRestrictionPolicy;
        } else {
            jk.m6316("Required value for 'sharedFolderLinkRestrictionPolicy' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamSharingPolicies teamSharingPolicies;
        SharedFolderMemberPolicy sharedFolderMemberPolicy;
        SharedFolderMemberPolicy sharedFolderMemberPolicy2;
        SharedFolderJoinPolicy sharedFolderJoinPolicy;
        SharedFolderJoinPolicy sharedFolderJoinPolicy2;
        SharedLinkCreatePolicy sharedLinkCreatePolicy;
        SharedLinkCreatePolicy sharedLinkCreatePolicy2;
        GroupCreation groupCreation;
        GroupCreation groupCreation2;
        SharedFolderBlanketLinkRestrictionPolicy sharedFolderBlanketLinkRestrictionPolicy;
        SharedFolderBlanketLinkRestrictionPolicy sharedFolderBlanketLinkRestrictionPolicy2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((sharedFolderMemberPolicy = this.sharedFolderMemberPolicy) == (sharedFolderMemberPolicy2 = (teamSharingPolicies = (TeamSharingPolicies) obj).sharedFolderMemberPolicy) || sharedFolderMemberPolicy.equals(sharedFolderMemberPolicy2)) && (((sharedFolderJoinPolicy = this.sharedFolderJoinPolicy) == (sharedFolderJoinPolicy2 = teamSharingPolicies.sharedFolderJoinPolicy) || sharedFolderJoinPolicy.equals(sharedFolderJoinPolicy2)) && (((sharedLinkCreatePolicy = this.sharedLinkCreatePolicy) == (sharedLinkCreatePolicy2 = teamSharingPolicies.sharedLinkCreatePolicy) || sharedLinkCreatePolicy.equals(sharedLinkCreatePolicy2)) && (((groupCreation = this.groupCreationPolicy) == (groupCreation2 = teamSharingPolicies.groupCreationPolicy) || groupCreation.equals(groupCreation2)) && ((sharedFolderBlanketLinkRestrictionPolicy = this.sharedFolderLinkRestrictionPolicy) == (sharedFolderBlanketLinkRestrictionPolicy2 = teamSharingPolicies.sharedFolderLinkRestrictionPolicy) || sharedFolderBlanketLinkRestrictionPolicy.equals(sharedFolderBlanketLinkRestrictionPolicy2)))));
        }
        return true;
    }

    public GroupCreation getGroupCreationPolicy() {
        return this.groupCreationPolicy;
    }

    public SharedFolderJoinPolicy getSharedFolderJoinPolicy() {
        return this.sharedFolderJoinPolicy;
    }

    public SharedFolderBlanketLinkRestrictionPolicy getSharedFolderLinkRestrictionPolicy() {
        return this.sharedFolderLinkRestrictionPolicy;
    }

    public SharedFolderMemberPolicy getSharedFolderMemberPolicy() {
        return this.sharedFolderMemberPolicy;
    }

    public SharedLinkCreatePolicy getSharedLinkCreatePolicy() {
        return this.sharedLinkCreatePolicy;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedFolderMemberPolicy, this.sharedFolderJoinPolicy, this.sharedLinkCreatePolicy, this.groupCreationPolicy, this.sharedFolderLinkRestrictionPolicy});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
