package i;

import java.io.InputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ml1 extends InputStream {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f9685;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final g01 f9686;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final InputStream f9687;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f9688;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public byte[] f9689;

    public ml1(g01 g01Var, InputStream inputStream, byte[] bArr, int i2, int i3) {
        this.f9686 = g01Var;
        this.f9687 = inputStream;
        this.f9689 = bArr;
        this.f9688 = i2;
        this.f9685 = i3;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f9689 != null ? this.f9685 - this.f9688 : this.f9687.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m7297();
        this.f9687.close();
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i2) {
        if (this.f9689 == null) {
            this.f9687.mark(i2);
        }
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f9689 == null && this.f9687.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f9689;
        if (bArr == null) {
            return this.f9687.read();
        }
        int i2 = this.f9688;
        int i3 = i2 + 1;
        this.f9688 = i3;
        int i4 = bArr[i2] & 255;
        if (i3 < this.f9685) {
            return i4;
        }
        m7297();
        return i4;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = this.f9689;
        if (bArr2 == null) {
            return this.f9687.read(bArr, i2, i3);
        }
        int i4 = this.f9688;
        int i5 = this.f9685;
        int i6 = i5 - i4;
        if (i3 > i6) {
            i3 = i6;
        }
        System.arraycopy(bArr2, i4, bArr, i2, i3);
        int i7 = this.f9688 + i3;
        this.f9688 = i7;
        if (i7 < i5) {
            return i3;
        }
        m7297();
        return i3;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        if (this.f9689 == null) {
            this.f9687.reset();
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        long j2;
        if (this.f9689 != null) {
            int i2 = this.f9688;
            j2 = this.f9685 - i2;
            if (j2 > j) {
                this.f9688 = i2 + ((int) j);
                return j;
            }
            m7297();
            j -= j2;
        } else {
            j2 = 0;
        }
        return j > 0 ? this.f9687.skip(j) + j2 : j2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7297() {
        byte[] bArr = this.f9689;
        if (bArr != null) {
            this.f9689 = null;
            g01 g01Var = this.f9686;
            if (g01Var != null) {
                g01Var.m5464(bArr);
            }
        }
    }
}
