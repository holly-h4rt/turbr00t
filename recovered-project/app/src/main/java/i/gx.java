package i;

import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class gx implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ CoordinatorLayout f6372;

    public gx(CoordinatorLayout coordinatorLayout) {
        this.f6372 = coordinatorLayout;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.f6372.onChildViewsChanged(0);
        return true;
    }
}
