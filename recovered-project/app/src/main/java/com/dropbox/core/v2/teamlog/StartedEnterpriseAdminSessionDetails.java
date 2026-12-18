package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FedExtraDetails;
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
public class StartedEnterpriseAdminSessionDetails {
    protected final FedExtraDetails federationExtraDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<StartedEnterpriseAdminSessionDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public StartedEnterpriseAdminSessionDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            StartedEnterpriseAdminSessionDetails startedEnterpriseAdminSessionDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FedExtraDetails fedExtraDetails = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("federation_extra_details", f61Var)) {
                        fedExtraDetails = FedExtraDetails.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fedExtraDetails != null) {
                    startedEnterpriseAdminSessionDetails = new StartedEnterpriseAdminSessionDetails(fedExtraDetails);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(startedEnterpriseAdminSessionDetails, startedEnterpriseAdminSessionDetails.toStringMultiline());
                    return startedEnterpriseAdminSessionDetails;
                }
                m5288 = "Required field \"federation_extra_details\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return startedEnterpriseAdminSessionDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(StartedEnterpriseAdminSessionDetails startedEnterpriseAdminSessionDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("federation_extra_details");
            FedExtraDetails.Serializer.INSTANCE.serialize(startedEnterpriseAdminSessionDetails.federationExtraDetails, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public StartedEnterpriseAdminSessionDetails(FedExtraDetails fedExtraDetails) {
        if (fedExtraDetails != null) {
            this.federationExtraDetails = fedExtraDetails;
        } else {
            jk.m6316("Required value for 'federationExtraDetails' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        FedExtraDetails fedExtraDetails;
        FedExtraDetails fedExtraDetails2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((fedExtraDetails = this.federationExtraDetails) == (fedExtraDetails2 = ((StartedEnterpriseAdminSessionDetails) obj).federationExtraDetails) || fedExtraDetails.equals(fedExtraDetails2));
        }
        return true;
    }

    public FedExtraDetails getFederationExtraDetails() {
        return this.federationExtraDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.federationExtraDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
