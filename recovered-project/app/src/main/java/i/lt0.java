package i;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt0 implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ View f9141;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f9142;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ CoordinatorLayout.Behavior f9143;

    public /* synthetic */ lt0(CoordinatorLayout.Behavior behavior, View view, int i2) {
        this.f9142 = i2;
        this.f9143 = behavior;
        this.f9141 = view;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        int i2 = this.f9142;
        View view = this.f9141;
        CoordinatorLayout.Behavior behavior = this.f9143;
        if (i2 != 0) {
            HideViewOnScrollBehavior.m2829((HideViewOnScrollBehavior) behavior, view, z);
        } else {
            HideBottomViewOnScrollBehavior.m2828((HideBottomViewOnScrollBehavior) behavior, view, z);
        }
    }
}
