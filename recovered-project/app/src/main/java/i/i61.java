package i;

import java.io.Closeable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i61 extends l61 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final p7 f7037;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public i61 f7038;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final i61 f7039;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f7040;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public String f7041;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f7042;

    public i61(i61 i61Var, int i2, p7 p7Var, int i3, int i4, int i5) {
        this.f7039 = i61Var;
        this.f7037 = p7Var;
        this.f8820 = i3;
        this.f7042 = i4;
        this.f7040 = i5;
        this.f8819 = -1;
        this.f8821 = i2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m6022(String str) {
        this.f7041 = str;
        p7 p7Var = this.f7037;
        if (p7Var == null || !p7Var.m8102(str)) {
            return;
        }
        Closeable closeable = (Closeable) p7Var.f11547;
        throw new ri2(f30.m5288("Duplicate field '", str, "'"), closeable instanceof f61 ? (f61) closeable : null);
    }

    @Override // i.l61
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String mo6023() {
        return this.f7041;
    }
}
