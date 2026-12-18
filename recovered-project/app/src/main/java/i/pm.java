package i;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pm implements fg2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f11743;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ kl f11744;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ a22 f11745;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ mm f11746;

    public pm(kl klVar, mm mmVar, a22 a22Var) {
        this.f11744 = klVar;
        this.f11746 = mmVar;
        this.f11745 = a22Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (!this.f11743) {
            String str = ve3.f15212;
            TimeUnit.MILLISECONDS.getClass();
            try {
                z = ve3.m9664(this, 100);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                this.f11743 = true;
                this.f11746.m7301();
            }
        }
        this.f11744.close();
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return this.f11744.timeout();
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        zkVar.getClass();
        try {
            long mo3602 = this.f11744.mo3602(zkVar, j);
            a22 a22Var = this.f11745;
            if (mo3602 != -1) {
                zkVar.m10397(a22Var.f2493, zkVar.f17356 - mo3602, mo3602);
                a22Var.m3318();
                return mo3602;
            }
            if (!this.f11743) {
                this.f11743 = true;
                a22Var.close();
            }
            return -1L;
        } catch (IOException e) {
            if (this.f11743) {
                throw e;
            }
            this.f11743 = true;
            this.f11746.m7301();
            throw e;
        }
    }
}
