package i;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jh0 extends do0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f7809;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f7810;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f7811;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long f7812;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f7813;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f7814;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ kh0 f7815;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh0(kh0 kh0Var, fg2 fg2Var, long j, boolean z) {
        super(fg2Var);
        fg2Var.getClass();
        this.f7815 = kh0Var;
        this.f7812 = j;
        this.f7814 = z;
        this.f7809 = true;
        if (j == 0) {
            m6265(null);
        }
    }

    @Override // i.do0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f7811) {
            return;
        }
        this.f7811 = true;
        try {
            super.close();
            m6265(null);
        } catch (IOException e) {
            IOException m6265 = m6265(e);
            m6265.getClass();
            throw m6265;
        }
    }

    @Override // i.do0, i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        kh0 kh0Var = this.f7815;
        zkVar.getClass();
        if (this.f7811) {
            jk.m6318("closed");
            return 0L;
        }
        try {
            long mo3602 = this.f4551.mo3602(zkVar, j);
            if (this.f7809) {
                this.f7809 = false;
            }
            if (mo3602 == -1) {
                m6265(null);
                return -1L;
            }
            long j2 = this.f7813 + mo3602;
            long j3 = this.f7812;
            if (j3 == -1 || j2 <= j3) {
                this.f7813 = j2;
                if (!((mh0) kh0Var.f8429).mo6170()) {
                    return mo3602;
                }
                m6265(null);
                return mo3602;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            IOException m6265 = m6265(e);
            m6265.getClass();
            throw m6265;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final IOException m6265(IOException iOException) {
        if (this.f7810) {
            return iOException;
        }
        this.f7810 = true;
        if (iOException == null && this.f7809) {
            this.f7809 = false;
        }
        return kh0.m6537(this.f7815, this.f7814, iOException, 8);
    }
}
