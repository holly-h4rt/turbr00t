package com.google.android.material.search;

import android.animation.ValueAnimator;
import com.google.android.material.search.SearchViewAnimationHelper;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ SearchViewAnimationHelper.ContainedAnimationDelegate f2117;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2118;

    public /* synthetic */ g(SearchViewAnimationHelper.ContainedAnimationDelegate containedAnimationDelegate, int i2) {
        this.f2118 = i2;
        this.f2117 = containedAnimationDelegate;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f2118;
        SearchViewAnimationHelper.ContainedAnimationDelegate containedAnimationDelegate = this.f2117;
        if (i2 == 0) {
            SearchViewAnimationHelper.ContainedAnimationDelegate.m3060(containedAnimationDelegate, valueAnimator);
        } else if (i2 != 1) {
            SearchViewAnimationHelper.ContainedAnimationDelegate.m3062(containedAnimationDelegate, valueAnimator);
        } else {
            SearchViewAnimationHelper.ContainedAnimationDelegate.m3063(containedAnimationDelegate, valueAnimator);
        }
    }
}
