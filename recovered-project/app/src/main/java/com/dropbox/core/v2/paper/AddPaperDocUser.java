package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.AddMember;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AddPaperDocUser extends RefPaperDoc {
    protected final String customMessage;
    protected final List<AddMember> members;
    protected final boolean quiet;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String customMessage;
        protected final String docId;
        protected final List<AddMember> members;
        protected boolean quiet;

        public Builder(String str, List<AddMember> list) {
            if (str == null) {
                jk.m6316("Required value for 'docId' is null");
                throw null;
            }
            this.docId = str;
            if (list == null) {
                jk.m6316("Required value for 'members' is null");
                throw null;
            }
            if (list.size() > 20) {
                jk.m6316("List 'members' has more than 20 items");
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
            this.customMessage = null;
            this.quiet = false;
        }

        public AddPaperDocUser build() {
            return new AddPaperDocUser(this.docId, this.members, this.customMessage, this.quiet);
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
    public static class Serializer extends StructSerializer<AddPaperDocUser> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AddPaperDocUser deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AddPaperDocUser addPaperDocUser = null;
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
                    if ("doc_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("members".equals(mo4081)) {
                        list = (List) StoneSerializers.list(AddMember.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("custom_message".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("quiet".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"doc_id\" missing.";
                } else {
                    if (list != null) {
                        addPaperDocUser = new AddPaperDocUser(str2, list, str3, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(addPaperDocUser, addPaperDocUser.toStringMultiline());
                        return addPaperDocUser;
                    }
                    m5288 = "Required field \"members\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return addPaperDocUser;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AddPaperDocUser addPaperDocUser, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("doc_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) addPaperDocUser.docId, w51Var);
            w51Var.mo5803("members");
            StoneSerializers.list(AddMember.Serializer.INSTANCE).serialize((StoneSerializer) addPaperDocUser.members, w51Var);
            if (addPaperDocUser.customMessage != null) {
                zw1.m10447("custom_message", w51Var).serialize((StoneSerializer) addPaperDocUser.customMessage, w51Var);
            }
            w51Var.mo5803("quiet");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(addPaperDocUser.quiet), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AddPaperDocUser(String str, List<AddMember> list) {
        this(str, list, null, false);
    }

    public AddPaperDocUser(String str, List<AddMember> list, String str2, boolean z) {
        super(str);
        if (list == null) {
            jk.m6316("Required value for 'members' is null");
            throw null;
        }
        if (list.size() > 20) {
            jk.m6316("List 'members' has more than 20 items");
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
        this.customMessage = str2;
        this.quiet = z;
    }

    public static Builder newBuilder(String str, List<AddMember> list) {
        return new Builder(str, list);
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public boolean equals(Object obj) {
        AddPaperDocUser addPaperDocUser;
        String str;
        String str2;
        List<AddMember> list;
        List<AddMember> list2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.docId) == (str2 = (addPaperDocUser = (AddPaperDocUser) obj).docId) || str.equals(str2)) && (((list = this.members) == (list2 = addPaperDocUser.members) || list.equals(list2)) && (((str3 = this.customMessage) == (str4 = addPaperDocUser.customMessage) || (str3 != null && str3.equals(str4))) && this.quiet == addPaperDocUser.quiet));
        }
        return true;
    }

    public String getCustomMessage() {
        return this.customMessage;
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String getDocId() {
        return this.docId;
    }

    public List<AddMember> getMembers() {
        return this.members;
    }

    public boolean getQuiet() {
        return this.quiet;
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.members, this.customMessage, Boolean.valueOf(this.quiet)});
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
