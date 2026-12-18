package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.StorageBucket;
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
public class GetStorageReport extends BaseDfbReport {
    protected final List<List<StorageBucket>> memberStorageMap;
    protected final List<Long> sharedFolders;
    protected final List<Long> sharedUsage;
    protected final List<Long> totalUsage;
    protected final List<Long> unsharedUsage;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetStorageReport> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetStorageReport deserialize(f61 f61Var, boolean z) {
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
                    } else if ("total_usage".equals(mo4081)) {
                        list = (List) f30.m5272(f61Var);
                    } else if ("shared_usage".equals(mo4081)) {
                        list2 = (List) f30.m5272(f61Var);
                    } else if ("unshared_usage".equals(mo4081)) {
                        list3 = (List) f30.m5272(f61Var);
                    } else if ("shared_folders".equals(mo4081)) {
                        list4 = (List) f30.m5272(f61Var);
                    } else if ("member_storage_map".equals(mo4081)) {
                        list5 = (List) StoneSerializers.list(StoneSerializers.list(StorageBucket.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"start_date\" missing.";
                } else if (list == null) {
                    m5288 = "Required field \"total_usage\" missing.";
                } else if (list2 == null) {
                    m5288 = "Required field \"shared_usage\" missing.";
                } else if (list3 == null) {
                    m5288 = "Required field \"unshared_usage\" missing.";
                } else if (list4 == null) {
                    m5288 = "Required field \"shared_folders\" missing.";
                } else {
                    if (list5 != null) {
                        GetStorageReport getStorageReport = new GetStorageReport(str2, list, list2, list3, list4, list5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(getStorageReport, getStorageReport.toStringMultiline());
                        return getStorageReport;
                    }
                    m5288 = "Required field \"member_storage_map\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetStorageReport getStorageReport, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("start_date");
            StoneSerializers.string().serialize((StoneSerializer<String>) getStorageReport.startDate, w51Var);
            w51Var.mo5803("total_usage");
            f30.m5274(f30.m5274(f30.m5274(StoneSerializers.list(StoneSerializers.nullable(StoneSerializers.uInt64())), getStorageReport.totalUsage, w51Var, "shared_usage"), getStorageReport.sharedUsage, w51Var, "unshared_usage"), getStorageReport.unsharedUsage, w51Var, "shared_folders").serialize((StoneSerializer) getStorageReport.sharedFolders, w51Var);
            w51Var.mo5803("member_storage_map");
            StoneSerializers.list(StoneSerializers.list(StorageBucket.Serializer.INSTANCE)).serialize((StoneSerializer) getStorageReport.memberStorageMap, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetStorageReport(String str, List<Long> list, List<Long> list2, List<Long> list3, List<Long> list4, List<List<StorageBucket>> list5) {
        super(str);
        if (list == null) {
            jk.m6316("Required value for 'totalUsage' is null");
            throw null;
        }
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'totalUsage' is null");
                throw null;
            }
        }
        this.totalUsage = list;
        if (list2 == null) {
            jk.m6316("Required value for 'sharedUsage' is null");
            throw null;
        }
        Iterator<Long> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'sharedUsage' is null");
                throw null;
            }
        }
        this.sharedUsage = list2;
        if (list3 == null) {
            jk.m6316("Required value for 'unsharedUsage' is null");
            throw null;
        }
        Iterator<Long> it3 = list3.iterator();
        while (it3.hasNext()) {
            if (it3.next() == null) {
                jk.m6316("An item in list 'unsharedUsage' is null");
                throw null;
            }
        }
        this.unsharedUsage = list3;
        if (list4 == null) {
            jk.m6316("Required value for 'sharedFolders' is null");
            throw null;
        }
        Iterator<Long> it4 = list4.iterator();
        while (it4.hasNext()) {
            if (it4.next() == null) {
                jk.m6316("An item in list 'sharedFolders' is null");
                throw null;
            }
        }
        this.sharedFolders = list4;
        if (list5 == null) {
            jk.m6316("Required value for 'memberStorageMap' is null");
            throw null;
        }
        for (List<StorageBucket> list6 : list5) {
            if (list6 == null) {
                jk.m6316("An item in list 'memberStorageMap' is null");
                throw null;
            }
            Iterator<StorageBucket> it5 = list6.iterator();
            while (it5.hasNext()) {
                if (it5.next() == null) {
                    jk.m6316("An item in listan item in list 'memberStorageMap' is null");
                    throw null;
                }
            }
        }
        this.memberStorageMap = list5;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public boolean equals(Object obj) {
        GetStorageReport getStorageReport;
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
        List<List<StorageBucket>> list9;
        List<List<StorageBucket>> list10;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.startDate) == (str2 = (getStorageReport = (GetStorageReport) obj).startDate) || str.equals(str2)) && (((list = this.totalUsage) == (list2 = getStorageReport.totalUsage) || list.equals(list2)) && (((list3 = this.sharedUsage) == (list4 = getStorageReport.sharedUsage) || list3.equals(list4)) && (((list5 = this.unsharedUsage) == (list6 = getStorageReport.unsharedUsage) || list5.equals(list6)) && (((list7 = this.sharedFolders) == (list8 = getStorageReport.sharedFolders) || list7.equals(list8)) && ((list9 = this.memberStorageMap) == (list10 = getStorageReport.memberStorageMap) || list9.equals(list10))))));
        }
        return true;
    }

    public List<List<StorageBucket>> getMemberStorageMap() {
        return this.memberStorageMap;
    }

    public List<Long> getSharedFolders() {
        return this.sharedFolders;
    }

    public List<Long> getSharedUsage() {
        return this.sharedUsage;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public String getStartDate() {
        return this.startDate;
    }

    public List<Long> getTotalUsage() {
        return this.totalUsage;
    }

    public List<Long> getUnsharedUsage() {
        return this.unsharedUsage;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.totalUsage, this.sharedUsage, this.unsharedUsage, this.sharedFolders, this.memberStorageMap});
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
