package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SharedFolderNestDetails {
    protected final String newNsPath;
    protected final String newParentNsId;
    protected final String previousNsPath;
    protected final String previousParentNsId;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String previousParentNsId = null;
        protected String newParentNsId = null;
        protected String previousNsPath = null;
        protected String newNsPath = null;

        public SharedFolderNestDetails build() {
            return new SharedFolderNestDetails(this.previousParentNsId, this.newParentNsId, this.previousNsPath, this.newNsPath);
        }

        public Builder withNewNsPath(String str) {
            this.newNsPath = str;
            return this;
        }

        public Builder withNewParentNsId(String str) {
            this.newParentNsId = str;
            return this;
        }

        public Builder withPreviousNsPath(String str) {
            this.previousNsPath = str;
            return this;
        }

        public Builder withPreviousParentNsId(String str) {
            this.previousParentNsId = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedFolderNestDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedFolderNestDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String str2 = null;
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
            String str3 = null;
            String str4 = null;
            String str5 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("previous_parent_ns_id".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("new_parent_ns_id".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else if ("previous_ns_path".equals(mo4081)) {
                    str4 = (String) zw1.m10448(f61Var);
                } else if ("new_ns_path".equals(mo4081)) {
                    str5 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SharedFolderNestDetails sharedFolderNestDetails = new SharedFolderNestDetails(str2, str3, str4, str5);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(sharedFolderNestDetails, sharedFolderNestDetails.toStringMultiline());
            return sharedFolderNestDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedFolderNestDetails sharedFolderNestDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (sharedFolderNestDetails.previousParentNsId != null) {
                zw1.m10447("previous_parent_ns_id", w51Var).serialize((StoneSerializer) sharedFolderNestDetails.previousParentNsId, w51Var);
            }
            if (sharedFolderNestDetails.newParentNsId != null) {
                zw1.m10447("new_parent_ns_id", w51Var).serialize((StoneSerializer) sharedFolderNestDetails.newParentNsId, w51Var);
            }
            if (sharedFolderNestDetails.previousNsPath != null) {
                zw1.m10447("previous_ns_path", w51Var).serialize((StoneSerializer) sharedFolderNestDetails.previousNsPath, w51Var);
            }
            if (sharedFolderNestDetails.newNsPath != null) {
                zw1.m10447("new_ns_path", w51Var).serialize((StoneSerializer) sharedFolderNestDetails.newNsPath, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedFolderNestDetails() {
        this(null, null, null, null);
    }

    public SharedFolderNestDetails(String str, String str2, String str3, String str4) {
        this.previousParentNsId = str;
        this.newParentNsId = str2;
        this.previousNsPath = str3;
        this.newNsPath = str4;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        SharedFolderNestDetails sharedFolderNestDetails;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.previousParentNsId) == (str2 = (sharedFolderNestDetails = (SharedFolderNestDetails) obj).previousParentNsId) || (str != null && str.equals(str2))) && (((str3 = this.newParentNsId) == (str4 = sharedFolderNestDetails.newParentNsId) || (str3 != null && str3.equals(str4))) && ((str5 = this.previousNsPath) == (str6 = sharedFolderNestDetails.previousNsPath) || (str5 != null && str5.equals(str6)))))) {
            String str7 = this.newNsPath;
            String str8 = sharedFolderNestDetails.newNsPath;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public String getNewNsPath() {
        return this.newNsPath;
    }

    public String getNewParentNsId() {
        return this.newParentNsId;
    }

    public String getPreviousNsPath() {
        return this.previousNsPath;
    }

    public String getPreviousParentNsId() {
        return this.previousParentNsId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousParentNsId, this.newParentNsId, this.previousNsPath, this.newNsPath});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
