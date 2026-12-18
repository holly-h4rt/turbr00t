package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.JoinTeamDetails;
import com.dropbox.core.v2.teamlog.MemberRemoveActionType;
import com.dropbox.core.v2.teamlog.TeamInviteDetails;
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
public final class ActionDetails {
    public static final ActionDetails OTHER = new ActionDetails().withTag(Tag.OTHER);
    private Tag _tag;
    private MemberRemoveActionType removeActionValue;
    private TeamInviteDetails teamInviteDetailsValue;
    private JoinTeamDetails teamJoinDetailsValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.ActionDetails$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$ActionDetails$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$ActionDetails$Tag = iArr;
            try {
                iArr[Tag.REMOVE_ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ActionDetails$Tag[Tag.TEAM_INVITE_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ActionDetails$Tag[Tag.TEAM_JOIN_DETAILS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ActionDetails$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<ActionDetails> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ActionDetails deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            ActionDetails teamInviteDetails;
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
            if ("remove_action".equals(readTag)) {
                StoneSerializer.expectField("remove_action", f61Var);
                teamInviteDetails = ActionDetails.removeAction(MemberRemoveActionType.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                teamInviteDetails = "team_invite_details".equals(readTag) ? ActionDetails.teamInviteDetails(TeamInviteDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : "team_join_details".equals(readTag) ? ActionDetails.teamJoinDetails(JoinTeamDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : ActionDetails.OTHER;
            }
            if (z) {
                return teamInviteDetails;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return teamInviteDetails;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ActionDetails actionDetails, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$ActionDetails$Tag[actionDetails.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("remove_action", w51Var);
                w51Var.mo5803("remove_action");
                MemberRemoveActionType.Serializer.INSTANCE.serialize(actionDetails.removeActionValue, w51Var);
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("team_invite_details", w51Var);
                TeamInviteDetails.Serializer.INSTANCE.serialize(actionDetails.teamInviteDetailsValue, w51Var, true);
            } else if (i2 != 3) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("team_join_details", w51Var);
                JoinTeamDetails.Serializer.INSTANCE.serialize(actionDetails.teamJoinDetailsValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        REMOVE_ACTION,
        TEAM_INVITE_DETAILS,
        TEAM_JOIN_DETAILS,
        OTHER
    }

    private ActionDetails() {
    }

    public static ActionDetails removeAction(MemberRemoveActionType memberRemoveActionType) {
        if (memberRemoveActionType != null) {
            return new ActionDetails().withTagAndRemoveAction(Tag.REMOVE_ACTION, memberRemoveActionType);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ActionDetails teamInviteDetails(TeamInviteDetails teamInviteDetails) {
        if (teamInviteDetails != null) {
            return new ActionDetails().withTagAndTeamInviteDetails(Tag.TEAM_INVITE_DETAILS, teamInviteDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ActionDetails teamJoinDetails(JoinTeamDetails joinTeamDetails) {
        if (joinTeamDetails != null) {
            return new ActionDetails().withTagAndTeamJoinDetails(Tag.TEAM_JOIN_DETAILS, joinTeamDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ActionDetails withTag(Tag tag) {
        ActionDetails actionDetails = new ActionDetails();
        actionDetails._tag = tag;
        return actionDetails;
    }

    private ActionDetails withTagAndRemoveAction(Tag tag, MemberRemoveActionType memberRemoveActionType) {
        ActionDetails actionDetails = new ActionDetails();
        actionDetails._tag = tag;
        actionDetails.removeActionValue = memberRemoveActionType;
        return actionDetails;
    }

    private ActionDetails withTagAndTeamInviteDetails(Tag tag, TeamInviteDetails teamInviteDetails) {
        ActionDetails actionDetails = new ActionDetails();
        actionDetails._tag = tag;
        actionDetails.teamInviteDetailsValue = teamInviteDetails;
        return actionDetails;
    }

    private ActionDetails withTagAndTeamJoinDetails(Tag tag, JoinTeamDetails joinTeamDetails) {
        ActionDetails actionDetails = new ActionDetails();
        actionDetails._tag = tag;
        actionDetails.teamJoinDetailsValue = joinTeamDetails;
        return actionDetails;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ActionDetails)) {
            ActionDetails actionDetails = (ActionDetails) obj;
            Tag tag = this._tag;
            if (tag == actionDetails._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$ActionDetails$Tag[tag.ordinal()];
                if (i2 == 1) {
                    MemberRemoveActionType memberRemoveActionType = this.removeActionValue;
                    MemberRemoveActionType memberRemoveActionType2 = actionDetails.removeActionValue;
                    if (memberRemoveActionType == memberRemoveActionType2 || memberRemoveActionType.equals(memberRemoveActionType2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    TeamInviteDetails teamInviteDetails = this.teamInviteDetailsValue;
                    TeamInviteDetails teamInviteDetails2 = actionDetails.teamInviteDetailsValue;
                    if (teamInviteDetails == teamInviteDetails2 || teamInviteDetails.equals(teamInviteDetails2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    JoinTeamDetails joinTeamDetails = this.teamJoinDetailsValue;
                    JoinTeamDetails joinTeamDetails2 = actionDetails.teamJoinDetailsValue;
                    if (joinTeamDetails == joinTeamDetails2 || joinTeamDetails.equals(joinTeamDetails2)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public MemberRemoveActionType getRemoveActionValue() {
        Tag tag = this._tag;
        if (tag == Tag.REMOVE_ACTION) {
            return this.removeActionValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.REMOVE_ACTION, but was Tag.");
        return null;
    }

    public TeamInviteDetails getTeamInviteDetailsValue() {
        Tag tag = this._tag;
        if (tag == Tag.TEAM_INVITE_DETAILS) {
            return this.teamInviteDetailsValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TEAM_INVITE_DETAILS, but was Tag.");
        return null;
    }

    public JoinTeamDetails getTeamJoinDetailsValue() {
        Tag tag = this._tag;
        if (tag == Tag.TEAM_JOIN_DETAILS) {
            return this.teamJoinDetailsValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TEAM_JOIN_DETAILS, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.removeActionValue, this.teamInviteDetailsValue, this.teamJoinDetailsValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isRemoveAction() {
        return this._tag == Tag.REMOVE_ACTION;
    }

    public boolean isTeamInviteDetails() {
        return this._tag == Tag.TEAM_INVITE_DETAILS;
    }

    public boolean isTeamJoinDetails() {
        return this._tag == Tag.TEAM_JOIN_DETAILS;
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
