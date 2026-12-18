package androidx.recyclerview.widget;

import acr.browser.lightning.view.Barcode;
import android.view.View;
import android.view.ViewGroup;
import i.fq;
import i.jk;
import i.vs1;
import i.w22;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public View f1465;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final w22 f1468;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f1466 = 0;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final fq f1467 = new fq(0);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f1469 = new ArrayList();

    public b(w22 w22Var) {
        this.f1468 = w22Var;
    }

    public final String toString() {
        return this.f1467.toString() + ", hidden list:" + this.f1469.size();
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m2473(int i2) {
        String str;
        w22 w22Var = this.f1468;
        int i3 = this.f1466;
        if (i3 == 1) {
            str = "Cannot call removeView(At) within removeView(At)";
        } else {
            if (i3 != 2) {
                try {
                    int m2476 = m2476(i2);
                    View childAt = w22Var.f15532.getChildAt(m2476);
                    if (childAt != null) {
                        this.f1466 = 1;
                        this.f1465 = childAt;
                        if (this.f1467.m5417(m2476)) {
                            m2474(childAt);
                        }
                        w22Var.m9769(m2476);
                    }
                    return;
                } finally {
                    this.f1466 = 0;
                    this.f1465 = null;
                }
            }
            str = "Cannot call removeView(At) within removeViewIfHidden";
        }
        jk.m6318(str);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m2474(View view) {
        y childViewHolderInt;
        if (!this.f1469.remove(view) || (childViewHolderInt = RecyclerView.getChildViewHolderInt(view)) == null) {
            return;
        }
        childViewHolderInt.onLeftHiddenState(this.f1468.f15532);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int m2475() {
        return this.f1468.f15532.getChildCount() - this.f1469.size();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m2476(int i2) {
        if (i2 >= 0) {
            int childCount = this.f1468.f15532.getChildCount();
            int i3 = i2;
            while (i3 < childCount) {
                fq fqVar = this.f1467;
                int m5425 = i2 - (i3 - fqVar.m5425(i3));
                if (m5425 == 0) {
                    while (fqVar.m5421(i3)) {
                        i3++;
                    }
                    return i3;
                }
                i3 += m5425;
            }
        }
        return -1;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final View m2477(int i2) {
        return this.f1468.f15532.getChildAt(m2476(i2));
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2478(View view) {
        this.f1469.add(view);
        y childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState(this.f1468.f15532);
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int m2479(View view) {
        int indexOfChild = this.f1468.f15532.indexOfChild(view);
        if (indexOfChild == -1) {
            return -1;
        }
        fq fqVar = this.f1467;
        if (fqVar.m5421(indexOfChild)) {
            return -1;
        }
        return indexOfChild - fqVar.m5425(indexOfChild);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final View m2480(int i2) {
        return this.f1468.f15532.getChildAt(i2);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int m2481() {
        return this.f1468.f15532.getChildCount();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2482(View view, int i2, ViewGroup.LayoutParams layoutParams, boolean z) {
        String m9736;
        RecyclerView recyclerView = this.f1468.f15532;
        int childCount = i2 < 0 ? recyclerView.getChildCount() : m2476(i2);
        this.f1467.m5422(childCount, z);
        if (z) {
            m2478(view);
        }
        y childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt == null) {
            if (RecyclerView.sDebugAssertionsEnabled) {
                StringBuilder sb = new StringBuilder("No ViewHolder found for child: ");
                sb.append(view);
                sb.append(", index: ");
                sb.append(childCount);
                m9736 = vs1.m9736(recyclerView, sb);
                jk.m6316(m9736);
            }
            recyclerView.attachViewToParent(view, childCount, layoutParams);
            return;
        }
        if (childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
            if (RecyclerView.sVerboseLoggingEnabled) {
                childViewHolderInt.toString();
            }
            childViewHolderInt.clearTmpDetachFlag();
            recyclerView.attachViewToParent(view, childCount, layoutParams);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Called attach on a child which is not detached: ");
        sb2.append(childViewHolderInt);
        m9736 = vs1.m9736(recyclerView, sb2);
        jk.m6316(m9736);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2483(View view, int i2, boolean z) {
        RecyclerView recyclerView = this.f1468.f15532;
        int childCount = i2 < 0 ? recyclerView.getChildCount() : m2476(i2);
        this.f1467.m5422(childCount, z);
        if (z) {
            m2478(view);
        }
        recyclerView.addView(view, childCount);
        recyclerView.dispatchChildAttached(view);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2484(int i2) {
        String m9736;
        int m2476 = m2476(i2);
        this.f1467.m5417(m2476);
        RecyclerView recyclerView = this.f1468.f15532;
        View childAt = recyclerView.getChildAt(m2476);
        if (childAt == null) {
            if (RecyclerView.sDebugAssertionsEnabled) {
                StringBuilder sb = new StringBuilder("No view at offset ");
                sb.append(m2476);
                m9736 = vs1.m9736(recyclerView, sb);
                jk.m6316(m9736);
                return;
            }
            recyclerView.detachViewFromParent(m2476);
        }
        y childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                sb2.append(childViewHolderInt);
                m9736 = vs1.m9736(recyclerView, sb2);
                jk.m6316(m9736);
                return;
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                childViewHolderInt.toString();
            }
            childViewHolderInt.addFlags(Barcode.QR_CODE);
        }
        recyclerView.detachViewFromParent(m2476);
    }
}
