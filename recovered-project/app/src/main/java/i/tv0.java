package i;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tv0 extends rv0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public long f14270;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f14271;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ xv0 f14272;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv0(xv0 xv0Var, tw0 tw0Var) {
        super(xv0Var, tw0Var);
        tw0Var.getClass();
        this.f14272 = xv0Var;
        this.f14270 = -1L;
        this.f14271 = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (this.f13090) {
            return;
        }
        if (this.f14271) {
            String str = ve3.f15212;
            TimeUnit.MILLISECONDS.getClass();
            try {
                z = ve3.m9664(this, 100);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                this.f14272.f16414.mo5467();
                m8921(xv0.f16411);
            }
        }
        this.f13090 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x006e, code lost:
    
        if (r14 != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0070, code lost:
    
        i.y21.m9977(16);
        r1 = java.lang.Integer.toString(r5, 16);
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
    
        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ed, code lost:
    
        if (r18.f14271 != false) goto L49;
     */
    @Override // i.rv0, i.fg2
    /* renamed from: ۦۖۙ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo3602(zk zkVar, long j) {
        long j2;
        xv0 xv0Var = this.f14272;
        t80 t80Var = xv0Var.f16416;
        zkVar.getClass();
        long j3 = 0;
        if (j < 0) {
            jk.m6317(f30.m5270(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.f13090) {
            jk.m6318("closed");
            return 0L;
        }
        if (this.f14271) {
            long j4 = this.f14270;
            if (j4 == 0 || j4 == -1) {
                if (j4 != -1) {
                    ((b22) t80Var.f13865).mo3609(Long.MAX_VALUE);
                }
                try {
                    b22 b22Var = (b22) t80Var.f13865;
                    zk zkVar2 = b22Var.f2955;
                    b22Var.mo3612(1L);
                    int i2 = 0;
                    while (true) {
                        int i3 = i2 + 1;
                        j2 = j3;
                        if (!b22Var.m3610(i3)) {
                            break;
                        }
                        byte m10394 = zkVar2.m10394(i2);
                        if ((m10394 < 48 || m10394 > 57) && ((m10394 < 97 || m10394 > 102) && (m10394 < 65 || m10394 > 70))) {
                            break;
                        }
                        i2 = i3;
                        j3 = j2;
                    }
                    this.f14270 = zkVar2.m10398();
                    String obj = cj2.m3992(((b22) t80Var.f13865).mo3609(Long.MAX_VALUE)).toString();
                    if (this.f14270 < j2 || (obj.length() > 0 && !jj2.m6307(obj, ";", false))) {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f14270 + obj + '\"');
                    }
                    if (this.f14270 == j2) {
                        this.f14271 = false;
                        fq fqVar = xv0Var.f16412;
                        fqVar.getClass();
                        em emVar = new em(1, (byte) 0);
                        while (true) {
                            String mo3609 = ((kl) fqVar.f5709).mo3609(fqVar.f5708);
                            fqVar.f5708 -= mo3609.length();
                            if (mo3609.length() == 0) {
                                break;
                            }
                            emVar.m5164(mo3609);
                        }
                        m8921(emVar.m5163());
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long mo3602 = super.mo3602(zkVar, Math.min(j, this.f14270));
            if (mo3602 != -1) {
                this.f14270 -= mo3602;
                return mo3602;
            }
            xv0Var.f16414.mo5467();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m8921(xv0.f16411);
            throw protocolException;
        }
        return -1L;
    }
}
