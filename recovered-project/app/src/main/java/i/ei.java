package i;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.internal.ViewUtils;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5053;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ View f5054;

    public /* synthetic */ ei(int i2, View view) {
        this.f5053 = i2;
        this.f5054 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f5053;
        View view = this.f5054;
        if (i2 == 0) {
            BottomAppBar.m2830(view);
        } else if (i2 != 1) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        } else {
            ViewUtils.requestFocusAndShowKeyboard(view, false);
        }
    }
}
