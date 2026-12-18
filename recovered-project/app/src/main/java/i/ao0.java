package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ao0 implements Comparable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f2796;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f2797;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final String f2798;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f2799;

    public ao0(int i2, int i3, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f2796 = i2;
        this.f2797 = i3;
        this.f2799 = str;
        this.f2798 = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ao0 ao0Var = (ao0) obj;
        ao0Var.getClass();
        int i2 = this.f2796 - ao0Var.f2796;
        return i2 == 0 ? this.f2797 - ao0Var.f2797 : i2;
    }
}
