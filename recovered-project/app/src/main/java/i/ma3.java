package i;

import android.view.MotionEvent;
import android.webkit.WebView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ma3 extends WebView {
    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return false;
    }
}
