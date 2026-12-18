package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.turbr00t.idm.R;
import i.fl0;
import i.ft2;
import i.vo;
import i.z83;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ChangeClipBounds extends Transition {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final String[] f1611 = {"android:clipBounds:clip"};

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Rect f1612 = new Rect();

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m2567(ft2 ft2Var, boolean z) {
        View view = ft2Var.f5772;
        HashMap hashMap = ft2Var.f5773;
        if (view.getVisibility() != 8) {
            Rect rect = z ? (Rect) view.getTag(R.id.transition_clip) : null;
            if (rect == null) {
                rect = view.getClipBounds();
            }
            Rect rect2 = rect != f1612 ? rect : null;
            hashMap.put("android:clipBounds:clip", rect2);
            if (rect2 == null) {
                hashMap.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(ft2 ft2Var) {
        m2567(ft2Var, false);
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(ft2 ft2Var) {
        m2567(ft2Var, true);
    }

    @Override // androidx.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, ft2 ft2Var, ft2 ft2Var2) {
        if (ft2Var != null) {
            HashMap hashMap = ft2Var.f5773;
            if (ft2Var2 != null) {
                HashMap hashMap2 = ft2Var2.f5773;
                if (hashMap.containsKey("android:clipBounds:clip") && hashMap2.containsKey("android:clipBounds:clip")) {
                    Rect rect = (Rect) hashMap.get("android:clipBounds:clip");
                    Rect rect2 = (Rect) hashMap2.get("android:clipBounds:clip");
                    if (rect != null || rect2 != null) {
                        Rect rect3 = rect == null ? (Rect) hashMap.get("android:clipBounds:bounds") : rect;
                        Rect rect4 = rect2 == null ? (Rect) hashMap2.get("android:clipBounds:bounds") : rect2;
                        if (!rect3.equals(rect4)) {
                            ft2Var2.f5772.setClipBounds(rect);
                            Rect rect5 = new Rect();
                            fl0 fl0Var = new fl0(1);
                            fl0Var.f5662 = rect5;
                            ObjectAnimator ofObject = ObjectAnimator.ofObject(ft2Var2.f5772, z83.f17190, fl0Var, rect3, rect4);
                            vo voVar = new vo(ft2Var2.f5772, rect, rect2);
                            ofObject.addListener(voVar);
                            addListener(voVar);
                            return ofObject;
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.transition.Transition
    public final String[] getTransitionProperties() {
        return f1611;
    }

    @Override // androidx.transition.Transition
    public final boolean isSeekingSupported() {
        return true;
    }
}
