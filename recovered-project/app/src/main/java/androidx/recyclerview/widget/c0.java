package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import i.vs1;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f1474;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ StaggeredGridLayoutManager f1475;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f1478 = new ArrayList();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f1477 = Integer.MIN_VALUE;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f1479 = Integer.MIN_VALUE;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f1476 = 0;

    public c0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i2) {
        this.f1475 = staggeredGridLayoutManager;
        this.f1474 = i2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int m2487(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f1475;
        int mo2504 = staggeredGridLayoutManager.f1427.mo2504();
        int mo2513 = staggeredGridLayoutManager.f1427.mo2513();
        int i4 = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View view = (View) this.f1478.get(i2);
            int mo2508 = staggeredGridLayoutManager.f1427.mo2508(view);
            int mo2515 = staggeredGridLayoutManager.f1427.mo2515(view);
            boolean z = mo2508 <= mo2513;
            boolean z2 = mo2515 >= mo2504;
            if (z && z2 && (mo2508 < mo2504 || mo2515 > mo2513)) {
                return staggeredGridLayoutManager.getPosition(view);
            }
            i2 += i4;
        }
        return -1;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m2488(int i2) {
        int i3 = this.f1479;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (this.f1478.size() == 0) {
            return i2;
        }
        m2493();
        return this.f1479;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m2489() {
        int size;
        int i2;
        boolean z = this.f1475.f1440;
        ArrayList arrayList = this.f1478;
        if (z) {
            i2 = arrayList.size();
            size = 0;
        } else {
            size = arrayList.size() - 1;
            i2 = -1;
        }
        return m2487(size, i2);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final View m2490(int i2, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f1475;
        ArrayList arrayList = this.f1478;
        View view = null;
        if (i3 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f1440 && staggeredGridLayoutManager.getPosition(view2) >= i2) || ((!staggeredGridLayoutManager.f1440 && staggeredGridLayoutManager.getPosition(view2) <= i2) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                View view3 = (View) arrayList.get(i4);
                if ((staggeredGridLayoutManager.f1440 && staggeredGridLayoutManager.getPosition(view3) <= i2) || ((!staggeredGridLayoutManager.f1440 && staggeredGridLayoutManager.getPosition(view3) >= i2) || !view3.hasFocusable())) {
                    break;
                }
                i4++;
                view = view3;
            }
        }
        return view;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int m2491(int i2) {
        int i3 = this.f1477;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        ArrayList arrayList = this.f1478;
        if (arrayList.size() == 0) {
            return i2;
        }
        View view = (View) arrayList.get(0);
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
        this.f1477 = this.f1475.f1427.mo2508(view);
        layoutParams.getClass();
        return this.f1477;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2492() {
        this.f1478.clear();
        this.f1477 = Integer.MIN_VALUE;
        this.f1479 = Integer.MIN_VALUE;
        this.f1476 = 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2493() {
        View view = (View) vs1.m9742(1, this.f1478);
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
        this.f1479 = this.f1475.f1427.mo2515(view);
        layoutParams.getClass();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m2494() {
        int size;
        int i2;
        boolean z = this.f1475.f1440;
        ArrayList arrayList = this.f1478;
        if (z) {
            int size2 = arrayList.size();
            size = -1;
            i2 = size2 - 1;
        } else {
            size = arrayList.size();
            i2 = 0;
        }
        return m2487(i2, size);
    }
}
