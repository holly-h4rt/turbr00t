package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DownloadPolicyType;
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
public class SharedContentChangeDownloadsPolicyDetails {
    protected final DownloadPolicyType newValue;
    protected final DownloadPolicyType previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentChangeDownloadsPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentChangeDownloadsPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedContentChangeDownloadsPolicyDetails sharedContentChangeDownloadsPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                DownloadPolicyType downloadPolicyType = null;
                DownloadPolicyType downloadPolicyType2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        downloadPolicyType = DownloadPolicyType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        downloadPolicyType2 = (DownloadPolicyType) StoneSerializers.nullable(DownloadPolicyType.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (downloadPolicyType != null) {
                    sharedContentChangeDownloadsPolicyDetails = new SharedContentChangeDownloadsPolicyDetails(downloadPolicyType, downloadPolicyType2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedContentChangeDownloadsPolicyDetails, sharedContentChangeDownloadsPolicyDetails.toStringMultiline());
                    return sharedContentChangeDownloadsPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedContentChangeDownloadsPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentChangeDownloadsPolicyDetails sharedContentChangeDownloadsPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            DownloadPolicyType.Serializer serializer = DownloadPolicyType.Serializer.INSTANCE;
            serializer.serialize(sharedContentChangeDownloadsPolicyDetails.newValue, w51Var);
            if (sharedContentChangeDownloadsPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharedContentChangeDownloadsPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentChangeDownloadsPolicyDetails(DownloadPolicyType downloadPolicyType) {
        this(downloadPolicyType, null);
    }

    public SharedContentChangeDownloadsPolicyDetails(DownloadPolicyType downloadPolicyType, DownloadPolicyType downloadPolicyType2) {
        if (downloadPolicyType == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = downloadPolicyType;
        this.previousValue = downloadPolicyType2;
    }

    public boolean equals(Object obj) {
        SharedContentChangeDownloadsPolicyDetails sharedContentChangeDownloadsPolicyDetails;
        DownloadPolicyType downloadPolicyType;
        DownloadPolicyType downloadPolicyType2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((downloadPolicyType = this.newValue) == (downloadPolicyType2 = (sharedContentChangeDownloadsPolicyDetails = (SharedContentChangeDownloadsPolicyDetails) obj).newValue) || downloadPolicyType.equals(downloadPolicyType2))) {
            DownloadPolicyType downloadPolicyType3 = this.previousValue;
            DownloadPolicyType downloadPolicyType4 = sharedContentChangeDownloadsPolicyDetails.previousValue;
            if (downloadPolicyType3 == downloadPolicyType4) {
                return true;
            }
            if (downloadPolicyType3 != null && downloadPolicyType3.equals(downloadPolicyType4)) {
                return true;
            }
        }
        return false;
    }

    public DownloadPolicyType getNewValue() {
        return this.newValue;
    }

    public DownloadPolicyType getPreviousValue() {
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
