package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.search.SearchView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class du1 implements View.OnTouchListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4616;

    public /* synthetic */ du1(int i2) {
        this.f4616 = i2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean lambda$protectSensitiveAction$4;
        boolean lambda$protectSensitiveAction$3;
        boolean lambda$setUpRootView$0;
        boolean lambda$setupTouchListener$95;
        int i2 = this.f4616;
        if (i2 == 0) {
            lambda$protectSensitiveAction$4 = PasswordAutofillBottomSheet.lambda$protectSensitiveAction$4(view, motionEvent);
            return lambda$protectSensitiveAction$4;
        }
        if (i2 == 1) {
            lambda$protectSensitiveAction$3 = PasswordManagerActivity.lambda$protectSensitiveAction$3(view, motionEvent);
            return lambda$protectSensitiveAction$3;
        }
        if (i2 != 2) {
            lambda$setupTouchListener$95 = VideoPlayerOverlay.lambda$setupTouchListener$95(view, motionEvent);
            return lambda$setupTouchListener$95;
        }
        lambda$setUpRootView$0 = SearchView.lambda$setUpRootView$0(view, motionEvent);
        return lambda$setUpRootView$0;
    }
}
