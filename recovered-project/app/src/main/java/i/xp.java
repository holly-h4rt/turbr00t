package i;

import java.io.IOException;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xp {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public BitSet f16348;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f16349;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean f16350;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f16351;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String[] f16352;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f16353;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f16354;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f16355;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public vp[] f16356;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f16357;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final AtomicReference f16358;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final xp f16359;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f16360;

    public xp(int i2) {
        this.f16359 = null;
        this.f16360 = i2;
        this.f16351 = true;
        this.f16353 = -1;
        this.f16350 = false;
        this.f16349 = 0;
        this.f16358 = new AtomicReference(new wp(new String[64], new vp[32]));
    }

    public xp(xp xpVar, int i2, int i3, wp wpVar) {
        this.f16359 = xpVar;
        this.f16360 = i3;
        this.f16358 = null;
        this.f16353 = i2;
        this.f16351 = f30.m5286(2, i2);
        String[] strArr = wpVar.f15854;
        this.f16352 = strArr;
        this.f16356 = wpVar.f15851;
        this.f16357 = wpVar.f15853;
        this.f16349 = wpVar.f15852;
        int length = strArr.length;
        this.f16354 = length - (length >> 2);
        this.f16355 = length - 1;
        this.f16350 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005e, code lost:
    
        if (r9 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0060, code lost:
    
        r6 = r6.f15387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
    
        if (r6 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0064, code lost:
    
        r9 = r6.f15388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006a, code lost:
    
        if (r9.length() != r20) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006c, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r9.charAt(r10) != r22[r19 + r10]) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0079, code lost:
    
        if (r10 >= r20) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
    
        if (r9 != null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0081, code lost:
    
        if (r9 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007c, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0080, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0084, code lost:
    
        return r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cc  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m9936(int i2, int i3, int i4, char[] cArr) {
        int i5;
        int i6;
        String[] strArr;
        int max;
        BitSet bitSet;
        int i7 = 1;
        if (i3 < 1) {
            return "";
        }
        if (!this.f16351) {
            return new String(cArr, i2, i3);
        }
        int m9937 = m9937(i4);
        String str = this.f16352[m9937];
        int i8 = 0;
        if (str != null) {
            if (str.length() == i3) {
                int i9 = 0;
                while (str.charAt(i9) == cArr[i2 + i9]) {
                    i9++;
                    if (i9 == i3) {
                        return str;
                    }
                }
            }
            vp vpVar = this.f16356[m9937 >> 1];
            if (vpVar != null) {
                String str2 = vpVar.f15388;
                if (str2.length() == i3) {
                    int i10 = 0;
                    while (str2.charAt(i10) == cArr[i2 + i10]) {
                        i10++;
                        if (i10 >= i3) {
                            break;
                        }
                    }
                }
                str2 = null;
            }
        }
        if (this.f16350) {
            String[] strArr2 = this.f16352;
            this.f16352 = (String[]) Arrays.copyOf(strArr2, strArr2.length);
            vp[] vpVarArr = this.f16356;
            this.f16356 = (vp[]) Arrays.copyOf(vpVarArr, vpVarArr.length);
            this.f16350 = false;
        } else if (this.f16357 >= this.f16354) {
            String[] strArr3 = this.f16352;
            int length = strArr3.length;
            int i11 = length << 1;
            int i12 = this.f16360;
            if (i11 > 65536) {
                this.f16357 = 0;
                this.f16351 = false;
                this.f16352 = new String[64];
                this.f16356 = new vp[32];
                this.f16355 = 63;
                this.f16350 = false;
                i5 = 1;
            } else {
                vp[] vpVarArr2 = this.f16356;
                this.f16352 = new String[i11];
                this.f16356 = new vp[i11 >> 1];
                this.f16355 = i11 - 1;
                this.f16354 = i11 - (i11 >> 2);
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (i13 < length) {
                    String str3 = strArr3[i13];
                    if (str3 != null) {
                        i14++;
                        int length2 = str3.length();
                        int i16 = i12;
                        while (i8 < length2) {
                            i16 = str3.charAt(i8) + (i16 * 33);
                            i8++;
                        }
                        int m99372 = m9937(i16 == 0 ? i7 : i16);
                        String[] strArr4 = this.f16352;
                        if (strArr4[m99372] == null) {
                            strArr4[m99372] = str3;
                        } else {
                            int i17 = m99372 >> 1;
                            i6 = i7;
                            vp[] vpVarArr3 = this.f16356;
                            vp vpVar2 = new vp(str3, vpVarArr3[i17]);
                            vpVarArr3[i17] = vpVar2;
                            i15 = Math.max(i15, vpVar2.f15389);
                            i13++;
                            i7 = i6;
                            i8 = 0;
                        }
                    }
                    i6 = i7;
                    i13++;
                    i7 = i6;
                    i8 = 0;
                }
                i5 = i7;
                int i18 = length >> 1;
                for (int i19 = 0; i19 < i18; i19++) {
                    for (vp vpVar3 = vpVarArr2[i19]; vpVar3 != null; vpVar3 = vpVar3.f15387) {
                        i14++;
                        String str4 = vpVar3.f15388;
                        int length3 = str4.length();
                        int i20 = i12;
                        for (int i21 = 0; i21 < length3; i21++) {
                            i20 = (i20 * 33) + str4.charAt(i21);
                        }
                        if (i20 == 0) {
                            i20 = i5;
                        }
                        int m99373 = m9937(i20);
                        String[] strArr5 = this.f16352;
                        if (strArr5[m99373] == null) {
                            strArr5[m99373] = str4;
                        } else {
                            int i22 = m99373 >> 1;
                            vp[] vpVarArr4 = this.f16356;
                            vp vpVar4 = new vp(str4, vpVarArr4[i22]);
                            vpVarArr4[i22] = vpVar4;
                            i15 = Math.max(i15, vpVar4.f15389);
                        }
                    }
                }
                this.f16349 = i15;
                this.f16348 = null;
                int i23 = this.f16357;
                if (i14 != i23) {
                    throw new IllegalStateException(String.format("Internal error on SymbolTable.rehash(): had %d entries; now have %d", Integer.valueOf(i23), Integer.valueOf(i14)));
                }
            }
            int i24 = i2 + i3;
            for (int i25 = i2; i25 < i24; i25++) {
                i12 = (i12 * 33) + cArr[i25];
            }
            if (i12 == 0) {
                i12 = i5;
            }
            m9937 = m9937(i12);
            String str5 = new String(cArr, i2, i3);
            int i26 = this.f16353;
            int i27 = i5;
            String m9443 = !f30.m5286(i27, i26) ? u21.f14394.m9443(str5) : str5;
            this.f16357 += i27;
            strArr = this.f16352;
            if (strArr[m9937] != null) {
                strArr[m9937] = m9443;
            } else {
                int i28 = m9937 >> 1;
                vp[] vpVarArr5 = this.f16356;
                vp vpVar5 = new vp(m9443, vpVarArr5[i28]);
                int i29 = vpVar5.f15389;
                if (i29 > 150) {
                    BitSet bitSet2 = this.f16348;
                    if (bitSet2 == null) {
                        bitSet = new BitSet();
                        this.f16348 = bitSet;
                    } else if (!bitSet2.get(i28)) {
                        bitSet = this.f16348;
                    } else {
                        if (f30.m5286(3, i26)) {
                            throw new IOException(vs1.m9731(new StringBuilder("Longest collision chain in symbol table (of size "), this.f16357, ") now exceeds maximum, 150 -- suspect a DoS attack based on hash collisions"));
                        }
                        this.f16351 = false;
                        this.f16352[m9937] = m9443;
                        this.f16356[i28] = null;
                        this.f16357 -= i29;
                        max = -1;
                    }
                    bitSet.set(i28);
                    this.f16352[m9937] = m9443;
                    this.f16356[i28] = null;
                    this.f16357 -= i29;
                    max = -1;
                } else {
                    vpVarArr5[i28] = vpVar5;
                    max = Math.max(i29, this.f16349);
                }
                this.f16349 = max;
            }
            return m9443;
        }
        i5 = 1;
        String str52 = new String(cArr, i2, i3);
        int i262 = this.f16353;
        int i272 = i5;
        if (!f30.m5286(i272, i262)) {
        }
        this.f16357 += i272;
        strArr = this.f16352;
        if (strArr[m9937] != null) {
        }
        return m9443;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m9937(int i2) {
        int i3 = i2 + (i2 >>> 15);
        int i4 = i3 ^ (i3 << 7);
        return this.f16355 & (i4 + (i4 >>> 3));
    }
}
