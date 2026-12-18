package i;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z10 extends ff2 {

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static TimeInterpolator f17072;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public ArrayList f17073;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public ArrayList f17074;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public ArrayList f17075;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public ArrayList f17076;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public ArrayList f17077;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public ArrayList f17078;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public ArrayList f17079;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public ArrayList f17080;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ArrayList f17081;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ArrayList f17082;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public ArrayList f17083;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m10282(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((androidx.recyclerview.widget.y) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // i.ff2
    public final boolean animateAdd(androidx.recyclerview.widget.y yVar) {
        resetAnimation(yVar);
        yVar.itemView.setAlpha(0.0f);
        this.f17081.add(yVar);
        return true;
    }

    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object, i.x10] */
    @Override // i.ff2
    public final boolean animateChange(androidx.recyclerview.widget.y yVar, androidx.recyclerview.widget.y yVar2, int i2, int i3, int i4, int i5) {
        if (yVar == yVar2) {
            return animateMove(yVar, i2, i3, i4, i5);
        }
        float translationX = yVar.itemView.getTranslationX();
        float translationY = yVar.itemView.getTranslationY();
        float alpha = yVar.itemView.getAlpha();
        resetAnimation(yVar);
        int i6 = (int) ((i4 - i2) - translationX);
        yVar.itemView.setTranslationX(translationX);
        yVar.itemView.setTranslationY(translationY);
        yVar.itemView.setAlpha(alpha);
        resetAnimation(yVar2);
        yVar2.itemView.setTranslationX(-i6);
        yVar2.itemView.setTranslationY(-((int) ((i5 - i3) - translationY)));
        yVar2.itemView.setAlpha(0.0f);
        ArrayList arrayList = this.f17076;
        ?? obj = new Object();
        obj.f16018 = yVar;
        obj.f16017 = yVar2;
        obj.f16019 = i2;
        obj.f16016 = i3;
        obj.f16014 = i4;
        obj.f16015 = i5;
        arrayList.add(obj);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.y10] */
    @Override // i.ff2
    public final boolean animateMove(androidx.recyclerview.widget.y yVar, int i2, int i3, int i4, int i5) {
        View view = yVar.itemView;
        int translationX = i2 + ((int) view.getTranslationX());
        int translationY = i3 + ((int) yVar.itemView.getTranslationY());
        resetAnimation(yVar);
        int i6 = i5 - translationY;
        if (i4 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i6 == 0) {
            dispatchMoveFinished(yVar);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.f17083;
        ?? obj = new Object();
        obj.f16503 = yVar;
        obj.f16502 = translationX;
        obj.f16504 = translationY;
        obj.f16501 = i4;
        obj.f16500 = i5;
        arrayList.add(obj);
        return true;
    }

    @Override // i.ff2
    public final boolean animateRemove(androidx.recyclerview.widget.y yVar) {
        resetAnimation(yVar);
        this.f17082.add(yVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public final boolean canReuseUpdatedViewHolder(androidx.recyclerview.widget.y yVar, List list) {
        return !list.isEmpty() || super.canReuseUpdatedViewHolder(yVar, list);
    }

    public final void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    @Override // androidx.recyclerview.widget.n
    public final void endAnimation(androidx.recyclerview.widget.y yVar) {
        ArrayList arrayList = this.f17074;
        ArrayList arrayList2 = this.f17075;
        ArrayList arrayList3 = this.f17079;
        View view = yVar.itemView;
        view.animate().cancel();
        ArrayList arrayList4 = this.f17083;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((y10) arrayList4.get(size)).f16503 == yVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(yVar);
                arrayList4.remove(size);
            }
        }
        m10283(this.f17076, yVar);
        if (this.f17082.remove(yVar)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(yVar);
        }
        if (this.f17081.remove(yVar)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(yVar);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            m10283(arrayList5, yVar);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            int size4 = arrayList6.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((y10) arrayList6.get(size4)).f16503 == yVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(yVar);
                    arrayList6.remove(size4);
                    if (arrayList6.isEmpty()) {
                        arrayList2.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(yVar)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(yVar);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.f17078.remove(yVar);
        this.f17080.remove(yVar);
        this.f17073.remove(yVar);
        this.f17077.remove(yVar);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.n
    public final void endAnimations() {
        ArrayList arrayList = this.f17076;
        ArrayList arrayList2 = this.f17079;
        ArrayList arrayList3 = this.f17074;
        ArrayList arrayList4 = this.f17075;
        ArrayList arrayList5 = this.f17081;
        ArrayList arrayList6 = this.f17082;
        ArrayList arrayList7 = this.f17083;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            y10 y10Var = (y10) arrayList7.get(size);
            View view = y10Var.f16503.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(y10Var.f16503);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished((androidx.recyclerview.widget.y) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            androidx.recyclerview.widget.y yVar = (androidx.recyclerview.widget.y) arrayList5.get(size3);
            yVar.itemView.setAlpha(1.0f);
            dispatchAddFinished(yVar);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            x10 x10Var = (x10) arrayList.get(size4);
            androidx.recyclerview.widget.y yVar2 = x10Var.f16018;
            if (yVar2 != null) {
                m10284(x10Var, yVar2);
            }
            androidx.recyclerview.widget.y yVar3 = x10Var.f16017;
            if (yVar3 != null) {
                m10284(x10Var, yVar3);
            }
        }
        arrayList.clear();
        if (isRunning()) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList4.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    y10 y10Var2 = (y10) arrayList8.get(size6);
                    View view2 = y10Var2.f16503.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(y10Var2.f16503);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList4.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    androidx.recyclerview.widget.y yVar4 = (androidx.recyclerview.widget.y) arrayList9.get(size8);
                    yVar4.itemView.setAlpha(1.0f);
                    dispatchAddFinished(yVar4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList3.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList2.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    x10 x10Var2 = (x10) arrayList10.get(size10);
                    androidx.recyclerview.widget.y yVar5 = x10Var2.f16018;
                    if (yVar5 != null) {
                        m10284(x10Var2, yVar5);
                    }
                    androidx.recyclerview.widget.y yVar6 = x10Var2.f16017;
                    if (yVar6 != null) {
                        m10284(x10Var2, yVar6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList2.remove(arrayList10);
                    }
                }
            }
            m10282(this.f17078);
            m10282(this.f17077);
            m10282(this.f17080);
            m10282(this.f17073);
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.n
    public final boolean isRunning() {
        return (this.f17081.isEmpty() && this.f17076.isEmpty() && this.f17083.isEmpty() && this.f17082.isEmpty() && this.f17077.isEmpty() && this.f17078.isEmpty() && this.f17080.isEmpty() && this.f17073.isEmpty() && this.f17075.isEmpty() && this.f17074.isEmpty() && this.f17079.isEmpty()) ? false : true;
    }

    public final void resetAnimation(androidx.recyclerview.widget.y yVar) {
        if (f17072 == null) {
            f17072 = new ValueAnimator().getInterpolator();
        }
        yVar.itemView.animate().setInterpolator(f17072);
        endAnimation(yVar);
    }

    @Override // androidx.recyclerview.widget.n
    public final void runPendingAnimations() {
        ArrayList arrayList = this.f17082;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.f17083;
        boolean isEmpty2 = arrayList2.isEmpty();
        ArrayList arrayList3 = this.f17076;
        boolean isEmpty3 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.f17081;
        boolean isEmpty4 = arrayList4.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.y yVar = (androidx.recyclerview.widget.y) it.next();
            View view = yVar.itemView;
            ViewPropertyAnimator animate = view.animate();
            this.f17078.add(yVar);
            animate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new u10(this, yVar, animate, view)).start();
        }
        arrayList.clear();
        int i2 = 0;
        if (!isEmpty2) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(arrayList2);
            this.f17075.add(arrayList5);
            arrayList2.clear();
            t10 t10Var = new t10(this, arrayList5, i2);
            if (isEmpty) {
                t10Var.run();
            } else {
                View view2 = ((y10) arrayList5.get(0)).f16503.itemView;
                long removeDuration = getRemoveDuration();
                u53 u53Var = i63.f7043;
                view2.postOnAnimationDelayed(t10Var, removeDuration);
            }
        }
        if (!isEmpty3) {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.addAll(arrayList3);
            this.f17079.add(arrayList6);
            arrayList3.clear();
            t10 t10Var2 = new t10(this, arrayList6, 1);
            if (isEmpty) {
                t10Var2.run();
            } else {
                View view3 = ((x10) arrayList6.get(0)).f16018.itemView;
                long removeDuration2 = getRemoveDuration();
                u53 u53Var2 = i63.f7043;
                view3.postOnAnimationDelayed(t10Var2, removeDuration2);
            }
        }
        if (isEmpty4) {
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        arrayList7.addAll(arrayList4);
        this.f17074.add(arrayList7);
        arrayList4.clear();
        t10 t10Var3 = new t10(this, arrayList7, 2);
        if (isEmpty && isEmpty2 && isEmpty3) {
            t10Var3.run();
            return;
        }
        long max = Math.max(!isEmpty2 ? getMoveDuration() : 0L, isEmpty3 ? 0L : getChangeDuration()) + (!isEmpty ? getRemoveDuration() : 0L);
        View view4 = ((androidx.recyclerview.widget.y) arrayList7.get(0)).itemView;
        u53 u53Var3 = i63.f7043;
        view4.postOnAnimationDelayed(t10Var3, max);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10283(ArrayList arrayList, androidx.recyclerview.widget.y yVar) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            x10 x10Var = (x10) arrayList.get(size);
            if (m10284(x10Var, yVar) && x10Var.f16018 == null && x10Var.f16017 == null) {
                arrayList.remove(x10Var);
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m10284(x10 x10Var, androidx.recyclerview.widget.y yVar) {
        boolean z = false;
        if (x10Var.f16017 == yVar) {
            x10Var.f16017 = null;
        } else {
            if (x10Var.f16018 != yVar) {
                return false;
            }
            x10Var.f16018 = null;
            z = true;
        }
        yVar.itemView.setAlpha(1.0f);
        yVar.itemView.setTranslationX(0.0f);
        yVar.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(yVar, z);
        return true;
    }
}
