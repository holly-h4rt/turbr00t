package j$.time;

import com.google.firebase.installations.Utils;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class Duration implements Comparable<Duration>, Serializable {
    public static final Duration c = new Duration(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;
    public final long a;
    public final int b;

    static {
        BigInteger.valueOf(1000000000L);
    }

    public Duration(long j, int i2) {
        this.a = j;
        this.b = i2;
    }

    public static Duration ofSeconds(long j, long j2) {
        return r(Math.addExact(j, Math.floorDiv(j2, 1000000000L)), (int) Math.floorMod(j2, 1000000000L));
    }

    public static Duration r(long j, int i2) {
        return (((long) i2) | j) == 0 ? c : new Duration(j, i2);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static Duration t(long j) {
        long j2 = j / 1000000000;
        int i2 = (int) (j % 1000000000);
        if (i2 < 0) {
            i2 = (int) (i2 + 1000000000);
            j2--;
        }
        return r(j2, i2);
    }

    private Object writeReplace() {
        return new m((byte) 1, this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Duration duration) {
        Duration duration2 = duration;
        int compare = Long.compare(this.a, duration2.a);
        return compare == 0 ? this.b - duration2.b : compare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Duration) {
            Duration duration = (Duration) obj;
            if (this.a == duration.a && this.b == duration.b) {
                return true;
            }
        }
        return false;
    }

    public int getNano() {
        return this.b;
    }

    public long getSeconds() {
        return this.a;
    }

    public final int hashCode() {
        long j = this.a;
        return (this.b * 51) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        if (this == c) {
            return "PT0S";
        }
        long j = this.a;
        if (j < 0 && this.b > 0) {
            j++;
        }
        long j2 = j / Utils.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS;
        int i2 = (int) ((j % Utils.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS) / 60);
        int i3 = (int) (j % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j2 != 0) {
            sb.append(j2);
            sb.append('H');
        }
        if (i2 != 0) {
            sb.append(i2);
            sb.append('M');
        }
        if (i3 != 0 || this.b != 0 || sb.length() <= 2) {
            if (this.a >= 0 || this.b <= 0 || i3 != 0) {
                sb.append(i3);
            } else {
                sb.append("-0");
            }
            if (this.b > 0) {
                int length = sb.length();
                long j3 = this.a;
                int i4 = this.b;
                sb.append(j3 < 0 ? 2000000000 - i4 : i4 + 1000000000);
                while (sb.charAt(sb.length() - 1) == '0') {
                    sb.setLength(sb.length() - 1);
                }
                sb.setCharAt(length, '.');
            }
            sb.append('S');
        }
        return sb.toString();
    }
}
