package i;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t73 extends RecyclerView {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ViewPager2 f13847;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t73(ViewPager2 viewPager2, Context context) {
        super(context, null);
        this.f13847 = viewPager2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        this.f13847.f1695.getClass();
        return super.getAccessibilityClassName();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        ViewPager2 viewPager2 = this.f13847;
        accessibilityEvent.setFromIndex(viewPager2.f1693);
        accessibilityEvent.setToIndex(viewPager2.f1693);
        accessibilityEvent.setSource((ViewPager2) viewPager2.f1695.f11545);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f13847.f1696 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f13847.f1696 && super.onTouchEvent(motionEvent);
    }
}
