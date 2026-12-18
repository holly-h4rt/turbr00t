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
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class OrganizationDetails {
    protected final String organization;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<OrganizationDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public OrganizationDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            OrganizationDetails organizationDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("organization", f61Var)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    organizationDetails = new OrganizationDetails(str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(organizationDetails, organizationDetails.toStringMultiline());
                    return organizationDetails;
                }
                m5288 = "Required field \"organization\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return organizationDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(OrganizationDetails organizationDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("organization");
            StoneSerializers.string().serialize((StoneSerializer<String>) organizationDetails.organization, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public OrganizationDetails(String str) {
        if (str != null) {
            this.organization = str;
        } else {
            jk.m6316("Required value for 'organization' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.organization) == (str2 = ((OrganizationDetails) obj).organization) || str.equals(str2));
        }
        return true;
    }

    public String getOrganization() {
        return this.organization;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.organization});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
