package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.NonTeamMemberLogInfo;
import com.dropbox.core.v2.teamlog.TeamLogInfo;
import com.dropbox.core.v2.teamlog.TeamMemberLogInfo;
import com.dropbox.core.v2.teamlog.TrustedNonTeamMemberLogInfo;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class ContextLogInfo {
    private Tag _tag;
    private NonTeamMemberLogInfo nonTeamMemberValue;
    private TeamLogInfo organizationTeamValue;
    private TeamMemberLogInfo teamMemberValue;
    private TrustedNonTeamMemberLogInfo trustedNonTeamMemberValue;
    public static final ContextLogInfo ANONYMOUS = new ContextLogInfo().withTag(Tag.ANONYMOUS);
    public static final ContextLogInfo TEAM = new ContextLogInfo().withTag(Tag.TEAM);
    public static final ContextLogInfo OTHER = new ContextLogInfo().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.ContextLogInfo$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$ContextLogInfo$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$ContextLogInfo$Tag = iArr;
            try {
                iArr[Tag.ANONYMOUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ContextLogInfo$Tag[Tag.NON_TEAM_MEMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ContextLogInfo$Tag[Tag.ORGANIZATION_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ContextLogInfo$Tag[Tag.TEAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ContextLogInfo$Tag[Tag.TEAM_MEMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ContextLogInfo$Tag[Tag.TRUSTED_NON_TEAM_MEMBER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ContextLogInfo$Tag[Tag.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<ContextLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ContextLogInfo deserialize(f61 f61Var) {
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
            ContextLogInfo nonTeamMember = "anonymous".equals(readTag) ? ContextLogInfo.ANONYMOUS : "non_team_member".equals(readTag) ? ContextLogInfo.nonTeamMember(NonTeamMemberLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "organization_team".equals(readTag) ? ContextLogInfo.organizationTeam(TeamLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "team".equals(readTag) ? ContextLogInfo.TEAM : "team_member".equals(readTag) ? ContextLogInfo.teamMember(TeamMemberLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "trusted_non_team_member".equals(readTag) ? ContextLogInfo.trustedNonTeamMember(TrustedNonTeamMemberLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : ContextLogInfo.OTHER;
            if (z) {
                return nonTeamMember;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return nonTeamMember;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ContextLogInfo contextLogInfo, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$ContextLogInfo$Tag[contextLogInfo.tag().ordinal()]) {
                case 1:
                    str = "anonymous";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("non_team_member", w51Var);
                    NonTeamMemberLogInfo.Serializer.INSTANCE.serialize(contextLogInfo.nonTeamMemberValue, w51Var, true);
                    break;
                case 3:
                    w51Var.mo5816();
                    writeTag("organization_team", w51Var);
                    TeamLogInfo.Serializer.INSTANCE.serialize(contextLogInfo.organizationTeamValue, w51Var, true);
                    break;
                case 4:
                    str = "team";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    w51Var.mo5816();
                    writeTag("team_member", w51Var);
                    TeamMemberLogInfo.Serializer.INSTANCE.serialize(contextLogInfo.teamMemberValue, w51Var, true);
                    break;
                case 6:
                    w51Var.mo5816();
                    writeTag("trusted_non_team_member", w51Var);
                    TrustedNonTeamMemberLogInfo.Serializer.INSTANCE.serialize(contextLogInfo.trustedNonTeamMemberValue, w51Var, true);
                    break;
                default:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        ANONYMOUS,
        NON_TEAM_MEMBER,
        ORGANIZATION_TEAM,
        TEAM,
        TEAM_MEMBER,
        TRUSTED_NON_TEAM_MEMBER,
        OTHER
    }

    private ContextLogInfo() {
    }

    public static ContextLogInfo nonTeamMember(NonTeamMemberLogInfo nonTeamMemberLogInfo) {
        if (nonTeamMemberLogInfo != null) {
            return new ContextLogInfo().withTagAndNonTeamMember(Tag.NON_TEAM_MEMBER, nonTeamMemberLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ContextLogInfo organizationTeam(TeamLogInfo teamLogInfo) {
        if (teamLogInfo != null) {
            return new ContextLogInfo().withTagAndOrganizationTeam(Tag.ORGANIZATION_TEAM, teamLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ContextLogInfo teamMember(TeamMemberLogInfo teamMemberLogInfo) {
        if (teamMemberLogInfo != null) {
            return new ContextLogInfo().withTagAndTeamMember(Tag.TEAM_MEMBER, teamMemberLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ContextLogInfo trustedNonTeamMember(TrustedNonTeamMemberLogInfo trustedNonTeamMemberLogInfo) {
        if (trustedNonTeamMemberLogInfo != null) {
            return new ContextLogInfo().withTagAndTrustedNonTeamMember(Tag.TRUSTED_NON_TEAM_MEMBER, trustedNonTeamMemberLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ContextLogInfo withTag(Tag tag) {
        ContextLogInfo contextLogInfo = new ContextLogInfo();
        contextLogInfo._tag = tag;
        return contextLogInfo;
    }

    private ContextLogInfo withTagAndNonTeamMember(Tag tag, NonTeamMemberLogInfo nonTeamMemberLogInfo) {
        ContextLogInfo contextLogInfo = new ContextLogInfo();
        contextLogInfo._tag = tag;
        contextLogInfo.nonTeamMemberValue = nonTeamMemberLogInfo;
        return contextLogInfo;
    }

    private ContextLogInfo withTagAndOrganizationTeam(Tag tag, TeamLogInfo teamLogInfo) {
        ContextLogInfo contextLogInfo = new ContextLogInfo();
        contextLogInfo._tag = tag;
        contextLogInfo.organizationTeamValue = teamLogInfo;
        return contextLogInfo;
    }

    private ContextLogInfo withTagAndTeamMember(Tag tag, TeamMemberLogInfo teamMemberLogInfo) {
        ContextLogInfo contextLogInfo = new ContextLogInfo();
        contextLogInfo._tag = tag;
        contextLogInfo.teamMemberValue = teamMemberLogInfo;
        return contextLogInfo;
    }

    private ContextLogInfo withTagAndTrustedNonTeamMember(Tag tag, TrustedNonTeamMemberLogInfo trustedNonTeamMemberLogInfo) {
        ContextLogInfo contextLogInfo = new ContextLogInfo();
        contextLogInfo._tag = tag;
        contextLogInfo.trustedNonTeamMemberValue = trustedNonTeamMemberLogInfo;
        return contextLogInfo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ContextLogInfo)) {
            ContextLogInfo contextLogInfo = (ContextLogInfo) obj;
            Tag tag = this._tag;
            if (tag == contextLogInfo._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$ContextLogInfo$Tag[tag.ordinal()]) {
                    case 1:
                    case 4:
                    case 7:
                        return true;
                    case 2:
                        NonTeamMemberLogInfo nonTeamMemberLogInfo = this.nonTeamMemberValue;
                        NonTeamMemberLogInfo nonTeamMemberLogInfo2 = contextLogInfo.nonTeamMemberValue;
                        if (nonTeamMemberLogInfo == nonTeamMemberLogInfo2 || nonTeamMemberLogInfo.equals(nonTeamMemberLogInfo2)) {
                            return true;
                        }
                        break;
                    case 3:
                        TeamLogInfo teamLogInfo = this.organizationTeamValue;
                        TeamLogInfo teamLogInfo2 = contextLogInfo.organizationTeamValue;
                        if (teamLogInfo == teamLogInfo2 || teamLogInfo.equals(teamLogInfo2)) {
                            return true;
                        }
                        break;
                    case 5:
                        TeamMemberLogInfo teamMemberLogInfo = this.teamMemberValue;
                        TeamMemberLogInfo teamMemberLogInfo2 = contextLogInfo.teamMemberValue;
                        if (teamMemberLogInfo == teamMemberLogInfo2 || teamMemberLogInfo.equals(teamMemberLogInfo2)) {
                            return true;
                        }
                        break;
                    case 6:
                        TrustedNonTeamMemberLogInfo trustedNonTeamMemberLogInfo = this.trustedNonTeamMemberValue;
                        TrustedNonTeamMemberLogInfo trustedNonTeamMemberLogInfo2 = contextLogInfo.trustedNonTeamMemberValue;
                        if (trustedNonTeamMemberLogInfo == trustedNonTeamMemberLogInfo2 || trustedNonTeamMemberLogInfo.equals(trustedNonTeamMemberLogInfo2)) {
                            return true;
                        }
                        break;
                }
            }
        }
        return false;
    }

    public NonTeamMemberLogInfo getNonTeamMemberValue() {
        Tag tag = this._tag;
        if (tag == Tag.NON_TEAM_MEMBER) {
            return this.nonTeamMemberValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.NON_TEAM_MEMBER, but was Tag.");
        return null;
    }

    public TeamLogInfo getOrganizationTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.ORGANIZATION_TEAM) {
            return this.organizationTeamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ORGANIZATION_TEAM, but was Tag.");
        return null;
    }

    public TeamMemberLogInfo getTeamMemberValue() {
        Tag tag = this._tag;
        if (tag == Tag.TEAM_MEMBER) {
            return this.teamMemberValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TEAM_MEMBER, but was Tag.");
        return null;
    }

    public TrustedNonTeamMemberLogInfo getTrustedNonTeamMemberValue() {
        Tag tag = this._tag;
        if (tag == Tag.TRUSTED_NON_TEAM_MEMBER) {
            return this.trustedNonTeamMemberValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TRUSTED_NON_TEAM_MEMBER, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.nonTeamMemberValue, this.organizationTeamValue, this.teamMemberValue, this.trustedNonTeamMemberValue});
    }

    public boolean isAnonymous() {
        return this._tag == Tag.ANONYMOUS;
    }

    public boolean isNonTeamMember() {
        return this._tag == Tag.NON_TEAM_MEMBER;
    }

    public boolean isOrganizationTeam() {
        return this._tag == Tag.ORGANIZATION_TEAM;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isTeam() {
        return this._tag == Tag.TEAM;
    }

    public boolean isTeamMember() {
        return this._tag == Tag.TEAM_MEMBER;
    }

    public boolean isTrustedNonTeamMember() {
        return this._tag == Tag.TRUSTED_NON_TEAM_MEMBER;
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
