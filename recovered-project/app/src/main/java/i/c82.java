package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c82 implements Cloneable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final float f3603;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f3604;

    public c82(float f) {
        this.f3603 = f;
        this.f3604 = 1;
    }

    public c82(float f, int i2) {
        this.f3603 = f;
        this.f3604 = i2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(this.f3603));
        switch (this.f3604) {
            case 1:
                str = "px";
                break;
            case 2:
                str = "em";
                break;
            case 3:
                str = "ex";
                break;
            case 4:
                str = "in";
                break;
            case 5:
                str = "cm";
                break;
            case 6:
                str = "mm";
                break;
            case 7:
                str = "pt";
                break;
            case 8:
                str = "pc";
                break;
            case 9:
                str = "percent";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final float m3933(y92 y92Var) {
        if (this.f3604 != 9) {
            return m3935(y92Var);
        }
        w92 w92Var = (w92) y92Var.f16652;
        q72 q72Var = w92Var.f15644;
        if (q72Var == null) {
            q72Var = w92Var.f15643;
        }
        float f = this.f3603;
        return q72Var != null ? (f * q72Var.f12077) / 100.0f : f;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [int, boolean] */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m3934() {
        return (this.f3603 > 0.0f ? 1 : (this.f3603 == 0.0f ? 0 : -1)) >>> 31;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final float m3935(y92 y92Var) {
        float textSize;
        float f;
        float f2;
        int m9748 = vs1.m9748(this.f3604);
        float f3 = this.f3603;
        switch (m9748) {
            case 1:
                textSize = ((w92) y92Var.f16652).f15647.getTextSize();
                return f3 * textSize;
            case 2:
                textSize = ((w92) y92Var.f16652).f15647.getTextSize() / 2.0f;
                return f3 * textSize;
            case 3:
                y92Var.getClass();
                return f3 * 96.0f;
            case 4:
                y92Var.getClass();
                f = f3 * 96.0f;
                f2 = 2.54f;
                break;
            case 5:
                y92Var.getClass();
                f = f3 * 96.0f;
                f2 = 25.4f;
                break;
            case 6:
                y92Var.getClass();
                f = f3 * 96.0f;
                f2 = 72.0f;
                break;
            case 7:
                y92Var.getClass();
                f = f3 * 96.0f;
                f2 = 6.0f;
                break;
            case 8:
                w92 w92Var = (w92) y92Var.f16652;
                q72 q72Var = w92Var.f15644;
                if (q72Var == null) {
                    q72Var = w92Var.f15643;
                }
                if (q72Var == null) {
                    return f3;
                }
                f = f3 * q72Var.f12078;
                f2 = 100.0f;
                break;
            default:
                return f3;
        }
        return f / f2;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m3936() {
        return this.f3603 == 0.0f;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float m3937(y92 y92Var, float f) {
        return this.f3604 == 9 ? (this.f3603 * f) / 100.0f : m3935(y92Var);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float m3938(y92 y92Var) {
        if (this.f3604 != 9) {
            return m3935(y92Var);
        }
        w92 w92Var = (w92) y92Var.f16652;
        q72 q72Var = w92Var.f15644;
        if (q72Var == null) {
            q72Var = w92Var.f15643;
        }
        float f = this.f3603;
        if (q72Var == null) {
            return f;
        }
        float f2 = q72Var.f12078;
        if (f2 != q72Var.f12077) {
            f2 = (float) (Math.sqrt((r0 * r0) + (f2 * f2)) / 1.414213562373095d);
        }
        return (f * f2) / 100.0f;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float m3939() {
        float f;
        float f2;
        int m9748 = vs1.m9748(this.f3604);
        float f3 = this.f3603;
        if (m9748 == 0) {
            return f3;
        }
        if (m9748 == 3) {
            return f3 * 96.0f;
        }
        if (m9748 == 4) {
            f = f3 * 96.0f;
            f2 = 2.54f;
        } else if (m9748 == 5) {
            f = f3 * 96.0f;
            f2 = 25.4f;
        } else if (m9748 == 6) {
            f = f3 * 96.0f;
            f2 = 72.0f;
        } else {
            if (m9748 != 7) {
                return f3;
            }
            f = f3 * 96.0f;
            f2 = 6.0f;
        }
        return f / f2;
    }
}
