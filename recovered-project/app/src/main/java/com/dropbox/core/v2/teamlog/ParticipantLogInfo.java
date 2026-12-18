package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.GroupLogInfo;
import com.dropbox.core.v2.teamlog.UserLogInfo;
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
public final class ParticipantLogInfo {
    public static final ParticipantLogInfo OTHER = new ParticipantLogInfo().withTag(Tag.OTHER);
    private Tag _tag;
    private GroupLogInfo groupValue;
    private UserLogInfo userValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.ParticipantLogInfo$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$ParticipantLogInfo$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$ParticipantLogInfo$Tag = iArr;
            try {
                iArr[Tag.GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ParticipantLogInfo$Tag[Tag.USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ParticipantLogInfo$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<ParticipantLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ParticipantLogInfo deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            ParticipantLogInfo participantLogInfo;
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
            if ("group".equals(readTag)) {
                participantLogInfo = ParticipantLogInfo.group(GroupLogInfo.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("user".equals(readTag)) {
                StoneSerializer.expectField("user", f61Var);
                participantLogInfo = ParticipantLogInfo.user(UserLogInfo.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                participantLogInfo = ParticipantLogInfo.OTHER;
            }
            if (z) {
                return participantLogInfo;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return participantLogInfo;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ParticipantLogInfo participantLogInfo, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$ParticipantLogInfo$Tag[participantLogInfo.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("group", w51Var);
                GroupLogInfo.Serializer.INSTANCE.serialize(participantLogInfo.groupValue, w51Var, true);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("user", w51Var);
                w51Var.mo5803("user");
                UserLogInfo.Serializer.INSTANCE.serialize((UserLogInfo.Serializer) participantLogInfo.userValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        GROUP,
        USER,
        OTHER
    }

    private ParticipantLogInfo() {
    }

    public static ParticipantLogInfo group(GroupLogInfo groupLogInfo) {
        if (groupLogInfo != null) {
            return new ParticipantLogInfo().withTagAndGroup(Tag.GROUP, groupLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ParticipantLogInfo user(UserLogInfo userLogInfo) {
        if (userLogInfo != null) {
            return new ParticipantLogInfo().withTagAndUser(Tag.USER, userLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ParticipantLogInfo withTag(Tag tag) {
        ParticipantLogInfo participantLogInfo = new ParticipantLogInfo();
        participantLogInfo._tag = tag;
        return participantLogInfo;
    }

    private ParticipantLogInfo withTagAndGroup(Tag tag, GroupLogInfo groupLogInfo) {
        ParticipantLogInfo participantLogInfo = new ParticipantLogInfo();
        participantLogInfo._tag = tag;
        participantLogInfo.groupValue = groupLogInfo;
        return participantLogInfo;
    }

    private ParticipantLogInfo withTagAndUser(Tag tag, UserLogInfo userLogInfo) {
        ParticipantLogInfo participantLogInfo = new ParticipantLogInfo();
        participantLogInfo._tag = tag;
        participantLogInfo.userValue = userLogInfo;
        return participantLogInfo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ParticipantLogInfo)) {
            ParticipantLogInfo participantLogInfo = (ParticipantLogInfo) obj;
            Tag tag = this._tag;
            if (tag == participantLogInfo._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$ParticipantLogInfo$Tag[tag.ordinal()];
                if (i2 == 1) {
                    GroupLogInfo groupLogInfo = this.groupValue;
                    GroupLogInfo groupLogInfo2 = participantLogInfo.groupValue;
                    if (groupLogInfo == groupLogInfo2 || groupLogInfo.equals(groupLogInfo2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    UserLogInfo userLogInfo = this.userValue;
                    UserLogInfo userLogInfo2 = participantLogInfo.userValue;
                    if (userLogInfo == userLogInfo2 || userLogInfo.equals(userLogInfo2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public GroupLogInfo getGroupValue() {
        Tag tag = this._tag;
        if (tag == Tag.GROUP) {
            return this.groupValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.GROUP, but was Tag.");
        return null;
    }

    public UserLogInfo getUserValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER) {
            return this.userValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.groupValue, this.userValue});
    }

    public boolean isGroup() {
        return this._tag == Tag.GROUP;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isUser() {
        return this._tag == Tag.USER;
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
