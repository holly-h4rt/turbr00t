package acr.browser.lightning.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import androidx.core.content.ContextCompat;
import com.turbr00t.idm.R;
import i.a63;
import i.ac3;
import i.i63;
import i.u53;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ThemedWebView extends WebView {
    private boolean mWindowFocusLossHeld;
    private Boolean preferredDark;

    public ThemedWebView(Context context) {
        super(wrap(context));
    }

    public ThemedWebView(Context context, AttributeSet attributeSet) {
        super(wrap(context), attributeSet);
    }

    public ThemedWebView(Context context, AttributeSet attributeSet, int i2) {
        super(wrap(context), attributeSet, i2);
    }

    public ThemedWebView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(wrap(context), attributeSet, i2, i3);
    }

    public ThemedWebView(Context context, AttributeSet attributeSet, int i2, boolean z) {
        super(wrap(context), attributeSet, i2, z);
    }

    private static Context wrap(Context context) {
        return new ContextThemeWrapper(context, R.style.WebViewThemeOverlay);
    }

    public void deliverHeldWindowFocusLoss() {
        if (this.mWindowFocusLossHeld) {
            this.mWindowFocusLossHeld = false;
            super.onWindowFocusChanged(false);
        }
    }

    public boolean isKeyboardOpenForThisView() {
        InputMethodManager inputMethodManager;
        u53 u53Var = i63.f7043;
        ac3 m3341 = a63.m3341(this);
        return m3341 != null && m3341.f2670.mo8813(8) && (inputMethodManager = (InputMethodManager) ContextCompat.getSystemService(getContext(), InputMethodManager.class)) != null && inputMethodManager.isActive(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        deliverHeldWindowFocusLoss();
        super.onDetachedFromWindow();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (!z && isKeyboardOpenForThisView()) {
            this.mWindowFocusLossHeld = true;
        } else {
            this.mWindowFocusLossHeld = false;
            super.onWindowFocusChanged(z);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowVisibilityChanged(int i2) {
        if (i2 != 0) {
            deliverHeldWindowFocusLoss();
        }
        super.onWindowVisibilityChanged(i2);
    }

    public void setPreferredColorScheme(boolean z) {
        Boolean bool = this.preferredDark;
        if (bool == null || bool.booleanValue() != z) {
            getContext().getTheme().applyStyle(z ? R.style.WebViewThemeOverlay_Dark : R.style.WebViewThemeOverlay_Light, true);
            this.preferredDark = Boolean.valueOf(z);
            super.onConfigurationChanged(getResources().getConfiguration());
        }
    }
}
