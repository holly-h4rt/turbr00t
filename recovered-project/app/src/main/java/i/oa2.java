package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class oa2 extends pa2 implements Iterator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public na2 f10641;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f10642 = true;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ qa2 f10643;

    public oa2(qa2 qa2Var) {
        this.f10643 = qa2Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f10642) {
            na2 na2Var = this.f10641;
            if (na2Var == null || na2Var.f10164 == null) {
                return false;
            }
        } else if (this.f10643.f12149 == null) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        na2 na2Var;
        if (this.f10642) {
            this.f10642 = false;
            na2Var = this.f10643.f12149;
        } else {
            na2 na2Var2 = this.f10641;
            na2Var = na2Var2 != null ? na2Var2.f10164 : null;
        }
        this.f10641 = na2Var;
        return na2Var;
    }

    @Override // i.pa2
    /* renamed from: ۦۖ۫ */
    public final void mo7206(na2 na2Var) {
        na2 na2Var2 = this.f10641;
        if (na2Var == na2Var2) {
            na2 na2Var3 = na2Var2.f10163;
            this.f10641 = na2Var3;
            this.f10642 = na2Var3 == null;
        }
    }
}
