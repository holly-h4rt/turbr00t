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
public class GetActivityReport extends BaseDfbReport {
    protected final List<Long> activeSharedFolders1Day;
    protected final List<Long> activeSharedFolders28Day;
    protected final List<Long> activeSharedFolders7Day;
    protected final List<Long> activeUsers1Day;
    protected final List<Long> activeUsers28Day;
    protected final List<Long> activeUsers7Day;
    protected final List<Long> adds;
    protected final List<Long> deletes;
    protected final List<Long> edits;
    protected final List<Long> sharedLinksCreated;
    protected final List<Long> sharedLinksViewedByNotLoggedIn;
    protected final List<Long> sharedLinksViewedByOutsideUser;
    protected final List<Long> sharedLinksViewedByTeam;
    protected final List<Long> sharedLinksViewedTotal;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetActivityReport> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetActivityReport deserialize(f61 f61Var, boolean z) {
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
                List list6 = null;
                List list7 = null;
                List list8 = null;
                List list9 = null;
                List list10 = null;
                List list11 = null;
                List list12 = null;
                List list13 = null;
                List list14 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("start_date".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("adds".equals(mo4081)) {
                        list = (List) f30.m5272(f61Var);
                    } else if ("edits".equals(mo4081)) {
                        list2 = (List) f30.m5272(f61Var);
                    } else if ("deletes".equals(mo4081)) {
                        list3 = (List) f30.m5272(f61Var);
                    } else if ("active_users_28_day".equals(mo4081)) {
                        list4 = (List) f30.m5272(f61Var);
                    } else if ("active_users_7_day".equals(mo4081)) {
                        list5 = (List) f30.m5272(f61Var);
                    } else if ("active_users_1_day".equals(mo4081)) {
                        list6 = (List) f30.m5272(f61Var);
                    } else if ("active_shared_folders_28_day".equals(mo4081)) {
                        list7 = (List) f30.m5272(f61Var);
                    } else if ("active_shared_folders_7_day".equals(mo4081)) {
                        list8 = (List) f30.m5272(f61Var);
                    } else if ("active_shared_folders_1_day".equals(mo4081)) {
                        list9 = (List) f30.m5272(f61Var);
                    } else if ("shared_links_created".equals(mo4081)) {
                        list10 = (List) f30.m5272(f61Var);
                    } else if ("shared_links_viewed_by_team".equals(mo4081)) {
                        list11 = (List) f30.m5272(f61Var);
                    } else if ("shared_links_viewed_by_outside_user".equals(mo4081)) {
                        list12 = (List) f30.m5272(f61Var);
                    } else if ("shared_links_viewed_by_not_logged_in".equals(mo4081)) {
                        list13 = (List) f30.m5272(f61Var);
                    } else if ("shared_links_viewed_total".equals(mo4081)) {
                        list14 = (List) f30.m5272(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"start_date\" missing.";
                } else if (list == null) {
                    m5288 = "Required field \"adds\" missing.";
                } else if (list2 == null) {
                    m5288 = "Required field \"edits\" missing.";
                } else if (list3 == null) {
                    m5288 = "Required field \"deletes\" missing.";
                } else if (list4 == null) {
                    m5288 = "Required field \"active_users_28_day\" missing.";
                } else if (list5 == null) {
                    m5288 = "Required field \"active_users_7_day\" missing.";
                } else if (list6 == null) {
                    m5288 = "Required field \"active_users_1_day\" missing.";
                } else if (list7 == null) {
                    m5288 = "Required field \"active_shared_folders_28_day\" missing.";
                } else if (list8 == null) {
                    m5288 = "Required field \"active_shared_folders_7_day\" missing.";
                } else if (list9 == null) {
                    m5288 = "Required field \"active_shared_folders_1_day\" missing.";
                } else if (list10 == null) {
                    m5288 = "Required field \"shared_links_created\" missing.";
                } else if (list11 == null) {
                    m5288 = "Required field \"shared_links_viewed_by_team\" missing.";
                } else if (list12 == null) {
                    m5288 = "Required field \"shared_links_viewed_by_outside_user\" missing.";
                } else if (list13 == null) {
                    m5288 = "Required field \"shared_links_viewed_by_not_logged_in\" missing.";
                } else {
                    if (list14 != null) {
                        GetActivityReport getActivityReport = new GetActivityReport(str2, list, list2, list3, list4, list5, list6, list7, list8, list9, list10, list11, list12, list13, list14);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(getActivityReport, getActivityReport.toStringMultiline());
                        return getActivityReport;
                    }
                    m5288 = "Required field \"shared_links_viewed_total\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetActivityReport getActivityReport, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("start_date");
            StoneSerializers.string().serialize((StoneSerializer<String>) getActivityReport.startDate, w51Var);
            w51Var.mo5803("adds");
            f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(StoneSerializers.list(StoneSerializers.nullable(StoneSerializers.uInt64())), getActivityReport.adds, w51Var, "edits"), getActivityReport.edits, w51Var, "deletes"), getActivityReport.deletes, w51Var, "active_users_28_day"), getActivityReport.activeUsers28Day, w51Var, "active_users_7_day"), getActivityReport.activeUsers7Day, w51Var, "active_users_1_day"), getActivityReport.activeUsers1Day, w51Var, "active_shared_folders_28_day"), getActivityReport.activeSharedFolders28Day, w51Var, "active_shared_folders_7_day"), getActivityReport.activeSharedFolders7Day, w51Var, "active_shared_folders_1_day"), getActivityReport.activeSharedFolders1Day, w51Var, "shared_links_created"), getActivityReport.sharedLinksCreated, w51Var, "shared_links_viewed_by_team"), getActivityReport.sharedLinksViewedByTeam, w51Var, "shared_links_viewed_by_outside_user"), getActivityReport.sharedLinksViewedByOutsideUser, w51Var, "shared_links_viewed_by_not_logged_in"), getActivityReport.sharedLinksViewedByNotLoggedIn, w51Var, "shared_links_viewed_total").serialize((StoneSerializer) getActivityReport.sharedLinksViewedTotal, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetActivityReport(String str, List<Long> list, List<Long> list2, List<Long> list3, List<Long> list4, List<Long> list5, List<Long> list6, List<Long> list7, List<Long> list8, List<Long> list9, List<Long> list10, List<Long> list11, List<Long> list12, List<Long> list13, List<Long> list14) {
        super(str);
        if (list == null) {
            jk.m6316("Required value for 'adds' is null");
            throw null;
        }
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'adds' is null");
                throw null;
            }
        }
        this.adds = list;
        if (list2 == null) {
            jk.m6316("Required value for 'edits' is null");
            throw null;
        }
        Iterator<Long> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'edits' is null");
                throw null;
            }
        }
        this.edits = list2;
        if (list3 == null) {
            jk.m6316("Required value for 'deletes' is null");
            throw null;
        }
        Iterator<Long> it3 = list3.iterator();
        while (it3.hasNext()) {
            if (it3.next() == null) {
                jk.m6316("An item in list 'deletes' is null");
                throw null;
            }
        }
        this.deletes = list3;
        if (list4 == null) {
            jk.m6316("Required value for 'activeUsers28Day' is null");
            throw null;
        }
        Iterator<Long> it4 = list4.iterator();
        while (it4.hasNext()) {
            if (it4.next() == null) {
                jk.m6316("An item in list 'activeUsers28Day' is null");
                throw null;
            }
        }
        this.activeUsers28Day = list4;
        if (list5 == null) {
            jk.m6316("Required value for 'activeUsers7Day' is null");
            throw null;
        }
        Iterator<Long> it5 = list5.iterator();
        while (it5.hasNext()) {
            if (it5.next() == null) {
                jk.m6316("An item in list 'activeUsers7Day' is null");
                throw null;
            }
        }
        this.activeUsers7Day = list5;
        if (list6 == null) {
            jk.m6316("Required value for 'activeUsers1Day' is null");
            throw null;
        }
        Iterator<Long> it6 = list6.iterator();
        while (it6.hasNext()) {
            if (it6.next() == null) {
                jk.m6316("An item in list 'activeUsers1Day' is null");
                throw null;
            }
        }
        this.activeUsers1Day = list6;
        if (list7 == null) {
            jk.m6316("Required value for 'activeSharedFolders28Day' is null");
            throw null;
        }
        Iterator<Long> it7 = list7.iterator();
        while (it7.hasNext()) {
            if (it7.next() == null) {
                jk.m6316("An item in list 'activeSharedFolders28Day' is null");
                throw null;
            }
        }
        this.activeSharedFolders28Day = list7;
        if (list8 == null) {
            jk.m6316("Required value for 'activeSharedFolders7Day' is null");
            throw null;
        }
        Iterator<Long> it8 = list8.iterator();
        while (it8.hasNext()) {
            if (it8.next() == null) {
                jk.m6316("An item in list 'activeSharedFolders7Day' is null");
                throw null;
            }
        }
        this.activeSharedFolders7Day = list8;
        if (list9 == null) {
            jk.m6316("Required value for 'activeSharedFolders1Day' is null");
            throw null;
        }
        Iterator<Long> it9 = list9.iterator();
        while (it9.hasNext()) {
            if (it9.next() == null) {
                jk.m6316("An item in list 'activeSharedFolders1Day' is null");
                throw null;
            }
        }
        this.activeSharedFolders1Day = list9;
        if (list10 == null) {
            jk.m6316("Required value for 'sharedLinksCreated' is null");
            throw null;
        }
        Iterator<Long> it10 = list10.iterator();
        while (it10.hasNext()) {
            if (it10.next() == null) {
                jk.m6316("An item in list 'sharedLinksCreated' is null");
                throw null;
            }
        }
        this.sharedLinksCreated = list10;
        if (list11 == null) {
            jk.m6316("Required value for 'sharedLinksViewedByTeam' is null");
            throw null;
        }
        Iterator<Long> it11 = list11.iterator();
        while (it11.hasNext()) {
            if (it11.next() == null) {
                jk.m6316("An item in list 'sharedLinksViewedByTeam' is null");
                throw null;
            }
        }
        this.sharedLinksViewedByTeam = list11;
        if (list12 == null) {
            jk.m6316("Required value for 'sharedLinksViewedByOutsideUser' is null");
            throw null;
        }
        Iterator<Long> it12 = list12.iterator();
        while (it12.hasNext()) {
            if (it12.next() == null) {
                jk.m6316("An item in list 'sharedLinksViewedByOutsideUser' is null");
                throw null;
            }
        }
        this.sharedLinksViewedByOutsideUser = list12;
        if (list13 == null) {
            jk.m6316("Required value for 'sharedLinksViewedByNotLoggedIn' is null");
            throw null;
        }
        Iterator<Long> it13 = list13.iterator();
        while (it13.hasNext()) {
            if (it13.next() == null) {
                jk.m6316("An item in list 'sharedLinksViewedByNotLoggedIn' is null");
                throw null;
            }
        }
        this.sharedLinksViewedByNotLoggedIn = list13;
        if (list14 == null) {
            jk.m6316("Required value for 'sharedLinksViewedTotal' is null");
            throw null;
        }
        Iterator<Long> it14 = list14.iterator();
        while (it14.hasNext()) {
            if (it14.next() == null) {
                jk.m6316("An item in list 'sharedLinksViewedTotal' is null");
                throw null;
            }
        }
        this.sharedLinksViewedTotal = list14;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public boolean equals(Object obj) {
        GetActivityReport getActivityReport;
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
        List<Long> list11;
        List<Long> list12;
        List<Long> list13;
        List<Long> list14;
        List<Long> list15;
        List<Long> list16;
        List<Long> list17;
        List<Long> list18;
        List<Long> list19;
        List<Long> list20;
        List<Long> list21;
        List<Long> list22;
        List<Long> list23;
        List<Long> list24;
        List<Long> list25;
        List<Long> list26;
        List<Long> list27;
        List<Long> list28;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.startDate) == (str2 = (getActivityReport = (GetActivityReport) obj).startDate) || str.equals(str2)) && (((list = this.adds) == (list2 = getActivityReport.adds) || list.equals(list2)) && (((list3 = this.edits) == (list4 = getActivityReport.edits) || list3.equals(list4)) && (((list5 = this.deletes) == (list6 = getActivityReport.deletes) || list5.equals(list6)) && (((list7 = this.activeUsers28Day) == (list8 = getActivityReport.activeUsers28Day) || list7.equals(list8)) && (((list9 = this.activeUsers7Day) == (list10 = getActivityReport.activeUsers7Day) || list9.equals(list10)) && (((list11 = this.activeUsers1Day) == (list12 = getActivityReport.activeUsers1Day) || list11.equals(list12)) && (((list13 = this.activeSharedFolders28Day) == (list14 = getActivityReport.activeSharedFolders28Day) || list13.equals(list14)) && (((list15 = this.activeSharedFolders7Day) == (list16 = getActivityReport.activeSharedFolders7Day) || list15.equals(list16)) && (((list17 = this.activeSharedFolders1Day) == (list18 = getActivityReport.activeSharedFolders1Day) || list17.equals(list18)) && (((list19 = this.sharedLinksCreated) == (list20 = getActivityReport.sharedLinksCreated) || list19.equals(list20)) && (((list21 = this.sharedLinksViewedByTeam) == (list22 = getActivityReport.sharedLinksViewedByTeam) || list21.equals(list22)) && (((list23 = this.sharedLinksViewedByOutsideUser) == (list24 = getActivityReport.sharedLinksViewedByOutsideUser) || list23.equals(list24)) && (((list25 = this.sharedLinksViewedByNotLoggedIn) == (list26 = getActivityReport.sharedLinksViewedByNotLoggedIn) || list25.equals(list26)) && ((list27 = this.sharedLinksViewedTotal) == (list28 = getActivityReport.sharedLinksViewedTotal) || list27.equals(list28)))))))))))))));
        }
        return true;
    }

    public List<Long> getActiveSharedFolders1Day() {
        return this.activeSharedFolders1Day;
    }

    public List<Long> getActiveSharedFolders28Day() {
        return this.activeSharedFolders28Day;
    }

    public List<Long> getActiveSharedFolders7Day() {
        return this.activeSharedFolders7Day;
    }

    public List<Long> getActiveUsers1Day() {
        return this.activeUsers1Day;
    }

    public List<Long> getActiveUsers28Day() {
        return this.activeUsers28Day;
    }

    public List<Long> getActiveUsers7Day() {
        return this.activeUsers7Day;
    }

    public List<Long> getAdds() {
        return this.adds;
    }

    public List<Long> getDeletes() {
        return this.deletes;
    }

    public List<Long> getEdits() {
        return this.edits;
    }

    public List<Long> getSharedLinksCreated() {
        return this.sharedLinksCreated;
    }

    public List<Long> getSharedLinksViewedByNotLoggedIn() {
        return this.sharedLinksViewedByNotLoggedIn;
    }

    public List<Long> getSharedLinksViewedByOutsideUser() {
        return this.sharedLinksViewedByOutsideUser;
    }

    public List<Long> getSharedLinksViewedByTeam() {
        return this.sharedLinksViewedByTeam;
    }

    public List<Long> getSharedLinksViewedTotal() {
        return this.sharedLinksViewedTotal;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public String getStartDate() {
        return this.startDate;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.adds, this.edits, this.deletes, this.activeUsers28Day, this.activeUsers7Day, this.activeUsers1Day, this.activeSharedFolders28Day, this.activeSharedFolders7Day, this.activeSharedFolders1Day, this.sharedLinksCreated, this.sharedLinksViewedByTeam, this.sharedLinksViewedByOutsideUser, this.sharedLinksViewedByNotLoggedIn, this.sharedLinksViewedTotal});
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
