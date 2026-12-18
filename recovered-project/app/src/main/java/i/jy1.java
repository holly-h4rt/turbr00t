package i;

import android.os.Handler;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jy1 implements k81 {

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final jy1 f8041 = new jy1();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Handler f8042;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f8045;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f8046;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f8048 = true;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f8047 = true;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final n81 f8043 = new n81(this);

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ym0 f8044 = new ym0(this, 19);

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ed1 f8049 = new ed1(this, 9);

    @Override // i.k81
    public final e81 getLifecycle() {
        return this.f8043;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6377() {
        int i2 = this.f8046 + 1;
        this.f8046 = i2;
        if (i2 == 1) {
            if (this.f8048) {
                this.f8043.m7516(c81.ON_RESUME);
                this.f8048 = false;
            } else {
                Handler handler = this.f8042;
                handler.getClass();
                handler.removeCallbacks(this.f8044);
            }
        }
    }
}
