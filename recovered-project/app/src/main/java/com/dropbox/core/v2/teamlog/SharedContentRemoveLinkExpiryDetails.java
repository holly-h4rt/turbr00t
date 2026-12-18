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
import i.zw1;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SharedContentRemoveLinkExpiryDetails {
    protected final Date previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentRemoveLinkExpiryDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentRemoveLinkExpiryDetails deserialize(f61 f61Var, boolean z) {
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
            while (((cu1) f61Var).f3865 == o61.f10578) {
                if (zw1.m10458("previous_value", f61Var)) {
                    date = (Date) vs1.m9743(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SharedContentRemoveLinkExpiryDetails sharedContentRemoveLinkExpiryDetails = new SharedContentRemoveLinkExpiryDetails(date);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(sharedContentRemoveLinkExpiryDetails, sharedContentRemoveLinkExpiryDetails.toStringMultiline());
            return sharedContentRemoveLinkExpiryDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentRemoveLinkExpiryDetails sharedContentRemoveLinkExpiryDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (sharedContentRemoveLinkExpiryDetails.previousValue != null) {
                vs1.m9740("previous_value", w51Var).serialize((StoneSerializer) sharedContentRemoveLinkExpiryDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentRemoveLinkExpiryDetails() {
        this(null);
    }

    public SharedContentRemoveLinkExpiryDetails(Date date) {
        this.previousValue = LangUtil.truncateMillis(date);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            Date date = this.previousValue;
            Date date2 = ((SharedContentRemoveLinkExpiryDetails) obj).previousValue;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public Date getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
