package i;

import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hy extends FilterInputStream {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public long f6913;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f6914;

    public hy(FileInputStream fileInputStream) {
        super(fileInputStream);
        this.f6914 = -1L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i2) {
        ((FilterInputStream) this).in.mark(i2);
        this.f6914 = this.f6913;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read = ((FilterInputStream) this).in.read();
        if (read != -1) {
            this.f6913++;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        int read = ((FilterInputStream) this).in.read(bArr, i2, i3);
        if (read != -1) {
            this.f6913 += read;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.f6914 == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f6913 = this.f6914;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        long skip = ((FilterInputStream) this).in.skip(j);
        this.f6913 += skip;
        return skip;
    }
}
