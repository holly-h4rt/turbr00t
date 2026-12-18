package i;

import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vb extends e10 {
    public final /* synthetic */ int O = 1;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final WeakReference f15119;

    public vb(wh whVar) {
        this.f15119 = new WeakReference(whVar);
    }

    public vb(zb zbVar) {
        this.f15119 = new WeakReference(zbVar);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [i.wa1, i.rn1] */
    @Override // i.e10
    public final void O() {
        int i2 = this.O;
        WeakReference weakReference = this.f15119;
        if (i2 == 0) {
            zb zbVar = (zb) weakReference.get();
            if (zbVar != null) {
                zbVar.f17229.getClass();
                return;
            }
            return;
        }
        if (weakReference.get() == null || !((wh) weakReference.get()).f15757) {
            return;
        }
        wh whVar = (wh) weakReference.get();
        rn1 rn1Var = whVar.f15774;
        rn1 rn1Var2 = rn1Var;
        if (rn1Var == null) {
            ?? wa1Var = new wa1();
            whVar.f15774 = wa1Var;
            rn1Var2 = wa1Var;
        }
        wh.m9796(rn1Var2, Boolean.TRUE);
    }

    @Override // i.e10
    /* renamed from: ۦۗۥ */
    public final void mo5056(int i2, CharSequence charSequence) {
        int i3 = this.O;
        WeakReference weakReference = this.f15119;
        if (i3 != 0) {
            if (weakReference.get() == null || ((wh) weakReference.get()).f15758 || !((wh) weakReference.get()).f15757) {
                return;
            }
            ((wh) weakReference.get()).m9797(new fh(i2, charSequence));
            return;
        }
        zb zbVar = (zb) weakReference.get();
        if (zbVar != null) {
            zbVar.f17228.getClass();
            zbVar.f17229.getClass();
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [i.wa1, i.rn1] */
    @Override // i.e10
    /* renamed from: ۦۗۦ */
    public final void mo5057(sh shVar) {
        int i2 = this.O;
        WeakReference weakReference = this.f15119;
        if (i2 == 0) {
            zb zbVar = (zb) weakReference.get();
            if (zbVar != null) {
                zbVar.f17229.getClass();
                return;
            }
            return;
        }
        if (weakReference.get() == null || !((wh) weakReference.get()).f15757) {
            return;
        }
        int i3 = -1;
        if (shVar.f13477 == -1) {
            th thVar = shVar.f13478;
            int i4 = ((wh) weakReference.get()).f15755;
            if ((i4 & 32767) != 0 && !qk0.m8567(i4)) {
                i3 = 2;
            }
            shVar = new sh(thVar, i3);
        }
        wh whVar = (wh) weakReference.get();
        rn1 rn1Var = whVar.f15756;
        rn1 rn1Var2 = rn1Var;
        if (rn1Var == null) {
            ?? wa1Var = new wa1();
            whVar.f15756 = wa1Var;
            rn1Var2 = wa1Var;
        }
        wh.m9796(rn1Var2, shVar);
    }
}
