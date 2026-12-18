package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mg2 implements Cloneable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public /* synthetic */ int[] f9626;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ Object[] f9627;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ int f9628;

    public mg2() {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.f9626 = new int[i5];
        this.f9627 = new Object[i5];
    }

    public final String toString() {
        int i2 = this.f9628;
        if (i2 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i2 * 28);
        sb.append('{');
        int i3 = this.f9628;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(this.f9626[i4]);
            sb.append('=');
            Object m7267 = m7267(i4);
            if (m7267 != this) {
                sb.append(m7267);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Object m7267(int i2) {
        Object[] objArr = this.f9627;
        if (i2 < objArr.length) {
            return objArr[i2];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7268(int i2, Object obj) {
        int m8492 = qe3.m8492(this.f9628, i2, this.f9626);
        if (m8492 >= 0) {
            this.f9627[m8492] = obj;
            return;
        }
        int i3 = ~m8492;
        int i4 = this.f9628;
        if (i3 < i4) {
            Object[] objArr = this.f9627;
            if (objArr[i3] == lt2.f9147) {
                this.f9626[i3] = i2;
                objArr[i3] = obj;
                return;
            }
        }
        if (i4 >= this.f9626.length) {
            int i5 = (i4 + 1) << 2;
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
            int i8 = i5 / 4;
            this.f9626 = Arrays.copyOf(this.f9626, i8);
            this.f9627 = Arrays.copyOf(this.f9627, i8);
        }
        int i9 = this.f9628;
        if (i9 - i3 != 0) {
            int[] iArr = this.f9626;
            int i10 = i3 + 1;
            ja.m6213(i10, i3, iArr, iArr, i9);
            Object[] objArr2 = this.f9627;
            ja.m6208(objArr2, objArr2, i10, i3, this.f9628);
        }
        this.f9626[i3] = i2;
        this.f9627[i3] = obj;
        this.f9628++;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final mg2 clone() {
        Object clone = super.clone();
        clone.getClass();
        mg2 mg2Var = (mg2) clone;
        mg2Var.f9626 = (int[]) this.f9626.clone();
        mg2Var.f9627 = (Object[]) this.f9627.clone();
        return mg2Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7270(int i2, Object obj) {
        int i3 = this.f9628;
        if (i3 != 0 && i2 <= this.f9626[i3 - 1]) {
            m7268(i2, obj);
            return;
        }
        if (i3 >= this.f9626.length) {
            int i4 = (i3 + 1) << 2;
            int i5 = 4;
            while (true) {
                if (i5 >= 32) {
                    break;
                }
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
                i5++;
            }
            int i7 = i4 / 4;
            this.f9626 = Arrays.copyOf(this.f9626, i7);
            this.f9627 = Arrays.copyOf(this.f9627, i7);
        }
        this.f9626[i3] = i2;
        this.f9627[i3] = obj;
        this.f9628 = i3 + 1;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object m7271(int i2) {
        Object obj;
        int m8492 = qe3.m8492(this.f9628, i2, this.f9626);
        if (m8492 < 0 || (obj = this.f9627[m8492]) == lt2.f9147) {
            return null;
        }
        return obj;
    }
}
