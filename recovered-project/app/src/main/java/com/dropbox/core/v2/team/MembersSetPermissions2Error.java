package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum MembersSetPermissions2Error {
    USER_NOT_FOUND,
    LAST_ADMIN,
    USER_NOT_IN_TEAM,
    CANNOT_SET_PERMISSIONS,
    ROLE_NOT_FOUND,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersSetPermissions2Error$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersSetPermissions2Error;

        static {
            int[] iArr = new int[MembersSetPermissions2Error.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersSetPermissions2Error = iArr;
            try {
                iArr[MembersSetPermissions2Error.USER_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetPermissions2Error[MembersSetPermissions2Error.LAST_ADMIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetPermissions2Error[MembersSetPermissions2Error.USER_NOT_IN_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetPermissions2Error[MembersSetPermissions2Error.CANNOT_SET_PERMISSIONS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetPermissions2Error[MembersSetPermissions2Error.ROLE_NOT_FOUND.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersSetPermissions2Error> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersSetPermissions2Error deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                hb1.m5791("Required field missing: .tag", f61Var);
                return null;
            }
            MembersSetPermissions2Error membersSetPermissions2Error = "user_not_found".equals(readTag) ? MembersSetPermissions2Error.USER_NOT_FOUND : "last_admin".equals(readTag) ? MembersSetPermissions2Error.LAST_ADMIN : "user_not_in_team".equals(readTag) ? MembersSetPermissions2Error.USER_NOT_IN_TEAM : "cannot_set_permissions".equals(readTag) ? MembersSetPermissions2Error.CANNOT_SET_PERMISSIONS : "role_not_found".equals(readTag) ? MembersSetPermissions2Error.ROLE_NOT_FOUND : MembersSetPermissions2Error.OTHER;
            if (z) {
                return membersSetPermissions2Error;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return membersSetPermissions2Error;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersSetPermissions2Error membersSetPermissions2Error, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersSetPermissions2Error[membersSetPermissions2Error.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "other" : "role_not_found" : "cannot_set_permissions" : "user_not_in_team" : "last_admin" : "user_not_found");
        }
    }
}
