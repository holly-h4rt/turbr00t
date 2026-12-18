package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ui0 extends co0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final mq0 f14712;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f14713;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui0(nf2 nf2Var, mq0 mq0Var) {
        super(nf2Var);
        nf2Var.getClass();
        this.f14712 = mq0Var;
    }

    @Override // i.co0, i.nf2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        try {
            super.close();
        } catch (IOException e) {
            this.f14713 = true;
            this.f14712.invoke(e);
        }
    }

    @Override // i.co0, i.nf2, java.io.Flushable
    public final void flush() {
        if (this.f14713) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.f14713 = true;
            this.f14712.invoke(e);
        }
    }

    @Override // i.co0, i.nf2
    public final void write(zk zkVar, long j) {
        zkVar.getClass();
        if (this.f14713) {
            zkVar.skip(j);
            return;
        }
        try {
            super.write(zkVar, j);
        } catch (IOException e) {
            this.f14713 = true;
            this.f14712.invoke(e);
        }
    }
}
