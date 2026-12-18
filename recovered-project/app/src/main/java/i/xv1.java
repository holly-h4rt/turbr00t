package i;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.ui.DefaultTimeBar;
import androidx.media3.ui.PlayerControlView;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class xv1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16417;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ bw1 f16418;

    public /* synthetic */ xv1(bw1 bw1Var, int i2) {
        this.f16417 = i2;
        this.f16418 = bw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        AnimatorSet animatorSet;
        int i2 = this.f16417;
        bw1 bw1Var = this.f16418;
        if (i2 == 0) {
            bw1Var.m3859();
            return;
        }
        if (i2 == 1) {
            View view = bw1Var.f3449;
            ViewGroup viewGroup = bw1Var.f3454;
            if (viewGroup != null) {
                viewGroup.setVisibility(bw1Var.O ? 0 : 4);
            }
            if (view != null) {
                int dimensionPixelSize = bw1Var.f3461.getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (bw1Var.O) {
                        dimensionPixelSize = 0;
                    }
                    marginLayoutParams.bottomMargin = dimensionPixelSize;
                    view.setLayoutParams(marginLayoutParams);
                }
                if (view instanceof DefaultTimeBar) {
                    DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view;
                    Rect rect = defaultTimeBar.f1237;
                    ValueAnimator valueAnimator = defaultTimeBar.f1264;
                    if (bw1Var.O) {
                        if (valueAnimator.isStarted()) {
                            valueAnimator.cancel();
                        }
                        defaultTimeBar.f1267 = true;
                    } else {
                        int i3 = bw1Var.f3467;
                        if (i3 == 1) {
                            if (valueAnimator.isStarted()) {
                                valueAnimator.cancel();
                            }
                            defaultTimeBar.f1267 = false;
                        } else if (i3 != 3) {
                            if (valueAnimator.isStarted()) {
                                valueAnimator.cancel();
                            }
                            defaultTimeBar.f1267 = false;
                            f = 1.0f;
                            defaultTimeBar.f1262 = f;
                            defaultTimeBar.invalidate(rect);
                        }
                    }
                    f = 0.0f;
                    defaultTimeBar.f1262 = f;
                    defaultTimeBar.invalidate(rect);
                }
            }
            Iterator it = bw1Var.f3470.iterator();
            while (it.hasNext()) {
                View view2 = (View) it.next();
                view2.setVisibility((bw1Var.O && bw1.m3857(view2)) ? 4 : 0);
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                animatorSet = bw1Var.f3452;
            } else {
                if (i2 != 4) {
                    if (i2 != 5) {
                        bw1Var.m3862(2);
                        return;
                    } else {
                        bw1Var.f3447.start();
                        bw1Var.m3860(bw1Var.f3466, 2000L);
                        return;
                    }
                }
                animatorSet = bw1Var.f3448;
            }
            animatorSet.start();
            return;
        }
        ValueAnimator valueAnimator2 = bw1Var.f3446;
        View view3 = bw1Var.f3450;
        PlayerControlView playerControlView = bw1Var.f3461;
        ViewGroup viewGroup2 = bw1Var.f3459;
        ViewGroup viewGroup3 = bw1Var.f3458;
        if (viewGroup3 == null || viewGroup2 == null) {
            return;
        }
        int width = (playerControlView.getWidth() - playerControlView.getPaddingLeft()) - playerControlView.getPaddingRight();
        while (viewGroup2.getChildCount() > 1) {
            int childCount = viewGroup2.getChildCount() - 2;
            View childAt = viewGroup2.getChildAt(childCount);
            viewGroup2.removeViewAt(childCount);
            viewGroup3.addView(childAt, 0);
        }
        if (view3 != null) {
            view3.setVisibility(8);
        }
        int m3858 = bw1.m3858(bw1Var.f3457);
        int childCount2 = viewGroup3.getChildCount() - 1;
        for (int i4 = 0; i4 < childCount2; i4++) {
            m3858 += bw1.m3858(viewGroup3.getChildAt(i4));
        }
        if (m3858 <= width) {
            ViewGroup viewGroup4 = bw1Var.f3456;
            if (viewGroup4 == null || viewGroup4.getVisibility() != 0 || valueAnimator2.isStarted()) {
                return;
            }
            bw1Var.f3445.cancel();
            valueAnimator2.start();
            return;
        }
        if (view3 != null) {
            view3.setVisibility(0);
            m3858 += bw1.m3858(view3);
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < childCount2; i5++) {
            View childAt2 = viewGroup3.getChildAt(i5);
            m3858 -= bw1.m3858(childAt2);
            arrayList.add(childAt2);
            if (m3858 <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        viewGroup3.removeViews(0, arrayList.size());
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            viewGroup2.addView((View) arrayList.get(i6), viewGroup2.getChildCount() - 1);
        }
    }
}
