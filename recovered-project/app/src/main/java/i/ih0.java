package i;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ih0 extends co0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f7257;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f7258;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ kh0 f7259;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final long f7260;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f7261;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f7262;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f7263;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih0(kh0 kh0Var, nf2 nf2Var, long j, boolean z) {
        super(nf2Var);
        nf2Var.getClass();
        this.f7259 = kh0Var;
        this.f7260 = j;
        this.f7261 = z;
        this.f7257 = z;
    }

    @Override // i.co0, i.nf2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f7258) {
            return;
        }
        this.f7258 = true;
        long j = this.f7260;
        if (j != -1 && this.f7262 != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            m6108(null);
        } catch (IOException e) {
            IOException m6108 = m6108(e);
            m6108.getClass();
            throw m6108;
        }
    }

    @Override // i.co0, i.nf2, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e) {
            IOException m6108 = m6108(e);
            m6108.getClass();
            throw m6108;
        }
    }

    @Override // i.co0, i.nf2
    public final void write(zk zkVar, long j) {
        zkVar.getClass();
        if (this.f7258) {
            jk.m6318("closed");
            return;
        }
        long j2 = this.f7260;
        if (j2 != -1 && this.f7262 + j > j2) {
            throw new ProtocolException("expected " + j2 + " bytes but received " + (this.f7262 + j));
        }
        try {
            if (this.f7257) {
                this.f7257 = false;
            }
            super.write(zkVar, j);
            this.f7262 += j;
        } catch (IOException e) {
            IOException m6108 = m6108(e);
            m6108.getClass();
            throw m6108;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final IOException m6108(IOException iOException) {
        if (this.f7263) {
            return iOException;
        }
        this.f7263 = true;
        return kh0.m6537(this.f7259, this.f7261, iOException, 4);
    }
}
