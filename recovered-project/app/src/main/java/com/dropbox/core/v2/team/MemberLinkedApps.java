package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.ApiApp;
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
public class MemberLinkedApps {
    protected final List<ApiApp> linkedApiApps;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MemberLinkedApps> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberLinkedApps deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberLinkedApps memberLinkedApps = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_member_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("linked_api_apps".equals(mo4081)) {
                        list = (List) StoneSerializers.list(ApiApp.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"team_member_id\" missing.";
                } else {
                    if (list != null) {
                        memberLinkedApps = new MemberLinkedApps(str2, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(memberLinkedApps, memberLinkedApps.toStringMultiline());
                        return memberLinkedApps;
                    }
                    m5288 = "Required field \"linked_api_apps\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberLinkedApps;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberLinkedApps memberLinkedApps, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_member_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) memberLinkedApps.teamMemberId, w51Var);
            w51Var.mo5803("linked_api_apps");
            StoneSerializers.list(ApiApp.Serializer.INSTANCE).serialize((StoneSerializer) memberLinkedApps.linkedApiApps, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberLinkedApps(String str, List<ApiApp> list) {
        if (str == null) {
            jk.m6316("Required value for 'teamMemberId' is null");
            throw null;
        }
        this.teamMemberId = str;
        if (list == null) {
            jk.m6316("Required value for 'linkedApiApps' is null");
            throw null;
        }
        Iterator<ApiApp> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'linkedApiApps' is null");
                throw null;
            }
        }
        this.linkedApiApps = list;
    }

    public boolean equals(Object obj) {
        MemberLinkedApps memberLinkedApps;
        String str;
        String str2;
        List<ApiApp> list;
        List<ApiApp> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.teamMemberId) == (str2 = (memberLinkedApps = (MemberLinkedApps) obj).teamMemberId) || str.equals(str2)) && ((list = this.linkedApiApps) == (list2 = memberLinkedApps.linkedApiApps) || list.equals(list2));
        }
        return true;
    }

    public List<ApiApp> getLinkedApiApps() {
        return this.linkedApiApps;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamMemberId, this.linkedApiApps});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
