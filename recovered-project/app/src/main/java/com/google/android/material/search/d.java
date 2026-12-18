package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.google.android.material.search.SearchViewAnimationHelper;
import com.google.android.material.shape.MaterialShapeDrawable;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f2109;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2110;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f2111;

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f2110 = i2;
        this.f2109 = obj;
        this.f2111 = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f2110;
        Object obj = this.f2111;
        Object obj2 = this.f2109;
        if (i2 != 0) {
            ((SearchViewAnimationHelper.DefaultAnimationDelegate) obj2).lambda$addEditTextClipAnimator$1((Rect) obj, valueAnimator);
        } else {
            SearchBarAnimationHelper.lambda$getExpandedViewBackgroundUpdateListener$1((MaterialShapeDrawable) obj2, (View) obj, valueAnimator);
        }
    }
}
