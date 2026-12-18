package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.media3.ui.PlayerControlView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class aw1 extends AnimatorListenerAdapter {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ PlayerControlView f2875;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2876;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ bw1 f2877;

    public /* synthetic */ aw1(bw1 bw1Var, PlayerControlView playerControlView, int i2) {
        this.f2876 = i2;
        this.f2877 = bw1Var;
        this.f2875 = playerControlView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f2876;
        PlayerControlView playerControlView = this.f2875;
        bw1 bw1Var = this.f2877;
        if (i2 != 0) {
            bw1Var.m3862(2);
            boolean z = bw1Var.f3468;
            if (i2 != 1) {
                if (!z) {
                    return;
                }
            } else if (!z) {
                return;
            }
        } else {
            bw1Var.m3862(1);
            if (!bw1Var.f3468) {
                return;
            }
        }
        playerControlView.post(bw1Var.f3471);
        bw1Var.f3468 = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f2877.m3862(3);
    }
}
