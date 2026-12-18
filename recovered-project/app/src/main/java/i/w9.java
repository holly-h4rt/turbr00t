package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w9 implements Iterator, t61 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f15631;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f15632;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f15633;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f15634;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f15635;

    public w9(int i2) {
        this.f15632 = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w9(aa aaVar, int i2) {
        this(aaVar.f4431);
        this.f15634 = i2;
        this.f15631 = aaVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w9(ca caVar) {
        this(caVar.f3616);
        this.f15634 = 2;
        this.f15631 = caVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15633 < this.f15632;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            jw0.m6360();
            return null;
        }
        int i2 = this.f15633;
        int i3 = this.f15634;
        Object obj = this.f15631;
        Object m4825 = i3 != 0 ? i3 != 1 ? ((ca) obj).f3615[i2] : ((aa) obj).m4825(i2) : ((aa) obj).m4823(i2);
        this.f15633++;
        this.f15635 = true;
        return m4825;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f15635) {
            jk.m6318("Call next() before removing an element.");
            return;
        }
        int i2 = this.f15633 - 1;
        this.f15633 = i2;
        int i3 = this.f15634;
        Object obj = this.f15631;
        if (i3 == 0 || i3 == 1) {
            ((aa) obj).m4826(i2);
        } else {
            ((ca) obj).m3941(i2);
        }
        this.f15632--;
        this.f15635 = false;
    }
}
