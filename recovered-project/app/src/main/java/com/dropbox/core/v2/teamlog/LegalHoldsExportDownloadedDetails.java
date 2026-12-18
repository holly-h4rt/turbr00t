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
public class LegalHoldsExportDownloadedDetails {
    protected final String exportName;
    protected final String fileName;
    protected final String legalHoldId;
    protected final String name;
    protected final String part;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final String exportName;
        protected String fileName;
        protected final String legalHoldId;
        protected final String name;
        protected String part;

        public Builder(String str, String str2, String str3) {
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
                jk.m6316("Required value for 'exportName' is null");
                throw null;
            }
            this.exportName = str3;
            this.part = null;
            this.fileName = null;
        }

        public LegalHoldsExportDownloadedDetails build() {
            return new LegalHoldsExportDownloadedDetails(this.legalHoldId, this.name, this.exportName, this.part, this.fileName);
        }

        public Builder withFileName(String str) {
            this.fileName = str;
            return this;
        }

        public Builder withPart(String str) {
            this.part = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<LegalHoldsExportDownloadedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldsExportDownloadedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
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
                String str6 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("legal_hold_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("export_name".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("part".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("file_name".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"legal_hold_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (str4 != null) {
                        LegalHoldsExportDownloadedDetails legalHoldsExportDownloadedDetails = new LegalHoldsExportDownloadedDetails(str2, str3, str4, str5, str6);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(legalHoldsExportDownloadedDetails, legalHoldsExportDownloadedDetails.toStringMultiline());
                        return legalHoldsExportDownloadedDetails;
                    }
                    m5288 = "Required field \"export_name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldsExportDownloadedDetails legalHoldsExportDownloadedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("legal_hold_id");
            zw1.m10459(zw1.m10459(StoneSerializers.string(), legalHoldsExportDownloadedDetails.legalHoldId, w51Var, "name"), legalHoldsExportDownloadedDetails.name, w51Var, "export_name").serialize((StoneSerializer) legalHoldsExportDownloadedDetails.exportName, w51Var);
            if (legalHoldsExportDownloadedDetails.part != null) {
                zw1.m10447("part", w51Var).serialize((StoneSerializer) legalHoldsExportDownloadedDetails.part, w51Var);
            }
            if (legalHoldsExportDownloadedDetails.fileName != null) {
                zw1.m10447("file_name", w51Var).serialize((StoneSerializer) legalHoldsExportDownloadedDetails.fileName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldsExportDownloadedDetails(String str, String str2, String str3) {
        this(str, str2, str3, null, null);
    }

    public LegalHoldsExportDownloadedDetails(String str, String str2, String str3, String str4, String str5) {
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
            jk.m6316("Required value for 'exportName' is null");
            throw null;
        }
        this.exportName = str3;
        this.part = str4;
        this.fileName = str5;
    }

    public static Builder newBuilder(String str, String str2, String str3) {
        return new Builder(str, str2, str3);
    }

    public boolean equals(Object obj) {
        LegalHoldsExportDownloadedDetails legalHoldsExportDownloadedDetails;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.legalHoldId) == (str2 = (legalHoldsExportDownloadedDetails = (LegalHoldsExportDownloadedDetails) obj).legalHoldId) || str.equals(str2)) && (((str3 = this.name) == (str4 = legalHoldsExportDownloadedDetails.name) || str3.equals(str4)) && (((str5 = this.exportName) == (str6 = legalHoldsExportDownloadedDetails.exportName) || str5.equals(str6)) && ((str7 = this.part) == (str8 = legalHoldsExportDownloadedDetails.part) || (str7 != null && str7.equals(str8))))))) {
            String str9 = this.fileName;
            String str10 = legalHoldsExportDownloadedDetails.fileName;
            if (str9 == str10) {
                return true;
            }
            if (str9 != null && str9.equals(str10)) {
                return true;
            }
        }
        return false;
    }

    public String getExportName() {
        return this.exportName;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getLegalHoldId() {
        return this.legalHoldId;
    }

    public String getName() {
        return this.name;
    }

    public String getPart() {
        return this.part;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.legalHoldId, this.name, this.exportName, this.part, this.fileName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
