package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AlphaResolvedVisibility;
import com.dropbox.core.v2.sharing.RequestedVisibility;
import com.dropbox.core.v2.sharing.VisibilityPolicyDisallowedReason;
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
public class VisibilityPolicy {
    protected final boolean allowed;
    protected final VisibilityPolicyDisallowedReason disallowedReason;
    protected final RequestedVisibility policy;
    protected final AlphaResolvedVisibility resolvedPolicy;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<VisibilityPolicy> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public VisibilityPolicy deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            VisibilityPolicy visibilityPolicy = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                RequestedVisibility requestedVisibility = null;
                AlphaResolvedVisibility alphaResolvedVisibility = null;
                Boolean bool = null;
                VisibilityPolicyDisallowedReason visibilityPolicyDisallowedReason = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("policy".equals(mo4081)) {
                        requestedVisibility = RequestedVisibility.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("resolved_policy".equals(mo4081)) {
                        alphaResolvedVisibility = AlphaResolvedVisibility.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("allowed".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("disallowed_reason".equals(mo4081)) {
                        visibilityPolicyDisallowedReason = (VisibilityPolicyDisallowedReason) StoneSerializers.nullable(VisibilityPolicyDisallowedReason.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (requestedVisibility == null) {
                    m5288 = "Required field \"policy\" missing.";
                } else if (alphaResolvedVisibility == null) {
                    m5288 = "Required field \"resolved_policy\" missing.";
                } else {
                    if (bool != null) {
                        visibilityPolicy = new VisibilityPolicy(requestedVisibility, alphaResolvedVisibility, bool.booleanValue(), visibilityPolicyDisallowedReason);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(visibilityPolicy, visibilityPolicy.toStringMultiline());
                        return visibilityPolicy;
                    }
                    m5288 = "Required field \"allowed\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return visibilityPolicy;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(VisibilityPolicy visibilityPolicy, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("policy");
            RequestedVisibility.Serializer.INSTANCE.serialize(visibilityPolicy.policy, w51Var);
            w51Var.mo5803("resolved_policy");
            AlphaResolvedVisibility.Serializer.INSTANCE.serialize(visibilityPolicy.resolvedPolicy, w51Var);
            w51Var.mo5803("allowed");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(visibilityPolicy.allowed), w51Var);
            if (visibilityPolicy.disallowedReason != null) {
                w51Var.mo5803("disallowed_reason");
                StoneSerializers.nullable(VisibilityPolicyDisallowedReason.Serializer.INSTANCE).serialize((StoneSerializer) visibilityPolicy.disallowedReason, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public VisibilityPolicy(RequestedVisibility requestedVisibility, AlphaResolvedVisibility alphaResolvedVisibility, boolean z) {
        this(requestedVisibility, alphaResolvedVisibility, z, null);
    }

    public VisibilityPolicy(RequestedVisibility requestedVisibility, AlphaResolvedVisibility alphaResolvedVisibility, boolean z, VisibilityPolicyDisallowedReason visibilityPolicyDisallowedReason) {
        if (requestedVisibility == null) {
            jk.m6316("Required value for 'policy' is null");
            throw null;
        }
        this.policy = requestedVisibility;
        if (alphaResolvedVisibility == null) {
            jk.m6316("Required value for 'resolvedPolicy' is null");
            throw null;
        }
        this.resolvedPolicy = alphaResolvedVisibility;
        this.allowed = z;
        this.disallowedReason = visibilityPolicyDisallowedReason;
    }

    public boolean equals(Object obj) {
        VisibilityPolicy visibilityPolicy;
        RequestedVisibility requestedVisibility;
        RequestedVisibility requestedVisibility2;
        AlphaResolvedVisibility alphaResolvedVisibility;
        AlphaResolvedVisibility alphaResolvedVisibility2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((requestedVisibility = this.policy) == (requestedVisibility2 = (visibilityPolicy = (VisibilityPolicy) obj).policy) || requestedVisibility.equals(requestedVisibility2)) && (((alphaResolvedVisibility = this.resolvedPolicy) == (alphaResolvedVisibility2 = visibilityPolicy.resolvedPolicy) || alphaResolvedVisibility.equals(alphaResolvedVisibility2)) && this.allowed == visibilityPolicy.allowed))) {
            VisibilityPolicyDisallowedReason visibilityPolicyDisallowedReason = this.disallowedReason;
            VisibilityPolicyDisallowedReason visibilityPolicyDisallowedReason2 = visibilityPolicy.disallowedReason;
            if (visibilityPolicyDisallowedReason == visibilityPolicyDisallowedReason2) {
                return true;
            }
            if (visibilityPolicyDisallowedReason != null && visibilityPolicyDisallowedReason.equals(visibilityPolicyDisallowedReason2)) {
                return true;
            }
        }
        return false;
    }

    public boolean getAllowed() {
        return this.allowed;
    }

    public VisibilityPolicyDisallowedReason getDisallowedReason() {
        return this.disallowedReason;
    }

    public RequestedVisibility getPolicy() {
        return this.policy;
    }

    public AlphaResolvedVisibility getResolvedPolicy() {
        return this.resolvedPolicy;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.policy, this.resolvedPolicy, Boolean.valueOf(this.allowed), this.disallowedReason});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
