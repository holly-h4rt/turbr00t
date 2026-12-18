package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yn1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f16898;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f16899;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f16900;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Object[] f16901;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public long[] f16902 = rb2.f12851;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Object[] f16903;

    public yn1(int i2) {
        Object[] objArr = qe3.f12285;
        this.f16901 = objArr;
        this.f16903 = objArr;
        if (i2 >= 0) {
            m10160(i2 == 7 ? 8 : i2 + ((i2 - 1) / 7));
        } else {
            jk.m6316("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yn1) {
            yn1 yn1Var = (yn1) obj;
            if (yn1Var.f16898 == this.f16898) {
                Object[] objArr = this.f16901;
                Object[] objArr2 = this.f16903;
                long[] jArr = this.f16902;
                int length = jArr.length - 2;
                if (length < 0) {
                    return true;
                }
                int i2 = 0;
                loop0: while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                int i5 = (i2 << 3) + i4;
                                Object obj2 = objArr[i5];
                                Object obj3 = objArr2[i5];
                                if (obj3 == null) {
                                    if (yn1Var.m10163(obj2) != null || !yn1Var.m10162(obj2)) {
                                        break loop0;
                                    }
                                } else {
                                    if (!obj3.equals(yn1Var.m10163(obj2))) {
                                        break loop0;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            return true;
                        }
                    }
                    if (i2 == length) {
                        return true;
                    }
                    i2++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Object[] objArr = this.f16901;
        Object[] objArr2 = this.f16903;
        long[] jArr = this.f16902;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        int i6 = (i2 << 3) + i5;
                        Object obj = objArr[i6];
                        Object obj2 = objArr2[i6];
                        i3 += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    break;
                }
            }
            if (i2 == length) {
                break;
            }
            i2++;
        }
        return i3;
    }

    public final String toString() {
        if (this.f16898 == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f16901;
        Object[] objArr2 = this.f16903;
        long[] jArr = this.f16902;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
                            i3++;
                            if (i3 < this.f16898) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10160(int i2) {
        int i3;
        long[] jArr;
        Object[] objArr = qe3.f12285;
        if (i2 > 0) {
            long[] jArr2 = rb2.f12851;
            i3 = Math.max(7, i2 > 0 ? (-1) >>> Integer.numberOfLeadingZeros(i2) : 0);
        } else {
            i3 = 0;
        }
        this.f16900 = i3;
        if (i3 == 0) {
            jArr = rb2.f12851;
        } else {
            int i4 = ((i3 + 15) & (-8)) >> 3;
            long[] jArr3 = new long[i4];
            Arrays.fill(jArr3, 0, i4, -9187201950435737472L);
            int i5 = i3 >> 3;
            long j = 255 << ((i3 & 7) << 3);
            jArr3[i5] = (jArr3[i5] & (~j)) | j;
            jArr = jArr3;
        }
        this.f16902 = jArr;
        int i6 = this.f16900;
        long[] jArr4 = rb2.f12851;
        this.f16899 = (i6 == 7 ? 6 : i6 - (i6 / 8)) - this.f16898;
        this.f16901 = i3 == 0 ? objArr : new Object[i3];
        if (i3 != 0) {
            objArr = new Object[i3];
        }
        this.f16903 = objArr;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m10161(int i2) {
        int i3 = this.f16900;
        int i4 = i2 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.f16902;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i4 + (Long.numberOfTrailingZeros(j2) >> 3)) & i3;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        r10 = -1;
     */
    /* JADX WARN: Type inference failed for: r13v2, types: [int, boolean] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10162(Object obj) {
        int i2;
        int i3 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = hashCode ^ (hashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f16900;
        int i7 = i4 >>> 7;
        loop0: while (true) {
            int i8 = i7 & i6;
            long[] jArr = this.f16902;
            int i9 = i8 >> 3;
            int i10 = (i8 & 7) << 3;
            long j = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j2 = (i5 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + i8) & i6;
                if (y21.m9980(this.f16901[i2], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i3 += 8;
            i7 = i8 + i3;
        }
        return (~i2) >>> 31;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        r10 = -1;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10163(Object obj) {
        int i2;
        int i3 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = hashCode ^ (hashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f16900;
        int i7 = i4 >>> 7;
        loop0: while (true) {
            int i8 = i7 & i6;
            long[] jArr = this.f16902;
            int i9 = i8 >> 3;
            int i10 = (i8 & 7) << 3;
            long j = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j2 = (i5 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + i8) & i6;
                if (y21.m9980(this.f16901[i2], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i3 += 8;
            i7 = i8 + i3;
        }
        if (i2 >= 0) {
            return this.f16903[i2];
        }
        return null;
    }
}
