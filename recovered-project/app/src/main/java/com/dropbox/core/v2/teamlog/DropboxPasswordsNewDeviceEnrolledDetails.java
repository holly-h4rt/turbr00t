package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
public class DropboxPasswordsNewDeviceEnrolledDetails {
    protected final boolean isFirstDevice;
    protected final String platform;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DropboxPasswordsNewDeviceEnrolledDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DropboxPasswordsNewDeviceEnrolledDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DropboxPasswordsNewDeviceEnrolledDetails dropboxPasswordsNewDeviceEnrolledDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("is_first_device".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("platform".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (bool == null) {
                    m5288 = "Required field \"is_first_device\" missing.";
                } else {
                    if (str2 != null) {
                        dropboxPasswordsNewDeviceEnrolledDetails = new DropboxPasswordsNewDeviceEnrolledDetails(bool.booleanValue(), str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(dropboxPasswordsNewDeviceEnrolledDetails, dropboxPasswordsNewDeviceEnrolledDetails.toStringMultiline());
                        return dropboxPasswordsNewDeviceEnrolledDetails;
                    }
                    m5288 = "Required field \"platform\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return dropboxPasswordsNewDeviceEnrolledDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DropboxPasswordsNewDeviceEnrolledDetails dropboxPasswordsNewDeviceEnrolledDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("is_first_device");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(dropboxPasswordsNewDeviceEnrolledDetails.isFirstDevice), w51Var);
            w51Var.mo5803("platform");
            StoneSerializers.string().serialize((StoneSerializer<String>) dropboxPasswordsNewDeviceEnrolledDetails.platform, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DropboxPasswordsNewDeviceEnrolledDetails(boolean z, String str) {
        this.isFirstDevice = z;
        if (str != null) {
            this.platform = str;
        } else {
            jk.m6316("Required value for 'platform' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            DropboxPasswordsNewDeviceEnrolledDetails dropboxPasswordsNewDeviceEnrolledDetails = (DropboxPasswordsNewDeviceEnrolledDetails) obj;
            if (this.isFirstDevice == dropboxPasswordsNewDeviceEnrolledDetails.isFirstDevice && ((str = this.platform) == (str2 = dropboxPasswordsNewDeviceEnrolledDetails.platform) || str.equals(str2))) {
                return true;
            }
        }
        return false;
    }

    public boolean getIsFirstDevice() {
        return this.isFirstDevice;
    }

    public String getPlatform() {
        return this.platform;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.isFirstDevice), this.platform});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
