package i;

import acr.browser.lightning.view.Barcode;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ql1 implements xb2 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final int[] f12372 = new int[0];

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final Unsafe f12373 = qx2.m8735();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ih1 f12374;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final fa1 f12375;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final bx2 f12376;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final e0 f12377;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f12378;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f12379;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int f12380;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final pp1 f12381;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int[] f12382;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int f12383;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object[] f12384;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int[] f12385;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f12386;

    public ql1(int[] iArr, Object[] objArr, int i2, int i3, e0 e0Var, int[] iArr2, int i4, int i5, pp1 pp1Var, fa1 fa1Var, bx2 bx2Var, ai0 ai0Var, ih1 ih1Var) {
        this.f12385 = iArr;
        this.f12384 = objArr;
        this.f12386 = i2;
        this.f12379 = i3;
        this.f12378 = e0Var instanceof fr0;
        this.f12382 = iArr2;
        this.f12383 = i4;
        this.f12380 = i5;
        this.f12381 = pp1Var;
        this.f12375 = fa1Var;
        this.f12376 = bx2Var;
        this.f12377 = e0Var;
        this.f12374 = ih1Var;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static boolean m8606(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof fr0) {
            return ((fr0) obj).m5437();
        }
        return true;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static int m8607(int i2) {
        return (i2 & 267386880) >>> 20;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static Field m8608(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder m9758 = vs1.m9758("Field ", str, " for ");
            m9758.append(cls.getName());
            m9758.append(" not found. Known fields are ");
            m9758.append(Arrays.toString(declaredFields));
            throw new RuntimeException(m9758.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0270  */
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ql1 m8609(o12 o12Var, pp1 pp1Var, fa1 fa1Var, bx2 bx2Var, ai0 ai0Var, ih1 ih1Var) {
        int i2;
        int charAt;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        int i9;
        char charAt2;
        int i10;
        char charAt3;
        int i11;
        char charAt4;
        int i12;
        char charAt5;
        int i13;
        char charAt6;
        int i14;
        char charAt7;
        int i15;
        char charAt8;
        int i16;
        char charAt9;
        int i17;
        int i18;
        int[] iArr2;
        int i19;
        int i20;
        int objectFieldOffset;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Field m8608;
        char charAt10;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field m86082;
        Object obj2;
        Field m86083;
        int i31;
        char charAt11;
        int i32;
        char charAt12;
        int i33;
        char charAt13;
        int i34;
        char charAt14;
        String str = o12Var.f10511;
        int length = str.length();
        int i35 = 55296;
        if (str.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i2 = i36 + 1;
                if (str.charAt(i36) < 55296) {
                    break;
                }
                i36 = i2;
            }
        } else {
            i2 = 1;
        }
        int i37 = i2 + 1;
        int charAt15 = str.charAt(i2);
        if (charAt15 >= 55296) {
            int i38 = charAt15 & 8191;
            int i39 = 13;
            while (true) {
                i34 = i37 + 1;
                charAt14 = str.charAt(i37);
                if (charAt14 < 55296) {
                    break;
                }
                i38 |= (charAt14 & 8191) << i39;
                i39 += 13;
                i37 = i34;
            }
            charAt15 = i38 | (charAt14 << i39);
            i37 = i34;
        }
        if (charAt15 == 0) {
            i4 = 0;
            i7 = 0;
            charAt = 0;
            i3 = 0;
            i6 = 0;
            i8 = 0;
            iArr = f12372;
            i5 = 0;
        } else {
            int i40 = i37 + 1;
            int charAt16 = str.charAt(i37);
            if (charAt16 >= 55296) {
                int i41 = charAt16 & 8191;
                int i42 = 13;
                while (true) {
                    i16 = i40 + 1;
                    charAt9 = str.charAt(i40);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i41 |= (charAt9 & 8191) << i42;
                    i42 += 13;
                    i40 = i16;
                }
                charAt16 = i41 | (charAt9 << i42);
                i40 = i16;
            }
            int i43 = i40 + 1;
            int charAt17 = str.charAt(i40);
            if (charAt17 >= 55296) {
                int i44 = charAt17 & 8191;
                int i45 = 13;
                while (true) {
                    i15 = i43 + 1;
                    charAt8 = str.charAt(i43);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i44 |= (charAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i15;
                }
                charAt17 = i44 | (charAt8 << i45);
                i43 = i15;
            }
            int i46 = i43 + 1;
            int charAt18 = str.charAt(i43);
            if (charAt18 >= 55296) {
                int i47 = charAt18 & 8191;
                int i48 = 13;
                while (true) {
                    i14 = i46 + 1;
                    charAt7 = str.charAt(i46);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i47 |= (charAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i14;
                }
                charAt18 = i47 | (charAt7 << i48);
                i46 = i14;
            }
            int i49 = i46 + 1;
            int charAt19 = str.charAt(i46);
            if (charAt19 >= 55296) {
                int i50 = charAt19 & 8191;
                int i51 = 13;
                while (true) {
                    i13 = i49 + 1;
                    charAt6 = str.charAt(i49);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i50 |= (charAt6 & 8191) << i51;
                    i51 += 13;
                    i49 = i13;
                }
                charAt19 = i50 | (charAt6 << i51);
                i49 = i13;
            }
            int i52 = i49 + 1;
            charAt = str.charAt(i49);
            if (charAt >= 55296) {
                int i53 = charAt & 8191;
                int i54 = 13;
                while (true) {
                    i12 = i52 + 1;
                    charAt5 = str.charAt(i52);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i53 |= (charAt5 & 8191) << i54;
                    i54 += 13;
                    i52 = i12;
                }
                charAt = i53 | (charAt5 << i54);
                i52 = i12;
            }
            int i55 = i52 + 1;
            int charAt20 = str.charAt(i52);
            if (charAt20 >= 55296) {
                int i56 = charAt20 & 8191;
                int i57 = 13;
                while (true) {
                    i11 = i55 + 1;
                    charAt4 = str.charAt(i55);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i56 |= (charAt4 & 8191) << i57;
                    i57 += 13;
                    i55 = i11;
                }
                charAt20 = i56 | (charAt4 << i57);
                i55 = i11;
            }
            int i58 = i55 + 1;
            int charAt21 = str.charAt(i55);
            if (charAt21 >= 55296) {
                int i59 = charAt21 & 8191;
                int i60 = 13;
                while (true) {
                    i10 = i58 + 1;
                    charAt3 = str.charAt(i58);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i59 |= (charAt3 & 8191) << i60;
                    i60 += 13;
                    i58 = i10;
                }
                charAt21 = i59 | (charAt3 << i60);
                i58 = i10;
            }
            int i61 = i58 + 1;
            int charAt22 = str.charAt(i58);
            if (charAt22 >= 55296) {
                int i62 = charAt22 & 8191;
                int i63 = 13;
                while (true) {
                    i9 = i61 + 1;
                    charAt2 = str.charAt(i61);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i62 |= (charAt2 & 8191) << i63;
                    i63 += 13;
                    i61 = i9;
                }
                charAt22 = i62 | (charAt2 << i63);
                i61 = i9;
            }
            int[] iArr3 = new int[charAt22 + charAt20 + charAt21];
            int i64 = (charAt16 << 1) + charAt17;
            int i65 = charAt20;
            i3 = charAt18;
            i4 = i65;
            i5 = charAt16;
            i37 = i61;
            iArr = iArr3;
            i6 = charAt19;
            i7 = i64;
            i8 = charAt22;
        }
        Unsafe unsafe = f12373;
        Object[] objArr = o12Var.f10513;
        Class<?> cls = o12Var.f10512.getClass();
        int i66 = 1;
        int[] iArr4 = new int[charAt * 3];
        Object[] objArr2 = new Object[charAt << 1];
        int i67 = i8 + i4;
        int i68 = i67;
        int i69 = i8;
        int i70 = 0;
        int i71 = 0;
        while (i37 < length) {
            int i72 = i37 + 1;
            int charAt23 = str.charAt(i37);
            if (charAt23 >= i35) {
                int i73 = charAt23 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i33 = i74 + 1;
                    charAt13 = str.charAt(i74);
                    i17 = length;
                    if (charAt13 < 55296) {
                        break;
                    }
                    i73 |= (charAt13 & 8191) << i75;
                    i75 += 13;
                    i74 = i33;
                    length = i17;
                }
                charAt23 = i73 | (charAt13 << i75);
                i18 = i33;
            } else {
                i17 = length;
                i18 = i72;
            }
            int i76 = i18 + 1;
            int charAt24 = str.charAt(i18);
            Object[] objArr3 = objArr;
            char c = 55296;
            if (charAt24 >= 55296) {
                int i77 = charAt24 & 8191;
                int i78 = 13;
                while (true) {
                    i32 = i76 + 1;
                    charAt12 = str.charAt(i76);
                    if (charAt12 < c) {
                        break;
                    }
                    i77 |= (charAt12 & 8191) << i78;
                    i78 += 13;
                    i76 = i32;
                    c = 55296;
                }
                charAt24 = i77 | (charAt12 << i78);
                i76 = i32;
            }
            int i79 = charAt24 & 255;
            int i80 = charAt23;
            if ((charAt24 & Barcode.UPC_E) != 0) {
                iArr[i70] = i71;
                i70++;
            }
            if (i79 >= 51) {
                int i81 = i76 + 1;
                int charAt25 = str.charAt(i76);
                char c2 = 55296;
                if (charAt25 >= 55296) {
                    int i82 = charAt25 & 8191;
                    int i83 = i81;
                    int i84 = 13;
                    while (true) {
                        i31 = i83 + 1;
                        charAt11 = str.charAt(i83);
                        if (charAt11 < c2) {
                            break;
                        }
                        i82 |= (charAt11 & 8191) << i84;
                        i84 += 13;
                        i83 = i31;
                        c2 = 55296;
                    }
                    charAt25 = i82 | (charAt11 << i84);
                    i29 = i31;
                } else {
                    i29 = i81;
                }
                i23 = i29;
                int i85 = i79 - 51;
                iArr2 = iArr4;
                if (i85 == 9 || i85 == 17) {
                    i30 = i7 + 1;
                    objArr2[((i71 / 3) << 1) + 1] = objArr3[i7];
                } else {
                    if (i85 == 12) {
                        int i86 = i66;
                        if (vs1.m9746(o12Var.m7623(), i86) || (charAt24 & 2048) != 0) {
                            int i87 = ((i71 / 3) << i86) + i86;
                            i30 = i7 + 1;
                            objArr2[i87] = objArr3[i7];
                        }
                    }
                    int i88 = charAt25 << 1;
                    obj = objArr3[i88];
                    if (obj instanceof Field) {
                        m86082 = m8608(cls, (String) obj);
                        objArr3[i88] = m86082;
                    } else {
                        m86082 = (Field) obj;
                    }
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(m86082);
                    int i89 = i88 + 1;
                    obj2 = objArr3[i89];
                    if (obj2 instanceof Field) {
                        m86083 = m8608(cls, (String) obj2);
                        objArr3[i89] = m86083;
                    } else {
                        m86083 = (Field) obj2;
                    }
                    i25 = (int) unsafe.objectFieldOffset(m86083);
                    i26 = objectFieldOffset2;
                    i24 = 0;
                    i66 = 1;
                    i19 = i5;
                }
                i7 = i30;
                int i882 = charAt25 << 1;
                obj = objArr3[i882];
                if (obj instanceof Field) {
                }
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(m86082);
                int i892 = i882 + 1;
                obj2 = objArr3[i892];
                if (obj2 instanceof Field) {
                }
                i25 = (int) unsafe.objectFieldOffset(m86083);
                i26 = objectFieldOffset22;
                i24 = 0;
                i66 = 1;
                i19 = i5;
            } else {
                iArr2 = iArr4;
                int i90 = i7 + 1;
                Field m86084 = m8608(cls, (String) objArr3[i7]);
                if (i79 == 9 || i79 == 17) {
                    i19 = i5;
                    objArr2[((i71 / 3) << 1) + 1] = m86084.getType();
                } else {
                    if (i79 == 27 || i79 == 49) {
                        i19 = i5;
                        i27 = i7 + 2;
                        objArr2[((i71 / 3) << 1) + 1] = objArr3[i90];
                    } else if (i79 == 12 || i79 == 30 || i79 == 44) {
                        i19 = i5;
                        if (o12Var.m7623() == 1 || (charAt24 & 2048) != 0) {
                            i27 = i7 + 2;
                            objArr2[((i71 / 3) << 1) + 1] = objArr3[i90];
                        }
                    } else if (i79 == 50) {
                        int i91 = i69 + 1;
                        iArr[i69] = i71;
                        int i92 = (i71 / 3) << 1;
                        int i93 = i7 + 2;
                        objArr2[i92] = objArr3[i90];
                        if ((charAt24 & 2048) != 0) {
                            objArr2[i92 + 1] = objArr3[i93];
                            i19 = i5;
                            i28 = i7 + 3;
                            i69 = i91;
                            i20 = i28;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(m86084);
                            if ((charAt24 & 4096) != 0 || i79 > 17) {
                                i21 = objectFieldOffset;
                                i66 = 1;
                                i22 = 1048575;
                                i23 = i76;
                                i24 = 0;
                            } else {
                                int i94 = i76 + 1;
                                int charAt26 = str.charAt(i76);
                                if (charAt26 >= 55296) {
                                    int i95 = charAt26 & 8191;
                                    int i96 = 13;
                                    while (true) {
                                        i23 = i94 + 1;
                                        charAt10 = str.charAt(i94);
                                        if (charAt10 < 55296) {
                                            break;
                                        }
                                        i95 |= (charAt10 & 8191) << i96;
                                        i96 += 13;
                                        i94 = i23;
                                    }
                                    charAt26 = i95 | (charAt10 << i96);
                                } else {
                                    i23 = i94;
                                }
                                i66 = 1;
                                int i97 = (charAt26 / 32) + (i19 << 1);
                                Object obj3 = objArr3[i97];
                                if (obj3 instanceof Field) {
                                    m8608 = (Field) obj3;
                                } else {
                                    m8608 = m8608(cls, (String) obj3);
                                    objArr3[i97] = m8608;
                                }
                                i21 = objectFieldOffset;
                                i22 = (int) unsafe.objectFieldOffset(m8608);
                                i24 = charAt26 % 32;
                            }
                            if (i79 >= 18 && i79 <= 49) {
                                iArr[i68] = i21;
                                i68++;
                            }
                            i25 = i22;
                            i26 = i21;
                            i7 = i20;
                        } else {
                            i19 = i5;
                            i20 = i93;
                            i69 = i91;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(m86084);
                            if ((charAt24 & 4096) != 0) {
                            }
                            i21 = objectFieldOffset;
                            i66 = 1;
                            i22 = 1048575;
                            i23 = i76;
                            i24 = 0;
                            if (i79 >= 18) {
                                iArr[i68] = i21;
                                i68++;
                            }
                            i25 = i22;
                            i26 = i21;
                            i7 = i20;
                        }
                    } else {
                        i19 = i5;
                    }
                    i28 = i27;
                    i20 = i28;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(m86084);
                    if ((charAt24 & 4096) != 0) {
                    }
                    i21 = objectFieldOffset;
                    i66 = 1;
                    i22 = 1048575;
                    i23 = i76;
                    i24 = 0;
                    if (i79 >= 18) {
                    }
                    i25 = i22;
                    i26 = i21;
                    i7 = i20;
                }
                i20 = i90;
                objectFieldOffset = (int) unsafe.objectFieldOffset(m86084);
                if ((charAt24 & 4096) != 0) {
                }
                i21 = objectFieldOffset;
                i66 = 1;
                i22 = 1048575;
                i23 = i76;
                i24 = 0;
                if (i79 >= 18) {
                }
                i25 = i22;
                i26 = i21;
                i7 = i20;
            }
            int i98 = i71 + 1;
            iArr2[i71] = i80;
            int i99 = i71 + 2;
            String str2 = str;
            iArr2[i98] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & Barcode.QR_CODE) != 0 ? 268435456 : 0) | ((charAt24 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i79 << 20) | i26;
            i71 += 3;
            iArr2[i99] = (i24 << 20) | i25;
            objArr = objArr3;
            str = str2;
            length = i17;
            i37 = i23;
            i5 = i19;
            iArr4 = iArr2;
            i35 = 55296;
        }
        return new ql1(iArr4, objArr2, i3, i6, o12Var.f10512, iArr, i8, i67, pp1Var, fa1Var, bx2Var, ai0Var, ih1Var);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static long m8610(int i2) {
        return i2 & 1048575;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static int m8611(long j, Object obj) {
        return ((Integer) qx2.f12579.m8279(j, obj)).intValue();
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static long m8612(long j, Object obj) {
        return ((Long) qx2.f12579.m8279(j, obj)).longValue();
    }

    public final void O(Object obj, long j, lq lqVar, xb2 xb2Var, zh0 zh0Var) {
        int mo4902;
        this.f12375.getClass();
        v21 m5330 = fa1.m5330(j, obj);
        fr frVar = (fr) lqVar.f9089;
        int i2 = lqVar.f9091;
        if ((i2 & 7) != 3) {
            throw c31.m3905();
        }
        do {
            fr0 mo8627 = xb2Var.mo8627();
            lqVar.m6795(mo8627, xb2Var, zh0Var);
            xb2Var.mo8630(mo8627);
            ((pz1) m5330).add(mo8627);
            if (frVar.mo4891() || lqVar.f9092 != 0) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == i2);
        lqVar.f9092 = mo4902;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean m8613(int i2, int i3, Object obj) {
        return qx2.f12579.m8276((long) (this.f12385[i3 + 2] & 1048575), obj) == i2;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m8614(Object obj, int i2, Object obj2, zh0 zh0Var, lq lqVar) {
        long m8631 = m8631(i2) & 1048575;
        Object m8279 = qx2.f12579.m8279(m8631, obj);
        this.f12374.getClass();
        if (m8279 == null) {
            m8279 = hh1.f6649.m5833();
            qx2.m8731(obj, m8631, m8279);
        } else if (!((hh1) m8279).f6650) {
            hh1 m5833 = hh1.f6649.m5833();
            ih1.m6109(m5833, m8279);
            qx2.m8731(obj, m8631, m5833);
            m8279 = m5833;
        }
        hh1 hh1Var = (hh1) m8279;
        t80 t80Var = ((gh1) obj2).f6189;
        lqVar.m6810(2);
        fr frVar = (fr) lqVar.f9089;
        int mo4882 = frVar.mo4882(frVar.mo4897());
        Object obj3 = t80Var.f13864;
        Object obj4 = "";
        Object obj5 = obj3;
        while (true) {
            try {
                int m6796 = lqVar.m6796();
                if (m6796 == Integer.MAX_VALUE || frVar.mo4891()) {
                    break;
                }
                if (m6796 == 1) {
                    obj4 = lqVar.m6793((kc3) t80Var.f13863, null, null);
                } else if (m6796 != 2) {
                    try {
                        if (!lqVar.m6804()) {
                            throw new IOException("Unable to parse map entry.");
                            break;
                        }
                        continue;
                    } catch (b31 unused) {
                        if (!lqVar.m6804()) {
                            throw new IOException("Unable to parse map entry.");
                        }
                    }
                } else {
                    obj5 = lqVar.m6793((kc3) t80Var.f13865, obj3.getClass(), zh0Var);
                }
            } finally {
                frVar.mo4884(mo4882);
            }
        }
        hh1Var.put(obj4, obj5);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m8615(int i2, Object obj, Object obj2) {
        if (m8617(i2, obj2)) {
            long m8631 = m8631(i2) & 1048575;
            Unsafe unsafe = f12373;
            Object object = unsafe.getObject(obj2, m8631);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f12385[i2] + " is present but null: " + obj2);
            }
            xb2 m8616 = m8616(i2);
            if (!m8617(i2, obj)) {
                if (m8606(object)) {
                    fr0 mo8627 = m8616.mo8627();
                    m8616.mo8629(mo8627, object);
                    unsafe.putObject(obj, m8631, mo8627);
                } else {
                    unsafe.putObject(obj, m8631, object);
                }
                m8633(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m8631);
            if (!m8606(object2)) {
                fr0 mo86272 = m8616.mo8627();
                m8616.mo8629(mo86272, object2);
                unsafe.putObject(obj, m8631, mo86272);
                object2 = mo86272;
            }
            m8616.mo8629(object2, object);
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final xb2 m8616(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.f12384;
        xb2 xb2Var = (xb2) objArr[i3];
        if (xb2Var != null) {
            return xb2Var;
        }
        xb2 m8018 = oz1.f11418.m8018((Class) objArr[i3 + 1]);
        objArr[i3] = m8018;
        return m8018;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0021. Please report as an issue. */
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean m8617(int i2, Object obj) {
        boolean equals;
        int i3 = this.f12385[i2 + 2];
        long j = i3 & 1048575;
        if (j == 1048575) {
            int m8631 = m8631(i2);
            long j2 = 1048575 & m8631;
            switch (m8607(m8631)) {
                case 0:
                    if (Double.doubleToRawLongBits(qx2.f12579.mo7615(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(qx2.f12579.mo7614(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (qx2.f12579.m8278(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (qx2.f12579.m8278(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (qx2.f12579.m8276(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (qx2.f12579.m8278(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (qx2.f12579.m8276(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return qx2.f12579.mo7617(j2, obj);
                case 8:
                    Object m8279 = qx2.f12579.m8279(j2, obj);
                    if (!(m8279 instanceof String)) {
                        if (m8279 instanceof yl) {
                            equals = yl.f16823.equals(m8279);
                        }
                        ab2.m3402();
                        return false;
                    }
                    equals = ((String) m8279).isEmpty();
                    return !equals;
                case 9:
                    if (qx2.f12579.m8279(j2, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    equals = yl.f16823.equals(qx2.f12579.m8279(j2, obj));
                    return !equals;
                case 11:
                    if (qx2.f12579.m8276(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (qx2.f12579.m8276(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (qx2.f12579.m8276(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (qx2.f12579.m8278(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (qx2.f12579.m8276(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (qx2.f12579.m8278(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (qx2.f12579.m8279(j2, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    ab2.m3402();
                    return false;
            }
        } else if (((1 << (i3 >>> 20)) & qx2.f12579.m8276(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m8618(int i2, Object obj, Object obj2) {
        int i3 = this.f12385[i2];
        if (qx2.f12579.m8279(m8631(i2) & 1048575, obj) != null) {
            m8619(i2);
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m8619(int i2) {
        if (this.f12384[((i2 / 3) << 1) + 1] != null) {
            mw.m7332();
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m8620(Object obj, int i2, int i3, int i4, int i5) {
        return i3 == 1048575 ? m8617(i2, obj) : (i4 & i5) != 0;
    }

    @Override // i.xb2
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo8621(Object obj, mz mzVar) {
        mzVar.getClass();
        m8643(obj, mzVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0087, code lost:
    
        if (r4 != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x012e, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012c, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00ee, code lost:
    
        if (r4 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x010b, code lost:
    
        r4 = 37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x010d, code lost:
    
        r3 = (r3 * 53) + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0106, code lost:
    
        r4 = r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0104, code lost:
    
        if (r4 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x012a, code lost:
    
        if (r4 != false) goto L76;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0018. Please report as an issue. */
    @Override // i.xb2
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo8622(fr0 fr0Var) {
        int i2;
        double mo7615;
        float mo7614;
        long m8278;
        int m8276;
        int i3;
        Object m8279;
        Object m82792;
        int[] iArr = this.f12385;
        int length = iArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int m8631 = m8631(i5);
            int i6 = iArr[i5];
            long j = 1048575 & m8631;
            int i7 = 1237;
            switch (m8607(m8631)) {
                case 0:
                    i2 = i4 * 53;
                    mo7615 = qx2.f12579.mo7615(j, fr0Var);
                    m8278 = Double.doubleToLongBits(mo7615);
                    m8276 = w21.m9767(m8278);
                    i4 = m8276 + i2;
                    break;
                case 1:
                    i2 = i4 * 53;
                    mo7614 = qx2.f12579.mo7614(j, fr0Var);
                    m8276 = Float.floatToIntBits(mo7614);
                    i4 = m8276 + i2;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i2 = i4 * 53;
                    m8278 = qx2.f12579.m8278(j, fr0Var);
                    m8276 = w21.m9767(m8278);
                    i4 = m8276 + i2;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i2 = i4 * 53;
                    m8276 = qx2.f12579.m8276(j, fr0Var);
                    i4 = m8276 + i2;
                    break;
                case 7:
                    i3 = i4 * 53;
                    boolean mo7617 = qx2.f12579.mo7617(j, fr0Var);
                    byte[] bArr = w21.f15530;
                    break;
                case 8:
                    i2 = i4 * 53;
                    m8276 = ((String) qx2.f12579.m8279(j, fr0Var)).hashCode();
                    i4 = m8276 + i2;
                    break;
                case 9:
                    m8279 = qx2.f12579.m8279(j, fr0Var);
                    break;
                case 10:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                    i2 = i4 * 53;
                    m82792 = qx2.f12579.m8279(j, fr0Var);
                    m8276 = m82792.hashCode();
                    i4 = m8276 + i2;
                    break;
                case 17:
                    m8279 = qx2.f12579.m8279(j, fr0Var);
                    break;
                case 51:
                    if (m8613(i6, i5, fr0Var)) {
                        i2 = i4 * 53;
                        mo7615 = ((Double) qx2.f12579.m8279(j, fr0Var)).doubleValue();
                        m8278 = Double.doubleToLongBits(mo7615);
                        m8276 = w21.m9767(m8278);
                        i4 = m8276 + i2;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m8613(i6, i5, fr0Var)) {
                        i2 = i4 * 53;
                        mo7614 = ((Float) qx2.f12579.m8279(j, fr0Var)).floatValue();
                        m8276 = Float.floatToIntBits(mo7614);
                        i4 = m8276 + i2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8278 = m8612(j, fr0Var);
                    m8276 = w21.m9767(m8278);
                    i4 = m8276 + i2;
                    break;
                case 54:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8278 = m8612(j, fr0Var);
                    m8276 = w21.m9767(m8278);
                    i4 = m8276 + i2;
                    break;
                case 55:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8276 = m8611(j, fr0Var);
                    i4 = m8276 + i2;
                    break;
                case 56:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8278 = m8612(j, fr0Var);
                    m8276 = w21.m9767(m8278);
                    i4 = m8276 + i2;
                    break;
                case 57:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8276 = m8611(j, fr0Var);
                    i4 = m8276 + i2;
                    break;
                case 58:
                    if (m8613(i6, i5, fr0Var)) {
                        i3 = i4 * 53;
                        boolean booleanValue = ((Boolean) qx2.f12579.m8279(j, fr0Var)).booleanValue();
                        byte[] bArr2 = w21.f15530;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8276 = ((String) qx2.f12579.m8279(j, fr0Var)).hashCode();
                    i4 = m8276 + i2;
                    break;
                case 60:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    m82792 = qx2.f12579.m8279(j, fr0Var);
                    i2 = i4 * 53;
                    m8276 = m82792.hashCode();
                    i4 = m8276 + i2;
                    break;
                case 61:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m82792 = qx2.f12579.m8279(j, fr0Var);
                    m8276 = m82792.hashCode();
                    i4 = m8276 + i2;
                    break;
                case 62:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8276 = m8611(j, fr0Var);
                    i4 = m8276 + i2;
                    break;
                case 63:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8276 = m8611(j, fr0Var);
                    i4 = m8276 + i2;
                    break;
                case 64:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8276 = m8611(j, fr0Var);
                    i4 = m8276 + i2;
                    break;
                case 65:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8278 = m8612(j, fr0Var);
                    m8276 = w21.m9767(m8278);
                    i4 = m8276 + i2;
                    break;
                case 66:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8276 = m8611(j, fr0Var);
                    i4 = m8276 + i2;
                    break;
                case 67:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    i2 = i4 * 53;
                    m8278 = m8612(j, fr0Var);
                    m8276 = w21.m9767(m8278);
                    i4 = m8276 + i2;
                    break;
                case 68:
                    if (!m8613(i6, i5, fr0Var)) {
                        break;
                    }
                    m82792 = qx2.f12579.m8279(j, fr0Var);
                    i2 = i4 * 53;
                    m8276 = m82792.hashCode();
                    i4 = m8276 + i2;
                    break;
            }
        }
        this.f12376.getClass();
        return fr0Var.unknownFields.hashCode() + (i4 * 53);
    }

    @Override // i.xb2
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean mo8623(Object obj) {
        int i2;
        int i3;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < this.f12383) {
            int i8 = this.f12382[i7];
            int[] iArr = this.f12385;
            int i9 = iArr[i8];
            int m8631 = m8631(i8);
            int i10 = iArr[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i6 = f12373.getInt(obj, i11);
                }
                i3 = i8;
                i4 = i6;
                i2 = i11;
            } else {
                int i13 = i6;
                i2 = i5;
                i3 = i8;
                i4 = i13;
            }
            if ((268435456 & m8631) != 0 && !m8620(obj, i3, i2, i4, i12)) {
                return false;
            }
            int m8607 = m8607(m8631);
            if (m8607 != 9 && m8607 != 17) {
                if (m8607 != 27) {
                    if (m8607 == 60 || m8607 == 68) {
                        if (m8613(i9, i3, obj)) {
                            if (!m8616(i3).mo8623(qx2.f12579.m8279(m8631 & 1048575, obj))) {
                                return false;
                            }
                        } else {
                            continue;
                        }
                    } else if (m8607 != 49) {
                        if (m8607 == 50) {
                            Object m8279 = qx2.f12579.m8279(m8631 & 1048575, obj);
                            this.f12374.getClass();
                            hh1 hh1Var = (hh1) m8279;
                            if (hh1Var.isEmpty()) {
                                continue;
                            } else {
                                if (((kc3) ((gh1) this.f12384[(i3 / 3) << 1]).f6189.f13865).f8341 == lc3.f8948) {
                                    xb2 xb2Var = null;
                                    for (Object obj2 : hh1Var.values()) {
                                        if (xb2Var == null) {
                                            xb2Var = oz1.f11418.m8018(obj2.getClass());
                                        }
                                        if (!xb2Var.mo8623(obj2)) {
                                            return false;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
                List list = (List) qx2.f12579.m8279(m8631 & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    xb2 m8616 = m8616(i3);
                    for (int i14 = 0; i14 < list.size(); i14++) {
                        if (!m8616.mo8623(list.get(i14))) {
                            return false;
                        }
                    }
                }
            } else if (m8620(obj, i3, i2, i4, i12)) {
                if (!m8616(i3).mo8623(qx2.f12579.m8279(m8631 & 1048575, obj))) {
                    return false;
                }
            } else {
                continue;
            }
            i7++;
            i5 = i2;
            i6 = i4;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x0483, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r5) != false) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0516, code lost:
    
        r0 = i.hr.m5894(r12) + 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x048b, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r5) != false) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x055c, code lost:
    
        r0 = i.hr.m5894(r12) + 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x050d, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r5) != false) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0514, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r5) != false) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0521, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r5) != false) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0543, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r5) != false) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x055a, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r5) != false) goto L249;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0049. Please report as an issue. */
    @Override // i.xb2
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo8624(fr0 fr0Var) {
        int i2;
        int m5894;
        int m5892;
        int m58942;
        int m5893;
        yl ylVar;
        int m5890;
        int i3;
        int m58943;
        int mo5014;
        int m10130;
        int m58944;
        int size;
        int m10124;
        int m58945;
        int m58946;
        int i4;
        yl ylVar2;
        int m8611;
        ql1 ql1Var = this;
        fr0 fr0Var2 = fr0Var;
        Unsafe unsafe = f12373;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = ql1Var.f12385;
            if (i7 >= iArr.length) {
                ql1Var.f12376.getClass();
                return fr0Var2.unknownFields.m3563() + i9;
            }
            int m8631 = ql1Var.m8631(i7);
            int m8607 = m8607(m8631);
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i5;
            if (m8607 <= 17) {
                if (i12 != i6) {
                    i8 = i12 == i5 ? 0 : unsafe.getInt(fr0Var2, i12);
                    i6 = i12;
                }
                i2 = 1 << (i11 >>> 20);
            } else {
                i2 = 0;
            }
            long j = m8631 & i5;
            if (m8607 >= jj0.f7851.f7854) {
                int i13 = jj0.f7853.f7854;
            }
            switch (m8607) {
                case 0:
                    if (!ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        break;
                    }
                    m10130 = hr.m5894(i10) + 8;
                    i9 += m10130;
                    break;
                case 3:
                    if (ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        fr0Var2 = fr0Var;
                        long j2 = unsafe.getLong(fr0Var2, j);
                        m5894 = hr.m5894(i10);
                        m5892 = hr.m5892(j2);
                        i9 += m5892 + m5894;
                        ql1Var = this;
                        break;
                    }
                    fr0Var2 = fr0Var;
                    ql1Var = this;
                case 7:
                    if (ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        int m58947 = hr.m5894(i10) + 1;
                        i9 += m58947;
                    }
                    ql1Var = this;
                    fr0Var2 = fr0Var;
                    break;
                case 8:
                    if (ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        Object object = unsafe.getObject(fr0Var2, j);
                        if (object instanceof yl) {
                            ylVar = (yl) object;
                            m5890 = hr.m5890(i10, ylVar);
                            i9 += m5890;
                        } else {
                            m58942 = hr.m5894(i10);
                            m5893 = hr.m5893((String) object);
                            m5890 = m5893 + m58942;
                            i9 += m5890;
                        }
                    }
                    ql1Var = this;
                    break;
                case 9:
                    if (ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        Object object2 = unsafe.getObject(fr0Var2, j);
                        xb2 m8616 = ql1Var.m8616(i7);
                        bx2 bx2Var = yb2.f16689;
                        int m58948 = hr.m5894(i10);
                        int mo50142 = ((e0) object2).mo5014(m8616);
                        i9 += hr.m5891(mo50142) + mo50142 + m58948;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        ylVar = (yl) unsafe.getObject(fr0Var2, j);
                        m5890 = hr.m5890(i10, ylVar);
                        i9 += m5890;
                    }
                    ql1Var = this;
                    break;
                case 11:
                    if (ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        i3 = unsafe.getInt(fr0Var2, j);
                        m58942 = hr.m5894(i10);
                        m5893 = hr.m5891(i3);
                        m5890 = m5893 + m58942;
                        i9 += m5890;
                    }
                    ql1Var = this;
                    break;
                case 12:
                    if (ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        fr0Var2 = fr0Var;
                        int i14 = unsafe.getInt(fr0Var2, j);
                        m58942 = hr.m5894(i10);
                        m5893 = hr.m5892(i14);
                        m5890 = m5893 + m58942;
                        i9 += m5890;
                        ql1Var = this;
                        break;
                    }
                    fr0Var2 = fr0Var;
                    ql1Var = this;
                case 15:
                    if (ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        int i15 = unsafe.getInt(fr0Var2, j);
                        m58942 = hr.m5894(i10);
                        i3 = (i15 >> 31) ^ (i15 << 1);
                        m5893 = hr.m5891(i3);
                        m5890 = m5893 + m58942;
                        i9 += m5890;
                    }
                    ql1Var = this;
                    break;
                case 16:
                    if (ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        long j3 = unsafe.getLong(fr0Var2, j);
                        m5894 = hr.m5894(i10);
                        m5892 = hr.m5892((j3 << 1) ^ (j3 >> 63));
                        i9 += m5892 + m5894;
                    }
                    ql1Var = this;
                    break;
                case 17:
                    if (ql1Var.m8620(fr0Var2, i7, i6, i8, i2)) {
                        e0 e0Var = (e0) unsafe.getObject(fr0Var2, j);
                        xb2 m86162 = ql1Var.m8616(i7);
                        m58943 = hr.m5894(i10) << 1;
                        mo5014 = e0Var.mo5014(m86162);
                        m10130 = mo5014 + m58943;
                        i9 += m10130;
                        break;
                    } else {
                        break;
                    }
                case 18:
                case 23:
                case 32:
                    m10130 = yb2.m10130(i10, (List) unsafe.getObject(fr0Var2, j));
                    i9 += m10130;
                    break;
                case 19:
                case 24:
                case 31:
                    m10130 = yb2.m10128(i10, (List) unsafe.getObject(fr0Var2, j));
                    i9 += m10130;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var2 = yb2.f16689;
                    if (list.size() != 0) {
                        m58944 = (hr.m5894(i10) * list.size()) + yb2.m10121(list);
                        i9 += m58944;
                        break;
                    }
                    m58944 = 0;
                    i9 += m58944;
                case 21:
                    List list2 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var3 = yb2.f16689;
                    size = list2.size();
                    if (size != 0) {
                        m10124 = yb2.m10124(list2);
                        m58946 = hr.m5894(i10) * size;
                        m58944 = m58946 + m10124;
                        i9 += m58944;
                        break;
                    }
                    m58944 = 0;
                    i9 += m58944;
                case 22:
                    List list3 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var4 = yb2.f16689;
                    size = list3.size();
                    if (size != 0) {
                        m10124 = yb2.m10123(list3);
                        m58946 = hr.m5894(i10) * size;
                        m58944 = m58946 + m10124;
                        i9 += m58944;
                        break;
                    }
                    m58944 = 0;
                    i9 += m58944;
                case 25:
                    List list4 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var5 = yb2.f16689;
                    int size2 = list4.size();
                    i9 += size2 == 0 ? 0 : (hr.m5894(i10) + 1) * size2;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var6 = yb2.f16689;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        m58944 = hr.m5894(i10) * size3;
                        for (int i16 = 0; i16 < size3; i16++) {
                            Object obj = list5.get(i16);
                            if (obj instanceof yl) {
                                int size4 = ((yl) obj).size();
                                m58944 = hr.m5891(size4) + size4 + m58944;
                            } else {
                                m58944 = hr.m5893((String) obj) + m58944;
                            }
                        }
                        i9 += m58944;
                        break;
                    }
                    m58944 = 0;
                    i9 += m58944;
                case 27:
                    List list6 = (List) unsafe.getObject(fr0Var2, j);
                    xb2 m86163 = ql1Var.m8616(i7);
                    bx2 bx2Var7 = yb2.f16689;
                    int size5 = list6.size();
                    if (size5 != 0) {
                        m58945 = hr.m5894(i10) * size5;
                        for (int i17 = 0; i17 < size5; i17++) {
                            int mo50143 = ((e0) list6.get(i17)).mo5014(m86163);
                            m58945 += hr.m5891(mo50143) + mo50143;
                        }
                        i9 += m58945;
                        break;
                    }
                    m58945 = 0;
                    i9 += m58945;
                case 28:
                    List list7 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var8 = yb2.f16689;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        m58944 = hr.m5894(i10) * size6;
                        for (int i18 = 0; i18 < list7.size(); i18++) {
                            int size7 = ((yl) list7.get(i18)).size();
                            m58944 += hr.m5891(size7) + size7;
                        }
                        i9 += m58944;
                        break;
                    }
                    m58944 = 0;
                    i9 += m58944;
                case 29:
                    List list8 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var9 = yb2.f16689;
                    size = list8.size();
                    if (size != 0) {
                        m10124 = yb2.m10127(list8);
                        m58946 = hr.m5894(i10) * size;
                        m58944 = m58946 + m10124;
                        i9 += m58944;
                        break;
                    }
                    m58944 = 0;
                    i9 += m58944;
                case 30:
                    List list9 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var10 = yb2.f16689;
                    size = list9.size();
                    if (size != 0) {
                        m10124 = yb2.m10129(list9);
                        m58946 = hr.m5894(i10) * size;
                        m58944 = m58946 + m10124;
                        i9 += m58944;
                        break;
                    }
                    m58944 = 0;
                    i9 += m58944;
                case 33:
                    List list10 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var11 = yb2.f16689;
                    size = list10.size();
                    if (size != 0) {
                        m10124 = yb2.m10122(list10);
                        m58946 = hr.m5894(i10) * size;
                        m58944 = m58946 + m10124;
                        i9 += m58944;
                        break;
                    }
                    m58944 = 0;
                    i9 += m58944;
                case 34:
                    List list11 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var12 = yb2.f16689;
                    size = list11.size();
                    if (size != 0) {
                        m10124 = yb2.m10126(list11);
                        m58946 = hr.m5894(i10) * size;
                        m58944 = m58946 + m10124;
                        i9 += m58944;
                        break;
                    }
                    m58944 = 0;
                    i9 += m58944;
                case 35:
                    List list12 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var13 = yb2.f16689;
                    m10124 = list12.size() << 3;
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var14 = yb2.f16689;
                    m10124 = list13.size() << 2;
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 37:
                    m10124 = yb2.m10121((List) unsafe.getObject(fr0Var2, j));
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 38:
                    m10124 = yb2.m10124((List) unsafe.getObject(fr0Var2, j));
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 39:
                    m10124 = yb2.m10123((List) unsafe.getObject(fr0Var2, j));
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var15 = yb2.f16689;
                    m10124 = list14.size() << 3;
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var16 = yb2.f16689;
                    m10124 = list15.size() << 2;
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var17 = yb2.f16689;
                    m10124 = list16.size();
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 43:
                    m10124 = yb2.m10127((List) unsafe.getObject(fr0Var2, j));
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 44:
                    m10124 = yb2.m10129((List) unsafe.getObject(fr0Var2, j));
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var18 = yb2.f16689;
                    m10124 = list17.size() << 2;
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(fr0Var2, j);
                    bx2 bx2Var19 = yb2.f16689;
                    m10124 = list18.size() << 3;
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 47:
                    m10124 = yb2.m10122((List) unsafe.getObject(fr0Var2, j));
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 48:
                    m10124 = yb2.m10126((List) unsafe.getObject(fr0Var2, j));
                    if (m10124 <= 0) {
                        break;
                    }
                    m58946 = hr.m5891(m10124) + hr.m5894(i10);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(fr0Var2, j);
                    xb2 m86164 = ql1Var.m8616(i7);
                    bx2 bx2Var20 = yb2.f16689;
                    int size8 = list19.size();
                    if (size8 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i19 = 0; i19 < size8; i19++) {
                            i4 += ((e0) list19.get(i19)).mo5014(m86164) + (hr.m5894(i10) << 1);
                        }
                    }
                    i9 += i4;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(fr0Var2, j);
                    Object obj2 = ql1Var.f12384[(i7 / 3) << 1];
                    ql1Var.f12374.getClass();
                    hh1 hh1Var = (hh1) object3;
                    gh1 gh1Var = (gh1) obj2;
                    if (!hh1Var.isEmpty()) {
                        m58945 = 0;
                        for (Map.Entry entry : hh1Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            gh1Var.getClass();
                            int m58949 = hr.m5894(i10);
                            int m5573 = gh1.m5573(gh1Var.f6189, key, value);
                            m58945 += hr.m5891(m5573) + m5573 + m58949;
                        }
                        i9 += m58945;
                        break;
                    }
                    m58945 = 0;
                    i9 += m58945;
                case 51:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    }
                    m10130 = hr.m5894(i10) + 8;
                    i9 += m10130;
                    break;
                case 52:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    }
                    m10130 = hr.m5894(i10) + 4;
                    i9 += m10130;
                    break;
                case 53:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    }
                    long m8612 = m8612(j, fr0Var2);
                    m10124 = hr.m5894(i10);
                    m58946 = hr.m5892(m8612);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 54:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    }
                    long m86122 = m8612(j, fr0Var2);
                    m10124 = hr.m5894(i10);
                    m58946 = hr.m5892(m86122);
                    m58944 = m58946 + m10124;
                    i9 += m58944;
                    break;
                case 55:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    }
                    int m86112 = m8611(j, fr0Var2);
                    m58943 = hr.m5894(i10);
                    mo5014 = hr.m5892(m86112);
                    m10130 = mo5014 + m58943;
                    i9 += m10130;
                    break;
                case 56:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    }
                    m10130 = hr.m5894(i10) + 8;
                    i9 += m10130;
                    break;
                case 57:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    }
                    m10130 = hr.m5894(i10) + 4;
                    i9 += m10130;
                    break;
                case 58:
                    if (ql1Var.m8613(i10, i7, fr0Var2)) {
                        m10130 = hr.m5894(i10) + 1;
                        i9 += m10130;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    } else {
                        Object object4 = unsafe.getObject(fr0Var2, j);
                        if (object4 instanceof yl) {
                            ylVar2 = (yl) object4;
                            m10130 = hr.m5890(i10, ylVar2);
                            i9 += m10130;
                            break;
                        } else {
                            m58943 = hr.m5894(i10);
                            mo5014 = hr.m5893((String) object4);
                            m10130 = mo5014 + m58943;
                            i9 += m10130;
                        }
                    }
                case 60:
                    if (ql1Var.m8613(i10, i7, fr0Var2)) {
                        Object object5 = unsafe.getObject(fr0Var2, j);
                        xb2 m86165 = ql1Var.m8616(i7);
                        bx2 bx2Var21 = yb2.f16689;
                        int m589410 = hr.m5894(i10);
                        int mo50144 = ((e0) object5).mo5014(m86165);
                        m58944 = hr.m5891(mo50144) + mo50144 + m589410;
                        i9 += m58944;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (ql1Var.m8613(i10, i7, fr0Var2)) {
                        ylVar2 = (yl) unsafe.getObject(fr0Var2, j);
                        m10130 = hr.m5890(i10, ylVar2);
                        i9 += m10130;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (ql1Var.m8613(i10, i7, fr0Var2)) {
                        m8611 = m8611(j, fr0Var2);
                        m58943 = hr.m5894(i10);
                        mo5014 = hr.m5891(m8611);
                        m10130 = mo5014 + m58943;
                        i9 += m10130;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    }
                    int m861122 = m8611(j, fr0Var2);
                    m58943 = hr.m5894(i10);
                    mo5014 = hr.m5892(m861122);
                    m10130 = mo5014 + m58943;
                    i9 += m10130;
                    break;
                case 64:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    }
                    m10130 = hr.m5894(i10) + 4;
                    i9 += m10130;
                    break;
                case 65:
                    if (!ql1Var.m8613(i10, i7, fr0Var2)) {
                        break;
                    }
                    m10130 = hr.m5894(i10) + 8;
                    i9 += m10130;
                    break;
                case 66:
                    if (ql1Var.m8613(i10, i7, fr0Var2)) {
                        int m86113 = m8611(j, fr0Var2);
                        m58943 = hr.m5894(i10);
                        m8611 = (m86113 >> 31) ^ (m86113 << 1);
                        mo5014 = hr.m5891(m8611);
                        m10130 = mo5014 + m58943;
                        i9 += m10130;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (ql1Var.m8613(i10, i7, fr0Var2)) {
                        long m86123 = m8612(j, fr0Var2);
                        m10124 = hr.m5894(i10);
                        m58946 = hr.m5892((m86123 << 1) ^ (m86123 >> 63));
                        m58944 = m58946 + m10124;
                        i9 += m58944;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (ql1Var.m8613(i10, i7, fr0Var2)) {
                        m10130 = ((e0) unsafe.getObject(fr0Var2, j)).mo5014(ql1Var.m8616(i7)) + (hr.m5894(i10) << 1);
                        i9 += m10130;
                        break;
                    } else {
                        break;
                    }
            }
            i7 += 3;
            i5 = 1048575;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final boolean m8625(fr0 fr0Var, fr0 fr0Var2, int i2) {
        return m8617(i2, fr0Var) == m8617(i2, fr0Var2);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // i.xb2
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void mo8626(java.lang.Object r19, i.lq r20, i.zh0 r21) {
        /*
            Method dump skipped, instructions count: 1626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i.ql1.mo8626(java.lang.Object, i.lq, i.zh0):void");
    }

    @Override // i.xb2
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final fr0 mo8627() {
        this.f12381.getClass();
        return ((fr0) this.f12377).m5436();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0061, code lost:
    
        if (i.yb2.m10118(r5.m8279(r7, r12), r5.m8279(r7, r13)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0077, code lost:
    
        if (r5.m8278(r7, r12) == r5.m8278(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
    
        if (r5.m8276(r7, r12) == r5.m8276(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a1, code lost:
    
        if (r5.m8278(r7, r12) == r5.m8278(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b5, code lost:
    
        if (r5.m8276(r7, r12) == r5.m8276(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c9, code lost:
    
        if (r5.m8276(r7, r12) == r5.m8276(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00dd, code lost:
    
        if (r5.m8276(r7, r12) == r5.m8276(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f5, code lost:
    
        if (i.yb2.m10118(r5.m8279(r7, r12), r5.m8279(r7, r13)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010d, code lost:
    
        if (i.yb2.m10118(r5.m8279(r7, r12), r5.m8279(r7, r13)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0125, code lost:
    
        if (i.yb2.m10118(r5.m8279(r7, r12), r5.m8279(r7, r13)) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0139, code lost:
    
        if (r5.mo7617(r7, r12) == r5.mo7617(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014d, code lost:
    
        if (r5.m8276(r7, r12) == r5.m8276(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0163, code lost:
    
        if (r5.m8278(r7, r12) == r5.m8278(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0177, code lost:
    
        if (r5.m8276(r7, r12) == r5.m8276(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x018c, code lost:
    
        if (r5.m8278(r7, r12) == r5.m8278(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a1, code lost:
    
        if (r5.m8278(r7, r12) == r5.m8278(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01bc, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.mo7614(r7, r12)) == java.lang.Float.floatToIntBits(r5.mo7614(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01d9, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.mo7615(r7, r12)) != java.lang.Double.doubleToLongBits(r5.mo7615(r7, r13))) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (i.yb2.m10118(r9.m8279(r7, r12), r9.m8279(r7, r13)) != false) goto L104;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0016. Please report as an issue. */
    @Override // i.xb2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo8628(fr0 fr0Var, fr0 fr0Var2) {
        int[] iArr = this.f12385;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= length) {
                this.f12376.getClass();
                return fr0Var.unknownFields.equals(fr0Var2.unknownFields);
            }
            int m8631 = m8631(i2);
            long j = m8631 & 1048575;
            switch (m8607(m8631)) {
                case 0:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 1:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var2 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 2:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var3 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 3:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var4 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 4:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var5 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 5:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var6 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 6:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var7 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 7:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var8 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 8:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var9 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 9:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var10 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 10:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var11 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 11:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var12 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 12:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var13 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 13:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var14 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 14:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var15 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 15:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var16 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 16:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var17 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 17:
                    if (m8625(fr0Var, fr0Var2, i2)) {
                        px2 px2Var18 = qx2.f12579;
                        break;
                    }
                    z = false;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                    px2 px2Var19 = qx2.f12579;
                    z = yb2.m10118(px2Var19.m8279(j, fr0Var), px2Var19.m8279(j, fr0Var2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j2 = iArr[i2 + 2] & 1048575;
                    px2 px2Var20 = qx2.f12579;
                    if (px2Var20.m8276(j2, fr0Var) == px2Var20.m8276(j2, fr0Var2)) {
                        break;
                    }
                    z = false;
                    break;
            }
            if (!z) {
                return false;
            }
            i2 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        i.qx2.m8731(r10, r5, i.qx2.f12579.m8279(r5, r11));
        m8636(r1, r0, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (m8613(r1, r0, r11) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0095, code lost:
    
        if (m8617(r0, r11) != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0114, code lost:
    
        i.qx2.m8728(r10, r5, i.qx2.f12579.m8278(r5, r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        if (m8617(r0, r11) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00fd, code lost:
    
        i.qx2.m8727(r10, r5, i.qx2.f12579.m8276(r5, r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a4, code lost:
    
        if (m8617(r0, r11) != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ac, code lost:
    
        if (m8617(r0, r11) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b3, code lost:
    
        if (m8617(r0, r11) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ba, code lost:
    
        if (m8617(r0, r11) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c1, code lost:
    
        if (m8617(r0, r11) != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cf, code lost:
    
        i.qx2.m8731(r10, r5, i.qx2.f12579.m8279(r5, r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cd, code lost:
    
        if (m8617(r0, r11) != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ed, code lost:
    
        if (m8617(r0, r11) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f4, code lost:
    
        if (m8617(r0, r11) != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fb, code lost:
    
        if (m8617(r0, r11) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010b, code lost:
    
        if (m8617(r0, r11) != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0112, code lost:
    
        if (m8617(r0, r11) != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (m8613(r1, r0, r11) != false) goto L16;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x001e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.util.Collection, i.v21] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v35, types: [i.hh1] */
    @Override // i.xb2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo8629(Object obj, Object obj2) {
        Object obj3;
        Object obj4;
        if (!m8606(obj)) {
            vk0.m9707(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.f12385;
            if (i2 >= iArr.length) {
                yb2.m10117(this.f12376, obj, obj2);
                return;
            }
            int m8631 = m8631(i2);
            long j = 1048575 & m8631;
            int i3 = iArr[i2];
            switch (m8607(m8631)) {
                case 0:
                    if (m8617(i2, obj2)) {
                        px2 px2Var = qx2.f12579;
                        obj3 = obj;
                        px2Var.mo7613(obj3, j, px2Var.mo7615(j, obj2));
                        m8633(i2, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (m8617(i2, obj2)) {
                        px2 px2Var2 = qx2.f12579;
                        px2Var2.mo7611(obj, j, px2Var2.mo7614(j, obj2));
                        m8633(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (m8617(i2, obj2)) {
                        px2 px2Var3 = qx2.f12579;
                        px2Var3.mo7616(obj, j, px2Var3.mo7617(j, obj2));
                        m8633(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    break;
                case 9:
                case 17:
                    m8615(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    break;
                case 11:
                    break;
                case 12:
                    break;
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    break;
                case 16:
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f12375.getClass();
                    px2 px2Var4 = qx2.f12579;
                    RandomAccess randomAccess = (v21) px2Var4.m8279(j, obj);
                    obj4 = (v21) px2Var4.m8279(j, obj2);
                    pz1 pz1Var = (pz1) randomAccess;
                    int i4 = pz1Var.f11917;
                    int i5 = ((pz1) obj4).f11917;
                    if (i4 > 0 && i5 > 0) {
                        if (!pz1Var.f11915) {
                            randomAccess = pz1Var.m8290(i5 + i4);
                        }
                        ((pz1) randomAccess).addAll(obj4);
                    }
                    if (i4 > 0) {
                        obj4 = randomAccess;
                    }
                    qx2.m8731(obj, j, obj4);
                    obj3 = obj;
                    break;
                case 50:
                    bx2 bx2Var = yb2.f16689;
                    px2 px2Var5 = qx2.f12579;
                    Object m8279 = px2Var5.m8279(j, obj);
                    Object m82792 = px2Var5.m8279(j, obj2);
                    this.f12374.getClass();
                    obj4 = ih1.m6109(m8279, m82792);
                    qx2.m8731(obj, j, obj4);
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                case 60:
                case 68:
                    m8641(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i2 += 3;
            obj = obj3;
        }
    }

    @Override // i.xb2
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo8630(Object obj) {
        int i2;
        if (m8606(obj)) {
            if (obj instanceof fr0) {
                fr0 fr0Var = (fr0) obj;
                fr0Var.m5435(Integer.MAX_VALUE);
                fr0Var.memoizedHashCode = 0;
                fr0Var.m5438();
            }
            int[] iArr = this.f12385;
            int length = iArr.length;
            for (0; i2 < length; i2 + 3) {
                int m8631 = m8631(i2);
                long j = 1048575 & m8631;
                int m8607 = m8607(m8631);
                if (m8607 != 9) {
                    if (m8607 == 60 || m8607 == 68) {
                        if (!m8613(iArr[i2], i2, obj)) {
                        }
                        m8616(i2).mo8630(f12373.getObject(obj, j));
                    } else {
                        switch (m8607) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f12375.getClass();
                                pz1 pz1Var = (pz1) ((v21) qx2.f12579.m8279(j, obj));
                                if (pz1Var.f11915) {
                                    pz1Var.f11915 = false;
                                    break;
                                } else {
                                    continue;
                                }
                            case 50:
                                Unsafe unsafe = f12373;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f12374.getClass();
                                    ((hh1) object).f6650 = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    continue;
                                }
                        }
                        m8616(i2).mo8630(f12373.getObject(obj, j));
                    }
                }
                i2 = m8617(i2, obj) ? 0 : i2 + 3;
                m8616(i2).mo8630(f12373.getObject(obj, j));
            }
            this.f12376.getClass();
            ax2 ax2Var = ((fr0) obj).unknownFields;
            if (ax2Var.f2894) {
                ax2Var.f2894 = false;
            }
        }
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final int m8631(int i2) {
        return this.f12385[i2 + 1];
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final void m8632(Object obj, int i2, int i3, e0 e0Var) {
        f12373.putObject(obj, m8631(i3) & 1048575, e0Var);
        m8636(i2, i3, obj);
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final void m8633(int i2, Object obj) {
        int i3 = this.f12385[i2 + 2];
        long j = 1048575 & i3;
        if (j != 1048575) {
            qx2.m8727(obj, j, (1 << (i3 >>> 20)) | qx2.f12579.m8276(j, obj));
        }
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final void m8634(int i2, lq lqVar, Object obj) {
        long j;
        Object m6790;
        fr frVar = (fr) lqVar.f9089;
        if ((536870912 & i2) != 0) {
            j = i2 & 1048575;
            lqVar.m6810(2);
            m6790 = frVar.mo4901();
        } else {
            int i3 = i2 & 1048575;
            if (this.f12378) {
                j = i3;
                lqVar.m6810(2);
                m6790 = frVar.mo4875();
            } else {
                j = i3;
                m6790 = lqVar.m6790();
            }
        }
        qx2.m8731(obj, j, m6790);
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final void m8635(int i2, lq lqVar, Object obj) {
        boolean z = (536870912 & i2) != 0;
        fa1 fa1Var = this.f12375;
        int i3 = i2 & 1048575;
        if (z) {
            fa1Var.getClass();
            lqVar.m6811(fa1.m5330(i3, obj), true);
        } else {
            fa1Var.getClass();
            lqVar.m6811(fa1.m5330(i3, obj), false);
        }
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final void m8636(int i2, int i3, Object obj) {
        qx2.m8727(obj, this.f12385[i3 + 2] & 1048575, i2);
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final void m8637(Object obj, int i2, e0 e0Var) {
        f12373.putObject(obj, m8631(i2) & 1048575, e0Var);
        m8633(i2, obj);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final Object m8638(int i2, int i3, Object obj) {
        xb2 m8616 = m8616(i3);
        if (!m8613(i2, i3, obj)) {
            return m8616.mo8627();
        }
        Object object = f12373.getObject(obj, m8631(i3) & 1048575);
        if (m8606(object)) {
            return object;
        }
        fr0 mo8627 = m8616.mo8627();
        if (object != null) {
            m8616.mo8629(mo8627, object);
        }
        return mo8627;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final int m8639(int i2) {
        if (i2 < this.f12386 || i2 > this.f12379) {
            return -1;
        }
        int[] iArr = this.f12385;
        int length = (iArr.length / 3) - 1;
        int i3 = 0;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = iArr[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final void m8640(Object obj, int i2, lq lqVar, xb2 xb2Var, zh0 zh0Var) {
        int mo4902;
        this.f12375.getClass();
        v21 m5330 = fa1.m5330(i2 & 1048575, obj);
        fr frVar = (fr) lqVar.f9089;
        int i3 = lqVar.f9091;
        if ((i3 & 7) != 2) {
            throw c31.m3905();
        }
        do {
            fr0 mo8627 = xb2Var.mo8627();
            lqVar.m6799(mo8627, xb2Var, zh0Var);
            xb2Var.mo8630(mo8627);
            ((pz1) m5330).add(mo8627);
            if (frVar.mo4891() || lqVar.f9092 != 0) {
                return;
            } else {
                mo4902 = frVar.mo4902();
            }
        } while (mo4902 == i3);
        lqVar.f9092 = mo4902;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m8641(int i2, Object obj, Object obj2) {
        int[] iArr = this.f12385;
        int i3 = iArr[i2];
        if (m8613(i3, i2, obj2)) {
            long m8631 = m8631(i2) & 1048575;
            Unsafe unsafe = f12373;
            Object object = unsafe.getObject(obj2, m8631);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i2] + " is present but null: " + obj2);
            }
            xb2 m8616 = m8616(i2);
            if (!m8613(i3, i2, obj)) {
                if (m8606(object)) {
                    fr0 mo8627 = m8616.mo8627();
                    m8616.mo8629(mo8627, object);
                    unsafe.putObject(obj, m8631, mo8627);
                } else {
                    unsafe.putObject(obj, m8631, object);
                }
                m8636(i3, i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m8631);
            if (!m8606(object2)) {
                fr0 mo86272 = m8616.mo8627();
                m8616.mo8629(mo86272, object2);
                unsafe.putObject(obj, m8631, mo86272);
                object2 = mo86272;
            }
            m8616.mo8629(object2, object);
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Object m8642(int i2, Object obj) {
        xb2 m8616 = m8616(i2);
        long m8631 = m8631(i2) & 1048575;
        if (!m8617(i2, obj)) {
            return m8616.mo8627();
        }
        Object object = f12373.getObject(obj, m8631);
        if (m8606(object)) {
            return object;
        }
        fr0 mo8627 = m8616.mo8627();
        if (object != null) {
            m8616.mo8629(mo8627, object);
        }
        return mo8627;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0535, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r16) != false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0546, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r16) != false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x055a, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r16) != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x057c, code lost:
    
        if (r0.m8620(r1, r2, r3, r4, r16) != false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r0.m8613(r12, r2, r1) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0126, code lost:
    
        r10 = m8612(r10, r1);
        r5 = (i.hr) r22.f9939;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        if (r0.m8613(r12, r2, r1) != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0117, code lost:
    
        r5 = m8611(r10, r1);
        r10 = (i.hr) r22.f9939;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0097, code lost:
    
        if (r0.m8613(r12, r2, r1) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0135, code lost:
    
        ((i.hr) r22.f9939).m5914(r12, m8611(r10, r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0115, code lost:
    
        if (r0.m8613(r12, r2, r1) != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0124, code lost:
    
        if (r0.m8613(r12, r2, r1) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0133, code lost:
    
        if (r0.m8613(r12, r2, r1) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0146, code lost:
    
        if (r0.m8613(r12, r2, r1) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014f, code lost:
    
        r18 = m8612(r10, r1);
        r5 = (i.hr) r22.f9939;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x014d, code lost:
    
        if (r0.m8613(r12, r2, r1) != false) goto L68;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0041. Please report as an issue. */
    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8643(Object obj, mz mzVar) {
        int i2;
        int i3;
        hr hrVar;
        int floatToRawIntBits;
        long j;
        hr hrVar2;
        Object object;
        int i4;
        hr hrVar3;
        int i5;
        boolean z;
        int i6;
        boolean z2;
        int i7;
        boolean z3;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        int i10;
        List list;
        boolean z6;
        Object object2;
        int m8611;
        hr hrVar4;
        ql1 ql1Var = this;
        Object obj2 = obj;
        int[] iArr = ql1Var.f12385;
        int length = iArr.length;
        Unsafe unsafe = f12373;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < length) {
            int m8631 = ql1Var.m8631(i13);
            int i15 = iArr[i13];
            int m8607 = m8607(m8631);
            if (m8607 <= 17) {
                int i16 = iArr[i13 + 2];
                int i17 = i16 & i11;
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(obj2, i17);
                    i12 = i17;
                }
                i2 = 1 << (i16 >>> 20);
            } else {
                i2 = 0;
            }
            int i18 = i2;
            long j2 = m8631 & i11;
            switch (m8607) {
                case 0:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        double mo7615 = qx2.f12579.mo7615(j2, obj2);
                        hr hrVar5 = (hr) mzVar.f9939;
                        hrVar5.getClass();
                        hrVar5.m5919(i15, Double.doubleToRawLongBits(mo7615));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        float mo7614 = qx2.f12579.mo7614(j2, obj2);
                        hrVar = (hr) mzVar.f9939;
                        hrVar.getClass();
                        floatToRawIntBits = Float.floatToRawIntBits(mo7614);
                        hrVar.m5896(i15, floatToRawIntBits);
                    }
                    ql1Var = this;
                    break;
                case 2:
                    break;
                case 3:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        obj2 = obj;
                        j = unsafe.getLong(obj2, j2);
                        hrVar2 = (hr) mzVar.f9939;
                        hrVar2.m5911(i15, j);
                        ql1Var = this;
                        break;
                    }
                    obj2 = obj;
                    ql1Var = this;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        ((hr) mzVar.f9939).m5903(i15, qx2.f12579.mo7617(j2, obj2));
                    }
                    ql1Var = this;
                    break;
                case 8:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        object = unsafe.getObject(obj2, j2);
                        if (object instanceof String) {
                            ((hr) mzVar.f9939).m5918(i15, (String) object);
                        }
                        ((hr) mzVar.f9939).m5902(i15, (yl) object);
                    }
                    ql1Var = this;
                    break;
                case 9:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        ((hr) mzVar.f9939).m5917(i15, (e0) unsafe.getObject(obj2, j2), ql1Var.m8616(i13));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        object = unsafe.getObject(obj2, j2);
                        ((hr) mzVar.f9939).m5902(i15, (yl) object);
                    }
                    ql1Var = this;
                    break;
                case 11:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        i4 = unsafe.getInt(obj2, j2);
                        hrVar3 = (hr) mzVar.f9939;
                        hrVar3.m5916(i15, i4);
                    }
                    ql1Var = this;
                    break;
                case 12:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        obj2 = obj;
                        ((hr) mzVar.f9939).m5914(i15, unsafe.getInt(obj2, j2));
                        ql1Var = this;
                        break;
                    }
                    obj2 = obj;
                    ql1Var = this;
                case 13:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        obj2 = obj;
                        floatToRawIntBits = unsafe.getInt(obj2, j2);
                        hrVar = (hr) mzVar.f9939;
                        hrVar.m5896(i15, floatToRawIntBits);
                        ql1Var = this;
                        break;
                    }
                    obj2 = obj;
                    ql1Var = this;
                case 14:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        obj2 = obj;
                        ((hr) mzVar.f9939).m5919(i15, unsafe.getLong(obj2, j2));
                        ql1Var = this;
                        break;
                    }
                    obj2 = obj;
                    ql1Var = this;
                case 15:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        int i19 = unsafe.getInt(obj2, j2);
                        hrVar3 = (hr) mzVar.f9939;
                        i4 = (i19 >> 31) ^ (i19 << 1);
                        hrVar3.m5916(i15, i4);
                    }
                    ql1Var = this;
                    break;
                case 16:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        long j3 = unsafe.getLong(obj2, j2);
                        hrVar2 = (hr) mzVar.f9939;
                        j = (j3 >> 63) ^ (j3 << 1);
                        hrVar2.m5911(i15, j);
                    }
                    ql1Var = this;
                    break;
                case 17:
                    if (ql1Var.m8620(obj2, i13, i12, i14, i18)) {
                        mzVar.m7446(i15, unsafe.getObject(obj2, j2), ql1Var.m8616(i13));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i3 = i12;
                    yb2.m10116(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, false);
                    i12 = i3;
                    break;
                case 19:
                    i3 = i12;
                    yb2.m10113(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, false);
                    i12 = i3;
                    break;
                case 20:
                    i3 = i12;
                    yb2.m10136(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, false);
                    i12 = i3;
                    break;
                case 21:
                    i3 = i12;
                    yb2.m10135(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, false);
                    i12 = i3;
                    break;
                case 22:
                    i3 = i12;
                    yb2.m10114(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, false);
                    i12 = i3;
                    break;
                case 23:
                    i3 = i12;
                    yb2.m10112(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, false);
                    i12 = i3;
                    break;
                case 24:
                    i3 = i12;
                    yb2.m10119(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, false);
                    i12 = i3;
                    break;
                case 25:
                    i3 = i12;
                    yb2.m10115(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, false);
                    i12 = i3;
                    break;
                case 26:
                    i3 = i12;
                    int i20 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj2, j2);
                    bx2 bx2Var = yb2.f16689;
                    if (list2 != null && !list2.isEmpty()) {
                        mzVar.getClass();
                        for (int i21 = 0; i21 < list2.size(); i21++) {
                            ((hr) mzVar.f9939).m5918(i20, (String) list2.get(i21));
                        }
                    }
                    i12 = i3;
                    break;
                case 27:
                    i3 = i12;
                    int i22 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj2, j2);
                    xb2 m8616 = ql1Var.m8616(i13);
                    bx2 bx2Var2 = yb2.f16689;
                    if (list3 != null && !list3.isEmpty()) {
                        mzVar.getClass();
                        for (int i23 = 0; i23 < list3.size(); i23++) {
                            ((hr) mzVar.f9939).m5917(i22, (e0) list3.get(i23), m8616);
                        }
                    }
                    i12 = i3;
                    break;
                case 28:
                    i3 = i12;
                    int i24 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj2, j2);
                    bx2 bx2Var3 = yb2.f16689;
                    if (list4 != null && !list4.isEmpty()) {
                        mzVar.getClass();
                        for (int i25 = 0; i25 < list4.size(); i25++) {
                            ((hr) mzVar.f9939).m5902(i24, (yl) list4.get(i25));
                        }
                    }
                    i12 = i3;
                    break;
                case 29:
                    i3 = i12;
                    i5 = iArr[i13];
                    z = false;
                    yb2.m10134(i5, (List) unsafe.getObject(obj2, j2), mzVar, z);
                    i12 = i3;
                    break;
                case 30:
                    i3 = i12;
                    i6 = iArr[i13];
                    z2 = false;
                    yb2.m10120(i6, (List) unsafe.getObject(obj2, j2), mzVar, z2);
                    i12 = i3;
                    break;
                case 31:
                    i3 = i12;
                    i7 = iArr[i13];
                    z3 = false;
                    yb2.m10137(i7, (List) unsafe.getObject(obj2, j2), mzVar, z3);
                    i12 = i3;
                    break;
                case 32:
                    i3 = i12;
                    i8 = iArr[i13];
                    z4 = false;
                    yb2.m10133(i8, (List) unsafe.getObject(obj2, j2), mzVar, z4);
                    i12 = i3;
                    break;
                case 33:
                    i3 = i12;
                    i9 = iArr[i13];
                    z5 = false;
                    yb2.m10131(i9, (List) unsafe.getObject(obj2, j2), mzVar, z5);
                    i12 = i3;
                    break;
                case 34:
                    i3 = i12;
                    i10 = iArr[i13];
                    list = (List) unsafe.getObject(obj2, j2);
                    z6 = false;
                    yb2.m10132(i10, list, mzVar, z6);
                    i12 = i3;
                    break;
                case 35:
                    i3 = i12;
                    yb2.m10116(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, true);
                    i12 = i3;
                    break;
                case 36:
                    i3 = i12;
                    yb2.m10113(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, true);
                    i12 = i3;
                    break;
                case 37:
                    i3 = i12;
                    yb2.m10136(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, true);
                    i12 = i3;
                    break;
                case 38:
                    i3 = i12;
                    yb2.m10135(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, true);
                    i12 = i3;
                    break;
                case 39:
                    i3 = i12;
                    yb2.m10114(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, true);
                    i12 = i3;
                    break;
                case 40:
                    i3 = i12;
                    yb2.m10112(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, true);
                    i12 = i3;
                    break;
                case 41:
                    i3 = i12;
                    yb2.m10119(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, true);
                    i12 = i3;
                    break;
                case 42:
                    i3 = i12;
                    yb2.m10115(iArr[i13], (List) unsafe.getObject(obj2, j2), mzVar, true);
                    i12 = i3;
                    break;
                case 43:
                    i3 = i12;
                    i5 = iArr[i13];
                    z = true;
                    yb2.m10134(i5, (List) unsafe.getObject(obj2, j2), mzVar, z);
                    i12 = i3;
                    break;
                case 44:
                    i3 = i12;
                    i6 = iArr[i13];
                    z2 = true;
                    yb2.m10120(i6, (List) unsafe.getObject(obj2, j2), mzVar, z2);
                    i12 = i3;
                    break;
                case 45:
                    i3 = i12;
                    i7 = iArr[i13];
                    z3 = true;
                    yb2.m10137(i7, (List) unsafe.getObject(obj2, j2), mzVar, z3);
                    i12 = i3;
                    break;
                case 46:
                    i3 = i12;
                    i8 = iArr[i13];
                    z4 = true;
                    yb2.m10133(i8, (List) unsafe.getObject(obj2, j2), mzVar, z4);
                    i12 = i3;
                    break;
                case 47:
                    i3 = i12;
                    i9 = iArr[i13];
                    z5 = true;
                    yb2.m10131(i9, (List) unsafe.getObject(obj2, j2), mzVar, z5);
                    i12 = i3;
                    break;
                case 48:
                    i3 = i12;
                    i10 = iArr[i13];
                    list = (List) unsafe.getObject(obj2, j2);
                    z6 = true;
                    yb2.m10132(i10, list, mzVar, z6);
                    i12 = i3;
                    break;
                case 49:
                    i3 = i12;
                    int i26 = iArr[i13];
                    List list5 = (List) unsafe.getObject(obj2, j2);
                    xb2 m86162 = ql1Var.m8616(i13);
                    bx2 bx2Var4 = yb2.f16689;
                    if (list5 != null && !list5.isEmpty()) {
                        mzVar.getClass();
                        for (int i27 = 0; i27 < list5.size(); i27++) {
                            mzVar.m7446(i26, list5.get(i27), m86162);
                        }
                    }
                    i12 = i3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj2, j2);
                    if (object3 != null) {
                        Object obj3 = ql1Var.f12384[(i13 / 3) << 1];
                        ql1Var.f12374.getClass();
                        t80 t80Var = ((gh1) obj3).f6189;
                        hr hrVar6 = (hr) mzVar.f9939;
                        hrVar6.getClass();
                        for (Map.Entry entry : ((hh1) object3).entrySet()) {
                            hrVar6.O(i15, 2);
                            hrVar6.m5910(gh1.m5573(t80Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            ij0.m6126(hrVar6, (kc3) t80Var.f13863, 1, key);
                            ij0.m6126(hrVar6, (kc3) t80Var.f13865, 2, value);
                            i12 = i12;
                        }
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                case 51:
                    if (ql1Var.m8613(i15, i13, obj2)) {
                        double doubleValue = ((Double) qx2.f12579.m8279(j2, obj2)).doubleValue();
                        hr hrVar7 = (hr) mzVar.f9939;
                        hrVar7.getClass();
                        long doubleToRawLongBits = Double.doubleToRawLongBits(doubleValue);
                        hrVar7.m5919(i15, doubleToRawLongBits);
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                case 52:
                    if (ql1Var.m8613(i15, i13, obj2)) {
                        float floatValue = ((Float) qx2.f12579.m8279(j2, obj2)).floatValue();
                        hr hrVar8 = (hr) mzVar.f9939;
                        hrVar8.getClass();
                        int floatToRawIntBits2 = Float.floatToRawIntBits(floatValue);
                        hrVar8.m5896(i15, floatToRawIntBits2);
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                case 53:
                    break;
                case 54:
                    break;
                case 55:
                    break;
                case 56:
                    break;
                case 57:
                    break;
                case 58:
                    if (ql1Var.m8613(i15, i13, obj2)) {
                        ((hr) mzVar.f9939).m5903(i15, ((Boolean) qx2.f12579.m8279(j2, obj2)).booleanValue());
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                case 59:
                    if (ql1Var.m8613(i15, i13, obj2)) {
                        object2 = unsafe.getObject(obj2, j2);
                        if (object2 instanceof String) {
                            ((hr) mzVar.f9939).m5918(i15, (String) object2);
                        }
                        ((hr) mzVar.f9939).m5902(i15, (yl) object2);
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                case 60:
                    if (ql1Var.m8613(i15, i13, obj2)) {
                        ((hr) mzVar.f9939).m5917(i15, (e0) unsafe.getObject(obj2, j2), ql1Var.m8616(i13));
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                case 61:
                    if (ql1Var.m8613(i15, i13, obj2)) {
                        object2 = unsafe.getObject(obj2, j2);
                        ((hr) mzVar.f9939).m5902(i15, (yl) object2);
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                case 62:
                    if (ql1Var.m8613(i15, i13, obj2)) {
                        m8611 = m8611(j2, obj2);
                        hrVar4 = (hr) mzVar.f9939;
                        hrVar4.m5916(i15, m8611);
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                case 63:
                    break;
                case 64:
                    break;
                case 65:
                    break;
                case 66:
                    if (ql1Var.m8613(i15, i13, obj2)) {
                        int m86112 = m8611(j2, obj2);
                        hrVar4 = (hr) mzVar.f9939;
                        m8611 = (m86112 >> 31) ^ (m86112 << 1);
                        hrVar4.m5916(i15, m8611);
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                case 67:
                    if (ql1Var.m8613(i15, i13, obj2)) {
                        long m8612 = m8612(j2, obj2);
                        hr hrVar9 = (hr) mzVar.f9939;
                        long m86122 = (m8612 << 1) ^ (m8612 >> 63);
                        hrVar9.m5911(i15, m86122);
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                case 68:
                    if (ql1Var.m8613(i15, i13, obj2)) {
                        mzVar.m7446(i15, unsafe.getObject(obj2, j2), ql1Var.m8616(i13));
                    }
                    i3 = i12;
                    i12 = i3;
                    break;
                default:
                    i3 = i12;
                    i12 = i3;
                    break;
            }
            i13 += 3;
            i11 = 1048575;
        }
        ql1Var.f12376.getClass();
        ((fr0) obj2).unknownFields.m3562(mzVar);
    }
}
