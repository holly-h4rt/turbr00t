package i;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xj2 implements AutoCloseable {

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final ug0 f16304 = new ug0(Math.min(100663296L, Runtime.getRuntime().maxMemory() / 4));

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f16305;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f16306;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f16307;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ug0 f16308;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long f16309;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f16310;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ArrayList f16311;

    public xj2() {
        this(new ug0(67108864L));
    }

    public xj2(ug0 ug0Var) {
        this.f16311 = new ArrayList();
        this.f16308 = ug0Var;
        this.f16309 = Math.min(67108864L, ug0Var.f14677);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f16308) {
            if (this.f16307) {
                return;
            }
            this.f16307 = true;
            boolean z = this.f16306;
            if (!z) {
                Iterator it = this.f16311.iterator();
                while (it.hasNext()) {
                    ((Bitmap) it.next()).recycle();
                }
            }
            this.f16311.clear();
            synchronized (this.f16308) {
                this.f16308.f14676 -= this.f16310;
                this.f16310 = 0L;
            }
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m9920(long j) {
        zj2.m10392();
        synchronized (this.f16308) {
            if (this.f16307) {
                throw new IllegalStateException("Subtitle budget is closed");
            }
            if (j >= 0) {
                long j2 = this.f16309;
                long j3 = this.f16310;
                if (j <= j2 - j3) {
                    ug0 ug0Var = this.f16308;
                    long j4 = ug0Var.f14677;
                    long j5 = ug0Var.f14676;
                    if (j <= j4 - j5) {
                        this.f16310 = j3 + j;
                        ug0Var.f14676 = j5 + j;
                    }
                }
            }
            throw new wj2();
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int[] m9921(int i2, int i3) {
        if (!qe3.m8510(i2, i3)) {
            jk.m6316("Invalid subtitle bitmap size");
            return null;
        }
        int i4 = i2 * i3;
        m9920(i4 << 2);
        return new int[i4];
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m9922(Bitmap bitmap, long j) {
        try {
            long allocationByteCount = bitmap.getAllocationByteCount() - j;
            if (allocationByteCount > 0) {
                m9920(allocationByteCount);
            }
            this.f16311.add(bitmap);
        } catch (Throwable th) {
            bitmap.recycle();
            throw th;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9923() {
        synchronized (this.f16308) {
            if (this.f16307) {
                throw new IllegalStateException("Subtitle budget is closed");
            }
            this.f16306 = true;
            this.f16311.clear();
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final long m9924(int i2, int i3) {
        if (!qe3.m8510(i2, i3)) {
            jk.m6316("Invalid subtitle bitmap size");
            return 0L;
        }
        long j = (i2 * i3) << 2;
        if (this.f16305 >= 4096) {
            throw new wj2();
        }
        m9920(j);
        this.f16305++;
        return j;
    }
}
