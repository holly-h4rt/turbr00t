package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ResellerRole;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MemberChangeResellerRoleDetails {
    protected final ResellerRole newValue;
    protected final ResellerRole previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberChangeResellerRoleDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberChangeResellerRoleDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberChangeResellerRoleDetails memberChangeResellerRoleDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ResellerRole resellerRole = null;
                ResellerRole resellerRole2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        resellerRole = ResellerRole.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        resellerRole2 = ResellerRole.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (resellerRole == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (resellerRole2 != null) {
                        memberChangeResellerRoleDetails = new MemberChangeResellerRoleDetails(resellerRole, resellerRole2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(memberChangeResellerRoleDetails, memberChangeResellerRoleDetails.toStringMultiline());
                        return memberChangeResellerRoleDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberChangeResellerRoleDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberChangeResellerRoleDetails memberChangeResellerRoleDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            ResellerRole.Serializer serializer = ResellerRole.Serializer.INSTANCE;
            serializer.serialize(memberChangeResellerRoleDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(memberChangeResellerRoleDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberChangeResellerRoleDetails(ResellerRole resellerRole, ResellerRole resellerRole2) {
        if (resellerRole == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = resellerRole;
        if (resellerRole2 != null) {
            this.previousValue = resellerRole2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        MemberChangeResellerRoleDetails memberChangeResellerRoleDetails;
        ResellerRole resellerRole;
        ResellerRole resellerRole2;
        ResellerRole resellerRole3;
        ResellerRole resellerRole4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((resellerRole = this.newValue) == (resellerRole2 = (memberChangeResellerRoleDetails = (MemberChangeResellerRoleDetails) obj).newValue) || resellerRole.equals(resellerRole2)) && ((resellerRole3 = this.previousValue) == (resellerRole4 = memberChangeResellerRoleDetails.previousValue) || resellerRole3.equals(resellerRole4));
        }
        return true;
    }

    public ResellerRole getNewValue() {
        return this.newValue;
    }

    public ResellerRole getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
