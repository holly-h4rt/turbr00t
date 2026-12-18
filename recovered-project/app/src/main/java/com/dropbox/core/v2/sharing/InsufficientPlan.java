package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class InsufficientPlan {
    protected final String message;
    protected final String upsellUrl;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<InsufficientPlan> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public InsufficientPlan deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            InsufficientPlan insufficientPlan = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("message".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("upsell_url".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    insufficientPlan = new InsufficientPlan(str2, str3);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(insufficientPlan, insufficientPlan.toStringMultiline());
                    return insufficientPlan;
                }
                m5288 = "Required field \"message\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return insufficientPlan;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(InsufficientPlan insufficientPlan, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("message");
            StoneSerializers.string().serialize((StoneSerializer<String>) insufficientPlan.message, w51Var);
            if (insufficientPlan.upsellUrl != null) {
                zw1.m10447("upsell_url", w51Var).serialize((StoneSerializer) insufficientPlan.upsellUrl, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public InsufficientPlan(String str) {
        this(str, null);
    }

    public InsufficientPlan(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'message' is null");
            throw null;
        }
        this.message = str;
        this.upsellUrl = str2;
    }

    public boolean equals(Object obj) {
        InsufficientPlan insufficientPlan;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.message) == (str2 = (insufficientPlan = (InsufficientPlan) obj).message) || str.equals(str2))) {
            String str3 = this.upsellUrl;
            String str4 = insufficientPlan.upsellUrl;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getMessage() {
        return this.message;
    }

    public String getUpsellUrl() {
        return this.upsellUrl;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.message, this.upsellUrl});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
