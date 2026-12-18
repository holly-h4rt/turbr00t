package i;

import java.io.CharConversionException;
import java.io.InputStream;
import java.io.Reader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mw2 extends Reader {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f9872;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean f9873;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public char f9874 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final g01 f9875;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public InputStream f9876;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f9877;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public byte[] f9878;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public char[] f9879;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final boolean f9880;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f9881;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f9882;

    public mw2(g01 g01Var, InputStream inputStream, byte[] bArr, int i2, int i3, boolean z) {
        this.f9875 = g01Var;
        this.f9876 = inputStream;
        this.f9878 = bArr;
        this.f9877 = i2;
        this.f9872 = i3;
        this.f9873 = z;
        this.f9880 = inputStream != null;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.f9876;
        if (inputStream != null) {
            this.f9876 = null;
            byte[] bArr = this.f9878;
            if (bArr != null) {
                this.f9878 = null;
                g01 g01Var = this.f9875;
                if (g01Var != null) {
                    g01Var.m5464(bArr);
                }
            }
            inputStream.close();
        }
    }

    @Override // java.io.Reader
    public final int read() {
        char[] cArr = this.f9879;
        if (cArr == null) {
            cArr = new char[1];
            this.f9879 = cArr;
        }
        if (read(cArr, 0, 1) < 1) {
            return -1;
        }
        return this.f9879[0];
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i2, int i3) {
        int i4;
        int i5;
        byte[] bArr;
        byte[] bArr2;
        int i6;
        int i7;
        byte[] bArr3 = this.f9878;
        if (bArr3 != null) {
            if (i3 < 1) {
                return i3;
            }
            if (i2 < 0 || (i4 = i2 + i3) > cArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("read(buf,%d,%d), cbuf[%d]", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(cArr.length)));
            }
            char c = this.f9874;
            if (c != 0) {
                i5 = i2 + 1;
                cArr[i2] = c;
                this.f9874 = (char) 0;
            } else {
                int i8 = this.f9872;
                int i9 = this.f9877;
                int i10 = i8 - i9;
                if (i10 < 4) {
                    InputStream inputStream = this.f9876;
                    if (inputStream != null) {
                        this.f9882 = (i8 - i10) + this.f9882;
                        g01 g01Var = this.f9875;
                        boolean z = this.f9880;
                        if (i10 > 0) {
                            if (i9 > 0) {
                                System.arraycopy(bArr3, i9, bArr3, 0, i10);
                                this.f9877 = 0;
                            }
                            this.f9872 = i10;
                        } else {
                            this.f9877 = 0;
                            int read = inputStream.read(bArr3);
                            if (read < 1) {
                                this.f9872 = 0;
                                if (read < 0) {
                                    if (z && (bArr = this.f9878) != null) {
                                        this.f9878 = null;
                                        if (g01Var != null) {
                                            g01Var.m5464(bArr);
                                        }
                                    }
                                }
                                vk0.m9708("Strange I/O stream, returned 0 bytes on read");
                                return 0;
                            }
                            this.f9872 = read;
                        }
                        while (true) {
                            int i11 = this.f9872;
                            if (i11 >= 4) {
                                break;
                            }
                            InputStream inputStream2 = this.f9876;
                            byte[] bArr4 = this.f9878;
                            int read2 = inputStream2.read(bArr4, i11, bArr4.length - i11);
                            if (read2 >= 1) {
                                this.f9872 += read2;
                            } else if (read2 < 0) {
                                if (z && (bArr2 = this.f9878) != null) {
                                    this.f9878 = null;
                                    if (g01Var != null) {
                                        g01Var.m5464(bArr2);
                                    }
                                }
                                m7334(this.f9872);
                                throw null;
                            }
                        }
                    }
                    if (i10 != 0) {
                        m7334(this.f9872 - this.f9877);
                        throw null;
                    }
                }
                i5 = i2;
            }
            int i12 = this.f9872 - 4;
            while (true) {
                if (i5 < i4) {
                    int i13 = this.f9877;
                    if (i13 > i12) {
                        break;
                    }
                    byte[] bArr5 = this.f9878;
                    if (this.f9873) {
                        i6 = (bArr5[i13] << 8) | (bArr5[i13 + 1] & 255);
                        i7 = (bArr5[i13 + 3] & 255) | ((bArr5[i13 + 2] & 255) << 8);
                    } else {
                        int i14 = (bArr5[i13] & 255) | ((bArr5[i13 + 1] & 255) << 8);
                        i6 = (bArr5[i13 + 3] << 8) | (bArr5[i13 + 2] & 255);
                        i7 = i14;
                    }
                    this.f9877 = i13 + 4;
                    if (i6 != 0) {
                        int i15 = i6 & 65535;
                        int i16 = i7 | ((i15 - 1) << 16);
                        if (i15 > 16) {
                            int i17 = i5 - i2;
                            String format = String.format(" (above 0x%08x)", 1114111);
                            int i18 = (this.f9882 + this.f9877) - 1;
                            int i19 = this.f9881 + i17;
                            throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(i16) + format + " at char #" + i19 + ", byte #" + i18 + ")");
                        }
                        int i20 = i5 + 1;
                        cArr[i5] = (char) ((i16 >> 10) + 55296);
                        int i21 = (i16 & 1023) | 56320;
                        if (i20 >= i4) {
                            this.f9874 = (char) i16;
                            i5 = i20;
                            break;
                        }
                        i7 = i21;
                        i5 = i20;
                    }
                    cArr[i5] = (char) i7;
                    i5++;
                } else {
                    break;
                }
            }
            int i22 = i5 - i2;
            this.f9881 += i22;
            return i22;
        }
        return -1;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7334(int i2) {
        int i3 = this.f9882 + i2;
        int i4 = this.f9881;
        StringBuilder sb = new StringBuilder("Unexpected EOF in the middle of a 4-byte UTF-32 char: got ");
        sb.append(i2);
        sb.append(", needed 4, at char #");
        sb.append(i4);
        sb.append(", byte #");
        throw new CharConversionException(vs1.m9731(sb, i3, ")"));
    }
}
