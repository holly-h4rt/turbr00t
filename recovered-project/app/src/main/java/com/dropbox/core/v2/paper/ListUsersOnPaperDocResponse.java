package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.Cursor;
import com.dropbox.core.v2.paper.InviteeInfoWithPermissionLevel;
import com.dropbox.core.v2.paper.UserInfoWithPermissionLevel;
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
public class ListUsersOnPaperDocResponse {
    protected final Cursor cursor;
    protected final UserInfo docOwner;
    protected final boolean hasMore;
    protected final List<InviteeInfoWithPermissionLevel> invitees;
    protected final List<UserInfoWithPermissionLevel> users;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListUsersOnPaperDocResponse> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListUsersOnPaperDocResponse deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                List list = null;
                List list2 = null;
                UserInfo userInfo = null;
                Cursor cursor = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("invitees".equals(mo4081)) {
                        list = (List) StoneSerializers.list(InviteeInfoWithPermissionLevel.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("users".equals(mo4081)) {
                        list2 = (List) StoneSerializers.list(UserInfoWithPermissionLevel.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("doc_owner".equals(mo4081)) {
                        userInfo = UserInfo.Serializer.INSTANCE.deserialize(f61Var);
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
                } else if (userInfo == null) {
                    m5288 = "Required field \"doc_owner\" missing.";
                } else if (cursor == null) {
                    m5288 = "Required field \"cursor\" missing.";
                } else {
                    if (bool != null) {
                        ListUsersOnPaperDocResponse listUsersOnPaperDocResponse = new ListUsersOnPaperDocResponse(list, list2, userInfo, cursor, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(listUsersOnPaperDocResponse, listUsersOnPaperDocResponse.toStringMultiline());
                        return listUsersOnPaperDocResponse;
                    }
                    m5288 = "Required field \"has_more\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListUsersOnPaperDocResponse listUsersOnPaperDocResponse, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("invitees");
            StoneSerializers.list(InviteeInfoWithPermissionLevel.Serializer.INSTANCE).serialize((StoneSerializer) listUsersOnPaperDocResponse.invitees, w51Var);
            w51Var.mo5803("users");
            StoneSerializers.list(UserInfoWithPermissionLevel.Serializer.INSTANCE).serialize((StoneSerializer) listUsersOnPaperDocResponse.users, w51Var);
            w51Var.mo5803("doc_owner");
            UserInfo.Serializer.INSTANCE.serialize((UserInfo.Serializer) listUsersOnPaperDocResponse.docOwner, w51Var);
            w51Var.mo5803("cursor");
            Cursor.Serializer.INSTANCE.serialize((Cursor.Serializer) listUsersOnPaperDocResponse.cursor, w51Var);
            w51Var.mo5803("has_more");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(listUsersOnPaperDocResponse.hasMore), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListUsersOnPaperDocResponse(List<InviteeInfoWithPermissionLevel> list, List<UserInfoWithPermissionLevel> list2, UserInfo userInfo, Cursor cursor, boolean z) {
        if (list == null) {
            jk.m6316("Required value for 'invitees' is null");
            throw null;
        }
        Iterator<InviteeInfoWithPermissionLevel> it = list.iterator();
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
        Iterator<UserInfoWithPermissionLevel> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'users' is null");
                throw null;
            }
        }
        this.users = list2;
        if (userInfo == null) {
            jk.m6316("Required value for 'docOwner' is null");
            throw null;
        }
        this.docOwner = userInfo;
        if (cursor == null) {
            jk.m6316("Required value for 'cursor' is null");
            throw null;
        }
        this.cursor = cursor;
        this.hasMore = z;
    }

    public boolean equals(Object obj) {
        ListUsersOnPaperDocResponse listUsersOnPaperDocResponse;
        List<InviteeInfoWithPermissionLevel> list;
        List<InviteeInfoWithPermissionLevel> list2;
        List<UserInfoWithPermissionLevel> list3;
        List<UserInfoWithPermissionLevel> list4;
        UserInfo userInfo;
        UserInfo userInfo2;
        Cursor cursor;
        Cursor cursor2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.invitees) == (list2 = (listUsersOnPaperDocResponse = (ListUsersOnPaperDocResponse) obj).invitees) || list.equals(list2)) && (((list3 = this.users) == (list4 = listUsersOnPaperDocResponse.users) || list3.equals(list4)) && (((userInfo = this.docOwner) == (userInfo2 = listUsersOnPaperDocResponse.docOwner) || userInfo.equals(userInfo2)) && (((cursor = this.cursor) == (cursor2 = listUsersOnPaperDocResponse.cursor) || cursor.equals(cursor2)) && this.hasMore == listUsersOnPaperDocResponse.hasMore)));
        }
        return true;
    }

    public Cursor getCursor() {
        return this.cursor;
    }

    public UserInfo getDocOwner() {
        return this.docOwner;
    }

    public boolean getHasMore() {
        return this.hasMore;
    }

    public List<InviteeInfoWithPermissionLevel> getInvitees() {
        return this.invitees;
    }

    public List<UserInfoWithPermissionLevel> getUsers() {
        return this.users;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.invitees, this.users, this.docOwner, this.cursor, Boolean.valueOf(this.hasMore)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
