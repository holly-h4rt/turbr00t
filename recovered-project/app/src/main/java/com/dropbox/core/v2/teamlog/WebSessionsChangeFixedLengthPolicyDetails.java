package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.WebSessionsFixedLengthPolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class WebSessionsChangeFixedLengthPolicyDetails {
    protected final WebSessionsFixedLengthPolicy newValue;
    protected final WebSessionsFixedLengthPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected WebSessionsFixedLengthPolicy newValue = null;
        protected WebSessionsFixedLengthPolicy previousValue = null;

        public WebSessionsChangeFixedLengthPolicyDetails build() {
            return new WebSessionsChangeFixedLengthPolicyDetails(this.newValue, this.previousValue);
        }

        public Builder withNewValue(WebSessionsFixedLengthPolicy webSessionsFixedLengthPolicy) {
            this.newValue = webSessionsFixedLengthPolicy;
            return this;
        }

        public Builder withPreviousValue(WebSessionsFixedLengthPolicy webSessionsFixedLengthPolicy) {
            this.previousValue = webSessionsFixedLengthPolicy;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<WebSessionsChangeFixedLengthPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public WebSessionsChangeFixedLengthPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            WebSessionsFixedLengthPolicy webSessionsFixedLengthPolicy = null;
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
            WebSessionsFixedLengthPolicy webSessionsFixedLengthPolicy2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("new_value".equals(mo4081)) {
                    webSessionsFixedLengthPolicy = (WebSessionsFixedLengthPolicy) StoneSerializers.nullable(WebSessionsFixedLengthPolicy.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("previous_value".equals(mo4081)) {
                    webSessionsFixedLengthPolicy2 = (WebSessionsFixedLengthPolicy) StoneSerializers.nullable(WebSessionsFixedLengthPolicy.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            WebSessionsChangeFixedLengthPolicyDetails webSessionsChangeFixedLengthPolicyDetails = new WebSessionsChangeFixedLengthPolicyDetails(webSessionsFixedLengthPolicy, webSessionsFixedLengthPolicy2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(webSessionsChangeFixedLengthPolicyDetails, webSessionsChangeFixedLengthPolicyDetails.toStringMultiline());
            return webSessionsChangeFixedLengthPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(WebSessionsChangeFixedLengthPolicyDetails webSessionsChangeFixedLengthPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (webSessionsChangeFixedLengthPolicyDetails.newValue != null) {
                w51Var.mo5803("new_value");
                StoneSerializers.nullable(WebSessionsFixedLengthPolicy.Serializer.INSTANCE).serialize((StoneSerializer) webSessionsChangeFixedLengthPolicyDetails.newValue, w51Var);
            }
            if (webSessionsChangeFixedLengthPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(WebSessionsFixedLengthPolicy.Serializer.INSTANCE).serialize((StoneSerializer) webSessionsChangeFixedLengthPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public WebSessionsChangeFixedLengthPolicyDetails() {
        this(null, null);
    }

    public WebSessionsChangeFixedLengthPolicyDetails(WebSessionsFixedLengthPolicy webSessionsFixedLengthPolicy, WebSessionsFixedLengthPolicy webSessionsFixedLengthPolicy2) {
        this.newValue = webSessionsFixedLengthPolicy;
        this.previousValue = webSessionsFixedLengthPolicy2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        WebSessionsChangeFixedLengthPolicyDetails webSessionsChangeFixedLengthPolicyDetails;
        WebSessionsFixedLengthPolicy webSessionsFixedLengthPolicy;
        WebSessionsFixedLengthPolicy webSessionsFixedLengthPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((webSessionsFixedLengthPolicy = this.newValue) == (webSessionsFixedLengthPolicy2 = (webSessionsChangeFixedLengthPolicyDetails = (WebSessionsChangeFixedLengthPolicyDetails) obj).newValue) || (webSessionsFixedLengthPolicy != null && webSessionsFixedLengthPolicy.equals(webSessionsFixedLengthPolicy2)))) {
            WebSessionsFixedLengthPolicy webSessionsFixedLengthPolicy3 = this.previousValue;
            WebSessionsFixedLengthPolicy webSessionsFixedLengthPolicy4 = webSessionsChangeFixedLengthPolicyDetails.previousValue;
            if (webSessionsFixedLengthPolicy3 == webSessionsFixedLengthPolicy4) {
                return true;
            }
            if (webSessionsFixedLengthPolicy3 != null && webSessionsFixedLengthPolicy3.equals(webSessionsFixedLengthPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public WebSessionsFixedLengthPolicy getNewValue() {
        return this.newValue;
    }

    public WebSessionsFixedLengthPolicy getPreviousValue() {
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
