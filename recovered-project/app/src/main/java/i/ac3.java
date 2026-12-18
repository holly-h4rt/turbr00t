package i;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ac3 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final ac3 f2669;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final xb3 f2670;

    static {
        int i2 = Build.VERSION.SDK_INT;
        f2669 = i2 >= 34 ? wb3.f15697 : i2 >= 30 ? vb3.f15153 : xb3.f16184;
    }

    public ac3() {
        this.f2670 = new xb3(this);
    }

    public ac3(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        this.f2670 = i2 >= 34 ? new wb3(this, windowInsets) : i2 >= 30 ? new vb3(this, windowInsets) : new ub3(this, windowInsets);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static j21 m3441(j21 j21Var, int i2, int i3, int i4, int i5) {
        int max = Math.max(0, j21Var.f7524 - i2);
        int max2 = Math.max(0, j21Var.f7523 - i3);
        int max3 = Math.max(0, j21Var.f7525 - i4);
        int max4 = Math.max(0, j21Var.f7522 - i5);
        return (max == i2 && max2 == i3 && max3 == i4 && max4 == i5) ? j21Var : j21.m6189(max, max2, max3, max4);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static ac3 m3442(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        ac3 ac3Var = new ac3(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            u53 u53Var = i63.f7043;
            ac3 m3341 = a63.m3341(view);
            xb3 xb3Var = ac3Var.f2670;
            xb3Var.mo8810(m3341);
            xb3Var.mo8816(view.getRootView());
            xb3Var.mo8821(view.getWindowSystemUiVisibility());
        }
        return ac3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ac3) {
            return Objects.equals(this.f2670, ((ac3) obj).f2670);
        }
        return false;
    }

    public final int hashCode() {
        xb3 xb3Var = this.f2670;
        if (xb3Var == null) {
            return 0;
        }
        return xb3Var.hashCode();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ac3 m3443(int i2, int i3, int i4, int i5) {
        int i6 = Build.VERSION.SDK_INT;
        qb3 pb3Var = i6 >= 34 ? new pb3(this) : i6 >= 30 ? new ob3(this) : new nb3(this);
        pb3Var.mo6746(j21.m6189(i2, i3, i4, i5));
        return pb3Var.mo6747();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m3444() {
        return this.f2670.mo8812().f7523;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final WindowInsets m3445() {
        xb3 xb3Var = this.f2670;
        if (xb3Var instanceof rb3) {
            return ((rb3) xb3Var).f12862;
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m3446() {
        return this.f2670.mo8812().f7524;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m3447() {
        return this.f2670.mo8812().f7522;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m3448() {
        return this.f2670.mo8812().f7525;
    }
}
