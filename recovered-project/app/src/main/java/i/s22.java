package i;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s22 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public gb f13285;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public i72 f13286;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final f22 f13287;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final boolean f13288;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final t9 f13289;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public f72 f13290;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f13291;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f13292;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f13293;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final x4 f13294;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final ed1 f13295;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean f13296;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean f13297;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final h22 f13298;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final em2 f13299;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f13300;

    public s22(em2 em2Var, h22 h22Var, int i2, int i3, int i4, int i5, boolean z, boolean z2, x4 x4Var, ed1 ed1Var, f22 f22Var, ma maVar) {
        em2Var.getClass();
        h22Var.getClass();
        ed1Var.getClass();
        this.f13299 = em2Var;
        this.f13298 = h22Var;
        this.f13300 = i2;
        this.f13293 = i3;
        this.f13291 = i4;
        this.f13292 = i5;
        this.f13296 = z;
        this.f13297 = z2;
        this.f13294 = x4Var;
        this.f13295 = ed1Var;
        this.f13287 = f22Var;
        this.f13288 = !y21.m9980((String) maVar.f9493, "GET");
        this.f13289 = new t9();
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0036, code lost:
    
        if (r7.f5894 != null) goto L16;
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h62 m9093(ku kuVar, List list) {
        g22 g22Var;
        boolean z;
        Socket m5263;
        h22 h22Var = this.f13298;
        boolean z2 = this.f13288;
        x4 x4Var = this.f13294;
        f22 f22Var = this.f13287;
        boolean z3 = kuVar != null && kuVar.mo5734();
        h22Var.getClass();
        Iterator it = h22Var.f6421.iterator();
        it.getClass();
        while (true) {
            if (!it.hasNext()) {
                g22Var = null;
                break;
            }
            g22Var = (g22) it.next();
            g22Var.getClass();
            synchronized (g22Var) {
                if (z3) {
                }
                if (g22Var.m5469(x4Var, list)) {
                    f22Var.m5267(g22Var);
                    z = true;
                }
                z = false;
            }
            if (z) {
                if (g22Var.m5471(z2)) {
                    break;
                }
                synchronized (g22Var) {
                    g22Var.f5895 = true;
                    m5263 = f22Var.m5263();
                }
                if (m5263 != null) {
                    ve3.m9672(m5263);
                }
            }
        }
        if (g22Var == null) {
            return null;
        }
        if (kuVar != null) {
            this.f13290 = kuVar.f8590;
            Socket socket = kuVar.f8578;
            if (socket != null) {
                ve3.m9672(socket);
            }
        }
        return new h62(g22Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h72 m9094() {
        h62 h62Var;
        String str;
        ku m9096;
        String str2;
        int i2;
        List list;
        boolean contains;
        Socket socket;
        g22 g22Var = this.f13287.f5346;
        if (g22Var != null) {
            boolean m5471 = g22Var.m5471(this.f13288);
            synchronized (g22Var) {
                boolean z = g22Var.f5895;
                if (!m5471) {
                    g22Var.f5895 = true;
                } else if (!z) {
                    tw0 tw0Var = g22Var.f5899.f5426.f16060;
                    tw0Var.getClass();
                    tw0 tw0Var2 = this.f13294.f16060;
                    if (tw0Var.f14277 == tw0Var2.f14277 && y21.m9980(tw0Var.f14279, tw0Var2.f14279)) {
                        socket = null;
                    }
                }
                socket = this.f13287.m5263();
            }
            if (this.f13287.f5346 != null) {
                if (socket != null) {
                    jk.m6318("Check failed.");
                    return null;
                }
                h62Var = new h62(g22Var);
                if (h62Var == null) {
                    return h62Var;
                }
                h62 m9093 = m9093(null, null);
                if (m9093 != null) {
                    return m9093;
                }
                if (!this.f13289.isEmpty()) {
                    return (h72) this.f13289.removeFirst();
                }
                f72 f72Var = this.f13290;
                if (f72Var == null) {
                    gb gbVar = this.f13285;
                    if (gbVar == null || gbVar.f6061 >= ((ArrayList) gbVar.f6062).size()) {
                        i72 i72Var = this.f13286;
                        if (i72Var == null) {
                            i72Var = new i72(this.f13294, this.f13295, this.f13287, this.f13297);
                            this.f13286 = i72Var;
                        }
                        if (!i72Var.m6074()) {
                            str = "exhausted all routes";
                        } else if (i72Var.m6074()) {
                            ArrayList arrayList = new ArrayList();
                            while (i72Var.f7068 < i72Var.f7070.size()) {
                                x4 x4Var = i72Var.f7073;
                                if (i72Var.f7068 >= i72Var.f7070.size()) {
                                    throw new SocketException("No route to " + x4Var.f16060.f14279 + "; exhausted proxy configurations: " + i72Var.f7070);
                                }
                                List list2 = i72Var.f7070;
                                int i3 = i72Var.f7068;
                                i72Var.f7068 = i3 + 1;
                                Proxy proxy = (Proxy) list2.get(i3);
                                ArrayList arrayList2 = new ArrayList();
                                i72Var.f7069 = arrayList2;
                                if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                    tw0 tw0Var3 = x4Var.f16060;
                                    str2 = tw0Var3.f14279;
                                    i2 = tw0Var3.f14277;
                                } else {
                                    SocketAddress address = proxy.address();
                                    if (!(address instanceof InetSocketAddress)) {
                                        c53.m3926(address.getClass(), "Proxy.address() is not an InetSocketAddress: ");
                                        return null;
                                    }
                                    InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                                    InetAddress address2 = inetSocketAddress.getAddress();
                                    str2 = address2 == null ? inetSocketAddress.getHostName() : address2.getHostAddress();
                                    str2.getClass();
                                    i2 = inetSocketAddress.getPort();
                                }
                                if (1 > i2 || i2 >= 65536) {
                                    throw new SocketException("No route to " + str2 + ':' + i2 + "; port is out of range");
                                }
                                if (proxy.type() == Proxy.Type.SOCKS) {
                                    arrayList2.add(InetSocketAddress.createUnresolved(str2, i2));
                                } else {
                                    n42 n42Var = re3.f12900;
                                    str2.getClass();
                                    if (re3.f12900.m7460(str2)) {
                                        list = qe3.m8502(InetAddress.getByName(str2));
                                    } else {
                                        List mo4783 = x4Var.f16065.mo4783(str2);
                                        if (mo4783.isEmpty()) {
                                            throw new UnknownHostException(x4Var.f16065 + " returned no addresses for " + str2);
                                        }
                                        list = mo4783;
                                    }
                                    if (i72Var.f7074 && list.size() >= 2) {
                                        ArrayList arrayList3 = new ArrayList();
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj : list) {
                                            if (((InetAddress) obj) instanceof Inet6Address) {
                                                arrayList3.add(obj);
                                            } else {
                                                arrayList4.add(obj);
                                            }
                                        }
                                        if (!arrayList3.isEmpty() && !arrayList4.isEmpty()) {
                                            byte[] bArr = te3.f14049;
                                            Iterator it = arrayList3.iterator();
                                            Iterator it2 = arrayList4.iterator();
                                            da1 m8490 = qe3.m8490();
                                            while (true) {
                                                if (!it.hasNext() && !it2.hasNext()) {
                                                    break;
                                                }
                                                if (it.hasNext()) {
                                                    m8490.add(it.next());
                                                }
                                                if (it2.hasNext()) {
                                                    m8490.add(it2.next());
                                                }
                                            }
                                            list = qe3.m8497(m8490);
                                        }
                                    }
                                    Iterator it3 = list.iterator();
                                    while (it3.hasNext()) {
                                        arrayList2.add(new InetSocketAddress((InetAddress) it3.next(), i2));
                                    }
                                }
                                Iterator it4 = i72Var.f7069.iterator();
                                while (it4.hasNext()) {
                                    f72 f72Var2 = new f72(i72Var.f7073, proxy, (InetSocketAddress) it4.next());
                                    ed1 ed1Var = i72Var.f7072;
                                    synchronized (ed1Var) {
                                        contains = ((LinkedHashSet) ed1Var.f4996).contains(f72Var2);
                                    }
                                    if (contains) {
                                        i72Var.f7071.add(f72Var2);
                                    } else {
                                        arrayList.add(f72Var2);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    break;
                                }
                            }
                            if (arrayList.isEmpty()) {
                                lr.m6826(i72Var.f7071, arrayList);
                                i72Var.f7071.clear();
                            }
                            gb gbVar2 = new gb(4, arrayList);
                            this.f13285 = gbVar2;
                            if (this.f13287.O) {
                                str = "Canceled";
                            } else if (gbVar2.f6061 < arrayList.size()) {
                                int i4 = gbVar2.f6061;
                                gbVar2.f6061 = i4 + 1;
                                m9096 = m9096((f72) arrayList.get(i4), arrayList);
                                ku kuVar = m9096;
                                h62 m90932 = m9093(kuVar, kuVar.f8582);
                                return m90932 == null ? m90932 : kuVar;
                            }
                        }
                        vk0.m9708(str);
                        return null;
                    }
                    int i5 = gbVar.f6061;
                    ArrayList arrayList5 = (ArrayList) gbVar.f6062;
                    if (i5 < arrayList5.size()) {
                        int i6 = gbVar.f6061;
                        gbVar.f6061 = i6 + 1;
                        f72Var = (f72) arrayList5.get(i6);
                    }
                    jw0.m6360();
                    return null;
                }
                this.f13290 = null;
                m9096 = m9096(f72Var, null);
                ku kuVar2 = m9096;
                h62 m909322 = m9093(kuVar2, kuVar2.f8582);
                if (m909322 == null) {
                }
            } else if (socket != null) {
                ve3.m9672(socket);
            }
        }
        h62Var = null;
        if (h62Var == null) {
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m9095(g22 g22Var) {
        i72 i72Var;
        f72 f72Var;
        if (!this.f13289.isEmpty() || this.f13290 != null) {
            return true;
        }
        if (g22Var != null) {
            synchronized (g22Var) {
                f72Var = (g22Var.f5888 == 0 && g22Var.f5895 && ve3.m9671(g22Var.f5899.f5426.f16060, this.f13294.f16060)) ? g22Var.f5899 : null;
            }
            if (f72Var != null) {
                this.f13290 = f72Var;
                return true;
            }
        }
        gb gbVar = this.f13285;
        if ((gbVar == null || gbVar.f6061 >= ((ArrayList) gbVar.f6062).size()) && (i72Var = this.f13286) != null) {
            return i72Var.m6074();
        }
        return true;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ku m9096(f72 f72Var, ArrayList arrayList) {
        ma maVar;
        qz1 qz1Var = qz1.H2_PRIOR_KNOWLEDGE;
        f72Var.getClass();
        x4 x4Var = f72Var.f5426;
        if (x4Var.f16066 == null) {
            if (!x4Var.f16056.contains(xu.f16400)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String str = f72Var.f5426.f16060.f14279;
            Logger logger = lv1.f9168;
            if (!lv1.f9169.mo3670(str)) {
                throw new UnknownServiceException(f30.m5288("CLEARTEXT communication to ", str, " not permitted by network security policy"));
            }
        } else if (x4Var.f16061.contains(qz1Var)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        ma maVar2 = null;
        if (f72Var.f5425.type() == Proxy.Type.HTTP) {
            x4 x4Var2 = f72Var.f5426;
            if (x4Var2.f16066 != null || x4Var2.f16061.contains(qz1Var)) {
                y42 y42Var = new y42();
                tw0 tw0Var = f72Var.f5426.f16060;
                tw0Var.getClass();
                y42Var.f16556 = tw0Var;
                y42Var.m10031("CONNECT", null);
                x4 x4Var3 = f72Var.f5426;
                y42Var.m10032("Host", ve3.m9669(x4Var3.f16060, true));
                y42Var.m10032("Proxy-Connection", "Keep-Alive");
                y42Var.m10032("User-Agent", "okhttp/5.3.2");
                ma maVar3 = new ma(y42Var);
                x52 x52Var = y52.f16565;
                fc2 fc2Var = js2.f7984;
                em emVar = new em(1, (byte) 0);
                qz1 qz1Var2 = qz1.HTTP_1_1;
                gi.m5595("Proxy-Authenticate");
                gi.m5592("OkHttp-Preemptive", "Proxy-Authenticate");
                emVar.m5167("Proxy-Authenticate");
                gi.m5587(emVar, "Proxy-Authenticate", "OkHttp-Preemptive");
                maVar2 = x4Var3.f16058.mo3539(f72Var, new v52(maVar3, qz1Var2, "Preemptive Authenticate", 407, null, emVar.m5163(), x52Var, null, null, null, null, -1L, -1L, null, fc2Var));
                if (maVar2 == null) {
                    maVar = maVar3;
                    return new ku(this.f13299, this.f13298, this.f13300, this.f13293, this.f13291, this.f13292, this.f13296, this.f13287, this, f72Var, arrayList, 0, maVar, -1, false);
                }
            }
        }
        maVar = maVar2;
        return new ku(this.f13299, this.f13298, this.f13300, this.f13293, this.f13291, this.f13292, this.f13296, this.f13287, this, f72Var, arrayList, 0, maVar, -1, false);
    }
}
