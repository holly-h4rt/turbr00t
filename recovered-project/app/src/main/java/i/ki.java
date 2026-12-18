package i;

import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.google.android.material.card.MaterialCardViewHelper;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ki implements t21 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f8434;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f8435 = 0;

    public ki(hq hqVar) {
        hqVar.getClass();
        this.f8434 = hqVar;
    }

    public ki(nm nmVar) {
        this.f8434 = nmVar;
    }

    public ki(rr1 rr1Var) {
        rr1Var.getClass();
        this.f8434 = rr1Var;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static int m6549(v52 v52Var, int i2) {
        String m9610 = v52.m9610(v52Var, "Retry-After");
        if (m9610 == null) {
            return i2;
        }
        Pattern compile = Pattern.compile("\\d+");
        compile.getClass();
        if (compile.matcher(m9610).matches()) {
            return Integer.valueOf(m9610).intValue();
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ma m6550(v52 v52Var, kh0 kh0Var) {
        sw0 sw0Var;
        f72 f72Var = kh0Var != null ? kh0Var.m6542().f5899 : null;
        int i2 = v52Var.f15012;
        ma maVar = v52Var.f15010;
        String str = (String) maVar.f9493;
        if (i2 != 307 && i2 != 308) {
            if (i2 == 401) {
                ((rr1) this.f8434).f13025.getClass();
                return null;
            }
            if (i2 == 421) {
                h52 h52Var = (h52) maVar.f9496;
                if ((h52Var != null && h52Var.isOneShot()) || kh0Var == null || y21.m9980(((nh0) kh0Var.f8430).mo5113().f13294.f16060.f14279, ((mh0) kh0Var.f8429).mo6167().mo5472().f5426.f16060.f14279)) {
                    return null;
                }
                g22 m6542 = kh0Var.m6542();
                synchronized (m6542) {
                    m6542.f5887 = true;
                }
            } else if (i2 == 503) {
                v52 v52Var2 = v52Var.f15014;
                if ((v52Var2 != null && v52Var2.f15012 == 503) || m6549(v52Var, Integer.MAX_VALUE) != 0) {
                    return null;
                }
            } else {
                if (i2 == 407) {
                    f72Var.getClass();
                    if (f72Var.f5425.type() == Proxy.Type.HTTP) {
                        return ((rr1) this.f8434).f13019.mo3539(f72Var, v52Var);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (i2 != 408) {
                    switch (i2) {
                        case MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION /* 300 */:
                        case 301:
                        case 302:
                        case 303:
                            break;
                        default:
                            return null;
                    }
                } else {
                    if (!((rr1) this.f8434).f13020) {
                        return null;
                    }
                    h52 h52Var2 = (h52) maVar.f9496;
                    if (h52Var2 != null && h52Var2.isOneShot()) {
                        return null;
                    }
                    v52 v52Var3 = v52Var.f15014;
                    if ((v52Var3 != null && v52Var3.f15012 == 408) || m6549(v52Var, 0) > 0) {
                        return null;
                    }
                }
            }
            return v52Var.f15010;
        }
        rr1 rr1Var = (rr1) this.f8434;
        if (!rr1Var.f13026) {
            return null;
        }
        String m9610 = v52.m9610(v52Var, "Location");
        ma maVar2 = v52Var.f15010;
        if (m9610 == null) {
            return null;
        }
        tw0 tw0Var = (tw0) maVar2.f9495;
        tw0Var.getClass();
        try {
            sw0Var = new sw0();
            sw0Var.m9195(tw0Var, m9610);
        } catch (IllegalArgumentException unused) {
            sw0Var = null;
        }
        tw0 m9194 = sw0Var != null ? sw0Var.m9194() : null;
        if (m9194 == null) {
            return null;
        }
        if (!y21.m9980(m9194.f14283, ((tw0) maVar2.f9495).f14283) && !rr1Var.f13023) {
            return null;
        }
        y42 m7198 = maVar2.m7198();
        if (uv2.m9596(str)) {
            int i3 = v52Var.f15012;
            boolean z = str.equals("PROPFIND") || i3 == 308 || i3 == 307;
            if (str.equals("PROPFIND") || i3 == 308 || i3 == 307) {
                m7198.m10031(str, z ? (h52) maVar2.f9496 : null);
            } else {
                m7198.m10031("GET", null);
            }
            if (!z) {
                m7198.f16557.m5167("Transfer-Encoding");
                m7198.f16557.m5167("Content-Length");
                m7198.f16557.m5167(HttpConnection.CONTENT_TYPE);
            }
        }
        if (!ve3.m9671((tw0) maVar2.f9495, m9194)) {
            m7198.f16557.m5167("Authorization");
        }
        m7198.f16556 = m9194;
        return new ma(m7198);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00df, code lost:
    
        r0 = r44.m5980(r5).m9611();
        r0.f14460 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e5, code lost:
    
        if (r22 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e7, code lost:
    
        r5 = i.ji.m6287(r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ed, code lost:
    
        r0.f14449 = r5;
        r0 = r0.m9449();
        r5 = r4.f5341;
        r6 = m6550(r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f9, code lost:
    
        if (r6 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0116, code lost:
    
        r5 = (i.h52) r6.f9496;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x011a, code lost:
    
        if (r5 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0120, code lost:
    
        if (r5.isOneShot() == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0122, code lost:
    
        r4.m5260(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0128, code lost:
    
        i.te3.m9321(r0.f15009);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012d, code lost:
    
        r7 = r23 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0132, code lost:
    
        if (r7 > 20) goto L424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0157, code lost:
    
        throw new java.net.ProtocolException("Too many follow-up requests: " + r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fb, code lost:
    
        if (r5 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ff, code lost:
    
        if (r5.f8432 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0103, code lost:
    
        if (r4.f5347 != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0105, code lost:
    
        r4.f5347 = true;
        r4.f5336.m7645();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0115, code lost:
    
        throw new java.lang.IllegalStateException("Check failed.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ec, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ab, code lost:
    
        i.jk.m6318(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01af, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0199, code lost:
    
        throw new java.lang.IllegalStateException("Check failed.");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0460  */
    /* JADX WARN: Type inference failed for: r0v30, types: [i.k70] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v37, types: [i.y52] */
    @Override // i.t21
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v52 mo6551(i22 i22Var) {
        boolean z;
        y52 y52Var;
        v52 v52Var;
        int i2;
        long j;
        long j2;
        Date date;
        Date date2;
        Date date3;
        String str;
        String str2;
        String str3;
        yy yyVar;
        String str4;
        String str5;
        long j3;
        long j4;
        long j5;
        long j6;
        String sb;
        int i3;
        long j7;
        long j8;
        String str6;
        int i4;
        mm mmVar;
        v52 m9449;
        qm qmVar;
        qm qmVar2;
        v52 v52Var2;
        ?? m7483;
        String str7;
        it0 it0Var;
        tw0 tw0Var;
        ma maVar;
        fc2 fc2Var;
        qz1 qz1Var;
        int i5;
        String str8;
        em m6157;
        jm jmVar;
        ws0 ws0Var;
        long j9;
        long j10;
        String str9;
        ma maVar2;
        f22 f22Var;
        List list;
        ma m6550;
        int i6;
        ma maVar3;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        lo loVar;
        int i7 = this.f8435;
        boolean z2 = true;
        if (i7 == 0) {
            fx fxVar = (fx) this.f8434;
            ma maVar4 = i22Var.f6977;
            y42 m7198 = maVar4.m7198();
            tw0 tw0Var2 = (tw0) maVar4.f9495;
            it0 it0Var2 = (it0) maVar4.f9497;
            h52 h52Var = (h52) maVar4.f9496;
            if (h52Var != null) {
                ak1 contentType = h52Var.contentType();
                if (contentType != null) {
                    m7198.m10032(HttpConnection.CONTENT_TYPE, contentType.f2769);
                }
                long contentLength = h52Var.contentLength();
                if (contentLength != -1) {
                    m7198.m10032("Content-Length", String.valueOf(contentLength));
                    m7198.f16557.m5167("Transfer-Encoding");
                } else {
                    m7198.m10032("Transfer-Encoding", "chunked");
                    m7198.f16557.m5167("Content-Length");
                }
            }
            int i8 = 0;
            if (it0Var2.m6156("Host") == null) {
                m7198.m10032("Host", ve3.m9669(tw0Var2, false));
            }
            if (it0Var2.m6156("Connection") == null) {
                m7198.m10032("Connection", "Keep-Alive");
            }
            if (it0Var2.m6156("Accept-Encoding") == null && it0Var2.m6156("Range") == null) {
                m7198.m10032("Accept-Encoding", "gzip");
                z = true;
            } else {
                z = false;
            }
            List mo5353 = fxVar.mo5353(tw0Var2);
            if (!mo5353.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                for (Object obj : mo5353) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        mr.m7317();
                        throw null;
                    }
                    dx dxVar = (dx) obj;
                    if (i8 > 0) {
                        sb2.append("; ");
                    }
                    sb2.append(dxVar.f4715);
                    sb2.append('=');
                    sb2.append(dxVar.f4714);
                    i8 = i9;
                }
                m7198.m10032("Cookie", sb2.toString());
            }
            if (it0Var2.m6156("User-Agent") == null) {
                m7198.m10032("User-Agent", "okhttp/5.3.2");
            }
            ma maVar5 = new ma(m7198);
            v52 m5980 = i22Var.m5980(maVar5);
            it0 it0Var3 = m5980.f15008;
            rw0.m8925(fxVar, (tw0) maVar5.f9495, it0Var3);
            u52 m9611 = m5980.m9611();
            m9611.f14460 = maVar5;
            if (z && "gzip".equalsIgnoreCase(v52.m9610(m5980, HttpConnection.CONTENT_ENCODING)) && rw0.m8927(m5980) && (y52Var = m5980.f15009) != null) {
                rs0 rs0Var = new rs0(y52Var.mo5454());
                em m61572 = it0Var3.m6157();
                m61572.m5167(HttpConnection.CONTENT_ENCODING);
                m61572.m5167("Content-Length");
                m9611.f14453 = m61572.m5163().m6157();
                m9611.f14457 = new r22(v52.m9610(m5980, HttpConnection.CONTENT_TYPE), -1L, new b22(rs0Var));
            }
            return m9611.m9449();
        }
        if (i7 != 1) {
            ma maVar6 = i22Var.f6977;
            f22 f22Var2 = i22Var.f6984;
            ma maVar7 = maVar6;
            List list2 = xf0.f16260;
            v52 v52Var3 = null;
            int i10 = 0;
            loop0: while (true) {
                List list3 = list2;
                boolean z3 = z2;
                while (true) {
                    if (f22Var2.f5341 != null) {
                        str9 = "Check failed.";
                        break loop0;
                    }
                    synchronized (f22Var2) {
                        try {
                            try {
                                if (f22Var2.f5340) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (f22Var2.f5339 || f22Var2.f5345 || f22Var2.f5344) {
                                    break loop0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            maVar7 = f22Var2;
                        }
                    }
                    if (z3) {
                        List list4 = list3;
                        rr1 rr1Var = f22Var2.f5334;
                        em2 em2Var = rr1Var.f13032;
                        h22 h22Var = f22Var2.f5337;
                        int i11 = rr1Var.f13039;
                        int i12 = rr1Var.f13036;
                        int i13 = i22Var.f6978;
                        int i14 = i22Var.f6981;
                        boolean z4 = rr1Var.f13020;
                        boolean z5 = rr1Var.f13021;
                        tw0 tw0Var3 = (tw0) maVar7.f9495;
                        tw0Var3.getClass();
                        if (tw0Var3.m9393()) {
                            SSLSocketFactory sSLSocketFactory2 = rr1Var.f13011;
                            if (sSLSocketFactory2 == null) {
                                str9 = "CLEARTEXT-only client";
                                break loop0;
                            }
                            maVar3 = maVar7;
                            HostnameVerifier hostnameVerifier2 = rr1Var.f13041;
                            loVar = rr1Var.f13035;
                            sSLSocketFactory = sSLSocketFactory2;
                            hostnameVerifier = hostnameVerifier2;
                        } else {
                            maVar3 = maVar7;
                            sSLSocketFactory = null;
                            hostnameVerifier = null;
                            loVar = null;
                        }
                        x4 x4Var = new x4(tw0Var3.f14279, tw0Var3.f14277, rr1Var.f13017, rr1Var.f13018, sSLSocketFactory, hostnameVerifier, loVar, rr1Var.f13019, rr1Var.f13014, rr1Var.f13040, rr1Var.f13013, rr1Var.f13015);
                        ed1 ed1Var = f22Var2.f5334.f13031;
                        f22 f22Var3 = f22Var2;
                        list = list4;
                        s22 s22Var = new s22(em2Var, h22Var, i11, i12, i13, i14, z4, z5, x4Var, ed1Var, f22Var3, maVar3);
                        f22Var = f22Var3;
                        maVar2 = maVar3;
                        rr1 rr1Var2 = f22Var.f5334;
                        f22Var.f5333 = rr1Var2.f13021 ? new ki0(s22Var, rr1Var2.f13032) : new ed1(s22Var, 18);
                    } else {
                        maVar2 = maVar7;
                        f22Var = f22Var2;
                        list = list3;
                    }
                    try {
                        if (f22Var.O) {
                            throw new IOException("Canceled");
                        }
                        try {
                            break;
                        } catch (IOException e) {
                            if (!m6552(e, f22Var, maVar2)) {
                                byte[] bArr = te3.f14049;
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    uv2.m9561(e, (Exception) it.next());
                                }
                                throw e;
                            }
                            list3 = lr.m6849(list, e);
                            f22Var.m5260(true);
                            f22Var2 = f22Var;
                            maVar7 = maVar2;
                            z3 = false;
                        }
                    } catch (Throwable th3) {
                        f22Var.m5260(true);
                        throw th3;
                    }
                }
                f22Var.m5260(true);
                v52Var3 = m9449;
                list2 = list;
                f22Var2 = f22Var;
                maVar7 = m6550;
                i10 = i6;
                z2 = true;
            }
        } else {
            nm nmVar = (nm) this.f8434;
            if (nmVar != null) {
                ma maVar8 = i22Var.f6977;
                tw0 tw0Var4 = (tw0) maVar8.f9495;
                try {
                    m7483 = nmVar.f10300.m7483(ji.m6293(tw0Var4));
                } catch (IOException unused) {
                }
                if (m7483 != 0) {
                    try {
                        km kmVar = new km((fg2) m7483.f8232.get(0));
                        str7 = kmVar.f8468;
                        it0Var = kmVar.f8466;
                        tw0Var = kmVar.f8467;
                        it0 it0Var4 = kmVar.f8464;
                        String m6156 = it0Var4.m6156(HttpConnection.CONTENT_TYPE);
                        String m61562 = it0Var4.m6156("Content-Length");
                        tw0Var.getClass();
                        it0Var.getClass();
                        str7.getClass();
                        y42 y42Var = new y42();
                        y42Var.f16556 = tw0Var;
                        y42Var.f16557 = it0Var.m6157();
                        y42Var.m10031(!str7.equals(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR) ? str7 : "GET", null);
                        maVar = new ma(y42Var);
                        x52 x52Var = y52.f16565;
                        fc2Var = js2.f7984;
                        new ArrayList(20);
                        qz1Var = kmVar.f8461;
                        qz1Var.getClass();
                        i5 = kmVar.f8459;
                        str8 = kmVar.f8460;
                        str8.getClass();
                        m6157 = it0Var4.m6157();
                        jmVar = new jm(m7483, m6156, m61562);
                        ws0Var = kmVar.f8465;
                        j9 = kmVar.f8462;
                        j10 = kmVar.f8463;
                    } catch (IOException unused2) {
                    }
                    if (i5 < 0) {
                        throw new IllegalStateException(f30.m5276(i5, "code < 0: ").toString());
                    }
                    it0 m5163 = m6157.m5163();
                    v52Var2 = new v52(maVar, qz1Var, str8, i5, ws0Var, m5163, jmVar, null, null, null, null, j9, j10, null, fc2Var);
                    if (tw0Var.equals(tw0Var4) && str7.equals((String) maVar8.f9493)) {
                        Set<String> m6298 = ji.m6298(m5163);
                        if (!m6298.isEmpty()) {
                            for (String str10 : m6298) {
                                if (it0Var.m6153(str10).equals(((it0) maVar8.f9497).m6153(str10))) {
                                }
                            }
                        }
                        v52Var = v52Var2;
                    }
                    m7483 = v52Var2.f15009;
                    te3.m9321(m7483);
                }
                v52Var2 = null;
                v52Var = v52Var2;
            } else {
                v52Var = null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            ma maVar9 = i22Var.f6977;
            if (v52Var != null) {
                j = v52Var.f15015;
                j2 = v52Var.f15018;
                it0 it0Var5 = v52Var.f15008;
                int size = it0Var5.size();
                int i15 = 0;
                i2 = -1;
                date = null;
                date2 = null;
                date3 = null;
                str = null;
                str2 = null;
                str3 = null;
                while (i15 < size) {
                    String m6155 = it0Var5.m6155(i15);
                    long j11 = currentTimeMillis;
                    String m6152 = it0Var5.m6152(i15);
                    if (m6155.equalsIgnoreCase("Date")) {
                        str3 = m6152;
                        date = y00.m9962(m6152);
                    } else if (m6155.equalsIgnoreCase("Expires")) {
                        date2 = y00.m9962(m6152);
                    } else if (m6155.equalsIgnoreCase("Last-Modified")) {
                        str2 = m6152;
                        date3 = y00.m9962(m6152);
                    } else if (m6155.equalsIgnoreCase("ETag")) {
                        str = m6152;
                    } else if (m6155.equalsIgnoreCase("Age")) {
                        i2 = te3.m9312(-1, m6152);
                    }
                    i15++;
                    currentTimeMillis = j11;
                }
            } else {
                i2 = -1;
                j = 0;
                j2 = 0;
                date = null;
                date2 = null;
                date3 = null;
                str = null;
                str2 = null;
                str3 = null;
            }
            long j12 = currentTimeMillis;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (v52Var == null) {
                yyVar = new yy(maVar9, null, false);
            } else {
                Object obj2 = null;
                tw0 tw0Var5 = (tw0) maVar9.f9495;
                it0 it0Var6 = (it0) maVar9.f9497;
                if (tw0Var5.m9393() && v52Var.f15007 == null) {
                    yyVar = new yy(maVar9, obj2, false);
                } else {
                    boolean z6 = false;
                    if (y21.m9990(v52Var, maVar9)) {
                        om omVar = (om) maVar9.f9492;
                        if (omVar == null) {
                            int i16 = om.f10794;
                            omVar = e10.m5040((it0) maVar9.f9497);
                            maVar9.f9492 = omVar;
                        }
                        if (!omVar.f10806 && it0Var6.m6156("If-Modified-Since") == null && it0Var6.m6156("If-None-Match") == null) {
                            om m9612 = v52Var.m9612();
                            if (date != null) {
                                str4 = "If-None-Match";
                                str5 = "If-Modified-Since";
                                j3 = j;
                                j4 = Math.max(0L, j2 - date.getTime());
                            } else {
                                str4 = "If-None-Match";
                                str5 = "If-Modified-Since";
                                j3 = j;
                                j4 = 0;
                            }
                            if (i2 != -1) {
                                j4 = Math.max(j4, timeUnit.toMillis(i2));
                            }
                            long max = j4 + Math.max(0L, j2 - j3) + Math.max(0L, j12 - j2);
                            int i17 = v52Var.m9612().f10807;
                            if (i17 != -1) {
                                j6 = timeUnit.toMillis(i17);
                            } else if (date2 != null) {
                                if (date != null) {
                                    j2 = date.getTime();
                                }
                                j6 = date2.getTime() - j2;
                                if (j6 <= 0) {
                                    j6 = 0;
                                }
                            } else {
                                if (date3 != null) {
                                    List list5 = ((tw0) v52Var.f15010.f9495).f14278;
                                    if (list5 == null) {
                                        sb = null;
                                    } else {
                                        StringBuilder sb3 = new StringBuilder();
                                        bu0.m3842(list5, sb3);
                                        sb = sb3.toString();
                                    }
                                    if (sb == null) {
                                        if (date != null) {
                                            j3 = date.getTime();
                                        }
                                        long time = j3 - date3.getTime();
                                        j5 = 0;
                                        if (time > 0) {
                                            j6 = time / 10;
                                            i3 = omVar.f10807;
                                            if (i3 != -1) {
                                                j6 = Math.min(j6, timeUnit.toMillis(i3));
                                            }
                                            int i18 = omVar.f10801;
                                            long millis = i18 == -1 ? timeUnit.toMillis(i18) : j5;
                                            if (!m9612.f10803 || (i4 = omVar.f10804) == -1) {
                                                j7 = max;
                                                j8 = j5;
                                            } else {
                                                j7 = max;
                                                j8 = timeUnit.toMillis(i4);
                                            }
                                            if (!m9612.f10806) {
                                                long j13 = j7 + millis;
                                                if (j13 < j8 + j6) {
                                                    u52 m96112 = v52Var.m9611();
                                                    if (j13 >= j6) {
                                                        m96112.f14453.m5168("Warning", "110 HttpURLConnection \"Response is stale\"");
                                                    }
                                                    if (j7 > 86400000 && v52Var.m9612().f10807 == -1 && date2 == null) {
                                                        m96112.f14453.m5168("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                                    }
                                                    yyVar = new yy(null, m96112.m9449(), false);
                                                }
                                            }
                                            if (str == null) {
                                                str6 = str4;
                                            } else {
                                                if (date3 != null) {
                                                    str = str2;
                                                } else if (date != null) {
                                                    str = str3;
                                                } else {
                                                    yyVar = new yy(maVar9, null, false);
                                                }
                                                str6 = str5;
                                            }
                                            String str11 = str;
                                            em m61573 = it0Var6.m6157();
                                            str11.getClass();
                                            gi.m5587(m61573, str6, str11);
                                            y42 m71982 = maVar9.m7198();
                                            m71982.f16557 = m61573.m5163().m6157();
                                            yyVar = new yy(new ma(m71982), v52Var, false);
                                        }
                                        j6 = j5;
                                        i3 = omVar.f10807;
                                        if (i3 != -1) {
                                        }
                                        int i182 = omVar.f10801;
                                        if (i182 == -1) {
                                        }
                                        if (m9612.f10803) {
                                        }
                                        j7 = max;
                                        j8 = j5;
                                        if (!m9612.f10806) {
                                        }
                                        if (str == null) {
                                        }
                                        String str112 = str;
                                        em m615732 = it0Var6.m6157();
                                        str112.getClass();
                                        gi.m5587(m615732, str6, str112);
                                        y42 m719822 = maVar9.m7198();
                                        m719822.f16557 = m615732.m5163().m6157();
                                        yyVar = new yy(new ma(m719822), v52Var, false);
                                    }
                                }
                                j5 = 0;
                                j6 = j5;
                                i3 = omVar.f10807;
                                if (i3 != -1) {
                                }
                                int i1822 = omVar.f10801;
                                if (i1822 == -1) {
                                }
                                if (m9612.f10803) {
                                }
                                j7 = max;
                                j8 = j5;
                                if (!m9612.f10806) {
                                }
                                if (str == null) {
                                }
                                String str1122 = str;
                                em m6157322 = it0Var6.m6157();
                                str1122.getClass();
                                gi.m5587(m6157322, str6, str1122);
                                y42 m7198222 = maVar9.m7198();
                                m7198222.f16557 = m6157322.m5163().m6157();
                                yyVar = new yy(new ma(m7198222), v52Var, false);
                            }
                            j5 = 0;
                            i3 = omVar.f10807;
                            if (i3 != -1) {
                            }
                            int i18222 = omVar.f10801;
                            if (i18222 == -1) {
                            }
                            if (m9612.f10803) {
                            }
                            j7 = max;
                            j8 = j5;
                            if (!m9612.f10806) {
                            }
                            if (str == null) {
                            }
                            String str11222 = str;
                            em m61573222 = it0Var6.m6157();
                            str11222.getClass();
                            gi.m5587(m61573222, str6, str11222);
                            y42 m71982222 = maVar9.m7198();
                            m71982222.f16557 = m61573222.m5163().m6157();
                            yyVar = new yy(new ma(m71982222), v52Var, false);
                        } else {
                            yyVar = new yy(maVar9, null, false);
                        }
                    } else {
                        yyVar = new yy(maVar9, obj2, z6);
                    }
                }
            }
            if (((ma) yyVar.f17017) != null) {
                om omVar2 = (om) maVar9.f9492;
                if (omVar2 == null) {
                    int i19 = om.f10794;
                    omVar2 = e10.m5040((it0) maVar9.f9497);
                    maVar9.f9492 = omVar2;
                }
                if (omVar2.f10802) {
                    Object obj3 = null;
                    yyVar = new yy(obj3, obj3, false);
                }
            }
            ma maVar10 = (ma) yyVar.f17017;
            v52 v52Var4 = (v52) yyVar.f17018;
            nm nmVar2 = (nm) this.f8434;
            if (nmVar2 != null) {
                synchronized (nmVar2) {
                }
            }
            if (v52Var != null && v52Var4 == null) {
                te3.m9321(v52Var.f15009);
            }
            if (maVar10 != null) {
                try {
                    v52 m59802 = i22Var.m5980(maVar10);
                    if (v52Var4 != null) {
                        if (m59802.f15012 == 304) {
                            u52 m96113 = v52Var4.m9611();
                            it0 it0Var7 = v52Var4.f15008;
                            it0 it0Var8 = m59802.f15008;
                            ArrayList arrayList = new ArrayList(20);
                            int size2 = it0Var7.size();
                            for (int i20 = 0; i20 < size2; i20++) {
                                String m61552 = it0Var7.m6155(i20);
                                String m61522 = it0Var7.m6152(i20);
                                if ((!"Warning".equalsIgnoreCase(m61552) || !jj2.m6307(m61522, HomeTabInfo.ALL_FRAG_POS, false)) && ("Content-Length".equalsIgnoreCase(m61552) || HttpConnection.CONTENT_ENCODING.equalsIgnoreCase(m61552) || HttpConnection.CONTENT_TYPE.equalsIgnoreCase(m61552) || !qk0.m8589(m61552) || it0Var8.m6156(m61552) == null)) {
                                    arrayList.add(m61552);
                                    arrayList.add(cj2.m3992(m61522).toString());
                                }
                            }
                            int size3 = it0Var8.size();
                            for (int i21 = 0; i21 < size3; i21++) {
                                String m61553 = it0Var8.m6155(i21);
                                if (!"Content-Length".equalsIgnoreCase(m61553) && !HttpConnection.CONTENT_ENCODING.equalsIgnoreCase(m61553) && !HttpConnection.CONTENT_TYPE.equalsIgnoreCase(m61553) && qk0.m8589(m61553)) {
                                    String m61523 = it0Var8.m6152(i21);
                                    arrayList.add(m61553);
                                    arrayList.add(cj2.m3992(m61523).toString());
                                }
                            }
                            m96113.f14453 = new it0((String[]) arrayList.toArray(new String[0])).m6157();
                            m96113.f14450 = m59802.f15015;
                            m96113.f14447 = m59802.f15018;
                            v52 m6287 = ji.m6287(v52Var4);
                            u52.m9448(m6287, "cacheResponse");
                            m96113.f14456 = m6287;
                            v52 m62872 = ji.m6287(m59802);
                            u52.m9448(m62872, "networkResponse");
                            m96113.f14455 = m62872;
                            m9449 = m96113.m9449();
                            m59802.f15009.close();
                            nm nmVar3 = (nm) this.f8434;
                            nmVar3.getClass();
                            synchronized (nmVar3) {
                            }
                            ((nm) this.f8434).getClass();
                            km kmVar2 = new km(m9449);
                            y52 y52Var2 = v52Var4.f15009;
                            y52Var2.getClass();
                            k70 k70Var = ((jm) y52Var2).f7879;
                            try {
                                qmVar2 = k70Var.f8231.m7482(k70Var.f8230, k70Var.f8229);
                                if (qmVar2 != null) {
                                    try {
                                        kmVar2.m6561(qmVar2);
                                        qmVar2.m8655();
                                    } catch (IOException unused3) {
                                        if (qmVar2 != null) {
                                            try {
                                                qmVar2.m8658();
                                            } catch (IOException unused4) {
                                            }
                                        }
                                        return m9449;
                                    }
                                }
                            } catch (IOException unused5) {
                                qmVar2 = null;
                            }
                        } else {
                            te3.m9321(v52Var4.f15009);
                        }
                    }
                    u52 m96114 = m59802.m9611();
                    v52 m62873 = v52Var4 != null ? ji.m6287(v52Var4) : null;
                    u52.m9448(m62873, "cacheResponse");
                    m96114.f14456 = m62873;
                    v52 m62874 = ji.m6287(m59802);
                    u52.m9448(m62874, "networkResponse");
                    m96114.f14455 = m62874;
                    v52 m94492 = m96114.m9449();
                    if (((nm) this.f8434) != null) {
                        if (rw0.m8927(m94492) && y21.m9990(m94492, maVar10)) {
                            nm nmVar4 = (nm) this.f8434;
                            u52 m96115 = m94492.m9611();
                            m96115.f14460 = maVar10;
                            v52 m94493 = m96115.m9449();
                            nmVar4.getClass();
                            ma maVar11 = m94493.f15010;
                            String str12 = (String) maVar11.f9493;
                            if (uv2.m9572(str12)) {
                                nmVar4.m7551(maVar11);
                            } else {
                                if (str12.equals("GET") && !ji.m6298(m94493.f15008).contains("*")) {
                                    km kmVar3 = new km(m94493);
                                    try {
                                        n70 n70Var = nmVar4.f10300;
                                        String m6293 = ji.m6293((tw0) maVar11.f9495);
                                        String str13 = n70.f10022;
                                        qmVar = n70Var.m7482(-1L, m6293);
                                    } catch (IOException unused6) {
                                        qmVar = null;
                                    }
                                    if (qmVar != null) {
                                        try {
                                            kmVar3.m6561(qmVar);
                                            mmVar = new mm(nmVar4, qmVar);
                                        } catch (IOException unused7) {
                                            if (qmVar != null) {
                                                qmVar.m8658();
                                            }
                                            mmVar = null;
                                            if (mmVar != null) {
                                            }
                                            return m94492;
                                        }
                                        if (mmVar != null) {
                                            lm lmVar = (lm) mmVar.f9697;
                                            kl mo5454 = m94492.f15009.mo5454();
                                            lmVar.getClass();
                                            pm pmVar = new pm(mo5454, mmVar, new a22(lmVar));
                                            String m9610 = v52.m9610(m94492, HttpConnection.CONTENT_TYPE);
                                            long mo5456 = m94492.f15009.mo5456();
                                            u52 m96116 = m94492.m9611();
                                            m96116.f14457 = new r22(m9610, mo5456, new b22(pmVar));
                                            m9449 = m96116.m9449();
                                        }
                                    }
                                }
                                mmVar = null;
                                if (mmVar != null) {
                                }
                            }
                            mmVar = null;
                            if (mmVar != null) {
                            }
                        } else if (uv2.m9572((String) maVar10.f9493)) {
                            try {
                                ((nm) this.f8434).m7551(maVar10);
                            } catch (IOException unused8) {
                            }
                        }
                    }
                    return m94492;
                } catch (Throwable th4) {
                    if (v52Var != null) {
                        te3.m9321(v52Var.f15009);
                    }
                    throw th4;
                }
            }
            if (v52Var4 == null) {
                m9449 = new v52(i22Var.f6977, qz1.HTTP_1_1, "Unsatisfiable Request (only-if-cached)", 504, null, new it0((String[]) new ArrayList(20).toArray(new String[0])), y52.f16565, null, null, null, null, -1L, System.currentTimeMillis(), null, js2.f7984);
            } else {
                u52 m96117 = v52Var4.m9611();
                v52 m62875 = ji.m6287(v52Var4);
                u52.m9448(m62875, "cacheResponse");
                m96117.f14456 = m62875;
                m9449 = m96117.m9449();
            }
        }
        return m9449;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean m6552(IOException iOException, f22 f22Var, ma maVar) {
        kh0 kh0Var;
        h52 h52Var;
        boolean z = iOException instanceof vu;
        if (((rr1) this.f8434).f13020 && ((z || (((h52Var = (h52) maVar.f9496) == null || !h52Var.isOneShot()) && !(iOException instanceof FileNotFoundException))) && !(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) : (iOException instanceof SocketTimeoutException) && z) && (kh0Var = f22Var.f5343) != null && kh0Var.f8431)) {
            nh0 nh0Var = f22Var.f5333;
            nh0Var.getClass();
            s22 mo5113 = nh0Var.mo5113();
            kh0 kh0Var2 = f22Var.f5343;
            if (mo5113.m9095(kh0Var2 != null ? kh0Var2.m6542() : null)) {
                return true;
            }
        }
        return false;
    }
}
