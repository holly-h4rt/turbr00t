package i;

import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g22 extends ew0 implements lh0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public long f5884;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f5885;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f5886;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f5887;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f5888;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ArrayList f5889;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f5890;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Socket f5891;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ws0 f5892;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Socket f5893;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public hw0 f5894;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f5895;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final qz1 f5896;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final t80 f5897;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final em2 f5898;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final f72 f5899;

    public g22(em2 em2Var, h22 h22Var, f72 f72Var, Socket socket, Socket socket2, ws0 ws0Var, qz1 qz1Var, t80 t80Var) {
        em2Var.getClass();
        h22Var.getClass();
        f72Var.getClass();
        socket.getClass();
        socket2.getClass();
        qz1Var.getClass();
        t80Var.getClass();
        this.f5898 = em2Var;
        this.f5899 = f72Var;
        this.f5893 = socket;
        this.f5891 = socket2;
        this.f5892 = ws0Var;
        this.f5896 = qz1Var;
        this.f5897 = t80Var;
        this.f5890 = 1;
        this.f5889 = new ArrayList();
        this.f5884 = Long.MAX_VALUE;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m5466(rr1 rr1Var, f72 f72Var, IOException iOException) {
        rr1Var.getClass();
        f72Var.getClass();
        iOException.getClass();
        if (f72Var.f5425.type() != Proxy.Type.DIRECT) {
            x4 x4Var = f72Var.f5426;
            x4Var.f16063.connectFailed(x4Var.f16060.m9395(), f72Var.f5425.address(), iOException);
        }
        ed1 ed1Var = rr1Var.f13031;
        synchronized (ed1Var) {
            ((LinkedHashSet) ed1Var.f4996).add(f72Var);
        }
    }

    @Override // i.lh0
    public final void cancel() {
        ve3.m9672(this.f5893);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        f72 f72Var = this.f5899;
        sb.append(f72Var.f5426.f16060.f14279);
        sb.append(':');
        sb.append(f72Var.f5426.f16060.f14277);
        sb.append(", proxy=");
        sb.append(f72Var.f5425);
        sb.append(" hostAddress=");
        sb.append(f72Var.f5427);
        sb.append(" cipherSuite=");
        ws0 ws0Var = this.f5892;
        sb.append(ws0Var != null ? ws0Var.f15893 : "none");
        sb.append(" protocol=");
        sb.append(this.f5896);
        sb.append('}');
        return sb.toString();
    }

    @Override // i.lh0
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo5467() {
        synchronized (this) {
            this.f5895 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0021, code lost:
    
        if (r4.O != false) goto L24;
     */
    @Override // i.lh0
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo5468(f22 f22Var, IOException iOException) {
        synchronized (this) {
            if (iOException instanceof ti2) {
                if (((ti2) iOException).f14123 == vg0.REFUSED_STREAM) {
                    int i2 = this.f5886 + 1;
                    this.f5886 = i2;
                    if (i2 > 1) {
                        this.f5895 = true;
                    }
                } else {
                    if (((ti2) iOException).f14123 == vg0.CANCEL) {
                    }
                    this.f5895 = true;
                }
                this.f5888++;
            } else if (this.f5894 == null || (iOException instanceof vu)) {
                this.f5895 = true;
                if (this.f5885 == 0) {
                    if (iOException != null) {
                        m5466(f22Var.f5334, this.f5899, iOException);
                    }
                    this.f5888++;
                }
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m5469(x4 x4Var, List list) {
        tw0 tw0Var = x4Var.f16060;
        String str = ve3.f15212;
        if (this.f5889.size() >= this.f5890 || this.f5895) {
            return false;
        }
        f72 f72Var = this.f5899;
        x4 x4Var2 = f72Var.f5426;
        if (!x4Var2.m9874(x4Var)) {
            return false;
        }
        String str2 = tw0Var.f14279;
        if (!y21.m9980(str2, x4Var2.f16060.f14279)) {
            if (this.f5894 == null || list == null || list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f72 f72Var2 = (f72) it.next();
                Proxy.Type type = f72Var2.f5425.type();
                Proxy.Type type2 = Proxy.Type.DIRECT;
                if (type == type2 && f72Var.f5425.type() == type2 && y21.m9980(f72Var.f5427, f72Var2.f5427)) {
                    if (x4Var.f16059 != pr1.f11798) {
                        return false;
                    }
                    String str3 = ve3.f15212;
                    tw0 tw0Var2 = x4Var2.f16060;
                    if (tw0Var.f14277 != tw0Var2.f14277) {
                        return false;
                    }
                    boolean m9980 = y21.m9980(str2, tw0Var2.f14279);
                    ws0 ws0Var = this.f5892;
                    if (!m9980) {
                        if (this.f5887 || ws0Var == null) {
                            return false;
                        }
                        List m9836 = ws0Var.m9836();
                        if (m9836.isEmpty()) {
                            return false;
                        }
                        Object obj = m9836.get(0);
                        obj.getClass();
                        if (!pr1.m8242(str2, (X509Certificate) obj)) {
                            return false;
                        }
                    }
                    try {
                        lo loVar = x4Var.f16057;
                        loVar.getClass();
                        ws0Var.getClass();
                        List m98362 = ws0Var.m9836();
                        str2.getClass();
                        m98362.getClass();
                        Iterator it2 = loVar.f9064.iterator();
                        if (it2.hasNext()) {
                            f30.m5295(it2.next());
                            throw null;
                        }
                    } catch (SSLPeerUnverifiedException unused) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m5470() {
        this.f5884 = System.nanoTime();
        qz1 qz1Var = this.f5896;
        if (qz1Var == qz1.HTTP_2 || qz1Var == qz1.H2_PRIOR_KNOWLEDGE) {
            this.f5891.setSoTimeout(0);
            p12 p12Var = p12.O;
            xl0 xl0Var = xl0.f16326;
            rr rrVar = new rr(this.f5898);
            t80 t80Var = this.f5897;
            String str = this.f5899.f5426.f16060.f14279;
            t80Var.getClass();
            str.getClass();
            rrVar.f13005 = t80Var;
            rrVar.f13007 = ve3.f15212 + ' ' + str;
            rrVar.f13006 = this;
            rrVar.f13003 = xl0Var;
            hw0 hw0Var = new hw0(rrVar);
            this.f5894 = hw0Var;
            ud2 ud2Var = hw0.f6870;
            this.f5890 = (ud2Var.f14619 & 8) != 0 ? ud2Var.f14618[3] : Integer.MAX_VALUE;
            qw0 qw0Var = hw0Var.f6885;
            synchronized (qw0Var) {
                if (qw0Var.f12555) {
                    throw new IOException("closed");
                }
                Logger logger = qw0.f12551;
                Level level = Level.FINE;
                qw0Var.f12553.mo3322(yv0.f16996);
                qw0Var.f12553.flush();
            }
            qw0 qw0Var2 = hw0Var.f6885;
            ud2 ud2Var2 = hw0Var.f6890;
            qw0Var2.getClass();
            ud2Var2.getClass();
            synchronized (qw0Var2) {
                if (qw0Var2.f12555) {
                    throw new IOException("closed");
                }
                qw0Var2.m8708(0, Integer.bitCount(ud2Var2.f14619) * 6, 4, 0);
                for (int i2 = 0; i2 < 10; i2++) {
                    if (((1 << i2) & ud2Var2.f14619) != 0) {
                        qw0Var2.f12553.writeShort(i2);
                        qw0Var2.f12553.writeInt(ud2Var2.f14618[i2]);
                    }
                }
                qw0Var2.f12553.flush();
            }
            if (hw0Var.f6890.m9479() != 65535) {
                hw0Var.f6885.m8713(0, r6 - 65535);
            }
            dm2.m4862(hw0Var.f6873.m5177(), hw0Var.f6877, hw0Var.f6878);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (r0 < r2.f6889) goto L20;
     */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m5471(boolean z) {
        boolean z2;
        long j;
        String str = ve3.f15212;
        long nanoTime = System.nanoTime();
        if (!this.f5893.isClosed() && !this.f5891.isClosed() && !this.f5891.isInputShutdown() && !this.f5891.isOutputShutdown()) {
            hw0 hw0Var = this.f5894;
            z2 = true;
            if (hw0Var != null) {
                synchronized (hw0Var) {
                    if (!hw0Var.f6872) {
                        if (hw0Var.f6892 < hw0Var.f6891) {
                        }
                    }
                }
                return z2;
            }
            synchronized (this) {
                j = nanoTime - this.f5884;
            }
            if (j >= 10000000000L && z) {
                Socket socket = this.f5891;
                b22 b22Var = (b22) this.f5897.f13865;
                socket.getClass();
                b22Var.getClass();
                try {
                    int soTimeout = socket.getSoTimeout();
                    try {
                        socket.setSoTimeout(1);
                        boolean z3 = !b22Var.m3607();
                        socket.setSoTimeout(soTimeout);
                        return z3;
                    } catch (Throwable th) {
                        socket.setSoTimeout(soTimeout);
                        throw th;
                    }
                } catch (SocketTimeoutException unused) {
                } catch (IOException unused2) {
                }
            }
            return z2;
        }
        z2 = false;
        return z2;
    }

    @Override // i.lh0
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final f72 mo5472() {
        return this.f5899;
    }

    @Override // i.ew0
    /* renamed from: ۦۖۨ */
    public final void mo4979(pw0 pw0Var) {
        pw0Var.m8271(vg0.REFUSED_STREAM, null);
    }

    @Override // i.ew0
    /* renamed from: ۦۖ۫ */
    public final void mo5218(hw0 hw0Var, ud2 ud2Var) {
        ud2Var.getClass();
        synchronized (this) {
            this.f5890 = (ud2Var.f14619 & 8) != 0 ? ud2Var.f14618[3] : Integer.MAX_VALUE;
        }
    }
}
