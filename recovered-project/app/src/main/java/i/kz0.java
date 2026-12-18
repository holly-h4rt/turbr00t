package i;

import android.animation.Animator;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kz0 implements Animator.AnimatorListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f8715;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f8716;

    public /* synthetic */ kz0(Object obj, int i2) {
        this.f8716 = i2;
        this.f8715 = obj;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    private final void m6643(Animator animator) {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m6644(Animator animator) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m6645(Animator animator) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m6646(Animator animator) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m6647(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f8716;
        Object obj = this.f8715;
        if (i2 != 0) {
            ((ei0) obj).mo3377(null);
        } else {
            ((View) obj).setTag(null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (this.f8716 != 0) {
            ((ei0) this.f8715).mo3381(null);
        }
    }
}
