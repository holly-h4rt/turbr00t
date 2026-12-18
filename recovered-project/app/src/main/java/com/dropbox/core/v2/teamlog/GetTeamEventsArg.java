package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamcommon.TimeRange;
import com.dropbox.core.v2.teamlog.EventCategory;
import com.dropbox.core.v2.teamlog.EventTypeArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GetTeamEventsArg {
    protected final String accountId;
    protected final EventCategory category;
    protected final EventTypeArg eventType;
    protected final long limit;
    protected final TimeRange time;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected long limit = 1000;
        protected String accountId = null;
        protected TimeRange time = null;
        protected EventCategory category = null;
        protected EventTypeArg eventType = null;

        public GetTeamEventsArg build() {
            return new GetTeamEventsArg(this.limit, this.accountId, this.time, this.category, this.eventType);
        }

        public Builder withAccountId(String str) {
            String str2;
            if (str != null) {
                if (str.length() >= 40) {
                    str2 = str.length() > 40 ? "String 'accountId' is longer than 40" : "String 'accountId' is shorter than 40";
                }
                jk.m6316(str2);
                return null;
            }
            this.accountId = str;
            return this;
        }

        public Builder withCategory(EventCategory eventCategory) {
            this.category = eventCategory;
            return this;
        }

        public Builder withEventType(EventTypeArg eventTypeArg) {
            this.eventType = eventTypeArg;
            return this;
        }

        public Builder withLimit(Long l) {
            String str;
            if (l.longValue() < 1) {
                str = "Number 'limit' is smaller than 1L";
            } else {
                if (l.longValue() <= 1000) {
                    this.limit = l.longValue();
                    return this;
                }
                str = "Number 'limit' is larger than 1000L";
            }
            jk.m6316(str);
            return null;
        }

        public Builder withTime(TimeRange timeRange) {
            this.time = timeRange;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GetTeamEventsArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetTeamEventsArg deserialize(f61 f61Var, boolean z) {
            String str;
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
            Long l = 1000L;
            String str2 = null;
            TimeRange timeRange = null;
            EventCategory eventCategory = null;
            EventTypeArg eventTypeArg = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("limit".equals(mo4081)) {
                    l = StoneSerializers.uInt32().deserialize(f61Var);
                } else if ("account_id".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("time".equals(mo4081)) {
                    timeRange = (TimeRange) StoneSerializers.nullableStruct(TimeRange.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("category".equals(mo4081)) {
                    eventCategory = (EventCategory) StoneSerializers.nullable(EventCategory.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("event_type".equals(mo4081)) {
                    eventTypeArg = (EventTypeArg) StoneSerializers.nullable(EventTypeArg.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            GetTeamEventsArg getTeamEventsArg = new GetTeamEventsArg(l.longValue(), str2, timeRange, eventCategory, eventTypeArg);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(getTeamEventsArg, getTeamEventsArg.toStringMultiline());
            return getTeamEventsArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetTeamEventsArg getTeamEventsArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("limit");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(getTeamEventsArg.limit), w51Var);
            if (getTeamEventsArg.accountId != null) {
                zw1.m10447("account_id", w51Var).serialize((StoneSerializer) getTeamEventsArg.accountId, w51Var);
            }
            if (getTeamEventsArg.time != null) {
                w51Var.mo5803("time");
                StoneSerializers.nullableStruct(TimeRange.Serializer.INSTANCE).serialize((StructSerializer) getTeamEventsArg.time, w51Var);
            }
            if (getTeamEventsArg.category != null) {
                w51Var.mo5803("category");
                StoneSerializers.nullable(EventCategory.Serializer.INSTANCE).serialize((StoneSerializer) getTeamEventsArg.category, w51Var);
            }
            if (getTeamEventsArg.eventType != null) {
                w51Var.mo5803("event_type");
                StoneSerializers.nullable(EventTypeArg.Serializer.INSTANCE).serialize((StoneSerializer) getTeamEventsArg.eventType, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetTeamEventsArg() {
        this(1000L, null, null, null, null);
    }

    public GetTeamEventsArg(long j, String str, TimeRange timeRange, EventCategory eventCategory, EventTypeArg eventTypeArg) {
        if (j < 1) {
            jk.m6316("Number 'limit' is smaller than 1L");
            throw null;
        }
        if (j > 1000) {
            jk.m6316("Number 'limit' is larger than 1000L");
            throw null;
        }
        this.limit = j;
        if (str != null) {
            if (str.length() < 40) {
                jk.m6316("String 'accountId' is shorter than 40");
                throw null;
            }
            if (str.length() > 40) {
                jk.m6316("String 'accountId' is longer than 40");
                throw null;
            }
        }
        this.accountId = str;
        this.time = timeRange;
        this.category = eventCategory;
        this.eventType = eventTypeArg;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        TimeRange timeRange;
        TimeRange timeRange2;
        EventCategory eventCategory;
        EventCategory eventCategory2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            GetTeamEventsArg getTeamEventsArg = (GetTeamEventsArg) obj;
            if (this.limit == getTeamEventsArg.limit && (((str = this.accountId) == (str2 = getTeamEventsArg.accountId) || (str != null && str.equals(str2))) && (((timeRange = this.time) == (timeRange2 = getTeamEventsArg.time) || (timeRange != null && timeRange.equals(timeRange2))) && ((eventCategory = this.category) == (eventCategory2 = getTeamEventsArg.category) || (eventCategory != null && eventCategory.equals(eventCategory2)))))) {
                EventTypeArg eventTypeArg = this.eventType;
                EventTypeArg eventTypeArg2 = getTeamEventsArg.eventType;
                if (eventTypeArg == eventTypeArg2) {
                    return true;
                }
                if (eventTypeArg != null && eventTypeArg.equals(eventTypeArg2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public EventCategory getCategory() {
        return this.category;
    }

    public EventTypeArg getEventType() {
        return this.eventType;
    }

    public long getLimit() {
        return this.limit;
    }

    public TimeRange getTime() {
        return this.time;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.limit), this.accountId, this.time, this.category, this.eventType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
