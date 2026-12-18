package i;

import android.graphics.Insets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j21 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final j21 f7521 = new j21(0, 0, 0, 0);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f7522;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f7523;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f7524;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f7525;

    public j21(int i2, int i3, int i4, int i5) {
        this.f7524 = i2;
        this.f7523 = i3;
        this.f7525 = i4;
        this.f7522 = i5;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static j21 m6186(Insets insets) {
        int i2;
        int i3;
        i2 = insets.left;
        int m3928 = c53.m3928(insets);
        int m3925 = c53.m3925(insets);
        i3 = insets.bottom;
        return m6189(i2, m3928, m3925, i3);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static j21 m6187(j21 j21Var, j21 j21Var2) {
        return m6189(Math.min(j21Var.f7524, j21Var2.f7524), Math.min(j21Var.f7523, j21Var2.f7523), Math.min(j21Var.f7525, j21Var2.f7525), Math.min(j21Var.f7522, j21Var2.f7522));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static j21 m6188(j21 j21Var, j21 j21Var2) {
        return m6189(Math.max(j21Var.f7524, j21Var2.f7524), Math.max(j21Var.f7523, j21Var2.f7523), Math.max(j21Var.f7525, j21Var2.f7525), Math.max(j21Var.f7522, j21Var2.f7522));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static j21 m6189(int i2, int i3, int i4, int i5) {
        return (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) ? f7521 : new j21(i2, i3, i4, i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j21.class == obj.getClass()) {
            j21 j21Var = (j21) obj;
            if (this.f7522 == j21Var.f7522 && this.f7524 == j21Var.f7524 && this.f7525 == j21Var.f7525 && this.f7523 == j21Var.f7523) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f7524 * 31) + this.f7523) * 31) + this.f7525) * 31) + this.f7522;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f7524);
        sb.append(", top=");
        sb.append(this.f7523);
        sb.append(", right=");
        sb.append(this.f7525);
        sb.append(", bottom=");
        return f30.m5297(sb, this.f7522, '}');
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Insets m6190() {
        return n7.m7471(this.f7524, this.f7523, this.f7525, this.f7522);
    }
}
