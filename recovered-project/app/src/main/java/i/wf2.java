package i;

import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wf2 implements Iterator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f15745 = -1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f15746;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ uf2 f15747;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Iterator f15748;

    public wf2(uf2 uf2Var) {
        this.f15747 = uf2Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f15745 + 1;
        uf2 uf2Var = this.f15747;
        if (i2 >= uf2Var.f14638.size()) {
            return !uf2Var.f14639.isEmpty() && m9795().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f15746 = true;
        int i2 = this.f15745 + 1;
        this.f15745 = i2;
        uf2 uf2Var = this.f15747;
        return (Map.Entry) (i2 < uf2Var.f14638.size() ? uf2Var.f14638.get(this.f15745) : m9795().next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f15746) {
            jk.m6318("remove() was called before next()");
            return;
        }
        this.f15746 = false;
        int i2 = uf2.f14636;
        uf2 uf2Var = this.f15747;
        uf2Var.m9485();
        if (this.f15745 >= uf2Var.f14638.size()) {
            m9795().remove();
            return;
        }
        int i3 = this.f15745;
        this.f15745 = i3 - 1;
        uf2Var.m9484(i3);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Iterator m9795() {
        Iterator it = this.f15748;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.f15747.f14639.entrySet().iterator();
        this.f15748 = it2;
        return it2;
    }
}
