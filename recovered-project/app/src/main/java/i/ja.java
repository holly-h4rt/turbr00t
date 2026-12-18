package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ja extends gi {
    /* renamed from: ۦۙۖ */
    public static void m6208(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        objArr.getClass();
        objArr2.getClass();
        System.arraycopy(objArr, i3, objArr2, i2, i4 - i3);
    }

    /* renamed from: ۦۙۗ */
    public static Object[] m6209(int i2, int i3, Object[] objArr) {
        objArr.getClass();
        gi.m5577(i3, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i2, i3);
        copyOfRange.getClass();
        return copyOfRange;
    }

    /* renamed from: ۦۙۘ */
    public static void m6210(Object[] objArr, Object obj, int i2, int i3) {
        objArr.getClass();
        Arrays.fill(objArr, i2, i3, obj);
    }

    /* renamed from: ۦۙۙ */
    public static /* synthetic */ void m6211(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        m6208(objArr, objArr2, 0, i2, i3);
    }

    /* renamed from: ۦۙۚ */
    public static byte[] m6212(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        gi.m5577(i3, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i2, i3);
        copyOfRange.getClass();
        return copyOfRange;
    }

    /* renamed from: ۦۙ۟ */
    public static void m6213(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        iArr.getClass();
        iArr2.getClass();
        System.arraycopy(iArr, i3, iArr2, i2, i4 - i3);
    }

    /* renamed from: ۦۙ۠ */
    public static void m6214(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
        bArr.getClass();
        bArr2.getClass();
        System.arraycopy(bArr, i3, bArr2, i2, i4 - i3);
    }

    /* renamed from: ۦۙۡ */
    public static cd2 m6215(Object[] objArr) {
        return objArr.length == 0 ? zf0.f17301 : new ia(objArr, 0);
    }

    /* renamed from: ۦۙۢ */
    public static boolean m6216(Object[] objArr, Object[] objArr2) {
        if (objArr != objArr2) {
            int length = objArr.length;
            if (length != objArr2.length) {
                return false;
            }
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = objArr[i2];
                Object obj2 = objArr2[i2];
                if (obj != obj2) {
                    if (obj == null || obj2 == null) {
                        return false;
                    }
                    if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                        if (!m6216((Object[]) obj, (Object[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                        if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                        if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                        if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                        if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                        if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                        if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                        if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                        if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            return false;
                        }
                    } else if (!obj.equals(obj2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: ۦۚۖ */
    public static final void m6217(Object[] objArr, LinkedHashSet linkedHashSet) {
        objArr.getClass();
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
    }

    /* renamed from: ۦۚۗ */
    public static List m6218(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return xf0.f16260;
        }
        if (length == 1) {
            return qe3.m8502(objArr[0]);
        }
        List asList = Arrays.asList(Arrays.copyOf(objArr, length));
        asList.getClass();
        return asList;
    }

    /* renamed from: ۦۚۚ */
    public static Set m6219(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return ag0.f2710;
        }
        if (length == 1) {
            return bd3.m3770(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(kh1.m6547(length));
        m6217(objArr, linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: ۦۚۜ */
    public static String m6220(Object[] objArr, String str, String str2, String str3, mq0 mq0Var, int i2) {
        if ((i2 & 32) != 0) {
            mq0Var = null;
        }
        objArr.getClass();
        StringBuilder sb = new StringBuilder();
        m6221(objArr, sb, str, str2, str3, "...", mq0Var);
        return sb.toString();
    }

    /* renamed from: ۦۚ۟ */
    public static final void m6221(Object[] objArr, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, mq0 mq0Var) {
        objArr.getClass();
        sb.append(charSequence2);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            uv2.m9559(sb, obj, mq0Var);
        }
        sb.append(charSequence3);
    }

    /* renamed from: ۦۚ۠ */
    public static char m6222(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        jk.m6316("Array has more than one element.");
        return (char) 0;
    }

    /* renamed from: ۦۚۡ */
    public static Object m6223(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        jk.m6316("Array has more than one element.");
        return null;
    }

    /* renamed from: ۦۚۢ */
    public static Object m6224(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length != 0) {
            return objArr[length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: ۦۚۤ */
    public static Object m6225(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    /* renamed from: ۦۚۥ */
    public static Integer m6226(int i2, int[] iArr) {
        if (i2 < 0 || i2 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i2]);
    }

    /* renamed from: ۦۚۦ */
    public static ArrayList m6227(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۚۧ */
    public static Object m6228(Object[] objArr) {
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: ۦۚۨ */
    public static int m6229(Object[] objArr, Object obj) {
        objArr.getClass();
        int i2 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i2 < length) {
                if (objArr[i2] == null) {
                    return i2;
                }
                i2++;
            }
        } else {
            int length2 = objArr.length;
            while (i2 < length2) {
                if (obj.equals(objArr[i2])) {
                    return i2;
                }
                i2++;
            }
        }
        return -1;
    }

    /* renamed from: ۦۚ۫ */
    public static Object m6230(int i2, Object[] objArr) {
        objArr.getClass();
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }
}
