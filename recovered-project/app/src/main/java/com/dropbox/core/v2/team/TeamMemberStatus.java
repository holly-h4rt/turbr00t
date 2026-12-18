package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.RemovedStatus;
import i.ab2;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class TeamMemberStatus {
    public static final TeamMemberStatus ACTIVE = new TeamMemberStatus().withTag(Tag.ACTIVE);
    public static final TeamMemberStatus INVITED = new TeamMemberStatus().withTag(Tag.INVITED);
    public static final TeamMemberStatus SUSPENDED = new TeamMemberStatus().withTag(Tag.SUSPENDED);
    private Tag _tag;
    private RemovedStatus removedValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.TeamMemberStatus$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$TeamMemberStatus$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$TeamMemberStatus$Tag = iArr;
            try {
                iArr[Tag.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamMemberStatus$Tag[Tag.INVITED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamMemberStatus$Tag[Tag.SUSPENDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamMemberStatus$Tag[Tag.REMOVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TeamMemberStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamMemberStatus deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            TeamMemberStatus removed;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag != null) {
                if ("active".equals(readTag)) {
                    removed = TeamMemberStatus.ACTIVE;
                } else if ("invited".equals(readTag)) {
                    removed = TeamMemberStatus.INVITED;
                } else if ("suspended".equals(readTag)) {
                    removed = TeamMemberStatus.SUSPENDED;
                } else if ("removed".equals(readTag)) {
                    removed = TeamMemberStatus.removed(RemovedStatus.Serializer.INSTANCE.deserialize(f61Var, true));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return removed;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return removed;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamMemberStatus teamMemberStatus, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamMemberStatus$Tag[teamMemberStatus.tag().ordinal()];
            if (i2 == 1) {
                str = "active";
            } else if (i2 == 2) {
                str = "invited";
            } else {
                if (i2 != 3) {
                    if (i2 != 4) {
                        ab2.m3406(teamMemberStatus.tag(), "Unrecognized tag: ");
                        return;
                    }
                    w51Var.mo5816();
                    writeTag("removed", w51Var);
                    RemovedStatus.Serializer.INSTANCE.serialize(teamMemberStatus.removedValue, w51Var, true);
                    w51Var.mo5798();
                    return;
                }
                str = "suspended";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ACTIVE,
        INVITED,
        SUSPENDED,
        REMOVED
    }

    private TeamMemberStatus() {
    }

    public static TeamMemberStatus removed(RemovedStatus removedStatus) {
        if (removedStatus != null) {
            return new TeamMemberStatus().withTagAndRemoved(Tag.REMOVED, removedStatus);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamMemberStatus withTag(Tag tag) {
        TeamMemberStatus teamMemberStatus = new TeamMemberStatus();
        teamMemberStatus._tag = tag;
        return teamMemberStatus;
    }

    private TeamMemberStatus withTagAndRemoved(Tag tag, RemovedStatus removedStatus) {
        TeamMemberStatus teamMemberStatus = new TeamMemberStatus();
        teamMemberStatus._tag = tag;
        teamMemberStatus.removedValue = removedStatus;
        return teamMemberStatus;
    }

    public boolean equals(Object obj) {
        RemovedStatus removedStatus;
        RemovedStatus removedStatus2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamMemberStatus)) {
            TeamMemberStatus teamMemberStatus = (TeamMemberStatus) obj;
            Tag tag = this._tag;
            if (tag == teamMemberStatus._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamMemberStatus$Tag[tag.ordinal()];
                if (i2 == 1 || i2 == 2 || i2 == 3) {
                    return true;
                }
                if (i2 == 4 && ((removedStatus = this.removedValue) == (removedStatus2 = teamMemberStatus.removedValue) || removedStatus.equals(removedStatus2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public RemovedStatus getRemovedValue() {
        Tag tag = this._tag;
        if (tag == Tag.REMOVED) {
            return this.removedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.REMOVED, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.removedValue});
    }

    public boolean isActive() {
        return this._tag == Tag.ACTIVE;
    }

    public boolean isInvited() {
        return this._tag == Tag.INVITED;
    }

    public boolean isRemoved() {
        return this._tag == Tag.REMOVED;
    }

    public boolean isSuspended() {
        return this._tag == Tag.SUSPENDED;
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
