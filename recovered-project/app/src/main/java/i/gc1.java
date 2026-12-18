package i;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.afollestad.materialdialogs.internal.MDRootLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gc1 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ View f6098;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6099;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MDRootLayout f6100;

    public gc1(MDRootLayout mDRootLayout, View view, boolean z) {
        this.f6100 = mDRootLayout;
        this.f6098 = view;
        this.f6099 = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f6098;
        if (view.getMeasuredHeight() == 0) {
            return true;
        }
        WebView webView = (WebView) view;
        int i2 = MDRootLayout.f1750;
        float measuredHeight = webView.getMeasuredHeight();
        float scale = webView.getScale() * webView.getContentHeight();
        boolean z = this.f6099;
        MDRootLayout mDRootLayout = this.f6100;
        if (measuredHeight < scale) {
            mDRootLayout.m2632((ViewGroup) view, z);
        } else {
            if (z) {
                mDRootLayout.f1757 = false;
            }
            mDRootLayout.f1756 = false;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
