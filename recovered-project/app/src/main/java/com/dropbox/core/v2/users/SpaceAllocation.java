package com.dropbox.core.v2.users;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.users.IndividualSpaceAllocation;
import com.dropbox.core.v2.users.TeamSpaceAllocation;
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
public final class SpaceAllocation {
    public static final SpaceAllocation OTHER = new SpaceAllocation().withTag(Tag.OTHER);
    private Tag _tag;
    private IndividualSpaceAllocation individualValue;
    private TeamSpaceAllocation teamValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.users.SpaceAllocation$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$users$SpaceAllocation$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$users$SpaceAllocation$Tag = iArr;
            try {
                iArr[Tag.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$users$SpaceAllocation$Tag[Tag.TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$users$SpaceAllocation$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<SpaceAllocation> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SpaceAllocation deserialize(f61 f61Var) {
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
            SpaceAllocation individual = "individual".equals(readTag) ? SpaceAllocation.individual(IndividualSpaceAllocation.Serializer.INSTANCE.deserialize(f61Var, true)) : "team".equals(readTag) ? SpaceAllocation.team(TeamSpaceAllocation.Serializer.INSTANCE.deserialize(f61Var, true)) : SpaceAllocation.OTHER;
            if (z) {
                return individual;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return individual;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SpaceAllocation spaceAllocation, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$users$SpaceAllocation$Tag[spaceAllocation.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("individual", w51Var);
                IndividualSpaceAllocation.Serializer.INSTANCE.serialize(spaceAllocation.individualValue, w51Var, true);
            } else if (i2 != 2) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("team", w51Var);
                TeamSpaceAllocation.Serializer.INSTANCE.serialize(spaceAllocation.teamValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        INDIVIDUAL,
        TEAM,
        OTHER
    }

    private SpaceAllocation() {
    }

    public static SpaceAllocation individual(IndividualSpaceAllocation individualSpaceAllocation) {
        if (individualSpaceAllocation != null) {
            return new SpaceAllocation().withTagAndIndividual(Tag.INDIVIDUAL, individualSpaceAllocation);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static SpaceAllocation team(TeamSpaceAllocation teamSpaceAllocation) {
        if (teamSpaceAllocation != null) {
            return new SpaceAllocation().withTagAndTeam(Tag.TEAM, teamSpaceAllocation);
        }
        jk.m6316("Value is null");
        return null;
    }

    private SpaceAllocation withTag(Tag tag) {
        SpaceAllocation spaceAllocation = new SpaceAllocation();
        spaceAllocation._tag = tag;
        return spaceAllocation;
    }

    private SpaceAllocation withTagAndIndividual(Tag tag, IndividualSpaceAllocation individualSpaceAllocation) {
        SpaceAllocation spaceAllocation = new SpaceAllocation();
        spaceAllocation._tag = tag;
        spaceAllocation.individualValue = individualSpaceAllocation;
        return spaceAllocation;
    }

    private SpaceAllocation withTagAndTeam(Tag tag, TeamSpaceAllocation teamSpaceAllocation) {
        SpaceAllocation spaceAllocation = new SpaceAllocation();
        spaceAllocation._tag = tag;
        spaceAllocation.teamValue = teamSpaceAllocation;
        return spaceAllocation;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof SpaceAllocation)) {
            SpaceAllocation spaceAllocation = (SpaceAllocation) obj;
            Tag tag = this._tag;
            if (tag == spaceAllocation._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$users$SpaceAllocation$Tag[tag.ordinal()];
                if (i2 == 1) {
                    IndividualSpaceAllocation individualSpaceAllocation = this.individualValue;
                    IndividualSpaceAllocation individualSpaceAllocation2 = spaceAllocation.individualValue;
                    if (individualSpaceAllocation == individualSpaceAllocation2 || individualSpaceAllocation.equals(individualSpaceAllocation2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    TeamSpaceAllocation teamSpaceAllocation = this.teamValue;
                    TeamSpaceAllocation teamSpaceAllocation2 = spaceAllocation.teamValue;
                    if (teamSpaceAllocation == teamSpaceAllocation2 || teamSpaceAllocation.equals(teamSpaceAllocation2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public IndividualSpaceAllocation getIndividualValue() {
        Tag tag = this._tag;
        if (tag == Tag.INDIVIDUAL) {
            return this.individualValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.INDIVIDUAL, but was Tag.");
        return null;
    }

    public TeamSpaceAllocation getTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.TEAM) {
            return this.teamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TEAM, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.individualValue, this.teamValue});
    }

    public boolean isIndividual() {
        return this._tag == Tag.INDIVIDUAL;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isTeam() {
        return this._tag == Tag.TEAM;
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
