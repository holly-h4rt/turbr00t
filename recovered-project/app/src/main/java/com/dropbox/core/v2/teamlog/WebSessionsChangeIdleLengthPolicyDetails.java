package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.WebSessionsIdleLengthPolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class WebSessionsChangeIdleLengthPolicyDetails {
    protected final WebSessionsIdleLengthPolicy newValue;
    protected final WebSessionsIdleLengthPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected WebSessionsIdleLengthPolicy newValue = null;
        protected WebSessionsIdleLengthPolicy previousValue = null;

        public WebSessionsChangeIdleLengthPolicyDetails build() {
            return new WebSessionsChangeIdleLengthPolicyDetails(this.newValue, this.previousValue);
        }

        public Builder withNewValue(WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy) {
            this.newValue = webSessionsIdleLengthPolicy;
            return this;
        }

        public Builder withPreviousValue(WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy) {
            this.previousValue = webSessionsIdleLengthPolicy;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<WebSessionsChangeIdleLengthPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public WebSessionsChangeIdleLengthPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("new_value".equals(mo4081)) {
                    webSessionsIdleLengthPolicy = (WebSessionsIdleLengthPolicy) StoneSerializers.nullable(WebSessionsIdleLengthPolicy.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("previous_value".equals(mo4081)) {
                    webSessionsIdleLengthPolicy2 = (WebSessionsIdleLengthPolicy) StoneSerializers.nullable(WebSessionsIdleLengthPolicy.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            WebSessionsChangeIdleLengthPolicyDetails webSessionsChangeIdleLengthPolicyDetails = new WebSessionsChangeIdleLengthPolicyDetails(webSessionsIdleLengthPolicy, webSessionsIdleLengthPolicy2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(webSessionsChangeIdleLengthPolicyDetails, webSessionsChangeIdleLengthPolicyDetails.toStringMultiline());
            return webSessionsChangeIdleLengthPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(WebSessionsChangeIdleLengthPolicyDetails webSessionsChangeIdleLengthPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (webSessionsChangeIdleLengthPolicyDetails.newValue != null) {
                w51Var.mo5803("new_value");
                StoneSerializers.nullable(WebSessionsIdleLengthPolicy.Serializer.INSTANCE).serialize((StoneSerializer) webSessionsChangeIdleLengthPolicyDetails.newValue, w51Var);
            }
            if (webSessionsChangeIdleLengthPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(WebSessionsIdleLengthPolicy.Serializer.INSTANCE).serialize((StoneSerializer) webSessionsChangeIdleLengthPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public WebSessionsChangeIdleLengthPolicyDetails() {
        this(null, null);
    }

    public WebSessionsChangeIdleLengthPolicyDetails(WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy, WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy2) {
        this.newValue = webSessionsIdleLengthPolicy;
        this.previousValue = webSessionsIdleLengthPolicy2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        WebSessionsChangeIdleLengthPolicyDetails webSessionsChangeIdleLengthPolicyDetails;
        WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy;
        WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((webSessionsIdleLengthPolicy = this.newValue) == (webSessionsIdleLengthPolicy2 = (webSessionsChangeIdleLengthPolicyDetails = (WebSessionsChangeIdleLengthPolicyDetails) obj).newValue) || (webSessionsIdleLengthPolicy != null && webSessionsIdleLengthPolicy.equals(webSessionsIdleLengthPolicy2)))) {
            WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy3 = this.previousValue;
            WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy4 = webSessionsChangeIdleLengthPolicyDetails.previousValue;
            if (webSessionsIdleLengthPolicy3 == webSessionsIdleLengthPolicy4) {
                return true;
            }
            if (webSessionsIdleLengthPolicy3 != null && webSessionsIdleLengthPolicy3.equals(webSessionsIdleLengthPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public WebSessionsIdleLengthPolicy getNewValue() {
        return this.newValue;
    }

    public WebSessionsIdleLengthPolicy getPreviousValue() {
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
