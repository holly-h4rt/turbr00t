package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.NetworkControlPolicy;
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
public class NetworkControlChangePolicyDetails {
    protected final NetworkControlPolicy newValue;
    protected final NetworkControlPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<NetworkControlChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public NetworkControlChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            NetworkControlChangePolicyDetails networkControlChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                NetworkControlPolicy networkControlPolicy = null;
                NetworkControlPolicy networkControlPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        networkControlPolicy = NetworkControlPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        networkControlPolicy2 = (NetworkControlPolicy) StoneSerializers.nullable(NetworkControlPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (networkControlPolicy != null) {
                    networkControlChangePolicyDetails = new NetworkControlChangePolicyDetails(networkControlPolicy, networkControlPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(networkControlChangePolicyDetails, networkControlChangePolicyDetails.toStringMultiline());
                    return networkControlChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return networkControlChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(NetworkControlChangePolicyDetails networkControlChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            NetworkControlPolicy.Serializer serializer = NetworkControlPolicy.Serializer.INSTANCE;
            serializer.serialize(networkControlChangePolicyDetails.newValue, w51Var);
            if (networkControlChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) networkControlChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public NetworkControlChangePolicyDetails(NetworkControlPolicy networkControlPolicy) {
        this(networkControlPolicy, null);
    }

    public NetworkControlChangePolicyDetails(NetworkControlPolicy networkControlPolicy, NetworkControlPolicy networkControlPolicy2) {
        if (networkControlPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = networkControlPolicy;
        this.previousValue = networkControlPolicy2;
    }

    public boolean equals(Object obj) {
        NetworkControlChangePolicyDetails networkControlChangePolicyDetails;
        NetworkControlPolicy networkControlPolicy;
        NetworkControlPolicy networkControlPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((networkControlPolicy = this.newValue) == (networkControlPolicy2 = (networkControlChangePolicyDetails = (NetworkControlChangePolicyDetails) obj).newValue) || networkControlPolicy.equals(networkControlPolicy2))) {
            NetworkControlPolicy networkControlPolicy3 = this.previousValue;
            NetworkControlPolicy networkControlPolicy4 = networkControlChangePolicyDetails.previousValue;
            if (networkControlPolicy3 == networkControlPolicy4) {
                return true;
            }
            if (networkControlPolicy3 != null && networkControlPolicy3.equals(networkControlPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public NetworkControlPolicy getNewValue() {
        return this.newValue;
    }

    public NetworkControlPolicy getPreviousValue() {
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
