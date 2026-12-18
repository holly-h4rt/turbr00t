package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.SharedFolderMetadata;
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
public final class ShareFolderLaunch {
    private Tag _tag;
    private String asyncJobIdValue;
    private SharedFolderMetadata completeValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.ShareFolderLaunch$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$ShareFolderLaunch$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$ShareFolderLaunch$Tag = iArr;
            try {
                iArr[Tag.ASYNC_JOB_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ShareFolderLaunch$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ShareFolderLaunch> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ShareFolderLaunch deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            ShareFolderLaunch complete;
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
                if ("async_job_id".equals(readTag)) {
                    complete = ShareFolderLaunch.asyncJobId((String) f30.m5273("async_job_id", f61Var, f61Var));
                } else if ("complete".equals(readTag)) {
                    complete = ShareFolderLaunch.complete(SharedFolderMetadata.Serializer.INSTANCE.deserialize(f61Var, true));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return complete;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return complete;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ShareFolderLaunch shareFolderLaunch, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$ShareFolderLaunch$Tag[shareFolderLaunch.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("async_job_id", w51Var);
                w51Var.mo5803("async_job_id");
                StoneSerializers.string().serialize((StoneSerializer<String>) shareFolderLaunch.asyncJobIdValue, w51Var);
            } else if (i2 != 2) {
                ab2.m3406(shareFolderLaunch.tag(), "Unrecognized tag: ");
                return;
            } else {
                w51Var.mo5816();
                writeTag("complete", w51Var);
                SharedFolderMetadata.Serializer.INSTANCE.serialize(shareFolderLaunch.completeValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ASYNC_JOB_ID,
        COMPLETE
    }

    private ShareFolderLaunch() {
    }

    public static ShareFolderLaunch asyncJobId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (str.length() >= 1) {
                return new ShareFolderLaunch().withTagAndAsyncJobId(Tag.ASYNC_JOB_ID, str);
            }
            str2 = "String is shorter than 1";
        }
        jk.m6316(str2);
        return null;
    }

    public static ShareFolderLaunch complete(SharedFolderMetadata sharedFolderMetadata) {
        if (sharedFolderMetadata != null) {
            return new ShareFolderLaunch().withTagAndComplete(Tag.COMPLETE, sharedFolderMetadata);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ShareFolderLaunch withTag(Tag tag) {
        ShareFolderLaunch shareFolderLaunch = new ShareFolderLaunch();
        shareFolderLaunch._tag = tag;
        return shareFolderLaunch;
    }

    private ShareFolderLaunch withTagAndAsyncJobId(Tag tag, String str) {
        ShareFolderLaunch shareFolderLaunch = new ShareFolderLaunch();
        shareFolderLaunch._tag = tag;
        shareFolderLaunch.asyncJobIdValue = str;
        return shareFolderLaunch;
    }

    private ShareFolderLaunch withTagAndComplete(Tag tag, SharedFolderMetadata sharedFolderMetadata) {
        ShareFolderLaunch shareFolderLaunch = new ShareFolderLaunch();
        shareFolderLaunch._tag = tag;
        shareFolderLaunch.completeValue = sharedFolderMetadata;
        return shareFolderLaunch;
    }

    public boolean equals(Object obj) {
        SharedFolderMetadata sharedFolderMetadata;
        SharedFolderMetadata sharedFolderMetadata2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ShareFolderLaunch)) {
            ShareFolderLaunch shareFolderLaunch = (ShareFolderLaunch) obj;
            Tag tag = this._tag;
            if (tag == shareFolderLaunch._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$ShareFolderLaunch$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.asyncJobIdValue;
                    String str2 = shareFolderLaunch.asyncJobIdValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2 && ((sharedFolderMetadata = this.completeValue) == (sharedFolderMetadata2 = shareFolderLaunch.completeValue) || sharedFolderMetadata.equals(sharedFolderMetadata2))) {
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

    public SharedFolderMetadata getCompleteValue() {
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
