package i;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class tp0 {
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m9372(View view, List list) {
        int i2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (list.get(i3) == view) {
                return;
            }
        }
        u53 u53Var = i63.f7043;
        if (z53.m10322(view) != null) {
            list.add(view);
        }
        for (int i4 = size; i4 < list.size(); i4++) {
            View view2 = (View) list.get(i4);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    while (true) {
                        if (i2 < size) {
                            i2 = list.get(i2) != childAt ? i2 + 1 : 0;
                        } else if (z53.m10322(childAt) != null) {
                            list.add(childAt);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m9373(View view, Rect rect) {
        u53 u53Var = i63.f7043;
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            view.getRootView().getLocationOnScreen(new int[2]);
            rectF.offset(r1[0], r1[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static boolean m9374(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: ۥۡ۬ۗ */
    public abstract void mo8867(Object obj, ArrayList arrayList, ArrayList arrayList2);

    /* renamed from: ۦۖۖ */
    public abstract Object mo8868(Object obj);

    /* renamed from: ۦۖۘ */
    public abstract void mo8869(View view, Object obj);

    /* renamed from: ۦۖۙ */
    public abstract void mo8870(Object obj, Rect rect);

    /* renamed from: ۦۖۚ */
    public abstract void mo8871(Object obj, View view, ArrayList arrayList);

    /* renamed from: ۦۖۛ */
    public abstract void mo8872(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2);

    /* renamed from: ۦۖۜ */
    public abstract void mo8873(Object obj, View view, ArrayList arrayList);

    /* renamed from: ۦۖ۟ */
    public abstract void mo8874(Object obj, sn snVar, z4 z4Var);

    /* renamed from: ۦۖ۠ */
    public abstract boolean mo8875(Object obj);

    /* renamed from: ۦۖۡ */
    public abstract Object mo8876(Object obj);

    /* renamed from: ۦۖۤ */
    public abstract Object mo8877(Object obj, Object obj2, Object obj3);

    /* renamed from: ۦۖۥ */
    public abstract Object mo8878(Object obj, Object obj2);

    /* renamed from: ۦۖۨ */
    public abstract void mo8879(Object obj, ArrayList arrayList);

    /* renamed from: ۦۖ۫ */
    public abstract void mo8880(View view, Object obj);

    /* renamed from: ۦۖ۬ */
    public abstract void mo8881(ViewGroup viewGroup, Object obj);
}
