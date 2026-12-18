package i;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import androidx.appcompat.widget.MenuPopupWindow;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yh1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16757;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdapterView.OnItemClickListener f16758;

    public /* synthetic */ yh1(AdapterView.OnItemClickListener onItemClickListener, int i2) {
        this.f16757 = i2;
        this.f16758 = onItemClickListener;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i2;
        ArrayList arrayList;
        int i3 = this.f16757;
        AdapterView.OnItemClickListener onItemClickListener = this.f16758;
        if (i3 == 0) {
            mi1 mi1Var = (mi1) onItemClickListener;
            mi1Var.f9642.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            int i4 = mi1Var.f9649;
            if (i4 == 2) {
                i2 = mi1Var.f9647.selectedIndex;
                if (i2 < 0) {
                    return;
                }
            } else {
                if (i4 != 3 || (arrayList = mi1Var.f9650) == null || arrayList.size() == 0) {
                    return;
                }
                Collections.sort(mi1Var.f9650);
                i2 = ((Integer) mi1Var.f9650.get(0)).intValue();
            }
            if (mi1Var.f9642.getLastVisiblePosition() < i2) {
                int lastVisiblePosition = i2 - ((mi1Var.f9642.getLastVisiblePosition() - mi1Var.f9642.getFirstVisiblePosition()) / 2);
                mi1Var.f9642.post(new h3(lastVisiblePosition >= 0 ? lastVisiblePosition : 0, 5, this));
                return;
            }
            return;
        }
        if (i3 != 1) {
            lh2 lh2Var = (lh2) onItemClickListener;
            MenuPopupWindow menuPopupWindow = lh2Var.f8997;
            if (!lh2Var.isShowing() || menuPopupWindow.isModal()) {
                return;
            }
            View view = lh2Var.f8995;
            if (view == null || !view.isShown()) {
                lh2Var.dismiss();
                return;
            } else {
                menuPopupWindow.show();
                return;
            }
        }
        ho hoVar = (ho) onItemClickListener;
        ArrayList arrayList2 = hoVar.f6795;
        if (!hoVar.isShowing() || arrayList2.size() <= 0 || ((go) arrayList2.get(0)).f6260.isModal()) {
            return;
        }
        View view2 = hoVar.O;
        if (view2 == null || !view2.isShown()) {
            hoVar.dismiss();
            return;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((go) it.next()).f6260.show();
        }
    }
}
