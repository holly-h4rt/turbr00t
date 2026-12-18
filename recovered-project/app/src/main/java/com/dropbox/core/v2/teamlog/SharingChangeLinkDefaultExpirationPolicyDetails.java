package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DefaultLinkExpirationDaysPolicy;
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
public class SharingChangeLinkDefaultExpirationPolicyDetails {
    protected final DefaultLinkExpirationDaysPolicy newValue;
    protected final DefaultLinkExpirationDaysPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharingChangeLinkDefaultExpirationPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharingChangeLinkDefaultExpirationPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharingChangeLinkDefaultExpirationPolicyDetails sharingChangeLinkDefaultExpirationPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy = null;
                DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        defaultLinkExpirationDaysPolicy = DefaultLinkExpirationDaysPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        defaultLinkExpirationDaysPolicy2 = (DefaultLinkExpirationDaysPolicy) StoneSerializers.nullable(DefaultLinkExpirationDaysPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (defaultLinkExpirationDaysPolicy != null) {
                    sharingChangeLinkDefaultExpirationPolicyDetails = new SharingChangeLinkDefaultExpirationPolicyDetails(defaultLinkExpirationDaysPolicy, defaultLinkExpirationDaysPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharingChangeLinkDefaultExpirationPolicyDetails, sharingChangeLinkDefaultExpirationPolicyDetails.toStringMultiline());
                    return sharingChangeLinkDefaultExpirationPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharingChangeLinkDefaultExpirationPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharingChangeLinkDefaultExpirationPolicyDetails sharingChangeLinkDefaultExpirationPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            DefaultLinkExpirationDaysPolicy.Serializer serializer = DefaultLinkExpirationDaysPolicy.Serializer.INSTANCE;
            serializer.serialize(sharingChangeLinkDefaultExpirationPolicyDetails.newValue, w51Var);
            if (sharingChangeLinkDefaultExpirationPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharingChangeLinkDefaultExpirationPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharingChangeLinkDefaultExpirationPolicyDetails(DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy) {
        this(defaultLinkExpirationDaysPolicy, null);
    }

    public SharingChangeLinkDefaultExpirationPolicyDetails(DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy, DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy2) {
        if (defaultLinkExpirationDaysPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = defaultLinkExpirationDaysPolicy;
        this.previousValue = defaultLinkExpirationDaysPolicy2;
    }

    public boolean equals(Object obj) {
        SharingChangeLinkDefaultExpirationPolicyDetails sharingChangeLinkDefaultExpirationPolicyDetails;
        DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy;
        DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((defaultLinkExpirationDaysPolicy = this.newValue) == (defaultLinkExpirationDaysPolicy2 = (sharingChangeLinkDefaultExpirationPolicyDetails = (SharingChangeLinkDefaultExpirationPolicyDetails) obj).newValue) || defaultLinkExpirationDaysPolicy.equals(defaultLinkExpirationDaysPolicy2))) {
            DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy3 = this.previousValue;
            DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy4 = sharingChangeLinkDefaultExpirationPolicyDetails.previousValue;
            if (defaultLinkExpirationDaysPolicy3 == defaultLinkExpirationDaysPolicy4) {
                return true;
            }
            if (defaultLinkExpirationDaysPolicy3 != null && defaultLinkExpirationDaysPolicy3.equals(defaultLinkExpirationDaysPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public DefaultLinkExpirationDaysPolicy getNewValue() {
        return this.newValue;
    }

    public DefaultLinkExpirationDaysPolicy getPreviousValue() {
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
