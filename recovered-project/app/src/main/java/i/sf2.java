package i;

import android.graphics.Paint;
import android.view.View;
import android.view.ViewParent;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class sf2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final View f13468;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ SlidingPaneLayout f13469;

    public sf2(SlidingPaneLayout slidingPaneLayout, View view) {
        this.f13469 = slidingPaneLayout;
        this.f13468 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f13468;
        ViewParent parent = view.getParent();
        SlidingPaneLayout slidingPaneLayout = this.f13469;
        if (parent == slidingPaneLayout) {
            view.setLayerType(0, null);
            int i2 = SlidingPaneLayout.f1535;
            Paint paint = ((SlidingPaneLayout.LayoutParams) view.getLayoutParams()).f1555;
            u53 u53Var = i63.f7043;
            view.setLayerPaint(paint);
        }
        slidingPaneLayout.f1544.remove(this);
    }
}
