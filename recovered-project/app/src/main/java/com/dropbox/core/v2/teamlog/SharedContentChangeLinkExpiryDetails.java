package com.dropbox.core.v2.teamlog;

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
/* loaded from: classes2.dex */
public class SharedContentChangeLinkExpiryDetails {
    protected final Date newValue;
    protected final Date previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected Date newValue = null;
        protected Date previousValue = null;

        public SharedContentChangeLinkExpiryDetails build() {
            return new SharedContentChangeLinkExpiryDetails(this.newValue, this.previousValue);
        }

        public Builder withNewValue(Date date) {
            this.newValue = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withPreviousValue(Date date) {
            this.previousValue = LangUtil.truncateMillis(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentChangeLinkExpiryDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentChangeLinkExpiryDetails deserialize(f61 f61Var, boolean z) {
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
                if ("new_value".equals(mo4081)) {
                    date = (Date) vs1.m9743(f61Var);
                } else if ("previous_value".equals(mo4081)) {
                    date2 = (Date) vs1.m9743(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SharedContentChangeLinkExpiryDetails sharedContentChangeLinkExpiryDetails = new SharedContentChangeLinkExpiryDetails(date, date2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(sharedContentChangeLinkExpiryDetails, sharedContentChangeLinkExpiryDetails.toStringMultiline());
            return sharedContentChangeLinkExpiryDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentChangeLinkExpiryDetails sharedContentChangeLinkExpiryDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (sharedContentChangeLinkExpiryDetails.newValue != null) {
                vs1.m9740("new_value", w51Var).serialize((StoneSerializer) sharedContentChangeLinkExpiryDetails.newValue, w51Var);
            }
            if (sharedContentChangeLinkExpiryDetails.previousValue != null) {
                vs1.m9740("previous_value", w51Var).serialize((StoneSerializer) sharedContentChangeLinkExpiryDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentChangeLinkExpiryDetails() {
        this(null, null);
    }

    public SharedContentChangeLinkExpiryDetails(Date date, Date date2) {
        this.newValue = LangUtil.truncateMillis(date);
        this.previousValue = LangUtil.truncateMillis(date2);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        SharedContentChangeLinkExpiryDetails sharedContentChangeLinkExpiryDetails;
        Date date;
        Date date2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((date = this.newValue) == (date2 = (sharedContentChangeLinkExpiryDetails = (SharedContentChangeLinkExpiryDetails) obj).newValue) || (date != null && date.equals(date2)))) {
            Date date3 = this.previousValue;
            Date date4 = sharedContentChangeLinkExpiryDetails.previousValue;
            if (date3 == date4) {
                return true;
            }
            if (date3 != null && date3.equals(date4)) {
                return true;
            }
        }
        return false;
    }

    public Date getNewValue() {
        return this.newValue;
    }

    public Date getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
