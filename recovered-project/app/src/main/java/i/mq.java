package i;

import android.animation.ValueAnimator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mq implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ pq f9744;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ oq f9745;

    public mq(pq pqVar, oq oqVar) {
        this.f9744 = pqVar;
        this.f9745 = oqVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        oq oqVar = this.f9745;
        pq.m8233(floatValue, oqVar);
        pq pqVar = this.f9744;
        pqVar.m8235(floatValue, oqVar, false);
        pqVar.invalidateSelf();
    }
}
