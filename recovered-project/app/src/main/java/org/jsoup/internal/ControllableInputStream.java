package org.jsoup.internal;

import i.ef2;
import i.vk0;
import i.yy;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import org.jsoup.Progress;
import org.jsoup.helper.Validate;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ControllableInputStream extends FilterInputStream {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f18458;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f18459;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f18460;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ef2 f18461;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f18462;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f18463;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public long f18464;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f18465;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f18466;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f18467;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public yy f18468;

    /* JADX WARN: Type inference failed for: r1v2, types: [int, boolean] */
    public ControllableInputStream(ef2 ef2Var, int i2) {
        super(ef2Var);
        this.f18463 = 0L;
        this.f18467 = true;
        this.f18466 = -1;
        this.f18465 = 0;
        Validate.isTrue((~i2) >>> 31);
        this.f18461 = ef2Var;
        this.f18462 = i2;
        this.f18458 = i2;
        this.f18459 = -1;
        this.f18464 = System.nanoTime();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [int, boolean] */
    public static ByteBuffer readToByteBuffer(InputStream inputStream, int i2) {
        int min;
        Validate.isTrue((~i2) >>> 31, "maxSize must be 0 (unlimited) or larger");
        Validate.notNull(inputStream);
        boolean z = i2 > 0;
        byte[] bArr = (byte[]) ef2.f5012.borrow();
        ByteBuffer allocate = ByteBuffer.allocate(z ? Math.min(i2, 8192) : 8192);
        while (true) {
            if (z) {
                try {
                    min = Math.min(i2, 8192);
                } finally {
                    ef2.f5012.release(bArr);
                }
            } else {
                min = 8192;
            }
            int read = inputStream.read(bArr, 0, min);
            if (read != -1) {
                if (allocate.remaining() < read) {
                    ByteBuffer allocate2 = ByteBuffer.allocate((int) Math.max(allocate.capacity() * 1.5d, allocate.capacity() + read));
                    allocate.flip();
                    allocate2.put(allocate);
                    allocate = allocate2;
                }
                allocate.put(bArr, 0, read);
                if (z && (i2 = i2 - read) <= 0) {
                    break;
                }
            } else {
                break;
            }
        }
        allocate.flip();
        return allocate;
    }

    public static ControllableInputStream wrap(InputStream inputStream, int i2) {
        return inputStream instanceof ControllableInputStream ? (ControllableInputStream) inputStream : new ControllableInputStream(new ef2(inputStream), i2);
    }

    public static ControllableInputStream wrap(InputStream inputStream, int i2, int i3) {
        return wrap(inputStream, i3);
    }

    public void allowClose(boolean z) {
        this.f18467 = z;
    }

    public boolean baseReadFully() {
        return this.f18461.f5014;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f18467) {
            super.close();
        }
    }

    public BufferedInputStream inputStream() {
        return new BufferedInputStream(this.f18461);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i2) {
        this.f18459 = this.f18465;
        ef2 ef2Var = this.f18461;
        ef2Var.f5013 = ef2Var.f5018;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    public int max() {
        return this.f18462;
    }

    public void max(int i2) {
        int i3 = (i2 - this.f18462) + this.f18458;
        this.f18458 = i3;
        if (i3 < 0) {
            this.f18458 = 0;
            i3 = 0;
        }
        this.f18462 = i2;
        if (i2 == 0) {
            i3 = Integer.MAX_VALUE;
        }
        ef2 ef2Var = this.f18461;
        ef2Var.getClass();
        ef2Var.f5015 = Math.max(0, i3);
    }

    public <ProgressContext> ControllableInputStream onProgress(int i2, Progress<ProgressContext> progress, ProgressContext progresscontext) {
        Validate.notNull(progress);
        Validate.notNull(progresscontext);
        this.f18466 = i2;
        this.f18468 = new yy(progress, progresscontext, false);
        return this;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) {
        long j;
        int i4;
        if (this.f18465 == 0) {
            m11047();
        }
        boolean z = this.f18462 != 0;
        if (this.f18460) {
            return -1;
        }
        if (z && this.f18458 <= 0) {
            return -1;
        }
        if (Thread.currentThread().isInterrupted()) {
            this.f18460 = true;
            return -1;
        }
        if (z && i3 > (i4 = this.f18458)) {
            i3 = i4;
        }
        int i5 = z ? this.f18458 : Integer.MAX_VALUE;
        ef2 ef2Var = this.f18461;
        ef2Var.getClass();
        ef2Var.f5015 = Math.max(0, i5);
        do {
            if (this.f18463 != 0 && System.nanoTime() - this.f18464 > this.f18463) {
                throw new SocketTimeoutException("Read timeout");
            }
            try {
                int read = super.read(bArr, i2, i3);
                if (read == -1) {
                    this.f18466 = this.f18465;
                } else {
                    if (z && read > 0) {
                        this.f18458 -= read;
                    }
                    this.f18465 += read;
                }
                m11047();
                return read;
            } catch (SocketTimeoutException e) {
                j = this.f18463;
                if (j != 0) {
                    long nanoTime = System.nanoTime() - this.f18464;
                    long j2 = this.f18463;
                    if (nanoTime > j2) {
                        throw e;
                    }
                    j = j2;
                }
            }
        } while (j != 0);
        throw e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        ef2 ef2Var;
        int i2;
        int i3;
        int i4 = this.f18459;
        if (i4 < 0 || (i2 = (ef2Var = this.f18461).f5013) < 0) {
            vk0.m9708("Resetting to invalid mark");
            return;
        }
        ef2Var.f5018 = i2;
        ef2Var.f5013 = -1;
        int i5 = this.f18462;
        if (i5 != 0) {
            int i6 = i5 - i4;
            this.f18458 = i6;
            i3 = Math.max(0, i6);
        } else {
            this.f18458 = 0;
            i3 = Integer.MAX_VALUE;
        }
        ef2Var.f5015 = i3;
        this.f18465 = this.f18459;
        this.f18459 = -1;
    }

    public void resetFullyRead() {
        this.f18461.m5123();
    }

    public ControllableInputStream timeout(long j, long j2) {
        this.f18464 = j;
        this.f18463 = j2 * 1000000;
        return this;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m11047() {
        yy yyVar = this.f18468;
        if (yyVar != null) {
            int i2 = this.f18466;
            float min = i2 > 0 ? Math.min(100.0f, (this.f18465 * 100.0f) / i2) : 0.0f;
            ((Progress) yyVar.f17017).onProgress(this.f18465, this.f18466, min, yyVar.f17018);
            if (min == 100.0f) {
                this.f18468 = null;
            }
        }
    }
}
