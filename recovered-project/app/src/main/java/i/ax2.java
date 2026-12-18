package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ax2 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final ax2 f2893 = new ax2(0, new int[0], new Object[0], false);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f2894;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f2895 = -1;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int[] f2896;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f2897;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Object[] f2898;

    public ax2(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.f2897 = i2;
        this.f2896 = iArr;
        this.f2898 = objArr;
        this.f2894 = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ax2)) {
            ax2 ax2Var = (ax2) obj;
            int i2 = this.f2897;
            if (i2 == ax2Var.f2897) {
                int[] iArr = this.f2896;
                int[] iArr2 = ax2Var.f2896;
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        Object[] objArr = this.f2898;
                        Object[] objArr2 = ax2Var.f2898;
                        int i4 = this.f2897;
                        for (int i5 = 0; i5 < i4; i5++) {
                            if (objArr[i5].equals(objArr2[i5])) {
                            }
                        }
                        return true;
                    }
                    if (iArr[i3] != iArr2[i3]) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.f2897;
        int i3 = (i2 + 527) * 31;
        int[] iArr = this.f2896;
        int i4 = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i2; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = (i3 + i5) * 31;
        Object[] objArr = this.f2898;
        int i8 = this.f2897;
        for (int i9 = 0; i9 < i8; i9++) {
            i4 = (i4 * 31) + objArr[i9].hashCode();
        }
        return i7 + i4;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m3562(mz mzVar) {
        if (this.f2897 != 0) {
            mzVar.getClass();
            hr hrVar = (hr) mzVar.f9939;
            for (int i2 = 0; i2 < this.f2897; i2++) {
                int i3 = this.f2896[i2];
                Object obj = this.f2898[i2];
                int i4 = i3 >>> 3;
                int i5 = i3 & 7;
                if (i5 == 0) {
                    hrVar.m5911(i4, ((Long) obj).longValue());
                } else if (i5 == 1) {
                    hrVar.m5919(i4, ((Long) obj).longValue());
                } else if (i5 == 2) {
                    hrVar.m5902(i4, (yl) obj);
                } else if (i5 == 3) {
                    hrVar.O(i4, 3);
                    ((ax2) obj).m3562(mzVar);
                    hrVar.O(i4, 4);
                } else {
                    if (i5 != 5) {
                        jw0.m6359(c31.m3905());
                        return;
                    }
                    hrVar.m5896(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m3563() {
        int m5894;
        int m5892;
        int m58942;
        int i2 = this.f2895;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f2897; i4++) {
            int i5 = this.f2896[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 0) {
                if (i7 == 1) {
                    ((Long) this.f2898[i4]).getClass();
                    m58942 = hr.m5894(i6) + 8;
                } else if (i7 == 2) {
                    m58942 = hr.m5890(i6, (yl) this.f2898[i4]);
                } else if (i7 == 3) {
                    m5894 = hr.m5894(i6) << 1;
                    m5892 = ((ax2) this.f2898[i4]).m3563();
                } else {
                    if (i7 != 5) {
                        throw new IllegalStateException(c31.m3905());
                    }
                    ((Integer) this.f2898[i4]).getClass();
                    m58942 = hr.m5894(i6) + 4;
                }
                i3 = m58942 + i3;
            } else {
                long longValue = ((Long) this.f2898[i4]).longValue();
                m5894 = hr.m5894(i6);
                m5892 = hr.m5892(longValue);
            }
            i3 = m5892 + m5894 + i3;
        }
        this.f2895 = i3;
        return i3;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3564(int i2) {
        int[] iArr = this.f2896;
        if (i2 > iArr.length) {
            int i3 = this.f2897;
            int i4 = (i3 / 2) + i3;
            if (i4 >= i2) {
                i2 = i4;
            }
            if (i2 < 8) {
                i2 = 8;
            }
            this.f2896 = Arrays.copyOf(iArr, i2);
            this.f2898 = Arrays.copyOf(this.f2898, i2);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m3565(int i2, Object obj) {
        if (!this.f2894) {
            throw new UnsupportedOperationException();
        }
        m3564(this.f2897 + 1);
        int[] iArr = this.f2896;
        int i3 = this.f2897;
        iArr[i3] = i2;
        this.f2898[i3] = obj;
        this.f2897 = i3 + 1;
    }
}
