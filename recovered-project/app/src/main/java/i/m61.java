package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m61 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final m61 f9445;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.m61] */
    static {
        int[] iArr = tp.f14211;
        f9445 = new Object();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0137, code lost:
    
        if (r7 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x013d, code lost:
    
        return java.util.Arrays.copyOfRange(r2, 0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x013e, code lost:
    
        r7.f11735 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0144, code lost:
    
        return r7.m8217();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f5, code lost:
    
        throw new java.lang.IllegalArgumentException("Broken surrogate pair: first char 0x" + java.lang.Integer.toHexString(r5) + ", second 0x" + java.lang.Integer.toHexString(r8) + "; illegal combination");
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012b A[SYNTHETIC] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m7173(String str) {
        int charAt;
        int i2;
        int i3;
        int i4;
        int length = str.length();
        int min = Math.min(Math.max(24, length + 6 + (length >> 1)), 32000);
        byte[] bArr = new byte[min];
        int i5 = 0;
        int i6 = 0;
        pl plVar = null;
        loop0: while (true) {
            if (i5 >= length) {
                break;
            }
            int i7 = i5 + 1;
            charAt = str.charAt(i5);
            while (charAt <= 127) {
                if (i6 >= min) {
                    if (plVar == null) {
                        plVar = new pl(bArr, i6);
                    }
                    plVar.m8221();
                    byte[] bArr2 = plVar.f11736;
                    bArr = bArr2;
                    min = bArr2.length;
                    i6 = 0;
                }
                int i8 = i6 + 1;
                bArr[i6] = (byte) charAt;
                if (i7 >= length) {
                    i6 = i8;
                    break loop0;
                }
                char charAt2 = str.charAt(i7);
                i7++;
                charAt = charAt2;
                i6 = i8;
            }
            if (plVar == null) {
                plVar = new pl(bArr, i6);
            }
            if (i6 >= min) {
                plVar.m8221();
                bArr = plVar.f11736;
                min = bArr.length;
                i6 = 0;
            }
            if (charAt >= 2048) {
                if (charAt >= 55296 && charAt <= 57343) {
                    if (charAt > 56319 || i7 >= length) {
                        break;
                    }
                    int i9 = i7 + 1;
                    char charAt3 = str.charAt(i7);
                    if (charAt3 >= 56320 && charAt3 <= 57343) {
                        charAt = ((charAt - 55296) << 10) + 65536 + (charAt3 - 56320);
                        if (charAt > 1114111) {
                            break;
                        }
                        int i10 = i6 + 1;
                        bArr[i6] = (byte) ((charAt >> 18) | 240);
                        if (i10 >= min) {
                            plVar.m8221();
                            bArr = plVar.f11736;
                            min = bArr.length;
                            i10 = 0;
                        }
                        int i11 = i10 + 1;
                        bArr[i10] = (byte) (((charAt >> 12) & 63) | 128);
                        if (i11 >= min) {
                            plVar.m8221();
                            bArr = plVar.f11736;
                            min = bArr.length;
                            i11 = 0;
                        }
                        i3 = i11 + 1;
                        bArr[i11] = (byte) (((charAt >> 6) & 63) | 128);
                        i4 = charAt;
                        i5 = i9;
                        if (i3 < min) {
                            plVar.m8221();
                            byte[] bArr3 = plVar.f11736;
                            bArr = bArr3;
                            min = bArr3.length;
                            i3 = 0;
                        }
                        bArr[i3] = (byte) ((i4 & 63) | 128);
                        i6 = i3 + 1;
                    } else {
                        break;
                    }
                } else {
                    int i12 = i6 + 1;
                    bArr[i6] = (byte) ((charAt >> 12) | 224);
                    if (i12 >= min) {
                        plVar.m8221();
                        bArr = plVar.f11736;
                        min = bArr.length;
                        i12 = 0;
                    }
                    bArr[i12] = (byte) (((charAt >> 6) & 63) | 128);
                    i2 = i12 + 1;
                }
            } else {
                i2 = i6 + 1;
                bArr[i6] = (byte) ((charAt >> 6) | 192);
            }
            i4 = charAt;
            i5 = i7;
            i3 = i2;
            if (i3 < min) {
            }
            bArr[i3] = (byte) ((i4 & 63) | 128);
            i6 = i3 + 1;
        }
        jk.m6316(pw2.m8272(charAt));
        return null;
    }
}
