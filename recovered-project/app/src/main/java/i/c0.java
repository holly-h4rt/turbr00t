package i;

import java.util.List;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c0 extends d0 implements RandomAccess {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final d0 f3514;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f3515;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f3516;

    public c0(d0 d0Var, int i2, int i3) {
        this.f3514 = d0Var;
        this.f3515 = i2;
        uv2.m9563(i2, i3, d0Var.mo3796());
        this.f3516 = i3 - i2;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        int i3 = this.f3516;
        if (i2 < 0 || i2 >= i3) {
            l50.m6673(vs1.m9735(i2, i3, "index: ", ", size: "));
            return null;
        }
        return this.f3514.get(this.f3515 + i2);
    }

    @Override // i.d0, java.util.List
    public final List subList(int i2, int i3) {
        uv2.m9563(i2, i3, this.f3516);
        int i4 = this.f3515;
        return new c0(this.f3514, i2 + i4, i4 + i3);
    }

    @Override // i.t
    /* renamed from: ۦۖ۫ */
    public final int mo3796() {
        return this.f3516;
    }
}
