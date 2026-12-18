package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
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
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class LegalHoldsActivateAHoldDetails {
    protected final Date endDate;
    protected final String legalHoldId;
    protected final String name;
    protected final Date startDate;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<LegalHoldsActivateAHoldDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldsActivateAHoldDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LegalHoldsActivateAHoldDetails legalHoldsActivateAHoldDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                Date date = null;
                Date date2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("legal_hold_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("start_date".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("end_date".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"legal_hold_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (date != null) {
                        legalHoldsActivateAHoldDetails = new LegalHoldsActivateAHoldDetails(str2, str3, date, date2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(legalHoldsActivateAHoldDetails, legalHoldsActivateAHoldDetails.toStringMultiline());
                        return legalHoldsActivateAHoldDetails;
                    }
                    m5288 = "Required field \"start_date\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return legalHoldsActivateAHoldDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldsActivateAHoldDetails legalHoldsActivateAHoldDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("legal_hold_id");
            zw1.m10459(StoneSerializers.string(), legalHoldsActivateAHoldDetails.legalHoldId, w51Var, "name").serialize((StoneSerializer) legalHoldsActivateAHoldDetails.name, w51Var);
            w51Var.mo5803("start_date");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) legalHoldsActivateAHoldDetails.startDate, w51Var);
            if (legalHoldsActivateAHoldDetails.endDate != null) {
                vs1.m9740("end_date", w51Var).serialize((StoneSerializer) legalHoldsActivateAHoldDetails.endDate, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldsActivateAHoldDetails(String str, String str2, Date date) {
        this(str, str2, date, null);
    }

    public LegalHoldsActivateAHoldDetails(String str, String str2, Date date, Date date2) {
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
        if (date == null) {
            jk.m6316("Required value for 'startDate' is null");
            throw null;
        }
        this.startDate = LangUtil.truncateMillis(date);
        this.endDate = LangUtil.truncateMillis(date2);
    }

    public boolean equals(Object obj) {
        LegalHoldsActivateAHoldDetails legalHoldsActivateAHoldDetails;
        String str;
        String str2;
        String str3;
        String str4;
        Date date;
        Date date2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.legalHoldId) == (str2 = (legalHoldsActivateAHoldDetails = (LegalHoldsActivateAHoldDetails) obj).legalHoldId) || str.equals(str2)) && (((str3 = this.name) == (str4 = legalHoldsActivateAHoldDetails.name) || str3.equals(str4)) && ((date = this.startDate) == (date2 = legalHoldsActivateAHoldDetails.startDate) || date.equals(date2))))) {
            Date date3 = this.endDate;
            Date date4 = legalHoldsActivateAHoldDetails.endDate;
            if (date3 == date4) {
                return true;
            }
            if (date3 != null && date3.equals(date4)) {
                return true;
            }
        }
        return false;
    }

    public Date getEndDate() {
        return this.endDate;
    }

    public String getLegalHoldId() {
        return this.legalHoldId;
    }

    public String getName() {
        return this.name;
    }

    public Date getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.legalHoldId, this.name, this.startDate, this.endDate});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
