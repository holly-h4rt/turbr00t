package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.LinkAccessLevel;
import com.dropbox.core.v2.sharing.LinkAudience;
import com.dropbox.core.v2.sharing.LinkAudienceOption;
import com.dropbox.core.v2.sharing.RequestedVisibility;
import com.dropbox.core.v2.sharing.ResolvedVisibility;
import com.dropbox.core.v2.sharing.SharedLinkAccessFailureReason;
import com.dropbox.core.v2.sharing.VisibilityPolicy;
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
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LinkPermissions {
    protected final boolean allowComments;
    protected final boolean allowDownload;
    protected final List<LinkAudienceOption> audienceOptions;
    protected final boolean canAllowDownload;
    protected final boolean canDisallowDownload;
    protected final boolean canRemoveExpiry;
    protected final Boolean canRemovePassword;
    protected final boolean canRevoke;
    protected final boolean canSetExpiry;
    protected final Boolean canSetPassword;
    protected final Boolean canUseExtendedSharingControls;
    protected final LinkAudience effectiveAudience;
    protected final LinkAccessLevel linkAccessLevel;
    protected final RequestedVisibility requestedVisibility;
    protected final Boolean requirePassword;
    protected final ResolvedVisibility resolvedVisibility;
    protected final SharedLinkAccessFailureReason revokeFailureReason;
    protected final boolean teamRestrictsComments;
    protected final List<VisibilityPolicy> visibilityPolicies;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected final boolean allowComments;
        protected final boolean allowDownload;
        protected List<LinkAudienceOption> audienceOptions;
        protected final boolean canAllowDownload;
        protected final boolean canDisallowDownload;
        protected final boolean canRemoveExpiry;
        protected Boolean canRemovePassword;
        protected final boolean canRevoke;
        protected final boolean canSetExpiry;
        protected Boolean canSetPassword;
        protected Boolean canUseExtendedSharingControls;
        protected LinkAudience effectiveAudience;
        protected LinkAccessLevel linkAccessLevel;
        protected RequestedVisibility requestedVisibility;
        protected Boolean requirePassword;
        protected ResolvedVisibility resolvedVisibility;
        protected SharedLinkAccessFailureReason revokeFailureReason;
        protected final boolean teamRestrictsComments;
        protected final List<VisibilityPolicy> visibilityPolicies;

        public Builder(boolean z, List<VisibilityPolicy> list, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
            this.canRevoke = z;
            if (list == null) {
                jk.m6316("Required value for 'visibilityPolicies' is null");
                throw null;
            }
            Iterator<VisibilityPolicy> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'visibilityPolicies' is null");
                    throw null;
                }
            }
            this.visibilityPolicies = list;
            this.canSetExpiry = z2;
            this.canRemoveExpiry = z3;
            this.allowDownload = z4;
            this.canAllowDownload = z5;
            this.canDisallowDownload = z6;
            this.allowComments = z7;
            this.teamRestrictsComments = z8;
            this.resolvedVisibility = null;
            this.requestedVisibility = null;
            this.revokeFailureReason = null;
            this.effectiveAudience = null;
            this.linkAccessLevel = null;
            this.audienceOptions = null;
            this.canSetPassword = null;
            this.canRemovePassword = null;
            this.requirePassword = null;
            this.canUseExtendedSharingControls = null;
        }

        public LinkPermissions build() {
            return new LinkPermissions(this.canRevoke, this.visibilityPolicies, this.canSetExpiry, this.canRemoveExpiry, this.allowDownload, this.canAllowDownload, this.canDisallowDownload, this.allowComments, this.teamRestrictsComments, this.resolvedVisibility, this.requestedVisibility, this.revokeFailureReason, this.effectiveAudience, this.linkAccessLevel, this.audienceOptions, this.canSetPassword, this.canRemovePassword, this.requirePassword, this.canUseExtendedSharingControls);
        }

        public Builder withAudienceOptions(List<LinkAudienceOption> list) {
            if (list != null) {
                Iterator<LinkAudienceOption> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'audienceOptions' is null");
                        return null;
                    }
                }
            }
            this.audienceOptions = list;
            return this;
        }

        public Builder withCanRemovePassword(Boolean bool) {
            this.canRemovePassword = bool;
            return this;
        }

        public Builder withCanSetPassword(Boolean bool) {
            this.canSetPassword = bool;
            return this;
        }

        public Builder withCanUseExtendedSharingControls(Boolean bool) {
            this.canUseExtendedSharingControls = bool;
            return this;
        }

        public Builder withEffectiveAudience(LinkAudience linkAudience) {
            this.effectiveAudience = linkAudience;
            return this;
        }

        public Builder withLinkAccessLevel(LinkAccessLevel linkAccessLevel) {
            this.linkAccessLevel = linkAccessLevel;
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

        public Builder withResolvedVisibility(ResolvedVisibility resolvedVisibility) {
            this.resolvedVisibility = resolvedVisibility;
            return this;
        }

        public Builder withRevokeFailureReason(SharedLinkAccessFailureReason sharedLinkAccessFailureReason) {
            this.revokeFailureReason = sharedLinkAccessFailureReason;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LinkPermissions> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LinkPermissions deserialize(f61 f61Var, boolean z) {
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
                Boolean bool2 = null;
                Boolean bool3 = null;
                List list = null;
                Boolean bool4 = null;
                Boolean bool5 = null;
                Boolean bool6 = null;
                Boolean bool7 = null;
                Boolean bool8 = null;
                ResolvedVisibility resolvedVisibility = null;
                RequestedVisibility requestedVisibility = null;
                SharedLinkAccessFailureReason sharedLinkAccessFailureReason = null;
                LinkAudience linkAudience = null;
                LinkAccessLevel linkAccessLevel = null;
                List list2 = null;
                Boolean bool9 = null;
                Boolean bool10 = null;
                Boolean bool11 = null;
                Boolean bool12 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("can_revoke".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("visibility_policies".equals(mo4081)) {
                        list = (List) StoneSerializers.list(VisibilityPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("can_set_expiry".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("can_remove_expiry".equals(mo4081)) {
                        bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("allow_download".equals(mo4081)) {
                        bool4 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("can_allow_download".equals(mo4081)) {
                        bool5 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("can_disallow_download".equals(mo4081)) {
                        bool6 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("allow_comments".equals(mo4081)) {
                        bool7 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("team_restricts_comments".equals(mo4081)) {
                        bool8 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("resolved_visibility".equals(mo4081)) {
                        resolvedVisibility = (ResolvedVisibility) StoneSerializers.nullable(ResolvedVisibility.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("requested_visibility".equals(mo4081)) {
                        requestedVisibility = (RequestedVisibility) StoneSerializers.nullable(RequestedVisibility.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("revoke_failure_reason".equals(mo4081)) {
                        sharedLinkAccessFailureReason = (SharedLinkAccessFailureReason) StoneSerializers.nullable(SharedLinkAccessFailureReason.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("effective_audience".equals(mo4081)) {
                        linkAudience = (LinkAudience) StoneSerializers.nullable(LinkAudience.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("link_access_level".equals(mo4081)) {
                        linkAccessLevel = (LinkAccessLevel) StoneSerializers.nullable(LinkAccessLevel.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("audience_options".equals(mo4081)) {
                        list2 = (List) StoneSerializers.nullable(StoneSerializers.list(LinkAudienceOption.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("can_set_password".equals(mo4081)) {
                        bool9 = (Boolean) zw1.m10456(f61Var);
                    } else if ("can_remove_password".equals(mo4081)) {
                        bool10 = (Boolean) zw1.m10456(f61Var);
                    } else if ("require_password".equals(mo4081)) {
                        bool11 = (Boolean) zw1.m10456(f61Var);
                    } else if ("can_use_extended_sharing_controls".equals(mo4081)) {
                        bool12 = (Boolean) zw1.m10456(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (bool == null) {
                    m5288 = "Required field \"can_revoke\" missing.";
                } else if (list == null) {
                    m5288 = "Required field \"visibility_policies\" missing.";
                } else if (bool2 == null) {
                    m5288 = "Required field \"can_set_expiry\" missing.";
                } else if (bool3 == null) {
                    m5288 = "Required field \"can_remove_expiry\" missing.";
                } else if (bool4 == null) {
                    m5288 = "Required field \"allow_download\" missing.";
                } else if (bool5 == null) {
                    m5288 = "Required field \"can_allow_download\" missing.";
                } else if (bool6 == null) {
                    m5288 = "Required field \"can_disallow_download\" missing.";
                } else if (bool7 == null) {
                    m5288 = "Required field \"allow_comments\" missing.";
                } else {
                    if (bool8 != null) {
                        LinkPermissions linkPermissions = new LinkPermissions(bool.booleanValue(), list, bool2.booleanValue(), bool3.booleanValue(), bool4.booleanValue(), bool5.booleanValue(), bool6.booleanValue(), bool7.booleanValue(), bool8.booleanValue(), resolvedVisibility, requestedVisibility, sharedLinkAccessFailureReason, linkAudience, linkAccessLevel, list2, bool9, bool10, bool11, bool12);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(linkPermissions, linkPermissions.toStringMultiline());
                        return linkPermissions;
                    }
                    m5288 = "Required field \"team_restricts_comments\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LinkPermissions linkPermissions, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("can_revoke");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(linkPermissions.canRevoke), w51Var);
            w51Var.mo5803("visibility_policies");
            vs1.m9744(linkPermissions.allowComments, vs1.m9744(linkPermissions.canDisallowDownload, vs1.m9744(linkPermissions.canAllowDownload, vs1.m9744(linkPermissions.allowDownload, vs1.m9744(linkPermissions.canRemoveExpiry, vs1.m9744(linkPermissions.canSetExpiry, vs1.m9739(StoneSerializers.list(VisibilityPolicy.Serializer.INSTANCE), linkPermissions.visibilityPolicies, w51Var, "can_set_expiry"), w51Var, "can_remove_expiry"), w51Var, "allow_download"), w51Var, "can_allow_download"), w51Var, "can_disallow_download"), w51Var, "allow_comments"), w51Var, "team_restricts_comments").serialize((StoneSerializer) Boolean.valueOf(linkPermissions.teamRestrictsComments), w51Var);
            if (linkPermissions.resolvedVisibility != null) {
                w51Var.mo5803("resolved_visibility");
                StoneSerializers.nullable(ResolvedVisibility.Serializer.INSTANCE).serialize((StoneSerializer) linkPermissions.resolvedVisibility, w51Var);
            }
            if (linkPermissions.requestedVisibility != null) {
                w51Var.mo5803("requested_visibility");
                StoneSerializers.nullable(RequestedVisibility.Serializer.INSTANCE).serialize((StoneSerializer) linkPermissions.requestedVisibility, w51Var);
            }
            if (linkPermissions.revokeFailureReason != null) {
                w51Var.mo5803("revoke_failure_reason");
                StoneSerializers.nullable(SharedLinkAccessFailureReason.Serializer.INSTANCE).serialize((StoneSerializer) linkPermissions.revokeFailureReason, w51Var);
            }
            if (linkPermissions.effectiveAudience != null) {
                w51Var.mo5803("effective_audience");
                StoneSerializers.nullable(LinkAudience.Serializer.INSTANCE).serialize((StoneSerializer) linkPermissions.effectiveAudience, w51Var);
            }
            if (linkPermissions.linkAccessLevel != null) {
                w51Var.mo5803("link_access_level");
                StoneSerializers.nullable(LinkAccessLevel.Serializer.INSTANCE).serialize((StoneSerializer) linkPermissions.linkAccessLevel, w51Var);
            }
            if (linkPermissions.audienceOptions != null) {
                w51Var.mo5803("audience_options");
                StoneSerializers.nullable(StoneSerializers.list(LinkAudienceOption.Serializer.INSTANCE)).serialize((StoneSerializer) linkPermissions.audienceOptions, w51Var);
            }
            if (linkPermissions.canSetPassword != null) {
                zw1.m10453("can_set_password", w51Var).serialize((StoneSerializer) linkPermissions.canSetPassword, w51Var);
            }
            if (linkPermissions.canRemovePassword != null) {
                zw1.m10453("can_remove_password", w51Var).serialize((StoneSerializer) linkPermissions.canRemovePassword, w51Var);
            }
            if (linkPermissions.requirePassword != null) {
                zw1.m10453("require_password", w51Var).serialize((StoneSerializer) linkPermissions.requirePassword, w51Var);
            }
            if (linkPermissions.canUseExtendedSharingControls != null) {
                zw1.m10453("can_use_extended_sharing_controls", w51Var).serialize((StoneSerializer) linkPermissions.canUseExtendedSharingControls, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LinkPermissions(boolean z, List<VisibilityPolicy> list, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this(z, list, z2, z3, z4, z5, z6, z7, z8, null, null, null, null, null, null, null, null, null, null);
    }

    public LinkPermissions(boolean z, List<VisibilityPolicy> list, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, ResolvedVisibility resolvedVisibility, RequestedVisibility requestedVisibility, SharedLinkAccessFailureReason sharedLinkAccessFailureReason, LinkAudience linkAudience, LinkAccessLevel linkAccessLevel, List<LinkAudienceOption> list2, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.resolvedVisibility = resolvedVisibility;
        this.requestedVisibility = requestedVisibility;
        this.canRevoke = z;
        this.revokeFailureReason = sharedLinkAccessFailureReason;
        this.effectiveAudience = linkAudience;
        this.linkAccessLevel = linkAccessLevel;
        if (list == null) {
            jk.m6316("Required value for 'visibilityPolicies' is null");
            throw null;
        }
        Iterator<VisibilityPolicy> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'visibilityPolicies' is null");
                throw null;
            }
        }
        this.visibilityPolicies = list;
        this.canSetExpiry = z2;
        this.canRemoveExpiry = z3;
        this.allowDownload = z4;
        this.canAllowDownload = z5;
        this.canDisallowDownload = z6;
        this.allowComments = z7;
        this.teamRestrictsComments = z8;
        if (list2 != null) {
            Iterator<LinkAudienceOption> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    jk.m6316("An item in list 'audienceOptions' is null");
                    throw null;
                }
            }
        }
        this.audienceOptions = list2;
        this.canSetPassword = bool;
        this.canRemovePassword = bool2;
        this.requirePassword = bool3;
        this.canUseExtendedSharingControls = bool4;
    }

    public static Builder newBuilder(boolean z, List<VisibilityPolicy> list, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        return new Builder(z, list, z2, z3, z4, z5, z6, z7, z8);
    }

    public boolean equals(Object obj) {
        List<VisibilityPolicy> list;
        List<VisibilityPolicy> list2;
        ResolvedVisibility resolvedVisibility;
        ResolvedVisibility resolvedVisibility2;
        RequestedVisibility requestedVisibility;
        RequestedVisibility requestedVisibility2;
        SharedLinkAccessFailureReason sharedLinkAccessFailureReason;
        SharedLinkAccessFailureReason sharedLinkAccessFailureReason2;
        LinkAudience linkAudience;
        LinkAudience linkAudience2;
        LinkAccessLevel linkAccessLevel;
        LinkAccessLevel linkAccessLevel2;
        List<LinkAudienceOption> list3;
        List<LinkAudienceOption> list4;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        Boolean bool6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            LinkPermissions linkPermissions = (LinkPermissions) obj;
            if (this.canRevoke == linkPermissions.canRevoke && (((list = this.visibilityPolicies) == (list2 = linkPermissions.visibilityPolicies) || list.equals(list2)) && this.canSetExpiry == linkPermissions.canSetExpiry && this.canRemoveExpiry == linkPermissions.canRemoveExpiry && this.allowDownload == linkPermissions.allowDownload && this.canAllowDownload == linkPermissions.canAllowDownload && this.canDisallowDownload == linkPermissions.canDisallowDownload && this.allowComments == linkPermissions.allowComments && this.teamRestrictsComments == linkPermissions.teamRestrictsComments && (((resolvedVisibility = this.resolvedVisibility) == (resolvedVisibility2 = linkPermissions.resolvedVisibility) || (resolvedVisibility != null && resolvedVisibility.equals(resolvedVisibility2))) && (((requestedVisibility = this.requestedVisibility) == (requestedVisibility2 = linkPermissions.requestedVisibility) || (requestedVisibility != null && requestedVisibility.equals(requestedVisibility2))) && (((sharedLinkAccessFailureReason = this.revokeFailureReason) == (sharedLinkAccessFailureReason2 = linkPermissions.revokeFailureReason) || (sharedLinkAccessFailureReason != null && sharedLinkAccessFailureReason.equals(sharedLinkAccessFailureReason2))) && (((linkAudience = this.effectiveAudience) == (linkAudience2 = linkPermissions.effectiveAudience) || (linkAudience != null && linkAudience.equals(linkAudience2))) && (((linkAccessLevel = this.linkAccessLevel) == (linkAccessLevel2 = linkPermissions.linkAccessLevel) || (linkAccessLevel != null && linkAccessLevel.equals(linkAccessLevel2))) && (((list3 = this.audienceOptions) == (list4 = linkPermissions.audienceOptions) || (list3 != null && list3.equals(list4))) && (((bool = this.canSetPassword) == (bool2 = linkPermissions.canSetPassword) || (bool != null && bool.equals(bool2))) && (((bool3 = this.canRemovePassword) == (bool4 = linkPermissions.canRemovePassword) || (bool3 != null && bool3.equals(bool4))) && ((bool5 = this.requirePassword) == (bool6 = linkPermissions.requirePassword) || (bool5 != null && bool5.equals(bool6))))))))))))) {
                Boolean bool7 = this.canUseExtendedSharingControls;
                Boolean bool8 = linkPermissions.canUseExtendedSharingControls;
                if (bool7 == bool8) {
                    return true;
                }
                if (bool7 != null && bool7.equals(bool8)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean getAllowComments() {
        return this.allowComments;
    }

    public boolean getAllowDownload() {
        return this.allowDownload;
    }

    public List<LinkAudienceOption> getAudienceOptions() {
        return this.audienceOptions;
    }

    public boolean getCanAllowDownload() {
        return this.canAllowDownload;
    }

    public boolean getCanDisallowDownload() {
        return this.canDisallowDownload;
    }

    public boolean getCanRemoveExpiry() {
        return this.canRemoveExpiry;
    }

    public Boolean getCanRemovePassword() {
        return this.canRemovePassword;
    }

    public boolean getCanRevoke() {
        return this.canRevoke;
    }

    public boolean getCanSetExpiry() {
        return this.canSetExpiry;
    }

    public Boolean getCanSetPassword() {
        return this.canSetPassword;
    }

    public Boolean getCanUseExtendedSharingControls() {
        return this.canUseExtendedSharingControls;
    }

    public LinkAudience getEffectiveAudience() {
        return this.effectiveAudience;
    }

    public LinkAccessLevel getLinkAccessLevel() {
        return this.linkAccessLevel;
    }

    public RequestedVisibility getRequestedVisibility() {
        return this.requestedVisibility;
    }

    public Boolean getRequirePassword() {
        return this.requirePassword;
    }

    public ResolvedVisibility getResolvedVisibility() {
        return this.resolvedVisibility;
    }

    public SharedLinkAccessFailureReason getRevokeFailureReason() {
        return this.revokeFailureReason;
    }

    public boolean getTeamRestrictsComments() {
        return this.teamRestrictsComments;
    }

    public List<VisibilityPolicy> getVisibilityPolicies() {
        return this.visibilityPolicies;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.resolvedVisibility, this.requestedVisibility, Boolean.valueOf(this.canRevoke), this.revokeFailureReason, this.effectiveAudience, this.linkAccessLevel, this.visibilityPolicies, Boolean.valueOf(this.canSetExpiry), Boolean.valueOf(this.canRemoveExpiry), Boolean.valueOf(this.allowDownload), Boolean.valueOf(this.canAllowDownload), Boolean.valueOf(this.canDisallowDownload), Boolean.valueOf(this.allowComments), Boolean.valueOf(this.teamRestrictsComments), this.audienceOptions, this.canSetPassword, this.canRemovePassword, this.requirePassword, this.canUseExtendedSharingControls});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
