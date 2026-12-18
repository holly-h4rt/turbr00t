package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessInheritance;
import com.dropbox.core.v2.sharing.AclUpdatePolicy;
import com.dropbox.core.v2.sharing.MemberPolicy;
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
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ShareFolderArgBase {
    protected final AccessInheritance accessInheritance;
    protected final AclUpdatePolicy aclUpdatePolicy;
    protected final boolean forceAsync;
    protected final MemberPolicy memberPolicy;
    protected final String path;
    protected final SharedLinkPolicy sharedLinkPolicy;
    protected final ViewerInfoPolicy viewerInfoPolicy;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected AccessInheritance accessInheritance;
        protected AclUpdatePolicy aclUpdatePolicy;
        protected boolean forceAsync;
        protected MemberPolicy memberPolicy;
        protected final String path;
        protected SharedLinkPolicy sharedLinkPolicy;
        protected ViewerInfoPolicy viewerInfoPolicy;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'path' is null");
                throw null;
            }
            if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
                jk.m6316("String 'path' does not match pattern");
                throw null;
            }
            this.path = str;
            this.aclUpdatePolicy = null;
            this.forceAsync = false;
            this.memberPolicy = null;
            this.sharedLinkPolicy = null;
            this.viewerInfoPolicy = null;
            this.accessInheritance = AccessInheritance.INHERIT;
        }

        public ShareFolderArgBase build() {
            return new ShareFolderArgBase(this.path, this.aclUpdatePolicy, this.forceAsync, this.memberPolicy, this.sharedLinkPolicy, this.viewerInfoPolicy, this.accessInheritance);
        }

        public Builder withAccessInheritance(AccessInheritance accessInheritance) {
            if (accessInheritance == null) {
                accessInheritance = AccessInheritance.INHERIT;
            }
            this.accessInheritance = accessInheritance;
            return this;
        }

        public Builder withAclUpdatePolicy(AclUpdatePolicy aclUpdatePolicy) {
            this.aclUpdatePolicy = aclUpdatePolicy;
            return this;
        }

        public Builder withForceAsync(Boolean bool) {
            this.forceAsync = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withMemberPolicy(MemberPolicy memberPolicy) {
            this.memberPolicy = memberPolicy;
            return this;
        }

        public Builder withSharedLinkPolicy(SharedLinkPolicy sharedLinkPolicy) {
            this.sharedLinkPolicy = sharedLinkPolicy;
            return this;
        }

        public Builder withViewerInfoPolicy(ViewerInfoPolicy viewerInfoPolicy) {
            this.viewerInfoPolicy = viewerInfoPolicy;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ShareFolderArgBase> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ShareFolderArgBase deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedLinkPolicy sharedLinkPolicy;
            ViewerInfoPolicy viewerInfoPolicy;
            String str2;
            AclUpdatePolicy aclUpdatePolicy;
            MemberPolicy memberPolicy;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                ViewerInfoPolicy viewerInfoPolicy2 = null;
                String str3 = null;
                MemberPolicy memberPolicy2 = null;
                AclUpdatePolicy aclUpdatePolicy2 = null;
                AccessInheritance accessInheritance = AccessInheritance.INHERIT;
                SharedLinkPolicy sharedLinkPolicy2 = null;
                loop0: while (true) {
                    sharedLinkPolicy = sharedLinkPolicy2;
                    viewerInfoPolicy = viewerInfoPolicy2;
                    str2 = str3;
                    aclUpdatePolicy = aclUpdatePolicy2;
                    memberPolicy = memberPolicy2;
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
                            StoneSerializer.skipValue(f61Var);
                        }
                    }
                    accessInheritance = AccessInheritance.Serializer.INSTANCE.deserialize(f61Var);
                    memberPolicy2 = memberPolicy;
                    sharedLinkPolicy2 = sharedLinkPolicy;
                    aclUpdatePolicy2 = aclUpdatePolicy;
                    str3 = str2;
                    viewerInfoPolicy2 = viewerInfoPolicy;
                }
                if (str2 != null) {
                    ShareFolderArgBase shareFolderArgBase = new ShareFolderArgBase(str2, aclUpdatePolicy, bool.booleanValue(), memberPolicy, sharedLinkPolicy, viewerInfoPolicy, accessInheritance);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(shareFolderArgBase, shareFolderArgBase.toStringMultiline());
                    return shareFolderArgBase;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ShareFolderArgBase shareFolderArgBase, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) shareFolderArgBase.path, w51Var);
            if (shareFolderArgBase.aclUpdatePolicy != null) {
                w51Var.mo5803("acl_update_policy");
                StoneSerializers.nullable(AclUpdatePolicy.Serializer.INSTANCE).serialize((StoneSerializer) shareFolderArgBase.aclUpdatePolicy, w51Var);
            }
            w51Var.mo5803("force_async");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(shareFolderArgBase.forceAsync), w51Var);
            if (shareFolderArgBase.memberPolicy != null) {
                w51Var.mo5803("member_policy");
                StoneSerializers.nullable(MemberPolicy.Serializer.INSTANCE).serialize((StoneSerializer) shareFolderArgBase.memberPolicy, w51Var);
            }
            if (shareFolderArgBase.sharedLinkPolicy != null) {
                w51Var.mo5803("shared_link_policy");
                StoneSerializers.nullable(SharedLinkPolicy.Serializer.INSTANCE).serialize((StoneSerializer) shareFolderArgBase.sharedLinkPolicy, w51Var);
            }
            if (shareFolderArgBase.viewerInfoPolicy != null) {
                w51Var.mo5803("viewer_info_policy");
                StoneSerializers.nullable(ViewerInfoPolicy.Serializer.INSTANCE).serialize((StoneSerializer) shareFolderArgBase.viewerInfoPolicy, w51Var);
            }
            w51Var.mo5803("access_inheritance");
            AccessInheritance.Serializer.INSTANCE.serialize(shareFolderArgBase.accessInheritance, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ShareFolderArgBase(String str) {
        this(str, null, false, null, null, null, AccessInheritance.INHERIT);
    }

    public ShareFolderArgBase(String str, AclUpdatePolicy aclUpdatePolicy, boolean z, MemberPolicy memberPolicy, SharedLinkPolicy sharedLinkPolicy, ViewerInfoPolicy viewerInfoPolicy, AccessInheritance accessInheritance) {
        this.aclUpdatePolicy = aclUpdatePolicy;
        this.forceAsync = z;
        this.memberPolicy = memberPolicy;
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        this.sharedLinkPolicy = sharedLinkPolicy;
        this.viewerInfoPolicy = viewerInfoPolicy;
        if (accessInheritance != null) {
            this.accessInheritance = accessInheritance;
        } else {
            jk.m6316("Required value for 'accessInheritance' is null");
            throw null;
        }
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        ShareFolderArgBase shareFolderArgBase;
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
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (shareFolderArgBase = (ShareFolderArgBase) obj).path) || str.equals(str2)) && (((aclUpdatePolicy = this.aclUpdatePolicy) == (aclUpdatePolicy2 = shareFolderArgBase.aclUpdatePolicy) || (aclUpdatePolicy != null && aclUpdatePolicy.equals(aclUpdatePolicy2))) && this.forceAsync == shareFolderArgBase.forceAsync && (((memberPolicy = this.memberPolicy) == (memberPolicy2 = shareFolderArgBase.memberPolicy) || (memberPolicy != null && memberPolicy.equals(memberPolicy2))) && (((sharedLinkPolicy = this.sharedLinkPolicy) == (sharedLinkPolicy2 = shareFolderArgBase.sharedLinkPolicy) || (sharedLinkPolicy != null && sharedLinkPolicy.equals(sharedLinkPolicy2))) && (((viewerInfoPolicy = this.viewerInfoPolicy) == (viewerInfoPolicy2 = shareFolderArgBase.viewerInfoPolicy) || (viewerInfoPolicy != null && viewerInfoPolicy.equals(viewerInfoPolicy2))) && ((accessInheritance = this.accessInheritance) == (accessInheritance2 = shareFolderArgBase.accessInheritance) || accessInheritance.equals(accessInheritance2))))));
        }
        return true;
    }

    public AccessInheritance getAccessInheritance() {
        return this.accessInheritance;
    }

    public AclUpdatePolicy getAclUpdatePolicy() {
        return this.aclUpdatePolicy;
    }

    public boolean getForceAsync() {
        return this.forceAsync;
    }

    public MemberPolicy getMemberPolicy() {
        return this.memberPolicy;
    }

    public String getPath() {
        return this.path;
    }

    public SharedLinkPolicy getSharedLinkPolicy() {
        return this.sharedLinkPolicy;
    }

    public ViewerInfoPolicy getViewerInfoPolicy() {
        return this.viewerInfoPolicy;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.aclUpdatePolicy, Boolean.valueOf(this.forceAsync), this.memberPolicy, this.path, this.sharedLinkPolicy, this.viewerInfoPolicy, this.accessInheritance});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
