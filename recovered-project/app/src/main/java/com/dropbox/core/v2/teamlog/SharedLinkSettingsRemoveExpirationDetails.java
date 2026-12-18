package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.sharing.AccessLevel;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SharedLinkSettingsRemoveExpirationDetails {
    protected final Date previousValue;
    protected final AccessLevel sharedContentAccessLevel;
    protected final String sharedContentLink;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected Date previousValue;
        protected final AccessLevel sharedContentAccessLevel;
        protected String sharedContentLink;

        public Builder(AccessLevel accessLevel) {
            if (accessLevel == null) {
                jk.m6316("Required value for 'sharedContentAccessLevel' is null");
                throw null;
            }
            this.sharedContentAccessLevel = accessLevel;
            this.sharedContentLink = null;
            this.previousValue = null;
        }

        public SharedLinkSettingsRemoveExpirationDetails build() {
            return new SharedLinkSettingsRemoveExpirationDetails(this.sharedContentAccessLevel, this.sharedContentLink, this.previousValue);
        }

        public Builder withPreviousValue(Date date) {
            this.previousValue = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withSharedContentLink(String str) {
            this.sharedContentLink = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedLinkSettingsRemoveExpirationDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedLinkSettingsRemoveExpirationDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedLinkSettingsRemoveExpirationDetails sharedLinkSettingsRemoveExpirationDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccessLevel accessLevel = null;
                String str2 = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_content_access_level".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("shared_content_link".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessLevel != null) {
                    sharedLinkSettingsRemoveExpirationDetails = new SharedLinkSettingsRemoveExpirationDetails(accessLevel, str2, date);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedLinkSettingsRemoveExpirationDetails, sharedLinkSettingsRemoveExpirationDetails.toStringMultiline());
                    return sharedLinkSettingsRemoveExpirationDetails;
                }
                m5288 = "Required field \"shared_content_access_level\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedLinkSettingsRemoveExpirationDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedLinkSettingsRemoveExpirationDetails sharedLinkSettingsRemoveExpirationDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_content_access_level");
            AccessLevel.Serializer.INSTANCE.serialize(sharedLinkSettingsRemoveExpirationDetails.sharedContentAccessLevel, w51Var);
            if (sharedLinkSettingsRemoveExpirationDetails.sharedContentLink != null) {
                zw1.m10447("shared_content_link", w51Var).serialize((StoneSerializer) sharedLinkSettingsRemoveExpirationDetails.sharedContentLink, w51Var);
            }
            if (sharedLinkSettingsRemoveExpirationDetails.previousValue != null) {
                vs1.m9740("previous_value", w51Var).serialize((StoneSerializer) sharedLinkSettingsRemoveExpirationDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedLinkSettingsRemoveExpirationDetails(AccessLevel accessLevel) {
        this(accessLevel, null, null);
    }

    public SharedLinkSettingsRemoveExpirationDetails(AccessLevel accessLevel, String str, Date date) {
        if (accessLevel == null) {
            jk.m6316("Required value for 'sharedContentAccessLevel' is null");
            throw null;
        }
        this.sharedContentAccessLevel = accessLevel;
        this.sharedContentLink = str;
        this.previousValue = LangUtil.truncateMillis(date);
    }

    public static Builder newBuilder(AccessLevel accessLevel) {
        return new Builder(accessLevel);
    }

    public boolean equals(Object obj) {
        SharedLinkSettingsRemoveExpirationDetails sharedLinkSettingsRemoveExpirationDetails;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((accessLevel = this.sharedContentAccessLevel) == (accessLevel2 = (sharedLinkSettingsRemoveExpirationDetails = (SharedLinkSettingsRemoveExpirationDetails) obj).sharedContentAccessLevel) || accessLevel.equals(accessLevel2)) && ((str = this.sharedContentLink) == (str2 = sharedLinkSettingsRemoveExpirationDetails.sharedContentLink) || (str != null && str.equals(str2))))) {
            Date date = this.previousValue;
            Date date2 = sharedLinkSettingsRemoveExpirationDetails.previousValue;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public Date getPreviousValue() {
        return this.previousValue;
    }

    public AccessLevel getSharedContentAccessLevel() {
        return this.sharedContentAccessLevel;
    }

    public String getSharedContentLink() {
        return this.sharedContentLink;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedContentAccessLevel, this.sharedContentLink, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
