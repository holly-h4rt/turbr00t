package i;

import android.graphics.Matrix;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class o63 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ThreadLocal f10591 = new ThreadLocal();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final ThreadLocal f10590 = new ThreadLocal();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m7631(CoordinatorLayout coordinatorLayout, View view, Matrix matrix) {
        Object parent = view.getParent();
        if ((parent instanceof View) && parent != coordinatorLayout) {
            m7631(coordinatorLayout, (View) parent, matrix);
            matrix.preTranslate(-r0.getScrollX(), -r0.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (view.getMatrix().isIdentity()) {
            return;
        }
        matrix.preConcat(view.getMatrix());
    }
}
