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
public class LegalHoldsExportAHoldDetails {
    protected final String exportName;
    protected final String legalHoldId;
    protected final String name;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<LegalHoldsExportAHoldDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldsExportAHoldDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LegalHoldsExportAHoldDetails legalHoldsExportAHoldDetails = null;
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
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("legal_hold_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("export_name".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"legal_hold_id\" missing.";
                } else {
                    if (str3 != null) {
                        legalHoldsExportAHoldDetails = new LegalHoldsExportAHoldDetails(str2, str3, str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(legalHoldsExportAHoldDetails, legalHoldsExportAHoldDetails.toStringMultiline());
                        return legalHoldsExportAHoldDetails;
                    }
                    m5288 = "Required field \"name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return legalHoldsExportAHoldDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldsExportAHoldDetails legalHoldsExportAHoldDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("legal_hold_id");
            zw1.m10459(StoneSerializers.string(), legalHoldsExportAHoldDetails.legalHoldId, w51Var, "name").serialize((StoneSerializer) legalHoldsExportAHoldDetails.name, w51Var);
            if (legalHoldsExportAHoldDetails.exportName != null) {
                zw1.m10447("export_name", w51Var).serialize((StoneSerializer) legalHoldsExportAHoldDetails.exportName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldsExportAHoldDetails(String str, String str2) {
        this(str, str2, null);
    }

    public LegalHoldsExportAHoldDetails(String str, String str2, String str3) {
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
        this.exportName = str3;
    }

    public boolean equals(Object obj) {
        LegalHoldsExportAHoldDetails legalHoldsExportAHoldDetails;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.legalHoldId) == (str2 = (legalHoldsExportAHoldDetails = (LegalHoldsExportAHoldDetails) obj).legalHoldId) || str.equals(str2)) && ((str3 = this.name) == (str4 = legalHoldsExportAHoldDetails.name) || str3.equals(str4)))) {
            String str5 = this.exportName;
            String str6 = legalHoldsExportAHoldDetails.exportName;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public String getExportName() {
        return this.exportName;
    }

    public String getLegalHoldId() {
        return this.legalHoldId;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.legalHoldId, this.name, this.exportName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
