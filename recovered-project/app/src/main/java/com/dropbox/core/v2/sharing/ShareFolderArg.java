package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessInheritance;
import com.dropbox.core.v2.sharing.AclUpdatePolicy;
import com.dropbox.core.v2.sharing.FolderAction;
import com.dropbox.core.v2.sharing.LinkSettings;
import com.dropbox.core.v2.sharing.MemberPolicy;
import com.dropbox.core.v2.sharing.ShareFolderArgBase;
import com.dropbox.core.v2.sharing.SharedLinkPolicy;
import com.dropbox.core.v2.sharing.ViewerInfoPolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ShareFolderArg extends ShareFolderArgBase {
    protected final List<FolderAction> actions;
    protected final LinkSettings linkSettings;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends ShareFolderArgBase.Builder {
        protected List<FolderAction> actions;
        protected LinkSettings linkSettings;

        public Builder(String str) {
            super(str);
            this.actions = null;
            this.linkSettings = null;
        }

        @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase.Builder
        public ShareFolderArg build() {
            return new ShareFolderArg(this.path, this.aclUpdatePolicy, this.forceAsync, this.memberPolicy, this.sharedLinkPolicy, this.viewerInfoPolicy, this.accessInheritance, this.actions, this.linkSettings);
        }

        @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase.Builder
        public Builder withAccessInheritance(AccessInheritance accessInheritance) {
            super.withAccessInheritance(accessInheritance);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase.Builder
        public Builder withAclUpdatePolicy(AclUpdatePolicy aclUpdatePolicy) {
            super.withAclUpdatePolicy(aclUpdatePolicy);
            return this;
        }

        public Builder withActions(List<FolderAction> list) {
            if (list != null) {
                Iterator<FolderAction> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'actions' is null");
                        return null;
                    }
                }
            }
            this.actions = list;
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase.Builder
        public Builder withForceAsync(Boolean bool) {
            super.withForceAsync(bool);
            return this;
        }

        public Builder withLinkSettings(LinkSettings linkSettings) {
            this.linkSettings = linkSettings;
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase.Builder
        public Builder withMemberPolicy(MemberPolicy memberPolicy) {
            super.withMemberPolicy(memberPolicy);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase.Builder
        public Builder withSharedLinkPolicy(SharedLinkPolicy sharedLinkPolicy) {
            super.withSharedLinkPolicy(sharedLinkPolicy);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase.Builder
        public Builder withViewerInfoPolicy(ViewerInfoPolicy viewerInfoPolicy) {
            super.withViewerInfoPolicy(viewerInfoPolicy);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ShareFolderArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ShareFolderArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedLinkPolicy sharedLinkPolicy;
            String str2;
            MemberPolicy memberPolicy;
            ViewerInfoPolicy viewerInfoPolicy;
            List list;
            LinkSettings linkSettings;
            AclUpdatePolicy aclUpdatePolicy;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                SharedLinkPolicy sharedLinkPolicy2 = null;
                List list2 = null;
                LinkSettings linkSettings2 = null;
                String str3 = null;
                ViewerInfoPolicy viewerInfoPolicy2 = null;
                MemberPolicy memberPolicy2 = null;
                AccessInheritance accessInheritance = AccessInheritance.INHERIT;
                AclUpdatePolicy aclUpdatePolicy2 = null;
                loop0: while (true) {
                    ViewerInfoPolicy viewerInfoPolicy3 = viewerInfoPolicy2;
                    sharedLinkPolicy = sharedLinkPolicy2;
                    str2 = str3;
                    memberPolicy = memberPolicy2;
                    viewerInfoPolicy = viewerInfoPolicy3;
                    list = list2;
                    linkSettings = linkSettings2;
                    aclUpdatePolicy = aclUpdatePolicy2;
                    while (((cu1) f61Var).f3865 == o61.f10578) {
                        String mo4081 = f61Var.mo4081();
                        f61Var.mo5318();
                        if ("path".equals(mo4081)) {
                            str2 = StoneSerializers.string().deserialize(f61Var);
                        } else if ("acl_update_policy".equals(mo4081)) {
                            aclUpdatePolicy = (AclUpdatePolicy) StoneSerializers.nullable(AclUpdatePolicy.Serializer.INSTANCE).deserialize(f61Var);
                        } else if ("force_async".equals(mo4081)) {
                            bool = StoneSerializers.boolean_().deserialize(f61Var);
                        } else if ("member_policy".equals(mo4081)) {
                            memberPolicy = (MemberPolicy) StoneSerializers.nullable(MemberPolicy.Serializer.INSTANCE).deserialize(f61Var);
                        } else if ("shared_link_policy".equals(mo4081)) {
                            sharedLinkPolicy = (SharedLinkPolicy) StoneSerializers.nullable(SharedLinkPolicy.Serializer.INSTANCE).deserialize(f61Var);
                        } else if ("viewer_info_policy".equals(mo4081)) {
                            viewerInfoPolicy = (ViewerInfoPolicy) StoneSerializers.nullable(ViewerInfoPolicy.Serializer.INSTANCE).deserialize(f61Var);
                        } else {
                            if ("access_inheritance".equals(mo4081)) {
                                break;
                            }
                            if ("actions".equals(mo4081)) {
                                list = (List) StoneSerializers.nullable(StoneSerializers.list(FolderAction.Serializer.INSTANCE)).deserialize(f61Var);
                            } else if ("link_settings".equals(mo4081)) {
                                linkSettings = (LinkSettings) StoneSerializers.nullableStruct(LinkSettings.Serializer.INSTANCE).deserialize(f61Var);
                            } else {
                                StoneSerializer.skipValue(f61Var);
                            }
                        }
                    }
                    accessInheritance = AccessInheritance.Serializer.INSTANCE.deserialize(f61Var);
                    MemberPolicy memberPolicy3 = memberPolicy;
                    str3 = str2;
                    sharedLinkPolicy2 = sharedLinkPolicy;
                    viewerInfoPolicy2 = viewerInfoPolicy;
                    memberPolicy2 = memberPolicy3;
                    aclUpdatePolicy2 = aclUpdatePolicy;
                    list2 = list;
                    linkSettings2 = linkSettings;
                }
                if (str2 != null) {
                    ShareFolderArg shareFolderArg = new ShareFolderArg(str2, aclUpdatePolicy, bool.booleanValue(), memberPolicy, sharedLinkPolicy, viewerInfoPolicy, accessInheritance, list, linkSettings);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(shareFolderArg, shareFolderArg.toStringMultiline());
                    return shareFolderArg;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ShareFolderArg shareFolderArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) shareFolderArg.path, w51Var);
            if (shareFolderArg.aclUpdatePolicy != null) {
                w51Var.mo5803("acl_update_policy");
                StoneSerializers.nullable(AclUpdatePolicy.Serializer.INSTANCE).serialize((StoneSerializer) shareFolderArg.aclUpdatePolicy, w51Var);
            }
            w51Var.mo5803("force_async");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(shareFolderArg.forceAsync), w51Var);
            if (shareFolderArg.memberPolicy != null) {
                w51Var.mo5803("member_policy");
                StoneSerializers.nullable(MemberPolicy.Serializer.INSTANCE).serialize((StoneSerializer) shareFolderArg.memberPolicy, w51Var);
            }
            if (shareFolderArg.sharedLinkPolicy != null) {
                w51Var.mo5803("shared_link_policy");
                StoneSerializers.nullable(SharedLinkPolicy.Serializer.INSTANCE).serialize((StoneSerializer) shareFolderArg.sharedLinkPolicy, w51Var);
            }
            if (shareFolderArg.viewerInfoPolicy != null) {
                w51Var.mo5803("viewer_info_policy");
                StoneSerializers.nullable(ViewerInfoPolicy.Serializer.INSTANCE).serialize((StoneSerializer) shareFolderArg.viewerInfoPolicy, w51Var);
            }
            w51Var.mo5803("access_inheritance");
            AccessInheritance.Serializer.INSTANCE.serialize(shareFolderArg.accessInheritance, w51Var);
            if (shareFolderArg.actions != null) {
                w51Var.mo5803("actions");
                StoneSerializers.nullable(StoneSerializers.list(FolderAction.Serializer.INSTANCE)).serialize((StoneSerializer) shareFolderArg.actions, w51Var);
            }
            if (shareFolderArg.linkSettings != null) {
                w51Var.mo5803("link_settings");
                StoneSerializers.nullableStruct(LinkSettings.Serializer.INSTANCE).serialize((StructSerializer) shareFolderArg.linkSettings, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ShareFolderArg(String str) {
        this(str, null, false, null, null, null, AccessInheritance.INHERIT, null, null);
    }

    public ShareFolderArg(String str, AclUpdatePolicy aclUpdatePolicy, boolean z, MemberPolicy memberPolicy, SharedLinkPolicy sharedLinkPolicy, ViewerInfoPolicy viewerInfoPolicy, AccessInheritance accessInheritance, List<FolderAction> list, LinkSettings linkSettings) {
        super(str, aclUpdatePolicy, z, memberPolicy, sharedLinkPolicy, viewerInfoPolicy, accessInheritance);
        if (list != null) {
            Iterator<FolderAction> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'actions' is null");
                    throw null;
                }
            }
        }
        this.actions = list;
        this.linkSettings = linkSettings;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public boolean equals(Object obj) {
        ShareFolderArg shareFolderArg;
        String str;
        String str2;
        AclUpdatePolicy aclUpdatePolicy;
        AclUpdatePolicy aclUpdatePolicy2;
        MemberPolicy memberPolicy;
        MemberPolicy memberPolicy2;
        SharedLinkPolicy sharedLinkPolicy;
        SharedLinkPolicy sharedLinkPolicy2;
        ViewerInfoPolicy viewerInfoPolicy;
        ViewerInfoPolicy viewerInfoPolicy2;
        AccessInheritance accessInheritance;
        AccessInheritance accessInheritance2;
        List<FolderAction> list;
        List<FolderAction> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.path) == (str2 = (shareFolderArg = (ShareFolderArg) obj).path) || str.equals(str2)) && (((aclUpdatePolicy = this.aclUpdatePolicy) == (aclUpdatePolicy2 = shareFolderArg.aclUpdatePolicy) || (aclUpdatePolicy != null && aclUpdatePolicy.equals(aclUpdatePolicy2))) && this.forceAsync == shareFolderArg.forceAsync && (((memberPolicy = this.memberPolicy) == (memberPolicy2 = shareFolderArg.memberPolicy) || (memberPolicy != null && memberPolicy.equals(memberPolicy2))) && (((sharedLinkPolicy = this.sharedLinkPolicy) == (sharedLinkPolicy2 = shareFolderArg.sharedLinkPolicy) || (sharedLinkPolicy != null && sharedLinkPolicy.equals(sharedLinkPolicy2))) && (((viewerInfoPolicy = this.viewerInfoPolicy) == (viewerInfoPolicy2 = shareFolderArg.viewerInfoPolicy) || (viewerInfoPolicy != null && viewerInfoPolicy.equals(viewerInfoPolicy2))) && (((accessInheritance = this.accessInheritance) == (accessInheritance2 = shareFolderArg.accessInheritance) || accessInheritance.equals(accessInheritance2)) && ((list = this.actions) == (list2 = shareFolderArg.actions) || (list != null && list.equals(list2)))))))))) {
            LinkSettings linkSettings = this.linkSettings;
            LinkSettings linkSettings2 = shareFolderArg.linkSettings;
            if (linkSettings == linkSettings2) {
                return true;
            }
            if (linkSettings != null && linkSettings.equals(linkSettings2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public AccessInheritance getAccessInheritance() {
        return this.accessInheritance;
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public AclUpdatePolicy getAclUpdatePolicy() {
        return this.aclUpdatePolicy;
    }

    public List<FolderAction> getActions() {
        return this.actions;
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public boolean getForceAsync() {
        return this.forceAsync;
    }

    public LinkSettings getLinkSettings() {
        return this.linkSettings;
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public MemberPolicy getMemberPolicy() {
        return this.memberPolicy;
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public String getPath() {
        return this.path;
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public SharedLinkPolicy getSharedLinkPolicy() {
        return this.sharedLinkPolicy;
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public ViewerInfoPolicy getViewerInfoPolicy() {
        return this.viewerInfoPolicy;
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.actions, this.linkSettings});
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.sharing.ShareFolderArgBase
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
