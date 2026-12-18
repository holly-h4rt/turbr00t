package i;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cl2 extends cb3 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ dl2 f3780;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HashMap f3781 = new HashMap();

    public cl2(dl2 dl2Var) {
        this.f3780 = dl2Var;
    }

    @Override // i.cb3
    public final void onEnd(kb3 kb3Var) {
        ArrayList arrayList = this.f3780.f4520;
        if ((kb3Var.f8329.mo6102() & 519) != 0) {
            this.f3781.remove(kb3Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                nz1 nz1Var = (nz1) arrayList.get(size);
                int i2 = nz1Var.f10462;
                boolean z = i2 > 0;
                int i3 = i2 - 1;
                nz1Var.f10462 = i3;
                if (z && i3 == 0) {
                    nz1Var.m7621();
                }
            }
        }
    }

    @Override // i.cb3
    public final void onPrepare(kb3 kb3Var) {
        ArrayList arrayList = this.f3780.f4520;
        if ((kb3Var.f8329.mo6102() & 519) != 0) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((nz1) arrayList.get(size)).f10462++;
            }
        }
    }

    @Override // i.cb3
    public final ac3 onProgress(ac3 ac3Var, List list) {
        ArrayList arrayList = this.f3780.f4520;
        RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
        int i2 = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            kb3 kb3Var = (kb3) list.get(size);
            Integer num = (Integer) this.f3781.get(kb3Var);
            if (num != null) {
                int intValue = num.intValue();
                float mo6104 = kb3Var.f8329.mo6104();
                if ((intValue & 1) != 0) {
                    rectF.left = mo6104;
                }
                if ((intValue & 2) != 0) {
                    rectF.top = mo6104;
                }
                if ((intValue & 4) != 0) {
                    rectF.right = mo6104;
                }
                if ((intValue & 8) != 0) {
                    rectF.bottom = mo6104;
                }
                i2 |= intValue;
            }
        }
        j21 m6187 = j21.m6187(ac3Var.f2670.mo8815(519), ac3Var.f2670.mo8815(64));
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            nz1 nz1Var = (nz1) arrayList.get(size2);
            j21 j21Var = nz1Var.f10464;
            ArrayList arrayList2 = nz1Var.f10466;
            for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                mz1 mz1Var = (mz1) arrayList2.get(size3);
                mz1Var.getClass();
                if ((i2 & 8) != 0) {
                    lz1 lz1Var = mz1Var.f9942;
                    if (!lz1Var.f9209) {
                        lz1Var.f9209 = true;
                        fd1 fd1Var = lz1Var.f9206;
                        if (fd1Var != null) {
                            ((View) fd1Var.f5531).setVisibility(0);
                        }
                    }
                    int i3 = j21Var.f7522;
                    if (i3 > 0) {
                        mz1Var.m7455(m6187.f7522 / i3);
                    }
                    mz1Var.m7456(rectF.bottom);
                }
            }
        }
        return ac3Var;
    }

    @Override // i.cb3
    public final bb3 onStart(kb3 kb3Var, bb3 bb3Var) {
        if ((kb3Var.f8329.mo6102() & 519) != 0) {
            j21 j21Var = bb3Var.f3118;
            j21 j21Var2 = bb3Var.f3119;
            int i2 = j21Var.f7524 != j21Var2.f7524 ? 1 : 0;
            if (j21Var.f7523 != j21Var2.f7523) {
                i2 |= 2;
            }
            if (j21Var.f7525 != j21Var2.f7525) {
                i2 |= 4;
            }
            if (j21Var.f7522 != j21Var2.f7522) {
                i2 |= 8;
            }
            this.f3781.put(kb3Var, Integer.valueOf(i2));
        }
        return bb3Var;
    }
}
