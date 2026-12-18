package i;

import android.graphics.Path;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wl2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ yl2 f15812;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15813;

    public /* synthetic */ wl2(yl2 yl2Var, int i2) {
        this.f15813 = i2;
        this.f15812 = yl2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x010d, code lost:
    
        if (r7 != false) goto L37;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m9808(float f) {
        int i2 = this.f15813;
        yl2 yl2Var = this.f15812;
        if (i2 == 0) {
            Path path = yl2Var.f16858;
            float f2 = yl2Var.f16862 * f;
            boolean z = f2 > yl2Var.f16859;
            if (!z) {
                yl2Var.m10154();
            }
            yl2Var.f16848.getClass();
            yl2Var.f16859 = f2;
            float f3 = 1.5f * f;
            yl2Var.f16861 = (int) Math.min(244.79999f, f3 * 244.79999f);
            path.reset();
            int[] iArr = yl2Var.f16863;
            path.addCircle(iArr[0], iArr[1], yl2Var.f16859, Path.Direction.CW);
            yl2Var.f16855 = (int) Math.min(255.0f, f3 * 255.0f);
            float f4 = yl2Var.f16829;
            if (z) {
                yl2Var.f16854 = Math.min(1.0f, f3) * f4;
            } else {
                yl2Var.f16854 = f4 * f;
                yl2Var.f16856 *= f;
            }
            yl2Var.f16885 = (int) ((f >= 0.7f ? (f - 0.7f) / 0.3f : 0.0f) * 255.0f);
        } else {
            if (i2 == 5 || i2 == 2) {
                yl2Var.f16875.m9808(f);
                return;
            }
            if (i2 != 3) {
                float min = Math.min(1.0f, 2.0f * f);
                yl2Var.f16859 = ((0.2f * min) + 1.0f) * yl2Var.f16862;
                float f5 = 1.0f - min;
                yl2Var.f16848.getClass();
                yl2Var.f16861 = (int) (0.96f * f5 * 255.0f);
                Path path2 = yl2Var.f16858;
                path2.reset();
                int[] iArr2 = yl2Var.f16863;
                path2.addCircle(iArr2[0], iArr2[1], yl2Var.f16859, Path.Direction.CW);
                float f6 = 1.0f - f;
                float f7 = yl2Var.f16829;
                yl2Var.f16854 = f6 * f7;
                yl2Var.f16855 = (int) (f6 * 255.0f);
                yl2Var.f16856 = (f + 1.0f) * f7;
                yl2Var.f16857 = (int) (f6 * yl2Var.f16857);
                yl2Var.f16885 = (int) (f5 * 255.0f);
            } else {
                float f8 = f >= 0.5f ? (f - 0.5f) / 0.5f : 0.0f;
                float f9 = yl2Var.f16829;
                yl2Var.f16856 = (f8 + 1.0f) * f9;
                yl2Var.f16857 = (int) ((1.0f - f8) * 255.0f);
                yl2Var.f16854 = ((f < 0.5f ? f / 0.5f : (1.0f - f) / 0.5f) * yl2Var.f16830) + f9;
                float f10 = yl2Var.f16859;
                float f11 = yl2Var.f16862;
                if (f10 != f11) {
                    yl2Var.f16859 = f11;
                }
            }
        }
        yl2Var.m10154();
        yl2Var.invalidate(yl2Var.f16868);
    }
}
