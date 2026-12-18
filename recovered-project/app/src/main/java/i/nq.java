package i;

import android.animation.Animator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nq implements Animator.AnimatorListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ pq f10341;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ oq f10342;

    public nq(pq pqVar, oq oqVar) {
        this.f10341 = pqVar;
        this.f10342 = oqVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        pq pqVar = this.f10341;
        oq oqVar = this.f10342;
        pqVar.m8235(1.0f, oqVar, true);
        oqVar.f10847 = oqVar.f10851;
        oqVar.f10848 = oqVar.f10852;
        oqVar.f10845 = oqVar.f10856;
        oqVar.m7744((oqVar.f10855 + 1) % oqVar.f10854.length);
        if (!pqVar.f11784) {
            pqVar.f11783 += 1.0f;
            return;
        }
        pqVar.f11784 = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (oqVar.f10846) {
            oqVar.f10846 = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f10341.f11783 = 0.0f;
    }
}
