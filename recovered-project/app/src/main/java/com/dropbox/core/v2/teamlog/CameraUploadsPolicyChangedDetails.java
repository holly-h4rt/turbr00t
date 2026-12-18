package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.CameraUploadsPolicy;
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
public class CameraUploadsPolicyChangedDetails {
    protected final CameraUploadsPolicy newValue;
    protected final CameraUploadsPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<CameraUploadsPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public CameraUploadsPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            CameraUploadsPolicyChangedDetails cameraUploadsPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                CameraUploadsPolicy cameraUploadsPolicy = null;
                CameraUploadsPolicy cameraUploadsPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        cameraUploadsPolicy = CameraUploadsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        cameraUploadsPolicy2 = CameraUploadsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (cameraUploadsPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (cameraUploadsPolicy2 != null) {
                        cameraUploadsPolicyChangedDetails = new CameraUploadsPolicyChangedDetails(cameraUploadsPolicy, cameraUploadsPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(cameraUploadsPolicyChangedDetails, cameraUploadsPolicyChangedDetails.toStringMultiline());
                        return cameraUploadsPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return cameraUploadsPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(CameraUploadsPolicyChangedDetails cameraUploadsPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            CameraUploadsPolicy.Serializer serializer = CameraUploadsPolicy.Serializer.INSTANCE;
            serializer.serialize(cameraUploadsPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(cameraUploadsPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public CameraUploadsPolicyChangedDetails(CameraUploadsPolicy cameraUploadsPolicy, CameraUploadsPolicy cameraUploadsPolicy2) {
        if (cameraUploadsPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = cameraUploadsPolicy;
        if (cameraUploadsPolicy2 != null) {
            this.previousValue = cameraUploadsPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        CameraUploadsPolicyChangedDetails cameraUploadsPolicyChangedDetails;
        CameraUploadsPolicy cameraUploadsPolicy;
        CameraUploadsPolicy cameraUploadsPolicy2;
        CameraUploadsPolicy cameraUploadsPolicy3;
        CameraUploadsPolicy cameraUploadsPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((cameraUploadsPolicy = this.newValue) == (cameraUploadsPolicy2 = (cameraUploadsPolicyChangedDetails = (CameraUploadsPolicyChangedDetails) obj).newValue) || cameraUploadsPolicy.equals(cameraUploadsPolicy2)) && ((cameraUploadsPolicy3 = this.previousValue) == (cameraUploadsPolicy4 = cameraUploadsPolicyChangedDetails.previousValue) || cameraUploadsPolicy3.equals(cameraUploadsPolicy4));
        }
        return true;
    }

    public CameraUploadsPolicy getNewValue() {
        return this.newValue;
    }

    public CameraUploadsPolicy getPreviousValue() {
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
