package i;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class te3 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final byte[] f14049 = new byte[0];

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0125, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r4v2, types: [i.zk, java.lang.Object] */
    static {
        String str;
        int i2;
        xl xlVar = xl.f16322;
        xl[] xlVarArr = {p12.m8024("efbbbf"), p12.m8024("feff"), p12.m8024("fffe0000"), p12.m8024("fffe"), p12.m8024("0000feff")};
        ArrayList arrayList = new ArrayList(new s9(xlVarArr, false));
        pr.m8237(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(-1);
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 < 5) {
                xl xlVar2 = xlVarArr[i4];
                int i6 = i5 + 1;
                int size2 = arrayList.size();
                int size3 = arrayList.size();
                if (size2 < 0) {
                    str = f30.m5269(size2, "fromIndex (0) is greater than toIndex (", ").");
                    break;
                }
                if (size2 > size3) {
                    throw new IndexOutOfBoundsException("toIndex (" + size2 + ") is greater than size (" + size3 + ").");
                }
                int i7 = size2 - 1;
                int i8 = 0;
                while (true) {
                    if (i8 > i7) {
                        i2 = -(i8 + 1);
                        break;
                    }
                    i2 = (i8 + i7) >>> 1;
                    int m5584 = gi.m5584((Comparable) arrayList.get(i2), xlVar2);
                    if (m5584 < 0) {
                        i8 = i2 + 1;
                    } else if (m5584 > 0) {
                        i7 = i2 - 1;
                    }
                }
                arrayList2.set(i2, Integer.valueOf(i5));
                i4++;
                i5 = i6;
            } else {
                if (((xl) arrayList.get(0)).mo9134() > 0) {
                    int i9 = 0;
                    while (i9 < arrayList.size()) {
                        xl xlVar3 = (xl) arrayList.get(i9);
                        int i10 = i9 + 1;
                        int i11 = i10;
                        while (i11 < arrayList.size()) {
                            xl xlVar4 = (xl) arrayList.get(i11);
                            xlVar4.getClass();
                            xlVar3.getClass();
                            if (xlVar4.mo9130(0, xlVar3, xlVar3.mo9134())) {
                                if (xlVar4.mo9134() == xlVar3.mo9134()) {
                                    c53.m3926(xlVar4, "duplicate option: ");
                                    return;
                                } else if (((Number) arrayList2.get(i11)).intValue() > ((Number) arrayList2.get(i9)).intValue()) {
                                    arrayList.remove(i11);
                                    ((Number) arrayList2.remove(i11)).intValue();
                                } else {
                                    i11++;
                                }
                            }
                        }
                        i9 = i10;
                    }
                    ?? obj = new Object();
                    qe3.m8496(0L, obj, 0, arrayList, 0, arrayList.size(), arrayList2);
                    int i12 = (int) (obj.f17356 / 4);
                    int[] iArr = new int[i12];
                    for (int i13 = 0; i13 < i12; i13++) {
                        iArr[i13] = obj.readInt();
                    }
                    return;
                }
                str = "the empty byte string is not a supported option";
            }
        }
        jk.m6316(str);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String m9307(int i2, int i3, String str) {
        str.getClass();
        int m9317 = m9317(i2, i3, str);
        return str.substring(m9317, m9318(m9317, i3, str));
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final int m9308(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' > c || c >= 'G') {
            return -1;
        }
        return c - '7';
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final int m9309(kl klVar) {
        klVar.getClass();
        return (klVar.readByte() & 255) | ((klVar.readByte() & 255) << 16) | ((klVar.readByte() & 255) << 8);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final String[] m9310(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i2]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i2++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final boolean m9311(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final int m9312(int i2, String str) {
        if (str == null) {
            return i2;
        }
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i2;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final int m9313(zk zkVar) {
        int i2 = 0;
        while (!zkVar.m10396() && zkVar.m10394(0L) == 61) {
            i2++;
            zkVar.readByte();
        }
        return i2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final int m9314(int i2, int i3, String str, String str2) {
        str.getClass();
        while (i2 < i3) {
            if (cj2.m3991(str2, str.charAt(i2))) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final int m9315(String str, char c, int i2, int i3) {
        str.getClass();
        while (i2 < i3) {
            if (str.charAt(i2) == c) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final void m9316(m70 m70Var, zu1 zu1Var) {
        m70Var.getClass();
        zu1Var.getClass();
        try {
            m70Var.f9455.mo7183(zu1Var);
        } catch (FileNotFoundException unused) {
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final int m9317(int i2, int i3, String str) {
        str.getClass();
        while (i2 < i3) {
            char charAt = str.charAt(i2);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final int m9318(int i2, int i3, String str) {
        str.getClass();
        int i4 = i3 - 1;
        if (i2 > i4) {
            return i2;
        }
        while (true) {
            char charAt = str.charAt(i4);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i4 + 1;
            }
            if (i4 == i2) {
                return i2;
            }
            i4--;
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final boolean m9319(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length == 0 || strArr2 == null || (strArr2.length) == 0) {
            return false;
        }
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final int m9320(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (y21.m10004(charAt, 31) <= 0 || y21.m10004(charAt, 127) >= 0) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final void m9321(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final void m9322(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("length=" + j + ", offset=" + j2 + ", count=" + j2);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final void m9323(wj0 wj0Var, zu1 zu1Var) {
        wj0Var.getClass();
        try {
            IOException iOException = null;
            for (zu1 zu1Var2 : wj0Var.mo7187(zu1Var)) {
                try {
                    if (wj0Var.m9807(zu1Var2).f3548) {
                        m9323(wj0Var, zu1Var2);
                    }
                    wj0Var.mo7183(zu1Var2);
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }
}
