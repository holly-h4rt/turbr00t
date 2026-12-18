package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.MemberAction;
import com.dropbox.core.v2.sharing.PermissionDeniedReason;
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
public class MemberPermission {
    protected final MemberAction action;
    protected final boolean allow;
    protected final PermissionDeniedReason reason;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MemberPermission> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberPermission deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberPermission memberPermission = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                MemberAction memberAction = null;
                Boolean bool = null;
                PermissionDeniedReason permissionDeniedReason = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("action".equals(mo4081)) {
                        memberAction = MemberAction.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("allow".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("reason".equals(mo4081)) {
                        permissionDeniedReason = (PermissionDeniedReason) StoneSerializers.nullable(PermissionDeniedReason.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (memberAction == null) {
                    m5288 = "Required field \"action\" missing.";
                } else {
                    if (bool != null) {
                        memberPermission = new MemberPermission(memberAction, bool.booleanValue(), permissionDeniedReason);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(memberPermission, memberPermission.toStringMultiline());
                        return memberPermission;
                    }
                    m5288 = "Required field \"allow\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberPermission;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberPermission memberPermission, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("action");
            MemberAction.Serializer.INSTANCE.serialize(memberPermission.action, w51Var);
            w51Var.mo5803("allow");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(memberPermission.allow), w51Var);
            if (memberPermission.reason != null) {
                w51Var.mo5803("reason");
                StoneSerializers.nullable(PermissionDeniedReason.Serializer.INSTANCE).serialize((StoneSerializer) memberPermission.reason, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberPermission(MemberAction memberAction, boolean z) {
        this(memberAction, z, null);
    }

    public MemberPermission(MemberAction memberAction, boolean z, PermissionDeniedReason permissionDeniedReason) {
        if (memberAction == null) {
            jk.m6316("Required value for 'action' is null");
            throw null;
        }
        this.action = memberAction;
        this.allow = z;
        this.reason = permissionDeniedReason;
    }

    public boolean equals(Object obj) {
        MemberPermission memberPermission;
        MemberAction memberAction;
        MemberAction memberAction2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((memberAction = this.action) == (memberAction2 = (memberPermission = (MemberPermission) obj).action) || memberAction.equals(memberAction2)) && this.allow == memberPermission.allow)) {
            PermissionDeniedReason permissionDeniedReason = this.reason;
            PermissionDeniedReason permissionDeniedReason2 = memberPermission.reason;
            if (permissionDeniedReason == permissionDeniedReason2) {
                return true;
            }
            if (permissionDeniedReason != null && permissionDeniedReason.equals(permissionDeniedReason2)) {
                return true;
            }
        }
        return false;
    }

    public MemberAction getAction() {
        return this.action;
    }

    public boolean getAllow() {
        return this.allow;
    }

    public PermissionDeniedReason getReason() {
        return this.reason;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.action, Boolean.valueOf(this.allow), this.reason});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
