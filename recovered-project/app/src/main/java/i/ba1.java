package i;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ba1 implements ListIterator, t61 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final f0 f3099;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f3101;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f3102;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3100 = 0;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f3103 = -1;

    public ba1(ca1 ca1Var, int i2) {
        int i3;
        this.f3099 = ca1Var;
        this.f3101 = i2;
        i3 = ((AbstractList) ca1Var).modCount;
        this.f3102 = i3;
    }

    public ba1(da1 da1Var, int i2) {
        int i3;
        this.f3099 = da1Var;
        this.f3101 = i2;
        i3 = ((AbstractList) da1Var).modCount;
        this.f3102 = i3;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i2;
        int i3 = this.f3100;
        f0 f0Var = this.f3099;
        if (i3 != 0) {
            m3719();
            da1 da1Var = (da1) f0Var;
            int i4 = this.f3101;
            this.f3101 = i4 + 1;
            da1Var.add(i4, obj);
            this.f3103 = -1;
            i2 = ((AbstractList) da1Var).modCount;
        } else {
            m3720();
            ca1 ca1Var = (ca1) f0Var;
            int i5 = this.f3101;
            this.f3101 = i5 + 1;
            ca1Var.add(i5, obj);
            this.f3103 = -1;
            i2 = ((AbstractList) ca1Var).modCount;
        }
        this.f3102 = i2;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f3100;
        f0 f0Var = this.f3099;
        int i3 = this.f3101;
        if (i2 != 0) {
            if (i3 >= ((da1) f0Var).f4306) {
                return false;
            }
        } else if (i3 >= ((ca1) f0Var).f3624) {
            return false;
        }
        return true;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        int i2 = this.f3100;
        int i3 = this.f3101;
        if (i2 != 0) {
            if (i3 <= 0) {
                return false;
            }
        } else if (i3 <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i2 = this.f3100;
        f0 f0Var = this.f3099;
        if (i2 != 0) {
            m3719();
            int i3 = this.f3101;
            da1 da1Var = (da1) f0Var;
            if (i3 < da1Var.f4306) {
                this.f3101 = i3 + 1;
                this.f3103 = i3;
                return da1Var.f4305[i3];
            }
        } else {
            m3720();
            int i4 = this.f3101;
            ca1 ca1Var = (ca1) f0Var;
            if (i4 < ca1Var.f3624) {
                this.f3101 = i4 + 1;
                this.f3103 = i4;
                return ca1Var.f3621[ca1Var.f3622 + i4];
            }
        }
        jw0.m6360();
        return null;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3101;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i2 = this.f3100;
        f0 f0Var = this.f3099;
        if (i2 != 0) {
            m3719();
            int i3 = this.f3101;
            if (i3 > 0) {
                int i4 = i3 - 1;
                this.f3101 = i4;
                this.f3103 = i4;
                return ((da1) f0Var).f4305[i4];
            }
        } else {
            m3720();
            int i5 = this.f3101;
            if (i5 > 0) {
                int i6 = i5 - 1;
                this.f3101 = i6;
                this.f3103 = i6;
                ca1 ca1Var = (ca1) f0Var;
                return ca1Var.f3621[ca1Var.f3622 + i6];
            }
        }
        jw0.m6360();
        return null;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3101 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i2;
        int i3 = this.f3100;
        f0 f0Var = this.f3099;
        if (i3 != 0) {
            da1 da1Var = (da1) f0Var;
            m3719();
            int i4 = this.f3103;
            if (i4 != -1) {
                da1Var.mo3950(i4);
                this.f3101 = this.f3103;
                this.f3103 = -1;
                i2 = ((AbstractList) da1Var).modCount;
                this.f3102 = i2;
                return;
            }
            jk.m6318("Call next() or previous() before removing element from the iterator.");
        }
        ca1 ca1Var = (ca1) f0Var;
        m3720();
        int i5 = this.f3103;
        if (i5 != -1) {
            ca1Var.mo3950(i5);
            this.f3101 = this.f3103;
            this.f3103 = -1;
            i2 = ((AbstractList) ca1Var).modCount;
            this.f3102 = i2;
            return;
        }
        jk.m6318("Call next() or previous() before removing element from the iterator.");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i2 = this.f3100;
        f0 f0Var = this.f3099;
        if (i2 != 0) {
            m3719();
            int i3 = this.f3103;
            if (i3 != -1) {
                ((da1) f0Var).set(i3, obj);
                return;
            }
        } else {
            m3720();
            int i4 = this.f3103;
            if (i4 != -1) {
                ((ca1) f0Var).set(i4, obj);
                return;
            }
        }
        jk.m6318("Call next() or previous() before replacing element from the iterator.");
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m3719() {
        int i2;
        i2 = ((AbstractList) ((da1) this.f3099)).modCount;
        if (i2 != this.f3102) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m3720() {
        int i2;
        i2 = ((AbstractList) ((ca1) this.f3099).f3620).modCount;
        if (i2 != this.f3102) {
            throw new ConcurrentModificationException();
        }
    }
}
