package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.LinkAudience;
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
public class SharedContentChangeLinkAudienceDetails {
    protected final LinkAudience newValue;
    protected final LinkAudience previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentChangeLinkAudienceDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentChangeLinkAudienceDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedContentChangeLinkAudienceDetails sharedContentChangeLinkAudienceDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                LinkAudience linkAudience = null;
                LinkAudience linkAudience2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        linkAudience = LinkAudience.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        linkAudience2 = (LinkAudience) StoneSerializers.nullable(LinkAudience.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (linkAudience != null) {
                    sharedContentChangeLinkAudienceDetails = new SharedContentChangeLinkAudienceDetails(linkAudience, linkAudience2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedContentChangeLinkAudienceDetails, sharedContentChangeLinkAudienceDetails.toStringMultiline());
                    return sharedContentChangeLinkAudienceDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedContentChangeLinkAudienceDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentChangeLinkAudienceDetails sharedContentChangeLinkAudienceDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            LinkAudience.Serializer serializer = LinkAudience.Serializer.INSTANCE;
            serializer.serialize(sharedContentChangeLinkAudienceDetails.newValue, w51Var);
            if (sharedContentChangeLinkAudienceDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharedContentChangeLinkAudienceDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentChangeLinkAudienceDetails(LinkAudience linkAudience) {
        this(linkAudience, null);
    }

    public SharedContentChangeLinkAudienceDetails(LinkAudience linkAudience, LinkAudience linkAudience2) {
        if (linkAudience == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = linkAudience;
        this.previousValue = linkAudience2;
    }

    public boolean equals(Object obj) {
        SharedContentChangeLinkAudienceDetails sharedContentChangeLinkAudienceDetails;
        LinkAudience linkAudience;
        LinkAudience linkAudience2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((linkAudience = this.newValue) == (linkAudience2 = (sharedContentChangeLinkAudienceDetails = (SharedContentChangeLinkAudienceDetails) obj).newValue) || linkAudience.equals(linkAudience2))) {
            LinkAudience linkAudience3 = this.previousValue;
            LinkAudience linkAudience4 = sharedContentChangeLinkAudienceDetails.previousValue;
            if (linkAudience3 == linkAudience4) {
                return true;
            }
            if (linkAudience3 != null && linkAudience3.equals(linkAudience4)) {
                return true;
            }
        }
        return false;
    }

    public LinkAudience getNewValue() {
        return this.newValue;
    }

    public LinkAudience getPreviousValue() {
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
