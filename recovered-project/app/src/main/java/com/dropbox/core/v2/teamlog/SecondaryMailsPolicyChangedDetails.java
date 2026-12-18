package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.SecondaryMailsPolicy;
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
public class SecondaryMailsPolicyChangedDetails {
    protected final SecondaryMailsPolicy newValue;
    protected final SecondaryMailsPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SecondaryMailsPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SecondaryMailsPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SecondaryMailsPolicyChangedDetails secondaryMailsPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SecondaryMailsPolicy secondaryMailsPolicy = null;
                SecondaryMailsPolicy secondaryMailsPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        secondaryMailsPolicy = SecondaryMailsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        secondaryMailsPolicy2 = SecondaryMailsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (secondaryMailsPolicy == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (secondaryMailsPolicy2 != null) {
                        secondaryMailsPolicyChangedDetails = new SecondaryMailsPolicyChangedDetails(secondaryMailsPolicy, secondaryMailsPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(secondaryMailsPolicyChangedDetails, secondaryMailsPolicyChangedDetails.toStringMultiline());
                        return secondaryMailsPolicyChangedDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return secondaryMailsPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SecondaryMailsPolicyChangedDetails secondaryMailsPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            SecondaryMailsPolicy.Serializer serializer = SecondaryMailsPolicy.Serializer.INSTANCE;
            serializer.serialize(secondaryMailsPolicyChangedDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(secondaryMailsPolicyChangedDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SecondaryMailsPolicyChangedDetails(SecondaryMailsPolicy secondaryMailsPolicy, SecondaryMailsPolicy secondaryMailsPolicy2) {
        if (secondaryMailsPolicy == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = secondaryMailsPolicy;
        if (secondaryMailsPolicy2 != null) {
            this.newValue = secondaryMailsPolicy2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SecondaryMailsPolicyChangedDetails secondaryMailsPolicyChangedDetails;
        SecondaryMailsPolicy secondaryMailsPolicy;
        SecondaryMailsPolicy secondaryMailsPolicy2;
        SecondaryMailsPolicy secondaryMailsPolicy3;
        SecondaryMailsPolicy secondaryMailsPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((secondaryMailsPolicy = this.previousValue) == (secondaryMailsPolicy2 = (secondaryMailsPolicyChangedDetails = (SecondaryMailsPolicyChangedDetails) obj).previousValue) || secondaryMailsPolicy.equals(secondaryMailsPolicy2)) && ((secondaryMailsPolicy3 = this.newValue) == (secondaryMailsPolicy4 = secondaryMailsPolicyChangedDetails.newValue) || secondaryMailsPolicy3.equals(secondaryMailsPolicy4));
        }
        return true;
    }

    public SecondaryMailsPolicy getNewValue() {
        return this.newValue;
    }

    public SecondaryMailsPolicy getPreviousValue() {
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
