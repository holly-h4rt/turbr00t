package androidx.viewpager.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import i.f1;
import i.y0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a extends y0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ViewPager f1687;

    public a(ViewPager viewPager) {
        this.f1687 = viewPager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2.getCount() <= 1) goto L6;
     */
    @Override // i.y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        PagerAdapter pagerAdapter;
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName(ViewPager.class.getName());
        ViewPager viewPager = this.f1687;
        PagerAdapter pagerAdapter2 = viewPager.mAdapter;
        boolean z = pagerAdapter2 != null;
        accessibilityEvent.setScrollable(z);
        if (accessibilityEvent.getEventType() != 4096 || (pagerAdapter = viewPager.mAdapter) == null) {
            return;
        }
        accessibilityEvent.setItemCount(pagerAdapter.getCount());
        accessibilityEvent.setFromIndex(viewPager.mCurItem);
        accessibilityEvent.setToIndex(viewPager.mCurItem);
    }

    @Override // i.y0
    public final void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
        super.onInitializeAccessibilityNodeInfo(view, f1Var);
        f1Var.m5232(ViewPager.class.getName());
        ViewPager viewPager = this.f1687;
        PagerAdapter pagerAdapter = viewPager.mAdapter;
        f1Var.m5228(pagerAdapter != null && pagerAdapter.getCount() > 1);
        if (viewPager.canScrollHorizontally(1)) {
            f1Var.m5243(4096);
        }
        if (viewPager.canScrollHorizontally(-1)) {
            f1Var.m5243(8192);
        }
    }

    @Override // i.y0
    public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
        int i3;
        if (super.performAccessibilityAction(view, i2, bundle)) {
            return true;
        }
        ViewPager viewPager = this.f1687;
        if (i2 == 4096) {
            if (viewPager.canScrollHorizontally(1)) {
                i3 = viewPager.mCurItem + 1;
                viewPager.setCurrentItem(i3);
                return true;
            }
            return false;
        }
        if (i2 == 8192 && viewPager.canScrollHorizontally(-1)) {
            i3 = viewPager.mCurItem - 1;
            viewPager.setCurrentItem(i3);
            return true;
        }
        return false;
    }
}
