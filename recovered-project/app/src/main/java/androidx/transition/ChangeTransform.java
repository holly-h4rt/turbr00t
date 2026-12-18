package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.turbr00t.idm.R;
import i.ap;
import i.bd3;
import i.bp;
import i.cp;
import i.fl0;
import i.ft2;
import i.i63;
import i.jk;
import i.kz1;
import i.n63;
import i.or0;
import i.pr0;
import i.qo;
import i.sr0;
import i.u53;
import i.uv2;
import i.z53;
import i.z83;
import i.zi1;
import i.zo;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ChangeTransform extends Transition {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean f1621;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f1622;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Matrix f1623;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final String[] f1620 = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final qo f1617 = new qo(6, "nonTranslations", float[].class);

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final qo f1618 = new qo(7, "translations", PointF.class);

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final boolean f1619 = true;

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1621 = true;
        this.f1622 = true;
        this.f1623 = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bd3.f3215);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.f1621 = !uv2.m9581(xmlPullParser, "reparentWithOverlay") ? true : obtainStyledAttributes.getBoolean(1, true);
        this.f1622 = uv2.m9581(xmlPullParser, "reparent") ? obtainStyledAttributes.getBoolean(0, true) : true;
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(ft2 ft2Var) {
        m2570(ft2Var);
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(ft2 ft2Var) {
        m2570(ft2Var);
        if (f1619) {
            return;
        }
        ((ViewGroup) ft2Var.f5772.getParent()).startViewTransition(ft2Var.f5772);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x02c5, code lost:
    
        if (r19.size() != r4) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [i.pr0, android.widget.FrameLayout, android.view.View, java.lang.Object, android.view.ViewGroup] */
    @Override // androidx.transition.Transition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator createAnimator(ViewGroup viewGroup, ft2 ft2Var, ft2 ft2Var2) {
        ObjectAnimator ofPropertyValuesHolder;
        Object obj;
        ObjectAnimator objectAnimator;
        int i2;
        ViewGroup viewGroup2;
        ArrayList arrayList;
        ObjectAnimator objectAnimator2;
        ArrayList arrayList2;
        int i3;
        pr0 pr0Var;
        ft2 matchedTransitionValues;
        if (ft2Var != null) {
            HashMap hashMap = ft2Var.f5773;
            if (ft2Var2 != null) {
                HashMap hashMap2 = ft2Var2.f5773;
                if (hashMap.containsKey("android:changeTransform:parent") && hashMap2.containsKey("android:changeTransform:parent")) {
                    ViewGroup viewGroup3 = (ViewGroup) hashMap.get("android:changeTransform:parent");
                    View view = (ViewGroup) hashMap2.get("android:changeTransform:parent");
                    boolean z = this.f1622 && (!(isValidTarget(viewGroup3) && isValidTarget(view)) ? viewGroup3 == view : (matchedTransitionValues = getMatchedTransitionValues(viewGroup3, true)) != null && view == matchedTransitionValues.f5772);
                    Matrix matrix = (Matrix) hashMap.get("android:changeTransform:intermediateMatrix");
                    if (matrix != null) {
                        hashMap.put("android:changeTransform:matrix", matrix);
                    }
                    Matrix matrix2 = (Matrix) hashMap.get("android:changeTransform:intermediateParentMatrix");
                    if (matrix2 != null) {
                        hashMap.put("android:changeTransform:parentMatrix", matrix2);
                    }
                    if (z) {
                        Matrix matrix3 = (Matrix) hashMap2.get("android:changeTransform:parentMatrix");
                        ft2Var2.f5772.setTag(R.id.parent_matrix, matrix3);
                        Matrix matrix4 = this.f1623;
                        matrix4.reset();
                        matrix3.invert(matrix4);
                        Matrix matrix5 = (Matrix) hashMap.get("android:changeTransform:matrix");
                        if (matrix5 == null) {
                            matrix5 = new Matrix();
                            hashMap.put("android:changeTransform:matrix", matrix5);
                        }
                        matrix5.postConcat((Matrix) hashMap.get("android:changeTransform:parentMatrix"));
                        matrix5.postConcat(matrix4);
                    }
                    Matrix matrix6 = (Matrix) hashMap.get("android:changeTransform:matrix");
                    Matrix matrix7 = (Matrix) hashMap2.get("android:changeTransform:matrix");
                    if (matrix6 == null) {
                        matrix6 = zi1.f17334;
                    }
                    if (matrix7 == null) {
                        matrix7 = zi1.f17334;
                    }
                    if (matrix6.equals(matrix7)) {
                        obj = "android:changeTransform:parentMatrix";
                        ofPropertyValuesHolder = null;
                    } else {
                        cp cpVar = (cp) hashMap2.get("android:changeTransform:transforms");
                        View view2 = ft2Var2.f5772;
                        view2.setTranslationX(0.0f);
                        view2.setTranslationY(0.0f);
                        u53 u53Var = i63.f7043;
                        z53.m10320(view2, 0.0f);
                        view2.setScaleX(1.0f);
                        view2.setScaleY(1.0f);
                        view2.setRotationX(0.0f);
                        view2.setRotationY(0.0f);
                        view2.setRotation(0.0f);
                        float[] fArr = new float[9];
                        matrix6.getValues(fArr);
                        float[] fArr2 = new float[9];
                        matrix7.getValues(fArr2);
                        bp bpVar = new bp(view2, fArr);
                        Matrix matrix8 = matrix7;
                        fl0 fl0Var = new fl0(0);
                        fl0Var.f5662 = new float[9];
                        ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bpVar, PropertyValuesHolder.ofObject(f1617, fl0Var, fArr, fArr2), kz1.m6648(f1618, getPathMotion().getPath(fArr[2], fArr[5], fArr2[2], fArr2[5])));
                        obj = "android:changeTransform:parentMatrix";
                        ap apVar = new ap(view2, cpVar, bpVar, matrix8, z, this.f1621);
                        ofPropertyValuesHolder.addListener(apVar);
                        ofPropertyValuesHolder.addPauseListener(apVar);
                    }
                    boolean z2 = f1619;
                    if (z && ofPropertyValuesHolder != null && this.f1621) {
                        View view3 = ft2Var2.f5772;
                        Matrix matrix9 = new Matrix((Matrix) hashMap2.get(obj));
                        z83.f17189.mo5100(viewGroup, matrix9);
                        int i4 = sr0.f13587;
                        if (view3.getParent() instanceof ViewGroup) {
                            int i5 = pr0.f11795;
                            pr0 pr0Var2 = (pr0) viewGroup.getTag(R.id.ghost_view_holder);
                            sr0 sr0Var = (sr0) view3.getTag(R.id.ghost_view);
                            if (sr0Var == null || (pr0Var = (pr0) sr0Var.getParent()) == pr0Var2) {
                                i2 = 0;
                            } else {
                                i2 = sr0Var.f13592;
                                pr0Var.removeView(sr0Var);
                                sr0Var = null;
                            }
                            if (sr0Var == null) {
                                sr0Var = new sr0(view3);
                                sr0Var.f13588 = matrix9;
                                if (pr0Var2 == null) {
                                    ?? frameLayout = new FrameLayout(viewGroup.getContext());
                                    frameLayout.setClipChildren(false);
                                    frameLayout.f11796 = viewGroup;
                                    viewGroup.setTag(R.id.ghost_view_holder, frameLayout);
                                    viewGroup.getOverlay().add((View) frameLayout);
                                    frameLayout.f11797 = true;
                                    viewGroup2 = frameLayout;
                                } else {
                                    ViewGroup viewGroup4 = pr0Var2.f11796;
                                    if (pr0Var2.f11797) {
                                        viewGroup4.getOverlay().remove(pr0Var2);
                                        viewGroup4.getOverlay().add(pr0Var2);
                                        viewGroup2 = pr0Var2;
                                    } else {
                                        jk.m6318("This GhostViewHolder is detached!");
                                    }
                                }
                                z83.m10338(viewGroup2, viewGroup2.getLeft(), viewGroup2.getTop(), viewGroup.getWidth() + viewGroup2.getLeft(), viewGroup.getHeight() + viewGroup2.getTop());
                                z83.m10338(sr0Var, sr0Var.getLeft(), sr0Var.getTop(), viewGroup.getWidth() + sr0Var.getLeft(), viewGroup.getHeight() + sr0Var.getTop());
                                ArrayList arrayList3 = new ArrayList();
                                pr0.m8239(sr0Var.f13593, arrayList3);
                                ArrayList arrayList4 = new ArrayList();
                                int childCount = viewGroup2.getChildCount() - 1;
                                int i6 = 0;
                                while (i6 <= childCount) {
                                    int i7 = (i6 + childCount) / 2;
                                    pr0.m8239(((sr0) viewGroup2.getChildAt(i7)).f13593, arrayList4);
                                    if (arrayList3.isEmpty() || arrayList4.isEmpty()) {
                                        arrayList = arrayList3;
                                        objectAnimator2 = ofPropertyValuesHolder;
                                        arrayList2 = arrayList4;
                                        i3 = childCount;
                                    } else {
                                        objectAnimator2 = ofPropertyValuesHolder;
                                        i3 = childCount;
                                        if (arrayList3.get(0) != arrayList4.get(0)) {
                                            arrayList = arrayList3;
                                        } else {
                                            int min = Math.min(arrayList3.size(), arrayList4.size());
                                            int i8 = 1;
                                            while (true) {
                                                if (i8 < min) {
                                                    View view4 = (View) arrayList3.get(i8);
                                                    arrayList = arrayList3;
                                                    View view5 = (View) arrayList4.get(i8);
                                                    if (view4 != view5) {
                                                        ViewGroup viewGroup5 = (ViewGroup) view4.getParent();
                                                        int childCount2 = viewGroup5.getChildCount();
                                                        if (or0.m7745(view4) == or0.m7745(view5)) {
                                                            arrayList2 = arrayList4;
                                                            int i9 = 0;
                                                            while (i9 < childCount2) {
                                                                int i10 = childCount2;
                                                                View childAt = viewGroup5.getChildAt(n63.m7465(viewGroup5, i9));
                                                                if (childAt != view4) {
                                                                    if (childAt == view5) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    childCount2 = i10;
                                                                }
                                                            }
                                                        } else if (or0.m7745(view4) <= or0.m7745(view5)) {
                                                            arrayList2 = arrayList4;
                                                        }
                                                    } else {
                                                        i8++;
                                                        arrayList3 = arrayList;
                                                    }
                                                } else {
                                                    arrayList = arrayList3;
                                                    arrayList2 = arrayList4;
                                                }
                                                arrayList2.clear();
                                                arrayList3 = arrayList;
                                                ofPropertyValuesHolder = objectAnimator2;
                                                arrayList4 = arrayList2;
                                            }
                                            childCount = i7 - 1;
                                            arrayList2.clear();
                                            arrayList3 = arrayList;
                                            ofPropertyValuesHolder = objectAnimator2;
                                            arrayList4 = arrayList2;
                                        }
                                        arrayList2 = arrayList4;
                                    }
                                    i6 = i7 + 1;
                                    childCount = i3;
                                    arrayList2.clear();
                                    arrayList3 = arrayList;
                                    ofPropertyValuesHolder = objectAnimator2;
                                    arrayList4 = arrayList2;
                                }
                                objectAnimator = ofPropertyValuesHolder;
                                if (i6 < 0 || i6 >= viewGroup2.getChildCount()) {
                                    viewGroup2.addView(sr0Var);
                                } else {
                                    viewGroup2.addView(sr0Var, i6);
                                }
                                sr0Var.f13592 = i2;
                            } else {
                                objectAnimator = ofPropertyValuesHolder;
                                sr0Var.f13588 = matrix9;
                            }
                            sr0Var.f13592++;
                            sr0Var.mo7567((ViewGroup) hashMap.get("android:changeTransform:parent"), ft2Var.f5772);
                            Transition transition = this;
                            while (true) {
                                TransitionSet transitionSet = transition.mParent;
                                if (transitionSet == null) {
                                    break;
                                }
                                transition = transitionSet;
                            }
                            zo zoVar = new zo();
                            zoVar.f17426 = view3;
                            zoVar.f17428 = sr0Var;
                            transition.addListener(zoVar);
                            if (z2) {
                                View view6 = ft2Var.f5772;
                                if (view6 != ft2Var2.f5772) {
                                    z83.m10337(view6, 0.0f);
                                }
                                z83.m10337(view3, 1.0f);
                            }
                        } else {
                            jk.m6316("Ghosted views must be parented by a ViewGroup");
                        }
                    } else {
                        objectAnimator = ofPropertyValuesHolder;
                        if (!z2) {
                            viewGroup3.endViewTransition(ft2Var.f5772);
                        }
                    }
                    return objectAnimator;
                }
            }
        }
        return null;
    }

    @Override // androidx.transition.Transition
    public final String[] getTransitionProperties() {
        return f1620;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2570(ft2 ft2Var) {
        View view = ft2Var.f5772;
        HashMap hashMap = ft2Var.f5773;
        if (view.getVisibility() != 8) {
            hashMap.put("android:changeTransform:parent", view.getParent());
            hashMap.put("android:changeTransform:transforms", new cp(view));
            Matrix matrix = view.getMatrix();
            hashMap.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
            if (this.f1622) {
                Matrix matrix2 = new Matrix();
                z83.f17189.mo5102((ViewGroup) view.getParent(), matrix2);
                matrix2.preTranslate(-r1.getScrollX(), -r1.getScrollY());
                hashMap.put("android:changeTransform:parentMatrix", matrix2);
                hashMap.put("android:changeTransform:intermediateMatrix", view.getTag(R.id.transition_transform));
                hashMap.put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id.parent_matrix));
            }
        }
    }
}
