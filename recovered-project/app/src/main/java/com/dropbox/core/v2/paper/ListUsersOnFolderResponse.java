package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.Cursor;
import com.dropbox.core.v2.sharing.InviteeInfo;
import com.dropbox.core.v2.sharing.UserInfo;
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
public class ListUsersOnFolderResponse {
    protected final Cursor cursor;
    protected final boolean hasMore;
    protected final List<InviteeInfo> invitees;
    protected final List<UserInfo> users;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListUsersOnFolderResponse> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListUsersOnFolderResponse deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListUsersOnFolderResponse listUsersOnFolderResponse = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                List list2 = null;
                Cursor cursor = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("invitees".equals(mo4081)) {
                        list = (List) StoneSerializers.list(InviteeInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("users".equals(mo4081)) {
                        list2 = (List) StoneSerializers.list(UserInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        cursor = Cursor.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("has_more".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"invitees\" missing.";
                } else if (list2 == null) {
                    m5288 = "Required field \"users\" missing.";
                } else if (cursor == null) {
                    m5288 = "Required field \"cursor\" missing.";
                } else {
                    if (bool != null) {
                        listUsersOnFolderResponse = new ListUsersOnFolderResponse(list, list2, cursor, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(listUsersOnFolderResponse, listUsersOnFolderResponse.toStringMultiline());
                        return listUsersOnFolderResponse;
                    }
                    m5288 = "Required field \"has_more\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listUsersOnFolderResponse;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListUsersOnFolderResponse listUsersOnFolderResponse, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("invitees");
            StoneSerializers.list(InviteeInfo.Serializer.INSTANCE).serialize((StoneSerializer) listUsersOnFolderResponse.invitees, w51Var);
            w51Var.mo5803("users");
            StoneSerializers.list(UserInfo.Serializer.INSTANCE).serialize((StoneSerializer) listUsersOnFolderResponse.users, w51Var);
            w51Var.mo5803("cursor");
            Cursor.Serializer.INSTANCE.serialize((Cursor.Serializer) listUsersOnFolderResponse.cursor, w51Var);
            w51Var.mo5803("has_more");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(listUsersOnFolderResponse.hasMore), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListUsersOnFolderResponse(List<InviteeInfo> list, List<UserInfo> list2, Cursor cursor, boolean z) {
        if (list == null) {
            jk.m6316("Required value for 'invitees' is null");
            throw null;
        }
        Iterator<InviteeInfo> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'invitees' is null");
                throw null;
            }
        }
        this.invitees = list;
        if (list2 == null) {
            jk.m6316("Required value for 'users' is null");
            throw null;
        }
        Iterator<UserInfo> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'users' is null");
                throw null;
            }
        }
        this.users = list2;
        if (cursor == null) {
            jk.m6316("Required value for 'cursor' is null");
            throw null;
        }
        this.cursor = cursor;
        this.hasMore = z;
    }

    public boolean equals(Object obj) {
        ListUsersOnFolderResponse listUsersOnFolderResponse;
        List<InviteeInfo> list;
        List<InviteeInfo> list2;
        List<UserInfo> list3;
        List<UserInfo> list4;
        Cursor cursor;
        Cursor cursor2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.invitees) == (list2 = (listUsersOnFolderResponse = (ListUsersOnFolderResponse) obj).invitees) || list.equals(list2)) && (((list3 = this.users) == (list4 = listUsersOnFolderResponse.users) || list3.equals(list4)) && (((cursor = this.cursor) == (cursor2 = listUsersOnFolderResponse.cursor) || cursor.equals(cursor2)) && this.hasMore == listUsersOnFolderResponse.hasMore));
        }
        return true;
    }

    public Cursor getCursor() {
        return this.cursor;
    }

    public boolean getHasMore() {
        return this.hasMore;
    }

    public List<InviteeInfo> getInvitees() {
        return this.invitees;
    }

    public List<UserInfo> getUsers() {
        return this.users;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.invitees, this.users, this.cursor, Boolean.valueOf(this.hasMore)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
