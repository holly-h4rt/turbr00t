package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bt0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final xl f3410;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final xl f3411;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final xl f3412;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final xl f3413;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final xl f3414;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final xl f3415;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final xl f3416;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final xl f3417;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f3418;

    static {
        xl xlVar = xl.f16322;
        f3412 = p12.m8025(":");
        f3410 = p12.m8025(":status");
        f3411 = p12.m8025(":method");
        f3414 = p12.m8025(":path");
        f3415 = p12.m8025(":scheme");
        f3413 = p12.m8025(":authority");
    }

    public bt0(xl xlVar, xl xlVar2) {
        xlVar.getClass();
        xlVar2.getClass();
        this.f3417 = xlVar;
        this.f3416 = xlVar2;
        this.f3418 = xlVar2.mo9134() + xlVar.mo9134() + 32;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bt0(xl xlVar, String str) {
        this(xlVar, p12.m8025(str));
        xlVar.getClass();
        str.getClass();
        xl xlVar2 = xl.f16322;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bt0(String str, String str2) {
        this(p12.m8025(str), p12.m8025(str2));
        xl xlVar = xl.f16322;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bt0) {
            bt0 bt0Var = (bt0) obj;
            if (y21.m9980(this.f3417, bt0Var.f3417) && y21.m9980(this.f3416, bt0Var.f3416)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3416.hashCode() + (this.f3417.hashCode() * 31);
    }

    public final String toString() {
        return this.f3417.m9928() + ": " + this.f3416.m9928();
    }
}
