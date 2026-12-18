package com.dropbox.core.v2.teamlog;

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
/* loaded from: classes2.dex */
public class LegalHoldsChangeHoldDetailsDetails {
    protected final String legalHoldId;
    protected final String name;
    protected final String newValue;
    protected final String previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<LegalHoldsChangeHoldDetailsDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldsChangeHoldDetailsDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LegalHoldsChangeHoldDetailsDetails legalHoldsChangeHoldDetailsDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("legal_hold_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        str5 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"legal_hold_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (str5 != null) {
                        legalHoldsChangeHoldDetailsDetails = new LegalHoldsChangeHoldDetailsDetails(str2, str3, str4, str5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(legalHoldsChangeHoldDetailsDetails, legalHoldsChangeHoldDetailsDetails.toStringMultiline());
                        return legalHoldsChangeHoldDetailsDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return legalHoldsChangeHoldDetailsDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldsChangeHoldDetailsDetails legalHoldsChangeHoldDetailsDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("legal_hold_id");
            zw1.m10459(zw1.m10459(zw1.m10459(StoneSerializers.string(), legalHoldsChangeHoldDetailsDetails.legalHoldId, w51Var, "name"), legalHoldsChangeHoldDetailsDetails.name, w51Var, "previous_value"), legalHoldsChangeHoldDetailsDetails.previousValue, w51Var, "new_value").serialize((StoneSerializer) legalHoldsChangeHoldDetailsDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldsChangeHoldDetailsDetails(String str, String str2, String str3, String str4) {
        if (str == null) {
            jk.m6316("Required value for 'legalHoldId' is null");
            throw null;
        }
        this.legalHoldId = str;
        if (str2 == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = str3;
        if (str4 != null) {
            this.newValue = str4;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        LegalHoldsChangeHoldDetailsDetails legalHoldsChangeHoldDetailsDetails;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.legalHoldId) == (str2 = (legalHoldsChangeHoldDetailsDetails = (LegalHoldsChangeHoldDetailsDetails) obj).legalHoldId) || str.equals(str2)) && (((str3 = this.name) == (str4 = legalHoldsChangeHoldDetailsDetails.name) || str3.equals(str4)) && (((str5 = this.previousValue) == (str6 = legalHoldsChangeHoldDetailsDetails.previousValue) || str5.equals(str6)) && ((str7 = this.newValue) == (str8 = legalHoldsChangeHoldDetailsDetails.newValue) || str7.equals(str8))));
        }
        return true;
    }

    public String getLegalHoldId() {
        return this.legalHoldId;
    }

    public String getName() {
        return this.name;
    }

    public String getNewValue() {
        return this.newValue;
    }

    public String getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.legalHoldId, this.name, this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
