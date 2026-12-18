package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.RelinquishFolderMembershipError;
import com.dropbox.core.v2.sharing.RemoveFolderMemberError;
import com.dropbox.core.v2.sharing.UnshareFolderError;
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
public final class JobError {
    public static final JobError OTHER = new JobError().withTag(Tag.OTHER);
    private Tag _tag;
    private RelinquishFolderMembershipError relinquishFolderMembershipErrorValue;
    private RemoveFolderMemberError removeFolderMemberErrorValue;
    private UnshareFolderError unshareFolderErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.JobError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$JobError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$JobError$Tag = iArr;
            try {
                iArr[Tag.UNSHARE_FOLDER_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$JobError$Tag[Tag.REMOVE_FOLDER_MEMBER_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$JobError$Tag[Tag.RELINQUISH_FOLDER_MEMBERSHIP_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$JobError$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<JobError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public JobError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            JobError jobError;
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
            if ("unshare_folder_error".equals(readTag)) {
                StoneSerializer.expectField("unshare_folder_error", f61Var);
                jobError = JobError.unshareFolderError(UnshareFolderError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("remove_folder_member_error".equals(readTag)) {
                StoneSerializer.expectField("remove_folder_member_error", f61Var);
                jobError = JobError.removeFolderMemberError(RemoveFolderMemberError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("relinquish_folder_membership_error".equals(readTag)) {
                StoneSerializer.expectField("relinquish_folder_membership_error", f61Var);
                jobError = JobError.relinquishFolderMembershipError(RelinquishFolderMembershipError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                jobError = JobError.OTHER;
            }
            if (z) {
                return jobError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return jobError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(JobError jobError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$JobError$Tag[jobError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("unshare_folder_error", w51Var);
                w51Var.mo5803("unshare_folder_error");
                UnshareFolderError.Serializer.INSTANCE.serialize(jobError.unshareFolderErrorValue, w51Var);
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("remove_folder_member_error", w51Var);
                w51Var.mo5803("remove_folder_member_error");
                RemoveFolderMemberError.Serializer.INSTANCE.serialize(jobError.removeFolderMemberErrorValue, w51Var);
            } else {
                if (i2 != 3) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("relinquish_folder_membership_error", w51Var);
                w51Var.mo5803("relinquish_folder_membership_error");
                RelinquishFolderMembershipError.Serializer.INSTANCE.serialize(jobError.relinquishFolderMembershipErrorValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        UNSHARE_FOLDER_ERROR,
        REMOVE_FOLDER_MEMBER_ERROR,
        RELINQUISH_FOLDER_MEMBERSHIP_ERROR,
        OTHER
    }

    private JobError() {
    }

    public static JobError relinquishFolderMembershipError(RelinquishFolderMembershipError relinquishFolderMembershipError) {
        if (relinquishFolderMembershipError != null) {
            return new JobError().withTagAndRelinquishFolderMembershipError(Tag.RELINQUISH_FOLDER_MEMBERSHIP_ERROR, relinquishFolderMembershipError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static JobError removeFolderMemberError(RemoveFolderMemberError removeFolderMemberError) {
        if (removeFolderMemberError != null) {
            return new JobError().withTagAndRemoveFolderMemberError(Tag.REMOVE_FOLDER_MEMBER_ERROR, removeFolderMemberError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static JobError unshareFolderError(UnshareFolderError unshareFolderError) {
        if (unshareFolderError != null) {
            return new JobError().withTagAndUnshareFolderError(Tag.UNSHARE_FOLDER_ERROR, unshareFolderError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private JobError withTag(Tag tag) {
        JobError jobError = new JobError();
        jobError._tag = tag;
        return jobError;
    }

    private JobError withTagAndRelinquishFolderMembershipError(Tag tag, RelinquishFolderMembershipError relinquishFolderMembershipError) {
        JobError jobError = new JobError();
        jobError._tag = tag;
        jobError.relinquishFolderMembershipErrorValue = relinquishFolderMembershipError;
        return jobError;
    }

    private JobError withTagAndRemoveFolderMemberError(Tag tag, RemoveFolderMemberError removeFolderMemberError) {
        JobError jobError = new JobError();
        jobError._tag = tag;
        jobError.removeFolderMemberErrorValue = removeFolderMemberError;
        return jobError;
    }

    private JobError withTagAndUnshareFolderError(Tag tag, UnshareFolderError unshareFolderError) {
        JobError jobError = new JobError();
        jobError._tag = tag;
        jobError.unshareFolderErrorValue = unshareFolderError;
        return jobError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof JobError)) {
            JobError jobError = (JobError) obj;
            Tag tag = this._tag;
            if (tag == jobError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$JobError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    UnshareFolderError unshareFolderError = this.unshareFolderErrorValue;
                    UnshareFolderError unshareFolderError2 = jobError.unshareFolderErrorValue;
                    if (unshareFolderError == unshareFolderError2 || unshareFolderError.equals(unshareFolderError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    RemoveFolderMemberError removeFolderMemberError = this.removeFolderMemberErrorValue;
                    RemoveFolderMemberError removeFolderMemberError2 = jobError.removeFolderMemberErrorValue;
                    if (removeFolderMemberError == removeFolderMemberError2 || removeFolderMemberError.equals(removeFolderMemberError2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    RelinquishFolderMembershipError relinquishFolderMembershipError = this.relinquishFolderMembershipErrorValue;
                    RelinquishFolderMembershipError relinquishFolderMembershipError2 = jobError.relinquishFolderMembershipErrorValue;
                    if (relinquishFolderMembershipError == relinquishFolderMembershipError2 || relinquishFolderMembershipError.equals(relinquishFolderMembershipError2)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public RelinquishFolderMembershipError getRelinquishFolderMembershipErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.RELINQUISH_FOLDER_MEMBERSHIP_ERROR) {
            return this.relinquishFolderMembershipErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.RELINQUISH_FOLDER_MEMBERSHIP_ERROR, but was Tag.");
        return null;
    }

    public RemoveFolderMemberError getRemoveFolderMemberErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.REMOVE_FOLDER_MEMBER_ERROR) {
            return this.removeFolderMemberErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.REMOVE_FOLDER_MEMBER_ERROR, but was Tag.");
        return null;
    }

    public UnshareFolderError getUnshareFolderErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.UNSHARE_FOLDER_ERROR) {
            return this.unshareFolderErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.UNSHARE_FOLDER_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.unshareFolderErrorValue, this.removeFolderMemberErrorValue, this.relinquishFolderMembershipErrorValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isRelinquishFolderMembershipError() {
        return this._tag == Tag.RELINQUISH_FOLDER_MEMBERSHIP_ERROR;
    }

    public boolean isRemoveFolderMemberError() {
        return this._tag == Tag.REMOVE_FOLDER_MEMBER_ERROR;
    }

    public boolean isUnshareFolderError() {
        return this._tag == Tag.UNSHARE_FOLDER_ERROR;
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
