package i;

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n6 extends bd3 {

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final ObjectAnimator f10016;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final boolean f10017;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.animation.TimeInterpolator, java.lang.Object, i.o6] */
    public n6(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        int i2 = z ? numberOfFrames - 1 : 0;
        int i3 = z ? 0 : numberOfFrames - 1;
        ?? obj = new Object();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        obj.f10558 = numberOfFrames2;
        int[] iArr = obj.f10559;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            obj.f10559 = iArr;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < numberOfFrames2; i5++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i5) - 1 : i5);
            iArr[i5] = duration;
            i4 += duration;
        }
        obj.f10560 = i4;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i2, i3);
        ofInt.setAutoCancel(true);
        ofInt.setDuration(obj.f10560);
        ofInt.setInterpolator(obj);
        this.f10017 = z2;
        this.f10016 = ofInt;
    }

    @Override // i.bd3
    /* renamed from: ۦۖۦ */
    public final boolean mo3781() {
        return this.f10017;
    }

    @Override // i.bd3
    /* renamed from: ۦۘۚ */
    public final void mo3782() {
        this.f10016.start();
    }

    @Override // i.bd3
    /* renamed from: ۦۘۛ */
    public final void mo3783() {
        this.f10016.cancel();
    }

    @Override // i.bd3
    /* renamed from: ۦۘۦ */
    public final void mo3784() {
        this.f10016.reverse();
    }
}
