package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qb1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static volatile qb1 f12165;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f12167;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12168;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Object f12166 = new Object();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final float[] f12163 = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f, 1.0E11f, 1.0E12f, 1.0E13f, 1.0E14f, 1.0E15f, 1.0E16f, 1.0E17f, 1.0E18f, 1.0E19f, 1.0E20f, 1.0E21f, 1.0E22f, 1.0E23f, 1.0E24f, 1.0E25f, 1.0E26f, 1.0E27f, 1.0E28f, 1.0E29f, 1.0E30f, 1.0E31f, 1.0E32f, 1.0E33f, 1.0E34f, 1.0E35f, 1.0E36f, 1.0E37f, 1.0E38f};

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final float[] f12164 = {1.0f, 0.1f, 0.01f, 0.001f, 1.0E-4f, 1.0E-5f, 1.0E-6f, 1.0E-7f, 1.0E-8f, 1.0E-9f, 1.0E-10f, 1.0E-11f, 1.0E-12f, 1.0E-13f, 1.0E-14f, 1.0E-15f, 1.0E-16f, 1.0E-17f, 1.0E-18f, 1.0E-19f, 1.0E-20f, 1.0E-21f, 1.0E-22f, 1.0E-23f, 1.0E-24f, 1.0E-25f, 1.0E-26f, 1.0E-27f, 1.0E-28f, 1.0E-29f, 1.0E-30f, 1.0E-31f, 1.0E-32f, 1.0E-33f, 1.0E-34f, 1.0E-35f, 1.0E-36f, 1.0E-37f, 1.0E-38f};

    public /* synthetic */ qb1(int i2, int i3) {
        this.f12168 = i3;
        this.f12167 = i2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static String m8389(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            str = str.substring(0, 20);
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static qb1 m8390() {
        qb1 qb1Var;
        synchronized (f12166) {
            if (f12165 == null) {
                f12165 = new qb1(3, 0);
            }
            qb1Var = f12165;
        }
        return qb1Var;
    }

    public String toString() {
        return this.f12168 != 2 ? super.toString() : String.valueOf(this.f12167);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0082 A[EDGE_INSN: B:106:0x0082->B:40:0x0082 BREAK  A[LOOP:0: B:8:0x0030->B:15:0x007b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float m8391(int i2, int i3, String str) {
        boolean z;
        long j;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        float f;
        char charAt;
        int i9;
        boolean z3;
        boolean z4;
        char charAt2;
        this.f12167 = i2;
        if (i2 < i3) {
            char charAt3 = str.charAt(i2);
            if (charAt3 == '+') {
                z = false;
            } else if (charAt3 != '-') {
                z = false;
                int i10 = this.f12167;
                j = 0;
                i4 = 0;
                i5 = 0;
                int i11 = 0;
                z2 = false;
                int i12 = 0;
                loop0: while (true) {
                    i6 = this.f12167;
                    if (i6 >= i3) {
                        break;
                    }
                    char charAt4 = str.charAt(i6);
                    if (charAt4 != '0') {
                        if (charAt4 >= '1' && charAt4 <= '9') {
                            int i13 = i4 + i5;
                            while (true) {
                                if (i5 <= 0) {
                                    if (j > 922337203685477580L) {
                                        break;
                                    }
                                    j = (j * 10) + (charAt4 - '0');
                                    i4 = i13 + 1;
                                    if (j < 0) {
                                        break;
                                    }
                                } else {
                                    if (j > 922337203685477580L) {
                                        break loop0;
                                    }
                                    j *= 10;
                                    i5--;
                                }
                            }
                        } else {
                            if (charAt4 != '.' || z2) {
                                break;
                            }
                            i12 = this.f12167 - i10;
                            z2 = true;
                        }
                    } else if (i4 == 0) {
                        i11++;
                    } else {
                        i5++;
                    }
                    this.f12167++;
                }
                if (z2 || this.f12167 != i12 + 1) {
                    if (i4 == 0) {
                        if (i11 != 0) {
                            i4 = 1;
                        }
                    }
                    if (z2) {
                        i5 = (i12 - i11) - i4;
                    }
                    i7 = this.f12167;
                    if (i7 < i3 && ((charAt = str.charAt(i7)) == 'E' || charAt == 'e')) {
                        i9 = this.f12167 + 1;
                        this.f12167 = i9;
                        if (i9 != i3) {
                            char charAt5 = str.charAt(i9);
                            if (charAt5 == '+') {
                                z3 = false;
                            } else if (charAt5 != '-') {
                                switch (charAt5) {
                                    case '0':
                                    case '1':
                                    case '2':
                                    case '3':
                                    case '4':
                                    case '5':
                                    case '6':
                                    case '7':
                                    case '8':
                                    case '9':
                                        z3 = false;
                                        z4 = false;
                                        break;
                                    default:
                                        this.f12167--;
                                        z4 = true;
                                        z3 = false;
                                        break;
                                }
                                if (!z4) {
                                    int i14 = this.f12167;
                                    int i15 = 0;
                                    while (true) {
                                        int i16 = this.f12167;
                                        if (i16 < i3 && (charAt2 = str.charAt(i16)) >= '0' && charAt2 <= '9') {
                                            if (i15 <= 922337203685477580L) {
                                                i15 = (i15 * 10) + (charAt2 - '0');
                                                this.f12167++;
                                            }
                                        }
                                    }
                                    if (this.f12167 != i14) {
                                        i5 = z3 ? i5 - i15 : i5 + i15;
                                    }
                                }
                            } else {
                                z3 = true;
                            }
                            this.f12167++;
                            z4 = false;
                            if (!z4) {
                            }
                        }
                    }
                    i8 = i4 + i5;
                    if (i8 <= 39 && i8 >= -44) {
                        float f2 = (float) j;
                        if (j != 0) {
                            if (i5 > 0) {
                                f = f12163[i5];
                            } else if (i5 < 0) {
                                if (i5 < -38) {
                                    f2 = (float) (f2 * 1.0E-20d);
                                    i5 += 20;
                                }
                                f = f12164[-i5];
                            }
                            f2 *= f;
                        }
                        return !z ? -f2 : f2;
                    }
                }
            } else {
                z = true;
            }
            this.f12167++;
            int i102 = this.f12167;
            j = 0;
            i4 = 0;
            i5 = 0;
            int i112 = 0;
            z2 = false;
            int i122 = 0;
            loop0: while (true) {
                i6 = this.f12167;
                if (i6 >= i3) {
                }
                this.f12167++;
            }
            if (z2) {
            }
            if (i4 == 0) {
            }
            if (z2) {
            }
            i7 = this.f12167;
            if (i7 < i3) {
                i9 = this.f12167 + 1;
                this.f12167 = i9;
                if (i9 != i3) {
                }
            }
            i8 = i4 + i5;
            if (i8 <= 39) {
                float f22 = (float) j;
                if (j != 0) {
                }
                if (!z) {
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int m8392() {
        return this.f12167;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m8393(String str, String str2, Throwable th) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m8394(String str, String str2) {
    }
}
