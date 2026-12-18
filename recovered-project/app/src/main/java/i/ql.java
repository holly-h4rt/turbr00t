package i;

import java.io.OutputStream;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ql extends OutputStream {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public byte[] f12364;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f12365;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final synchronized String toString() {
        return new String(this.f12364, 0, this.f12365);
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i2) {
        m8604(this.f12365 + 1);
        byte[] bArr = this.f12364;
        int i3 = this.f12365;
        bArr[i3] = (byte) i2;
        this.f12365 = i3 + 1;
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i2, int i3) {
        if (i2 >= 0) {
            if (i2 <= bArr.length && i3 >= 0 && (i2 + i3) - bArr.length <= 0) {
                m8604(this.f12365 + i3);
                System.arraycopy(bArr, i2, this.f12364, this.f12365, i3);
                this.f12365 += i3;
            }
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8603(int i2, byte b) {
        m8604(i2 + 1);
        this.f12364[i2] = b;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8604(int i2) {
        byte[] bArr = this.f12364;
        int length = bArr.length;
        if (i2 - length > 0) {
            int i3 = length << 1;
            if (i3 - i2 < 0) {
                i3 = i2;
            }
            if (i3 - 2147483639 > 0) {
                if (i2 < 0) {
                    throw new OutOfMemoryError();
                }
                i3 = i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.f12364 = Arrays.copyOf(bArr, i3);
            this.f12365 = i3;
        }
    }
}
