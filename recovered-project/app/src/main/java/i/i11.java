package i;

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i11 extends j11 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ j11 f6955;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final transient int f6956;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final transient int f6957;

    public i11(j11 j11Var, int i2, int i3) {
        this.f6955 = j11Var;
        this.f6957 = i2;
        this.f6956 = i3;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        y21.m9976(i2, this.f6956);
        return this.f6955.get(i2 + this.f6957);
    }

    @Override // i.j11, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // i.j11, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // i.j11, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i2) {
        return listIterator(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6956;
    }

    @Override // i.j11, i.f11
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // i.j11, java.util.List
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final j11 subList(int i2, int i3) {
        y21.m9978(i2, i3, this.f6956);
        int i4 = this.f6957;
        return this.f6955.subList(i2 + i4, i3 + i4);
    }

    @Override // i.f11
    /* renamed from: ۦۖ۠ */
    public final int mo5246() {
        return this.f6955.mo5246() + this.f6957;
    }

    @Override // i.f11
    /* renamed from: ۦۖۡ */
    public final boolean mo5247() {
        return true;
    }

    @Override // i.f11
    /* renamed from: ۦۖۢ */
    public final int mo5248() {
        return this.f6955.mo5246() + this.f6957 + this.f6956;
    }

    @Override // i.f11
    /* renamed from: ۦۖ۬ */
    public final Object[] mo5251() {
        return this.f6955.mo5251();
    }
}
