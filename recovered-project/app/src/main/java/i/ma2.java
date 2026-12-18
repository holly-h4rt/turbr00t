package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ma2 extends pa2 implements Iterator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public na2 f9513;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public na2 f9514;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9514 != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        na2 na2Var = this.f9514;
        na2 na2Var2 = this.f9513;
        this.f9514 = (na2Var == na2Var2 || na2Var2 == null) ? null : na2Var.f10164;
        return na2Var;
    }

    @Override // i.pa2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo7206(na2 na2Var) {
        na2 na2Var2 = this.f9513;
        na2 na2Var3 = null;
        if (na2Var2 == na2Var && na2Var == this.f9514) {
            this.f9514 = null;
            this.f9513 = null;
            na2Var2 = null;
        }
        if (na2Var2 == na2Var) {
            na2Var2 = na2Var2.f10163;
            this.f9513 = na2Var2;
        }
        na2 na2Var4 = this.f9514;
        if (na2Var4 == na2Var) {
            if (na2Var4 != na2Var2 && na2Var2 != null) {
                na2Var3 = na2Var4.f10164;
            }
            this.f9514 = na2Var3;
        }
    }
}
