package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ContentPermanentDeletePolicy;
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
public class PermanentDeleteChangePolicyDetails {
    protected final ContentPermanentDeletePolicy newValue;
    protected final ContentPermanentDeletePolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PermanentDeleteChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PermanentDeleteChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PermanentDeleteChangePolicyDetails permanentDeleteChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ContentPermanentDeletePolicy contentPermanentDeletePolicy = null;
                ContentPermanentDeletePolicy contentPermanentDeletePolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        contentPermanentDeletePolicy = ContentPermanentDeletePolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        contentPermanentDeletePolicy2 = (ContentPermanentDeletePolicy) StoneSerializers.nullable(ContentPermanentDeletePolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (contentPermanentDeletePolicy != null) {
                    permanentDeleteChangePolicyDetails = new PermanentDeleteChangePolicyDetails(contentPermanentDeletePolicy, contentPermanentDeletePolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(permanentDeleteChangePolicyDetails, permanentDeleteChangePolicyDetails.toStringMultiline());
                    return permanentDeleteChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return permanentDeleteChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PermanentDeleteChangePolicyDetails permanentDeleteChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            ContentPermanentDeletePolicy.Serializer serializer = ContentPermanentDeletePolicy.Serializer.INSTANCE;
            serializer.serialize(permanentDeleteChangePolicyDetails.newValue, w51Var);
            if (permanentDeleteChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) permanentDeleteChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PermanentDeleteChangePolicyDetails(ContentPermanentDeletePolicy contentPermanentDeletePolicy) {
        this(contentPermanentDeletePolicy, null);
    }

    public PermanentDeleteChangePolicyDetails(ContentPermanentDeletePolicy contentPermanentDeletePolicy, ContentPermanentDeletePolicy contentPermanentDeletePolicy2) {
        if (contentPermanentDeletePolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = contentPermanentDeletePolicy;
        this.previousValue = contentPermanentDeletePolicy2;
    }

    public boolean equals(Object obj) {
        PermanentDeleteChangePolicyDetails permanentDeleteChangePolicyDetails;
        ContentPermanentDeletePolicy contentPermanentDeletePolicy;
        ContentPermanentDeletePolicy contentPermanentDeletePolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((contentPermanentDeletePolicy = this.newValue) == (contentPermanentDeletePolicy2 = (permanentDeleteChangePolicyDetails = (PermanentDeleteChangePolicyDetails) obj).newValue) || contentPermanentDeletePolicy.equals(contentPermanentDeletePolicy2))) {
            ContentPermanentDeletePolicy contentPermanentDeletePolicy3 = this.previousValue;
            ContentPermanentDeletePolicy contentPermanentDeletePolicy4 = permanentDeleteChangePolicyDetails.previousValue;
            if (contentPermanentDeletePolicy3 == contentPermanentDeletePolicy4) {
                return true;
            }
            if (contentPermanentDeletePolicy3 != null && contentPermanentDeletePolicy3.equals(contentPermanentDeletePolicy4)) {
                return true;
            }
        }
        return false;
    }

    public ContentPermanentDeletePolicy getNewValue() {
        return this.newValue;
    }

    public ContentPermanentDeletePolicy getPreviousValue() {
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
