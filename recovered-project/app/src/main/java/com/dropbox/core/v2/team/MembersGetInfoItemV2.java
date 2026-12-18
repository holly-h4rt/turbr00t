package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.TeamMemberInfoV2;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class MembersGetInfoItemV2 {
    public static final MembersGetInfoItemV2 OTHER = new MembersGetInfoItemV2().withTag(Tag.OTHER);
    private Tag _tag;
    private String idNotFoundValue;
    private TeamMemberInfoV2 memberInfoValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersGetInfoItemV2$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersGetInfoItemV2$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersGetInfoItemV2$Tag = iArr;
            try {
                iArr[Tag.ID_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersGetInfoItemV2$Tag[Tag.MEMBER_INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersGetInfoItemV2$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersGetInfoItemV2> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersGetInfoItemV2 deserialize(f61 f61Var) {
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
            MembersGetInfoItemV2 idNotFound = "id_not_found".equals(readTag) ? MembersGetInfoItemV2.idNotFound((String) f30.m5273("id_not_found", f61Var, f61Var)) : "member_info".equals(readTag) ? MembersGetInfoItemV2.memberInfo(TeamMemberInfoV2.Serializer.INSTANCE.deserialize(f61Var, true)) : MembersGetInfoItemV2.OTHER;
            if (z) {
                return idNotFound;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return idNotFound;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersGetInfoItemV2 membersGetInfoItemV2, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersGetInfoItemV2$Tag[membersGetInfoItemV2.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("id_not_found", w51Var);
                w51Var.mo5803("id_not_found");
                StoneSerializers.string().serialize((StoneSerializer<String>) membersGetInfoItemV2.idNotFoundValue, w51Var);
            } else if (i2 != 2) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("member_info", w51Var);
                TeamMemberInfoV2.Serializer.INSTANCE.serialize(membersGetInfoItemV2.memberInfoValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ID_NOT_FOUND,
        MEMBER_INFO,
        OTHER
    }

    private MembersGetInfoItemV2() {
    }

    public static MembersGetInfoItemV2 idNotFound(String str) {
        if (str != null) {
            return new MembersGetInfoItemV2().withTagAndIdNotFound(Tag.ID_NOT_FOUND, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static MembersGetInfoItemV2 memberInfo(TeamMemberInfoV2 teamMemberInfoV2) {
        if (teamMemberInfoV2 != null) {
            return new MembersGetInfoItemV2().withTagAndMemberInfo(Tag.MEMBER_INFO, teamMemberInfoV2);
        }
        jk.m6316("Value is null");
        return null;
    }

    private MembersGetInfoItemV2 withTag(Tag tag) {
        MembersGetInfoItemV2 membersGetInfoItemV2 = new MembersGetInfoItemV2();
        membersGetInfoItemV2._tag = tag;
        return membersGetInfoItemV2;
    }

    private MembersGetInfoItemV2 withTagAndIdNotFound(Tag tag, String str) {
        MembersGetInfoItemV2 membersGetInfoItemV2 = new MembersGetInfoItemV2();
        membersGetInfoItemV2._tag = tag;
        membersGetInfoItemV2.idNotFoundValue = str;
        return membersGetInfoItemV2;
    }

    private MembersGetInfoItemV2 withTagAndMemberInfo(Tag tag, TeamMemberInfoV2 teamMemberInfoV2) {
        MembersGetInfoItemV2 membersGetInfoItemV2 = new MembersGetInfoItemV2();
        membersGetInfoItemV2._tag = tag;
        membersGetInfoItemV2.memberInfoValue = teamMemberInfoV2;
        return membersGetInfoItemV2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof MembersGetInfoItemV2)) {
            MembersGetInfoItemV2 membersGetInfoItemV2 = (MembersGetInfoItemV2) obj;
            Tag tag = this._tag;
            if (tag == membersGetInfoItemV2._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersGetInfoItemV2$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.idNotFoundValue;
                    String str2 = membersGetInfoItemV2.idNotFoundValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    TeamMemberInfoV2 teamMemberInfoV2 = this.memberInfoValue;
                    TeamMemberInfoV2 teamMemberInfoV22 = membersGetInfoItemV2.memberInfoValue;
                    if (teamMemberInfoV2 == teamMemberInfoV22 || teamMemberInfoV2.equals(teamMemberInfoV22)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getIdNotFoundValue() {
        Tag tag = this._tag;
        if (tag == Tag.ID_NOT_FOUND) {
            return this.idNotFoundValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ID_NOT_FOUND, but was Tag.");
        return null;
    }

    public TeamMemberInfoV2 getMemberInfoValue() {
        Tag tag = this._tag;
        if (tag == Tag.MEMBER_INFO) {
            return this.memberInfoValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.MEMBER_INFO, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.idNotFoundValue, this.memberInfoValue});
    }

    public boolean isIdNotFound() {
        return this._tag == Tag.ID_NOT_FOUND;
    }

    public boolean isMemberInfo() {
        return this._tag == Tag.MEMBER_INFO;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
