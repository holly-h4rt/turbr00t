package i;

import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sl {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f13514;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f13515;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f13516;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public String[] f13517;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f13518;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f13519;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int[] f13520;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f13521;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f13522;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f13523;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f13524;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f13525;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final AtomicReference f13526;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final sl f13527;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f13528;

    public sl(int i2) {
        this.f13527 = null;
        this.f13516 = 0;
        this.f13518 = true;
        this.f13528 = i2;
        this.f13521 = false;
        this.f13519 = true;
        this.f13526 = new AtomicReference(new rl(64, 4, new int[512], new String[128], 448, 512));
    }

    public sl(sl slVar, int i2, rl rlVar, boolean z, boolean z2) {
        this.f13527 = slVar;
        this.f13528 = i2;
        this.f13521 = z;
        this.f13519 = z2;
        this.f13526 = null;
        this.f13516 = rlVar.f12955;
        int i3 = rlVar.f12956;
        this.f13524 = i3;
        int i4 = i3 << 2;
        this.f13525 = i4;
        this.f13522 = i4 + (i4 >> 1);
        this.f13523 = rlVar.f12957;
        this.f13520 = rlVar.f12953;
        this.f13517 = rlVar.f12951;
        this.f13514 = rlVar.f12952;
        this.f13515 = rlVar.f12954;
        this.f13518 = true;
    }

    public final String toString() {
        int i2 = this.f13525;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 3; i5 < i2; i5 += 4) {
            if (this.f13520[i5] != 0) {
                i4++;
            }
        }
        int i6 = this.f13522;
        int i7 = 0;
        for (int i8 = this.f13525 + 3; i8 < i6; i8 += 4) {
            if (this.f13520[i8] != 0) {
                i7++;
            }
        }
        int i9 = this.f13522 + 3;
        int i10 = this.f13524 + i9;
        int i11 = 0;
        while (i9 < i10) {
            if (this.f13520[i9] != 0) {
                i11++;
            }
            i9 += 4;
        }
        int m9172 = (this.f13514 - m9172()) >> 2;
        int i12 = this.f13524 << 3;
        for (int i13 = 3; i13 < i12; i13 += 4) {
            if (this.f13520[i13] != 0) {
                i3++;
            }
        }
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", sl.class.getName(), Integer.valueOf(this.f13516), Integer.valueOf(this.f13524), Integer.valueOf(i4), Integer.valueOf(i7), Integer.valueOf(i11), Integer.valueOf(m9172), Integer.valueOf(i4 + i7 + i11 + m9172), Integer.valueOf(i3));
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String m9166(int i2, int[] iArr) {
        if (i2 < 4) {
            return i2 != 1 ? i2 != 2 ? i2 != 3 ? "" : m9169(iArr[0], iArr[1], iArr[2]) : m9168(iArr[0], iArr[1]) : m9174(iArr[0]);
        }
        int m9173 = m9173(i2, iArr);
        int m9178 = m9178(m9173);
        int[] iArr2 = this.f13520;
        int i3 = iArr2[m9178 + 3];
        if (m9173 == iArr2[m9178] && i3 == i2 && m9170(i2, iArr2[m9178 + 1], iArr)) {
            return this.f13517[m9178 >> 2];
        }
        if (i3 != 0) {
            int i4 = this.f13525 + ((m9178 >> 3) << 2);
            int i5 = iArr2[i4 + 3];
            if (m9173 == iArr2[i4] && i5 == i2 && m9170(i2, iArr2[i4 + 1], iArr)) {
                return this.f13517[i4 >> 2];
            }
            int i6 = this.f13522;
            int i7 = this.f13523;
            int i8 = i6 + ((m9178 >> (i7 + 2)) << i7);
            int[] iArr3 = this.f13520;
            int i9 = (1 << i7) + i8;
            while (true) {
                if (i8 < i9) {
                    int i10 = iArr3[i8 + 3];
                    if (m9173 == iArr3[i8] && i2 == i10 && m9170(i2, iArr3[i8 + 1], iArr)) {
                        return this.f13517[i8 >> 2];
                    }
                    if (i10 == 0) {
                        break;
                    }
                    i8 += 4;
                } else {
                    for (int m9172 = m9172(); m9172 < this.f13514; m9172 += 4) {
                        if (m9173 == iArr3[m9172] && i2 == iArr3[m9172 + 3] && m9170(i2, iArr3[m9172 + 1], iArr)) {
                            return this.f13517[m9172 >> 2];
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m9167(boolean z) {
        this.f13516 = 0;
        this.f13514 = m9172();
        this.f13515 = this.f13524 << 3;
        if (z) {
            Arrays.fill(this.f13520, 0);
            Arrays.fill(this.f13517, (Object) null);
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final String m9168(int i2, int i3) {
        int m9178 = m9178(m9175(i2, i3));
        int[] iArr = this.f13520;
        int i4 = iArr[m9178 + 3];
        if (i4 == 2) {
            if (i2 == iArr[m9178] && i3 == iArr[m9178 + 1]) {
                return this.f13517[m9178 >> 2];
            }
        } else if (i4 == 0) {
            return null;
        }
        int i5 = this.f13525 + ((m9178 >> 3) << 2);
        int i6 = iArr[i5 + 3];
        if (i6 == 2) {
            if (i2 == iArr[i5] && i3 == iArr[i5 + 1]) {
                return this.f13517[i5 >> 2];
            }
        } else if (i6 == 0) {
            return null;
        }
        int i7 = this.f13522;
        int i8 = this.f13523;
        int i9 = i7 + ((m9178 >> (i8 + 2)) << i8);
        int i10 = (1 << i8) + i9;
        while (i9 < i10) {
            int i11 = iArr[i9 + 3];
            if (i2 == iArr[i9] && i3 == iArr[i9 + 1] && 2 == i11) {
                return this.f13517[i9 >> 2];
            }
            if (i11 == 0) {
                return null;
            }
            i9 += 4;
        }
        for (int m9172 = m9172(); m9172 < this.f13514; m9172 += 4) {
            if (i2 == iArr[m9172] && i3 == iArr[m9172 + 1] && 2 == iArr[m9172 + 3]) {
                return this.f13517[m9172 >> 2];
            }
        }
        return null;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final String m9169(int i2, int i3, int i4) {
        int m9178 = m9178(m9176(i2, i3, i4));
        int[] iArr = this.f13520;
        int i5 = iArr[m9178 + 3];
        if (i5 == 3) {
            if (i2 == iArr[m9178] && iArr[m9178 + 1] == i3 && iArr[m9178 + 2] == i4) {
                return this.f13517[m9178 >> 2];
            }
        } else if (i5 == 0) {
            return null;
        }
        int i6 = this.f13525 + ((m9178 >> 3) << 2);
        int i7 = iArr[i6 + 3];
        if (i7 == 3) {
            if (i2 == iArr[i6] && iArr[i6 + 1] == i3 && iArr[i6 + 2] == i4) {
                return this.f13517[i6 >> 2];
            }
        } else if (i7 == 0) {
            return null;
        }
        int i8 = this.f13522;
        int i9 = this.f13523;
        int i10 = i8 + ((m9178 >> (i9 + 2)) << i9);
        int i11 = (1 << i9) + i10;
        while (i10 < i11) {
            int i12 = iArr[i10 + 3];
            if (i2 == iArr[i10] && i3 == iArr[i10 + 1] && i4 == iArr[i10 + 2] && 3 == i12) {
                return this.f13517[i10 >> 2];
            }
            if (i12 == 0) {
                return null;
            }
            i10 += 4;
        }
        for (int m9172 = m9172(); m9172 < this.f13514; m9172 += 4) {
            if (i2 == iArr[m9172] && i3 == iArr[m9172 + 1] && i4 == iArr[m9172 + 2] && 3 == iArr[m9172 + 3]) {
                return this.f13517[m9172 >> 2];
            }
        }
        return null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m9170(int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr2 = this.f13520;
        switch (i2) {
            case 4:
                i4 = 0;
                int i8 = i4 + 1;
                int i9 = i3 + 1;
                if (iArr[i4] == iArr2[i3]) {
                    int i10 = i4 + 2;
                    int i11 = i3 + 2;
                    if (iArr[i8] == iArr2[i9]) {
                        int i12 = i4 + 3;
                        int i13 = i3 + 3;
                        if (iArr[i10] == iArr2[i11] && iArr[i12] == iArr2[i13]) {
                            return true;
                        }
                    }
                }
                return false;
            case 5:
                i5 = 0;
                i4 = i5 + 1;
                int i14 = i3 + 1;
                if (iArr[i5] == iArr2[i3]) {
                    i3 = i14;
                    int i82 = i4 + 1;
                    int i92 = i3 + 1;
                    if (iArr[i4] == iArr2[i3]) {
                    }
                }
                return false;
            case 6:
                i6 = 0;
                i5 = i6 + 1;
                int i15 = i3 + 1;
                if (iArr[i6] == iArr2[i3]) {
                    i3 = i15;
                    i4 = i5 + 1;
                    int i142 = i3 + 1;
                    if (iArr[i5] == iArr2[i3]) {
                    }
                }
                return false;
            case 7:
                i7 = 0;
                i6 = i7 + 1;
                int i16 = i3 + 1;
                if (iArr[i7] == iArr2[i3]) {
                    i3 = i16;
                    i5 = i6 + 1;
                    int i152 = i3 + 1;
                    if (iArr[i6] == iArr2[i3]) {
                    }
                }
                return false;
            case 8:
                int i17 = i3 + 1;
                if (iArr[0] == iArr2[i3]) {
                    i3 = i17;
                    i7 = 1;
                    i6 = i7 + 1;
                    int i162 = i3 + 1;
                    if (iArr[i7] == iArr2[i3]) {
                    }
                }
                return false;
            default:
                int i18 = 0;
                while (true) {
                    int i19 = i18 + 1;
                    int i20 = i3 + 1;
                    if (iArr[i18] != this.f13520[i3]) {
                        break;
                    } else {
                        if (i19 >= i2) {
                            return true;
                        }
                        i18 = i19;
                        i3 = i20;
                    }
                }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String m9171(String str, int[] iArr, int i2) {
        int m9177;
        if (this.f13518) {
            if (this.f13527 == null) {
                jk.m6318(this.f13516 == 0 ? "Internal error: Cannot add names to Root symbol table" : "Internal error: Cannot add names to Placeholder symbol table");
                return null;
            }
            int[] iArr2 = this.f13520;
            this.f13520 = Arrays.copyOf(iArr2, iArr2.length);
            String[] strArr = this.f13517;
            this.f13517 = (String[]) Arrays.copyOf(strArr, strArr.length);
            this.f13518 = false;
        }
        if (this.f13521) {
            str = u21.f14394.m9443(str);
        }
        if (i2 == 1) {
            int i3 = iArr[0] ^ this.f13528;
            int i4 = i3 + (i3 >>> 16);
            int i5 = i4 ^ (i4 << 3);
            m9177 = m9177(i5 + (i5 >>> 12));
            int[] iArr3 = this.f13520;
            iArr3[m9177] = iArr[0];
            iArr3[m9177 + 3] = 1;
        } else if (i2 == 2) {
            m9177 = m9177(m9175(iArr[0], iArr[1]));
            int[] iArr4 = this.f13520;
            iArr4[m9177] = iArr[0];
            iArr4[m9177 + 1] = iArr[1];
            iArr4[m9177 + 3] = 2;
        } else if (i2 != 3) {
            int m9173 = m9173(i2, iArr);
            m9177 = m9177(m9173);
            int[] iArr5 = this.f13520;
            iArr5[m9177] = m9173;
            int i6 = this.f13515;
            int i7 = i6 + i2;
            int length = iArr5.length;
            if (i7 > length) {
                iArr5 = Arrays.copyOf(this.f13520, Math.max(i7 - length, Math.min(4096, this.f13524)) + this.f13520.length);
                this.f13520 = iArr5;
            }
            System.arraycopy(iArr, 0, iArr5, i6, i2);
            this.f13515 += i2;
            int[] iArr6 = this.f13520;
            iArr6[m9177 + 1] = i6;
            iArr6[m9177 + 3] = i2;
        } else {
            m9177 = m9177(m9176(iArr[0], iArr[1], iArr[2]));
            int[] iArr7 = this.f13520;
            iArr7[m9177] = iArr[0];
            iArr7[m9177 + 1] = iArr[1];
            iArr7[m9177 + 2] = iArr[2];
            iArr7[m9177 + 3] = 3;
        }
        this.f13517[m9177 >> 2] = str;
        this.f13516++;
        return str;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m9172() {
        int i2 = this.f13524;
        return (i2 << 3) - i2;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int m9173(int i2, int[] iArr) {
        if (i2 < 4) {
            jk.m6316("qlen is too short, needs to be at least 4");
            return 0;
        }
        int i3 = this.f13528 ^ iArr[0];
        int i4 = i3 + (i3 >>> 9) + iArr[1];
        int i5 = ((i4 + (i4 >>> 15)) * 33) ^ iArr[2];
        int i6 = i5 + (i5 >>> 4);
        for (int i7 = 3; i7 < i2; i7++) {
            int i8 = iArr[i7];
            i6 += i8 ^ (i8 >> 21);
        }
        int i9 = i6 * 65599;
        int i10 = i9 + (i9 >>> 19);
        return i10 ^ (i10 << 5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x003e, code lost:
    
        if (r4 != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0024, code lost:
    
        if (r2 != 0) goto L8;
     */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m9174(int i2) {
        int i3 = this.f13528 ^ i2;
        int i4 = i3 + (i3 >>> 16);
        int i5 = i4 ^ (i4 << 3);
        int m9178 = m9178(i5 + (i5 >>> 12));
        int[] iArr = this.f13520;
        int i6 = iArr[m9178 + 3];
        if (i6 == 1) {
            if (iArr[m9178] == i2) {
                return this.f13517[m9178 >> 2];
            }
        }
        int i7 = this.f13525 + ((m9178 >> 3) << 2);
        int i8 = iArr[i7 + 3];
        if (i8 == 1) {
            if (iArr[i7] == i2) {
                return this.f13517[i7 >> 2];
            }
        }
        int i9 = this.f13522;
        int i10 = this.f13523;
        int i11 = i9 + ((m9178 >> (i10 + 2)) << i10);
        int i12 = (1 << i10) + i11;
        while (true) {
            if (i11 < i12) {
                int i13 = iArr[i11 + 3];
                if (i2 == iArr[i11] && 1 == i13) {
                    return this.f13517[i11 >> 2];
                }
                if (i13 == 0) {
                    break;
                }
                i11 += 4;
            } else {
                for (int m9172 = m9172(); m9172 < this.f13514; m9172 += 4) {
                    if (i2 == iArr[m9172] && 1 == iArr[m9172 + 3]) {
                        return this.f13517[m9172 >> 2];
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int m9175(int i2, int i3) {
        int i4 = i2 + (i2 >>> 15);
        int i5 = this.f13528;
        int i6 = i5 ^ ((i3 * 33) + (i4 ^ (i4 >>> 9)));
        int i7 = i6 + (i6 >>> 16);
        int i8 = i7 ^ (i7 >>> 4);
        return i8 + (i8 << 3);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int m9176(int i2, int i3, int i4) {
        int i5 = this.f13528 ^ i2;
        int i6 = (((i5 + (i5 >>> 9)) * 31) + i3) * 33;
        int i7 = (i6 + (i6 >>> 15)) ^ i4;
        int i8 = i7 + (i7 >>> 4);
        int i9 = i8 + (i8 >>> 15);
        return i9 ^ (i9 << 9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        if (r3 <= (r9.f13524 * 0.8d)) goto L10;
     */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m9177(int i2) {
        int m9178 = m9178(i2);
        int[] iArr = this.f13520;
        if (iArr[m9178 + 3] == 0) {
            return m9178;
        }
        if (this.f13516 > (this.f13524 >> 1)) {
            int m9172 = (this.f13514 - m9172()) >> 2;
            int i3 = this.f13516;
            if (m9172 <= ((i3 + 1) >> 7)) {
            }
            return m9179(i2);
        }
        int i4 = this.f13525 + ((m9178 >> 3) << 2);
        if (iArr[i4 + 3] == 0) {
            return i4;
        }
        int i5 = this.f13522;
        int i6 = this.f13523;
        int i7 = i5 + ((m9178 >> (i6 + 2)) << i6);
        int i8 = (1 << i6) + i7;
        for (int i9 = i7; i9 < i8; i9 += 4) {
            if (iArr[i9 + 3] == 0) {
                return i9;
            }
        }
        int i10 = this.f13514;
        int i11 = i10 + 4;
        this.f13514 = i11;
        int i12 = this.f13524;
        if (i11 < (i12 << 3)) {
            return i10;
        }
        if (this.f13519 && i12 > 1024) {
            StringBuilder sb = new StringBuilder("Spill-over slots in symbol table with ");
            sb.append(this.f13516);
            sb.append(" entries, hash area of ");
            sb.append(this.f13524);
            sb.append(" slots is now full (all ");
            throw new IOException(vs1.m9731(sb, this.f13524 >> 3, " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`"));
        }
        return m9179(i2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m9178(int i2) {
        return ((this.f13524 - 1) & i2) << 2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m9179(int i2) {
        this.f13518 = false;
        int[] iArr = this.f13520;
        String[] strArr = this.f13517;
        int i3 = this.f13524;
        int i4 = this.f13516;
        int i5 = i3 << 1;
        int i6 = this.f13514;
        if (i5 > 65536) {
            m9167(true);
        } else {
            int i7 = i3 << 3;
            this.f13520 = new int[iArr.length + i7];
            this.f13524 = i5;
            this.f13525 = i7;
            this.f13522 = i7 + (i7 >> 1);
            int i8 = i5 >> 2;
            this.f13523 = i8 < 64 ? 4 : i8 <= 256 ? 5 : i8 <= 1024 ? 6 : 7;
            this.f13517 = new String[strArr.length << 1];
            m9167(false);
            int[] iArr2 = new int[16];
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10 += 4) {
                int i11 = iArr[i10 + 3];
                if (i11 != 0) {
                    i9++;
                    String str = strArr[i10 >> 2];
                    if (i11 == 1) {
                        iArr2[0] = iArr[i10];
                        m9171(str, iArr2, 1);
                    } else if (i11 == 2) {
                        iArr2[0] = iArr[i10];
                        iArr2[1] = iArr[i10 + 1];
                        m9171(str, iArr2, 2);
                    } else if (i11 != 3) {
                        if (i11 > iArr2.length) {
                            iArr2 = new int[i11];
                        }
                        System.arraycopy(iArr, iArr[i10 + 1], iArr2, 0, i11);
                        m9171(str, iArr2, i11);
                    } else {
                        iArr2[0] = iArr[i10];
                        iArr2[1] = iArr[i10 + 1];
                        iArr2[2] = iArr[i10 + 2];
                        m9171(str, iArr2, 3);
                    }
                }
            }
            if (i9 != i4) {
                jk.m6318(vs1.m9735(i4, i9, "Internal error: Failed rehash(), old count=", ", copyCount="));
                return 0;
            }
        }
        int m9178 = m9178(i2);
        int[] iArr3 = this.f13520;
        if (iArr3[m9178 + 3] == 0) {
            return m9178;
        }
        int i12 = this.f13525 + ((m9178 >> 3) << 2);
        if (iArr3[i12 + 3] == 0) {
            return i12;
        }
        int i13 = this.f13522;
        int i14 = this.f13523;
        int i15 = i13 + ((m9178 >> (i14 + 2)) << i14);
        int i16 = (1 << i14) + i15;
        for (int i17 = i15; i17 < i16; i17 += 4) {
            if (iArr3[i17 + 3] == 0) {
                return i17;
            }
        }
        int i18 = this.f13514;
        this.f13514 = i18 + 4;
        return i18;
    }
}
