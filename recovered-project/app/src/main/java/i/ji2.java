package i;

import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ji2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final my1 f7842;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final sh2 f7843;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f7844;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f7845;

    public ji2(my1 my1Var, sh2 sh2Var, boolean z, int i2) {
        my1Var.getClass();
        sh2Var.getClass();
        this.f7842 = my1Var;
        this.f7843 = sh2Var;
        this.f7845 = z;
        this.f7844 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        de3 m7338;
        boolean z = this.f7845;
        my1 my1Var = this.f7842;
        sh2 sh2Var = this.f7843;
        int i2 = this.f7844;
        my1Var.getClass();
        if (!z) {
            String str = sh2Var.f13479.f16205;
            synchronized (my1Var.f9920) {
                if (my1Var.f9922.get(str) != null) {
                    qb1.m8390().getClass();
                } else {
                    Set set = (Set) my1Var.f9927.get(str);
                    if (set != null && set.contains(sh2Var)) {
                        m7338 = my1Var.m7338(str);
                    }
                }
            }
            qb1 m8390 = qb1.m8390();
            qb1.m8389("StopWorkRunnable");
            String str2 = this.f7843.f13479.f16205;
            m8390.getClass();
        }
        String str3 = sh2Var.f13479.f16205;
        synchronized (my1Var.f9920) {
            m7338 = my1Var.m7338(str3);
        }
        my1.m7337(m7338, i2);
        qb1 m83902 = qb1.m8390();
        qb1.m8389("StopWorkRunnable");
        String str22 = this.f7843.f13479.f16205;
        m83902.getClass();
    }
}
