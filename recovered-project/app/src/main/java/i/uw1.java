package i;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class uw1 extends tw1 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object f14910;

    public uw1(int i2) {
        super(i2);
        this.f14910 = new Object();
    }

    @Override // i.tw1, i.sw1
    /* renamed from: ۦۖۨ */
    public final Object mo9196() {
        Object mo9196;
        synchronized (this.f14910) {
            mo9196 = super.mo9196();
        }
        return mo9196;
    }

    @Override // i.tw1, i.sw1
    /* renamed from: ۦۖ۫ */
    public final boolean mo9197(Object obj) {
        boolean mo9197;
        obj.getClass();
        synchronized (this.f14910) {
            mo9197 = super.mo9197(obj);
        }
        return mo9197;
    }
}
