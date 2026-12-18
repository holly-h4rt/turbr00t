package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FileCommentNotificationPolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FileChangeCommentSubscriptionDetails {
    protected final FileCommentNotificationPolicy newValue;
    protected final FileCommentNotificationPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileChangeCommentSubscriptionDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileChangeCommentSubscriptionDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileChangeCommentSubscriptionDetails fileChangeCommentSubscriptionDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FileCommentNotificationPolicy fileCommentNotificationPolicy = null;
                FileCommentNotificationPolicy fileCommentNotificationPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        fileCommentNotificationPolicy = FileCommentNotificationPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        fileCommentNotificationPolicy2 = (FileCommentNotificationPolicy) StoneSerializers.nullable(FileCommentNotificationPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fileCommentNotificationPolicy != null) {
                    fileChangeCommentSubscriptionDetails = new FileChangeCommentSubscriptionDetails(fileCommentNotificationPolicy, fileCommentNotificationPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(fileChangeCommentSubscriptionDetails, fileChangeCommentSubscriptionDetails.toStringMultiline());
                    return fileChangeCommentSubscriptionDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileChangeCommentSubscriptionDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileChangeCommentSubscriptionDetails fileChangeCommentSubscriptionDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            FileCommentNotificationPolicy.Serializer serializer = FileCommentNotificationPolicy.Serializer.INSTANCE;
            serializer.serialize(fileChangeCommentSubscriptionDetails.newValue, w51Var);
            if (fileChangeCommentSubscriptionDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) fileChangeCommentSubscriptionDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileChangeCommentSubscriptionDetails(FileCommentNotificationPolicy fileCommentNotificationPolicy) {
        this(fileCommentNotificationPolicy, null);
    }

    public FileChangeCommentSubscriptionDetails(FileCommentNotificationPolicy fileCommentNotificationPolicy, FileCommentNotificationPolicy fileCommentNotificationPolicy2) {
        if (fileCommentNotificationPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = fileCommentNotificationPolicy;
        this.previousValue = fileCommentNotificationPolicy2;
    }

    public boolean equals(Object obj) {
        FileChangeCommentSubscriptionDetails fileChangeCommentSubscriptionDetails;
        FileCommentNotificationPolicy fileCommentNotificationPolicy;
        FileCommentNotificationPolicy fileCommentNotificationPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((fileCommentNotificationPolicy = this.newValue) == (fileCommentNotificationPolicy2 = (fileChangeCommentSubscriptionDetails = (FileChangeCommentSubscriptionDetails) obj).newValue) || fileCommentNotificationPolicy.equals(fileCommentNotificationPolicy2))) {
            FileCommentNotificationPolicy fileCommentNotificationPolicy3 = this.previousValue;
            FileCommentNotificationPolicy fileCommentNotificationPolicy4 = fileChangeCommentSubscriptionDetails.previousValue;
            if (fileCommentNotificationPolicy3 == fileCommentNotificationPolicy4) {
                return true;
            }
            if (fileCommentNotificationPolicy3 != null && fileCommentNotificationPolicy3.equals(fileCommentNotificationPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public FileCommentNotificationPolicy getNewValue() {
        return this.newValue;
    }

    public FileCommentNotificationPolicy getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
