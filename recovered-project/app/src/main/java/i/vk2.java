package i;

import android.view.View;
import android.view.animation.Animation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.codetroopers.betterpickers.numberpicker.NumberPickerErrorTextView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vk2 implements Animation.AnimationListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ View f15286;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15287;

    public /* synthetic */ vk2(int i2, View view) {
        this.f15287 = i2;
        this.f15286 = view;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    private final void m9712(Animation animation) {
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    private final void m9713(Animation animation) {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m9714(Animation animation) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m9715(Animation animation) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m9716(Animation animation) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m9717(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        zk2 zk2Var;
        int i2 = this.f15287;
        View view = this.f15286;
        if (i2 == 0) {
            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view;
            if (!swipeRefreshLayout.f1568) {
                swipeRefreshLayout.m2557();
                return;
            }
            swipeRefreshLayout.f1569.setAlpha(255);
            swipeRefreshLayout.f1569.start();
            if (swipeRefreshLayout.f1590 && (zk2Var = swipeRefreshLayout.f1566) != null) {
                zk2Var.mo7545();
            }
            swipeRefreshLayout.f1584 = swipeRefreshLayout.f1572.getTop();
            return;
        }
        if (i2 != 1) {
            ((NumberPickerErrorTextView) view).setVisibility(4);
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout2 = (SwipeRefreshLayout) view;
        wk2 wk2Var = new wk2(swipeRefreshLayout2, 1);
        swipeRefreshLayout2.f1596 = wk2Var;
        wk2Var.setDuration(150L);
        jq jqVar = swipeRefreshLayout2.f1572;
        jqVar.f7949 = null;
        jqVar.clearAnimation();
        swipeRefreshLayout2.f1572.startAnimation(swipeRefreshLayout2.f1596);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
