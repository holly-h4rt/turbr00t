package i;

import android.graphics.Rect;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class ws1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final androidx.recyclerview.widget.r f15897;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f15896 = Integer.MIN_VALUE;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Rect f15898 = new Rect();

    public ws1(androidx.recyclerview.widget.r rVar) {
        this.f15897 = rVar;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ws1 m9837(androidx.recyclerview.widget.r rVar, int i2) {
        if (i2 != 0 && i2 != 1) {
            jk.m6316("invalid orientation");
            return null;
        }
        return new ws1(rVar);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int m9838() {
        if (Integer.MIN_VALUE == this.f15896) {
            return 0;
        }
        return mo2505() - this.f15896;
    }

    /* renamed from: ۦۖۙ */
    public abstract int mo2503(View view);

    /* renamed from: ۦۖۚ */
    public abstract int mo2504();

    /* renamed from: ۦۖۛ */
    public abstract int mo2505();

    /* renamed from: ۦۖۜ */
    public abstract void mo2506(int i2);

    /* renamed from: ۦۖ۟ */
    public abstract int mo2507(View view);

    /* renamed from: ۦۖ۠ */
    public abstract int mo2508(View view);

    /* renamed from: ۦۖۡ */
    public abstract int mo2509();

    /* renamed from: ۦۖۢ */
    public abstract int mo2510(View view);

    /* renamed from: ۦۖۤ */
    public abstract int mo2511();

    /* renamed from: ۦۖۥ */
    public abstract int mo2512();

    /* renamed from: ۦۖۦ */
    public abstract int mo2513();

    /* renamed from: ۦۖۧ */
    public abstract int mo2514();

    /* renamed from: ۦۖۨ */
    public abstract int mo2515(View view);

    /* renamed from: ۦۖ۬ */
    public abstract int mo2516(View view);
}
