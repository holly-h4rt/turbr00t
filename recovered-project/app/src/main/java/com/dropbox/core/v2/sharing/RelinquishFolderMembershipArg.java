package com.dropbox.core.v2.sharing;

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
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RelinquishFolderMembershipArg {
    protected final boolean leaveACopy;
    protected final String sharedFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RelinquishFolderMembershipArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RelinquishFolderMembershipArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RelinquishFolderMembershipArg relinquishFolderMembershipArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("leave_a_copy".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    relinquishFolderMembershipArg = new RelinquishFolderMembershipArg(str2, bool.booleanValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(relinquishFolderMembershipArg, relinquishFolderMembershipArg.toStringMultiline());
                    return relinquishFolderMembershipArg;
                }
                m5288 = "Required field \"shared_folder_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return relinquishFolderMembershipArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RelinquishFolderMembershipArg relinquishFolderMembershipArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_folder_id");
            zw1.m10443(StoneSerializers.string(), relinquishFolderMembershipArg.sharedFolderId, w51Var, "leave_a_copy").serialize((StoneSerializer) Boolean.valueOf(relinquishFolderMembershipArg.leaveACopy), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RelinquishFolderMembershipArg(String str) {
        this(str, false);
    }

    public RelinquishFolderMembershipArg(String str, boolean z) {
        if (str == null) {
            jk.m6316("Required value for 'sharedFolderId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            jk.m6316("String 'sharedFolderId' does not match pattern");
            throw null;
        }
        this.sharedFolderId = str;
        this.leaveACopy = z;
    }

    public boolean equals(Object obj) {
        RelinquishFolderMembershipArg relinquishFolderMembershipArg;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.sharedFolderId) == (str2 = (relinquishFolderMembershipArg = (RelinquishFolderMembershipArg) obj).sharedFolderId) || str.equals(str2)) && this.leaveACopy == relinquishFolderMembershipArg.leaveACopy;
        }
        return true;
    }

    public boolean getLeaveACopy() {
        return this.leaveACopy;
    }

    public String getSharedFolderId() {
        return this.sharedFolderId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedFolderId, Boolean.valueOf(this.leaveACopy)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
