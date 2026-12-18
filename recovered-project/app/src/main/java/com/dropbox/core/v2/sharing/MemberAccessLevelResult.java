package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.ParentFolderAccessInfo;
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
/* loaded from: classes.dex */
public class MemberAccessLevelResult {
    protected final List<ParentFolderAccessInfo> accessDetails;
    protected final AccessLevel accessLevel;
    protected final String warning;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected AccessLevel accessLevel = null;
        protected String warning = null;
        protected List<ParentFolderAccessInfo> accessDetails = null;

        public MemberAccessLevelResult build() {
            return new MemberAccessLevelResult(this.accessLevel, this.warning, this.accessDetails);
        }

        public Builder withAccessDetails(List<ParentFolderAccessInfo> list) {
            if (list != null) {
                Iterator<ParentFolderAccessInfo> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'accessDetails' is null");
                        return null;
                    }
                }
            }
            this.accessDetails = list;
            return this;
        }

        public Builder withAccessLevel(AccessLevel accessLevel) {
            this.accessLevel = accessLevel;
            return this;
        }

        public Builder withWarning(String str) {
            this.warning = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MemberAccessLevelResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberAccessLevelResult deserialize(f61 f61Var, boolean z) {
            String str;
            AccessLevel accessLevel = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            String str2 = null;
            List list = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("access_level".equals(mo4081)) {
                    accessLevel = (AccessLevel) StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("warning".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("access_details".equals(mo4081)) {
                    list = (List) StoneSerializers.nullable(StoneSerializers.list(ParentFolderAccessInfo.Serializer.INSTANCE)).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            MemberAccessLevelResult memberAccessLevelResult = new MemberAccessLevelResult(accessLevel, str2, list);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(memberAccessLevelResult, memberAccessLevelResult.toStringMultiline());
            return memberAccessLevelResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberAccessLevelResult memberAccessLevelResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (memberAccessLevelResult.accessLevel != null) {
                w51Var.mo5803("access_level");
                StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).serialize((StoneSerializer) memberAccessLevelResult.accessLevel, w51Var);
            }
            if (memberAccessLevelResult.warning != null) {
                zw1.m10447("warning", w51Var).serialize((StoneSerializer) memberAccessLevelResult.warning, w51Var);
            }
            if (memberAccessLevelResult.accessDetails != null) {
                w51Var.mo5803("access_details");
                StoneSerializers.nullable(StoneSerializers.list(ParentFolderAccessInfo.Serializer.INSTANCE)).serialize((StoneSerializer) memberAccessLevelResult.accessDetails, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberAccessLevelResult() {
        this(null, null, null);
    }

    public MemberAccessLevelResult(AccessLevel accessLevel, String str, List<ParentFolderAccessInfo> list) {
        this.accessLevel = accessLevel;
        this.warning = str;
        if (list != null) {
            Iterator<ParentFolderAccessInfo> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'accessDetails' is null");
                    throw null;
                }
            }
        }
        this.accessDetails = list;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        MemberAccessLevelResult memberAccessLevelResult;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((accessLevel = this.accessLevel) == (accessLevel2 = (memberAccessLevelResult = (MemberAccessLevelResult) obj).accessLevel) || (accessLevel != null && accessLevel.equals(accessLevel2))) && ((str = this.warning) == (str2 = memberAccessLevelResult.warning) || (str != null && str.equals(str2))))) {
            List<ParentFolderAccessInfo> list = this.accessDetails;
            List<ParentFolderAccessInfo> list2 = memberAccessLevelResult.accessDetails;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public List<ParentFolderAccessInfo> getAccessDetails() {
        return this.accessDetails;
    }

    public AccessLevel getAccessLevel() {
        return this.accessLevel;
    }

    public String getWarning() {
        return this.warning;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.accessLevel, this.warning, this.accessDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
