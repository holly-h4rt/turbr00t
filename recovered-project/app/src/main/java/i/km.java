package i;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class km {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final String f8457;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final String f8458;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f8459;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String f8460;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final qz1 f8461;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final long f8462;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final long f8463;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final it0 f8464;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ws0 f8465;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final it0 f8466;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final tw0 f8467;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f8468;

    static {
        Logger logger = lv1.f9168;
        lv1.f9169.getClass();
        f8457 = "OkHttp-Sent-Millis";
        lv1.f9169.getClass();
        f8458 = "OkHttp-Received-Millis";
    }

    public km(fg2 fg2Var) {
        tw0 tw0Var;
        hn2 hn2Var;
        fg2Var.getClass();
        try {
            b22 b22Var = new b22(fg2Var);
            String mo3609 = b22Var.mo3609(Long.MAX_VALUE);
            try {
                sw0 sw0Var = new sw0();
                sw0Var.m9195(null, mo3609);
                tw0Var = sw0Var.m9194();
            } catch (IllegalArgumentException unused) {
                tw0Var = null;
            }
            if (tw0Var == null) {
                IOException iOException = new IOException("Cache corruption for ".concat(mo3609));
                Logger logger = lv1.f9168;
                lv1.f9169.mo3671(5, "cache corruption");
                throw iOException;
            }
            this.f8467 = tw0Var;
            this.f8468 = b22Var.mo3609(Long.MAX_VALUE);
            em emVar = new em(1, (byte) 0);
            int O = ji.O(b22Var);
            for (int i2 = 0; i2 < O; i2++) {
                emVar.m5164(b22Var.mo3609(Long.MAX_VALUE));
            }
            this.f8466 = emVar.m5163();
            ct m8579 = qk0.m8579(b22Var.mo3609(Long.MAX_VALUE));
            this.f8461 = (qz1) m8579.f3843;
            this.f8459 = m8579.f3841;
            this.f8460 = (String) m8579.f3842;
            em emVar2 = new em(1, (byte) 0);
            int O2 = ji.O(b22Var);
            for (int i3 = 0; i3 < O2; i3++) {
                emVar2.m5164(b22Var.mo3609(Long.MAX_VALUE));
            }
            String str = f8457;
            String m5166 = emVar2.m5166(str);
            String str2 = f8458;
            String m51662 = emVar2.m5166(str2);
            emVar2.m5167(str);
            emVar2.m5167(str2);
            this.f8462 = m5166 != null ? Long.parseLong(m5166) : 0L;
            this.f8463 = m51662 != null ? Long.parseLong(m51662) : 0L;
            this.f8464 = emVar2.m5163();
            if (this.f8467.m9393()) {
                String mo36092 = b22Var.mo3609(Long.MAX_VALUE);
                if (mo36092.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + mo36092 + '\"');
                }
                iq m5880 = iq.f7395.m5880(b22Var.mo3609(Long.MAX_VALUE));
                List m6560 = m6560(b22Var);
                List m65602 = m6560(b22Var);
                if (b22Var.m3607()) {
                    hn2Var = hn2.SSL_3_0;
                } else {
                    fc2 fc2Var = hn2.f6767;
                    String mo36093 = b22Var.mo3609(Long.MAX_VALUE);
                    fc2Var.getClass();
                    hn2Var = fc2.m5351(mo36093);
                }
                this.f8465 = new ws0(hn2Var, m5880, ve3.m9666(m65602), new ga(ve3.m9666(m6560), 5));
            } else {
                this.f8465 = null;
            }
            fg2Var.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                uv2.m9555(fg2Var, th);
                throw th2;
            }
        }
    }

    public km(v52 v52Var) {
        it0 m5163;
        ma maVar = v52Var.f15010;
        this.f8467 = (tw0) maVar.f9495;
        v52 v52Var2 = v52Var.f15021;
        v52Var2.getClass();
        it0 it0Var = (it0) v52Var2.f15010.f9497;
        it0 it0Var2 = v52Var.f15008;
        Set m6298 = ji.m6298(it0Var2);
        if (m6298.isEmpty()) {
            m5163 = it0.f7416;
        } else {
            em emVar = new em(1, (byte) 0);
            int size = it0Var.size();
            for (int i2 = 0; i2 < size; i2++) {
                String m6155 = it0Var.m6155(i2);
                if (m6298.contains(m6155)) {
                    emVar.m5168(m6155, it0Var.m6152(i2));
                }
            }
            m5163 = emVar.m5163();
        }
        this.f8466 = m5163;
        this.f8468 = (String) maVar.f9493;
        this.f8461 = v52Var.f15011;
        this.f8459 = v52Var.f15012;
        this.f8460 = v52Var.f15013;
        this.f8464 = it0Var2;
        this.f8465 = v52Var.f15007;
        this.f8462 = v52Var.f15015;
        this.f8463 = v52Var.f15018;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m6559(a22 a22Var, List list) {
        try {
            a22Var.mo3321(list.size());
            a22Var.writeByte(10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] encoded = ((Certificate) it.next()).getEncoded();
                xl xlVar = xl.f16322;
                encoded.getClass();
                a22Var.mo3319(p12.m8020(encoded).mo9138());
                a22Var.writeByte(10);
            }
        } catch (CertificateEncodingException e) {
            vk0.m9708(e.getMessage());
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [i.zk, i.kl, java.lang.Object] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static List m6560(b22 b22Var) {
        int O = ji.O(b22Var);
        if (O == -1) {
            return xf0.f16260;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(O);
            for (int i2 = 0; i2 < O; i2++) {
                String mo3609 = b22Var.mo3609(Long.MAX_VALUE);
                ?? obj = new Object();
                xl xlVar = xl.f16322;
                xl m8026 = p12.m8026(mo3609);
                if (m8026 == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                obj.m10410(m8026);
                arrayList.add(certificateFactory.generateCertificate(new yk(obj, 0)));
            }
            return arrayList;
        } catch (CertificateException e) {
            vk0.m9708(e.getMessage());
            return null;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m6561(qm qmVar) {
        tw0 tw0Var = this.f8467;
        ws0 ws0Var = this.f8465;
        it0 it0Var = this.f8464;
        it0 it0Var2 = this.f8466;
        a22 a22Var = new a22(qmVar.m8644(0));
        try {
            a22Var.mo3319(tw0Var.f14281);
            a22Var.writeByte(10);
            a22Var.mo3319(this.f8468);
            a22Var.writeByte(10);
            a22Var.mo3321(it0Var2.size());
            a22Var.writeByte(10);
            int size = it0Var2.size();
            for (int i2 = 0; i2 < size; i2++) {
                a22Var.mo3319(it0Var2.m6155(i2));
                a22Var.mo3319(": ");
                a22Var.mo3319(it0Var2.m6152(i2));
                a22Var.writeByte(10);
            }
            qz1 qz1Var = this.f8461;
            int i3 = this.f8459;
            String str = this.f8460;
            qz1Var.getClass();
            str.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append(qz1Var == qz1.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
            sb.append(' ');
            sb.append(i3);
            sb.append(' ');
            sb.append(str);
            a22Var.mo3319(sb.toString());
            a22Var.writeByte(10);
            a22Var.mo3321(it0Var.size() + 2);
            a22Var.writeByte(10);
            int size2 = it0Var.size();
            for (int i4 = 0; i4 < size2; i4++) {
                a22Var.mo3319(it0Var.m6155(i4));
                a22Var.mo3319(": ");
                a22Var.mo3319(it0Var.m6152(i4));
                a22Var.writeByte(10);
            }
            a22Var.mo3319(f8457);
            a22Var.mo3319(": ");
            a22Var.mo3321(this.f8462);
            a22Var.writeByte(10);
            a22Var.mo3319(f8458);
            a22Var.mo3319(": ");
            a22Var.mo3321(this.f8463);
            a22Var.writeByte(10);
            if (tw0Var.m9393()) {
                a22Var.writeByte(10);
                ws0Var.getClass();
                a22Var.mo3319(ws0Var.f15893.f7398);
                a22Var.writeByte(10);
                m6559(a22Var, ws0Var.m9836());
                m6559(a22Var, ws0Var.f15895);
                a22Var.mo3319(ws0Var.f15894.f6771);
                a22Var.writeByte(10);
            }
            a22Var.close();
        } finally {
        }
    }
}
