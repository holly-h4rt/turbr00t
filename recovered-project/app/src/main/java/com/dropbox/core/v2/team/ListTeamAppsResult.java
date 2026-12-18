package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.MemberLinkedApps;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListTeamAppsResult {
    protected final List<MemberLinkedApps> apps;
    protected final String cursor;
    protected final boolean hasMore;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListTeamAppsResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListTeamAppsResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListTeamAppsResult listTeamAppsResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                Boolean bool = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("apps".equals(mo4081)) {
                        list = (List) StoneSerializers.list(MemberLinkedApps.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("has_more".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"apps\" missing.";
                } else {
                    if (bool != null) {
                        listTeamAppsResult = new ListTeamAppsResult(list, bool.booleanValue(), str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(listTeamAppsResult, listTeamAppsResult.toStringMultiline());
                        return listTeamAppsResult;
                    }
                    m5288 = "Required field \"has_more\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listTeamAppsResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListTeamAppsResult listTeamAppsResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("apps");
            vs1.m9739(StoneSerializers.list(MemberLinkedApps.Serializer.INSTANCE), listTeamAppsResult.apps, w51Var, "has_more").serialize((StoneSerializer) Boolean.valueOf(listTeamAppsResult.hasMore), w51Var);
            if (listTeamAppsResult.cursor != null) {
                zw1.m10447("cursor", w51Var).serialize((StoneSerializer) listTeamAppsResult.cursor, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListTeamAppsResult(List<MemberLinkedApps> list, boolean z) {
        this(list, z, null);
    }

    public ListTeamAppsResult(List<MemberLinkedApps> list, boolean z, String str) {
        if (list == null) {
            jk.m6316("Required value for 'apps' is null");
            throw null;
        }
        Iterator<MemberLinkedApps> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'apps' is null");
                throw null;
            }
        }
        this.apps = list;
        this.hasMore = z;
        this.cursor = str;
    }

    public boolean equals(Object obj) {
        ListTeamAppsResult listTeamAppsResult;
        List<MemberLinkedApps> list;
        List<MemberLinkedApps> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((list = this.apps) == (list2 = (listTeamAppsResult = (ListTeamAppsResult) obj).apps) || list.equals(list2)) && this.hasMore == listTeamAppsResult.hasMore)) {
            String str = this.cursor;
            String str2 = listTeamAppsResult.cursor;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public List<MemberLinkedApps> getApps() {
        return this.apps;
    }

    public String getCursor() {
        return this.cursor;
    }

    public boolean getHasMore() {
        return this.hasMore;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.apps, Boolean.valueOf(this.hasMore), this.cursor});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
