package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ArrayList f1463;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int[] f1464;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2469(int i2, int i3) {
        int[] iArr = this.f1464;
        if (iArr == null || i2 >= iArr.length) {
            return;
        }
        int i4 = i2 + i3;
        m2470(i4);
        int[] iArr2 = this.f1464;
        System.arraycopy(iArr2, i4, iArr2, i2, (iArr2.length - i2) - i3);
        int[] iArr3 = this.f1464;
        int length = iArr3.length;
        Arrays.fill(iArr3, length - i3, length, -1);
        ArrayList arrayList = this.f1463;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.f1463.get(size);
                int i5 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1443;
                if (i5 >= i2) {
                    if (i5 < i4) {
                        this.f1463.remove(size);
                    } else {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1443 = i5 - i3;
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2470(int i2) {
        int[] iArr = this.f1464;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i2, 10) + 1];
            this.f1464 = iArr2;
            Arrays.fill(iArr2, -1);
            return;
        }
        int length = iArr.length;
        if (i2 >= length) {
            int i3 = length;
            while (i3 <= i2) {
                i3 <<= 1;
            }
            int[] iArr3 = new int[i3];
            this.f1464 = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            int[] iArr4 = this.f1464;
            Arrays.fill(iArr4, length, iArr4.length, -1);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2471() {
        int[] iArr = this.f1464;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f1463 = null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2472(int i2, int i3) {
        int[] iArr = this.f1464;
        if (iArr == null || i2 >= iArr.length) {
            return;
        }
        int i4 = i2 + i3;
        m2470(i4);
        int[] iArr2 = this.f1464;
        System.arraycopy(iArr2, i2, iArr2, i4, (iArr2.length - i2) - i3);
        Arrays.fill(this.f1464, i2, i4, -1);
        ArrayList arrayList = this.f1463;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.f1463.get(size);
                int i5 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1443;
                if (i5 >= i2) {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1443 = i5 + i3;
                }
            }
        }
    }
}
