package i;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.media3.ui.PlayerControlView;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bw1 {
    public boolean O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final AnimatorSet f3444;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ValueAnimator f3445;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ValueAnimator f3446;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final AnimatorSet f3447;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AnimatorSet f3448;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final View f3449;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final View f3450;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final AnimatorSet f3451;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final AnimatorSet f3452;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ViewGroup f3453;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ViewGroup f3454;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ViewGroup f3455;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final ViewGroup f3456;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final ViewGroup f3457;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final ViewGroup f3458;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ViewGroup f3459;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final View f3460;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final PlayerControlView f3461;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ViewGroup f3462;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f3468;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final xv1 f3471 = new xv1(this, 0);

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final xv1 f3472 = new xv1(this, 3);

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final xv1 f3466 = new xv1(this, 4);

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final xv1 f3464 = new xv1(this, 5);

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final xv1 f3465 = new xv1(this, 6);

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final co f3469 = new co(this, 3);

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean f3463 = true;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f3467 = 0;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final ArrayList f3470 = new ArrayList();

    public bw1(PlayerControlView playerControlView) {
        this.f3461 = playerControlView;
        final int i2 = 0;
        final int i3 = 3;
        final int i4 = 1;
        this.f3462 = (ViewGroup) playerControlView.findViewById(R.id.exo_top_controls);
        this.f3460 = playerControlView.findViewById(R.id.exo_controls_background);
        this.f3455 = (ViewGroup) playerControlView.findViewById(R.id.exo_center_controls);
        this.f3454 = (ViewGroup) playerControlView.findViewById(R.id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) playerControlView.findViewById(R.id.exo_bottom_bar);
        this.f3453 = viewGroup;
        this.f3457 = (ViewGroup) playerControlView.findViewById(R.id.exo_time);
        View findViewById = playerControlView.findViewById(R.id.exo_progress);
        this.f3449 = findViewById;
        this.f3458 = (ViewGroup) playerControlView.findViewById(R.id.exo_basic_controls);
        this.f3459 = (ViewGroup) playerControlView.findViewById(R.id.exo_extra_controls);
        this.f3456 = (ViewGroup) playerControlView.findViewById(R.id.exo_extra_controls_scroll_view);
        View findViewById2 = playerControlView.findViewById(R.id.exo_overflow_show);
        this.f3450 = findViewById2;
        View findViewById3 = playerControlView.findViewById(R.id.exo_overflow_hide);
        if (findViewById2 != null && findViewById3 != null) {
            int i5 = 15;
            findViewById2.setOnClickListener(new n2(this, i5));
            findViewById3.setOnClickListener(new n2(this, i5));
        }
        final int i6 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: i.yv1

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ bw1 f16998;

            {
                this.f16998 = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue;
                ViewGroup viewGroup2;
                int i7 = i3;
                bw1 bw1Var = this.f16998;
                if (i7 == 0) {
                    floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    View view = bw1Var.f3460;
                    if (view != null) {
                        view.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup3 = bw1Var.f3462;
                    if (viewGroup3 != null) {
                        viewGroup3.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup4 = bw1Var.f3455;
                    if (viewGroup4 != null) {
                        viewGroup4.setAlpha(floatValue);
                    }
                    viewGroup2 = bw1Var.f3454;
                    if (viewGroup2 == null) {
                        return;
                    }
                } else {
                    if (i7 == 1 || i7 == 2) {
                        bw1Var.m3866(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        return;
                    }
                    floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    View view2 = bw1Var.f3460;
                    if (view2 != null) {
                        view2.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup5 = bw1Var.f3462;
                    if (viewGroup5 != null) {
                        viewGroup5.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup6 = bw1Var.f3455;
                    if (viewGroup6 != null) {
                        viewGroup6.setAlpha(floatValue);
                    }
                    viewGroup2 = bw1Var.f3454;
                    if (viewGroup2 == null) {
                        return;
                    }
                }
                viewGroup2.setAlpha(floatValue);
            }
        });
        ofFloat.addListener(new zv1(this, 0));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: i.yv1

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ bw1 f16998;

            {
                this.f16998 = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue;
                ViewGroup viewGroup2;
                int i7 = i2;
                bw1 bw1Var = this.f16998;
                if (i7 == 0) {
                    floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    View view = bw1Var.f3460;
                    if (view != null) {
                        view.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup3 = bw1Var.f3462;
                    if (viewGroup3 != null) {
                        viewGroup3.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup4 = bw1Var.f3455;
                    if (viewGroup4 != null) {
                        viewGroup4.setAlpha(floatValue);
                    }
                    viewGroup2 = bw1Var.f3454;
                    if (viewGroup2 == null) {
                        return;
                    }
                } else {
                    if (i7 == 1 || i7 == 2) {
                        bw1Var.m3866(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        return;
                    }
                    floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    View view2 = bw1Var.f3460;
                    if (view2 != null) {
                        view2.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup5 = bw1Var.f3462;
                    if (viewGroup5 != null) {
                        viewGroup5.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup6 = bw1Var.f3455;
                    if (viewGroup6 != null) {
                        viewGroup6.setAlpha(floatValue);
                    }
                    viewGroup2 = bw1Var.f3454;
                    if (viewGroup2 == null) {
                        return;
                    }
                }
                viewGroup2.setAlpha(floatValue);
            }
        });
        ofFloat2.addListener(new zv1(this, 1));
        Resources resources = playerControlView.getResources();
        float dimension = resources.getDimension(R.dimen.exo_styled_bottom_bar_height) - resources.getDimension(R.dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(R.dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f3447 = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new aw1(this, playerControlView, i2));
        animatorSet.play(ofFloat).with(m3856(0.0f, dimension, findViewById)).with(m3856(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f3448 = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new aw1(this, playerControlView, i4));
        animatorSet2.play(m3856(dimension, dimension2, findViewById)).with(m3856(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f3452 = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new aw1(this, playerControlView, i6));
        animatorSet3.play(ofFloat).with(m3856(0.0f, dimension2, findViewById)).with(m3856(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f3451 = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new zv1(this, 2));
        animatorSet4.play(ofFloat2).with(m3856(dimension, 0.0f, findViewById)).with(m3856(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f3444 = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new zv1(this, 3));
        animatorSet5.play(ofFloat2).with(m3856(dimension2, 0.0f, findViewById)).with(m3856(dimension2, 0.0f, viewGroup));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3445 = ofFloat3;
        ofFloat3.setDuration(250L);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: i.yv1

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ bw1 f16998;

            {
                this.f16998 = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue;
                ViewGroup viewGroup2;
                int i7 = i4;
                bw1 bw1Var = this.f16998;
                if (i7 == 0) {
                    floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    View view = bw1Var.f3460;
                    if (view != null) {
                        view.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup3 = bw1Var.f3462;
                    if (viewGroup3 != null) {
                        viewGroup3.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup4 = bw1Var.f3455;
                    if (viewGroup4 != null) {
                        viewGroup4.setAlpha(floatValue);
                    }
                    viewGroup2 = bw1Var.f3454;
                    if (viewGroup2 == null) {
                        return;
                    }
                } else {
                    if (i7 == 1 || i7 == 2) {
                        bw1Var.m3866(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        return;
                    }
                    floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    View view2 = bw1Var.f3460;
                    if (view2 != null) {
                        view2.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup5 = bw1Var.f3462;
                    if (viewGroup5 != null) {
                        viewGroup5.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup6 = bw1Var.f3455;
                    if (viewGroup6 != null) {
                        viewGroup6.setAlpha(floatValue);
                    }
                    viewGroup2 = bw1Var.f3454;
                    if (viewGroup2 == null) {
                        return;
                    }
                }
                viewGroup2.setAlpha(floatValue);
            }
        });
        ofFloat3.addListener(new zv1(this, 4));
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f3446 = ofFloat4;
        ofFloat4.setDuration(250L);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: i.yv1

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ bw1 f16998;

            {
                this.f16998 = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue;
                ViewGroup viewGroup2;
                int i7 = i6;
                bw1 bw1Var = this.f16998;
                if (i7 == 0) {
                    floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    View view = bw1Var.f3460;
                    if (view != null) {
                        view.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup3 = bw1Var.f3462;
                    if (viewGroup3 != null) {
                        viewGroup3.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup4 = bw1Var.f3455;
                    if (viewGroup4 != null) {
                        viewGroup4.setAlpha(floatValue);
                    }
                    viewGroup2 = bw1Var.f3454;
                    if (viewGroup2 == null) {
                        return;
                    }
                } else {
                    if (i7 == 1 || i7 == 2) {
                        bw1Var.m3866(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        return;
                    }
                    floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    View view2 = bw1Var.f3460;
                    if (view2 != null) {
                        view2.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup5 = bw1Var.f3462;
                    if (viewGroup5 != null) {
                        viewGroup5.setAlpha(floatValue);
                    }
                    ViewGroup viewGroup6 = bw1Var.f3455;
                    if (viewGroup6 != null) {
                        viewGroup6.setAlpha(floatValue);
                    }
                    viewGroup2 = bw1Var.f3454;
                    if (viewGroup2 == null) {
                        return;
                    }
                }
                viewGroup2.setAlpha(floatValue);
            }
        });
        ofFloat4.addListener(new zv1(this, 5));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static ObjectAnimator m3856(float f, float f2, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static boolean m3857(View view) {
        int id = view.getId();
        return id == R.id.exo_bottom_bar || id == R.id.exo_media_route_button_placeholder || id == R.id.exo_prev || id == R.id.exo_next || id == R.id.exo_rew || id == R.id.exo_rew_with_amount || id == R.id.exo_ffwd || id == R.id.exo_ffwd_with_amount;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static int m3858(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + width;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m3859() {
        AnimatorSet animatorSet;
        if (this.f3463) {
            int i2 = this.f3467;
            if (i2 == 1) {
                animatorSet = this.f3451;
            } else if (i2 == 2) {
                animatorSet = this.f3444;
            } else if (i2 == 3) {
                this.f3468 = true;
            } else if (i2 == 4) {
                return;
            }
            animatorSet.start();
        } else {
            m3862(0);
        }
        m3863();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m3860(Runnable runnable, long j) {
        if (j >= 0) {
            this.f3461.postDelayed(runnable, j);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m3861() {
        xv1 xv1Var = this.f3465;
        PlayerControlView playerControlView = this.f3461;
        playerControlView.removeCallbacks(xv1Var);
        playerControlView.removeCallbacks(this.f3472);
        playerControlView.removeCallbacks(this.f3464);
        playerControlView.removeCallbacks(this.f3466);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3862(int i2) {
        int i3;
        int i4 = this.f3467;
        this.f3467 = i2;
        PlayerControlView playerControlView = this.f3461;
        if (i2 != 2) {
            i3 = i4 == 2 ? 0 : 8;
            if (i4 == i2) {
                Iterator it = playerControlView.f1305.iterator();
                while (it.hasNext()) {
                    wv1 wv1Var = (wv1) it.next();
                    playerControlView.getVisibility();
                    ((dw1) wv1Var).f4702.m2379();
                }
                return;
            }
            return;
        }
        playerControlView.setVisibility(i3);
        if (i4 == i2) {
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m3863() {
        xv1 xv1Var;
        if (this.f3467 != 3) {
            m3861();
            int showTimeoutMs = this.f3461.getShowTimeoutMs();
            if (showTimeoutMs > 0) {
                if (!this.f3463) {
                    xv1Var = this.f3465;
                } else {
                    if (this.f3467 == 1) {
                        m3860(this.f3466, 2000L);
                        return;
                    }
                    xv1Var = this.f3464;
                }
                m3860(xv1Var, showTimeoutMs);
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m3864(View view, boolean z) {
        if (view != null) {
            ArrayList arrayList = this.f3470;
            if (z) {
                view.setVisibility((this.O && m3857(view)) ? 4 : 0);
                arrayList.add(view);
            } else {
                view.setVisibility(8);
                arrayList.remove(view);
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m3865(View view) {
        return view != null && this.f3470.contains(view);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3866(float f) {
        ViewGroup viewGroup = this.f3456;
        if (viewGroup != null) {
            viewGroup.setTranslationX((int) ((1.0f - f) * viewGroup.getWidth()));
        }
        ViewGroup viewGroup2 = this.f3457;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f);
        }
        ViewGroup viewGroup3 = this.f3458;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f);
        }
    }
}
