package i;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xv0 implements mh0 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final it0 f16411;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final fq f16412;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f16413;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final lh0 f16414;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final rr1 f16415;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final t80 f16416;

    static {
        String str;
        it0 it0Var = it0.f7416;
        String[] strArr = (String[]) Arrays.copyOf(new String[]{"OkHttp-Response-Body", "Truncated"}, 2);
        int length = strArr.length;
        if (length % 2 == 0) {
            String[] strArr2 = (String[]) Arrays.copyOf(strArr, length);
            int length2 = strArr2.length;
            int i2 = 0;
            for (int i3 = 0; i3 < length2; i3++) {
                if (strArr2[i3] != null) {
                    strArr2[i3] = cj2.m3992(strArr[i3]).toString();
                } else {
                    str = "Headers cannot be null";
                }
            }
            int m8507 = qe3.m8507(0, length2 - 1, 2);
            if (m8507 >= 0) {
                while (true) {
                    String str2 = strArr2[i2];
                    String str3 = strArr2[i2 + 1];
                    gi.m5595(str2);
                    gi.m5592(str3, str2);
                    if (i2 == m8507) {
                        break;
                    } else {
                        i2 += 2;
                    }
                }
            }
            f16411 = new it0(strArr2);
            return;
        }
        str = "Expected alternating header names and values";
        jk.m6316(str);
    }

    public xv0(rr1 rr1Var, lh0 lh0Var, t80 t80Var) {
        t80Var.getClass();
        this.f16415 = rr1Var;
        this.f16414 = lh0Var;
        this.f16416 = t80Var;
        this.f16412 = new fq((b22) t80Var.f13865);
    }

    @Override // i.mh0
    public final void cancel() {
        this.f16414.cancel();
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final uv0 m9946(tw0 tw0Var, long j) {
        int i2 = this.f16413;
        if (i2 == 4) {
            this.f16413 = 5;
            return new uv0(this, tw0Var, j);
        }
        ao1.m3524(i2, "state: ");
        return null;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m9947(it0 it0Var, String str) {
        it0Var.getClass();
        int i2 = this.f16413;
        if (i2 != 0) {
            ao1.m3524(i2, "state: ");
            return;
        }
        t80 t80Var = this.f16416;
        a22 a22Var = (a22) t80Var.f13864;
        a22Var.mo3319(str);
        a22Var.mo3319("\r\n");
        int size = it0Var.size();
        int i3 = 0;
        while (true) {
            a22 a22Var2 = (a22) t80Var.f13864;
            if (i3 >= size) {
                a22Var2.mo3319("\r\n");
                this.f16413 = 1;
                return;
            } else {
                a22Var2.mo3319(it0Var.m6155(i3));
                a22Var2.mo3319(": ");
                a22Var2.mo3319(it0Var.m6152(i3));
                a22Var2.mo3319("\r\n");
                i3++;
            }
        }
    }

    @Override // i.mh0
    /* renamed from: ۦۖ۠ */
    public final nf2 mo6163(ma maVar, long j) {
        int i2;
        h52 h52Var = (h52) maVar.f9496;
        if (h52Var != null && h52Var.isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(((it0) maVar.f9497).m6156("Transfer-Encoding"))) {
            i2 = this.f16413;
            if (i2 == 1) {
                this.f16413 = 2;
                return new sv0(this);
            }
        } else {
            if (j == -1) {
                jk.m6318("Cannot stream a request body without chunked encoding or a known content length!");
                return null;
            }
            i2 = this.f16413;
            if (i2 == 1) {
                this.f16413 = 2;
                return new vv0(this);
            }
        }
        ao1.m3524(i2, "state: ");
        return null;
    }

    @Override // i.mh0
    /* renamed from: ۦۖۡ */
    public final u52 mo6164(boolean z) {
        fq fqVar = this.f16412;
        int i2 = this.f16413;
        if (i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3) {
            ao1.m3524(i2, "state: ");
            return null;
        }
        try {
            String mo3609 = ((kl) fqVar.f5709).mo3609(fqVar.f5708);
            fqVar.f5708 -= mo3609.length();
            ct m8579 = qk0.m8579(mo3609);
            int i3 = m8579.f3841;
            u52 u52Var = new u52();
            u52Var.f14459 = (qz1) m8579.f3843;
            u52Var.f14461 = i3;
            u52Var.f14454 = (String) m8579.f3842;
            em emVar = new em(1, (byte) 0);
            while (true) {
                String mo36092 = ((kl) fqVar.f5709).mo3609(fqVar.f5708);
                fqVar.f5708 -= mo36092.length();
                if (mo36092.length() == 0) {
                    break;
                }
                emVar.m5164(mo36092);
            }
            u52Var.f14453 = emVar.m5163().m6157();
            if (z && i3 == 100) {
                return null;
            }
            if (i3 == 100 || (102 <= i3 && i3 < 200)) {
                this.f16413 = 3;
            } else {
                this.f16413 = 4;
            }
            return u52Var;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.f16414.mo5472().f5426.f16060.m9398()), e);
        }
    }

    @Override // i.mh0
    /* renamed from: ۦۖۢ */
    public final long mo6165(v52 v52Var) {
        if (!rw0.m8927(v52Var)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(v52.m9610(v52Var, "Transfer-Encoding"))) {
            return -1L;
        }
        return ve3.m9663(v52Var);
    }

    @Override // i.mh0
    /* renamed from: ۦۖۤ */
    public final void mo6166(ma maVar) {
        Proxy.Type type = this.f16414.mo5472().f5425.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((String) maVar.f9493);
        sb.append(' ');
        tw0 tw0Var = (tw0) maVar.f9495;
        if (tw0Var.m9393() || type != Proxy.Type.HTTP) {
            String m9399 = tw0Var.m9399();
            String m9394 = tw0Var.m9394();
            if (m9394 != null) {
                m9399 = m9399 + '?' + m9394;
            }
            sb.append(m9399);
        } else {
            sb.append(tw0Var);
        }
        sb.append(" HTTP/1.1");
        m9947((it0) maVar.f9497, sb.toString());
    }

    @Override // i.mh0
    /* renamed from: ۦۖۥ */
    public final lh0 mo6167() {
        return this.f16414;
    }

    @Override // i.mh0
    /* renamed from: ۦۖۦ */
    public final void mo6168() {
        ((a22) this.f16416.f13864).flush();
    }

    @Override // i.mh0
    /* renamed from: ۦۖۧ */
    public final zf2 mo6169() {
        return this.f16416;
    }

    @Override // i.mh0
    /* renamed from: ۦۖۨ */
    public final boolean mo6170() {
        return this.f16413 == 6;
    }

    @Override // i.mh0
    /* renamed from: ۦۖ۫ */
    public final void mo6171() {
        ((a22) this.f16416.f13864).flush();
    }

    @Override // i.mh0
    /* renamed from: ۦۖ۬ */
    public final fg2 mo6172(v52 v52Var) {
        int i2;
        fg2 rv0Var;
        ma maVar = v52Var.f15010;
        if (!rw0.m8927(v52Var)) {
            return m9946((tw0) maVar.f9495, 0L);
        }
        if ("chunked".equalsIgnoreCase(v52.m9610(v52Var, "Transfer-Encoding"))) {
            tw0 tw0Var = (tw0) maVar.f9495;
            i2 = this.f16413;
            if (i2 == 4) {
                this.f16413 = 5;
                rv0Var = new tv0(this, tw0Var);
                return rv0Var;
            }
            ao1.m3524(i2, "state: ");
            return null;
        }
        long m9663 = ve3.m9663(v52Var);
        if (m9663 != -1) {
            return m9946((tw0) maVar.f9495, m9663);
        }
        tw0 tw0Var2 = (tw0) maVar.f9495;
        i2 = this.f16413;
        if (i2 == 4) {
            this.f16413 = 5;
            this.f16414.mo5467();
            tw0Var2.getClass();
            rv0Var = new rv0(this, tw0Var2);
            return rv0Var;
        }
        ao1.m3524(i2, "state: ");
        return null;
    }
}
