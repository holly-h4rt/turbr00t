package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qm2 implements ix {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Object f12403;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ThreadLocal f12404;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final sm2 f12405;

    public qm2(qw1 qw1Var, ThreadLocal threadLocal) {
        this.f12403 = qw1Var;
        this.f12404 = threadLocal;
        this.f12405 = new sm2(threadLocal);
    }

    @Override // i.ix
    public final jx getKey() {
        return this.f12405;
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f12403 + ", threadLocal = " + this.f12404 + ')';
    }

    @Override // i.kx
    /* renamed from: ۦۖۖ */
    public final kx mo5989(kx kxVar) {
        return y21.m10019(this, kxVar);
    }

    @Override // i.kx
    /* renamed from: ۦۖ۟ */
    public final ix mo5993(jx jxVar) {
        if (this.f12405.equals(jxVar)) {
            return this;
        }
        return null;
    }

    @Override // i.kx
    /* renamed from: ۦۖ۠ */
    public final kx mo5994(jx jxVar) {
        return this.f12405.equals(jxVar) ? vf0.f15229 : this;
    }

    @Override // i.kx
    /* renamed from: ۦۗۦ */
    public final Object mo6005(Object obj, oq0 oq0Var) {
        return oq0Var.invoke(obj, this);
    }
}
