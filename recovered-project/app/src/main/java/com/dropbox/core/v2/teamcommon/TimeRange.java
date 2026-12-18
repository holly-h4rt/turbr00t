package com.dropbox.core.v2.teamcommon;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TimeRange {
    protected final Date endTime;
    protected final Date startTime;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected Date startTime = null;
        protected Date endTime = null;

        public TimeRange build() {
            return new TimeRange(this.startTime, this.endTime);
        }

        public Builder withEndTime(Date date) {
            this.endTime = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withStartTime(Date date) {
            this.startTime = LangUtil.truncateMillis(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TimeRange> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TimeRange deserialize(f61 f61Var, boolean z) {
            String str;
            Date date = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            Date date2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("start_time".equals(mo4081)) {
                    date = (Date) vs1.m9743(f61Var);
                } else if ("end_time".equals(mo4081)) {
                    date2 = (Date) vs1.m9743(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            TimeRange timeRange = new TimeRange(date, date2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(timeRange, timeRange.toStringMultiline());
            return timeRange;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TimeRange timeRange, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (timeRange.startTime != null) {
                vs1.m9740("start_time", w51Var).serialize((StoneSerializer) timeRange.startTime, w51Var);
            }
            if (timeRange.endTime != null) {
                vs1.m9740("end_time", w51Var).serialize((StoneSerializer) timeRange.endTime, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TimeRange() {
        this(null, null);
    }

    public TimeRange(Date date, Date date2) {
        this.startTime = LangUtil.truncateMillis(date);
        this.endTime = LangUtil.truncateMillis(date2);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        TimeRange timeRange;
        Date date;
        Date date2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((date = this.startTime) == (date2 = (timeRange = (TimeRange) obj).startTime) || (date != null && date.equals(date2)))) {
            Date date3 = this.endTime;
            Date date4 = timeRange.endTime;
            if (date3 == date4) {
                return true;
            }
            if (date3 != null && date3.equals(date4)) {
                return true;
            }
        }
        return false;
    }

    public Date getEndTime() {
        return this.endTime;
    }

    public Date getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.startTime, this.endTime});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
