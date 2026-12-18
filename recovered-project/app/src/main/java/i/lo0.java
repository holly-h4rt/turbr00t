package i;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lo0 extends AnimationSet implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f9065;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ViewGroup f9066;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final View f9067;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f9068;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f9069;

    public lo0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f9065 = true;
        this.f9066 = viewGroup;
        this.f9067 = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.f9065 = true;
        if (this.f9069) {
            return true ^ this.f9068;
        }
        if (super.getTransformation(j, transformation)) {
            return true;
        }
        this.f9069 = true;
        ps1.m8245(this.f9066, this);
        return true;
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.f9065 = true;
        if (this.f9069) {
            return true ^ this.f9068;
        }
        if (super.getTransformation(j, transformation, f)) {
            return true;
        }
        this.f9069 = true;
        ps1.m8245(this.f9066, this);
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f9069;
        ViewGroup viewGroup = this.f9066;
        if (z || !this.f9065) {
            viewGroup.endViewTransition(this.f9067);
            this.f9068 = true;
        } else {
            this.f9065 = false;
            viewGroup.post(this);
        }
    }
}
