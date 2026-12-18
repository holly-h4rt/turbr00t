package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final long[] f2932;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final byte[] f2933;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(yp.f16917);
        bytes.getClass();
        f2933 = bytes;
        f2932 = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String m3573(zk zkVar, long j) {
        if (j > 0) {
            long j2 = j - 1;
            if (zkVar.m10394(j2) == 13) {
                String m10402 = zkVar.m10402(j2, yp.f16917);
                zkVar.skip(2L);
                return m10402;
            }
        }
        String m104022 = zkVar.m10402(j, yp.f16917);
        zkVar.skip(1L);
        return m104022;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final boolean m3574(pc2 pc2Var, int i2, byte[] bArr, int i3, int i4) {
        int i5 = pc2Var.f11639;
        byte[] bArr2 = pc2Var.f11638;
        while (i3 < i4) {
            if (i2 == i5) {
                pc2Var = pc2Var.f11634;
                pc2Var.getClass();
                byte[] bArr3 = pc2Var.f11638;
                bArr2 = bArr3;
                i2 = pc2Var.f11637;
                i5 = pc2Var.f11639;
            }
            if (bArr2[i2] != bArr[i3]) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }
}
