package i;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ts0 extends nx implements r20 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ts0 f14236;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean f14237;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Handler f14238;

    public ts0(Handler handler, boolean z) {
        this.f14238 = handler;
        this.f14237 = z;
        this.f14236 = z ? this : new ts0(handler, true);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ts0) {
            ts0 ts0Var = (ts0) obj;
            if (ts0Var.f14238 == this.f14238 && ts0Var.f14237 == this.f14237) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f14237 ? 1231 : 1237) ^ System.identityHashCode(this.f14238);
    }

    @Override // i.nx
    public final String toString() {
        ts0 ts0Var;
        String str;
        e20 e20Var = u70.f14475;
        ts0 ts0Var2 = vg1.f15251;
        if (this == ts0Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                ts0Var = ts0Var2.f14236;
            } catch (UnsupportedOperationException unused) {
                ts0Var = null;
            }
            str = this == ts0Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.f14238.toString();
        return this.f14237 ? vs1.m9737(handler, ".immediate") : handler;
    }

    @Override // i.r20
    /* renamed from: ۦۗۖ */
    public final void mo5374(long j, qn qnVar) {
        ja0 ja0Var = new ja0(6, qnVar, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f14238.postDelayed(ja0Var, j)) {
            qnVar.m8677(new z20(2, this, ja0Var));
        } else {
            m9387(qnVar.f12411, ja0Var);
        }
    }

    @Override // i.r20
    /* renamed from: ۦۗۢ */
    public final x70 mo5375(long j, final fn2 fn2Var, kx kxVar) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f14238.postDelayed(fn2Var, j)) {
            return new x70() { // from class: i.ss0
                @Override // i.x70
                /* renamed from: ۦۖ۬ */
                public final void mo3544() {
                    ts0.this.f14238.removeCallbacks(fn2Var);
                }
            };
        }
        m9387(kxVar, fn2Var);
        return aq1.f2815;
    }

    @Override // i.nx
    /* renamed from: ۦۙۦ */
    public final boolean mo7588(kx kxVar) {
        return (this.f14237 && y21.m9980(Looper.myLooper(), this.f14238.getLooper())) ? false : true;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final void m9387(kx kxVar, Runnable runnable) {
        bd3.m3748(kxVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        e20 e20Var = u70.f14475;
        s10.f13261.mo4124(kxVar, runnable);
    }

    @Override // i.nx
    /* renamed from: ۦۙ۬ */
    public final void mo4124(kx kxVar, Runnable runnable) {
        if (this.f14238.post(runnable)) {
            return;
        }
        m9387(kxVar, runnable);
    }
}
