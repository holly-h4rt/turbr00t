package com.dropbox.core.v2.async;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class LaunchResultBase {
    private Tag _tag;
    private String asyncJobIdValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.async.LaunchResultBase$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$async$LaunchResultBase$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$async$LaunchResultBase$Tag = iArr;
            try {
                iArr[Tag.ASYNC_JOB_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<LaunchResultBase> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LaunchResultBase deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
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
                str = "Required field missing: .tag";
            } else {
                if ("async_job_id".equals(readTag)) {
                    LaunchResultBase asyncJobId = LaunchResultBase.asyncJobId((String) f30.m5273("async_job_id", f61Var, f61Var));
                    if (z) {
                        return asyncJobId;
                    }
                    StoneSerializer.skipFields(f61Var);
                    StoneSerializer.expectEndObject(f61Var);
                    return asyncJobId;
                }
                str = "Unknown tag: ".concat(readTag);
            }
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LaunchResultBase launchResultBase, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$async$LaunchResultBase$Tag[launchResultBase.tag().ordinal()] != 1) {
                ab2.m3406(launchResultBase.tag(), "Unrecognized tag: ");
                return;
            }
            w51Var.mo5816();
            writeTag("async_job_id", w51Var);
            w51Var.mo5803("async_job_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) launchResultBase.asyncJobIdValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ASYNC_JOB_ID
    }

    private LaunchResultBase() {
    }

    public static LaunchResultBase asyncJobId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (str.length() >= 1) {
                return new LaunchResultBase().withTagAndAsyncJobId(Tag.ASYNC_JOB_ID, str);
            }
            str2 = "String is shorter than 1";
        }
        jk.m6316(str2);
        return null;
    }

    private LaunchResultBase withTag(Tag tag) {
        LaunchResultBase launchResultBase = new LaunchResultBase();
        launchResultBase._tag = tag;
        return launchResultBase;
    }

    private LaunchResultBase withTagAndAsyncJobId(Tag tag, String str) {
        LaunchResultBase launchResultBase = new LaunchResultBase();
        launchResultBase._tag = tag;
        launchResultBase.asyncJobIdValue = str;
        return launchResultBase;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof LaunchResultBase)) {
            LaunchResultBase launchResultBase = (LaunchResultBase) obj;
            Tag tag = this._tag;
            if (tag == launchResultBase._tag && AnonymousClass1.$SwitchMap$com$dropbox$core$v2$async$LaunchResultBase$Tag[tag.ordinal()] == 1 && ((str = this.asyncJobIdValue) == (str2 = launchResultBase.asyncJobIdValue) || str.equals(str2))) {
                return true;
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

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.asyncJobIdValue});
    }

    public boolean isAsyncJobId() {
        return this._tag == Tag.ASYNC_JOB_ID;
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
