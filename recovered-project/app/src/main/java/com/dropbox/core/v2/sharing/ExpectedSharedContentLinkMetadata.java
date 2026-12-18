package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.AudienceRestrictingSharedFolder;
import com.dropbox.core.v2.sharing.LinkAudience;
import com.dropbox.core.v2.sharing.LinkPermission;
import com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Date;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ExpectedSharedContentLinkMetadata extends SharedContentLinkMetadataBase {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends SharedContentLinkMetadataBase.Builder {
        public Builder(List<LinkAudience> list, LinkAudience linkAudience, List<LinkPermission> list2, boolean z) {
            super(list, linkAudience, list2, z);
        }

        @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase.Builder
        public ExpectedSharedContentLinkMetadata build() {
            return new ExpectedSharedContentLinkMetadata(this.audienceOptions, this.currentAudience, this.linkPermissions, this.passwordProtected, this.accessLevel, this.audienceRestrictingSharedFolder, this.expiry);
        }

        @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase.Builder
        public Builder withAccessLevel(AccessLevel accessLevel) {
            super.withAccessLevel(accessLevel);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase.Builder
        public Builder withAudienceRestrictingSharedFolder(AudienceRestrictingSharedFolder audienceRestrictingSharedFolder) {
            super.withAudienceRestrictingSharedFolder(audienceRestrictingSharedFolder);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase.Builder
        public Builder withExpiry(Date date) {
            super.withExpiry(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ExpectedSharedContentLinkMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ExpectedSharedContentLinkMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                List list = null;
                LinkAudience linkAudience = null;
                List list2 = null;
                AccessLevel accessLevel = null;
                AudienceRestrictingSharedFolder audienceRestrictingSharedFolder = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("audience_options".equals(mo4081)) {
                        list = (List) StoneSerializers.list(LinkAudience.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("current_audience".equals(mo4081)) {
                        linkAudience = LinkAudience.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("link_permissions".equals(mo4081)) {
                        list2 = (List) StoneSerializers.list(LinkPermission.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("password_protected".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("access_level".equals(mo4081)) {
                        accessLevel = (AccessLevel) StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("audience_restricting_shared_folder".equals(mo4081)) {
                        audienceRestrictingSharedFolder = (AudienceRestrictingSharedFolder) StoneSerializers.nullableStruct(AudienceRestrictingSharedFolder.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("expiry".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"audience_options\" missing.";
                } else if (linkAudience == null) {
                    m5288 = "Required field \"current_audience\" missing.";
                } else if (list2 == null) {
                    m5288 = "Required field \"link_permissions\" missing.";
                } else {
                    if (bool != null) {
                        ExpectedSharedContentLinkMetadata expectedSharedContentLinkMetadata = new ExpectedSharedContentLinkMetadata(list, linkAudience, list2, bool.booleanValue(), accessLevel, audienceRestrictingSharedFolder, date);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(expectedSharedContentLinkMetadata, expectedSharedContentLinkMetadata.toStringMultiline());
                        return expectedSharedContentLinkMetadata;
                    }
                    m5288 = "Required field \"password_protected\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ExpectedSharedContentLinkMetadata expectedSharedContentLinkMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("audience_options");
            LinkAudience.Serializer serializer = LinkAudience.Serializer.INSTANCE;
            StoneSerializers.list(serializer).serialize((StoneSerializer) expectedSharedContentLinkMetadata.audienceOptions, w51Var);
            w51Var.mo5803("current_audience");
            serializer.serialize(expectedSharedContentLinkMetadata.currentAudience, w51Var);
            w51Var.mo5803("link_permissions");
            vs1.m9739(StoneSerializers.list(LinkPermission.Serializer.INSTANCE), expectedSharedContentLinkMetadata.linkPermissions, w51Var, "password_protected").serialize((StoneSerializer) Boolean.valueOf(expectedSharedContentLinkMetadata.passwordProtected), w51Var);
            if (expectedSharedContentLinkMetadata.accessLevel != null) {
                w51Var.mo5803("access_level");
                StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).serialize((StoneSerializer) expectedSharedContentLinkMetadata.accessLevel, w51Var);
            }
            if (expectedSharedContentLinkMetadata.audienceRestrictingSharedFolder != null) {
                w51Var.mo5803("audience_restricting_shared_folder");
                StoneSerializers.nullableStruct(AudienceRestrictingSharedFolder.Serializer.INSTANCE).serialize((StructSerializer) expectedSharedContentLinkMetadata.audienceRestrictingSharedFolder, w51Var);
            }
            if (expectedSharedContentLinkMetadata.expiry != null) {
                vs1.m9740("expiry", w51Var).serialize((StoneSerializer) expectedSharedContentLinkMetadata.expiry, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ExpectedSharedContentLinkMetadata(List<LinkAudience> list, LinkAudience linkAudience, List<LinkPermission> list2, boolean z) {
        this(list, linkAudience, list2, z, null, null, null);
    }

    public ExpectedSharedContentLinkMetadata(List<LinkAudience> list, LinkAudience linkAudience, List<LinkPermission> list2, boolean z, AccessLevel accessLevel, AudienceRestrictingSharedFolder audienceRestrictingSharedFolder, Date date) {
        super(list, linkAudience, list2, z, accessLevel, audienceRestrictingSharedFolder, date);
    }

    public static Builder newBuilder(List<LinkAudience> list, LinkAudience linkAudience, List<LinkPermission> list2, boolean z) {
        return new Builder(list, linkAudience, list2, z);
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public boolean equals(Object obj) {
        ExpectedSharedContentLinkMetadata expectedSharedContentLinkMetadata;
        List<LinkAudience> list;
        List<LinkAudience> list2;
        LinkAudience linkAudience;
        LinkAudience linkAudience2;
        List<LinkPermission> list3;
        List<LinkPermission> list4;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        AudienceRestrictingSharedFolder audienceRestrictingSharedFolder;
        AudienceRestrictingSharedFolder audienceRestrictingSharedFolder2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((list = this.audienceOptions) == (list2 = (expectedSharedContentLinkMetadata = (ExpectedSharedContentLinkMetadata) obj).audienceOptions) || list.equals(list2)) && (((linkAudience = this.currentAudience) == (linkAudience2 = expectedSharedContentLinkMetadata.currentAudience) || linkAudience.equals(linkAudience2)) && (((list3 = this.linkPermissions) == (list4 = expectedSharedContentLinkMetadata.linkPermissions) || list3.equals(list4)) && this.passwordProtected == expectedSharedContentLinkMetadata.passwordProtected && (((accessLevel = this.accessLevel) == (accessLevel2 = expectedSharedContentLinkMetadata.accessLevel) || (accessLevel != null && accessLevel.equals(accessLevel2))) && ((audienceRestrictingSharedFolder = this.audienceRestrictingSharedFolder) == (audienceRestrictingSharedFolder2 = expectedSharedContentLinkMetadata.audienceRestrictingSharedFolder) || (audienceRestrictingSharedFolder != null && audienceRestrictingSharedFolder.equals(audienceRestrictingSharedFolder2)))))))) {
            Date date = this.expiry;
            Date date2 = expectedSharedContentLinkMetadata.expiry;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public AccessLevel getAccessLevel() {
        return this.accessLevel;
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public List<LinkAudience> getAudienceOptions() {
        return this.audienceOptions;
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public AudienceRestrictingSharedFolder getAudienceRestrictingSharedFolder() {
        return this.audienceRestrictingSharedFolder;
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public LinkAudience getCurrentAudience() {
        return this.currentAudience;
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public Date getExpiry() {
        return this.expiry;
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public List<LinkPermission> getLinkPermissions() {
        return this.linkPermissions;
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public boolean getPasswordProtected() {
        return this.passwordProtected;
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public int hashCode() {
        return getClass().toString().hashCode();
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.sharing.SharedContentLinkMetadataBase
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
