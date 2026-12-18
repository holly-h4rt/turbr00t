package androidx.appcompat.widget;

import android.graphics.Rect;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public interface FitWindowsViewGroup {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface OnFitSystemWindowsListener {
        void onFitSystemWindows(Rect rect);
    }

    void setOnFitSystemWindowsListener(OnFitSystemWindowsListener onFitSystemWindowsListener);
}
