package i;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o42 extends j11 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final o42 f10534 = new o42(new Object[0], 0);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final transient int f10535;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final transient Object[] f10536;

    public o42(Object[] objArr, int i2) {
        this.f10536 = objArr;
        this.f10535 = i2;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        y21.m9976(i2, this.f10535);
        Object obj = this.f10536[i2];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10535;
    }

    @Override // i.j11, i.f11
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // i.f11
    /* renamed from: ۦۖ۠ */
    public final int mo5246() {
        return 0;
    }

    @Override // i.f11
    /* renamed from: ۦۖۡ */
    public final boolean mo5247() {
        return false;
    }

    @Override // i.f11
    /* renamed from: ۦۖۢ */
    public final int mo5248() {
        return this.f10535;
    }

    @Override // i.j11, i.f11
    /* renamed from: ۦۖۨ */
    public final int mo5249(Object[] objArr) {
        Object[] objArr2 = this.f10536;
        int i2 = this.f10535;
        System.arraycopy(objArr2, 0, objArr, 0, i2);
        return i2;
    }

    @Override // i.f11
    /* renamed from: ۦۖ۬ */
    public final Object[] mo5251() {
        return this.f10536;
    }
}
