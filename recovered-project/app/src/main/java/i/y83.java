package i;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y83 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ViewTreeObserver f16638;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ View f16639;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ xq0 f16640;

    public y83(ViewTreeObserver viewTreeObserver, View view, xq0 xq0Var) {
        this.f16638 = viewTreeObserver;
        this.f16639 = view;
        this.f16640 = xq0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver = this.f16638;
        if (!viewTreeObserver.isAlive()) {
            viewTreeObserver = this.f16639.getViewTreeObserver();
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this);
        this.f16640.run();
    }
}
