package i;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e80 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f4912;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final byte[] f4913;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int f4915;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final long f4916;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f4917;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final byte[] f4918;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f4919 = new ArrayList();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f4914 = new ArrayList();

    public e80(byte[] bArr) {
        int i2;
        this.f4912 = -1;
        int i3 = 512;
        this.f4915 = 512;
        this.f4916 = Long.MAX_VALUE;
        this.f4918 = bArr;
        int i4 = 0;
        int i5 = 12;
        m5090(0, 12);
        int length = bArr.length;
        if (length > 65535) {
            vk0.m9708("DNS message too large");
            throw null;
        }
        this.f4917 = m5094(2);
        for (int i6 = 0; i6 < m5094(4); i6++) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int m5092 = m5092(i5, byteArrayOutputStream);
            m5090(m5092, 4);
            byteArrayOutputStream.write(bArr, m5092, 4);
            this.f4919.add(byteArrayOutputStream.toByteArray());
            i5 = m5092 + 4;
        }
        int m5094 = m5094(10) + m5094(8) + m5094(6);
        while (i4 < m5094) {
            int m50922 = m5092(i5, null);
            m5090(m50922, 10);
            int m50942 = m5094(m50922);
            int m50943 = m5094(m50922 + 8);
            m5090(m50922 + 10, m50943);
            if (m50942 == 41) {
                if (this.f4912 < 0) {
                    if (i4 >= m5094(8) + m5094(6)) {
                        this.f4912 = i5;
                        this.f4915 = Math.max(i3, m5094(m50922 + 2));
                        byte[] bArr2 = new byte[m50943 + 11];
                        this.f4913 = bArr2;
                        System.arraycopy(bArr, m50922, bArr2, 1, m50943 + 10);
                        i2 = i4;
                    }
                }
                vk0.m9708("Invalid OPT placement");
                throw null;
            }
            int i7 = m50922 + 4;
            this.f4914.add(Integer.valueOf(i7));
            i2 = i4;
            this.f4916 = Math.min(this.f4916, m5093(i7));
            i5 = m50943 + 10 + m50922;
            i4 = i2 + 1;
            i3 = 512;
        }
        if (i5 == length) {
            return;
        }
        vk0.m9708("Invalid DNS message length");
        throw null;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m5090(int i2, int i3) {
        if (i2 < 0 || i3 > this.f4918.length - i2) {
            vk0.m9708("Truncated DNS message");
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final byte[] m5091(int i2) {
        boolean z;
        int i3 = this.f4917;
        if ((32768 & i3) != 0) {
            return null;
        }
        ArrayList arrayList = this.f4919;
        if (arrayList.isEmpty()) {
            return null;
        }
        int min = Math.min(this.f4915, i2 == 6 ? 65527 : 65467);
        byte[] bArr = this.f4913;
        int i4 = 12;
        int i5 = (bArr != null ? 11 : 0) + 12;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            int length = ((byte[]) it.next()).length;
            if (length > min - i5) {
                i5 = (bArr != null ? 11 : 0) + 12;
                z = true;
            } else {
                i5 += length;
            }
        }
        byte[] bArr2 = new byte[i5];
        byte[] bArr3 = this.f4918;
        bArr2[0] = bArr3[0];
        bArr2[1] = bArr3[1];
        int i6 = (i3 & 30992) | 32898 | (z ? 512 : 0);
        bArr2[2] = (byte) (i6 >>> 8);
        bArr2[3] = (byte) i6;
        if (!z) {
            bArr2[4] = bArr3[4];
            bArr2[5] = bArr3[5];
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArr4 = (byte[]) it2.next();
                int length2 = bArr4.length;
                System.arraycopy(bArr4, 0, bArr2, i4, length2);
                i4 += length2;
            }
        }
        if (bArr != null) {
            bArr2[11] = 1;
            bArr2[i4 + 2] = 41;
            bArr2[i4 + 3] = (byte) (min >>> 8);
            bArr2[i4 + 4] = (byte) min;
            bArr2[i4 + 7] = (byte) (bArr[7] & 128);
        }
        return bArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0032, code lost:
    
        r11 = "Invalid DNS compression";
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m5092(int i2, ByteArrayOutputStream byteArrayOutputStream) {
        int i3;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            m5090(i2, 1);
            byte[] bArr = this.f4918;
            byte b = bArr[i2];
            int i7 = b & 255;
            if ((b & 192) == 192) {
                m5090(i2, 2);
                int i8 = ((b & 63) << 8) | (bArr[i2 + 1] & 255);
                if (i8 >= i2 || (i6 = i6 + 1) > 128) {
                    break;
                }
                if (i4 < 0) {
                    i4 = i2 + 2;
                }
                i2 = i8;
            } else {
                if (i7 > 63 || (i5 = i5 + (i3 = i7 + 1)) > 255) {
                    break;
                }
                m5090(i2 + 1, i7);
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.write(i7);
                    for (int i9 = 1; i9 <= i7; i9++) {
                        byteArrayOutputStream.write(bArr[i2 + i9] & 255);
                    }
                }
                i2 += i3;
                if (i7 == 0) {
                    return i4 < 0 ? i2 : i4;
                }
            }
        }
        String str = "Invalid DNS name";
        vk0.m9708(str);
        return 0;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final long m5093(int i2) {
        if (this.f4918[i2] < 0) {
            return 0L;
        }
        return (r5[i2 + 3] & 255) | ((r0 & 255) << 24) | ((r5[i2 + 1] & 255) << 16) | ((r5[i2 + 2] & 255) << 8);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int m5094(int i2) {
        byte[] bArr = this.f4918;
        return (bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final byte[] m5095(e80 e80Var, int i2) {
        int min = Math.min(e80Var.f4915, i2 == 6 ? 65527 : 65467);
        byte[] bArr = this.f4918;
        if (bArr.length <= min) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] copyOf = Arrays.copyOf(bArr, 12);
        copyOf[2] = (byte) (copyOf[2] | 2);
        Arrays.fill(copyOf, 6, 12, (byte) 0);
        byteArrayOutputStream.write(copyOf);
        Iterator it = this.f4919.iterator();
        while (it.hasNext()) {
            byteArrayOutputStream.write((byte[]) it.next());
        }
        if (byteArrayOutputStream.size() > min) {
            byteArrayOutputStream.reset();
            copyOf[5] = 0;
            copyOf[4] = 0;
            byteArrayOutputStream.write(copyOf);
        }
        byte[] bArr2 = this.f4913;
        if (bArr2 == null || byteArrayOutputStream.size() + 11 > min) {
            return byteArrayOutputStream.toByteArray();
        }
        if (byteArrayOutputStream.size() + bArr2.length > min) {
            bArr2 = Arrays.copyOf(bArr2, 11);
            bArr2[10] = 0;
            bArr2[9] = 0;
        }
        byteArrayOutputStream.write(bArr2);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray[11] = 1;
        return byteArray;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final byte[] m5096(long j, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f4918.clone();
        bArr2[0] = bArr[0];
        bArr2[1] = bArr[1];
        Iterator it = this.f4914.iterator();
        while (it.hasNext()) {
            int intValue = ((Integer) it.next()).intValue();
            long max = Math.max(0L, m5093(intValue) - j);
            for (int i2 = 3; i2 >= 0; i2--) {
                bArr2[intValue + i2] = (byte) max;
                max >>>= 8;
            }
        }
        return bArr2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m5097(e80 e80Var) {
        int i2 = this.f4917;
        if ((32768 & i2) == 0) {
            return false;
        }
        int m5094 = m5094(0);
        int m50942 = e80Var.m5094(0);
        ArrayList arrayList = e80Var.f4919;
        if (m5094 != m50942 || (i2 & 30720) != (e80Var.f4917 & 30720)) {
            return false;
        }
        ArrayList arrayList2 = this.f4919;
        if (arrayList2.size() != arrayList.size()) {
            return false;
        }
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            byte[] bArr = (byte[]) arrayList2.get(i3);
            byte[] bArr2 = (byte[]) arrayList.get(i3);
            int length = bArr.length;
            if (length != bArr2.length) {
                return false;
            }
            for (int i4 = 0; i4 < length; i4++) {
                int i5 = bArr[i4] & 255;
                int i6 = bArr2[i4] & 255;
                if (i4 < length - 4) {
                    if (i5 >= 65 && i5 <= 90) {
                        i5 += 32;
                    }
                    if (i6 >= 65 && i6 <= 90) {
                        i6 += 32;
                    }
                }
                if (i5 != i6) {
                    return false;
                }
            }
        }
        return true;
    }
}
