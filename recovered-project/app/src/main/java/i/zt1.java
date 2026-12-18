package i;

import android.graphics.Color;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zt1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f17476;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f17477;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f17478;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float[] f17479;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f17480;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f17481;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f17482;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f17483;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f17484;

    public zt1(int i2, int i3) {
        this.f17483 = Color.red(i2);
        this.f17482 = Color.green(i2);
        this.f17484 = Color.blue(i2);
        this.f17478 = i2;
        this.f17476 = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zt1.class == obj.getClass()) {
            zt1 zt1Var = (zt1) obj;
            if (this.f17476 == zt1Var.f17476 && this.f17478 == zt1Var.f17478) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f17478 * 31) + this.f17476;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("zt1 [RGB: #");
        sb.append(Integer.toHexString(this.f17478));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(m10424()));
        sb.append("] [Population: ");
        sb.append(this.f17476);
        sb.append("] [Title Text: #");
        m10425();
        sb.append(Integer.toHexString(this.f17480));
        sb.append("] [Body Text: #");
        m10425();
        sb.append(Integer.toHexString(this.f17481));
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float[] m10424() {
        float[] fArr = this.f17479;
        if (fArr == null) {
            fArr = new float[3];
            this.f17479 = fArr;
        }
        os.m7753(this.f17483, this.f17482, this.f17484, fArr);
        return this.f17479;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r5 != (-1)) goto L17;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10425() {
        int m7749;
        if (this.f17477) {
            return;
        }
        int i2 = this.f17478;
        int m7747 = os.m7747(4.5f, -1, i2);
        int m77472 = os.m7747(3.0f, -1, i2);
        if (m7747 == -1 || m77472 == -1) {
            int m77473 = os.m7747(4.5f, -16777216, i2);
            int m77474 = os.m7747(3.0f, -16777216, i2);
            if (m77473 == -1 || m77474 == -1) {
                this.f17481 = m7747 != -1 ? os.m7749(-1, m7747) : os.m7749(-16777216, m77473);
            } else {
                this.f17481 = os.m7749(-16777216, m77473);
            }
            m7749 = os.m7749(-16777216, m77474);
            this.f17480 = m7749;
            this.f17477 = true;
        }
        this.f17481 = os.m7749(-1, m7747);
        m7749 = os.m7749(-1, m77472);
        this.f17480 = m7749;
        this.f17477 = true;
    }
}
