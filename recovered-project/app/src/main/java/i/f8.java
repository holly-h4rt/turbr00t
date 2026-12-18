package i;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f8 extends lt2 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ int f5428;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ Object f5429;

    public /* synthetic */ f8(Object obj, int i2) {
        this.f5428 = i2;
        this.f5429 = obj;
    }

    @Override // i.f83
    public final void onAnimationEnd(View view) {
        n8 n8Var;
        int i2 = this.f5428;
        Object obj = this.f5429;
        if (i2 == 0) {
            n8Var = ((c8) obj).f3598;
        } else {
            if (i2 != 1) {
                n8 n8Var2 = (n8) ((yy) obj).f17018;
                n8Var2.f10055.setVisibility(8);
                PopupWindow popupWindow = n8Var2.f10056;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (n8Var2.f10055.getParent() instanceof View) {
                    View view2 = (View) n8Var2.f10055.getParent();
                    u53 u53Var = i63.f7043;
                    x53.m9886(view2);
                }
                n8Var2.f10055.killMode();
                n8Var2.f10050.m9895(null);
                n8Var2.f10050 = null;
                ViewGroup viewGroup = n8Var2.f10081;
                u53 u53Var2 = i63.f7043;
                x53.m9886(viewGroup);
                return;
            }
            n8Var = (n8) obj;
        }
        n8Var.f10055.setAlpha(1.0f);
        n8Var.f10050.m9895(null);
        n8Var.f10050 = null;
    }

    @Override // i.lt2, i.f83
    public void onAnimationStart(View view) {
        int i2 = this.f5428;
        Object obj = this.f5429;
        if (i2 == 0) {
            ((c8) obj).f3598.f10055.setVisibility(0);
            return;
        }
        if (i2 == 1) {
            n8 n8Var = (n8) obj;
            n8Var.f10055.setVisibility(0);
            if (n8Var.f10055.getParent() instanceof View) {
                View view2 = (View) n8Var.f10055.getParent();
                u53 u53Var = i63.f7043;
                x53.m9886(view2);
            }
        }
    }
}
