package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.MemberSelector;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RemoveFolderMemberArg {
    protected final boolean leaveACopy;
    protected final MemberSelector member;
    protected final String sharedFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RemoveFolderMemberArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RemoveFolderMemberArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RemoveFolderMemberArg removeFolderMemberArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                MemberSelector memberSelector = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("member".equals(mo4081)) {
                        memberSelector = MemberSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("leave_a_copy".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"shared_folder_id\" missing.";
                } else if (memberSelector == null) {
                    m5288 = "Required field \"member\" missing.";
                } else {
                    if (bool != null) {
                        removeFolderMemberArg = new RemoveFolderMemberArg(str2, memberSelector, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(removeFolderMemberArg, removeFolderMemberArg.toStringMultiline());
                        return removeFolderMemberArg;
                    }
                    m5288 = "Required field \"leave_a_copy\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return removeFolderMemberArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RemoveFolderMemberArg removeFolderMemberArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_folder_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) removeFolderMemberArg.sharedFolderId, w51Var);
            w51Var.mo5803("member");
            MemberSelector.Serializer.INSTANCE.serialize(removeFolderMemberArg.member, w51Var);
            w51Var.mo5803("leave_a_copy");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(removeFolderMemberArg.leaveACopy), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RemoveFolderMemberArg(String str, MemberSelector memberSelector, boolean z) {
        if (str == null) {
            jk.m6316("Required value for 'sharedFolderId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            jk.m6316("String 'sharedFolderId' does not match pattern");
            throw null;
        }
        this.sharedFolderId = str;
        if (memberSelector == null) {
            jk.m6316("Required value for 'member' is null");
            throw null;
        }
        this.member = memberSelector;
        this.leaveACopy = z;
    }

    public boolean equals(Object obj) {
        RemoveFolderMemberArg removeFolderMemberArg;
        String str;
        String str2;
        MemberSelector memberSelector;
        MemberSelector memberSelector2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.sharedFolderId) == (str2 = (removeFolderMemberArg = (RemoveFolderMemberArg) obj).sharedFolderId) || str.equals(str2)) && (((memberSelector = this.member) == (memberSelector2 = removeFolderMemberArg.member) || memberSelector.equals(memberSelector2)) && this.leaveACopy == removeFolderMemberArg.leaveACopy);
        }
        return true;
    }

    public boolean getLeaveACopy() {
        return this.leaveACopy;
    }

    public MemberSelector getMember() {
        return this.member;
    }

    public String getSharedFolderId() {
        return this.sharedFolderId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedFolderId, this.member, Boolean.valueOf(this.leaveACopy)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
