package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.widget.Constraints;
import i.dw;
import i.ew;
import i.gg;
import i.kt0;
import i.kv;
import i.m02;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f865;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public gg f866;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f867;

    public Barrier(Context context) {
        super(context);
        this.f871 = new int[32];
        this.f868 = false;
        this.f875 = null;
        this.f876 = new HashMap();
        this.f874 = context;
        mo2130(null);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f866.f6169;
    }

    public int getMargin() {
        return this.f866.f6170;
    }

    public int getType() {
        return this.f867;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f866.f6169 = z;
    }

    public void setDpMargin(int i2) {
        this.f866.f6170 = (int) ((i2 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i2) {
        this.f866.f6170 = i2;
    }

    public void setType(int i2) {
        this.f867 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0011, code lost:
    
        if (r0 == 6) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r0 == 6) goto L8;
     */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2190(dw dwVar, int i2, boolean z) {
        this.f865 = i2;
        int i3 = this.f867;
        if (z) {
            if (i3 != 5) {
            }
            i2 = 1;
        } else {
            if (i3 != 5) {
            }
            i2 = 0;
        }
        this.f865 = i2;
        if (dwVar instanceof gg) {
            ((gg) dwVar).f6171 = i2;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۘ */
    public final void mo2133(dw dwVar, boolean z) {
        m2190(dwVar, this.f867, z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۚ */
    public final void mo2130(AttributeSet attributeSet) {
        super.mo2130(attributeSet);
        this.f866 = new gg();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9301);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 26) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.f866.f6169 = obtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.f866.f6170 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f873 = this.f866;
        m2191();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۛ */
    public final void mo2134(d dVar, kt0 kt0Var, Constraints.LayoutParams layoutParams, SparseArray sparseArray) {
        super.mo2134(dVar, kt0Var, layoutParams, sparseArray);
        kv kvVar = dVar.f978;
        if (kt0Var instanceof gg) {
            gg ggVar = (gg) kt0Var;
            m2190(ggVar, kvVar.f8679, ((ew) kt0Var.f4672).f5239);
            ggVar.f6169 = kvVar.f8677;
            ggVar.f6170 = kvVar.f8680;
        }
    }
}
