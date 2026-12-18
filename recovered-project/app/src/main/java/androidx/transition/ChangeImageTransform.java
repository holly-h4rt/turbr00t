package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.turbr00t.idm.R;
import i.dt2;
import i.ft2;
import i.ji;
import i.qo;
import i.wo;
import i.xo;
import i.yi1;
import i.yo;
import i.zi1;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ChangeImageTransform extends Transition {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final String[] f1613 = {"android:changeImageTransform:matrix", "android:changeImageTransform:bounds"};

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final wo f1614 = new Object();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final qo f1615 = new qo(5, "animatedTransform", Matrix.class);

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m2568(ft2 ft2Var, boolean z) {
        Matrix matrix;
        View view = ft2Var.f5772;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() != null) {
                HashMap hashMap = ft2Var.f5773;
                hashMap.put("android:changeImageTransform:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
                Matrix matrix2 = z ? (Matrix) imageView.getTag(R.id.transition_image_transform) : null;
                if (matrix2 == null) {
                    Drawable drawable = imageView.getDrawable();
                    if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
                        matrix2 = new Matrix(imageView.getImageMatrix());
                    } else {
                        int i2 = xo.f16347[imageView.getScaleType().ordinal()];
                        if (i2 == 1) {
                            Drawable drawable2 = imageView.getDrawable();
                            matrix = new Matrix();
                            matrix.postScale(imageView.getWidth() / drawable2.getIntrinsicWidth(), imageView.getHeight() / drawable2.getIntrinsicHeight());
                        } else if (i2 != 2) {
                            matrix2 = new Matrix(imageView.getImageMatrix());
                        } else {
                            Drawable drawable3 = imageView.getDrawable();
                            int intrinsicWidth = drawable3.getIntrinsicWidth();
                            float width = imageView.getWidth();
                            float f = intrinsicWidth;
                            int intrinsicHeight = drawable3.getIntrinsicHeight();
                            float height = imageView.getHeight();
                            float f2 = intrinsicHeight;
                            float max = Math.max(width / f, height / f2);
                            int round = Math.round((width - (f * max)) / 2.0f);
                            int round2 = Math.round((height - (f2 * max)) / 2.0f);
                            matrix = new Matrix();
                            matrix.postScale(max, max);
                            matrix.postTranslate(round, round2);
                        }
                        matrix2 = matrix;
                    }
                }
                hashMap.put("android:changeImageTransform:matrix", matrix2);
            }
        }
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(ft2 ft2Var) {
        m2568(ft2Var, false);
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(ft2 ft2Var) {
        m2568(ft2Var, true);
    }

    @Override // androidx.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, ft2 ft2Var, ft2 ft2Var2) {
        if (ft2Var != null) {
            HashMap hashMap = ft2Var.f5773;
            if (ft2Var2 != null) {
                HashMap hashMap2 = ft2Var2.f5773;
                Rect rect = (Rect) hashMap.get("android:changeImageTransform:bounds");
                Rect rect2 = (Rect) hashMap2.get("android:changeImageTransform:bounds");
                if (rect != null && rect2 != null) {
                    Matrix matrix = (Matrix) hashMap.get("android:changeImageTransform:matrix");
                    Matrix matrix2 = (Matrix) hashMap2.get("android:changeImageTransform:matrix");
                    boolean z = matrix != null ? matrix.equals(matrix2) : matrix2 == null;
                    if (!rect.equals(rect2) || !z) {
                        ImageView imageView = (ImageView) ft2Var2.f5772;
                        Drawable drawable = imageView.getDrawable();
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        int intrinsicHeight = drawable.getIntrinsicHeight();
                        qo qoVar = f1615;
                        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                            yi1 yi1Var = zi1.f17334;
                            return ObjectAnimator.ofObject(imageView, qoVar, f1614, yi1Var, yi1Var);
                        }
                        if (matrix == null) {
                            matrix = zi1.f17334;
                        }
                        if (matrix2 == null) {
                            matrix2 = zi1.f17334;
                        }
                        qoVar.getClass();
                        ji.m6272(imageView, matrix);
                        ObjectAnimator ofObject = ObjectAnimator.ofObject(imageView, qoVar, new dt2(), matrix, matrix2);
                        yo yoVar = new yo(imageView, matrix, matrix2);
                        ofObject.addListener(yoVar);
                        ofObject.addPauseListener(yoVar);
                        addListener(yoVar);
                        return ofObject;
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.transition.Transition
    public final String[] getTransitionProperties() {
        return f1613;
    }

    @Override // androidx.transition.Transition
    public final boolean isSeekingSupported() {
        return true;
    }
}
