package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.PassPolicy;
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
public class ViewerInfoPolicyChangedDetails {
    protected final PassPolicy newValue;
    protected final PassPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ViewerInfoPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ViewerInfoPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ViewerInfoPolicyChangedDetails viewerInfoPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PassPolicy passPolicy = null;
                PassPolicy passPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        passPolicy = PassPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        passPolicy2 = PassPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (passPolicy == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (passPolicy2 != null) {
                        viewerInfoPolicyChangedDetails = new ViewerInfoPolicyChangedDetails(passPolicy, passPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(viewerInfoPolicyChangedDetails, viewerInfoPolicyChangedDetails.toStringMultiline());
                        return viewerInfoPolicyChangedDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return viewerInfoPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ViewerInfoPolicyChangedDetails viewerInfoPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            PassPolicy.Serializer serializer = PassPolicy.Serializer.INSTANCE;
            serializer.serialize(viewerInfoPolicyChangedDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(viewerInfoPolicyChangedDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ViewerInfoPolicyChangedDetails(PassPolicy passPolicy, PassPolicy passPolicy2) {
        if (passPolicy == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = passPolicy;
        if (passPolicy2 != null) {
            this.newValue = passPolicy2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ViewerInfoPolicyChangedDetails viewerInfoPolicyChangedDetails;
        PassPolicy passPolicy;
        PassPolicy passPolicy2;
        PassPolicy passPolicy3;
        PassPolicy passPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((passPolicy = this.previousValue) == (passPolicy2 = (viewerInfoPolicyChangedDetails = (ViewerInfoPolicyChangedDetails) obj).previousValue) || passPolicy.equals(passPolicy2)) && ((passPolicy3 = this.newValue) == (passPolicy4 = viewerInfoPolicyChangedDetails.newValue) || passPolicy3.equals(passPolicy4));
        }
        return true;
    }

    public PassPolicy getNewValue() {
        return this.newValue;
    }

    public PassPolicy getPreviousValue() {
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
