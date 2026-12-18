package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q21 implements Iterator, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f11952;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f11953;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f11954;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f11955;

    public q21(int i2, int i3, int i4) {
        this.f11952 = i4;
        this.f11953 = i3;
        boolean z = i4 <= 0 ? i2 >= i3 : i2 <= i3;
        this.f11955 = z;
        this.f11954 = z ? i2 : i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11955;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i2 = this.f11954;
        if (i2 != this.f11953) {
            this.f11954 = this.f11952 + i2;
            return i2;
        }
        if (this.f11955) {
            this.f11955 = false;
            return i2;
        }
        jw0.m6360();
        return 0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
