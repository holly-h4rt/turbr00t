package i;

import com.google.android.gms.common.util.GmsVersion;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q12 {

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final char[] f11936 = new char[0];

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public char[] f11937;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public ArrayList f11938;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f11939;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f11940;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f11941;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public String f11942;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f11943;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public char[] f11944;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public char[] f11945;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final bl f11946;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f11947;

    public q12(qi2 qi2Var, bl blVar) {
        this.f11946 = blVar;
    }

    public final String toString() {
        try {
            return m8296();
        } catch (IOException unused) {
            return "TextBuffer: Exception when reading contents";
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m8291(int i2) {
        if (i2 > 5000000) {
            throw new IOException(String.format("String length (%d) exceeds the maximum length (%d)", Integer.valueOf(i2), Integer.valueOf(GmsVersion.VERSION_LONGHORN)));
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int m8292() {
        if (this.f11947 >= 0) {
            return this.f11940;
        }
        char[] cArr = this.f11937;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.f11942;
        if (str != null) {
            return str.length();
        }
        return this.f11941 + this.f11943;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m8293(int i2) {
        int i3 = this.f11940;
        this.f11940 = 0;
        char[] cArr = this.f11945;
        this.f11945 = null;
        int i4 = this.f11947;
        this.f11947 = -1;
        int i5 = i2 + i3;
        char[] cArr2 = this.f11944;
        if (cArr2 == null || i5 > cArr2.length) {
            cArr2 = m8302(i5);
            this.f11944 = cArr2;
        }
        if (i3 > 0) {
            System.arraycopy(cArr, i4, cArr2, 0, i3);
        }
        this.f11943 = 0;
        this.f11941 = i3;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final char[] m8294() {
        this.f11947 = -1;
        this.f11941 = 0;
        this.f11940 = 0;
        this.f11945 = null;
        this.f11942 = null;
        this.f11937 = null;
        if (this.f11939) {
            m8301();
        }
        char[] cArr = this.f11944;
        if (cArr != null) {
            return cArr;
        }
        char[] m8302 = m8302(0);
        this.f11944 = m8302;
        return m8302;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
    
        if (r1 > 65536) goto L9;
     */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8295() {
        ArrayList arrayList = this.f11938;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f11938 = arrayList;
        }
        char[] cArr = this.f11944;
        this.f11939 = true;
        arrayList.add(cArr);
        int i2 = this.f11943;
        int length = cArr.length;
        this.f11943 = i2 + length;
        this.f11941 = 0;
        int i3 = length + (length >> 1);
        int i4 = i3 >= 500 ? 65536 : 500;
        i3 = i4;
        this.f11944 = new char[i3];
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String m8296() {
        String str = this.f11942;
        if (str == null) {
            char[] cArr = this.f11937;
            if (cArr != null) {
                str = new String(cArr);
            } else if (this.f11947 >= 0) {
                int i2 = this.f11940;
                if (i2 >= 1) {
                    m8291(i2);
                    str = new String(this.f11945, this.f11947, this.f11940);
                }
                str = "";
            } else {
                int i3 = this.f11943;
                int i4 = this.f11941;
                if (i3 == 0) {
                    if (i4 != 0) {
                        m8291(i4);
                        str = new String(this.f11944, 0, i4);
                    }
                    str = "";
                } else {
                    int i5 = i3 + i4;
                    m8291(i5);
                    StringBuilder sb = new StringBuilder(i5);
                    ArrayList arrayList = this.f11938;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            char[] cArr2 = (char[]) this.f11938.get(i6);
                            sb.append(cArr2, 0, cArr2.length);
                        }
                    }
                    sb.append(this.f11944, 0, this.f11941);
                    str = sb.toString();
                }
            }
            this.f11942 = str;
        }
        return str;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final char[] m8297() {
        int i2;
        int i3 = this.f11947;
        if (i3 >= 0) {
            return this.f11945;
        }
        char[] cArr = this.f11937;
        if (cArr == null) {
            String str = this.f11942;
            if (str != null) {
                char[] charArray = str.toCharArray();
                this.f11937 = charArray;
                return charArray;
            }
            boolean z = this.f11939;
            char[] cArr2 = f11936;
            if (!z) {
                char[] cArr3 = this.f11944;
                return cArr3 == null ? cArr2 : cArr3;
            }
            if (cArr == null) {
                if (str != null) {
                    cArr2 = str.toCharArray();
                } else if (i3 >= 0) {
                    int i4 = this.f11940;
                    if (i4 >= 1) {
                        m8291(i4);
                        int i5 = this.f11947;
                        char[] cArr4 = this.f11945;
                        cArr2 = i5 == 0 ? Arrays.copyOf(cArr4, i4) : Arrays.copyOfRange(cArr4, i5, i4 + i5);
                    }
                } else {
                    int m8292 = m8292();
                    if (m8292 >= 1) {
                        m8291(m8292);
                        cArr2 = new char[m8292];
                        ArrayList arrayList = this.f11938;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            i2 = 0;
                            for (int i6 = 0; i6 < size; i6++) {
                                char[] cArr5 = (char[]) this.f11938.get(i6);
                                int length = cArr5.length;
                                System.arraycopy(cArr5, 0, cArr2, i2, length);
                                i2 += length;
                            }
                        } else {
                            i2 = 0;
                        }
                        System.arraycopy(this.f11944, 0, cArr2, i2, this.f11941);
                    }
                }
                this.f11937 = cArr2;
                return cArr2;
            }
        }
        return cArr;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m8298(char[] cArr, int i2, int i3) {
        this.f11942 = null;
        this.f11937 = null;
        this.f11945 = cArr;
        this.f11947 = i2;
        this.f11940 = i3;
        if (this.f11939) {
            m8301();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
    
        if (r0 > 65536) goto L9;
     */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final char[] m8299() {
        ArrayList arrayList = this.f11938;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f11938 = arrayList;
        }
        this.f11939 = true;
        arrayList.add(this.f11944);
        int length = this.f11944.length;
        int i2 = this.f11943 + length;
        this.f11943 = i2;
        this.f11941 = 0;
        m8291(i2);
        int i3 = length + (length >> 1);
        int i4 = i3 >= 500 ? 65536 : 500;
        i3 = i4;
        char[] cArr = new char[i3];
        this.f11944 = cArr;
        return cArr;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final char[] m8300() {
        if (this.f11947 >= 0) {
            m8293(1);
        } else {
            char[] cArr = this.f11944;
            if (cArr == null) {
                this.f11944 = m8302(0);
            } else if (this.f11941 >= cArr.length) {
                m8295();
            }
        }
        return this.f11944;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8301() {
        this.f11939 = false;
        this.f11938.clear();
        this.f11943 = 0;
        this.f11941 = 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final char[] m8302(int i2) {
        return this.f11946.m3797(2, i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m8303(boolean z) {
        int m9380;
        char[] cArr;
        int i2 = this.f11947;
        if (i2 < 0 || (cArr = this.f11945) == null) {
            char[] cArr2 = this.f11944;
            int i3 = this.f11941;
            if (!z) {
                return tq1.m9380(cArr2, 0, i3);
            }
            m9380 = tq1.m9380(cArr2, 1, i3 - 1);
        } else {
            int i4 = this.f11940;
            if (!z) {
                return tq1.m9380(cArr, i2, i4);
            }
            m9380 = tq1.m9380(cArr, i2 + 1, i4 - 1);
        }
        return -m9380;
    }
}
