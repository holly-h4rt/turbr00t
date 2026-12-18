package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.turbr00t.idm.R;
import i.bd3;
import i.e10;
import i.fl0;
import i.ft2;
import i.qo;
import i.ro;
import i.so;
import i.to;
import i.uo;
import i.uv2;
import i.z83;
import i.zq1;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ChangeBounds extends Transition {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final qo f1603;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final qo f1604;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final qo f1605;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final qo f1607;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final qo f1608;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean f1610;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final String[] f1606 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final fl0 f1609 = new fl0(1);

    static {
        String str = "topLeft";
        Class<PointF> cls = PointF.class;
        f1608 = new qo(0, str, cls);
        String str2 = "bottomRight";
        f1607 = new qo(1, str2, cls);
        f1603 = new qo(2, str2, cls);
        f1604 = new qo(3, str, cls);
        f1605 = new qo(4, "position", cls);
    }

    public ChangeBounds() {
        this.f1610 = false;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1610 = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bd3.f3221);
        boolean z = uv2.m9581((XmlResourceParser) attributeSet, "resizeClip") ? obtainStyledAttributes.getBoolean(0, false) : false;
        obtainStyledAttributes.recycle();
        this.f1610 = z;
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(ft2 ft2Var) {
        captureValues(ft2Var);
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(ft2 ft2Var) {
        Rect rect;
        captureValues(ft2Var);
        if (!this.f1610 || (rect = (Rect) ft2Var.f5772.getTag(R.id.transition_clip)) == null) {
            return;
        }
        ft2Var.f5773.put("android:changeBounds:clip", rect);
    }

    public final void captureValues(ft2 ft2Var) {
        View view = ft2Var.f5772;
        HashMap hashMap = ft2Var.f5773;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", ft2Var.f5772.getParent());
        if (this.f1610) {
            hashMap.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, ft2 ft2Var, ft2 ft2Var2) {
        int i2;
        int i3;
        int i4;
        int i5;
        ObjectAnimator m10421;
        int i6;
        Rect rect;
        Animator animator;
        AnimatorSet animatorSet;
        Path path;
        qo qoVar;
        if (ft2Var != null) {
            HashMap hashMap = ft2Var.f5773;
            if (ft2Var2 != null) {
                HashMap hashMap2 = ft2Var2.f5773;
                ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
                ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
                if (viewGroup2 != null && viewGroup3 != null) {
                    View view = ft2Var2.f5772;
                    Rect rect2 = (Rect) hashMap.get("android:changeBounds:bounds");
                    Rect rect3 = (Rect) hashMap2.get("android:changeBounds:bounds");
                    int i7 = rect2.left;
                    int i8 = rect3.left;
                    int i9 = rect2.top;
                    int i10 = rect3.top;
                    int i11 = rect2.right;
                    int i12 = rect3.right;
                    int i13 = rect2.bottom;
                    int i14 = rect3.bottom;
                    int i15 = i11 - i7;
                    int i16 = i13 - i9;
                    int i17 = i12 - i8;
                    int i18 = i14 - i10;
                    Rect rect4 = (Rect) hashMap.get("android:changeBounds:clip");
                    Rect rect5 = (Rect) hashMap2.get("android:changeBounds:clip");
                    if ((i15 == 0 || i16 == 0) && (i17 == 0 || i18 == 0)) {
                        i2 = 0;
                    } else {
                        i2 = (i7 == i8 && i9 == i10) ? 0 : 1;
                        if (i11 != i12 || i13 != i14) {
                            i2++;
                        }
                    }
                    if (rect4 == null ? rect5 != null : !rect4.equals(rect5)) {
                        i2++;
                    }
                    int i19 = i2;
                    if (i19 > 0) {
                        boolean z = this.f1610;
                        qo qoVar2 = f1605;
                        if (z) {
                            z83.m10338(view, i7, i9, i7 + Math.max(i15, i17), i9 + Math.max(i16, i18));
                            if (i7 == i8 && i9 == i10) {
                                i3 = i12;
                                i4 = i7;
                                i5 = i9;
                                m10421 = null;
                            } else {
                                i3 = i12;
                                i4 = i7;
                                i5 = i9;
                                m10421 = zq1.m10421(view, qoVar2, getPathMotion().getPath(i7, i9, i8, i10));
                            }
                            boolean z2 = rect4 == null;
                            if (z2) {
                                i6 = 0;
                                rect = new Rect(0, 0, i15, i16);
                            } else {
                                i6 = 0;
                                rect = rect4;
                            }
                            int i20 = rect5 == null ? 1 : i6;
                            Rect rect6 = i20 != 0 ? new Rect(i6, i6, i17, i18) : rect5;
                            if (rect.equals(rect6)) {
                                animator = null;
                            } else {
                                view.setClipBounds(rect);
                                animator = ObjectAnimator.ofObject(view, "clipBounds", f1609, rect, rect6);
                                so soVar = new so(view, rect, z2, rect6, i20, i4, i5, i11, i13, i8, i10, i3, i14);
                                animator.addListener(soVar);
                                addListener(soVar);
                            }
                            if (m10421 != null) {
                                if (animator != null) {
                                    animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(m10421, animator);
                                    animator = animatorSet;
                                }
                                animator = m10421;
                            }
                        } else {
                            z83.m10338(view, i7, i9, i11, i13);
                            if (i19 != 2) {
                                if (i7 == i8 && i9 == i10) {
                                    path = getPathMotion().getPath(i11, i13, i12, i14);
                                    qoVar = f1603;
                                } else {
                                    path = getPathMotion().getPath(i7, i9, i8, i10);
                                    qoVar = f1604;
                                }
                                m10421 = zq1.m10421(view, qoVar, path);
                            } else if (i15 == i17 && i16 == i18) {
                                m10421 = zq1.m10421(view, qoVar2, getPathMotion().getPath(i7, i9, i8, i10));
                            } else {
                                uo uoVar = new uo(view);
                                Animator[] animatorArr = {zq1.m10421(uoVar, f1608, getPathMotion().getPath(i7, i9, i8, i10)), zq1.m10421(uoVar, f1607, getPathMotion().getPath(i11, i13, i12, i14))};
                                animatorSet = new AnimatorSet();
                                animatorSet.playTogether(animatorArr);
                                animatorSet.addListener(new ro(uoVar));
                                animator = animatorSet;
                            }
                            animator = m10421;
                        }
                        if (!(view.getParent() instanceof ViewGroup)) {
                            return animator;
                        }
                        ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                        e10.m5055(viewGroup4, true);
                        getRootTransition().addListener(new to(viewGroup4));
                        return animator;
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.transition.Transition
    public final String[] getTransitionProperties() {
        return f1606;
    }

    @Override // androidx.transition.Transition
    public final boolean isSeekingSupported() {
        return true;
    }
}
