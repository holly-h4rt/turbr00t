package i;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eb3 implements View.OnApplyWindowInsetsListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ac3 f4977;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final cb3 f4978;

    public eb3(View view, cb3 cb3Var) {
        ac3 ac3Var;
        this.f4978 = cb3Var;
        u53 u53Var = i63.f7043;
        ac3 m3341 = a63.m3341(view);
        if (m3341 != null) {
            int i2 = Build.VERSION.SDK_INT;
            ac3Var = (i2 >= 34 ? new pb3(m3341) : i2 >= 30 ? new ob3(m3341) : new nb3(m3341)).mo6747();
        } else {
            ac3Var = null;
        }
        this.f4977 = ac3Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (view.isLaidOut()) {
            ac3 m3442 = ac3.m3442(view, windowInsets);
            xb3 xb3Var = m3442.f2670;
            ac3 ac3Var = this.f4977;
            if (ac3Var == null) {
                u53 u53Var = i63.f7043;
                ac3Var = a63.m3341(view);
                this.f4977 = ac3Var;
            }
            if (ac3Var != null) {
                cb3 m5334 = fb3.m5334(view);
                if (m5334 == null || !Objects.equals(m5334.mDispachedInsets, m3442)) {
                    int[] iArr2 = new int[1];
                    int[] iArr3 = new int[1];
                    ac3 ac3Var2 = this.f4977;
                    int i2 = 1;
                    while (i2 <= 512) {
                        j21 mo8815 = xb3Var.mo8815(i2);
                        j21 mo88152 = ac3Var2.f2670.mo8815(i2);
                        int i3 = mo8815.f7524;
                        int i4 = mo8815.f7522;
                        int i5 = mo8815.f7525;
                        int i6 = mo8815.f7523;
                        int i7 = mo88152.f7524;
                        int i8 = mo88152.f7522;
                        int i9 = mo88152.f7525;
                        int i10 = mo88152.f7523;
                        if (i3 > i7 || i6 > i10 || i5 > i9 || i4 > i8) {
                            iArr = iArr2;
                            z = true;
                        } else {
                            iArr = iArr2;
                            z = false;
                        }
                        if (z != (i3 < i7 || i6 < i10 || i5 < i9 || i4 < i8)) {
                            if (z) {
                                iArr[0] = iArr[0] | i2;
                            } else {
                                iArr3[0] = iArr3[0] | i2;
                            }
                        }
                        i2 <<= 1;
                        iArr2 = iArr;
                    }
                    int i11 = iArr2[0];
                    int i12 = iArr3[0];
                    int i13 = i11 | i12;
                    if (i13 != 0) {
                        ac3 ac3Var3 = this.f4977;
                        kb3 kb3Var = new kb3(i13, (i11 & 8) != 0 ? fb3.f5487 : (i12 & 8) != 0 ? fb3.f5488 : (i11 & 519) != 0 ? fb3.f5489 : (i12 & 519) != 0 ? fb3.f5490 : null, (i13 & 8) != 0 ? 160L : 250L);
                        kb3Var.f8329.mo6101(0.0f);
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(kb3Var.f8329.mo6103());
                        j21 mo88153 = xb3Var.mo8815(i13);
                        j21 mo88154 = ac3Var3.f2670.mo8815(i13);
                        int min = Math.min(mo88153.f7524, mo88154.f7524);
                        int i14 = mo88153.f7523;
                        int i15 = mo88154.f7523;
                        int min2 = Math.min(i14, i15);
                        int i16 = mo88153.f7525;
                        int i17 = mo88154.f7525;
                        int min3 = Math.min(i16, i17);
                        int i18 = mo88153.f7522;
                        int i19 = mo88154.f7522;
                        bb3 bb3Var = new bb3(j21.m6189(min, min2, min3, Math.min(i18, i19)), j21.m6189(Math.max(mo88153.f7524, mo88154.f7524), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)));
                        fb3.m5338(view, kb3Var, m3442, false);
                        duration.addUpdateListener(new db3(kb3Var, m3442, ac3Var3, i13, view));
                        duration.addListener(new w73(view, 1, kb3Var));
                        ps1.m8245(view, new fo(view, kb3Var, bb3Var, duration));
                    }
                }
            }
            this.f4977 = m3442;
        } else {
            this.f4977 = ac3.m3442(view, windowInsets);
        }
        return fb3.m5337(view, windowInsets);
    }
}
