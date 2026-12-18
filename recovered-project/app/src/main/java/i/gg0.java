package i;

import java.io.RandomAccessFile;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class gg0 implements j82 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Serializable f6172;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f6173;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Object f6174;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f6175;

    public gg0() {
        this(16);
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [int[], java.io.Serializable] */
    public gg0(int i2) {
        int i3 = 16;
        int max = Math.max(16, ((int) (i2 / 0.65f)) + 1);
        while (i3 < max && i3 > 0) {
            i3 <<= 1;
        }
        i3 = i3 <= 0 ? 1073741824 : i3;
        this.f6172 = new int[i3];
        this.f6174 = new byte[i3];
        this.f6175 = Math.max(1, (int) (i3 * 0.65f));
    }

    public gg0(String str) {
        this.f6173 = 0;
        this.f6175 = 0;
        this.f6174 = new qb1();
        String trim = str.trim();
        this.f6172 = trim;
        this.f6175 = trim.length();
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static boolean m5543(int i2) {
        return i2 == 32 || i2 == 10 || i2 == 13 || i2 == 9;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static int m5544(int i2) {
        int i3 = (i2 ^ (i2 >>> 16)) * 2146121005;
        int i4 = (i3 ^ (i3 >>> 15)) * (-2073254261);
        return i4 ^ (i4 >>> 16);
    }

    public boolean O() {
        m5568();
        int i2 = this.f6173;
        if (i2 == this.f6175 || ((String) this.f6172).charAt(i2) != ',') {
            return false;
        }
        this.f6173++;
        m5568();
        return true;
    }

    @Override // i.j82
    public void close() {
        m5559((byte) 8);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean m5545() {
        return this.f6173 == this.f6175;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public void m5546(j82 j82Var) {
        j82 j82Var2;
        int i2 = 0;
        int i3 = 0;
        while (i2 < this.f6173) {
            byte b = ((byte[]) this.f6174)[i2];
            if (b == 0) {
                j82Var2 = j82Var;
                float[] fArr = (float[]) this.f6172;
                int i4 = i3 + 1;
                float f = fArr[i3];
                i3 += 2;
                j82Var2.mo5560(f, fArr[i4]);
            } else if (b == 1) {
                j82Var2 = j82Var;
                float[] fArr2 = (float[]) this.f6172;
                int i5 = i3 + 1;
                float f2 = fArr2[i3];
                i3 += 2;
                j82Var2.mo5553(f2, fArr2[i5]);
            } else if (b == 2) {
                j82Var2 = j82Var;
                float[] fArr3 = (float[]) this.f6172;
                float f3 = fArr3[i3];
                float f4 = fArr3[i3 + 1];
                float f5 = fArr3[i3 + 2];
                float f6 = fArr3[i3 + 3];
                int i6 = i3 + 5;
                float f7 = fArr3[i3 + 4];
                i3 += 6;
                j82Var2.mo5562(f3, f4, f5, f6, f7, fArr3[i6]);
            } else if (b == 3) {
                j82Var2 = j82Var;
                float[] fArr4 = (float[]) this.f6172;
                float f8 = fArr4[i3];
                float f9 = fArr4[i3 + 1];
                int i7 = i3 + 3;
                float f10 = fArr4[i3 + 2];
                i3 += 4;
                j82Var2.mo5561(f8, f9, f10, fArr4[i7]);
            } else if (b != 8) {
                boolean z = (b & 2) != 0;
                boolean z2 = b & 1;
                float[] fArr5 = (float[]) this.f6172;
                float f11 = fArr5[i3];
                float f12 = fArr5[i3 + 1];
                float f13 = fArr5[i3 + 2];
                int i8 = i3 + 4;
                float f14 = fArr5[i3 + 3];
                i3 += 5;
                j82 j82Var3 = j82Var;
                j82Var3.mo5555(f11, f12, f13, z, z2, f14, fArr5[i8]);
                j82Var2 = j82Var3;
            } else {
                j82Var2 = j82Var;
                j82Var2.close();
            }
            i2++;
            j82Var = j82Var2;
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m5547() {
        if (this.f6173 != 0) {
            Arrays.fill((byte[]) this.f6174, (byte) 0);
            this.f6173 = 0;
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean m5548(char c) {
        int i2 = this.f6173;
        boolean z = i2 < this.f6175 && ((String) this.f6172).charAt(i2) == c;
        if (z) {
            this.f6173++;
        }
        return z;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public Boolean m5549(Object obj) {
        char charAt;
        if (obj != null) {
            O();
            int i2 = this.f6173;
            if (i2 != this.f6175 && ((charAt = ((String) this.f6172).charAt(i2)) == '0' || charAt == '1')) {
                this.f6173++;
                return Boolean.valueOf(charAt == '1');
            }
        }
        return null;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public float m5550(float f) {
        if (Float.isNaN(f)) {
            return Float.NaN;
        }
        O();
        return m5566();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [float[], java.lang.Object, java.io.Serializable] */
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public void m5551(int i2) {
        float[] fArr = (float[]) this.f6172;
        int length = fArr.length;
        if (length < this.f6175 + i2) {
            ?? r4 = new float[length << 1];
            System.arraycopy(fArr, 0, r4, 0, length);
            this.f6172 = r4;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean m5552(String str) {
        int length = str.length();
        int i2 = this.f6173;
        boolean z = i2 <= this.f6175 - length && ((String) this.f6172).substring(i2, i2 + length).equals(str);
        if (z) {
            this.f6173 += length;
        }
        return z;
    }

    @Override // i.j82
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void mo5553(float f, float f2) {
        m5559((byte) 1);
        m5551(2);
        float[] fArr = (float[]) this.f6172;
        int i2 = this.f6175;
        int i3 = i2 + 1;
        this.f6175 = i3;
        fArr[i2] = f;
        this.f6175 = i2 + 2;
        fArr[i3] = f2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m5554(int i2) {
        m5558(i2, 128);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.j82
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void mo5555(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        m5559((byte) ((z ? 2 : 0) | 4 | (z2 ? 1 : 0)));
        m5551(5);
        float[] fArr = (float[]) this.f6172;
        int i2 = this.f6175;
        int i3 = i2 + 1;
        this.f6175 = i3;
        fArr[i2] = f;
        int i4 = i2 + 2;
        this.f6175 = i4;
        fArr[i3] = f2;
        int i5 = i2 + 3;
        this.f6175 = i5;
        fArr[i4] = f3;
        int i6 = i2 + 4;
        this.f6175 = i6;
        fArr[i5] = f4;
        this.f6175 = i2 + 5;
        fArr[i6] = f5;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean m5556(int i2, byte b) {
        int length = ((int[]) this.f6172).length - 1;
        int m5544 = m5544(i2);
        while (true) {
            int i3 = m5544 & length;
            byte[] bArr = (byte[]) this.f6174;
            byte b2 = bArr[i3];
            if (b2 == 0) {
                bArr[i3] = b;
                ((int[]) this.f6172)[i3] = i2;
                this.f6173++;
                return true;
            }
            if (((int[]) this.f6172)[i3] == i2 && b2 == b) {
                return false;
            }
            m5544 = i3 + 1;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int m5557() {
        int i2 = this.f6173;
        int i3 = this.f6175;
        if (i2 == i3) {
            return -1;
        }
        int i4 = i2 + 1;
        this.f6173 = i4;
        if (i4 < i3) {
            return ((String) this.f6172).charAt(i4);
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [int[], java.io.Serializable] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean m5558(int i2, int i3) {
        if (this.f6173 + 1 > this.f6175) {
            int[] iArr = (int[]) this.f6172;
            byte[] bArr = (byte[]) this.f6174;
            int length = iArr.length;
            int i4 = length << 1;
            if (i4 <= 0) {
                throw new OutOfMemoryError();
            }
            this.f6172 = new int[i4];
            this.f6174 = new byte[i4];
            this.f6175 = Math.max(1, (int) (i4 * 0.65f));
            this.f6173 = 0;
            for (int i5 = 0; i5 < length; i5++) {
                byte b = bArr[i5];
                if (b != 0) {
                    m5556(iArr[i5], b);
                }
            }
        }
        return m5556(i2, (byte) (i3 | 128));
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m5559(byte b) {
        int i2 = this.f6173;
        byte[] bArr = (byte[]) this.f6174;
        int length = bArr.length;
        if (i2 == length) {
            byte[] bArr2 = new byte[length << 1];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            this.f6174 = bArr2;
        }
        byte[] bArr3 = (byte[]) this.f6174;
        int i3 = this.f6173;
        this.f6173 = i3 + 1;
        bArr3[i3] = b;
    }

    @Override // i.j82
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void mo5560(float f, float f2) {
        m5559((byte) 0);
        m5551(2);
        float[] fArr = (float[]) this.f6172;
        int i2 = this.f6175;
        int i3 = i2 + 1;
        this.f6175 = i3;
        fArr[i2] = f;
        this.f6175 = i2 + 2;
        fArr[i3] = f2;
    }

    @Override // i.j82
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void mo5561(float f, float f2, float f3, float f4) {
        m5559((byte) 3);
        m5551(4);
        float[] fArr = (float[]) this.f6172;
        int i2 = this.f6175;
        int i3 = i2 + 1;
        this.f6175 = i3;
        fArr[i2] = f;
        int i4 = i2 + 2;
        this.f6175 = i4;
        fArr[i3] = f2;
        int i5 = i2 + 3;
        this.f6175 = i5;
        fArr[i4] = f3;
        this.f6175 = i2 + 4;
        fArr[i5] = f4;
    }

    @Override // i.j82
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void mo5562(float f, float f2, float f3, float f4, float f5, float f6) {
        m5559((byte) 2);
        m5551(6);
        float[] fArr = (float[]) this.f6172;
        int i2 = this.f6175;
        int i3 = i2 + 1;
        this.f6175 = i3;
        fArr[i2] = f;
        int i4 = i2 + 2;
        this.f6175 = i4;
        fArr[i3] = f2;
        int i5 = i2 + 3;
        this.f6175 = i5;
        fArr[i4] = f3;
        int i6 = i2 + 4;
        this.f6175 = i6;
        fArr[i5] = f4;
        int i7 = i2 + 5;
        this.f6175 = i7;
        fArr[i6] = f5;
        this.f6175 = i2 + 6;
        fArr[i7] = f6;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public void m5563(RandomAccessFile randomAccessFile, byte[] bArr) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = (int[]) this.f6172;
            if (i2 >= iArr.length) {
                break;
            }
            if (((byte[]) this.f6174)[i2] != 0) {
                int i4 = iArr[i2];
                if (i3 > bArr.length - 4) {
                    randomAccessFile.write(bArr, 0, i3);
                    i3 = 0;
                }
                bArr[i3] = (byte) (i4 >>> 24);
                bArr[i3 + 1] = (byte) (i4 >>> 16);
                int i5 = i3 + 3;
                bArr[i3 + 2] = (byte) (i4 >>> 8);
                i3 += 4;
                bArr[i5] = (byte) i4;
            }
            i2++;
        }
        if (i3 > 0) {
            randomAccessFile.write(bArr, 0, i3);
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public c82 m5564() {
        float m5566 = m5566();
        if (Float.isNaN(m5566)) {
            return null;
        }
        int m5570 = m5570();
        return m5570 == 0 ? new c82(m5566, 1) : new c82(m5566, m5570);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public String m5565() {
        int m5557;
        String str = (String) this.f6172;
        if (m5545()) {
            return null;
        }
        int i2 = this.f6173;
        char charAt = str.charAt(i2);
        if (charAt != '\'' && charAt != '\"') {
            return null;
        }
        do {
            m5557 = m5557();
            if (m5557 == -1) {
                this.f6173 = i2;
                return null;
            }
        } while (m5557 != charAt);
        int i3 = this.f6173;
        this.f6173 = i3 + 1;
        return str.substring(i2 + 1, i3);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public float m5566() {
        qb1 qb1Var = (qb1) this.f6174;
        float m8391 = qb1Var.m8391(this.f6173, this.f6175, (String) this.f6172);
        if (!Float.isNaN(m8391)) {
            this.f6173 = qb1Var.f12167;
        }
        return m8391;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public float m5567() {
        O();
        qb1 qb1Var = (qb1) this.f6174;
        float m8391 = qb1Var.m8391(this.f6173, this.f6175, (String) this.f6172);
        if (!Float.isNaN(m8391)) {
            this.f6173 = qb1Var.f12167;
        }
        return m8391;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public void m5568() {
        while (true) {
            int i2 = this.f6173;
            if (i2 >= this.f6175 || !m5543(((String) this.f6172).charAt(i2))) {
                return;
            } else {
                this.f6173++;
            }
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public String m5569(char c) {
        String str = (String) this.f6172;
        if (!m5545()) {
            char charAt = str.charAt(this.f6173);
            if (!m5543(charAt) && charAt != c) {
                int i2 = this.f6173;
                int m5557 = m5557();
                while (m5557 != -1 && m5557 != c && !m5543(m5557)) {
                    m5557 = m5557();
                }
                return str.substring(i2, this.f6173);
            }
        }
        return null;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int m5570() {
        String str = (String) this.f6172;
        if (!m5545()) {
            char charAt = str.charAt(this.f6173);
            int i2 = this.f6173;
            if (charAt == '%') {
                this.f6173 = i2 + 1;
                return 9;
            }
            if (i2 <= this.f6175 - 2) {
                try {
                    int m10455 = zw1.m10455(str.substring(i2, i2 + 2).toLowerCase(Locale.US));
                    this.f6173 += 2;
                    return m10455;
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return 0;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public Integer m5571() {
        int i2 = this.f6173;
        if (i2 == this.f6175) {
            return null;
        }
        String str = (String) this.f6172;
        this.f6173 = i2 + 1;
        return Integer.valueOf(str.charAt(i2));
    }
}
