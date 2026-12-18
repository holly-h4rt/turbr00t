package androidx.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import i.bd3;
import i.bt2;
import i.f30;
import i.ft2;
import i.gt2;
import i.rs2;
import i.us2;
import i.uv2;
import i.vs2;
import i.zs2;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TransitionSet extends Transition {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f1638;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ArrayList f1639;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f1640;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f1641;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f1642;

    public TransitionSet() {
        this.f1639 = new ArrayList();
        this.f1640 = true;
        this.f1641 = false;
        this.f1638 = 0;
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1639 = new ArrayList();
        this.f1640 = true;
        this.f1641 = false;
        this.f1638 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bd3.f3218);
        m2585(uv2.m9579(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Transition
    public final Transition addListener(us2 us2Var) {
        return (TransitionSet) super.addListener(us2Var);
    }

    @Override // androidx.transition.Transition
    public final Transition addTarget(int i2) {
        for (int i3 = 0; i3 < this.f1639.size(); i3++) {
            ((Transition) this.f1639.get(i3)).addTarget(i2);
        }
        return (TransitionSet) super.addTarget(i2);
    }

    @Override // androidx.transition.Transition
    public final Transition addTarget(View view) {
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            ((Transition) this.f1639.get(i2)).addTarget(view);
        }
        return (TransitionSet) super.addTarget(view);
    }

    @Override // androidx.transition.Transition
    public final Transition addTarget(Class cls) {
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            ((Transition) this.f1639.get(i2)).addTarget((Class<?>) cls);
        }
        return (TransitionSet) super.addTarget((Class<?>) cls);
    }

    @Override // androidx.transition.Transition
    public final Transition addTarget(String str) {
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            ((Transition) this.f1639.get(i2)).addTarget(str);
        }
        return (TransitionSet) super.addTarget(str);
    }

    @Override // androidx.transition.Transition
    public final void cancel() {
        super.cancel();
        int size = this.f1639.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.f1639.get(i2)).cancel();
        }
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(ft2 ft2Var) {
        if (isValidTarget(ft2Var.f5772)) {
            Iterator it = this.f1639.iterator();
            while (it.hasNext()) {
                Transition transition = (Transition) it.next();
                if (transition.isValidTarget(ft2Var.f5772)) {
                    transition.captureEndValues(ft2Var);
                    ft2Var.f5774.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    public final void capturePropagationValues(ft2 ft2Var) {
        super.capturePropagationValues(ft2Var);
        int size = this.f1639.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.f1639.get(i2)).capturePropagationValues(ft2Var);
        }
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(ft2 ft2Var) {
        if (isValidTarget(ft2Var.f5772)) {
            Iterator it = this.f1639.iterator();
            while (it.hasNext()) {
                Transition transition = (Transition) it.next();
                if (transition.isValidTarget(ft2Var.f5772)) {
                    transition.captureStartValues(ft2Var);
                    ft2Var.f5774.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: clone */
    public final Transition mo2582clone() {
        TransitionSet transitionSet = (TransitionSet) super.mo2582clone();
        transitionSet.f1639 = new ArrayList();
        int size = this.f1639.size();
        for (int i2 = 0; i2 < size; i2++) {
            Transition mo2582clone = ((Transition) this.f1639.get(i2)).mo2582clone();
            transitionSet.f1639.add(mo2582clone);
            mo2582clone.mParent = transitionSet;
        }
        return transitionSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.Transition
    public final void createAnimators(ViewGroup viewGroup, gt2 gt2Var, gt2 gt2Var2, ArrayList arrayList, ArrayList arrayList2) {
        long startDelay = getStartDelay();
        int size = this.f1639.size();
        int i2 = 0;
        while (i2 < size) {
            Transition transition = (Transition) this.f1639.get(i2);
            if (startDelay > 0 && (this.f1640 || i2 == 0)) {
                long startDelay2 = transition.getStartDelay();
                if (startDelay2 > 0) {
                    transition.setStartDelay(startDelay2 + startDelay);
                } else {
                    transition.setStartDelay(startDelay);
                }
            }
            ViewGroup viewGroup2 = viewGroup;
            gt2 gt2Var3 = gt2Var;
            gt2 gt2Var4 = gt2Var2;
            ArrayList arrayList3 = arrayList;
            ArrayList arrayList4 = arrayList2;
            transition.createAnimators(viewGroup2, gt2Var3, gt2Var4, arrayList3, arrayList4);
            i2++;
            viewGroup = viewGroup2;
            gt2Var = gt2Var3;
            gt2Var2 = gt2Var4;
            arrayList = arrayList3;
            arrayList2 = arrayList4;
        }
    }

    @Override // androidx.transition.Transition
    public final Transition excludeTarget(int i2, boolean z) {
        for (int i3 = 0; i3 < this.f1639.size(); i3++) {
            ((Transition) this.f1639.get(i3)).excludeTarget(i2, z);
        }
        return super.excludeTarget(i2, z);
    }

    @Override // androidx.transition.Transition
    public final Transition excludeTarget(View view, boolean z) {
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            ((Transition) this.f1639.get(i2)).excludeTarget(view, z);
        }
        return super.excludeTarget(view, z);
    }

    @Override // androidx.transition.Transition
    public final Transition excludeTarget(Class cls, boolean z) {
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            ((Transition) this.f1639.get(i2)).excludeTarget((Class<?>) cls, z);
        }
        return super.excludeTarget((Class<?>) cls, z);
    }

    @Override // androidx.transition.Transition
    public final Transition excludeTarget(String str, boolean z) {
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            ((Transition) this.f1639.get(i2)).excludeTarget(str, z);
        }
        return super.excludeTarget(str, z);
    }

    @Override // androidx.transition.Transition
    public final void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.f1639.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.f1639.get(i2)).forceToEnd(viewGroup);
        }
    }

    @Override // androidx.transition.Transition
    public final boolean hasAnimators() {
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            if (((Transition) this.f1639.get(i2)).hasAnimators()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.transition.Transition
    public final boolean isSeekingSupported() {
        int size = this.f1639.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((Transition) this.f1639.get(i2)).isSeekingSupported()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.transition.Transition
    public final void pause(View view) {
        super.pause(view);
        int size = this.f1639.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.f1639.get(i2)).pause(view);
        }
    }

    @Override // androidx.transition.Transition
    public final void prepareAnimatorsForSeeking() {
        this.mTotalDuration = 0L;
        b bVar = new b(this);
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            Transition transition = (Transition) this.f1639.get(i2);
            transition.addListener(bVar);
            transition.prepareAnimatorsForSeeking();
            long totalDurationMillis = transition.getTotalDurationMillis();
            boolean z = this.f1640;
            long j = this.mTotalDuration;
            if (z) {
                this.mTotalDuration = Math.max(j, totalDurationMillis);
            } else {
                transition.mSeekOffsetInParent = j;
                this.mTotalDuration = j + totalDurationMillis;
            }
        }
    }

    @Override // androidx.transition.Transition
    public final Transition removeListener(us2 us2Var) {
        return (TransitionSet) super.removeListener(us2Var);
    }

    @Override // androidx.transition.Transition
    public final Transition removeTarget(int i2) {
        for (int i3 = 0; i3 < this.f1639.size(); i3++) {
            ((Transition) this.f1639.get(i3)).removeTarget(i2);
        }
        return (TransitionSet) super.removeTarget(i2);
    }

    @Override // androidx.transition.Transition
    public final Transition removeTarget(View view) {
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            ((Transition) this.f1639.get(i2)).removeTarget(view);
        }
        return (TransitionSet) super.removeTarget(view);
    }

    @Override // androidx.transition.Transition
    public final Transition removeTarget(Class cls) {
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            ((Transition) this.f1639.get(i2)).removeTarget((Class<?>) cls);
        }
        return (TransitionSet) super.removeTarget((Class<?>) cls);
    }

    @Override // androidx.transition.Transition
    public final Transition removeTarget(String str) {
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            ((Transition) this.f1639.get(i2)).removeTarget(str);
        }
        return (TransitionSet) super.removeTarget(str);
    }

    @Override // androidx.transition.Transition
    public final void resume(View view) {
        super.resume(view);
        int size = this.f1639.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.f1639.get(i2)).resume(view);
        }
    }

    @Override // androidx.transition.Transition
    public final void runAnimators() {
        ArrayList arrayList;
        if (this.f1639.isEmpty()) {
            start();
            end();
            return;
        }
        bt2 bt2Var = new bt2();
        bt2Var.f3422 = this;
        Iterator it = this.f1639.iterator();
        while (it.hasNext()) {
            ((Transition) it.next()).addListener(bt2Var);
        }
        this.f1642 = this.f1639.size();
        if (this.f1640) {
            Iterator it2 = this.f1639.iterator();
            while (it2.hasNext()) {
                ((Transition) it2.next()).runAnimators();
            }
            return;
        }
        int i2 = 1;
        while (true) {
            int size = this.f1639.size();
            arrayList = this.f1639;
            if (i2 >= size) {
                break;
            }
            ((Transition) arrayList.get(i2 - 1)).addListener(new bt2((Transition) this.f1639.get(i2)));
            i2++;
        }
        Transition transition = (Transition) arrayList.get(0);
        if (transition != null) {
            transition.runAnimators();
        }
    }

    @Override // androidx.transition.Transition
    public final void setCanRemoveViews(boolean z) {
        super.setCanRemoveViews(z);
        int size = this.f1639.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.f1639.get(i2)).setCanRemoveViews(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [int, boolean] */
    @Override // androidx.transition.Transition
    public final void setCurrentPlayTimeMillis(long j, long j2) {
        long j3;
        long totalDurationMillis = getTotalDurationMillis();
        long j4 = 0;
        if (this.mParent != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > totalDurationMillis && j2 > totalDurationMillis) {
                return;
            }
        }
        int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        ?? r10 = i2 >>> 31;
        if ((j >= 0 && j2 < 0) || (j <= totalDurationMillis && j2 > totalDurationMillis)) {
            this.mEnded = false;
            notifyListeners(vs2.f15427, r10);
        }
        if (!this.f1640) {
            int i3 = 1;
            while (true) {
                int size = this.f1639.size();
                ArrayList arrayList = this.f1639;
                if (i3 >= size) {
                    j3 = j4;
                    i3 = arrayList.size();
                    break;
                } else {
                    j3 = j4;
                    if (((Transition) arrayList.get(i3)).mSeekOffsetInParent > j2) {
                        break;
                    }
                    i3++;
                    j4 = j3;
                }
            }
            int i4 = i3 - 1;
            if (i2 < 0) {
                while (i4 >= 0) {
                    Transition transition = (Transition) this.f1639.get(i4);
                    long j5 = transition.mSeekOffsetInParent;
                    long j6 = j - j5;
                    transition.setCurrentPlayTimeMillis(j6, j2 - j5);
                    if (j6 >= j3) {
                        break;
                    } else {
                        i4--;
                    }
                }
            } else {
                while (i4 < this.f1639.size()) {
                    Transition transition2 = (Transition) this.f1639.get(i4);
                    long j7 = transition2.mSeekOffsetInParent;
                    long j8 = j - j7;
                    if (j8 < j3) {
                        break;
                    }
                    transition2.setCurrentPlayTimeMillis(j8, j2 - j7);
                    i4++;
                }
            }
        } else {
            for (int i5 = 0; i5 < this.f1639.size(); i5++) {
                ((Transition) this.f1639.get(i5)).setCurrentPlayTimeMillis(j, j2);
            }
            j3 = 0;
        }
        if (this.mParent != null) {
            if ((j <= totalDurationMillis || j2 > totalDurationMillis) && (j >= 0 || j2 < j3)) {
                return;
            }
            if (j > totalDurationMillis) {
                this.mEnded = true;
            }
            notifyListeners(vs2.f15425, r10);
        }
    }

    @Override // androidx.transition.Transition
    public final /* bridge */ /* synthetic */ Transition setDuration(long j) {
        m2587(j);
        return this;
    }

    @Override // androidx.transition.Transition
    public final void setEpicenterCallback(rs2 rs2Var) {
        super.setEpicenterCallback(rs2Var);
        this.f1638 |= 8;
        int size = this.f1639.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.f1639.get(i2)).setEpicenterCallback(rs2Var);
        }
    }

    @Override // androidx.transition.Transition
    public final void setPathMotion(PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.f1638 |= 4;
        if (this.f1639 != null) {
            for (int i2 = 0; i2 < this.f1639.size(); i2++) {
                ((Transition) this.f1639.get(i2)).setPathMotion(pathMotion);
            }
        }
    }

    @Override // androidx.transition.Transition
    public final void setPropagation(zs2 zs2Var) {
        super.setPropagation(zs2Var);
        this.f1638 |= 2;
        int size = this.f1639.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.f1639.get(i2)).setPropagation(zs2Var);
        }
    }

    @Override // androidx.transition.Transition
    public final Transition setStartDelay(long j) {
        return (TransitionSet) super.setStartDelay(j);
    }

    @Override // androidx.transition.Transition
    public final String toString(String str) {
        String transition = super.toString(str);
        for (int i2 = 0; i2 < this.f1639.size(); i2++) {
            StringBuilder m5294 = f30.m5294(transition, "\n");
            m5294.append(((Transition) this.f1639.get(i2)).toString(str + "  "));
            transition = m5294.toString();
        }
        return transition;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2583(Transition transition) {
        this.f1639.add(transition);
        transition.mParent = this;
        long j = this.mDuration;
        if (j >= 0) {
            transition.setDuration(j);
        }
        if ((this.f1638 & 1) != 0) {
            transition.setInterpolator(getInterpolator());
        }
        if ((this.f1638 & 2) != 0) {
            transition.setPropagation(getPropagation());
        }
        if ((this.f1638 & 4) != 0) {
            transition.setPathMotion(getPathMotion());
        }
        if ((this.f1638 & 8) != 0) {
            transition.setEpicenterCallback(getEpicenterCallback());
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: ۦۖۤ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final TransitionSet setInterpolator(TimeInterpolator timeInterpolator) {
        this.f1638 |= 1;
        ArrayList arrayList = this.f1639;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((Transition) this.f1639.get(i2)).setInterpolator(timeInterpolator);
            }
        }
        return (TransitionSet) super.setInterpolator(timeInterpolator);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m2585(int i2) {
        if (i2 == 0) {
            this.f1640 = true;
        } else {
            if (i2 != 1) {
                throw new AndroidRuntimeException(f30.m5276(i2, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f1640 = false;
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2586(Transition transition) {
        this.f1639.remove(transition);
        transition.mParent = null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2587(long j) {
        ArrayList arrayList;
        super.setDuration(j);
        if (this.mDuration < 0 || (arrayList = this.f1639) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Transition) this.f1639.get(i2)).setDuration(j);
        }
    }
}
