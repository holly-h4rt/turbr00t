package acr.browser.lightning.view;

import android.content.Context;
import android.graphics.Insets;
import android.util.AttributeSet;
import android.view.WindowInsets;
import androidx.drawerlayout.widget.DrawerLayout;
import i.c53;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class IDMDrawerLayout extends DrawerLayout {
    private boolean mInDrawerLayout;
    private final int[] mLocationInWindow;
    private boolean willBeClosed;

    public IDMDrawerLayout(Context context) {
        super(context, null);
        this.willBeClosed = false;
        this.mLocationInWindow = new int[2];
        this.mInDrawerLayout = false;
    }

    public IDMDrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.willBeClosed = false;
        this.mLocationInWindow = new int[2];
        this.mInDrawerLayout = false;
    }

    public IDMDrawerLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.willBeClosed = false;
        this.mLocationInWindow = new int[2];
        this.mInDrawerLayout = false;
    }

    public static WindowInsets trimSystemGestureInsets(WindowInsets windowInsets, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
        i4 = systemGestureInsets.left;
        int max = Math.max(0, i4 - Math.max(0, i2));
        int max2 = Math.max(0, c53.m3925(systemGestureInsets) - Math.max(0, i3));
        i5 = systemGestureInsets.left;
        if (max == i5 && max2 == c53.m3925(systemGestureInsets)) {
            return windowInsets;
        }
        WindowInsets.Builder builder = new WindowInsets.Builder(windowInsets);
        int m3928 = c53.m3928(systemGestureInsets);
        i6 = systemGestureInsets.bottom;
        return builder.setSystemGestureInsets(Insets.of(max, m3928, max2, i6)).build();
    }

    @Override // android.view.View
    public WindowInsets getRootWindowInsets() {
        WindowInsets windowRootInsets = windowRootInsets();
        if (!this.mInDrawerLayout || windowRootInsets == null) {
            return windowRootInsets;
        }
        getLocationInWindow(this.mLocationInWindow);
        return trimSystemGestureInsets(windowRootInsets, this.mLocationInWindow[0], (getRootView().getWidth() - this.mLocationInWindow[0]) - getWidth());
    }

    public boolean isWillBeClosed() {
        return this.willBeClosed;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.mInDrawerLayout = true;
        try {
            super.onLayout(z, i2, i3, i4, i5);
        } finally {
            this.mInDrawerLayout = false;
        }
    }

    public void setWillBeClosed(boolean z) {
        this.willBeClosed = z;
    }

    public WindowInsets windowRootInsets() {
        return super.getRootWindowInsets();
    }
}
