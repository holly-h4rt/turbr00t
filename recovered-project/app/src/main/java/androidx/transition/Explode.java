package androidx.transition;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.turbr00t.idm.R;
import i.ft2;
import i.lt2;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class Explode extends Visibility {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final DecelerateInterpolator f1624 = new DecelerateInterpolator();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final AccelerateInterpolator f1625 = new AccelerateInterpolator();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int[] f1626;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, i.zs2] */
    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1626 = new int[2];
        setPropagation(new Object());
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public final void captureEndValues(ft2 ft2Var) {
        super.captureEndValues(ft2Var);
        m2571(ft2Var);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public final void captureStartValues(ft2 ft2Var) {
        super.captureStartValues(ft2Var);
        m2571(ft2Var);
    }

    @Override // androidx.transition.Transition
    public final boolean isSeekingSupported() {
        return true;
    }

    @Override // androidx.transition.Visibility
    public final Animator onAppear(ViewGroup viewGroup, View view, ft2 ft2Var, ft2 ft2Var2) {
        Rect rect = (Rect) ft2Var2.f5773.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        m2572(viewGroup, rect, this.f1626);
        return lt2.m6859(view, ft2Var2, rect.left, rect.top, translationX + r0[0], translationY + r0[1], translationX, translationY, f1624, this);
    }

    @Override // androidx.transition.Visibility
    public final Animator onDisappear(ViewGroup viewGroup, View view, ft2 ft2Var, ft2 ft2Var2) {
        float f;
        float f2;
        Rect rect = (Rect) ft2Var.f5773.get("android:explode:screenBounds");
        int i2 = rect.left;
        int i3 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) ft2Var.f5772.getTag(R.id.transition_position);
        if (iArr != null) {
            f = (r7 - rect.left) + translationX;
            f2 = (r0 - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f = translationX;
            f2 = translationY;
        }
        m2572(viewGroup, rect, this.f1626);
        return lt2.m6859(view, ft2Var, i2, i3, translationX, translationY, f + r0[0], f2 + r0[1], f1625, this);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2571(ft2 ft2Var) {
        View view = ft2Var.f5772;
        int[] iArr = this.f1626;
        view.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        ft2Var.f5773.put("android:explode:screenBounds", new Rect(i2, i3, view.getWidth() + i2, view.getHeight() + i3));
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2572(ViewGroup viewGroup, Rect rect, int[] iArr) {
        int centerX;
        int centerY;
        int[] iArr2 = this.f1626;
        viewGroup.getLocationOnScreen(iArr2);
        int i2 = iArr2[0];
        int i3 = iArr2[1];
        Rect epicenter = getEpicenter();
        if (epicenter == null) {
            centerX = Math.round(viewGroup.getTranslationX()) + (viewGroup.getWidth() / 2) + i2;
            centerY = Math.round(viewGroup.getTranslationY()) + (viewGroup.getHeight() / 2) + i3;
        } else {
            centerX = epicenter.centerX();
            centerY = epicenter.centerY();
        }
        float centerX2 = rect.centerX() - centerX;
        float centerY2 = rect.centerY() - centerY;
        if (centerX2 == 0.0f && centerY2 == 0.0f) {
            centerX2 = ((float) (Math.random() * 2.0d)) - 1.0f;
            centerY2 = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float sqrt = (float) Math.sqrt((centerY2 * centerY2) + (centerX2 * centerX2));
        int i4 = centerX - i2;
        int i5 = centerY - i3;
        float max = Math.max(i4, viewGroup.getWidth() - i4);
        float max2 = Math.max(i5, viewGroup.getHeight() - i5);
        float sqrt2 = (float) Math.sqrt((max2 * max2) + (max * max));
        iArr[0] = Math.round((centerX2 / sqrt) * sqrt2);
        iArr[1] = Math.round(sqrt2 * (centerY2 / sqrt));
    }
}
