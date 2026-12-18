package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class gd0 implements Comparable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final hq f6101 = new hq(14);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final long f6102 = uv2.m9553(4611686018427387903L);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final long f6103 = uv2.m9553(-4611686018427387903L);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final long m5528(long j, id0 id0Var) {
        if (j == f6102) {
            return Long.MAX_VALUE;
        }
        if (j == f6103) {
            return Long.MIN_VALUE;
        }
        return id0Var.f7216.convert(j >> 1, ((((int) j) & 1) == 0 ? id0.NANOSECONDS : id0.MILLISECONDS).f7216);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final long m5529(long j, long j2) {
        long j3 = j2 / 1000000;
        long m9567 = uv2.m9567(j, j3);
        if (-4611686018426L > m9567 || m9567 >= 4611686018427L) {
            return uv2.m9553(m9567);
        }
        long j4 = ((m9567 * 1000000) + (j2 - (j3 * 1000000))) << 1;
        int i2 = hd0.f6588;
        return j4;
    }
}
