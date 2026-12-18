package i;

import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nx2 extends px2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ int f10427;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nx2(Unsafe unsafe, int i2) {
        super(unsafe);
        this.f10427 = i2;
    }

    @Override // i.px2
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean mo7610() {
        return false;
    }

    @Override // i.px2
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void mo7611(Object obj, long j, float f) {
        m8273(obj, j, Float.floatToIntBits(f));
    }

    @Override // i.px2
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void mo7612(Object obj, long j, byte b) {
        if (this.f10427 == 0 ? !qx2.f12576 : !qx2.f12576) {
            qx2.m8730(obj, j, b);
        } else {
            qx2.m8729(obj, j, b);
        }
    }

    @Override // i.px2
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void mo7613(Object obj, long j, double d) {
        m8275(obj, j, Double.doubleToLongBits(d));
    }

    @Override // i.px2
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final float mo7614(long j, Object obj) {
        return Float.intBitsToFloat(m8276(j, obj));
    }

    @Override // i.px2
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final double mo7615(long j, Object obj) {
        return Double.longBitsToDouble(m8278(j, obj));
    }

    @Override // i.px2
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void mo7616(Object obj, long j, boolean z) {
        if (this.f10427 == 0 ? !qx2.f12576 : !qx2.f12576) {
            qx2.m8730(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            qx2.m8729(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // i.px2
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean mo7617(long j, Object obj) {
        return (this.f10427 == 0 ? !qx2.f12576 : !qx2.f12576) ? qx2.m8741(j, obj) : qx2.m8739(j, obj);
    }
}
