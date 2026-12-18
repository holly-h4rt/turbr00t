package i;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ku implements h72, lh0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Socket f8577;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Socket f8578;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ws0 f8579;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ma f8580;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f8581;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final List f8582;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int f8583;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public volatile boolean f8584;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f8585;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f8586;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f8587;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f8588;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final s22 f8589;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final f72 f8590;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean f8591;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final f22 f8592;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final h22 f8593;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final em2 f8594;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f8595;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public g22 f8596;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public qz1 f8597;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public t80 f8598;

    public ku(em2 em2Var, h22 h22Var, int i2, int i3, int i4, int i5, boolean z, f22 f22Var, s22 s22Var, f72 f72Var, List list, int i6, ma maVar, int i7, boolean z2) {
        em2Var.getClass();
        h22Var.getClass();
        f72Var.getClass();
        this.f8594 = em2Var;
        this.f8593 = h22Var;
        this.f8595 = i2;
        this.f8588 = i3;
        this.f8586 = i4;
        this.f8587 = i5;
        this.f8591 = z;
        this.f8592 = f22Var;
        this.f8589 = s22Var;
        this.f8590 = f72Var;
        this.f8582 = list;
        this.f8583 = i6;
        this.f8580 = maVar;
        this.f8581 = i7;
        this.f8585 = z2;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static ku m6629(ku kuVar, int i2, ma maVar, int i3, boolean z, int i4) {
        return new ku(kuVar.f8594, kuVar.f8593, kuVar.f8595, kuVar.f8588, kuVar.f8586, kuVar.f8587, kuVar.f8591, kuVar.f8592, kuVar.f8589, kuVar.f8590, kuVar.f8582, (i4 & 1) != 0 ? kuVar.f8583 : i2, (i4 & 2) != 0 ? kuVar.f8580 : maVar, (i4 & 4) != 0 ? kuVar.f8581 : i3, (i4 & 8) != 0 ? kuVar.f8585 : z);
    }

    @Override // i.h72
    public final void cancel() {
        this.f8584 = true;
        Socket socket = this.f8577;
        if (socket != null) {
            ve3.m9672(socket);
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ku m6630(List list, SSLSocket sSLSocket) {
        String[] strArr;
        String[] strArr2;
        list.getClass();
        int i2 = this.f8581;
        int size = list.size();
        int i3 = i2 + 1;
        while (i3 < size) {
            xu xuVar = (xu) list.get(i3);
            xuVar.getClass();
            if (xuVar.f16403 && (((strArr = xuVar.f16401) == null || te3.m9319(strArr, sSLSocket.getEnabledProtocols(), eo1.f5163)) && ((strArr2 = xuVar.f16404) == null || te3.m9319(strArr2, sSLSocket.getEnabledCipherSuites(), iq.f7396)))) {
                return m6629(this, 0, null, i3, i2 != -1, 3);
            }
            i3++;
            this = this;
        }
        return null;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ku m6631(List list, SSLSocket sSLSocket) {
        list.getClass();
        if (this.f8581 != -1) {
            return this;
        }
        ku m6630 = m6630(list, sSLSocket);
        if (m6630 != null) {
            return m6630;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f8585);
        sb.append(", modes=");
        sb.append(list);
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        enabledProtocols.getClass();
        String arrays = Arrays.toString(enabledProtocols);
        arrays.getClass();
        sb.append(", supported protocols=");
        sb.append(arrays);
        throw new UnknownServiceException(sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c1, code lost:
    
        if (r10 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c3, code lost:
    
        r0 = new i.g72(r14, null, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0103, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ca, code lost:
    
        r0 = r14.f8577;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00cc, code lost:
    
        if (r0 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ce, code lost:
    
        i.ve3.m9672(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d1, code lost:
    
        r9 = r14.f8583 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d7, code lost:
    
        if (r9 >= 21) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d9, code lost:
    
        r3.getClass();
        r0 = new i.g72(r14, m6629(r14, r9, r10, 0, false, 12), null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ec, code lost:
    
        r14 = new java.net.ProtocolException("Too many tunnel connections attempted: 21");
        r3.getClass();
        r14.f8593.getClass();
        r0 = new i.g72(r14, null, r14, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0104, code lost:
    
        i.y21.m10008("socket");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0109, code lost:
    
        throw null;
     */
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g72 m6632() {
        ma maVar;
        String m5276;
        ma maVar2 = this.f8580;
        maVar2.getClass();
        f72 f72Var = this.f8590;
        x4 x4Var = f72Var.f5426;
        InetSocketAddress inetSocketAddress = f72Var.f5427;
        String str = "CONNECT " + ve3.m9669(x4Var.f16060, true) + " HTTP/1.1";
        while (true) {
            t80 t80Var = this.f8598;
            if (t80Var == null) {
                break;
            }
            xv0 xv0Var = new xv0(null, this, t80Var);
            t80 t80Var2 = this.f8598;
            if (t80Var2 == null) {
                break;
            }
            ((b22) t80Var2.f13865).f2954.timeout().mo4017(this.f8595);
            t80 t80Var3 = this.f8598;
            if (t80Var3 == null) {
                break;
            }
            ((a22) t80Var3.f13864).f2492.timeout().mo4017(this.f8588);
            xv0Var.m9947((it0) maVar2.f9497, str);
            xv0Var.mo6171();
            u52 mo6164 = xv0Var.mo6164(false);
            mo6164.getClass();
            mo6164.f14460 = maVar2;
            v52 m9449 = mo6164.m9449();
            int i2 = m9449.f15012;
            long m9663 = ve3.m9663(m9449);
            if (m9663 != -1) {
                uv0 m9946 = xv0Var.m9946((tw0) m9449.f15010.f9495, m9663);
                ve3.m9664(m9946, Integer.MAX_VALUE);
                m9946.close();
            }
            if (i2 == 200) {
                maVar = null;
                break;
            }
            if (i2 != 407) {
                m5276 = f30.m5276(i2, "Unexpected response code for CONNECT: ");
                break;
            }
            ma mo3539 = f72Var.f5426.f16058.mo3539(f72Var, m9449);
            if (mo3539 == null) {
                m5276 = "Failed to authenticate with proxy";
                break;
            }
            if ("close".equalsIgnoreCase(v52.m9610(m9449, "Connection"))) {
                maVar = mo3539;
                break;
            }
            maVar2 = mo3539;
        }
        vk0.m9708(m5276);
        return null;
    }

    @Override // i.lh0
    /* renamed from: ۦۖ۠ */
    public final void mo5467() {
    }

    @Override // i.lh0
    /* renamed from: ۦۖۡ */
    public final void mo5468(f22 f22Var, IOException iOException) {
    }

    @Override // i.h72
    /* renamed from: ۦۖۢ */
    public final g72 mo5730() {
        Socket socket;
        Socket socket2;
        h22 h22Var = this.f8593;
        f72 f72Var = this.f8590;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f8592.f5338;
        if (this.f8577 != null) {
            jk.m6318("TCP already connected");
            return null;
        }
        copyOnWriteArrayList.add(this);
        boolean z = false;
        try {
            try {
                f72Var.f5427.getClass();
                h22Var.getClass();
                m6633();
                z = true;
                g72 g72Var = new g72(this, null, null, 6);
                copyOnWriteArrayList.remove(this);
                return g72Var;
            } catch (IOException e) {
                if (f72Var.f5426.f16062 == null && f72Var.f5425.type() != Proxy.Type.DIRECT) {
                    x4 x4Var = f72Var.f5426;
                    x4Var.f16063.connectFailed(x4Var.f16060.m9395(), f72Var.f5425.address(), e);
                }
                f72Var.f5427.getClass();
                h22Var.getClass();
                g72 g72Var2 = new g72(this, null, e, 2);
                copyOnWriteArrayList.remove(this);
                if (!z && (socket2 = this.f8577) != null) {
                    ve3.m9672(socket2);
                }
                return g72Var2;
            }
        } catch (Throwable th) {
            copyOnWriteArrayList.remove(this);
            if (!z && (socket = this.f8577) != null) {
                ve3.m9672(socket);
            }
            throw th;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m6633() {
        Socket createSocket;
        Proxy.Type type = this.f8590.f5425.type();
        int i2 = type == null ? -1 : ju.f7998[type.ordinal()];
        if (i2 == 1 || i2 == 2) {
            createSocket = this.f8590.f5426.f16064.createSocket();
            createSocket.getClass();
        } else {
            createSocket = new Socket(this.f8590.f5425);
        }
        this.f8577 = createSocket;
        if (this.f8584) {
            vk0.m9708("canceled");
            return;
        }
        createSocket.setSoTimeout(this.f8587);
        try {
            Logger logger = lv1.f9168;
            lv1.f9169.mo3668(createSocket, this.f8590.f5427, this.f8586);
            try {
                this.f8598 = new t80(new p7(createSocket));
            } catch (NullPointerException e) {
                if (y21.m9980(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f8590.f5427);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m6634(SSLSocket sSLSocket, xu xuVar) {
        qz1 qz1Var;
        x4 x4Var = this.f8590.f5426;
        try {
            if (xuVar.f16402) {
                Logger logger = lv1.f9168;
                lv1.f9169.mo3674(sSLSocket, x4Var.f16060.f14279, x4Var.f16061);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            session.getClass();
            ws0 m5022 = e10.m5022(session);
            HostnameVerifier hostnameVerifier = x4Var.f16059;
            hostnameVerifier.getClass();
            boolean verify = hostnameVerifier.verify(x4Var.f16060.f14279, session);
            int i2 = 0;
            if (verify) {
                lo loVar = x4Var.f16057;
                loVar.getClass();
                this.f8579 = new ws0(m5022.f15894, m5022.f15893, m5022.f15895, new iu(loVar, m5022, x4Var, i2));
                x4Var.f16060.f14279.getClass();
                Iterator it = loVar.f9064.iterator();
                String str = null;
                if (it.hasNext()) {
                    f30.m5295(it.next());
                    throw null;
                }
                if (xuVar.f16402) {
                    Logger logger2 = lv1.f9168;
                    str = lv1.f9169.mo3667(sSLSocket);
                }
                this.f8578 = sSLSocket;
                this.f8598 = new t80(new p7((Socket) sSLSocket));
                if (str != null) {
                    qz1.f12619.getClass();
                    qz1Var = bu0.m3838(str);
                } else {
                    qz1Var = qz1.HTTP_1_1;
                }
                this.f8597 = qz1Var;
                Logger logger3 = lv1.f9168;
                lv1.f9169.getClass();
                return;
            }
            List m9836 = m5022.m9836();
            if (m9836.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + x4Var.f16060.f14279 + " not verified (no certificates)");
            }
            Object obj = m9836.get(0);
            obj.getClass();
            X509Certificate x509Certificate = (X509Certificate) obj;
            StringBuilder sb = new StringBuilder("\n            |Hostname ");
            sb.append(x4Var.f16060.f14279);
            sb.append(" not verified:\n            |    certificate: ");
            lo loVar2 = lo.f9062;
            StringBuilder sb2 = new StringBuilder("sha256/");
            xl xlVar = xl.f16322;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            encoded.getClass();
            sb2.append(p12.m8020(encoded).mo9139("SHA-256").mo9138());
            sb.append(sb2.toString());
            sb.append("\n            |    DN: ");
            sb.append(x509Certificate.getSubjectDN().getName());
            sb.append("\n            |    subjectAltNames: ");
            sb.append(lr.m6848(pr1.m8241(x509Certificate, 2), pr1.m8241(x509Certificate, 7)));
            sb.append("\n            ");
            throw new SSLPeerUnverifiedException(dj2.m4848(sb.toString()));
        } catch (Throwable th) {
            Logger logger4 = lv1.f9168;
            lv1.f9169.getClass();
            ve3.m9672(sSLSocket);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0133  */
    @Override // i.h72
    /* renamed from: ۦۖۦ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g72 mo5731() {
        boolean z;
        ku kuVar;
        ku kuVar2;
        h22 h22Var = this.f8593;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f8592.f5338;
        Socket socket = this.f8577;
        ku kuVar3 = null;
        if (socket == null) {
            jk.m6316("TCP not connected");
            return null;
        }
        if (mo5734()) {
            jk.m6318("already connected");
            return null;
        }
        f72 f72Var = this.f8590;
        x4 x4Var = f72Var.f5426;
        InetSocketAddress inetSocketAddress = f72Var.f5427;
        List list = x4Var.f16056;
        copyOnWriteArrayList.add(this);
        boolean z2 = false;
        try {
            try {
                if (this.f8580 != null) {
                    g72 m6632 = m6632();
                    if (m6632.f5986 != null || m6632.f5988 != null) {
                        copyOnWriteArrayList.remove(this);
                        Socket socket2 = this.f8578;
                        if (socket2 != null) {
                            ve3.m9672(socket2);
                        }
                        ve3.m9672(socket);
                        return m6632;
                    }
                }
                if (x4Var.f16066 != null) {
                    t80 t80Var = this.f8598;
                    if (t80Var == null) {
                        y21.m10008("socket");
                        throw null;
                    }
                    if (((b22) t80Var.f13865).f2955.m10396()) {
                        t80 t80Var2 = this.f8598;
                        if (t80Var2 == null) {
                            y21.m10008("socket");
                            throw null;
                        }
                        if (((a22) t80Var2.f13864).f2493.m10396()) {
                            SSLSocketFactory sSLSocketFactory = x4Var.f16066;
                            tw0 tw0Var = x4Var.f16060;
                            Socket createSocket = sSLSocketFactory.createSocket(socket, tw0Var.f14279, tw0Var.f14277, true);
                            createSocket.getClass();
                            SSLSocket sSLSocket = (SSLSocket) createSocket;
                            ku m6631 = m6631(list, sSLSocket);
                            xu xuVar = (xu) list.get(m6631.f8581);
                            kuVar = m6631.m6630(list, sSLSocket);
                            try {
                                xuVar.m9944(sSLSocket, m6631.f8585);
                                m6634(sSLSocket, xuVar);
                                kuVar2 = kuVar;
                            } catch (IOException e) {
                                e = e;
                                inetSocketAddress.getClass();
                                h22Var.getClass();
                                if (this.f8591 && !(e instanceof ProtocolException) && !(e instanceof InterruptedIOException) && ((!(e instanceof SSLHandshakeException) || !(e.getCause() instanceof CertificateException)) && !(e instanceof SSLPeerUnverifiedException) && (e instanceof SSLException))) {
                                    kuVar3 = kuVar;
                                }
                                g72 g72Var = new g72(this, kuVar3, e);
                                copyOnWriteArrayList.remove(this);
                                if (!z2) {
                                    Socket socket3 = this.f8578;
                                    if (socket3 != null) {
                                        ve3.m9672(socket3);
                                    }
                                    ve3.m9672(socket);
                                }
                                return g72Var;
                            }
                        }
                    }
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                this.f8578 = socket;
                List list2 = x4Var.f16061;
                qz1 qz1Var = qz1.H2_PRIOR_KNOWLEDGE;
                if (!list2.contains(qz1Var)) {
                    qz1Var = qz1.HTTP_1_1;
                }
                this.f8597 = qz1Var;
                kuVar2 = null;
                try {
                    em2 em2Var = this.f8594;
                    h22 h22Var2 = this.f8593;
                    f72 f72Var2 = this.f8590;
                    Socket socket4 = this.f8578;
                    socket4.getClass();
                    ws0 ws0Var = this.f8579;
                    qz1 qz1Var2 = this.f8597;
                    qz1Var2.getClass();
                    t80 t80Var3 = this.f8598;
                    if (t80Var3 == null) {
                        y21.m10008("socket");
                        throw null;
                    }
                    h22Var.getClass();
                    g22 g22Var = new g22(em2Var, h22Var2, f72Var2, socket, socket4, ws0Var, qz1Var2, t80Var3);
                    this.f8596 = g22Var;
                    g22Var.m5470();
                    inetSocketAddress.getClass();
                    try {
                        g72 g72Var2 = new g72(this, null, null, 6);
                        copyOnWriteArrayList.remove(this);
                        return g72Var2;
                    } catch (IOException e2) {
                        e = e2;
                        kuVar = kuVar2;
                        z2 = true;
                        inetSocketAddress.getClass();
                        h22Var.getClass();
                        if (this.f8591) {
                            kuVar3 = kuVar;
                        }
                        g72 g72Var3 = new g72(this, kuVar3, e);
                        copyOnWriteArrayList.remove(this);
                        if (!z2) {
                        }
                        return g72Var3;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        copyOnWriteArrayList.remove(this);
                        if (!z) {
                            Socket socket5 = this.f8578;
                            if (socket5 != null) {
                                ve3.m9672(socket5);
                            }
                            ve3.m9672(socket);
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    kuVar = kuVar2;
                }
            } catch (IOException e4) {
                e = e4;
                kuVar = null;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }

    @Override // i.lh0
    /* renamed from: ۦۖۧ */
    public final f72 mo5472() {
        return this.f8590;
    }

    @Override // i.h72
    /* renamed from: ۦۖۨ */
    public final g22 mo5732() {
        ed1 ed1Var = this.f8592.f5334.f13031;
        f72 f72Var = this.f8590;
        synchronized (ed1Var) {
            f72Var.getClass();
            ((LinkedHashSet) ed1Var.f4996).remove(f72Var);
        }
        g22 g22Var = this.f8596;
        g22Var.getClass();
        this.f8590.getClass();
        h62 m9093 = this.f8589.m9093(this, this.f8582);
        if (m9093 != null) {
            return m9093.f6491;
        }
        synchronized (g22Var) {
            h22 h22Var = this.f8593;
            h22Var.getClass();
            String str = ve3.f15212;
            h22Var.f6421.add(g22Var);
            h22Var.f6425.m4864(h22Var.f6422, 0L);
            this.f8592.m5267(g22Var);
        }
        return g22Var;
    }

    @Override // i.h72
    /* renamed from: ۦۖ۫ */
    public final h72 mo5733() {
        return new ku(this.f8594, this.f8593, this.f8595, this.f8588, this.f8586, this.f8587, this.f8591, this.f8592, this.f8589, this.f8590, this.f8582, this.f8583, this.f8580, this.f8581, this.f8585);
    }

    @Override // i.h72
    /* renamed from: ۦۖ۬ */
    public final boolean mo5734() {
        return this.f8597 != null;
    }
}
