package com.dropbox.core.v2.teamlog;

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
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class TeamSharingWhitelistSubjectsChangedDetails {
    protected final List<String> addedWhitelistSubjects;
    protected final List<String> removedWhitelistSubjects;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamSharingWhitelistSubjectsChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamSharingWhitelistSubjectsChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamSharingWhitelistSubjectsChangedDetails teamSharingWhitelistSubjectsChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                List list2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("added_whitelist_subjects".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("removed_whitelist_subjects".equals(mo4081)) {
                        list2 = (List) vs1.O(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"added_whitelist_subjects\" missing.";
                } else {
                    if (list2 != null) {
                        teamSharingWhitelistSubjectsChangedDetails = new TeamSharingWhitelistSubjectsChangedDetails(list, list2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamSharingWhitelistSubjectsChangedDetails, teamSharingWhitelistSubjectsChangedDetails.toStringMultiline());
                        return teamSharingWhitelistSubjectsChangedDetails;
                    }
                    m5288 = "Required field \"removed_whitelist_subjects\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamSharingWhitelistSubjectsChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamSharingWhitelistSubjectsChangedDetails teamSharingWhitelistSubjectsChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("added_whitelist_subjects", w51Var).serialize((StoneSerializer) teamSharingWhitelistSubjectsChangedDetails.addedWhitelistSubjects, w51Var);
            w51Var.mo5803("removed_whitelist_subjects");
            StoneSerializers.list(StoneSerializers.string()).serialize((StoneSerializer) teamSharingWhitelistSubjectsChangedDetails.removedWhitelistSubjects, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamSharingWhitelistSubjectsChangedDetails(List<String> list, List<String> list2) {
        if (list == null) {
            jk.m6316("Required value for 'addedWhitelistSubjects' is null");
            throw null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'addedWhitelistSubjects' is null");
                throw null;
            }
        }
        this.addedWhitelistSubjects = list;
        if (list2 == null) {
            jk.m6316("Required value for 'removedWhitelistSubjects' is null");
            throw null;
        }
        Iterator<String> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'removedWhitelistSubjects' is null");
                throw null;
            }
        }
        this.removedWhitelistSubjects = list2;
    }

    public boolean equals(Object obj) {
        TeamSharingWhitelistSubjectsChangedDetails teamSharingWhitelistSubjectsChangedDetails;
        List<String> list;
        List<String> list2;
        List<String> list3;
        List<String> list4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.addedWhitelistSubjects) == (list2 = (teamSharingWhitelistSubjectsChangedDetails = (TeamSharingWhitelistSubjectsChangedDetails) obj).addedWhitelistSubjects) || list.equals(list2)) && ((list3 = this.removedWhitelistSubjects) == (list4 = teamSharingWhitelistSubjectsChangedDetails.removedWhitelistSubjects) || list3.equals(list4));
        }
        return true;
    }

    public List<String> getAddedWhitelistSubjects() {
        return this.addedWhitelistSubjects;
    }

    public List<String> getRemovedWhitelistSubjects() {
        return this.removedWhitelistSubjects;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.addedWhitelistSubjects, this.removedWhitelistSubjects});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
