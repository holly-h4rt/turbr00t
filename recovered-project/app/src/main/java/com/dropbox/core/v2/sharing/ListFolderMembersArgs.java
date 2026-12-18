package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.ListFolderMembersCursorArg;
import com.dropbox.core.v2.sharing.MemberAction;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFolderMembersArgs extends ListFolderMembersCursorArg {
    protected final String sharedFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends ListFolderMembersCursorArg.Builder {
        protected final String sharedFolderId;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'sharedFolderId' is null");
                throw null;
            }
            if (Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                this.sharedFolderId = str;
            } else {
                jk.m6316("String 'sharedFolderId' does not match pattern");
                throw null;
            }
        }

        @Override // com.dropbox.core.v2.sharing.ListFolderMembersCursorArg.Builder
        public ListFolderMembersArgs build() {
            return new ListFolderMembersArgs(this.sharedFolderId, this.actions, this.limit);
        }

        @Override // com.dropbox.core.v2.sharing.ListFolderMembersCursorArg.Builder
        public Builder withActions(List<MemberAction> list) {
            super.withActions(list);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.ListFolderMembersCursorArg.Builder
        public /* bridge */ /* synthetic */ ListFolderMembersCursorArg.Builder withActions(List list) {
            return withActions((List<MemberAction>) list);
        }

        @Override // com.dropbox.core.v2.sharing.ListFolderMembersCursorArg.Builder
        public Builder withLimit(Long l) {
            super.withLimit(l);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListFolderMembersArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListFolderMembersArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListFolderMembersArgs listFolderMembersArgs = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = 1000L;
                String str2 = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("actions".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(MemberAction.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("limit".equals(mo4081)) {
                        l = StoneSerializers.uInt32().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    listFolderMembersArgs = new ListFolderMembersArgs(str2, list, l.longValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(listFolderMembersArgs, listFolderMembersArgs.toStringMultiline());
                    return listFolderMembersArgs;
                }
                m5288 = "Required field \"shared_folder_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listFolderMembersArgs;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListFolderMembersArgs listFolderMembersArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_folder_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) listFolderMembersArgs.sharedFolderId, w51Var);
            if (listFolderMembersArgs.actions != null) {
                w51Var.mo5803("actions");
                StoneSerializers.nullable(StoneSerializers.list(MemberAction.Serializer.INSTANCE)).serialize((StoneSerializer) listFolderMembersArgs.actions, w51Var);
            }
            w51Var.mo5803("limit");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(listFolderMembersArgs.limit), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListFolderMembersArgs(String str) {
        this(str, null, 1000L);
    }

    public ListFolderMembersArgs(String str, List<MemberAction> list, long j) {
        super(list, j);
        if (str == null) {
            jk.m6316("Required value for 'sharedFolderId' is null");
            throw null;
        }
        if (Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            this.sharedFolderId = str;
        } else {
            jk.m6316("String 'sharedFolderId' does not match pattern");
            throw null;
        }
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.dropbox.core.v2.sharing.ListFolderMembersCursorArg
    public boolean equals(Object obj) {
        ListFolderMembersArgs listFolderMembersArgs;
        String str;
        String str2;
        List<MemberAction> list;
        List<MemberAction> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.sharedFolderId) == (str2 = (listFolderMembersArgs = (ListFolderMembersArgs) obj).sharedFolderId) || str.equals(str2)) && (((list = this.actions) == (list2 = listFolderMembersArgs.actions) || (list != null && list.equals(list2))) && this.limit == listFolderMembersArgs.limit);
        }
        return true;
    }

    @Override // com.dropbox.core.v2.sharing.ListFolderMembersCursorArg
    public List<MemberAction> getActions() {
        return this.actions;
    }

    @Override // com.dropbox.core.v2.sharing.ListFolderMembersCursorArg
    public long getLimit() {
        return this.limit;
    }

    public String getSharedFolderId() {
        return this.sharedFolderId;
    }

    @Override // com.dropbox.core.v2.sharing.ListFolderMembersCursorArg
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.sharedFolderId});
    }

    @Override // com.dropbox.core.v2.sharing.ListFolderMembersCursorArg
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.sharing.ListFolderMembersCursorArg
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
