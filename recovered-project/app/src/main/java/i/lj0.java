package i;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lj0 implements fg2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final r61 f9005;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f9006;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f9007;

    public lj0(r61 r61Var, long j) {
        this.f9005 = r61Var;
        this.f9006 = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        r61 r61Var = this.f9005;
        if (this.f9007) {
            return;
        }
        this.f9007 = true;
        ReentrantLock reentrantLock = r61Var.f12766;
        reentrantLock.lock();
        try {
            int i2 = r61Var.f12764 - 1;
            r61Var.f12764 = i2;
            if (i2 == 0) {
                if (r61Var.f12763) {
                    synchronized (r61Var) {
                        r61Var.f12765.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return dn2.f4547;
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        long j2;
        int i2;
        zkVar.getClass();
        long j3 = 0;
        if (this.f9007) {
            jk.m6318("closed");
        } else {
            r61 r61Var = this.f9005;
            long j4 = this.f9006;
            if (j >= 0) {
                long j5 = j + j4;
                long j6 = j4;
                while (true) {
                    if (j6 >= j5) {
                        j2 = -1;
                        break;
                    }
                    pc2 m10412 = zkVar.m10412(1);
                    byte[] bArr = m10412.f11638;
                    int i3 = m10412.f11639;
                    j2 = -1;
                    int min = (int) Math.min(j5 - j6, 8192 - i3);
                    synchronized (r61Var) {
                        bArr.getClass();
                        r61Var.f12765.seek(j6);
                        i2 = 0;
                        while (true) {
                            if (i2 >= min) {
                                break;
                            }
                            int read = r61Var.f12765.read(bArr, i3, min - i2);
                            if (read != -1) {
                                i2 += read;
                            } else if (i2 == 0) {
                                i2 = -1;
                            }
                        }
                    }
                    if (i2 == -1) {
                        if (m10412.f11637 == m10412.f11639) {
                            zkVar.f17355 = m10412.m8168();
                            rc2.m8823(m10412);
                        }
                        if (j4 == j6) {
                            j3 = -1;
                        }
                    } else {
                        m10412.f11639 += i2;
                        long j7 = i2;
                        j6 += j7;
                        zkVar.f17356 += j7;
                    }
                }
                j3 = j6 - j4;
                if (j3 != j2) {
                    this.f9006 += j3;
                }
            } else {
                jk.m6317(f30.m5270(j, "byteCount < 0: "));
            }
        }
        return j3;
    }
}
