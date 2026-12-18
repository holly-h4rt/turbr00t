package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class iu2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static iu2 f7432;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public long f7433;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f7434;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7435 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public long f7436;

    public /* synthetic */ iu2() {
    }

    public iu2(int i2) {
        this.f7434 = i2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m6158(iu2 iu2Var, long j, long j2, int i2) {
        if ((i2 & 1) != 0) {
            j = 0;
        }
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        synchronized (iu2Var) {
            if (j < 0) {
                throw new IllegalStateException("Check failed.");
            }
            if (j2 < 0) {
                throw new IllegalStateException("Check failed.");
            }
            long j3 = iu2Var.f7436 + j;
            iu2Var.f7436 = j3;
            long j4 = iu2Var.f7433 + j2;
            iu2Var.f7433 = j4;
            if (j4 > j3) {
                throw new IllegalStateException("Check failed.");
            }
        }
    }

    public String toString() {
        if (this.f7435 != 1) {
            return super.toString();
        }
        return "WindowCounter(streamId=" + this.f7434 + ", total=" + this.f7436 + ", acknowledged=" + this.f7433 + ", unacknowledged=" + m6159() + ')';
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public synchronized long m6159() {
        return this.f7436 - this.f7433;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m6160(double d, double d2, long j) {
        double d3 = (0.01720197f * (((float) (j - 946728000000L)) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(r3 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r3) * 3.4906598739326E-4d) + (Math.sin(d3) * 0.03341960161924362d) + d3 + 1.796593063d + 3.141592653589793d;
        double sin2 = (Math.sin(2.0d * sin) * (-0.0069d)) + (Math.sin(d3) * 0.0053d) + ((float) Math.round((r2 - 9.0E-4f) - r6)) + 9.0E-4f + ((-d2) / 360.0d);
        double asin = Math.asin(Math.sin(sin) * 0.3979486262630266d);
        double d4 = d * 0.01745329238474369d;
        double sin3 = ((-0.10452846616578243d) - (Math.sin(asin) * Math.sin(d4))) / (Math.cos(asin) * Math.cos(d4));
        if (sin3 >= 1.0d) {
            this.f7434 = 1;
        } else {
            if (sin3 > -1.0d) {
                double acos = (float) (Math.acos(sin3) / 6.283185307179586d);
                this.f7436 = Math.round((sin2 + acos) * 8.64E7d) + 946728000000L;
                long round = Math.round((sin2 - acos) * 8.64E7d) + 946728000000L;
                this.f7433 = round;
                if (round >= j || this.f7436 <= j) {
                    this.f7434 = 1;
                    return;
                } else {
                    this.f7434 = 0;
                    return;
                }
            }
            this.f7434 = 0;
        }
        this.f7436 = -1L;
        this.f7433 = -1L;
    }
}
