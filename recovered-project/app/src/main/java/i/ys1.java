package i;

import java.io.FileOutputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ys1 implements nf2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final FileOutputStream f16966;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final dn2 f16967;

    public ys1(FileOutputStream fileOutputStream, dn2 dn2Var) {
        this.f16966 = fileOutputStream;
        this.f16967 = dn2Var;
    }

    @Override // i.nf2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        this.f16966.close();
    }

    @Override // i.nf2, java.io.Flushable
    public final void flush() {
        this.f16966.flush();
    }

    @Override // i.nf2
    public final dn2 timeout() {
        return this.f16967;
    }

    public final String toString() {
        return "sink(" + this.f16966 + ')';
    }

    @Override // i.nf2
    public final void write(zk zkVar, long j) {
        zkVar.getClass();
        lt2.m6863(zkVar.f17356, 0L, j);
        while (j > 0) {
            this.f16967.mo4015();
            pc2 pc2Var = zkVar.f17355;
            pc2Var.getClass();
            int min = (int) Math.min(j, pc2Var.f11639 - pc2Var.f11637);
            this.f16966.write(pc2Var.f11638, pc2Var.f11637, min);
            int i2 = pc2Var.f11637 + min;
            pc2Var.f11637 = i2;
            long j2 = min;
            j -= j2;
            zkVar.f17356 -= j2;
            if (i2 == pc2Var.f11639) {
                zkVar.f17355 = pc2Var.m8168();
                rc2.m8823(pc2Var);
            }
        }
    }
}
