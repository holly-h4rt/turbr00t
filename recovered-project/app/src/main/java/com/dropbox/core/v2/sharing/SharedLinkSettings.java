package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.sharing.LinkAudience;
import com.dropbox.core.v2.sharing.RequestedLinkAccessLevel;
import com.dropbox.core.v2.sharing.RequestedVisibility;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharedLinkSettings {
    protected final RequestedLinkAccessLevel access;
    protected final Boolean allowDownload;
    protected final LinkAudience audience;
    protected final Date expires;
    protected final String linkPassword;
    protected final RequestedVisibility requestedVisibility;
    protected final Boolean requirePassword;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected Boolean requirePassword = null;
        protected String linkPassword = null;
        protected Date expires = null;
        protected LinkAudience audience = null;
        protected RequestedLinkAccessLevel access = null;
        protected RequestedVisibility requestedVisibility = null;
        protected Boolean allowDownload = null;

        public SharedLinkSettings build() {
            return new SharedLinkSettings(this.requirePassword, this.linkPassword, this.expires, this.audience, this.access, this.requestedVisibility, this.allowDownload);
        }

        public Builder withAccess(RequestedLinkAccessLevel requestedLinkAccessLevel) {
            this.access = requestedLinkAccessLevel;
            return this;
        }

        public Builder withAllowDownload(Boolean bool) {
            this.allowDownload = bool;
            return this;
        }

        public Builder withAudience(LinkAudience linkAudience) {
            this.audience = linkAudience;
            return this;
        }

        public Builder withExpires(Date date) {
            this.expires = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withLinkPassword(String str) {
            this.linkPassword = str;
            return this;
        }

        public Builder withRequestedVisibility(RequestedVisibility requestedVisibility) {
            this.requestedVisibility = requestedVisibility;
            return this;
        }

        public Builder withRequirePassword(Boolean bool) {
            this.requirePassword = bool;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SharedLinkSettings> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedLinkSettings deserialize(f61 f61Var, boolean z) {
            String str;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            Boolean bool = null;
            String str2 = null;
            Date date = null;
            LinkAudience linkAudience = null;
            RequestedLinkAccessLevel requestedLinkAccessLevel = null;
            RequestedVisibility requestedVisibility = null;
            Boolean bool2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("require_password".equals(mo4081)) {
                    bool = (Boolean) zw1.m10456(f61Var);
                } else if ("link_password".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("expires".equals(mo4081)) {
                    date = (Date) vs1.m9743(f61Var);
                } else if ("audience".equals(mo4081)) {
                    linkAudience = (LinkAudience) StoneSerializers.nullable(LinkAudience.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("access".equals(mo4081)) {
                    requestedLinkAccessLevel = (RequestedLinkAccessLevel) StoneSerializers.nullable(RequestedLinkAccessLevel.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("requested_visibility".equals(mo4081)) {
                    requestedVisibility = (RequestedVisibility) StoneSerializers.nullable(RequestedVisibility.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("allow_download".equals(mo4081)) {
                    bool2 = (Boolean) zw1.m10456(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SharedLinkSettings sharedLinkSettings = new SharedLinkSettings(bool, str2, date, linkAudience, requestedLinkAccessLevel, requestedVisibility, bool2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(sharedLinkSettings, sharedLinkSettings.toStringMultiline());
            return sharedLinkSettings;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedLinkSettings sharedLinkSettings, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (sharedLinkSettings.requirePassword != null) {
                zw1.m10453("require_password", w51Var).serialize((StoneSerializer) sharedLinkSettings.requirePassword, w51Var);
            }
            if (sharedLinkSettings.linkPassword != null) {
                zw1.m10447("link_password", w51Var).serialize((StoneSerializer) sharedLinkSettings.linkPassword, w51Var);
            }
            if (sharedLinkSettings.expires != null) {
                vs1.m9740("expires", w51Var).serialize((StoneSerializer) sharedLinkSettings.expires, w51Var);
            }
            if (sharedLinkSettings.audience != null) {
                w51Var.mo5803("audience");
                StoneSerializers.nullable(LinkAudience.Serializer.INSTANCE).serialize((StoneSerializer) sharedLinkSettings.audience, w51Var);
            }
            if (sharedLinkSettings.access != null) {
                w51Var.mo5803("access");
                StoneSerializers.nullable(RequestedLinkAccessLevel.Serializer.INSTANCE).serialize((StoneSerializer) sharedLinkSettings.access, w51Var);
            }
            if (sharedLinkSettings.requestedVisibility != null) {
                w51Var.mo5803("requested_visibility");
                StoneSerializers.nullable(RequestedVisibility.Serializer.INSTANCE).serialize((StoneSerializer) sharedLinkSettings.requestedVisibility, w51Var);
            }
            if (sharedLinkSettings.allowDownload != null) {
                zw1.m10453("allow_download", w51Var).serialize((StoneSerializer) sharedLinkSettings.allowDownload, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedLinkSettings() {
        this(null, null, null, null, null, null, null);
    }

    public SharedLinkSettings(Boolean bool, String str, Date date, LinkAudience linkAudience, RequestedLinkAccessLevel requestedLinkAccessLevel, RequestedVisibility requestedVisibility, Boolean bool2) {
        this.requirePassword = bool;
        this.linkPassword = str;
        this.expires = LangUtil.truncateMillis(date);
        this.audience = linkAudience;
        this.access = requestedLinkAccessLevel;
        this.requestedVisibility = requestedVisibility;
        this.allowDownload = bool2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        SharedLinkSettings sharedLinkSettings;
        Boolean bool;
        Boolean bool2;
        String str;
        String str2;
        Date date;
        Date date2;
        LinkAudience linkAudience;
        LinkAudience linkAudience2;
        RequestedLinkAccessLevel requestedLinkAccessLevel;
        RequestedLinkAccessLevel requestedLinkAccessLevel2;
        RequestedVisibility requestedVisibility;
        RequestedVisibility requestedVisibility2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((bool = this.requirePassword) == (bool2 = (sharedLinkSettings = (SharedLinkSettings) obj).requirePassword) || (bool != null && bool.equals(bool2))) && (((str = this.linkPassword) == (str2 = sharedLinkSettings.linkPassword) || (str != null && str.equals(str2))) && (((date = this.expires) == (date2 = sharedLinkSettings.expires) || (date != null && date.equals(date2))) && (((linkAudience = this.audience) == (linkAudience2 = sharedLinkSettings.audience) || (linkAudience != null && linkAudience.equals(linkAudience2))) && (((requestedLinkAccessLevel = this.access) == (requestedLinkAccessLevel2 = sharedLinkSettings.access) || (requestedLinkAccessLevel != null && requestedLinkAccessLevel.equals(requestedLinkAccessLevel2))) && ((requestedVisibility = this.requestedVisibility) == (requestedVisibility2 = sharedLinkSettings.requestedVisibility) || (requestedVisibility != null && requestedVisibility.equals(requestedVisibility2))))))))) {
            Boolean bool3 = this.allowDownload;
            Boolean bool4 = sharedLinkSettings.allowDownload;
            if (bool3 == bool4) {
                return true;
            }
            if (bool3 != null && bool3.equals(bool4)) {
                return true;
            }
        }
        return false;
    }

    public RequestedLinkAccessLevel getAccess() {
        return this.access;
    }

    public Boolean getAllowDownload() {
        return this.allowDownload;
    }

    public LinkAudience getAudience() {
        return this.audience;
    }

    public Date getExpires() {
        return this.expires;
    }

    public String getLinkPassword() {
        return this.linkPassword;
    }

    public RequestedVisibility getRequestedVisibility() {
        return this.requestedVisibility;
    }

    public Boolean getRequirePassword() {
        return this.requirePassword;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.requirePassword, this.linkPassword, this.expires, this.audience, this.access, this.requestedVisibility, this.allowDownload});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
