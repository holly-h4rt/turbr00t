package i;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class yl implements Iterable, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final wl f16823 = new wl(w21.f15530);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final p12 f16824;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f16825;

    static {
        f16824 = u5.m9447() ? new p12(26) : new p12(24);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m10148(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        l50.m6673(i2 >= 0 ? i3 < i2 ? vs1.m9735(i2, i3, "Beginning index larger than ending index: ", ", ") : vs1.m9735(i3, i4, "End index: ", " >= ") : f30.m5269(i2, "Beginning index: ", " < 0"));
        return 0;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static wl m10149(byte[] bArr, int i2, int i3) {
        byte[] copyOfRange;
        int i4 = i2 + i3;
        m10148(i2, i4, bArr.length);
        if (f16824.f11461 != 24) {
            copyOfRange = new byte[i3];
            System.arraycopy(bArr, i2, copyOfRange, 0, i3);
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, i2, i4);
        }
        return new wl(copyOfRange);
    }

    public final int hashCode() {
        int i2 = this.f16825;
        if (i2 == 0) {
            int size = size();
            wl wlVar = (wl) this;
            int mo9495 = wlVar.mo9495();
            int i3 = size;
            for (int i4 = mo9495; i4 < mo9495 + size; i4++) {
                i3 = (i3 * 31) + wlVar.f15808[i4];
            }
            i2 = i3 == 0 ? 1 : i3;
            this.f16825 = i2;
        }
        return i2;
    }

    public abstract int size();

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = bd3.m3761(this);
        } else {
            wl wlVar = (wl) this;
            int m10148 = m10148(0, 47, wlVar.size());
            concat = bd3.m3761(m10148 == 0 ? f16823 : new ul(wlVar.f15808, wlVar.mo9495(), m10148)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return vs1.m9757(sb, concat, "\">");
    }

    /* renamed from: ۦۖ۠ */
    public abstract byte mo9494(int i2);

    /* renamed from: ۦۖۢ */
    public abstract void mo9496(int i2, byte[] bArr);

    /* renamed from: ۦۖ۫ */
    public abstract byte mo9497(int i2);
}
