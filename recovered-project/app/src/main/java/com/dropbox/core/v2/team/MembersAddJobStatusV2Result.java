package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.MemberAddV2Result;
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
public final class MembersAddJobStatusV2Result {
    public static final MembersAddJobStatusV2Result IN_PROGRESS = new MembersAddJobStatusV2Result().withTag(Tag.IN_PROGRESS);
    public static final MembersAddJobStatusV2Result OTHER = new MembersAddJobStatusV2Result().withTag(Tag.OTHER);
    private Tag _tag;
    private List<MemberAddV2Result> completeValue;
    private String failedValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersAddJobStatusV2Result$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatusV2Result$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatusV2Result$Tag = iArr;
            try {
                iArr[Tag.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatusV2Result$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatusV2Result$Tag[Tag.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatusV2Result$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersAddJobStatusV2Result> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersAddJobStatusV2Result deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            MembersAddJobStatusV2Result failed;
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
            if ("in_progress".equals(readTag)) {
                failed = MembersAddJobStatusV2Result.IN_PROGRESS;
            } else if ("complete".equals(readTag)) {
                StoneSerializer.expectField("complete", f61Var);
                failed = MembersAddJobStatusV2Result.complete((List) StoneSerializers.list(MemberAddV2Result.Serializer.INSTANCE).deserialize(f61Var));
            } else {
                failed = "failed".equals(readTag) ? MembersAddJobStatusV2Result.failed((String) f30.m5273("failed", f61Var, f61Var)) : MembersAddJobStatusV2Result.OTHER;
            }
            if (z) {
                return failed;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return failed;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersAddJobStatusV2Result membersAddJobStatusV2Result, w51 w51Var) {
            String str;
            StoneSerializer list;
            Object obj;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatusV2Result$Tag[membersAddJobStatusV2Result.tag().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    w51Var.mo5816();
                    writeTag("complete", w51Var);
                    w51Var.mo5803("complete");
                    list = StoneSerializers.list(MemberAddV2Result.Serializer.INSTANCE);
                    obj = membersAddJobStatusV2Result.completeValue;
                } else if (i2 != 3) {
                    str = "other";
                } else {
                    w51Var.mo5816();
                    writeTag("failed", w51Var);
                    w51Var.mo5803("failed");
                    list = StoneSerializers.string();
                    obj = membersAddJobStatusV2Result.failedValue;
                }
                list.serialize((StoneSerializer) obj, w51Var);
                w51Var.mo5798();
                return;
            }
            str = "in_progress";
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        IN_PROGRESS,
        COMPLETE,
        FAILED,
        OTHER
    }

    private MembersAddJobStatusV2Result() {
    }

    public static MembersAddJobStatusV2Result complete(List<MemberAddV2Result> list) {
        String str;
        if (list != null) {
            Iterator<MemberAddV2Result> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    str = "An item in list is null";
                }
            }
            return new MembersAddJobStatusV2Result().withTagAndComplete(Tag.COMPLETE, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    public static MembersAddJobStatusV2Result failed(String str) {
        if (str != null) {
            return new MembersAddJobStatusV2Result().withTagAndFailed(Tag.FAILED, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    private MembersAddJobStatusV2Result withTag(Tag tag) {
        MembersAddJobStatusV2Result membersAddJobStatusV2Result = new MembersAddJobStatusV2Result();
        membersAddJobStatusV2Result._tag = tag;
        return membersAddJobStatusV2Result;
    }

    private MembersAddJobStatusV2Result withTagAndComplete(Tag tag, List<MemberAddV2Result> list) {
        MembersAddJobStatusV2Result membersAddJobStatusV2Result = new MembersAddJobStatusV2Result();
        membersAddJobStatusV2Result._tag = tag;
        membersAddJobStatusV2Result.completeValue = list;
        return membersAddJobStatusV2Result;
    }

    private MembersAddJobStatusV2Result withTagAndFailed(Tag tag, String str) {
        MembersAddJobStatusV2Result membersAddJobStatusV2Result = new MembersAddJobStatusV2Result();
        membersAddJobStatusV2Result._tag = tag;
        membersAddJobStatusV2Result.failedValue = str;
        return membersAddJobStatusV2Result;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof MembersAddJobStatusV2Result)) {
            MembersAddJobStatusV2Result membersAddJobStatusV2Result = (MembersAddJobStatusV2Result) obj;
            Tag tag = this._tag;
            if (tag == membersAddJobStatusV2Result._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersAddJobStatusV2Result$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    List<MemberAddV2Result> list = this.completeValue;
                    List<MemberAddV2Result> list2 = membersAddJobStatusV2Result.completeValue;
                    if (list == list2 || list.equals(list2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    String str = this.failedValue;
                    String str2 = membersAddJobStatusV2Result.failedValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<MemberAddV2Result> getCompleteValue() {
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
