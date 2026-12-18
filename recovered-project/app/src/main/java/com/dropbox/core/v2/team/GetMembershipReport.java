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
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetMembershipReport extends BaseDfbReport {
    protected final List<Long> licenses;
    protected final List<Long> membersJoined;
    protected final List<Long> pendingInvites;
    protected final List<Long> suspendedMembers;
    protected final List<Long> teamSize;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetMembershipReport> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetMembershipReport deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                List list = null;
                List list2 = null;
                List list3 = null;
                List list4 = null;
                List list5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("start_date".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("team_size".equals(mo4081)) {
                        list = (List) f30.m5272(f61Var);
                    } else if ("pending_invites".equals(mo4081)) {
                        list2 = (List) f30.m5272(f61Var);
                    } else if ("members_joined".equals(mo4081)) {
                        list3 = (List) f30.m5272(f61Var);
                    } else if ("suspended_members".equals(mo4081)) {
                        list4 = (List) f30.m5272(f61Var);
                    } else if ("licenses".equals(mo4081)) {
                        list5 = (List) f30.m5272(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"start_date\" missing.";
                } else if (list == null) {
                    m5288 = "Required field \"team_size\" missing.";
                } else if (list2 == null) {
                    m5288 = "Required field \"pending_invites\" missing.";
                } else if (list3 == null) {
                    m5288 = "Required field \"members_joined\" missing.";
                } else if (list4 == null) {
                    m5288 = "Required field \"suspended_members\" missing.";
                } else {
                    if (list5 != null) {
                        GetMembershipReport getMembershipReport = new GetMembershipReport(str2, list, list2, list3, list4, list5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(getMembershipReport, getMembershipReport.toStringMultiline());
                        return getMembershipReport;
                    }
                    m5288 = "Required field \"licenses\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetMembershipReport getMembershipReport, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("start_date");
            StoneSerializers.string().serialize((StoneSerializer<String>) getMembershipReport.startDate, w51Var);
            w51Var.mo5803("team_size");
            f30.m5274(f30.m5274(f30.m5274(f30.m5274(StoneSerializers.list(StoneSerializers.nullable(StoneSerializers.uInt64())), getMembershipReport.teamSize, w51Var, "pending_invites"), getMembershipReport.pendingInvites, w51Var, "members_joined"), getMembershipReport.membersJoined, w51Var, "suspended_members"), getMembershipReport.suspendedMembers, w51Var, "licenses").serialize((StoneSerializer) getMembershipReport.licenses, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetMembershipReport(String str, List<Long> list, List<Long> list2, List<Long> list3, List<Long> list4, List<Long> list5) {
        super(str);
        if (list == null) {
            jk.m6316("Required value for 'teamSize' is null");
            throw null;
        }
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'teamSize' is null");
                throw null;
            }
        }
        this.teamSize = list;
        if (list2 == null) {
            jk.m6316("Required value for 'pendingInvites' is null");
            throw null;
        }
        Iterator<Long> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'pendingInvites' is null");
                throw null;
            }
        }
        this.pendingInvites = list2;
        if (list3 == null) {
            jk.m6316("Required value for 'membersJoined' is null");
            throw null;
        }
        Iterator<Long> it3 = list3.iterator();
        while (it3.hasNext()) {
            if (it3.next() == null) {
                jk.m6316("An item in list 'membersJoined' is null");
                throw null;
            }
        }
        this.membersJoined = list3;
        if (list4 == null) {
            jk.m6316("Required value for 'suspendedMembers' is null");
            throw null;
        }
        Iterator<Long> it4 = list4.iterator();
        while (it4.hasNext()) {
            if (it4.next() == null) {
                jk.m6316("An item in list 'suspendedMembers' is null");
                throw null;
            }
        }
        this.suspendedMembers = list4;
        if (list5 == null) {
            jk.m6316("Required value for 'licenses' is null");
            throw null;
        }
        Iterator<Long> it5 = list5.iterator();
        while (it5.hasNext()) {
            if (it5.next() == null) {
                jk.m6316("An item in list 'licenses' is null");
                throw null;
            }
        }
        this.licenses = list5;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public boolean equals(Object obj) {
        GetMembershipReport getMembershipReport;
        String str;
        String str2;
        List<Long> list;
        List<Long> list2;
        List<Long> list3;
        List<Long> list4;
        List<Long> list5;
        List<Long> list6;
        List<Long> list7;
        List<Long> list8;
        List<Long> list9;
        List<Long> list10;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.startDate) == (str2 = (getMembershipReport = (GetMembershipReport) obj).startDate) || str.equals(str2)) && (((list = this.teamSize) == (list2 = getMembershipReport.teamSize) || list.equals(list2)) && (((list3 = this.pendingInvites) == (list4 = getMembershipReport.pendingInvites) || list3.equals(list4)) && (((list5 = this.membersJoined) == (list6 = getMembershipReport.membersJoined) || list5.equals(list6)) && (((list7 = this.suspendedMembers) == (list8 = getMembershipReport.suspendedMembers) || list7.equals(list8)) && ((list9 = this.licenses) == (list10 = getMembershipReport.licenses) || list9.equals(list10))))));
        }
        return true;
    }

    public List<Long> getLicenses() {
        return this.licenses;
    }

    public List<Long> getMembersJoined() {
        return this.membersJoined;
    }

    public List<Long> getPendingInvites() {
        return this.pendingInvites;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public String getStartDate() {
        return this.startDate;
    }

    public List<Long> getSuspendedMembers() {
        return this.suspendedMembers;
    }

    public List<Long> getTeamSize() {
        return this.teamSize;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.teamSize, this.pendingInvites, this.membersJoined, this.suspendedMembers, this.licenses});
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
