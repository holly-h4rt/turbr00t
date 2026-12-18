package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FailureDetailsLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class EmmErrorDetails {
    protected final FailureDetailsLogInfo errorDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<EmmErrorDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public EmmErrorDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            EmmErrorDetails emmErrorDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FailureDetailsLogInfo failureDetailsLogInfo = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("error_details", f61Var)) {
                        failureDetailsLogInfo = FailureDetailsLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (failureDetailsLogInfo != null) {
                    emmErrorDetails = new EmmErrorDetails(failureDetailsLogInfo);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(emmErrorDetails, emmErrorDetails.toStringMultiline());
                    return emmErrorDetails;
                }
                m5288 = "Required field \"error_details\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return emmErrorDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(EmmErrorDetails emmErrorDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("error_details");
            FailureDetailsLogInfo.Serializer.INSTANCE.serialize((FailureDetailsLogInfo.Serializer) emmErrorDetails.errorDetails, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public EmmErrorDetails(FailureDetailsLogInfo failureDetailsLogInfo) {
        if (failureDetailsLogInfo != null) {
            this.errorDetails = failureDetailsLogInfo;
        } else {
            jk.m6316("Required value for 'errorDetails' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        FailureDetailsLogInfo failureDetailsLogInfo;
        FailureDetailsLogInfo failureDetailsLogInfo2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((failureDetailsLogInfo = this.errorDetails) == (failureDetailsLogInfo2 = ((EmmErrorDetails) obj).errorDetails) || failureDetailsLogInfo.equals(failureDetailsLogInfo2));
        }
        return true;
    }

    public FailureDetailsLogInfo getErrorDetails() {
        return this.errorDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.errorDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
