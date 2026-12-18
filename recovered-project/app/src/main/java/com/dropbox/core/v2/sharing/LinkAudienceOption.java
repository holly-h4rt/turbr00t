package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.LinkAudience;
import com.dropbox.core.v2.sharing.LinkAudienceDisallowedReason;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LinkAudienceOption {
    protected final boolean allowed;
    protected final LinkAudience audience;
    protected final LinkAudienceDisallowedReason disallowedReason;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LinkAudienceOption> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LinkAudienceOption deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LinkAudienceOption linkAudienceOption = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                LinkAudience linkAudience = null;
                Boolean bool = null;
                LinkAudienceDisallowedReason linkAudienceDisallowedReason = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("audience".equals(mo4081)) {
                        linkAudience = LinkAudience.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("allowed".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("disallowed_reason".equals(mo4081)) {
                        linkAudienceDisallowedReason = (LinkAudienceDisallowedReason) StoneSerializers.nullable(LinkAudienceDisallowedReason.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (linkAudience == null) {
                    m5288 = "Required field \"audience\" missing.";
                } else {
                    if (bool != null) {
                        linkAudienceOption = new LinkAudienceOption(linkAudience, bool.booleanValue(), linkAudienceDisallowedReason);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(linkAudienceOption, linkAudienceOption.toStringMultiline());
                        return linkAudienceOption;
                    }
                    m5288 = "Required field \"allowed\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return linkAudienceOption;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LinkAudienceOption linkAudienceOption, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("audience");
            LinkAudience.Serializer.INSTANCE.serialize(linkAudienceOption.audience, w51Var);
            w51Var.mo5803("allowed");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(linkAudienceOption.allowed), w51Var);
            if (linkAudienceOption.disallowedReason != null) {
                w51Var.mo5803("disallowed_reason");
                StoneSerializers.nullable(LinkAudienceDisallowedReason.Serializer.INSTANCE).serialize((StoneSerializer) linkAudienceOption.disallowedReason, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LinkAudienceOption(LinkAudience linkAudience, boolean z) {
        this(linkAudience, z, null);
    }

    public LinkAudienceOption(LinkAudience linkAudience, boolean z, LinkAudienceDisallowedReason linkAudienceDisallowedReason) {
        if (linkAudience == null) {
            jk.m6316("Required value for 'audience' is null");
            throw null;
        }
        this.audience = linkAudience;
        this.allowed = z;
        this.disallowedReason = linkAudienceDisallowedReason;
    }

    public boolean equals(Object obj) {
        LinkAudienceOption linkAudienceOption;
        LinkAudience linkAudience;
        LinkAudience linkAudience2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((linkAudience = this.audience) == (linkAudience2 = (linkAudienceOption = (LinkAudienceOption) obj).audience) || linkAudience.equals(linkAudience2)) && this.allowed == linkAudienceOption.allowed)) {
            LinkAudienceDisallowedReason linkAudienceDisallowedReason = this.disallowedReason;
            LinkAudienceDisallowedReason linkAudienceDisallowedReason2 = linkAudienceOption.disallowedReason;
            if (linkAudienceDisallowedReason == linkAudienceDisallowedReason2) {
                return true;
            }
            if (linkAudienceDisallowedReason != null && linkAudienceDisallowedReason.equals(linkAudienceDisallowedReason2)) {
                return true;
            }
        }
        return false;
    }

    public boolean getAllowed() {
        return this.allowed;
    }

    public LinkAudience getAudience() {
        return this.audience;
    }

    public LinkAudienceDisallowedReason getDisallowedReason() {
        return this.disallowedReason;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.audience, Boolean.valueOf(this.allowed), this.disallowedReason});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
