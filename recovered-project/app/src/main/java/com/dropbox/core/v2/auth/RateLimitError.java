package com.dropbox.core.v2.auth;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.auth.RateLimitReason;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RateLimitError {
    protected final RateLimitReason reason;
    protected final long retryAfter;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RateLimitError> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RateLimitError deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RateLimitError rateLimitError = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = 1L;
                RateLimitReason rateLimitReason = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("reason".equals(mo4081)) {
                        rateLimitReason = RateLimitReason.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("retry_after".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (rateLimitReason != null) {
                    rateLimitError = new RateLimitError(rateLimitReason, l.longValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(rateLimitError, rateLimitError.toStringMultiline());
                    return rateLimitError;
                }
                m5288 = "Required field \"reason\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return rateLimitError;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RateLimitError rateLimitError, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("reason");
            RateLimitReason.Serializer.INSTANCE.serialize(rateLimitError.reason, w51Var);
            w51Var.mo5803("retry_after");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(rateLimitError.retryAfter), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RateLimitError(RateLimitReason rateLimitReason) {
        this(rateLimitReason, 1L);
    }

    public RateLimitError(RateLimitReason rateLimitReason, long j) {
        if (rateLimitReason == null) {
            jk.m6316("Required value for 'reason' is null");
            throw null;
        }
        this.reason = rateLimitReason;
        this.retryAfter = j;
    }

    public boolean equals(Object obj) {
        RateLimitError rateLimitError;
        RateLimitReason rateLimitReason;
        RateLimitReason rateLimitReason2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((rateLimitReason = this.reason) == (rateLimitReason2 = (rateLimitError = (RateLimitError) obj).reason) || rateLimitReason.equals(rateLimitReason2)) && this.retryAfter == rateLimitError.retryAfter;
        }
        return true;
    }

    public RateLimitReason getReason() {
        return this.reason;
    }

    public long getRetryAfter() {
        return this.retryAfter;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.reason, Long.valueOf(this.retryAfter)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
