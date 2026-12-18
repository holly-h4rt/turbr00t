package i;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uv0 extends rv0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public long f14882;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ xv0 f14883;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv0(xv0 xv0Var, tw0 tw0Var, long j) {
        super(xv0Var, tw0Var);
        tw0Var.getClass();
        this.f14883 = xv0Var;
        this.f14882 = j;
        if (j == 0) {
            m8921(it0.f7416);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (this.f13090) {
            return;
        }
        if (this.f14882 != 0) {
            String str = ve3.f15212;
            TimeUnit.MILLISECONDS.getClass();
            try {
                z = ve3.m9664(this, 100);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                this.f14883.f16414.mo5467();
                m8921(xv0.f16411);
            }
        }
        this.f13090 = true;
    }

    @Override // i.rv0, i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        zkVar.getClass();
        if (j < 0) {
            jk.m6317(f30.m5270(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.f13090) {
            jk.m6318("closed");
            return 0L;
        }
        long j2 = this.f14882;
        if (j2 == 0) {
            return -1L;
        }
        long mo3602 = super.mo3602(zkVar, Math.min(j2, j));
        if (mo3602 == -1) {
            this.f14883.f16414.mo5467();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m8921(xv0.f16411);
            throw protocolException;
        }
        long j3 = this.f14882 - mo3602;
        this.f14882 = j3;
        if (j3 == 0) {
            m8921(it0.f7416);
        }
        return mo3602;
    }
}
