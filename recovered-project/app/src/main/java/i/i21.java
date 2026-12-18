package i;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i21 implements fg2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final InputStream f6975;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final dn2 f6976;

    public i21(InputStream inputStream, dn2 dn2Var) {
        inputStream.getClass();
        this.f6975 = inputStream;
        this.f6976 = dn2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6975.close();
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return this.f6976;
    }

    public final String toString() {
        return "source(" + this.f6975 + ')';
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        zkVar.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            jk.m6317(f30.m5270(j, "byteCount < 0: "));
            return 0L;
        }
        try {
            this.f6976.mo4015();
            pc2 m10412 = zkVar.m10412(1);
            int read = this.f6975.read(m10412.f11638, m10412.f11639, (int) Math.min(j, 8192 - m10412.f11639));
            if (read == -1) {
                if (m10412.f11637 == m10412.f11639) {
                    zkVar.f17355 = m10412.m8168();
                    rc2.m8823(m10412);
                }
                return -1L;
            }
            m10412.f11639 += read;
            long j2 = read;
            zkVar.f17356 += j2;
            return j2;
        } catch (AssertionError e) {
            if (se3.m9155(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }
}
