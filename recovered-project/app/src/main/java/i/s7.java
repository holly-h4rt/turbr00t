package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.ExpandCollapseAnimationHelper;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;
import com.google.android.material.progressindicator.DeterminateDrawable;
import com.google.android.material.shape.MaterialShapeDrawable;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f13377;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f13378;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f13379;

    public /* synthetic */ s7(int i2, Object obj, Object obj2) {
        this.f13378 = i2;
        this.f13377 = obj;
        this.f13379 = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f13378;
        Object obj = this.f13379;
        Object obj2 = this.f13377;
        if (i2 == 0) {
            AppBarLayout.m2827((AppBarLayout) obj2, (MaterialShapeDrawable) obj, valueAnimator);
            return;
        }
        if (i2 == 1) {
            ((BrowserActivity) obj2).lambda$setHandMode$183((ConstraintLayout.LayoutParams) obj, valueAnimator);
        } else if (i2 != 2) {
            ExpandCollapseAnimationHelper.m3020((ExpandCollapseAnimationHelper) obj2, (Rect) obj, valueAnimator);
        } else {
            DeterminateDrawable.m3038((DeterminateDrawable) obj2, (BaseProgressIndicatorSpec) obj, valueAnimator);
        }
    }
}
