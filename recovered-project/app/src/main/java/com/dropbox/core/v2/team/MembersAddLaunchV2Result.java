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
public final class MembersAddLaunchV2Result {
    public static final MembersAddLaunchV2Result OTHER = new MembersAddLaunchV2Result().withTag(Tag.OTHER);
    private Tag _tag;
    private String asyncJobIdValue;
    private List<MemberAddV2Result> completeValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersAddLaunchV2Result$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersAddLaunchV2Result$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersAddLaunchV2Result$Tag = iArr;
            try {
                iArr[Tag.ASYNC_JOB_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersAddLaunchV2Result$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersAddLaunchV2Result$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersAddLaunchV2Result> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersAddLaunchV2Result deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            MembersAddLaunchV2Result membersAddLaunchV2Result;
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
            if ("async_job_id".equals(readTag)) {
                membersAddLaunchV2Result = MembersAddLaunchV2Result.asyncJobId((String) f30.m5273("async_job_id", f61Var, f61Var));
            } else if ("complete".equals(readTag)) {
                StoneSerializer.expectField("complete", f61Var);
                membersAddLaunchV2Result = MembersAddLaunchV2Result.complete((List) StoneSerializers.list(MemberAddV2Result.Serializer.INSTANCE).deserialize(f61Var));
            } else {
                membersAddLaunchV2Result = MembersAddLaunchV2Result.OTHER;
            }
            if (z) {
                return membersAddLaunchV2Result;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return membersAddLaunchV2Result;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersAddLaunchV2Result membersAddLaunchV2Result, w51 w51Var) {
            StoneSerializer string;
            Object obj;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersAddLaunchV2Result$Tag[membersAddLaunchV2Result.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("async_job_id", w51Var);
                w51Var.mo5803("async_job_id");
                string = StoneSerializers.string();
                obj = membersAddLaunchV2Result.asyncJobIdValue;
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("complete", w51Var);
                w51Var.mo5803("complete");
                string = StoneSerializers.list(MemberAddV2Result.Serializer.INSTANCE);
                obj = membersAddLaunchV2Result.completeValue;
            }
            string.serialize((StoneSerializer) obj, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ASYNC_JOB_ID,
        COMPLETE,
        OTHER
    }

    private MembersAddLaunchV2Result() {
    }

    public static MembersAddLaunchV2Result asyncJobId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (str.length() >= 1) {
                return new MembersAddLaunchV2Result().withTagAndAsyncJobId(Tag.ASYNC_JOB_ID, str);
            }
            str2 = "String is shorter than 1";
        }
        jk.m6316(str2);
        return null;
    }

    public static MembersAddLaunchV2Result complete(List<MemberAddV2Result> list) {
        String str;
        if (list != null) {
            Iterator<MemberAddV2Result> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    str = "An item in list is null";
                }
            }
            return new MembersAddLaunchV2Result().withTagAndComplete(Tag.COMPLETE, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    private MembersAddLaunchV2Result withTag(Tag tag) {
        MembersAddLaunchV2Result membersAddLaunchV2Result = new MembersAddLaunchV2Result();
        membersAddLaunchV2Result._tag = tag;
        return membersAddLaunchV2Result;
    }

    private MembersAddLaunchV2Result withTagAndAsyncJobId(Tag tag, String str) {
        MembersAddLaunchV2Result membersAddLaunchV2Result = new MembersAddLaunchV2Result();
        membersAddLaunchV2Result._tag = tag;
        membersAddLaunchV2Result.asyncJobIdValue = str;
        return membersAddLaunchV2Result;
    }

    private MembersAddLaunchV2Result withTagAndComplete(Tag tag, List<MemberAddV2Result> list) {
        MembersAddLaunchV2Result membersAddLaunchV2Result = new MembersAddLaunchV2Result();
        membersAddLaunchV2Result._tag = tag;
        membersAddLaunchV2Result.completeValue = list;
        return membersAddLaunchV2Result;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof MembersAddLaunchV2Result)) {
            MembersAddLaunchV2Result membersAddLaunchV2Result = (MembersAddLaunchV2Result) obj;
            Tag tag = this._tag;
            if (tag == membersAddLaunchV2Result._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersAddLaunchV2Result$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.asyncJobIdValue;
                    String str2 = membersAddLaunchV2Result.asyncJobIdValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    List<MemberAddV2Result> list = this.completeValue;
                    List<MemberAddV2Result> list2 = membersAddLaunchV2Result.completeValue;
                    if (list == list2 || list.equals(list2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getAsyncJobIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.ASYNC_JOB_ID) {
            return this.asyncJobIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ASYNC_JOB_ID, but was Tag.");
        return null;
    }

    public List<MemberAddV2Result> getCompleteValue() {
        Tag tag = this._tag;
        if (tag == Tag.COMPLETE) {
            return this.completeValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.COMPLETE, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.asyncJobIdValue, this.completeValue});
    }

    public boolean isAsyncJobId() {
        return this._tag == Tag.ASYNC_JOB_ID;
    }

    public boolean isComplete() {
        return this._tag == Tag.COMPLETE;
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
