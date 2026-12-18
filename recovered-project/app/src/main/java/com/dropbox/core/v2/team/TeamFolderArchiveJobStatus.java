package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.TeamFolderArchiveError;
import com.dropbox.core.v2.team.TeamFolderMetadata;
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
public final class TeamFolderArchiveJobStatus {
    public static final TeamFolderArchiveJobStatus IN_PROGRESS = new TeamFolderArchiveJobStatus().withTag(Tag.IN_PROGRESS);
    private Tag _tag;
    private TeamFolderMetadata completeValue;
    private TeamFolderArchiveError failedValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.TeamFolderArchiveJobStatus$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveJobStatus$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveJobStatus$Tag = iArr;
            try {
                iArr[Tag.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveJobStatus$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveJobStatus$Tag[Tag.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TeamFolderArchiveJobStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamFolderArchiveJobStatus deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            TeamFolderArchiveJobStatus failed;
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
                if ("in_progress".equals(readTag)) {
                    failed = TeamFolderArchiveJobStatus.IN_PROGRESS;
                } else if ("complete".equals(readTag)) {
                    failed = TeamFolderArchiveJobStatus.complete(TeamFolderMetadata.Serializer.INSTANCE.deserialize(f61Var, true));
                } else if ("failed".equals(readTag)) {
                    StoneSerializer.expectField("failed", f61Var);
                    failed = TeamFolderArchiveJobStatus.failed(TeamFolderArchiveError.Serializer.INSTANCE.deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return failed;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return failed;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamFolderArchiveJobStatus teamFolderArchiveJobStatus, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveJobStatus$Tag[teamFolderArchiveJobStatus.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5811("in_progress");
                return;
            }
            if (i2 == 2) {
                w51Var.mo5816();
                writeTag("complete", w51Var);
                TeamFolderMetadata.Serializer.INSTANCE.serialize(teamFolderArchiveJobStatus.completeValue, w51Var, true);
            } else {
                if (i2 != 3) {
                    ab2.m3406(teamFolderArchiveJobStatus.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("failed", w51Var);
                w51Var.mo5803("failed");
                TeamFolderArchiveError.Serializer.INSTANCE.serialize(teamFolderArchiveJobStatus.failedValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        IN_PROGRESS,
        COMPLETE,
        FAILED
    }

    private TeamFolderArchiveJobStatus() {
    }

    public static TeamFolderArchiveJobStatus complete(TeamFolderMetadata teamFolderMetadata) {
        if (teamFolderMetadata != null) {
            return new TeamFolderArchiveJobStatus().withTagAndComplete(Tag.COMPLETE, teamFolderMetadata);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamFolderArchiveJobStatus failed(TeamFolderArchiveError teamFolderArchiveError) {
        if (teamFolderArchiveError != null) {
            return new TeamFolderArchiveJobStatus().withTagAndFailed(Tag.FAILED, teamFolderArchiveError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamFolderArchiveJobStatus withTag(Tag tag) {
        TeamFolderArchiveJobStatus teamFolderArchiveJobStatus = new TeamFolderArchiveJobStatus();
        teamFolderArchiveJobStatus._tag = tag;
        return teamFolderArchiveJobStatus;
    }

    private TeamFolderArchiveJobStatus withTagAndComplete(Tag tag, TeamFolderMetadata teamFolderMetadata) {
        TeamFolderArchiveJobStatus teamFolderArchiveJobStatus = new TeamFolderArchiveJobStatus();
        teamFolderArchiveJobStatus._tag = tag;
        teamFolderArchiveJobStatus.completeValue = teamFolderMetadata;
        return teamFolderArchiveJobStatus;
    }

    private TeamFolderArchiveJobStatus withTagAndFailed(Tag tag, TeamFolderArchiveError teamFolderArchiveError) {
        TeamFolderArchiveJobStatus teamFolderArchiveJobStatus = new TeamFolderArchiveJobStatus();
        teamFolderArchiveJobStatus._tag = tag;
        teamFolderArchiveJobStatus.failedValue = teamFolderArchiveError;
        return teamFolderArchiveJobStatus;
    }

    public boolean equals(Object obj) {
        TeamFolderArchiveError teamFolderArchiveError;
        TeamFolderArchiveError teamFolderArchiveError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamFolderArchiveJobStatus)) {
            TeamFolderArchiveJobStatus teamFolderArchiveJobStatus = (TeamFolderArchiveJobStatus) obj;
            Tag tag = this._tag;
            if (tag == teamFolderArchiveJobStatus._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveJobStatus$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    TeamFolderMetadata teamFolderMetadata = this.completeValue;
                    TeamFolderMetadata teamFolderMetadata2 = teamFolderArchiveJobStatus.completeValue;
                    if (teamFolderMetadata == teamFolderMetadata2 || teamFolderMetadata.equals(teamFolderMetadata2)) {
                        return true;
                    }
                } else if (i2 == 3 && ((teamFolderArchiveError = this.failedValue) == (teamFolderArchiveError2 = teamFolderArchiveJobStatus.failedValue) || teamFolderArchiveError.equals(teamFolderArchiveError2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public TeamFolderMetadata getCompleteValue() {
        Tag tag = this._tag;
        if (tag == Tag.COMPLETE) {
            return this.completeValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.COMPLETE, but was Tag.");
        return null;
    }

    public TeamFolderArchiveError getFailedValue() {
        Tag tag = this._tag;
        if (tag == Tag.FAILED) {
            return this.failedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FAILED, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.completeValue, this.failedValue});
    }

    public boolean isComplete() {
        return this._tag == Tag.COMPLETE;
    }

    public boolean isFailed() {
        return this._tag == Tag.FAILED;
    }

    public boolean isInProgress() {
        return this._tag == Tag.IN_PROGRESS;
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
