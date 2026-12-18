package i;

import java.io.Closeable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v52 implements Closeable {
    public om O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ws0 f15007;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final it0 f15008;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final y52 f15009;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ma f15010;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final qz1 f15011;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f15012;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f15013;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final v52 f15014;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final long f15015;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final v52 f15016;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final js2 f15017;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final long f15018;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final kh0 f15019;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final zf2 f15020;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final v52 f15021;

    public v52(ma maVar, qz1 qz1Var, String str, int i2, ws0 ws0Var, it0 it0Var, y52 y52Var, zf2 zf2Var, v52 v52Var, v52 v52Var2, v52 v52Var3, long j, long j2, kh0 kh0Var, js2 js2Var) {
        maVar.getClass();
        qz1Var.getClass();
        str.getClass();
        y52Var.getClass();
        js2Var.getClass();
        this.f15010 = maVar;
        this.f15011 = qz1Var;
        this.f15013 = str;
        this.f15012 = i2;
        this.f15007 = ws0Var;
        this.f15008 = it0Var;
        this.f15009 = y52Var;
        this.f15020 = zf2Var;
        this.f15021 = v52Var;
        this.f15016 = v52Var2;
        this.f15014 = v52Var3;
        this.f15015 = j;
        this.f15018 = j2;
        this.f15019 = kh0Var;
        this.f15017 = js2Var;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static String m9610(v52 v52Var, String str) {
        v52Var.getClass();
        String m6156 = v52Var.f15008.m6156(str);
        if (m6156 == null) {
            return null;
        }
        return m6156;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f15009.close();
    }

    public final String toString() {
        return "Response{protocol=" + this.f15011 + ", code=" + this.f15012 + ", message=" + this.f15013 + ", url=" + ((tw0) this.f15010.f9495) + '}';
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.u52, java.lang.Object] */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final u52 m9611() {
        ?? obj = new Object();
        obj.f14461 = -1;
        obj.f14457 = y52.f16565;
        obj.f14451 = js2.f7984;
        obj.f14460 = this.f15010;
        obj.f14459 = this.f15011;
        obj.f14461 = this.f15012;
        obj.f14454 = this.f15013;
        obj.f14452 = this.f15007;
        obj.f14453 = this.f15008.m6157();
        obj.f14457 = this.f15009;
        obj.f14458 = this.f15020;
        obj.f14455 = this.f15021;
        obj.f14456 = this.f15016;
        obj.f14449 = this.f15014;
        obj.f14450 = this.f15015;
        obj.f14447 = this.f15018;
        obj.f14448 = this.f15019;
        obj.f14451 = this.f15017;
        return obj;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final om m9612() {
        om omVar = this.O;
        if (omVar != null) {
            return omVar;
        }
        int i2 = om.f10794;
        om m5040 = e10.m5040(this.f15008);
        this.O = m5040;
        return m5040;
    }
}
