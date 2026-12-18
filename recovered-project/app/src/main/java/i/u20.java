package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u20 implements Iterator, t61 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ v20 f14389;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f14390 = -1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f14391;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public r21 f14392;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f14393;

    public u20(v20 v20Var) {
        this.f14389 = v20Var;
        int length = ((CharSequence) v20Var.f14959).length();
        if (length < 0) {
            jk.m6316(f30.m5269(length, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
            throw null;
        }
        length = length >= 0 ? 0 : length;
        this.f14391 = length;
        this.f14393 = length;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f14390 == -1) {
            m9442();
        }
        return this.f14390 == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f14390 == -1) {
            m9442();
        }
        if (this.f14390 == 0) {
            jw0.m6360();
            return null;
        }
        r21 r21Var = this.f14392;
        r21Var.getClass();
        this.f14392 = null;
        this.f14390 = -1;
        return r21Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9442() {
        r21 r21Var;
        v20 v20Var = this.f14389;
        CharSequence charSequence = (CharSequence) v20Var.f14959;
        int i2 = this.f14393;
        if (i2 < 0) {
            this.f14390 = 0;
            this.f14392 = null;
            return;
        }
        if (i2 > charSequence.length()) {
            r21Var = new p21(this.f14391, charSequence.length() - 1, 1);
        } else {
            ut1 ut1Var = (ut1) ((oq0) v20Var.f14961).invoke(charSequence, Integer.valueOf(this.f14393));
            if (ut1Var != null) {
                int intValue = ((Number) ut1Var.f14851).intValue();
                int intValue2 = ((Number) ut1Var.f14852).intValue();
                this.f14392 = b23.m3648(this.f14391, intValue);
                int i3 = intValue + intValue2;
                this.f14391 = i3;
                this.f14393 = i3 + (intValue2 == 0 ? 1 : 0);
                this.f14390 = 1;
            }
            r21Var = new p21(this.f14391, charSequence.length() - 1, 1);
        }
        this.f14392 = r21Var;
        this.f14393 = -1;
        this.f14390 = 1;
    }
}
