package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FolderLogInfo;
import com.dropbox.core.v2.teamlog.LinkedDeviceLogInfo;
import com.dropbox.core.v2.teamlog.UserLinkedAppLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class JoinTeamDetails {
    protected final Boolean hasLinkedApps;
    protected final Boolean hasLinkedDevices;
    protected final Boolean hasLinkedSharedFolders;
    protected final List<UserLinkedAppLogInfo> linkedApps;
    protected final List<LinkedDeviceLogInfo> linkedDevices;
    protected final List<FolderLogInfo> linkedSharedFolders;
    protected final Boolean wasLinkedAppsTruncated;
    protected final Boolean wasLinkedDevicesTruncated;
    protected final Boolean wasLinkedSharedFoldersTruncated;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected Boolean hasLinkedApps;
        protected Boolean hasLinkedDevices;
        protected Boolean hasLinkedSharedFolders;
        protected final List<UserLinkedAppLogInfo> linkedApps;
        protected final List<LinkedDeviceLogInfo> linkedDevices;
        protected final List<FolderLogInfo> linkedSharedFolders;
        protected Boolean wasLinkedAppsTruncated;
        protected Boolean wasLinkedDevicesTruncated;
        protected Boolean wasLinkedSharedFoldersTruncated;

        public Builder(List<UserLinkedAppLogInfo> list, List<LinkedDeviceLogInfo> list2, List<FolderLogInfo> list3) {
            if (list == null) {
                jk.m6316("Required value for 'linkedApps' is null");
                throw null;
            }
            Iterator<UserLinkedAppLogInfo> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'linkedApps' is null");
                    throw null;
                }
            }
            this.linkedApps = list;
            if (list2 == null) {
                jk.m6316("Required value for 'linkedDevices' is null");
                throw null;
            }
            Iterator<LinkedDeviceLogInfo> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    jk.m6316("An item in list 'linkedDevices' is null");
                    throw null;
                }
            }
            this.linkedDevices = list2;
            if (list3 == null) {
                jk.m6316("Required value for 'linkedSharedFolders' is null");
                throw null;
            }
            Iterator<FolderLogInfo> it3 = list3.iterator();
            while (it3.hasNext()) {
                if (it3.next() == null) {
                    jk.m6316("An item in list 'linkedSharedFolders' is null");
                    throw null;
                }
            }
            this.linkedSharedFolders = list3;
            this.wasLinkedAppsTruncated = null;
            this.wasLinkedDevicesTruncated = null;
            this.wasLinkedSharedFoldersTruncated = null;
            this.hasLinkedApps = null;
            this.hasLinkedDevices = null;
            this.hasLinkedSharedFolders = null;
        }

        public JoinTeamDetails build() {
            return new JoinTeamDetails(this.linkedApps, this.linkedDevices, this.linkedSharedFolders, this.wasLinkedAppsTruncated, this.wasLinkedDevicesTruncated, this.wasLinkedSharedFoldersTruncated, this.hasLinkedApps, this.hasLinkedDevices, this.hasLinkedSharedFolders);
        }

        public Builder withHasLinkedApps(Boolean bool) {
            this.hasLinkedApps = bool;
            return this;
        }

        public Builder withHasLinkedDevices(Boolean bool) {
            this.hasLinkedDevices = bool;
            return this;
        }

        public Builder withHasLinkedSharedFolders(Boolean bool) {
            this.hasLinkedSharedFolders = bool;
            return this;
        }

        public Builder withWasLinkedAppsTruncated(Boolean bool) {
            this.wasLinkedAppsTruncated = bool;
            return this;
        }

        public Builder withWasLinkedDevicesTruncated(Boolean bool) {
            this.wasLinkedDevicesTruncated = bool;
            return this;
        }

        public Builder withWasLinkedSharedFoldersTruncated(Boolean bool) {
            this.wasLinkedSharedFoldersTruncated = bool;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<JoinTeamDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public JoinTeamDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                List list2 = null;
                List list3 = null;
                Boolean bool = null;
                Boolean bool2 = null;
                Boolean bool3 = null;
                Boolean bool4 = null;
                Boolean bool5 = null;
                Boolean bool6 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("linked_apps".equals(mo4081)) {
                        list = (List) StoneSerializers.list(UserLinkedAppLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("linked_devices".equals(mo4081)) {
                        list2 = (List) StoneSerializers.list(LinkedDeviceLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("linked_shared_folders".equals(mo4081)) {
                        list3 = (List) StoneSerializers.list(FolderLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("was_linked_apps_truncated".equals(mo4081)) {
                        bool = (Boolean) zw1.m10456(f61Var);
                    } else if ("was_linked_devices_truncated".equals(mo4081)) {
                        bool2 = (Boolean) zw1.m10456(f61Var);
                    } else if ("was_linked_shared_folders_truncated".equals(mo4081)) {
                        bool3 = (Boolean) zw1.m10456(f61Var);
                    } else if ("has_linked_apps".equals(mo4081)) {
                        bool4 = (Boolean) zw1.m10456(f61Var);
                    } else if ("has_linked_devices".equals(mo4081)) {
                        bool5 = (Boolean) zw1.m10456(f61Var);
                    } else if ("has_linked_shared_folders".equals(mo4081)) {
                        bool6 = (Boolean) zw1.m10456(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"linked_apps\" missing.";
                } else if (list2 == null) {
                    m5288 = "Required field \"linked_devices\" missing.";
                } else {
                    if (list3 != null) {
                        JoinTeamDetails joinTeamDetails = new JoinTeamDetails(list, list2, list3, bool, bool2, bool3, bool4, bool5, bool6);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(joinTeamDetails, joinTeamDetails.toStringMultiline());
                        return joinTeamDetails;
                    }
                    m5288 = "Required field \"linked_shared_folders\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(JoinTeamDetails joinTeamDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("linked_apps");
            StoneSerializers.list(UserLinkedAppLogInfo.Serializer.INSTANCE).serialize((StoneSerializer) joinTeamDetails.linkedApps, w51Var);
            w51Var.mo5803("linked_devices");
            StoneSerializers.list(LinkedDeviceLogInfo.Serializer.INSTANCE).serialize((StoneSerializer) joinTeamDetails.linkedDevices, w51Var);
            w51Var.mo5803("linked_shared_folders");
            StoneSerializers.list(FolderLogInfo.Serializer.INSTANCE).serialize((StoneSerializer) joinTeamDetails.linkedSharedFolders, w51Var);
            if (joinTeamDetails.wasLinkedAppsTruncated != null) {
                zw1.m10453("was_linked_apps_truncated", w51Var).serialize((StoneSerializer) joinTeamDetails.wasLinkedAppsTruncated, w51Var);
            }
            if (joinTeamDetails.wasLinkedDevicesTruncated != null) {
                zw1.m10453("was_linked_devices_truncated", w51Var).serialize((StoneSerializer) joinTeamDetails.wasLinkedDevicesTruncated, w51Var);
            }
            if (joinTeamDetails.wasLinkedSharedFoldersTruncated != null) {
                zw1.m10453("was_linked_shared_folders_truncated", w51Var).serialize((StoneSerializer) joinTeamDetails.wasLinkedSharedFoldersTruncated, w51Var);
            }
            if (joinTeamDetails.hasLinkedApps != null) {
                zw1.m10453("has_linked_apps", w51Var).serialize((StoneSerializer) joinTeamDetails.hasLinkedApps, w51Var);
            }
            if (joinTeamDetails.hasLinkedDevices != null) {
                zw1.m10453("has_linked_devices", w51Var).serialize((StoneSerializer) joinTeamDetails.hasLinkedDevices, w51Var);
            }
            if (joinTeamDetails.hasLinkedSharedFolders != null) {
                zw1.m10453("has_linked_shared_folders", w51Var).serialize((StoneSerializer) joinTeamDetails.hasLinkedSharedFolders, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public JoinTeamDetails(List<UserLinkedAppLogInfo> list, List<LinkedDeviceLogInfo> list2, List<FolderLogInfo> list3) {
        this(list, list2, list3, null, null, null, null, null, null);
    }

    public JoinTeamDetails(List<UserLinkedAppLogInfo> list, List<LinkedDeviceLogInfo> list2, List<FolderLogInfo> list3, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6) {
        if (list == null) {
            jk.m6316("Required value for 'linkedApps' is null");
            throw null;
        }
        Iterator<UserLinkedAppLogInfo> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'linkedApps' is null");
                throw null;
            }
        }
        this.linkedApps = list;
        if (list2 == null) {
            jk.m6316("Required value for 'linkedDevices' is null");
            throw null;
        }
        Iterator<LinkedDeviceLogInfo> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'linkedDevices' is null");
                throw null;
            }
        }
        this.linkedDevices = list2;
        if (list3 == null) {
            jk.m6316("Required value for 'linkedSharedFolders' is null");
            throw null;
        }
        Iterator<FolderLogInfo> it3 = list3.iterator();
        while (it3.hasNext()) {
            if (it3.next() == null) {
                jk.m6316("An item in list 'linkedSharedFolders' is null");
                throw null;
            }
        }
        this.linkedSharedFolders = list3;
        this.wasLinkedAppsTruncated = bool;
        this.wasLinkedDevicesTruncated = bool2;
        this.wasLinkedSharedFoldersTruncated = bool3;
        this.hasLinkedApps = bool4;
        this.hasLinkedDevices = bool5;
        this.hasLinkedSharedFolders = bool6;
    }

    public static Builder newBuilder(List<UserLinkedAppLogInfo> list, List<LinkedDeviceLogInfo> list2, List<FolderLogInfo> list3) {
        return new Builder(list, list2, list3);
    }

    public boolean equals(Object obj) {
        JoinTeamDetails joinTeamDetails;
        List<UserLinkedAppLogInfo> list;
        List<UserLinkedAppLogInfo> list2;
        List<LinkedDeviceLogInfo> list3;
        List<LinkedDeviceLogInfo> list4;
        List<FolderLogInfo> list5;
        List<FolderLogInfo> list6;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        Boolean bool6;
        Boolean bool7;
        Boolean bool8;
        Boolean bool9;
        Boolean bool10;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((list = this.linkedApps) == (list2 = (joinTeamDetails = (JoinTeamDetails) obj).linkedApps) || list.equals(list2)) && (((list3 = this.linkedDevices) == (list4 = joinTeamDetails.linkedDevices) || list3.equals(list4)) && (((list5 = this.linkedSharedFolders) == (list6 = joinTeamDetails.linkedSharedFolders) || list5.equals(list6)) && (((bool = this.wasLinkedAppsTruncated) == (bool2 = joinTeamDetails.wasLinkedAppsTruncated) || (bool != null && bool.equals(bool2))) && (((bool3 = this.wasLinkedDevicesTruncated) == (bool4 = joinTeamDetails.wasLinkedDevicesTruncated) || (bool3 != null && bool3.equals(bool4))) && (((bool5 = this.wasLinkedSharedFoldersTruncated) == (bool6 = joinTeamDetails.wasLinkedSharedFoldersTruncated) || (bool5 != null && bool5.equals(bool6))) && (((bool7 = this.hasLinkedApps) == (bool8 = joinTeamDetails.hasLinkedApps) || (bool7 != null && bool7.equals(bool8))) && ((bool9 = this.hasLinkedDevices) == (bool10 = joinTeamDetails.hasLinkedDevices) || (bool9 != null && bool9.equals(bool10))))))))))) {
            Boolean bool11 = this.hasLinkedSharedFolders;
            Boolean bool12 = joinTeamDetails.hasLinkedSharedFolders;
            if (bool11 == bool12) {
                return true;
            }
            if (bool11 != null && bool11.equals(bool12)) {
                return true;
            }
        }
        return false;
    }

    public Boolean getHasLinkedApps() {
        return this.hasLinkedApps;
    }

    public Boolean getHasLinkedDevices() {
        return this.hasLinkedDevices;
    }

    public Boolean getHasLinkedSharedFolders() {
        return this.hasLinkedSharedFolders;
    }

    public List<UserLinkedAppLogInfo> getLinkedApps() {
        return this.linkedApps;
    }

    public List<LinkedDeviceLogInfo> getLinkedDevices() {
        return this.linkedDevices;
    }

    public List<FolderLogInfo> getLinkedSharedFolders() {
        return this.linkedSharedFolders;
    }

    public Boolean getWasLinkedAppsTruncated() {
        return this.wasLinkedAppsTruncated;
    }

    public Boolean getWasLinkedDevicesTruncated() {
        return this.wasLinkedDevicesTruncated;
    }

    public Boolean getWasLinkedSharedFoldersTruncated() {
        return this.wasLinkedSharedFoldersTruncated;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.linkedApps, this.linkedDevices, this.linkedSharedFolders, this.wasLinkedAppsTruncated, this.wasLinkedDevicesTruncated, this.wasLinkedSharedFoldersTruncated, this.hasLinkedApps, this.hasLinkedDevices, this.hasLinkedSharedFolders});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
