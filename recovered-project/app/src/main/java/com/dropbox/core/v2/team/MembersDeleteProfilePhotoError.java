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
public enum MembersDeleteProfilePhotoError {
    USER_NOT_FOUND,
    USER_NOT_IN_TEAM,
    SET_PROFILE_DISALLOWED,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersDeleteProfilePhotoError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersDeleteProfilePhotoError;

        static {
            int[] iArr = new int[MembersDeleteProfilePhotoError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersDeleteProfilePhotoError = iArr;
            try {
                iArr[MembersDeleteProfilePhotoError.USER_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersDeleteProfilePhotoError[MembersDeleteProfilePhotoError.USER_NOT_IN_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersDeleteProfilePhotoError[MembersDeleteProfilePhotoError.SET_PROFILE_DISALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersDeleteProfilePhotoError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersDeleteProfilePhotoError deserialize(f61 f61Var) {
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
            MembersDeleteProfilePhotoError membersDeleteProfilePhotoError = "user_not_found".equals(readTag) ? MembersDeleteProfilePhotoError.USER_NOT_FOUND : "user_not_in_team".equals(readTag) ? MembersDeleteProfilePhotoError.USER_NOT_IN_TEAM : "set_profile_disallowed".equals(readTag) ? MembersDeleteProfilePhotoError.SET_PROFILE_DISALLOWED : MembersDeleteProfilePhotoError.OTHER;
            if (z) {
                return membersDeleteProfilePhotoError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return membersDeleteProfilePhotoError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersDeleteProfilePhotoError membersDeleteProfilePhotoError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersDeleteProfilePhotoError[membersDeleteProfilePhotoError.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? "other" : "set_profile_disallowed" : "user_not_in_team" : "user_not_found");
        }
    }
}
