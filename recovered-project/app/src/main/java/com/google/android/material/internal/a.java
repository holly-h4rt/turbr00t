package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.internal.MultiViewUpdateListener;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements MultiViewUpdateListener.Listener {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2098;

    public /* synthetic */ a(int i2) {
        this.f2098 = i2;
    }

    @Override // com.google.android.material.internal.MultiViewUpdateListener.Listener
    public final void onAnimationUpdate(ValueAnimator valueAnimator, View view) {
        int i2 = this.f2098;
        if (i2 == 0) {
            MultiViewUpdateListener.setTranslationX(valueAnimator, view);
            return;
        }
        if (i2 == 1) {
            MultiViewUpdateListener.setScale(valueAnimator, view);
        } else if (i2 != 2) {
            MultiViewUpdateListener.setAlpha(valueAnimator, view);
        } else {
            MultiViewUpdateListener.setTranslationY(valueAnimator, view);
        }
    }
}
