package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o71 implements Comparable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final o71 f10597 = new o71(2, 3, 20);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f10598;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f10599;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f10600;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f10601;

    public o71(int i2, int i3, int i4) {
        this.f10598 = i2;
        this.f10599 = i3;
        this.f10601 = i4;
        if (i2 >= 0 && i2 < 256 && i3 >= 0 && i3 < 256 && i4 >= 0 && i4 < 256) {
            this.f10600 = (i2 << 16) + (i3 << 8) + i4;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i2 + '.' + i3 + '.' + i4).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        o71 o71Var = (o71) obj;
        o71Var.getClass();
        return this.f10600 - o71Var.f10600;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        o71 o71Var = obj instanceof o71 ? (o71) obj : null;
        return o71Var != null && this.f10600 == o71Var.f10600;
    }

    public final int hashCode() {
        return this.f10600;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10598);
        sb.append('.');
        sb.append(this.f10599);
        sb.append('.');
        sb.append(this.f10601);
        return sb.toString();
    }
}
