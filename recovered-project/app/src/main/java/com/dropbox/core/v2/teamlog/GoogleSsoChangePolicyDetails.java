package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.GoogleSsoPolicy;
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
public class GoogleSsoChangePolicyDetails {
    protected final GoogleSsoPolicy newValue;
    protected final GoogleSsoPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GoogleSsoChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GoogleSsoChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GoogleSsoChangePolicyDetails googleSsoChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                GoogleSsoPolicy googleSsoPolicy = null;
                GoogleSsoPolicy googleSsoPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        googleSsoPolicy = GoogleSsoPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        googleSsoPolicy2 = (GoogleSsoPolicy) StoneSerializers.nullable(GoogleSsoPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (googleSsoPolicy != null) {
                    googleSsoChangePolicyDetails = new GoogleSsoChangePolicyDetails(googleSsoPolicy, googleSsoPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(googleSsoChangePolicyDetails, googleSsoChangePolicyDetails.toStringMultiline());
                    return googleSsoChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return googleSsoChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GoogleSsoChangePolicyDetails googleSsoChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            GoogleSsoPolicy.Serializer serializer = GoogleSsoPolicy.Serializer.INSTANCE;
            serializer.serialize(googleSsoChangePolicyDetails.newValue, w51Var);
            if (googleSsoChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) googleSsoChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GoogleSsoChangePolicyDetails(GoogleSsoPolicy googleSsoPolicy) {
        this(googleSsoPolicy, null);
    }

    public GoogleSsoChangePolicyDetails(GoogleSsoPolicy googleSsoPolicy, GoogleSsoPolicy googleSsoPolicy2) {
        if (googleSsoPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = googleSsoPolicy;
        this.previousValue = googleSsoPolicy2;
    }

    public boolean equals(Object obj) {
        GoogleSsoChangePolicyDetails googleSsoChangePolicyDetails;
        GoogleSsoPolicy googleSsoPolicy;
        GoogleSsoPolicy googleSsoPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((googleSsoPolicy = this.newValue) == (googleSsoPolicy2 = (googleSsoChangePolicyDetails = (GoogleSsoChangePolicyDetails) obj).newValue) || googleSsoPolicy.equals(googleSsoPolicy2))) {
            GoogleSsoPolicy googleSsoPolicy3 = this.previousValue;
            GoogleSsoPolicy googleSsoPolicy4 = googleSsoChangePolicyDetails.previousValue;
            if (googleSsoPolicy3 == googleSsoPolicy4) {
                return true;
            }
            if (googleSsoPolicy3 != null && googleSsoPolicy3.equals(googleSsoPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public GoogleSsoPolicy getNewValue() {
        return this.newValue;
    }

    public GoogleSsoPolicy getPreviousValue() {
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
