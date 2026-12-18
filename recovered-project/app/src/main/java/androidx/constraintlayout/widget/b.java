package androidx.constraintlayout.widget;

import acr.browser.lightning.view.Barcode;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import i.bd3;
import i.cw;
import i.dv;
import i.dw;
import i.ew;
import i.i93;
import i.rg;
import i.sg;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b implements sg {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f970;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f971;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f972;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f973;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ ConstraintLayout f974;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f975;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ConstraintLayout f976;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f977;

    public b(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f974 = constraintLayout;
        this.f976 = constraintLayout2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m2205(int i2, int i3, int i4) {
        if (i2 != i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            int size = View.MeasureSpec.getSize(i3);
            if (mode2 != 1073741824 || ((mode != Integer.MIN_VALUE && mode != 0) || i4 != size)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d0  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2206(dw dwVar, rg rgVar) {
        int makeMeasureSpec;
        int i2;
        int ordinal;
        int makeMeasureSpec2;
        ew ewVar;
        int max;
        int max2;
        int i3;
        ConstraintLayout constraintLayout;
        boolean z;
        int baseline;
        int i4;
        if (dwVar == null) {
            return;
        }
        dv dvVar = dwVar.f4650;
        dv dvVar2 = dwVar.f4651;
        if (dwVar.f4695 == 8 && !dwVar.f4653) {
            rgVar.f12909 = 0;
            rgVar.f12910 = 0;
            rgVar.f12914 = 0;
            return;
        }
        if (dwVar.f4672 == null) {
            return;
        }
        ConstraintLayout constraintLayout2 = this.f974;
        ConstraintLayout.access$000(constraintLayout2);
        cw cwVar = rgVar.f12917;
        cw cwVar2 = rgVar.f12916;
        int i5 = rgVar.f12918;
        int i6 = rgVar.f12911;
        int i7 = this.f975 + this.f977;
        int i8 = this.f972;
        View view = dwVar.f4697;
        int ordinal2 = cwVar.ordinal();
        if (ordinal2 == 0) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        } else if (ordinal2 == 1) {
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f971, i8, -2);
        } else {
            if (ordinal2 != 2) {
                if (ordinal2 != 3) {
                    i2 = 0;
                } else {
                    int i9 = this.f971;
                    int i10 = dvVar2 != null ? dvVar2.f4624 : 0;
                    if (dvVar != null) {
                        i10 += dvVar.f4624;
                    }
                    i2 = ViewGroup.getChildMeasureSpec(i9, i8 + i10, -1);
                }
                ordinal = cwVar2.ordinal();
                if (ordinal != 0) {
                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                } else if (ordinal == 1) {
                    makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f973, i7, -2);
                } else if (ordinal == 2) {
                    makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f973, i7, -2);
                    boolean z2 = dwVar.f4633 == 1;
                    int i11 = rgVar.f12913;
                    if (i11 == 1 || i11 == 2) {
                        boolean z3 = view.getMeasuredWidth() == dwVar.m4940();
                        if (rgVar.f12913 == 2 || !z2 || ((z2 && z3) || (view instanceof Placeholder) || dwVar.mo4968())) {
                            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(dwVar.m4945(), 1073741824);
                        }
                    }
                } else if (ordinal != 3) {
                    makeMeasureSpec2 = 0;
                } else {
                    int i12 = this.f973;
                    int i13 = dvVar2 != null ? dwVar.f4652.f4624 : 0;
                    if (dvVar != null) {
                        i13 += dwVar.f4685.f4624;
                    }
                    makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, i7 + i13, -1);
                }
                ewVar = (ew) dwVar.f4672;
                if (ewVar != null) {
                    i4 = constraintLayout2.mOptimizationLevel;
                    if (bd3.m3769(i4, Barcode.QR_CODE) && view.getMeasuredWidth() == dwVar.m4940() && view.getMeasuredWidth() < ewVar.m4940() && view.getMeasuredHeight() == dwVar.m4945() && view.getMeasuredHeight() < ewVar.m4945() && view.getBaseline() == dwVar.f4668 && !dwVar.m4967() && m2205(dwVar.f4657, i2, dwVar.m4940()) && m2205(dwVar.f4658, makeMeasureSpec2, dwVar.m4945())) {
                        rgVar.f12909 = dwVar.m4940();
                        rgVar.f12910 = dwVar.m4945();
                        rgVar.f12914 = dwVar.f4668;
                        return;
                    }
                }
                cw cwVar3 = cw.f3901;
                boolean z4 = cwVar != cwVar3;
                boolean z5 = cwVar2 != cwVar3;
                cw cwVar4 = cw.f3898;
                cw cwVar5 = cw.f3900;
                boolean z6 = cwVar2 != cwVar5 || cwVar2 == cwVar4;
                boolean z7 = cwVar != cwVar5 || cwVar == cwVar4;
                boolean z8 = !z4 && dwVar.f4677 > 0.0f;
                boolean z9 = !z5 && dwVar.f4677 > 0.0f;
                if (view == null) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
                    int i14 = rgVar.f12913;
                    if (i14 != 1 && i14 != 2 && z4 && dwVar.f4632 == 0 && z5 && dwVar.f4633 == 0) {
                        constraintLayout = constraintLayout2;
                        z = false;
                        baseline = 0;
                        max = 0;
                        max2 = 0;
                    } else {
                        if ((view instanceof VirtualLayout) && (dwVar instanceof i93)) {
                            ((VirtualLayout) view).mo2132((i93) dwVar, i2, makeMeasureSpec2);
                        } else {
                            view.measure(i2, makeMeasureSpec2);
                        }
                        dwVar.f4657 = i2;
                        dwVar.f4658 = makeMeasureSpec2;
                        dwVar.f4645 = false;
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        int baseline2 = view.getBaseline();
                        int i15 = dwVar.f4667;
                        max = i15 > 0 ? Math.max(i15, measuredWidth) : measuredWidth;
                        int i16 = dwVar.f4661;
                        if (i16 > 0) {
                            max = Math.min(i16, max);
                        }
                        int i17 = dwVar.f4660;
                        max2 = i17 > 0 ? Math.max(i17, measuredHeight) : measuredHeight;
                        int i18 = makeMeasureSpec2;
                        int i19 = dwVar.f4664;
                        if (i19 > 0) {
                            max2 = Math.min(i19, max2);
                        }
                        i3 = constraintLayout2.mOptimizationLevel;
                        constraintLayout = constraintLayout2;
                        if (!bd3.m3769(i3, 1)) {
                            if (z8 && z6) {
                                max = (int) ((max2 * dwVar.f4677) + 0.5f);
                            } else if (z9 && z7) {
                                max2 = (int) ((max / dwVar.f4677) + 0.5f);
                            }
                        }
                        if (measuredWidth == max && measuredHeight == max2) {
                            baseline = baseline2;
                            z = false;
                        } else {
                            if (measuredWidth != max) {
                                i2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
                            }
                            int makeMeasureSpec3 = measuredHeight != max2 ? View.MeasureSpec.makeMeasureSpec(max2, 1073741824) : i18;
                            view.measure(i2, makeMeasureSpec3);
                            dwVar.f4657 = i2;
                            dwVar.f4658 = makeMeasureSpec3;
                            z = false;
                            dwVar.f4645 = false;
                            int measuredWidth2 = view.getMeasuredWidth();
                            int measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            max = measuredWidth2;
                            max2 = measuredHeight2;
                        }
                    }
                    boolean z10 = baseline != -1 ? true : z;
                    rgVar.f12912 = (max == rgVar.f12918 && max2 == rgVar.f12911) ? z : true;
                    if (layoutParams.f914) {
                        z10 = true;
                    }
                    if (z10 && baseline != -1 && dwVar.f4668 != baseline) {
                        rgVar.f12912 = true;
                    }
                    rgVar.f12909 = max;
                    rgVar.f12910 = max2;
                    rgVar.f12915 = z10;
                    rgVar.f12914 = baseline;
                    ConstraintLayout.access$000(constraintLayout);
                    return;
                }
                return;
            }
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f971, i8, -2);
            boolean z11 = dwVar.f4632 == 1;
            int i20 = rgVar.f12913;
            if (i20 == 1 || i20 == 2) {
                boolean z12 = view.getMeasuredHeight() == dwVar.m4945();
                if (rgVar.f12913 == 2 || !z11 || ((z11 && z12) || (view instanceof Placeholder) || dwVar.O())) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(dwVar.m4940(), 1073741824);
                }
            }
        }
        i2 = makeMeasureSpec;
        ordinal = cwVar2.ordinal();
        if (ordinal != 0) {
        }
        ewVar = (ew) dwVar.f4672;
        if (ewVar != null) {
        }
        cw cwVar32 = cw.f3901;
        if (cwVar != cwVar32) {
        }
        if (cwVar2 != cwVar32) {
        }
        cw cwVar42 = cw.f3898;
        cw cwVar52 = cw.f3900;
        if (cwVar2 != cwVar52) {
        }
        if (cwVar != cwVar52) {
        }
        if (z4) {
        }
        if (z5) {
        }
        if (view == null) {
        }
    }
}
