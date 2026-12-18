package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.ActiveWebSession;
import com.dropbox.core.v2.team.DesktopClientSession;
import com.dropbox.core.v2.team.MobileClientSession;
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
public class MemberDevices {
    protected final List<DesktopClientSession> desktopClients;
    protected final List<MobileClientSession> mobileClients;
    protected final String teamMemberId;
    protected final List<ActiveWebSession> webSessions;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected List<DesktopClientSession> desktopClients;
        protected List<MobileClientSession> mobileClients;
        protected final String teamMemberId;
        protected List<ActiveWebSession> webSessions;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'teamMemberId' is null");
                throw null;
            }
            this.teamMemberId = str;
            this.webSessions = null;
            this.desktopClients = null;
            this.mobileClients = null;
        }

        public MemberDevices build() {
            return new MemberDevices(this.teamMemberId, this.webSessions, this.desktopClients, this.mobileClients);
        }

        public Builder withDesktopClients(List<DesktopClientSession> list) {
            if (list != null) {
                Iterator<DesktopClientSession> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'desktopClients' is null");
                        return null;
                    }
                }
            }
            this.desktopClients = list;
            return this;
        }

        public Builder withMobileClients(List<MobileClientSession> list) {
            if (list != null) {
                Iterator<MobileClientSession> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'mobileClients' is null");
                        return null;
                    }
                }
            }
            this.mobileClients = list;
            return this;
        }

        public Builder withWebSessions(List<ActiveWebSession> list) {
            if (list != null) {
                Iterator<ActiveWebSession> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'webSessions' is null");
                        return null;
                    }
                }
            }
            this.webSessions = list;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MemberDevices> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberDevices deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberDevices memberDevices = null;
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
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_member_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("web_sessions".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(ActiveWebSession.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("desktop_clients".equals(mo4081)) {
                        list2 = (List) StoneSerializers.nullable(StoneSerializers.list(DesktopClientSession.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("mobile_clients".equals(mo4081)) {
                        list3 = (List) StoneSerializers.nullable(StoneSerializers.list(MobileClientSession.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    memberDevices = new MemberDevices(str2, list, list2, list3);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberDevices, memberDevices.toStringMultiline());
                    return memberDevices;
                }
                m5288 = "Required field \"team_member_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberDevices;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberDevices memberDevices, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_member_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) memberDevices.teamMemberId, w51Var);
            if (memberDevices.webSessions != null) {
                w51Var.mo5803("web_sessions");
                StoneSerializers.nullable(StoneSerializers.list(ActiveWebSession.Serializer.INSTANCE)).serialize((StoneSerializer) memberDevices.webSessions, w51Var);
            }
            if (memberDevices.desktopClients != null) {
                w51Var.mo5803("desktop_clients");
                StoneSerializers.nullable(StoneSerializers.list(DesktopClientSession.Serializer.INSTANCE)).serialize((StoneSerializer) memberDevices.desktopClients, w51Var);
            }
            if (memberDevices.mobileClients != null) {
                w51Var.mo5803("mobile_clients");
                StoneSerializers.nullable(StoneSerializers.list(MobileClientSession.Serializer.INSTANCE)).serialize((StoneSerializer) memberDevices.mobileClients, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberDevices(String str) {
        this(str, null, null, null);
    }

    public MemberDevices(String str, List<ActiveWebSession> list, List<DesktopClientSession> list2, List<MobileClientSession> list3) {
        if (str == null) {
            jk.m6316("Required value for 'teamMemberId' is null");
            throw null;
        }
        this.teamMemberId = str;
        if (list != null) {
            Iterator<ActiveWebSession> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'webSessions' is null");
                    throw null;
                }
            }
        }
        this.webSessions = list;
        if (list2 != null) {
            Iterator<DesktopClientSession> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    jk.m6316("An item in list 'desktopClients' is null");
                    throw null;
                }
            }
        }
        this.desktopClients = list2;
        if (list3 != null) {
            Iterator<MobileClientSession> it3 = list3.iterator();
            while (it3.hasNext()) {
                if (it3.next() == null) {
                    jk.m6316("An item in list 'mobileClients' is null");
                    throw null;
                }
            }
        }
        this.mobileClients = list3;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        MemberDevices memberDevices;
        String str;
        String str2;
        List<ActiveWebSession> list;
        List<ActiveWebSession> list2;
        List<DesktopClientSession> list3;
        List<DesktopClientSession> list4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.teamMemberId) == (str2 = (memberDevices = (MemberDevices) obj).teamMemberId) || str.equals(str2)) && (((list = this.webSessions) == (list2 = memberDevices.webSessions) || (list != null && list.equals(list2))) && ((list3 = this.desktopClients) == (list4 = memberDevices.desktopClients) || (list3 != null && list3.equals(list4)))))) {
            List<MobileClientSession> list5 = this.mobileClients;
            List<MobileClientSession> list6 = memberDevices.mobileClients;
            if (list5 == list6) {
                return true;
            }
            if (list5 != null && list5.equals(list6)) {
                return true;
            }
        }
        return false;
    }

    public List<DesktopClientSession> getDesktopClients() {
        return this.desktopClients;
    }

    public List<MobileClientSession> getMobileClients() {
        return this.mobileClients;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    public List<ActiveWebSession> getWebSessions() {
        return this.webSessions;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamMemberId, this.webSessions, this.desktopClients, this.mobileClients});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
