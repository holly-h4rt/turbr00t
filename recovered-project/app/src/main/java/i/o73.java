package i;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class o73 extends LinearLayoutManager {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ViewPager2 f10602;

    public o73(ViewPager2 viewPager2) {
        this.f10602 = viewPager2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(r32 r32Var, int[] iArr) {
        ViewPager2 viewPager2 = this.f10602;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.calculateExtraLayoutSpace(r32Var, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r
    public final void onInitializeAccessibilityNodeInfo(androidx.recyclerview.widget.s sVar, r32 r32Var, f1 f1Var) {
        super.onInitializeAccessibilityNodeInfo(sVar, r32Var, f1Var);
        this.f10602.f1695.getClass();
    }

    @Override // androidx.recyclerview.widget.r
    public final void onInitializeAccessibilityNodeInfoForItem(androidx.recyclerview.widget.s sVar, r32 r32Var, View view, f1 f1Var) {
        ViewPager2 viewPager2 = (ViewPager2) this.f10602.f1695.f11545;
        f1Var.m5233(e1.m5016(viewPager2.getOrientation() == 1 ? viewPager2.f1690.getPosition(view) : 0, 1, viewPager2.getOrientation() == 0 ? viewPager2.f1690.getPosition(view) : 0, 1, false, false));
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean performAccessibilityAction(androidx.recyclerview.widget.s sVar, r32 r32Var, int i2, Bundle bundle) {
        this.f10602.f1695.getClass();
        return super.performAccessibilityAction(sVar, r32Var, i2, bundle);
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }
}
