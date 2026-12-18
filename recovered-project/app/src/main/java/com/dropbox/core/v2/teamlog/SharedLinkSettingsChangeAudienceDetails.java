package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.LinkAudience;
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
public class SharedLinkSettingsChangeAudienceDetails {
    protected final LinkAudience newValue;
    protected final LinkAudience previousValue;
    protected final AccessLevel sharedContentAccessLevel;
    protected final String sharedContentLink;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final LinkAudience newValue;
        protected LinkAudience previousValue;
        protected final AccessLevel sharedContentAccessLevel;
        protected String sharedContentLink;

        public Builder(AccessLevel accessLevel, LinkAudience linkAudience) {
            if (accessLevel == null) {
                jk.m6316("Required value for 'sharedContentAccessLevel' is null");
                throw null;
            }
            this.sharedContentAccessLevel = accessLevel;
            if (linkAudience == null) {
                jk.m6316("Required value for 'newValue' is null");
                throw null;
            }
            this.newValue = linkAudience;
            this.sharedContentLink = null;
            this.previousValue = null;
        }

        public SharedLinkSettingsChangeAudienceDetails build() {
            return new SharedLinkSettingsChangeAudienceDetails(this.sharedContentAccessLevel, this.newValue, this.sharedContentLink, this.previousValue);
        }

        public Builder withPreviousValue(LinkAudience linkAudience) {
            this.previousValue = linkAudience;
            return this;
        }

        public Builder withSharedContentLink(String str) {
            this.sharedContentLink = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedLinkSettingsChangeAudienceDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedLinkSettingsChangeAudienceDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedLinkSettingsChangeAudienceDetails sharedLinkSettingsChangeAudienceDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccessLevel accessLevel = null;
                LinkAudience linkAudience = null;
                String str2 = null;
                LinkAudience linkAudience2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_content_access_level".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        linkAudience = LinkAudience.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("shared_content_link".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        linkAudience2 = (LinkAudience) StoneSerializers.nullable(LinkAudience.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessLevel == null) {
                    m5288 = "Required field \"shared_content_access_level\" missing.";
                } else {
                    if (linkAudience != null) {
                        sharedLinkSettingsChangeAudienceDetails = new SharedLinkSettingsChangeAudienceDetails(accessLevel, linkAudience, str2, linkAudience2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(sharedLinkSettingsChangeAudienceDetails, sharedLinkSettingsChangeAudienceDetails.toStringMultiline());
                        return sharedLinkSettingsChangeAudienceDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedLinkSettingsChangeAudienceDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedLinkSettingsChangeAudienceDetails sharedLinkSettingsChangeAudienceDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_content_access_level");
            AccessLevel.Serializer.INSTANCE.serialize(sharedLinkSettingsChangeAudienceDetails.sharedContentAccessLevel, w51Var);
            w51Var.mo5803("new_value");
            LinkAudience.Serializer serializer = LinkAudience.Serializer.INSTANCE;
            serializer.serialize(sharedLinkSettingsChangeAudienceDetails.newValue, w51Var);
            if (sharedLinkSettingsChangeAudienceDetails.sharedContentLink != null) {
                zw1.m10447("shared_content_link", w51Var).serialize((StoneSerializer) sharedLinkSettingsChangeAudienceDetails.sharedContentLink, w51Var);
            }
            if (sharedLinkSettingsChangeAudienceDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharedLinkSettingsChangeAudienceDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedLinkSettingsChangeAudienceDetails(AccessLevel accessLevel, LinkAudience linkAudience) {
        this(accessLevel, linkAudience, null, null);
    }

    public SharedLinkSettingsChangeAudienceDetails(AccessLevel accessLevel, LinkAudience linkAudience, String str, LinkAudience linkAudience2) {
        if (accessLevel == null) {
            jk.m6316("Required value for 'sharedContentAccessLevel' is null");
            throw null;
        }
        this.sharedContentAccessLevel = accessLevel;
        this.sharedContentLink = str;
        if (linkAudience == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = linkAudience;
        this.previousValue = linkAudience2;
    }

    public static Builder newBuilder(AccessLevel accessLevel, LinkAudience linkAudience) {
        return new Builder(accessLevel, linkAudience);
    }

    public boolean equals(Object obj) {
        SharedLinkSettingsChangeAudienceDetails sharedLinkSettingsChangeAudienceDetails;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        LinkAudience linkAudience;
        LinkAudience linkAudience2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((accessLevel = this.sharedContentAccessLevel) == (accessLevel2 = (sharedLinkSettingsChangeAudienceDetails = (SharedLinkSettingsChangeAudienceDetails) obj).sharedContentAccessLevel) || accessLevel.equals(accessLevel2)) && (((linkAudience = this.newValue) == (linkAudience2 = sharedLinkSettingsChangeAudienceDetails.newValue) || linkAudience.equals(linkAudience2)) && ((str = this.sharedContentLink) == (str2 = sharedLinkSettingsChangeAudienceDetails.sharedContentLink) || (str != null && str.equals(str2)))))) {
            LinkAudience linkAudience3 = this.previousValue;
            LinkAudience linkAudience4 = sharedLinkSettingsChangeAudienceDetails.previousValue;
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

    public AccessLevel getSharedContentAccessLevel() {
        return this.sharedContentAccessLevel;
    }

    public String getSharedContentLink() {
        return this.sharedContentLink;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedContentAccessLevel, this.sharedContentLink, this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
