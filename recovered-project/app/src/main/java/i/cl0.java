package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cl0 extends do0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long f3775;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f3776;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f3777;

    public cl0(fg2 fg2Var, long j, boolean z) {
        super(fg2Var);
        this.f3775 = j;
        this.f3777 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [i.zk, java.lang.Object] */
    @Override // i.do0, i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        zkVar.getClass();
        long j2 = this.f3776;
        long j3 = this.f3775;
        if (j2 > j3) {
            j = 0;
        } else if (this.f3777) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1L;
            }
            j = Math.min(j, j4);
        }
        long mo3602 = this.f4551.mo3602(zkVar, j);
        if (mo3602 != -1) {
            this.f3776 += mo3602;
        }
        long j5 = this.f3776;
        if ((j5 >= j3 || mo3602 != -1) && j5 <= j3) {
            return mo3602;
        }
        if (mo3602 > 0 && j5 > j3) {
            long j6 = zkVar.f17356 - (j5 - j3);
            ?? obj = new Object();
            obj.mo3320(zkVar);
            zkVar.write(obj, j6);
            obj.skip(obj.f17356);
        }
        throw new IOException("expected " + j3 + " bytes but got " + this.f3776);
    }
}
