package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AddMember;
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
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AddFolderMemberArg {
    protected final String customMessage;
    protected final List<AddMember> members;
    protected final boolean quiet;
    protected final String sharedFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String customMessage;
        protected final List<AddMember> members;
        protected boolean quiet;
        protected final String sharedFolderId;

        public Builder(String str, List<AddMember> list) {
            if (str == null) {
                jk.m6316("Required value for 'sharedFolderId' is null");
                throw null;
            }
            if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                jk.m6316("String 'sharedFolderId' does not match pattern");
                throw null;
            }
            this.sharedFolderId = str;
            if (list == null) {
                jk.m6316("Required value for 'members' is null");
                throw null;
            }
            Iterator<AddMember> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'members' is null");
                    throw null;
                }
            }
            this.members = list;
            this.quiet = false;
            this.customMessage = null;
        }

        public AddFolderMemberArg build() {
            return new AddFolderMemberArg(this.sharedFolderId, this.members, this.quiet, this.customMessage);
        }

        public Builder withCustomMessage(String str) {
            if (str == null || str.length() >= 1) {
                this.customMessage = str;
                return this;
            }
            jk.m6316("String 'customMessage' is shorter than 1");
            return null;
        }

        public Builder withQuiet(Boolean bool) {
            this.quiet = bool != null ? bool.booleanValue() : false;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<AddFolderMemberArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AddFolderMemberArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AddFolderMemberArg addFolderMemberArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                List list = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("members".equals(mo4081)) {
                        list = (List) StoneSerializers.list(AddMember.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("quiet".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("custom_message".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"shared_folder_id\" missing.";
                } else {
                    if (list != null) {
                        addFolderMemberArg = new AddFolderMemberArg(str2, list, bool.booleanValue(), str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(addFolderMemberArg, addFolderMemberArg.toStringMultiline());
                        return addFolderMemberArg;
                    }
                    m5288 = "Required field \"members\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return addFolderMemberArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AddFolderMemberArg addFolderMemberArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_folder_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) addFolderMemberArg.sharedFolderId, w51Var);
            w51Var.mo5803("members");
            vs1.m9739(StoneSerializers.list(AddMember.Serializer.INSTANCE), addFolderMemberArg.members, w51Var, "quiet").serialize((StoneSerializer) Boolean.valueOf(addFolderMemberArg.quiet), w51Var);
            if (addFolderMemberArg.customMessage != null) {
                zw1.m10447("custom_message", w51Var).serialize((StoneSerializer) addFolderMemberArg.customMessage, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AddFolderMemberArg(String str, List<AddMember> list) {
        this(str, list, false, null);
    }

    public AddFolderMemberArg(String str, List<AddMember> list, boolean z, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'sharedFolderId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            jk.m6316("String 'sharedFolderId' does not match pattern");
            throw null;
        }
        this.sharedFolderId = str;
        if (list == null) {
            jk.m6316("Required value for 'members' is null");
            throw null;
        }
        Iterator<AddMember> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'members' is null");
                throw null;
            }
        }
        this.members = list;
        this.quiet = z;
        if (str2 == null || str2.length() >= 1) {
            this.customMessage = str2;
        } else {
            jk.m6316("String 'customMessage' is shorter than 1");
            throw null;
        }
    }

    public static Builder newBuilder(String str, List<AddMember> list) {
        return new Builder(str, list);
    }

    public boolean equals(Object obj) {
        AddFolderMemberArg addFolderMemberArg;
        String str;
        String str2;
        List<AddMember> list;
        List<AddMember> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.sharedFolderId) == (str2 = (addFolderMemberArg = (AddFolderMemberArg) obj).sharedFolderId) || str.equals(str2)) && (((list = this.members) == (list2 = addFolderMemberArg.members) || list.equals(list2)) && this.quiet == addFolderMemberArg.quiet))) {
            String str3 = this.customMessage;
            String str4 = addFolderMemberArg.customMessage;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getCustomMessage() {
        return this.customMessage;
    }

    public List<AddMember> getMembers() {
        return this.members;
    }

    public boolean getQuiet() {
        return this.quiet;
    }

    public String getSharedFolderId() {
        return this.sharedFolderId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedFolderId, this.members, Boolean.valueOf(this.quiet), this.customMessage});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
