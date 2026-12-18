package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class nx extends v implements ix {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final mx f10422 = new mx(p12.f11452, new lx(0));

    public nx() {
        super(p12.f11452);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + e10.m5020(this);
    }

    @Override // i.v, i.kx
    /* renamed from: ۦۖ۟ */
    public final ix mo5993(jx jxVar) {
        ix ixVar;
        jxVar.getClass();
        if (jxVar instanceof mx) {
            mx mxVar = (mx) jxVar;
            jx jxVar2 = this.f14936;
            if ((jxVar2 == mxVar || mxVar.f9884 == jxVar2) && (ixVar = (ix) mxVar.f9883.invoke(this)) != null) {
                return ixVar;
            }
        } else if (p12.f11452 == jxVar) {
            return this;
        }
        return null;
    }

    @Override // i.v, i.kx
    /* renamed from: ۦۖ۠ */
    public final kx mo5994(jx jxVar) {
        jxVar.getClass();
        if (jxVar instanceof mx) {
            mx mxVar = (mx) jxVar;
            jx jxVar2 = this.f14936;
            if ((jxVar2 != mxVar && mxVar.f9884 != jxVar2) || ((ix) mxVar.f9883.invoke(this)) == null) {
                return this;
            }
        } else if (p12.f11452 != jxVar) {
            return this;
        }
        return vf0.f15229;
    }

    /* renamed from: ۦۙۤ */
    public nx mo4122(int i2) {
        bd3.m3738(i2);
        return new o91(this, i2);
    }

    /* renamed from: ۦۙۥ */
    public void mo4123(kx kxVar, Runnable runnable) {
        ji.m6286(this, kxVar, runnable);
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public boolean mo7588(kx kxVar) {
        return !(this instanceof sw2);
    }

    /* renamed from: ۦۙ۬ */
    public abstract void mo4124(kx kxVar, Runnable runnable);
}
