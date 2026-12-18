package i;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t10 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13765;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f13766;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ z10 f13767;

    public /* synthetic */ t10(z10 z10Var, ArrayList arrayList, int i2) {
        this.f13765 = i2;
        this.f13767 = z10Var;
        this.f13766 = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z10 z10Var;
        ArrayList arrayList;
        z10 z10Var2;
        z10 z10Var3;
        int i2 = this.f13765;
        ArrayList arrayList2 = this.f13766;
        if (i2 == 0) {
            Iterator it = arrayList2.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                z10Var = this.f13767;
                if (!hasNext) {
                    break;
                }
                y10 y10Var = (y10) it.next();
                androidx.recyclerview.widget.y yVar = y10Var.f16503;
                int i3 = y10Var.f16502;
                int i4 = y10Var.f16504;
                int i5 = y10Var.f16501;
                int i6 = y10Var.f16500;
                View view = yVar.itemView;
                int i7 = i5 - i3;
                int i8 = i6 - i4;
                if (i7 != 0) {
                    view.animate().translationX(0.0f);
                }
                if (i8 != 0) {
                    view.animate().translationY(0.0f);
                }
                ViewPropertyAnimator animate = view.animate();
                z10Var.f17077.add(yVar);
                animate.setDuration(z10Var.getMoveDuration()).setListener(new v10(z10Var, yVar, i7, view, i8, animate)).start();
            }
            arrayList2.clear();
            arrayList = z10Var.f17075;
        } else if (i2 != 1) {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                boolean hasNext2 = it2.hasNext();
                z10Var3 = this.f13767;
                if (!hasNext2) {
                    break;
                }
                androidx.recyclerview.widget.y yVar2 = (androidx.recyclerview.widget.y) it2.next();
                View view2 = yVar2.itemView;
                ViewPropertyAnimator animate2 = view2.animate();
                z10Var3.f17080.add(yVar2);
                animate2.alpha(1.0f).setDuration(z10Var3.getAddDuration()).setListener(new u10(z10Var3, yVar2, view2, animate2)).start();
            }
            arrayList2.clear();
            arrayList = z10Var3.f17074;
        } else {
            Iterator it3 = arrayList2.iterator();
            while (true) {
                boolean hasNext3 = it3.hasNext();
                z10Var2 = this.f13767;
                if (!hasNext3) {
                    break;
                }
                x10 x10Var = (x10) it3.next();
                ArrayList arrayList3 = z10Var2.f17073;
                androidx.recyclerview.widget.y yVar3 = x10Var.f16018;
                View view3 = yVar3 == null ? null : yVar3.itemView;
                androidx.recyclerview.widget.y yVar4 = x10Var.f16017;
                View view4 = yVar4 != null ? yVar4.itemView : null;
                if (view3 != null) {
                    ViewPropertyAnimator duration = view3.animate().setDuration(z10Var2.getChangeDuration());
                    arrayList3.add(x10Var.f16018);
                    duration.translationX(x10Var.f16014 - x10Var.f16019);
                    duration.translationY(x10Var.f16015 - x10Var.f16016);
                    duration.alpha(0.0f).setListener(new w10(z10Var2, x10Var, duration, view3, 0)).start();
                }
                if (view4 != null) {
                    ViewPropertyAnimator animate3 = view4.animate();
                    arrayList3.add(x10Var.f16017);
                    animate3.translationX(0.0f).translationY(0.0f).setDuration(z10Var2.getChangeDuration()).alpha(1.0f).setListener(new w10(z10Var2, x10Var, animate3, view4, 1)).start();
                }
            }
            arrayList2.clear();
            arrayList = z10Var2.f17079;
        }
        arrayList.remove(arrayList2);
    }
}
