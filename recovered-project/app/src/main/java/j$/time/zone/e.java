package j$.time.zone;

import com.google.firebase.installations.Utils;
import j$.time.LocalTime;
import j$.time.ZoneOffset;
import j$.time.j;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;
    public final j a;
    public final byte b;
    public final j$.time.c c;
    public final LocalTime d;
    public final boolean e;
    public final d f;
    public final ZoneOffset g;
    public final ZoneOffset h;

    /* renamed from: i, reason: collision with root package name */
    public final ZoneOffset f18718i;

    public e(j jVar, int i2, j$.time.c cVar, LocalTime localTime, boolean z, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.a = jVar;
        this.b = (byte) i2;
        this.c = cVar;
        this.d = localTime;
        this.e = z;
        this.f = dVar;
        this.g = zoneOffset;
        this.h = zoneOffset2;
        this.f18718i = zoneOffset3;
    }

    public static e a(DataInput dataInput) {
        LocalTime localTime;
        int readInt = dataInput.readInt();
        j E = j.E(readInt >>> 28);
        int i2 = ((264241152 & readInt) >>> 22) - 32;
        int i3 = (3670016 & readInt) >>> 19;
        j$.time.c r = i3 == 0 ? null : j$.time.c.r(i3);
        int i4 = (507904 & readInt) >>> 14;
        d dVar = d.values()[(readInt & 12288) >>> 12];
        int i5 = (readInt & 4080) >>> 4;
        int i6 = (readInt & 12) >>> 2;
        int i7 = readInt & 3;
        if (i4 == 31) {
            long readInt2 = dataInput.readInt();
            LocalTime localTime2 = LocalTime.e;
            j$.time.temporal.a.SECOND_OF_DAY.I(readInt2);
            int i8 = (int) (readInt2 / Utils.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS);
            long j = readInt2 - (i8 * 3600);
            localTime = LocalTime.t(i8, (int) (j / 60), (int) (j - (r14 * 60)), 0);
        } else {
            int i9 = i4 % 24;
            LocalTime localTime3 = LocalTime.e;
            j$.time.temporal.a.HOUR_OF_DAY.I(i9);
            localTime = LocalTime.h[i9];
        }
        ZoneOffset ofTotalSeconds = ZoneOffset.ofTotalSeconds(i5 == 255 ? dataInput.readInt() : (i5 - 128) * 900);
        ZoneOffset ofTotalSeconds2 = ZoneOffset.ofTotalSeconds(i6 == 3 ? dataInput.readInt() : (i6 * 1800) + ofTotalSeconds.getTotalSeconds());
        ZoneOffset ofTotalSeconds3 = ZoneOffset.ofTotalSeconds(i7 == 3 ? dataInput.readInt() : (i7 * 1800) + ofTotalSeconds.getTotalSeconds());
        boolean z = i4 == 24;
        Objects.requireNonNull(E, "month");
        Objects.requireNonNull(localTime, "time");
        Objects.requireNonNull(dVar, "timeDefnition");
        Objects.requireNonNull(ofTotalSeconds, "standardOffset");
        Objects.requireNonNull(ofTotalSeconds2, "offsetBefore");
        Objects.requireNonNull(ofTotalSeconds3, "offsetAfter");
        if (i2 < -28 || i2 > 31 || i2 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z && !localTime.equals(LocalTime.g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (localTime.getNano() == 0) {
            return new e(E, i2, r, localTime, z, dVar, ofTotalSeconds, ofTotalSeconds2, ofTotalSeconds3);
        }
        throw new IllegalArgumentException("Time's nano-of-second must be zero");
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final void b(DataOutput dataOutput) {
        int P = this.e ? 86400 : this.d.P();
        int totalSeconds = this.g.getTotalSeconds();
        int totalSeconds2 = this.h.getTotalSeconds() - totalSeconds;
        int totalSeconds3 = this.f18718i.getTotalSeconds() - totalSeconds;
        int hour = P % 3600 == 0 ? this.e ? 24 : this.d.getHour() : 31;
        int i2 = totalSeconds % 900 == 0 ? (totalSeconds / 900) + 128 : 255;
        int i3 = (totalSeconds2 == 0 || totalSeconds2 == 1800 || totalSeconds2 == 3600) ? totalSeconds2 / 1800 : 3;
        int i4 = (totalSeconds3 == 0 || totalSeconds3 == 1800 || totalSeconds3 == 3600) ? totalSeconds3 / 1800 : 3;
        j$.time.c cVar = this.c;
        dataOutput.writeInt((this.a.getValue() << 28) + ((this.b + 32) << 22) + ((cVar == null ? 0 : cVar.getValue()) << 19) + (hour << 14) + (this.f.ordinal() << 12) + (i2 << 4) + (i3 << 2) + i4);
        if (hour == 31) {
            dataOutput.writeInt(P);
        }
        if (i2 == 255) {
            dataOutput.writeInt(totalSeconds);
        }
        if (i3 == 3) {
            dataOutput.writeInt(this.h.getTotalSeconds());
        }
        if (i4 == 3) {
            dataOutput.writeInt(this.f18718i.getTotalSeconds());
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (this.a != eVar.a || this.b != eVar.b || this.c != eVar.c || this.f != eVar.f || !this.d.equals(eVar.d) || this.e != eVar.e || !this.g.equals(eVar.g) || !this.h.equals(eVar.h) || !this.f18718i.equals(eVar.f18718i)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int P = ((this.d.P() + (this.e ? 1 : 0)) << 15) + (this.a.ordinal() << 11) + ((this.b + 32) << 5);
        j$.time.c cVar = this.c;
        return this.f18718i.a ^ ((this.g.a ^ (this.f.ordinal() + (P + ((cVar == null ? 7 : cVar.ordinal()) << 2)))) ^ this.h.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TransitionRule[");
        sb.append(this.f18718i.a - this.h.a > 0 ? "Gap " : "Overlap ");
        sb.append(this.h);
        sb.append(" to ");
        sb.append(this.f18718i);
        sb.append(", ");
        j$.time.c cVar = this.c;
        if (cVar != null) {
            byte b = this.b;
            sb.append(cVar.name());
            if (b == -1) {
                str = " on or before last day of ";
            } else if (b < 0) {
                sb.append(" on or before last day minus ");
                sb.append((-this.b) - 1);
                str = " of ";
            } else {
                sb.append(" on or after ");
            }
            sb.append(str);
            sb.append(this.a.name());
            sb.append(" at ");
            sb.append(!this.e ? "24:00" : this.d.toString());
            sb.append(" ");
            sb.append(this.f);
            sb.append(", standard offset ");
            sb.append(this.g);
            sb.append(']');
            return sb.toString();
        }
        sb.append(this.a.name());
        sb.append(' ');
        sb.append((int) this.b);
        sb.append(" at ");
        sb.append(!this.e ? "24:00" : this.d.toString());
        sb.append(" ");
        sb.append(this.f);
        sb.append(", standard offset ");
        sb.append(this.g);
        sb.append(']');
        return sb.toString();
    }
}
