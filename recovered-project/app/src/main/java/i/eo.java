package i;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eo implements View.OnAttachStateChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5160;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f5161;

    public /* synthetic */ eo(Object obj, int i2) {
        this.f5160 = i2;
        this.f5161 = obj;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m5188(View view) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m5189(View view) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m5190(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (this.f5160 == 1) {
            View view2 = (View) this.f5161;
            view2.removeOnAttachStateChangeListener(this);
            u53 u53Var = i63.f7043;
            x53.m9886(view2);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewTreeObserver viewTreeObserver;
        yh1 yh1Var;
        int i2 = this.f5160;
        Object obj = this.f5161;
        if (i2 == 0) {
            ho hoVar = (ho) obj;
            ViewTreeObserver viewTreeObserver2 = hoVar.f6780;
            if (viewTreeObserver2 != null) {
                if (!viewTreeObserver2.isAlive()) {
                    hoVar.f6780 = view.getViewTreeObserver();
                }
                viewTreeObserver = hoVar.f6780;
                yh1Var = hoVar.f6789;
                viewTreeObserver.removeGlobalOnLayoutListener(yh1Var);
            }
            view.removeOnAttachStateChangeListener(this);
        }
        if (i2 != 1) {
            lh2 lh2Var = (lh2) obj;
            ViewTreeObserver viewTreeObserver3 = lh2Var.O;
            if (viewTreeObserver3 != null) {
                if (!viewTreeObserver3.isAlive()) {
                    lh2Var.O = view.getViewTreeObserver();
                }
                viewTreeObserver = lh2Var.O;
                yh1Var = lh2Var.f8991;
                viewTreeObserver.removeGlobalOnLayoutListener(yh1Var);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }
}
