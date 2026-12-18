package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.UserSecondaryEmailsArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ResendVerificationEmailArg {
    protected final List<UserSecondaryEmailsArg> emailsToResend;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ResendVerificationEmailArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ResendVerificationEmailArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ResendVerificationEmailArg resendVerificationEmailArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("emails_to_resend", f61Var)) {
                        list = (List) StoneSerializers.list(UserSecondaryEmailsArg.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    resendVerificationEmailArg = new ResendVerificationEmailArg(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(resendVerificationEmailArg, resendVerificationEmailArg.toStringMultiline());
                    return resendVerificationEmailArg;
                }
                m5288 = "Required field \"emails_to_resend\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return resendVerificationEmailArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ResendVerificationEmailArg resendVerificationEmailArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("emails_to_resend");
            StoneSerializers.list(UserSecondaryEmailsArg.Serializer.INSTANCE).serialize((StoneSerializer) resendVerificationEmailArg.emailsToResend, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ResendVerificationEmailArg(List<UserSecondaryEmailsArg> list) {
        if (list == null) {
            jk.m6316("Required value for 'emailsToResend' is null");
            throw null;
        }
        Iterator<UserSecondaryEmailsArg> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'emailsToResend' is null");
                throw null;
            }
        }
        this.emailsToResend = list;
    }

    public boolean equals(Object obj) {
        List<UserSecondaryEmailsArg> list;
        List<UserSecondaryEmailsArg> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.emailsToResend) == (list2 = ((ResendVerificationEmailArg) obj).emailsToResend) || list.equals(list2));
        }
        return true;
    }

    public List<UserSecondaryEmailsArg> getEmailsToResend() {
        return this.emailsToResend;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.emailsToResend});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
