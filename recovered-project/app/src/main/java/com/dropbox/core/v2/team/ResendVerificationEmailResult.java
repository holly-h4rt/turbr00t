package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.UserResendResult;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ResendVerificationEmailResult {
    protected final List<UserResendResult> results;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ResendVerificationEmailResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ResendVerificationEmailResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ResendVerificationEmailResult resendVerificationEmailResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("results", f61Var)) {
                        list = (List) StoneSerializers.list(UserResendResult.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    resendVerificationEmailResult = new ResendVerificationEmailResult(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(resendVerificationEmailResult, resendVerificationEmailResult.toStringMultiline());
                    return resendVerificationEmailResult;
                }
                m5288 = "Required field \"results\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return resendVerificationEmailResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ResendVerificationEmailResult resendVerificationEmailResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("results");
            StoneSerializers.list(UserResendResult.Serializer.INSTANCE).serialize((StoneSerializer) resendVerificationEmailResult.results, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ResendVerificationEmailResult(List<UserResendResult> list) {
        if (list == null) {
            jk.m6316("Required value for 'results' is null");
            throw null;
        }
        Iterator<UserResendResult> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'results' is null");
                throw null;
            }
        }
        this.results = list;
    }

    public boolean equals(Object obj) {
        List<UserResendResult> list;
        List<UserResendResult> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.results) == (list2 = ((ResendVerificationEmailResult) obj).results) || list.equals(list2));
        }
        return true;
    }

    public List<UserResendResult> getResults() {
        return this.results;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.results});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
