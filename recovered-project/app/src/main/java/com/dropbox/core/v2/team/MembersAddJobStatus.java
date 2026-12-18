package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.MemberAddResult;
import i.ab2;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class MembersAddJobStatus {
    public static final MembersAddJobStatus IN_PROGRESS = new MembersAddJobStatus().withTag(Tag.IN_PROGRESS);
    private Tag _tag;
    private List<MemberAddResult> completeValue;
    private String failedValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersAddJobStatus$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatus$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatus$Tag = iArr;
            try {
                iArr[Tag.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatus$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatus$Tag[Tag.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersAddJobStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersAddJobStatus deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            MembersAddJobStatus failed;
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
                    failed = MembersAddJobStatus.IN_PROGRESS;
                } else if ("complete".equals(readTag)) {
                    StoneSerializer.expectField("complete", f61Var);
                    failed = MembersAddJobStatus.complete((List) StoneSerializers.list(MemberAddResult.Serializer.INSTANCE).deserialize(f61Var));
                } else if ("failed".equals(readTag)) {
                    failed = MembersAddJobStatus.failed((String) f30.m5273("failed", f61Var, f61Var));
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
        public void serialize(MembersAddJobStatus membersAddJobStatus, w51 w51Var) {
            StoneSerializer list;
            Object obj;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatus$Tag[membersAddJobStatus.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5811("in_progress");
                return;
            }
            if (i2 == 2) {
                w51Var.mo5816();
                writeTag("complete", w51Var);
                w51Var.mo5803("complete");
                list = StoneSerializers.list(MemberAddResult.Serializer.INSTANCE);
                obj = membersAddJobStatus.completeValue;
            } else {
                if (i2 != 3) {
                    ab2.m3406(membersAddJobStatus.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("failed", w51Var);
                w51Var.mo5803("failed");
                list = StoneSerializers.string();
                obj = membersAddJobStatus.failedValue;
            }
            list.serialize((StoneSerializer) obj, w51Var);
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

    private MembersAddJobStatus() {
    }

    public static MembersAddJobStatus complete(List<MemberAddResult> list) {
        String str;
        if (list != null) {
            Iterator<MemberAddResult> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    str = "An item in list is null";
                }
            }
            return new MembersAddJobStatus().withTagAndComplete(Tag.COMPLETE, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    public static MembersAddJobStatus failed(String str) {
        if (str != null) {
            return new MembersAddJobStatus().withTagAndFailed(Tag.FAILED, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    private MembersAddJobStatus withTag(Tag tag) {
        MembersAddJobStatus membersAddJobStatus = new MembersAddJobStatus();
        membersAddJobStatus._tag = tag;
        return membersAddJobStatus;
    }

    private MembersAddJobStatus withTagAndComplete(Tag tag, List<MemberAddResult> list) {
        MembersAddJobStatus membersAddJobStatus = new MembersAddJobStatus();
        membersAddJobStatus._tag = tag;
        membersAddJobStatus.completeValue = list;
        return membersAddJobStatus;
    }

    private MembersAddJobStatus withTagAndFailed(Tag tag, String str) {
        MembersAddJobStatus membersAddJobStatus = new MembersAddJobStatus();
        membersAddJobStatus._tag = tag;
        membersAddJobStatus.failedValue = str;
        return membersAddJobStatus;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof MembersAddJobStatus)) {
            MembersAddJobStatus membersAddJobStatus = (MembersAddJobStatus) obj;
            Tag tag = this._tag;
            if (tag == membersAddJobStatus._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatus$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    List<MemberAddResult> list = this.completeValue;
                    List<MemberAddResult> list2 = membersAddJobStatus.completeValue;
                    if (list == list2 || list.equals(list2)) {
                        return true;
                    }
                } else if (i2 == 3 && ((str = this.failedValue) == (str2 = membersAddJobStatus.failedValue) || str.equals(str2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<MemberAddResult> getCompleteValue() {
        Tag tag = this._tag;
        if (tag == Tag.COMPLETE) {
            return this.completeValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.COMPLETE, but was Tag.");
        return null;
    }

    public String getFailedValue() {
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
