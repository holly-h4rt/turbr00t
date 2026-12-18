package i;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zm implements t21 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f17418;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final zm f17416 = new zm(0);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final zm f17417 = new zm(1);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final zm f17415 = new zm(2);

    public /* synthetic */ zm(int i2) {
        this.f17418 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x016e, code lost:
    
        if ("chunked".equalsIgnoreCase(i.v52.m9610(r0, "Transfer-Encoding")) == false) goto L180;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d6 A[Catch: IOException -> 0x03cc, TRY_ENTER, TryCatch #5 {IOException -> 0x03cc, blocks: (B:157:0x02a3, B:107:0x02aa, B:117:0x02d6, B:119:0x02de, B:124:0x02f7, B:125:0x033e, B:127:0x0355, B:133:0x036e, B:135:0x037c, B:136:0x03a0, B:137:0x035f, B:140:0x032f, B:143:0x03a2, B:144:0x03a5, B:150:0x02ea, B:151:0x02f1, B:154:0x03a6, B:139:0x0311), top: B:156:0x02a3, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0355 A[Catch: IOException -> 0x03cc, TryCatch #5 {IOException -> 0x03cc, blocks: (B:157:0x02a3, B:107:0x02aa, B:117:0x02d6, B:119:0x02de, B:124:0x02f7, B:125:0x033e, B:127:0x0355, B:133:0x036e, B:135:0x037c, B:136:0x03a0, B:137:0x035f, B:140:0x032f, B:143:0x03a2, B:144:0x03a5, B:150:0x02ea, B:151:0x02f1, B:154:0x03a6, B:139:0x0311), top: B:156:0x02a3, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0162  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // i.t21
    /* renamed from: ۦۖ۫ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v52 mo6551(i22 i22Var) {
        u52 u52Var;
        long j;
        IOException iOException;
        ma maVar;
        long j2;
        v52 m9449;
        int i2;
        y52 y52Var;
        boolean z;
        u52 m9611;
        v52 m94492;
        ma maVar2;
        y52 y52Var2;
        long parseLong;
        mh0 xv0Var;
        int i3 = this.f17418;
        ?? r5 = 1;
        if (i3 == 0) {
            kh0 kh0Var = i22Var.f6979;
            kh0Var.getClass();
            f22 f22Var = (f22) kh0Var.f8433;
            mh0 mh0Var = (mh0) kh0Var.f8429;
            ma maVar3 = i22Var.f6977;
            h52 h52Var = (h52) maVar3.f9496;
            it0 it0Var = (it0) maVar3.f9497;
            long currentTimeMillis = System.currentTimeMillis();
            boolean z2 = false;
            mh0 mh0Var2 = (!uv2.m9596((String) maVar3.f9493) || h52Var == null) ? null : 1;
            boolean equalsIgnoreCase = "upgrade".equalsIgnoreCase(it0Var.m6156("Connection"));
            try {
                try {
                    mh0Var.mo6166(maVar3);
                    if (mh0Var2 != null) {
                        try {
                            if ("100-continue".equalsIgnoreCase(it0Var.m6156("Expect"))) {
                                try {
                                    mh0Var.mo6168();
                                    u52Var = kh0Var.m6540(true);
                                } catch (IOException e) {
                                    kh0Var.m6538(e);
                                    throw e;
                                }
                            } else {
                                u52Var = null;
                            }
                            if (u52Var == null) {
                                try {
                                    if (h52Var.isDuplex()) {
                                        try {
                                            mh0Var.mo6168();
                                            h52Var.writeTo(new a22(kh0Var.m6541(maVar3, true)));
                                        } catch (IOException e2) {
                                            kh0Var.m6538(e2);
                                            throw e2;
                                        }
                                    } else {
                                        a22 a22Var = new a22(kh0Var.m6541(maVar3, false));
                                        h52Var.writeTo(a22Var);
                                        a22Var.close();
                                    }
                                    mh0Var2 = mh0Var;
                                    r5 = maVar3;
                                    j = currentTimeMillis;
                                } catch (IOException e3) {
                                    e = e3;
                                    mh0Var2 = mh0Var;
                                    r5 = maVar3;
                                    j = currentTimeMillis;
                                    if (e instanceof vu) {
                                    }
                                }
                            } else {
                                r5 = maVar3;
                                j = currentTimeMillis;
                                mh0Var2 = mh0Var;
                                try {
                                    f22Var.m5264(kh0Var, true, false, false, false, null);
                                    r5 = r5;
                                    if (kh0Var.m6542().f5894 == null) {
                                        mh0Var2.mo6167().mo5467();
                                        r5 = r5;
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    if (e instanceof vu) {
                                        throw e;
                                    }
                                    if (!kh0Var.f8431) {
                                        throw e;
                                    }
                                    iOException = e;
                                    maVar = r5;
                                    if (u52Var == null) {
                                    }
                                    u52Var.f14460 = maVar;
                                    u52Var.f14452 = kh0Var.m6542().f5892;
                                    j2 = j;
                                    u52Var.f14450 = j2;
                                    u52Var.f14447 = System.currentTimeMillis();
                                    m9449 = u52Var.m9449();
                                    i2 = m9449.f15012;
                                    while (true) {
                                        y52Var = m9449.f15009;
                                        if (i2 != 100) {
                                        }
                                        u52 m6540 = kh0Var.m6540(z2);
                                        m6540.getClass();
                                        m6540.f14460 = maVar;
                                        m6540.f14452 = kh0Var.m6542().f5892;
                                        m6540.f14450 = j2;
                                        boolean z3 = equalsIgnoreCase;
                                        m6540.f14447 = System.currentTimeMillis();
                                        m9449 = m6540.m9449();
                                        i2 = m9449.f15012;
                                        equalsIgnoreCase = z3;
                                        z2 = false;
                                    }
                                    if (i2 == 101) {
                                    }
                                    z = z2;
                                    if (equalsIgnoreCase) {
                                    }
                                    String m9610 = v52.m9610(m9449, HttpConnection.CONTENT_TYPE);
                                    long mo6165 = mh0Var2.mo6165(m9449);
                                    r22 r22Var = new r22(m9610, mo6165, new b22(new jh0(kh0Var, mh0Var2.mo6172(m9449), mo6165, false)));
                                    m9611 = m9449.m9611();
                                    m9611.f14457 = r22Var;
                                    m9611.f14451 = new p12(27);
                                    m94492 = m9611.m9449();
                                    maVar2 = m94492.f15010;
                                    maVar2.getClass();
                                    if (!"close".equalsIgnoreCase(((it0) maVar2.f9497).m6156("Connection"))) {
                                    }
                                    mh0Var2.mo6167().mo5467();
                                    if (i2 != 204) {
                                    }
                                    throw new ProtocolException("HTTP " + i2 + " had non-zero Content-Length: " + m94492.f15009.mo5456());
                                }
                            }
                        } catch (IOException e5) {
                            e = e5;
                            mh0Var2 = mh0Var;
                            r5 = maVar3;
                            j = currentTimeMillis;
                            u52Var = null;
                            if (e instanceof vu) {
                            }
                        }
                    } else {
                        mh0Var2 = mh0Var;
                        r5 = maVar3;
                        j = currentTimeMillis;
                        f22Var.m5264(kh0Var, true, false, false, false, null);
                        u52Var = null;
                    }
                    if (h52Var == null || !h52Var.isDuplex()) {
                        try {
                            mh0Var2.mo6171();
                        } catch (IOException e6) {
                            kh0Var.m6538(e6);
                            throw e6;
                        }
                    }
                    iOException = null;
                    maVar = r5;
                } catch (IOException e7) {
                    e = e7;
                }
                if (u52Var == null) {
                    try {
                        u52Var = kh0Var.m6540(false);
                        u52Var.getClass();
                    } catch (IOException e8) {
                        if (iOException == null) {
                            throw e8;
                        }
                        uv2.m9561(iOException, e8);
                        throw iOException;
                    }
                }
                u52Var.f14460 = maVar;
                u52Var.f14452 = kh0Var.m6542().f5892;
                j2 = j;
                u52Var.f14450 = j2;
                u52Var.f14447 = System.currentTimeMillis();
                m9449 = u52Var.m9449();
                i2 = m9449.f15012;
                while (true) {
                    y52Var = m9449.f15009;
                    if (i2 != 100 || (102 <= i2 && i2 < 200)) {
                        u52 m65402 = kh0Var.m6540(z2);
                        m65402.getClass();
                        m65402.f14460 = maVar;
                        m65402.f14452 = kh0Var.m6542().f5892;
                        m65402.f14450 = j2;
                        boolean z32 = equalsIgnoreCase;
                        m65402.f14447 = System.currentTimeMillis();
                        m9449 = m65402.m9449();
                        i2 = m9449.f15012;
                        equalsIgnoreCase = z32;
                        z2 = false;
                    }
                }
                try {
                    if (i2 == 101) {
                        if (kh0Var.m6542().f5894 != null) {
                            throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
                        }
                        if ("upgrade".equalsIgnoreCase(v52.m9610(m9449, "Connection"))) {
                            z = true;
                            if (equalsIgnoreCase || !z) {
                                String m96102 = v52.m9610(m9449, HttpConnection.CONTENT_TYPE);
                                long mo61652 = mh0Var2.mo6165(m9449);
                                r22 r22Var2 = new r22(m96102, mo61652, new b22(new jh0(kh0Var, mh0Var2.mo6172(m9449), mo61652, false)));
                                m9611 = m9449.m9611();
                                m9611.f14457 = r22Var2;
                                m9611.f14451 = new p12(27);
                            } else {
                                m9611 = m9449.m9611();
                                m9611.f14457 = new fx2(y52Var.mo5455(), y52Var.mo5456());
                                m9611.f14458 = kh0Var.m6539();
                            }
                            m94492 = m9611.m9449();
                            maVar2 = m94492.f15010;
                            maVar2.getClass();
                            if (!"close".equalsIgnoreCase(((it0) maVar2.f9497).m6156("Connection")) || "close".equalsIgnoreCase(v52.m9610(m94492, "Connection"))) {
                                mh0Var2.mo6167().mo5467();
                            }
                            if ((i2 != 204 || i2 == 205) && m94492.f15009.mo5456() > 0) {
                                throw new ProtocolException("HTTP " + i2 + " had non-zero Content-Length: " + m94492.f15009.mo5456());
                            }
                        }
                    }
                    String m961022 = v52.m9610(m9449, HttpConnection.CONTENT_TYPE);
                    long mo616522 = mh0Var2.mo6165(m9449);
                    r22 r22Var22 = new r22(m961022, mo616522, new b22(new jh0(kh0Var, mh0Var2.mo6172(m9449), mo616522, false)));
                    m9611 = m9449.m9611();
                    m9611.f14457 = r22Var22;
                    m9611.f14451 = new p12(27);
                    m94492 = m9611.m9449();
                    maVar2 = m94492.f15010;
                    maVar2.getClass();
                    if (!"close".equalsIgnoreCase(((it0) maVar2.f9497).m6156("Connection"))) {
                    }
                    mh0Var2.mo6167().mo5467();
                    if (i2 != 204) {
                    }
                    throw new ProtocolException("HTTP " + i2 + " had non-zero Content-Length: " + m94492.f15009.mo5456());
                } catch (IOException e9) {
                    kh0Var.m6538(e9);
                    throw e9;
                }
                z = z2;
                if (equalsIgnoreCase) {
                }
            } catch (IOException e10) {
                kh0Var.m6538(e10);
                throw e10;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    ma maVar4 = i22Var.f6977;
                    o22 o22Var = (o22) maVar4.m7197();
                    if (o22Var == null) {
                        return i22Var.m5980(maVar4);
                    }
                    int i4 = o22Var.f10517;
                    int i5 = o22Var.f10518;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    timeUnit.getClass();
                    if (i22Var.f6979 == null) {
                        i22 m5979 = i22.m5979(i22Var, 0, null, null, ve3.m9670("connectTimeout", i5, timeUnit), 0, 0, 55);
                        if (m5979.f6979 == null) {
                            long j3 = i4;
                            i22 m59792 = i22.m5979(m5979, 0, null, null, 0, ve3.m9670("readTimeout", j3, timeUnit), 0, 47);
                            if (m59792.f6979 == null) {
                                return i22.m5979(m59792, 0, null, null, 0, 0, ve3.m9670("writeTimeout", j3, timeUnit), 31).m5980(maVar4);
                            }
                        }
                    }
                    jk.m6318("Timeouts can't be adjusted in a network interceptor");
                    return null;
                }
                f22 f22Var2 = i22Var.f6984;
                synchronized (f22Var2) {
                    if (!f22Var2.f5342) {
                        throw new IllegalStateException("released");
                    }
                    if (f22Var2.f5340 || f22Var2.f5339 || f22Var2.f5345 || f22Var2.f5344) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                nh0 nh0Var = f22Var2.f5333;
                nh0Var.getClass();
                g22 find = nh0Var.find();
                rr1 rr1Var = f22Var2.f5334;
                find.getClass();
                rr1Var.getClass();
                int i6 = i22Var.f6981;
                t80 t80Var = find.f5897;
                hw0 hw0Var = find.f5894;
                if (hw0Var != null) {
                    xv0Var = new iw0(rr1Var, find, i22Var, hw0Var);
                } else {
                    find.f5891.setSoTimeout(i6);
                    ((b22) t80Var.f13865).f2954.timeout().mo4017(i6);
                    ((a22) t80Var.f13864).f2492.timeout().mo4017(i22Var.f6982);
                    xv0Var = new xv0(rr1Var, find, t80Var);
                }
                kh0 kh0Var2 = new kh0(f22Var2, nh0Var, xv0Var);
                f22Var2.f5341 = kh0Var2;
                f22Var2.f5343 = kh0Var2;
                synchronized (f22Var2) {
                    f22Var2.f5339 = true;
                    f22Var2.f5340 = true;
                }
                if (!f22Var2.O) {
                    return i22.m5979(i22Var, 0, kh0Var2, null, 0, 0, 0, 61).m5980(i22Var.f6977);
                }
                vk0.m9708("Canceled");
                return null;
            }
            ma maVar5 = i22Var.f6977;
            m94492 = i22Var.m5980(maVar5);
            o22 o22Var2 = (o22) maVar5.m7197();
            if (o22Var2 != null && o22Var2.f10516 && (y52Var2 = m94492.f15009) != null && !"HEAD".equals((String) m94492.f15010.f9493)) {
                int i7 = m94492.f15012;
                if ((i7 >= 100 && i7 < 200) || i7 == 204 || i7 == 304) {
                    String m96103 = v52.m9610(m94492, "Content-Length");
                    if (m96103 != null) {
                        try {
                            parseLong = Long.parseLong(m96103);
                        } catch (NumberFormatException unused) {
                        }
                        if (parseLong == -1) {
                        }
                    }
                    parseLong = -1;
                    if (parseLong == -1) {
                    }
                }
                if ("gzip".equalsIgnoreCase(v52.m9610(m94492, HttpConnection.CONTENT_ENCODING))) {
                    try {
                        gq gqVar = new gq(y52Var2, new b22(lt2.m6904(new GZIPInputStream(y52Var2.mo5454().inputStream()))));
                        u52 m96112 = m94492.m9611();
                        m96112.f14453.m5167(HttpConnection.CONTENT_ENCODING);
                        m96112.f14453.m5167("Content-Length");
                        m96112.f14457 = gqVar;
                        m94492 = m96112.m9449();
                    } catch (IOException e11) {
                        y52Var2.close();
                        throw e11;
                    }
                }
            }
        }
        return m94492;
    }
}
