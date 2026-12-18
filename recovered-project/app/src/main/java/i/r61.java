package i;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r61 implements Closeable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f12763;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f12764;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final RandomAccessFile f12765;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ReentrantLock f12766 = new ReentrantLock();

    public r61(RandomAccessFile randomAccessFile) {
        this.f12765 = randomAccessFile;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f12766;
        reentrantLock.lock();
        try {
            if (!this.f12763) {
                this.f12763 = true;
                if (this.f12764 == 0) {
                    synchronized (this) {
                        this.f12765.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.f12766;
        reentrantLock.lock();
        try {
            if (this.f12763) {
                throw new IllegalStateException("closed");
            }
            synchronized (this) {
                length = this.f12765.length();
            }
            return length;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final lj0 m8763(long j) {
        ReentrantLock reentrantLock = this.f12766;
        reentrantLock.lock();
        try {
            if (this.f12763) {
                throw new IllegalStateException("closed");
            }
            this.f12764++;
            reentrantLock.unlock();
            return new lj0(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
