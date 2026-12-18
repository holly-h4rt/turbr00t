package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u52 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public long f14447;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public kh0 f14448;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public v52 f14449;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public long f14450;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public ws0 f14452;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f14454;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public v52 f14455;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public v52 f14456;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public zf2 f14458;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public qz1 f14459;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ma f14460;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f14461 = -1;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public y52 f14457 = y52.f16565;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public js2 f14451 = js2.f7984;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public em f14453 = new em(1, (byte) 0);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m9448(v52 v52Var, String str) {
        String str2;
        if (v52Var != null) {
            if (v52Var.f15021 != null) {
                str2 = ".networkResponse != null";
            } else if (v52Var.f15016 != null) {
                str2 = ".cacheResponse != null";
            } else if (v52Var.f15014 == null) {
                return;
            } else {
                str2 = ".priorResponse != null";
            }
            jk.m6317(str.concat(str2));
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final v52 m9449() {
        v52 v52Var;
        String str;
        int i2 = this.f14461;
        if (i2 < 0) {
            ao1.m3524(i2, "code < 0: ");
            return null;
        }
        ma maVar = this.f14460;
        if (maVar != null) {
            qz1 qz1Var = this.f14459;
            v52Var = null;
            if (qz1Var != null) {
                String str2 = this.f14454;
                if (str2 != null) {
                    return new v52(maVar, qz1Var, str2, i2, this.f14452, this.f14453.m5163(), this.f14457, this.f14458, this.f14455, this.f14456, this.f14449, this.f14450, this.f14447, this.f14448, this.f14451);
                }
                str = "message == null";
            } else {
                str = "protocol == null";
            }
        } else {
            v52Var = null;
            str = "request == null";
        }
        jk.m6318(str);
        return v52Var;
    }
}
