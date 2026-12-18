package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SsoChangeLogoutUrlDetails {
    protected final String newValue;
    protected final String previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String previousValue = null;
        protected String newValue = null;

        public SsoChangeLogoutUrlDetails build() {
            return new SsoChangeLogoutUrlDetails(this.previousValue, this.newValue);
        }

        public Builder withNewValue(String str) {
            this.newValue = str;
            return this;
        }

        public Builder withPreviousValue(String str) {
            this.previousValue = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SsoChangeLogoutUrlDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SsoChangeLogoutUrlDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String str2 = null;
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
            String str3 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("previous_value".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("new_value".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SsoChangeLogoutUrlDetails ssoChangeLogoutUrlDetails = new SsoChangeLogoutUrlDetails(str2, str3);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(ssoChangeLogoutUrlDetails, ssoChangeLogoutUrlDetails.toStringMultiline());
            return ssoChangeLogoutUrlDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SsoChangeLogoutUrlDetails ssoChangeLogoutUrlDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (ssoChangeLogoutUrlDetails.previousValue != null) {
                zw1.m10447("previous_value", w51Var).serialize((StoneSerializer) ssoChangeLogoutUrlDetails.previousValue, w51Var);
            }
            if (ssoChangeLogoutUrlDetails.newValue != null) {
                zw1.m10447("new_value", w51Var).serialize((StoneSerializer) ssoChangeLogoutUrlDetails.newValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SsoChangeLogoutUrlDetails() {
        this(null, null);
    }

    public SsoChangeLogoutUrlDetails(String str, String str2) {
        this.previousValue = str;
        this.newValue = str2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        SsoChangeLogoutUrlDetails ssoChangeLogoutUrlDetails;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.previousValue) == (str2 = (ssoChangeLogoutUrlDetails = (SsoChangeLogoutUrlDetails) obj).previousValue) || (str != null && str.equals(str2)))) {
            String str3 = this.newValue;
            String str4 = ssoChangeLogoutUrlDetails.newValue;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getNewValue() {
        return this.newValue;
    }

    public String getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
