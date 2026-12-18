package i;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.afollestad.materialdialogs.internal.MDButton;
import com.afollestad.materialdialogs.internal.MDRootLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hc1 implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6584;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ViewGroup f6585;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ MDRootLayout f6586;

    public hc1(MDRootLayout mDRootLayout, ViewGroup viewGroup, boolean z) {
        this.f6586 = mDRootLayout;
        this.f6585 = viewGroup;
        this.f6584 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        if (((r2.getMeasuredHeight() + r2.getScrollY()) - r2.getPaddingBottom()) < (r2.getScale() * r2.getContentHeight())) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b1, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00af, code lost:
    
        if (((r2.getHeight() + r2.getScrollY()) - r2.getPaddingBottom()) < r2.getChildAt(r2.getChildCount() - 1).getBottom()) goto L46;
     */
    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onScrollChanged() {
        boolean z;
        boolean z2;
        boolean z3;
        MDRootLayout mDRootLayout = this.f6586;
        MDButton[] mDButtonArr = mDRootLayout.f1751;
        int length = mDButtonArr.length;
        boolean z4 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            MDButton mDButton = mDButtonArr[i2];
            if (mDButton != null && mDButton.getVisibility() != 8) {
                z = true;
                break;
            }
            i2++;
        }
        ViewGroup viewGroup = this.f6585;
        boolean z5 = viewGroup instanceof WebView;
        boolean z6 = this.f6584;
        if (z5) {
            WebView webView = (WebView) viewGroup;
            if (z6) {
                View view = mDRootLayout.f1754;
                if (view != null && view.getVisibility() != 8) {
                    if (webView.getPaddingTop() + webView.getScrollY() > 0) {
                        z3 = true;
                        mDRootLayout.f1757 = z3;
                    }
                }
                z3 = false;
                mDRootLayout.f1757 = z3;
            }
            if (z) {
            }
            mDRootLayout.f1756 = z4;
        } else {
            if (z6 && viewGroup.getChildCount() > 0) {
                View view2 = mDRootLayout.f1754;
                if (view2 != null && view2.getVisibility() != 8) {
                    if (viewGroup.getPaddingTop() + viewGroup.getScrollY() > viewGroup.getChildAt(0).getTop()) {
                        z2 = true;
                        mDRootLayout.f1757 = z2;
                    }
                }
                z2 = false;
                mDRootLayout.f1757 = z2;
            }
            if (viewGroup.getChildCount() > 0) {
                if (z) {
                }
                mDRootLayout.f1756 = z4;
            }
        }
        mDRootLayout.invalidate();
    }
}
