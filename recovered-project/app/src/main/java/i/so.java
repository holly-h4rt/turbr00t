package i;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import android.view.View;
import androidx.transition.Transition;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class so extends AnimatorListenerAdapter implements us2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f13554;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f13555;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int f13556;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int f13557;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f13558;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f13559;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Rect f13560;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int f13561;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int f13562;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int f13563;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int f13564;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Rect f13565;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final View f13566;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f13567;

    public so(View view, Rect rect, boolean z, Rect rect2, boolean z2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f13566 = view;
        this.f13565 = rect;
        this.f13567 = z;
        this.f13560 = rect2;
        this.f13558 = z2;
        this.f13559 = i2;
        this.f13563 = i3;
        this.f13564 = i4;
        this.f13561 = i5;
        this.f13562 = i6;
        this.f13556 = i7;
        this.f13557 = i8;
        this.f13554 = i9;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        Rect rect;
        int i2;
        int i3;
        int i4;
        int i5;
        if (this.f13555) {
            return;
        }
        if (z) {
            if (!this.f13567) {
                rect = this.f13565;
            }
            rect = null;
        } else {
            if (!this.f13558) {
                rect = this.f13560;
            }
            rect = null;
        }
        View view = this.f13566;
        view.setClipBounds(rect);
        if (z) {
            i2 = this.f13564;
            i3 = this.f13561;
            i4 = this.f13559;
            i5 = this.f13563;
        } else {
            i2 = this.f13557;
            i3 = this.f13554;
            i4 = this.f13562;
            i5 = this.f13556;
        }
        z83.m10338(view, i4, i5, i2, i3);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        onAnimationStart(animator, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        int i2 = this.f13564;
        int i3 = this.f13559;
        int i4 = this.f13557;
        int i5 = this.f13562;
        int max = Math.max(i2 - i3, i4 - i5);
        int i6 = this.f13561;
        int i7 = this.f13563;
        int i8 = this.f13554;
        int i9 = this.f13556;
        int max2 = Math.max(i6 - i7, i8 - i9);
        if (z) {
            i3 = i5;
            i7 = i9;
        }
        View view = this.f13566;
        z83.m10338(view, i3, i7, max + i3, max2 + i7);
        view.setClipBounds(z ? this.f13560 : this.f13565);
    }

    @Override // i.us2
    public final void onTransitionCancel(Transition transition) {
        this.f13555 = true;
    }

    @Override // i.us2
    public final void onTransitionEnd(Transition transition) {
    }

    @Override // i.us2
    public final void onTransitionPause(Transition transition) {
        View view = this.f13566;
        view.setTag(R.id.transition_clip, view.getClipBounds());
        view.setClipBounds(this.f13558 ? null : this.f13560);
    }

    @Override // i.us2
    public final void onTransitionResume(Transition transition) {
        View view = this.f13566;
        Rect rect = (Rect) view.getTag(R.id.transition_clip);
        view.setTag(R.id.transition_clip, null);
        view.setClipBounds(rect);
    }

    @Override // i.us2
    public final void onTransitionStart(Transition transition) {
    }
}
