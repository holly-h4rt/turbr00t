package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rb1 implements Cloneable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public /* synthetic */ boolean f12847;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ long[] f12848;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public /* synthetic */ int f12849;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ Object[] f12850;

    public rb1() {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 80;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (80 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 8;
        this.f12848 = new long[i5];
        this.f12850 = new Object[i5];
    }

    public final String toString() {
        if (m8801() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f12849 * 28);
        sb.append('{');
        int i2 = this.f12849;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(m8797(i3));
            sb.append('=');
            Object m8799 = m8799(i3);
            if (m8799 != sb) {
                sb.append(m8799);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Object m8796(long j) {
        Object obj;
        int m8493 = qe3.m8493(this.f12848, this.f12849, j);
        if (m8493 < 0 || (obj = this.f12850[m8493]) == ji.f7830) {
            return -1L;
        }
        return obj;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final long m8797(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f12849)) {
            jk.m6316(f30.m5276(i2, "Expected index to be within 0..size()-1, but was "));
            return 0L;
        }
        if (this.f12847) {
            long[] jArr = this.f12848;
            Object[] objArr = this.f12850;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != ji.f7830) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f12847 = false;
            this.f12849 = i4;
        }
        return this.f12848[i2];
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Object m8798(long j) {
        Object obj;
        int m8493 = qe3.m8493(this.f12848, this.f12849, j);
        if (m8493 < 0 || (obj = this.f12850[m8493]) == ji.f7830) {
            return null;
        }
        return obj;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final Object m8799(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f12849)) {
            jk.m6316(f30.m5276(i2, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        if (this.f12847) {
            long[] jArr = this.f12848;
            Object[] objArr = this.f12850;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != ji.f7830) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f12847 = false;
            this.f12849 = i4;
        }
        return this.f12850[i2];
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m8800(long j, Object obj) {
        Object obj2 = ji.f7830;
        int m8493 = qe3.m8493(this.f12848, this.f12849, j);
        if (m8493 >= 0) {
            this.f12850[m8493] = obj;
            return;
        }
        int i2 = ~m8493;
        int i3 = this.f12849;
        if (i2 < i3) {
            Object[] objArr = this.f12850;
            if (objArr[i2] == obj2) {
                this.f12848[i2] = j;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f12847) {
            long[] jArr = this.f12848;
            if (i3 >= jArr.length) {
                Object[] objArr2 = this.f12850;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj3 = objArr2[i5];
                    if (obj3 != obj2) {
                        if (i5 != i4) {
                            jArr[i4] = jArr[i5];
                            objArr2[i4] = obj3;
                            objArr2[i5] = null;
                        }
                        i4++;
                    }
                }
                this.f12847 = false;
                this.f12849 = i4;
                i2 = ~qe3.m8493(this.f12848, i4, j);
            }
        }
        int i6 = this.f12849;
        if (i6 >= this.f12848.length) {
            int i7 = (i6 + 1) << 3;
            int i8 = 4;
            while (true) {
                if (i8 >= 32) {
                    break;
                }
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
                i8++;
            }
            int i10 = i7 / 8;
            this.f12848 = Arrays.copyOf(this.f12848, i10);
            this.f12850 = Arrays.copyOf(this.f12850, i10);
        }
        int i11 = this.f12849 - i2;
        if (i11 != 0) {
            long[] jArr2 = this.f12848;
            int i12 = i2 + 1;
            jArr2.getClass();
            System.arraycopy(jArr2, i2, jArr2, i12, i11);
            Object[] objArr3 = this.f12850;
            ja.m6208(objArr3, objArr3, i12, i2, this.f12849);
        }
        this.f12848[i2] = j;
        this.f12850[i2] = obj;
        this.f12849++;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int m8801() {
        if (this.f12847) {
            int i2 = this.f12849;
            long[] jArr = this.f12848;
            Object[] objArr = this.f12850;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != ji.f7830) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f12847 = false;
            this.f12849 = i3;
        }
        return this.f12849;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8802() {
        int i2 = this.f12849;
        Object[] objArr = this.f12850;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.f12849 = 0;
        this.f12847 = false;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8803(long j, Long l) {
        int i2 = this.f12849;
        if (i2 != 0 && j <= this.f12848[i2 - 1]) {
            m8800(j, l);
            return;
        }
        if (this.f12847) {
            long[] jArr = this.f12848;
            if (i2 >= jArr.length) {
                Object[] objArr = this.f12850;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj = objArr[i4];
                    if (obj != ji.f7830) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                this.f12847 = false;
                this.f12849 = i3;
                i2 = i3;
            }
        }
        if (i2 >= this.f12848.length) {
            int i5 = (i2 + 1) << 3;
            int i6 = 4;
            while (true) {
                if (i6 >= 32) {
                    break;
                }
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
            int i8 = i5 / 8;
            this.f12848 = Arrays.copyOf(this.f12848, i8);
            this.f12850 = Arrays.copyOf(this.f12850, i8);
        }
        this.f12848[i2] = j;
        this.f12850[i2] = l;
        this.f12849 = i2 + 1;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final rb1 clone() {
        Object clone = super.clone();
        clone.getClass();
        rb1 rb1Var = (rb1) clone;
        rb1Var.f12848 = (long[]) this.f12848.clone();
        rb1Var.f12850 = (Object[]) this.f12850.clone();
        return rb1Var;
    }
}
