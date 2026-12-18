package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class dh0 implements Runnable, Comparable, x70 {
    private volatile Object _heap;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public long f4454;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f4455 = -1;

    public dh0(long j) {
        this.f4454 = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f4454 - ((dh0) obj).f4454;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f4454 + ']';
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m4833(eh0 eh0Var) {
        if (this._heap != e10.f4792) {
            this._heap = eh0Var;
        } else {
            jk.m6316("Failed requirement.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0034, code lost:
    
        if ((r9 - r4) > 0) goto L25;
     */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m4834(long j, eh0 eh0Var, fh0 fh0Var) {
        long j2;
        synchronized (this) {
            if (this._heap == e10.f4792) {
                return 2;
            }
            synchronized (eh0Var) {
                dh0[] dh0VarArr = eh0Var.f14196;
                dh0 dh0Var = dh0VarArr != null ? dh0VarArr[0] : null;
                if (fh0.f5608.get(fh0Var) == 1) {
                    return 1;
                }
                if (dh0Var != null) {
                    long j3 = dh0Var.f4454;
                    if (j3 - j < 0) {
                        j = j3;
                    }
                    j2 = eh0Var.f5045;
                }
                eh0Var.f5045 = j;
                j2 = j;
                if (this.f4454 - j2 < 0) {
                    this.f4454 = j2;
                }
                eh0Var.m9361(this);
                return 0;
            }
        }
    }

    @Override // i.x70
    /* renamed from: ۦۖ۬ */
    public final void mo3544() {
        synchronized (this) {
            Object obj = this._heap;
            ne0 ne0Var = e10.f4792;
            if (obj != ne0Var) {
                eh0 eh0Var = obj instanceof eh0 ? (eh0) obj : null;
                if (eh0Var != null) {
                    synchronized (eh0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof tm2 ? (tm2) obj2 : null) != null) {
                            eh0Var.m9360(this.f4455);
                        }
                    }
                }
                this._heap = ne0Var;
            }
        }
    }
}
