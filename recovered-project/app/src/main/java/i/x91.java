package i;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x91 implements Iterator {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ int f16146;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public z91 f16147;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public z91 f16148 = null;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ aa1 f16149;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f16150;

    public x91(aa1 aa1Var, int i2) {
        this.f16146 = i2;
        this.f16149 = aa1Var;
        this.f16147 = aa1Var.f2614.f17207;
        this.f16150 = aa1Var.f2613;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f16147 != this.f16149.f2614;
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.f16146 != 1 ? m9905() : m9904().f17203;
    }

    @Override // java.util.Iterator
    public final void remove() {
        z91 z91Var = this.f16148;
        if (z91Var == null) {
            throw new IllegalStateException();
        }
        aa1 aa1Var = this.f16149;
        aa1Var.m3392(z91Var, true);
        this.f16148 = null;
        this.f16150 = aa1Var.f2613;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final z91 m9904() {
        z91 z91Var = this.f16147;
        aa1 aa1Var = this.f16149;
        if (z91Var == aa1Var.f2614) {
            jw0.m6360();
            return null;
        }
        if (aa1Var.f2613 != this.f16150) {
            throw new ConcurrentModificationException();
        }
        this.f16147 = z91Var.f17207;
        this.f16148 = z91Var;
        return z91Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object m9905() {
        return m9904();
    }
}
