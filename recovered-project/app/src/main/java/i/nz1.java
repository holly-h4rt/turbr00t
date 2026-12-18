package i;

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nz1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f10462;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f10463;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public j21 f10464;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final dl2 f10465;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f10466 = new ArrayList();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public j21 f10467;

    public nz1(dl2 dl2Var, ArrayList arrayList) {
        j21 j21Var = j21.f7521;
        this.f10467 = j21Var;
        this.f10464 = j21Var;
        m7620(arrayList, false);
        m7620(arrayList, true);
        ArrayList arrayList2 = dl2Var.f4520;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            j21 j21Var2 = dl2Var.f4522;
            j21 j21Var3 = dl2Var.f4519;
            this.f10467 = j21Var2;
            this.f10464 = j21Var3;
            m7621();
            m7619(dl2Var.f4518);
        }
        this.f10465 = dl2Var;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7619(int i2) {
        ArrayList arrayList = this.f10466;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gs0 gs0Var = (gs0) ((mz1) arrayList.get(size));
            if (!gs0Var.f6297) {
                gs0Var.m5696(i2);
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7620(List list, boolean z) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            mz1 mz1Var = (mz1) list.get(i2);
            mz1Var.getClass();
            if (!z) {
                nz1 nz1Var = mz1Var.f9940;
                if (nz1Var != null) {
                    throw new IllegalStateException(mz1Var + " is already controlled by " + nz1Var);
                }
                mz1Var.f9940 = this;
                this.f10466.add(mz1Var);
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7621() {
        ArrayList arrayList = this.f10466;
        int size = arrayList.size() - 1;
        j21 j21Var = j21.f7521;
        while (true) {
            int i2 = j21Var.f7522;
            int i3 = j21Var.f7525;
            int i4 = j21Var.f7523;
            int i5 = j21Var.f7524;
            if (size < 0) {
                return;
            }
            mz1 mz1Var = (mz1) arrayList.get(size);
            j21 j21Var2 = this.f10467;
            j21 j21Var3 = this.f10464;
            mz1Var.f9941 = j21Var2;
            lz1 lz1Var = mz1Var.f9942;
            mz1Var.f9943 = j21Var3;
            if (!lz1Var.f9207.equals(j21Var)) {
                lz1Var.f9207 = j21Var;
                fd1 fd1Var = lz1Var.f9206;
                if (fd1Var != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fd1Var.f5530;
                    layoutParams.leftMargin = i5;
                    layoutParams.topMargin = i4;
                    layoutParams.rightMargin = i3;
                    layoutParams.bottomMargin = i2;
                    ((View) fd1Var.f5531).setLayoutParams(layoutParams);
                }
            }
            int i6 = mz1Var.f9941.f7522;
            int i7 = (int) (((gs0) mz1Var).f6296 * mz1Var.f9943.f7522);
            if (lz1Var.f9208 != i7) {
                lz1Var.f9208 = i7;
                fd1 fd1Var2 = lz1Var.f9206;
                if (fd1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fd1Var2.f5530;
                    layoutParams2.height = i7;
                    ((View) fd1Var2.f5531).setLayoutParams(layoutParams2);
                }
            }
            boolean z = i6 > 0;
            if (lz1Var.f9209 != z) {
                lz1Var.f9209 = z;
                fd1 fd1Var3 = lz1Var.f9206;
                if (fd1Var3 != null) {
                    ((View) fd1Var3.f5531).setVisibility(z ? 0 : 4);
                }
            }
            float f = 0.0f;
            mz1Var.m7456(i6 > 0 ? 1.0f : 0.0f);
            if (i6 > 0) {
                f = 1.0f;
            }
            mz1Var.m7455(f);
            j21Var = j21.m6189(Math.max(i5, 0), Math.max(i4, 0), Math.max(i3, 0), Math.max(i2, 0));
            size--;
        }
    }
}
