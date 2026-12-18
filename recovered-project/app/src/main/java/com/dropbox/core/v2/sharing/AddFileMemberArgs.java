package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.MemberSelector;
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
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AddFileMemberArgs {
    protected final AccessLevel accessLevel;
    protected final boolean addMessageAsComment;
    protected final String customMessage;
    protected final String file;
    protected final List<MemberSelector> members;
    protected final boolean quiet;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected AccessLevel accessLevel;
        protected boolean addMessageAsComment;
        protected String customMessage;
        protected final String file;
        protected final List<MemberSelector> members;
        protected boolean quiet;

        public Builder(String str, List<MemberSelector> list) {
            if (str == null) {
                jk.m6316("Required value for 'file' is null");
                throw null;
            }
            if (str.length() < 1) {
                jk.m6316("String 'file' is shorter than 1");
                throw null;
            }
            if (!Pattern.matches("((/|id:).*|nspath:[0-9]+:.*)|ns:[0-9]+(/.*)?", str)) {
                jk.m6316("String 'file' does not match pattern");
                throw null;
            }
            this.file = str;
            if (list == null) {
                jk.m6316("Required value for 'members' is null");
                throw null;
            }
            Iterator<MemberSelector> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'members' is null");
                    throw null;
                }
            }
            this.members = list;
            this.customMessage = null;
            this.quiet = false;
            this.accessLevel = AccessLevel.VIEWER;
            this.addMessageAsComment = false;
        }

        public AddFileMemberArgs build() {
            return new AddFileMemberArgs(this.file, this.members, this.customMessage, this.quiet, this.accessLevel, this.addMessageAsComment);
        }

        public Builder withAccessLevel(AccessLevel accessLevel) {
            if (accessLevel == null) {
                accessLevel = AccessLevel.VIEWER;
            }
            this.accessLevel = accessLevel;
            return this;
        }

        public Builder withAddMessageAsComment(Boolean bool) {
            this.addMessageAsComment = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withCustomMessage(String str) {
            this.customMessage = str;
            return this;
        }

        public Builder withQuiet(Boolean bool) {
            this.quiet = bool != null ? bool.booleanValue() : false;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<AddFileMemberArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AddFileMemberArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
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
                AccessLevel accessLevel = AccessLevel.VIEWER;
                Boolean bool2 = bool;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("file".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("members".equals(mo4081)) {
                        list = (List) StoneSerializers.list(MemberSelector.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("custom_message".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("quiet".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("access_level".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("add_message_as_comment".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"file\" missing.";
                } else {
                    if (list != null) {
                        AddFileMemberArgs addFileMemberArgs = new AddFileMemberArgs(str2, list, str3, bool.booleanValue(), accessLevel, bool2.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(addFileMemberArgs, addFileMemberArgs.toStringMultiline());
                        return addFileMemberArgs;
                    }
                    m5288 = "Required field \"members\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AddFileMemberArgs addFileMemberArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("file");
            StoneSerializers.string().serialize((StoneSerializer<String>) addFileMemberArgs.file, w51Var);
            w51Var.mo5803("members");
            StoneSerializers.list(MemberSelector.Serializer.INSTANCE).serialize((StoneSerializer) addFileMemberArgs.members, w51Var);
            if (addFileMemberArgs.customMessage != null) {
                zw1.m10447("custom_message", w51Var).serialize((StoneSerializer) addFileMemberArgs.customMessage, w51Var);
            }
            w51Var.mo5803("quiet");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(addFileMemberArgs.quiet), w51Var);
            w51Var.mo5803("access_level");
            AccessLevel.Serializer.INSTANCE.serialize(addFileMemberArgs.accessLevel, w51Var);
            w51Var.mo5803("add_message_as_comment");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(addFileMemberArgs.addMessageAsComment), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AddFileMemberArgs(String str, List<MemberSelector> list) {
        this(str, list, null, false, AccessLevel.VIEWER, false);
    }

    public AddFileMemberArgs(String str, List<MemberSelector> list, String str2, boolean z, AccessLevel accessLevel, boolean z2) {
        if (str == null) {
            jk.m6316("Required value for 'file' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'file' is shorter than 1");
            throw null;
        }
        if (!Pattern.matches("((/|id:).*|nspath:[0-9]+:.*)|ns:[0-9]+(/.*)?", str)) {
            jk.m6316("String 'file' does not match pattern");
            throw null;
        }
        this.file = str;
        if (list == null) {
            jk.m6316("Required value for 'members' is null");
            throw null;
        }
        Iterator<MemberSelector> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'members' is null");
                throw null;
            }
        }
        this.members = list;
        this.customMessage = str2;
        this.quiet = z;
        if (accessLevel == null) {
            jk.m6316("Required value for 'accessLevel' is null");
            throw null;
        }
        this.accessLevel = accessLevel;
        this.addMessageAsComment = z2;
    }

    public static Builder newBuilder(String str, List<MemberSelector> list) {
        return new Builder(str, list);
    }

    public boolean equals(Object obj) {
        AddFileMemberArgs addFileMemberArgs;
        String str;
        String str2;
        List<MemberSelector> list;
        List<MemberSelector> list2;
        String str3;
        String str4;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.file) == (str2 = (addFileMemberArgs = (AddFileMemberArgs) obj).file) || str.equals(str2)) && (((list = this.members) == (list2 = addFileMemberArgs.members) || list.equals(list2)) && (((str3 = this.customMessage) == (str4 = addFileMemberArgs.customMessage) || (str3 != null && str3.equals(str4))) && this.quiet == addFileMemberArgs.quiet && (((accessLevel = this.accessLevel) == (accessLevel2 = addFileMemberArgs.accessLevel) || accessLevel.equals(accessLevel2)) && this.addMessageAsComment == addFileMemberArgs.addMessageAsComment)));
        }
        return true;
    }

    public AccessLevel getAccessLevel() {
        return this.accessLevel;
    }

    public boolean getAddMessageAsComment() {
        return this.addMessageAsComment;
    }

    public String getCustomMessage() {
        return this.customMessage;
    }

    public String getFile() {
        return this.file;
    }

    public List<MemberSelector> getMembers() {
        return this.members;
    }

    public boolean getQuiet() {
        return this.quiet;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.file, this.members, this.customMessage, Boolean.valueOf(this.quiet), this.accessLevel, Boolean.valueOf(this.addMessageAsComment)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
