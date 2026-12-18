package com.google.android.material.textfield;

import android.animation.ValueAnimator;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ EndIconDelegate f2133;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2134;

    public /* synthetic */ c(EndIconDelegate endIconDelegate, int i2) {
        this.f2134 = i2;
        this.f2133 = endIconDelegate;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f2134;
        EndIconDelegate endIconDelegate = this.f2133;
        if (i2 == 0) {
            ClearTextEndIconDelegate.m3082((ClearTextEndIconDelegate) endIconDelegate, valueAnimator);
        } else if (i2 != 1) {
            DropdownMenuEndIconDelegate.m3089((DropdownMenuEndIconDelegate) endIconDelegate, valueAnimator);
        } else {
            ClearTextEndIconDelegate.m3079((ClearTextEndIconDelegate) endIconDelegate, valueAnimator);
        }
    }
}
