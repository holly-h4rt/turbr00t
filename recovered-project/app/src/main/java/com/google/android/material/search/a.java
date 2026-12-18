package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageButton;
import com.google.android.material.internal.FadeThroughDrawable;
import com.google.android.material.search.SearchViewAnimationHelper;
import i.tc0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f2101;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2102;

    public /* synthetic */ a(Object obj, int i2) {
        this.f2102 = i2;
        this.f2101 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f2102;
        Object obj = this.f2101;
        if (i2 == 0) {
            SearchBarAnimationHelper.m3041(valueAnimator, (View) obj);
            return;
        }
        if (i2 == 1) {
            SearchViewAnimationHelper.lambda$addDrawerArrowDrawableAnimatorIfNeeded$3((tc0) obj, valueAnimator);
            return;
        }
        if (i2 == 2) {
            SearchViewAnimationHelper.lambda$addFadeThroughDrawableAnimatorIfNeeded$4((FadeThroughDrawable) obj, valueAnimator);
        } else if (i2 != 3) {
            ((SearchViewAnimationHelper.DefaultAnimationDelegate) obj).lambda$addTextFadeAnimatorIfNeeded$2(valueAnimator);
        } else {
            SearchViewAnimationHelper.lambda$addBackButtonAnimatorIfNeeded$2((ImageButton) obj, valueAnimator);
        }
    }
}
