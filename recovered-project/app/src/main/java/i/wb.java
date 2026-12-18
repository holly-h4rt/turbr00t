package i;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wb implements DialogInterface.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15687;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f15688;

    public wb(lk0 lk0Var) {
        this.f15687 = 4;
        this.f15688 = lk0Var;
    }

    public wb(wh whVar, int i2) {
        this.f15687 = i2;
        this.f15688 = i2 != 3 ? new WeakReference(whVar) : new WeakReference(whVar);
    }

    public wb(zb zbVar, int i2) {
        this.f15687 = i2;
        this.f15688 = i2 != 1 ? new WeakReference(zbVar) : new WeakReference(zbVar);
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [i.wa1, i.rn1] */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        wh whVar;
        int i3 = this.f15687;
        Object obj = this.f15688;
        bx bxVar = null;
        if (i3 == 0) {
            zb zbVar = (zb) ((WeakReference) obj).get();
            if (zbVar != null) {
                qe3.m8504(gi.m5594(zbVar), null, null, new yb(zbVar, bxVar, 0), 3);
                return;
            }
            return;
        }
        int i4 = 1;
        if (i3 == 1) {
            zb zbVar2 = (zb) ((WeakReference) obj).get();
            if (zbVar2 != null) {
                qe3.m8504(gi.m5594(zbVar2), null, null, new yb(zbVar2, bxVar, i4), 3);
                return;
            }
            return;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                whVar = ((lk0) obj).f9020;
            } else {
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() == null) {
                    return;
                } else {
                    whVar = (wh) weakReference.get();
                }
            }
            whVar.m9801(true);
            return;
        }
        WeakReference weakReference2 = (WeakReference) obj;
        if (weakReference2.get() != null) {
            wh whVar2 = (wh) weakReference2.get();
            rn1 rn1Var = whVar2.f15773;
            rn1 rn1Var2 = rn1Var;
            if (rn1Var == null) {
                ?? wa1Var = new wa1();
                whVar2.f15773 = wa1Var;
                rn1Var2 = wa1Var;
            }
            wh.m9796(rn1Var2, Boolean.TRUE);
        }
    }
}
