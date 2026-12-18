package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.AudienceRestrictingSharedFolder;
import com.dropbox.core.v2.sharing.LinkAudience;
import com.dropbox.core.v2.sharing.LinkPermission;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharedContentLinkMetadataBase {
    protected final AccessLevel accessLevel;
    protected final List<LinkAudience> audienceOptions;
    protected final AudienceRestrictingSharedFolder audienceRestrictingSharedFolder;
    protected final LinkAudience currentAudience;
    protected final Date expiry;
    protected final List<LinkPermission> linkPermissions;
    protected final boolean passwordProtected;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected AccessLevel accessLevel;
        protected final List<LinkAudience> audienceOptions;
        protected AudienceRestrictingSharedFolder audienceRestrictingSharedFolder;
        protected final LinkAudience currentAudience;
        protected Date expiry;
        protected final List<LinkPermission> linkPermissions;
        protected final boolean passwordProtected;

        public Builder(List<LinkAudience> list, LinkAudience linkAudience, List<LinkPermission> list2, boolean z) {
            if (list == null) {
                jk.m6316("Required value for 'audienceOptions' is null");
                throw null;
            }
            Iterator<LinkAudience> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'audienceOptions' is null");
                    throw null;
                }
            }
            this.audienceOptions = list;
            if (linkAudience == null) {
                jk.m6316("Required value for 'currentAudience' is null");
                throw null;
            }
            this.currentAudience = linkAudience;
            if (list2 == null) {
                jk.m6316("Required value for 'linkPermissions' is null");
                throw null;
            }
            Iterator<LinkPermission> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    jk.m6316("An item in list 'linkPermissions' is null");
                    throw null;
                }
            }
            this.linkPermissions = list2;
            this.passwordProtected = z;
            this.accessLevel = null;
            this.audienceRestrictingSharedFolder = null;
            this.expiry = null;
        }

        public SharedContentLinkMetadataBase build() {
            return new SharedContentLinkMetadataBase(this.audienceOptions, this.currentAudience, this.linkPermissions, this.passwordProtected, this.accessLevel, this.audienceRestrictingSharedFolder, this.expiry);
        }

        public Builder withAccessLevel(AccessLevel accessLevel) {
            this.accessLevel = accessLevel;
            return this;
        }

        public Builder withAudienceRestrictingSharedFolder(AudienceRestrictingSharedFolder audienceRestrictingSharedFolder) {
            this.audienceRestrictingSharedFolder = audienceRestrictingSharedFolder;
            return this;
        }

        public Builder withExpiry(Date date) {
            this.expiry = LangUtil.truncateMillis(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SharedContentLinkMetadataBase> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentLinkMetadataBase deserialize(f61 f61Var, boolean z) {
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
                        SharedContentLinkMetadataBase sharedContentLinkMetadataBase = new SharedContentLinkMetadataBase(list, linkAudience, list2, bool.booleanValue(), accessLevel, audienceRestrictingSharedFolder, date);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(sharedContentLinkMetadataBase, sharedContentLinkMetadataBase.toStringMultiline());
                        return sharedContentLinkMetadataBase;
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
        public void serialize(SharedContentLinkMetadataBase sharedContentLinkMetadataBase, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("audience_options");
            LinkAudience.Serializer serializer = LinkAudience.Serializer.INSTANCE;
            StoneSerializers.list(serializer).serialize((StoneSerializer) sharedContentLinkMetadataBase.audienceOptions, w51Var);
            w51Var.mo5803("current_audience");
            serializer.serialize(sharedContentLinkMetadataBase.currentAudience, w51Var);
            w51Var.mo5803("link_permissions");
            vs1.m9739(StoneSerializers.list(LinkPermission.Serializer.INSTANCE), sharedContentLinkMetadataBase.linkPermissions, w51Var, "password_protected").serialize((StoneSerializer) Boolean.valueOf(sharedContentLinkMetadataBase.passwordProtected), w51Var);
            if (sharedContentLinkMetadataBase.accessLevel != null) {
                w51Var.mo5803("access_level");
                StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).serialize((StoneSerializer) sharedContentLinkMetadataBase.accessLevel, w51Var);
            }
            if (sharedContentLinkMetadataBase.audienceRestrictingSharedFolder != null) {
                w51Var.mo5803("audience_restricting_shared_folder");
                StoneSerializers.nullableStruct(AudienceRestrictingSharedFolder.Serializer.INSTANCE).serialize((StructSerializer) sharedContentLinkMetadataBase.audienceRestrictingSharedFolder, w51Var);
            }
            if (sharedContentLinkMetadataBase.expiry != null) {
                vs1.m9740("expiry", w51Var).serialize((StoneSerializer) sharedContentLinkMetadataBase.expiry, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentLinkMetadataBase(List<LinkAudience> list, LinkAudience linkAudience, List<LinkPermission> list2, boolean z) {
        this(list, linkAudience, list2, z, null, null, null);
    }

    public SharedContentLinkMetadataBase(List<LinkAudience> list, LinkAudience linkAudience, List<LinkPermission> list2, boolean z, AccessLevel accessLevel, AudienceRestrictingSharedFolder audienceRestrictingSharedFolder, Date date) {
        this.accessLevel = accessLevel;
        if (list == null) {
            jk.m6316("Required value for 'audienceOptions' is null");
            throw null;
        }
        Iterator<LinkAudience> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'audienceOptions' is null");
                throw null;
            }
        }
        this.audienceOptions = list;
        this.audienceRestrictingSharedFolder = audienceRestrictingSharedFolder;
        if (linkAudience == null) {
            jk.m6316("Required value for 'currentAudience' is null");
            throw null;
        }
        this.currentAudience = linkAudience;
        this.expiry = LangUtil.truncateMillis(date);
        if (list2 == null) {
            jk.m6316("Required value for 'linkPermissions' is null");
            throw null;
        }
        Iterator<LinkPermission> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'linkPermissions' is null");
                throw null;
            }
        }
        this.linkPermissions = list2;
        this.passwordProtected = z;
    }

    public static Builder newBuilder(List<LinkAudience> list, LinkAudience linkAudience, List<LinkPermission> list2, boolean z) {
        return new Builder(list, linkAudience, list2, z);
    }

    public boolean equals(Object obj) {
        SharedContentLinkMetadataBase sharedContentLinkMetadataBase;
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
        if (obj != null && obj.getClass().equals(getClass()) && (((list = this.audienceOptions) == (list2 = (sharedContentLinkMetadataBase = (SharedContentLinkMetadataBase) obj).audienceOptions) || list.equals(list2)) && (((linkAudience = this.currentAudience) == (linkAudience2 = sharedContentLinkMetadataBase.currentAudience) || linkAudience.equals(linkAudience2)) && (((list3 = this.linkPermissions) == (list4 = sharedContentLinkMetadataBase.linkPermissions) || list3.equals(list4)) && this.passwordProtected == sharedContentLinkMetadataBase.passwordProtected && (((accessLevel = this.accessLevel) == (accessLevel2 = sharedContentLinkMetadataBase.accessLevel) || (accessLevel != null && accessLevel.equals(accessLevel2))) && ((audienceRestrictingSharedFolder = this.audienceRestrictingSharedFolder) == (audienceRestrictingSharedFolder2 = sharedContentLinkMetadataBase.audienceRestrictingSharedFolder) || (audienceRestrictingSharedFolder != null && audienceRestrictingSharedFolder.equals(audienceRestrictingSharedFolder2)))))))) {
            Date date = this.expiry;
            Date date2 = sharedContentLinkMetadataBase.expiry;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public AccessLevel getAccessLevel() {
        return this.accessLevel;
    }

    public List<LinkAudience> getAudienceOptions() {
        return this.audienceOptions;
    }

    public AudienceRestrictingSharedFolder getAudienceRestrictingSharedFolder() {
        return this.audienceRestrictingSharedFolder;
    }

    public LinkAudience getCurrentAudience() {
        return this.currentAudience;
    }

    public Date getExpiry() {
        return this.expiry;
    }

    public List<LinkPermission> getLinkPermissions() {
        return this.linkPermissions;
    }

    public boolean getPasswordProtected() {
        return this.passwordProtected;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.accessLevel, this.audienceOptions, this.audienceRestrictingSharedFolder, this.currentAudience, this.expiry, this.linkPermissions, Boolean.valueOf(this.passwordProtected)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
