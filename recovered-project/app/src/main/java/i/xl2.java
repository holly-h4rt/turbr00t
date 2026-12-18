package i;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xl2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ yl2 f16328;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ tl2 f16329;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ViewGroup f16330;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16331;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Context f16332;

    public xl2(yl2 yl2Var, tl2 tl2Var, ViewGroup viewGroup, Context context, boolean z) {
        this.f16328 = yl2Var;
        this.f16329 = tl2Var;
        this.f16330 = viewGroup;
        this.f16332 = context;
        this.f16331 = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        yl2 yl2Var = this.f16328;
        if (yl2Var.f16833) {
            return;
        }
        int min = Math.min(yl2Var.getWidth(), yl2Var.f16853) - (yl2Var.f16831 << 1);
        if (min > 0) {
            yl2Var.f16844 = new StaticLayout(yl2Var.f16843, yl2Var.f16849, min, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            yl2Var.f16837 = null;
        }
        zh1 zh1Var = new zh1(this, 20);
        p83 p83Var = (p83) this.f16329;
        View view = p83Var.f11568;
        xq0 xq0Var = new xq0(p83Var, zh1Var, false, 17);
        u53 u53Var = i63.f7043;
        if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
            xq0Var.run();
        } else {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new y83(viewTreeObserver, view, xq0Var));
        }
    }
}
