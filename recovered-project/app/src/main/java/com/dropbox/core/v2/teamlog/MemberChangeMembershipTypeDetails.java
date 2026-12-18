package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TeamMembershipType;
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
public class MemberChangeMembershipTypeDetails {
    protected final TeamMembershipType newValue;
    protected final TeamMembershipType prevValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberChangeMembershipTypeDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberChangeMembershipTypeDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberChangeMembershipTypeDetails memberChangeMembershipTypeDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamMembershipType teamMembershipType = null;
                TeamMembershipType teamMembershipType2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("prev_value".equals(mo4081)) {
                        teamMembershipType = TeamMembershipType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        teamMembershipType2 = TeamMembershipType.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamMembershipType == null) {
                    m5288 = "Required field \"prev_value\" missing.";
                } else {
                    if (teamMembershipType2 != null) {
                        memberChangeMembershipTypeDetails = new MemberChangeMembershipTypeDetails(teamMembershipType, teamMembershipType2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(memberChangeMembershipTypeDetails, memberChangeMembershipTypeDetails.toStringMultiline());
                        return memberChangeMembershipTypeDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberChangeMembershipTypeDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberChangeMembershipTypeDetails memberChangeMembershipTypeDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("prev_value");
            TeamMembershipType.Serializer serializer = TeamMembershipType.Serializer.INSTANCE;
            serializer.serialize(memberChangeMembershipTypeDetails.prevValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(memberChangeMembershipTypeDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberChangeMembershipTypeDetails(TeamMembershipType teamMembershipType, TeamMembershipType teamMembershipType2) {
        if (teamMembershipType == null) {
            jk.m6316("Required value for 'prevValue' is null");
            throw null;
        }
        this.prevValue = teamMembershipType;
        if (teamMembershipType2 != null) {
            this.newValue = teamMembershipType2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        MemberChangeMembershipTypeDetails memberChangeMembershipTypeDetails;
        TeamMembershipType teamMembershipType;
        TeamMembershipType teamMembershipType2;
        TeamMembershipType teamMembershipType3;
        TeamMembershipType teamMembershipType4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamMembershipType = this.prevValue) == (teamMembershipType2 = (memberChangeMembershipTypeDetails = (MemberChangeMembershipTypeDetails) obj).prevValue) || teamMembershipType.equals(teamMembershipType2)) && ((teamMembershipType3 = this.newValue) == (teamMembershipType4 = memberChangeMembershipTypeDetails.newValue) || teamMembershipType3.equals(teamMembershipType4));
        }
        return true;
    }

    public TeamMembershipType getNewValue() {
        return this.newValue;
    }

    public TeamMembershipType getPrevValue() {
        return this.prevValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.prevValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
