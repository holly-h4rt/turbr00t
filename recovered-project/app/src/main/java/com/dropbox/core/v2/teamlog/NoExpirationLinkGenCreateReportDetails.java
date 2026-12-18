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
import i.w51;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class NoExpirationLinkGenCreateReportDetails {
    protected final Date endDate;
    protected final Date startDate;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<NoExpirationLinkGenCreateReportDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public NoExpirationLinkGenCreateReportDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            NoExpirationLinkGenCreateReportDetails noExpirationLinkGenCreateReportDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Date date = null;
                Date date2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("start_date".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("end_date".equals(mo4081)) {
                        date2 = StoneSerializers.timestamp().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (date == null) {
                    m5288 = "Required field \"start_date\" missing.";
                } else {
                    if (date2 != null) {
                        noExpirationLinkGenCreateReportDetails = new NoExpirationLinkGenCreateReportDetails(date, date2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(noExpirationLinkGenCreateReportDetails, noExpirationLinkGenCreateReportDetails.toStringMultiline());
                        return noExpirationLinkGenCreateReportDetails;
                    }
                    m5288 = "Required field \"end_date\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return noExpirationLinkGenCreateReportDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(NoExpirationLinkGenCreateReportDetails noExpirationLinkGenCreateReportDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("start_date");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) noExpirationLinkGenCreateReportDetails.startDate, w51Var);
            w51Var.mo5803("end_date");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) noExpirationLinkGenCreateReportDetails.endDate, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public NoExpirationLinkGenCreateReportDetails(Date date, Date date2) {
        if (date == null) {
            jk.m6316("Required value for 'startDate' is null");
            throw null;
        }
        this.startDate = LangUtil.truncateMillis(date);
        if (date2 != null) {
            this.endDate = LangUtil.truncateMillis(date2);
        } else {
            jk.m6316("Required value for 'endDate' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        NoExpirationLinkGenCreateReportDetails noExpirationLinkGenCreateReportDetails;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((date = this.startDate) == (date2 = (noExpirationLinkGenCreateReportDetails = (NoExpirationLinkGenCreateReportDetails) obj).startDate) || date.equals(date2)) && ((date3 = this.endDate) == (date4 = noExpirationLinkGenCreateReportDetails.endDate) || date3.equals(date4));
        }
        return true;
    }

    public Date getEndDate() {
        return this.endDate;
    }

    public Date getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.startDate, this.endDate});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
