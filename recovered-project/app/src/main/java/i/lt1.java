package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lt1 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final lt1 f9144 = new lt1(0, null);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final cp1 f9145;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f9146;

    public lt1(int i2, cp1 cp1Var) {
        this.f9146 = i2;
        this.f9145 = cp1Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final lt1 m6858(lt1 lt1Var) {
        int i2 = lt1Var.f9146;
        cp1 cp1Var = lt1Var.f9145;
        if (i2 == 0) {
            return this;
        }
        int i3 = this.f9146;
        if (i3 == 0) {
            return lt1Var;
        }
        int i4 = i3 | i2;
        int i5 = i3 & 1;
        cp1 cp1Var2 = this.f9145;
        if (i5 != 0 || ((i2 & 1) == 0 && cp1Var2 != null)) {
            cp1Var = cp1Var2;
        }
        return new lt1(i4, cp1Var);
    }
}
