package i;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class iw0 implements mh0 {

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final List f7445 = ve3.m9667(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final List f7446 = ve3.m9667(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final qz1 f7447;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public volatile boolean f7448;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public volatile pw0 f7449;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final i22 f7450;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final g22 f7451;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final hw0 f7452;

    public iw0(rr1 rr1Var, g22 g22Var, i22 i22Var, hw0 hw0Var) {
        rr1Var.getClass();
        hw0Var.getClass();
        this.f7451 = g22Var;
        this.f7450 = i22Var;
        this.f7452 = hw0Var;
        List list = rr1Var.f13040;
        qz1 qz1Var = qz1.H2_PRIOR_KNOWLEDGE;
        this.f7447 = list.contains(qz1Var) ? qz1Var : qz1.HTTP_2;
    }

    @Override // i.mh0
    public final void cancel() {
        this.f7448 = true;
        pw0 pw0Var = this.f7449;
        if (pw0Var != null) {
            pw0Var.m8263(vg0.CANCEL);
        }
    }

    @Override // i.mh0
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final nf2 mo6163(ma maVar, long j) {
        pw0 pw0Var = this.f7449;
        pw0Var.getClass();
        return pw0Var.f11878;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if (r2.f9862 == false) goto L15;
     */
    @Override // i.mh0
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final u52 mo6164(boolean z) {
        it0 it0Var;
        pw0 pw0Var = this.f7449;
        if (pw0Var == null) {
            vk0.m9708("stream wasn't created");
            return null;
        }
        synchronized (pw0Var) {
            while (true) {
                boolean z2 = false;
                if (!pw0Var.f11867.isEmpty() || pw0Var.m8264() != null) {
                    break;
                }
                if (!z) {
                    pw0Var.f11870.getClass();
                    mw0 mw0Var = pw0Var.f11878;
                    if (!mw0Var.f9865) {
                    }
                }
                z2 = true;
                if (z2) {
                    pw0Var.f11875.m7646();
                }
                try {
                    try {
                        pw0Var.wait();
                        if (z2) {
                            pw0Var.f11875.m7773();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    if (z2) {
                        pw0Var.f11875.m7773();
                    }
                    throw th;
                }
            }
            if (pw0Var.f11867.isEmpty()) {
                IOException iOException = pw0Var.f11876;
                if (iOException != null) {
                    throw iOException;
                }
                vg0 m8264 = pw0Var.m8264();
                m8264.getClass();
                throw new ti2(m8264);
            }
            Object removeFirst = pw0Var.f11867.removeFirst();
            removeFirst.getClass();
            it0Var = (it0) removeFirst;
        }
        qz1 qz1Var = this.f7447;
        qz1Var.getClass();
        ArrayList arrayList = new ArrayList(20);
        int size = it0Var.size();
        ct ctVar = null;
        for (int i2 = 0; i2 < size; i2++) {
            String m6155 = it0Var.m6155(i2);
            String m6152 = it0Var.m6152(i2);
            if (m6155.equals(":status")) {
                ctVar = qk0.m8579("HTTP/1.1 ".concat(m6152));
            } else if (!f7446.contains(m6155)) {
                arrayList.add(m6155);
                arrayList.add(cj2.m3992(m6152).toString());
            }
        }
        if (ctVar == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        u52 u52Var = new u52();
        u52Var.f14459 = qz1Var;
        u52Var.f14461 = ctVar.f3841;
        u52Var.f14454 = (String) ctVar.f3842;
        u52Var.f14453 = new it0((String[]) arrayList.toArray(new String[0])).m6157();
        if (z && u52Var.f14461 == 100) {
            return null;
        }
        return u52Var;
    }

    @Override // i.mh0
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final long mo6165(v52 v52Var) {
        if (rw0.m8927(v52Var)) {
            return ve3.m9663(v52Var);
        }
        return 0L;
    }

    @Override // i.mh0
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void mo6166(ma maVar) {
        int i2;
        pw0 pw0Var;
        if (this.f7449 == null) {
            boolean z = true;
            boolean z2 = ((h52) maVar.f9496) != null;
            it0 it0Var = (it0) maVar.f9497;
            ArrayList arrayList = new ArrayList(it0Var.size() + 4);
            arrayList.add(new bt0(bt0.f3411, (String) maVar.f9493));
            xl xlVar = bt0.f3414;
            tw0 tw0Var = (tw0) maVar.f9495;
            tw0Var.getClass();
            String m9399 = tw0Var.m9399();
            String m9394 = tw0Var.m9394();
            if (m9394 != null) {
                m9399 = m9399 + '?' + m9394;
            }
            arrayList.add(new bt0(xlVar, m9399));
            String m6156 = it0Var.m6156("Host");
            if (m6156 != null) {
                arrayList.add(new bt0(bt0.f3413, m6156));
            }
            arrayList.add(new bt0(bt0.f3415, tw0Var.f14283));
            int size = it0Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                String m6155 = it0Var.m6155(i3);
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = m6155.toLowerCase(locale);
                lowerCase.getClass();
                if (!f7445.contains(lowerCase) || (lowerCase.equals("te") && it0Var.m6152(i3).equals("trailers"))) {
                    arrayList.add(new bt0(lowerCase, it0Var.m6152(i3)));
                }
            }
            hw0 hw0Var = this.f7452;
            hw0Var.getClass();
            boolean z3 = !z2;
            synchronized (hw0Var.f6885) {
                synchronized (hw0Var) {
                    if (hw0Var.f6871 > 1073741823) {
                        hw0Var.m5948(vg0.REFUSED_STREAM);
                    }
                    if (hw0Var.f6872) {
                        throw new IOException();
                    }
                    i2 = hw0Var.f6871;
                    hw0Var.f6871 = i2 + 2;
                    pw0Var = new pw0(i2, hw0Var, z3, false, null);
                    if (z2 && hw0Var.f6880 < hw0Var.f6881 && pw0Var.f11871 < pw0Var.f11866) {
                        z = false;
                    }
                    if (pw0Var.m8268()) {
                        hw0Var.f6875.put(Integer.valueOf(i2), pw0Var);
                    }
                }
                hw0Var.f6885.m8707(i2, arrayList, z3);
            }
            if (z) {
                hw0Var.f6885.flush();
            }
            this.f7449 = pw0Var;
            boolean z4 = this.f7448;
            pw0 pw0Var2 = this.f7449;
            pw0Var2.getClass();
            if (z4) {
                pw0Var2.m8263(vg0.CANCEL);
                vk0.m9708("Canceled");
            } else {
                pw0Var2.f11875.mo4017(this.f7450.f6981);
                pw0 pw0Var3 = this.f7449;
                pw0Var3.getClass();
                pw0Var3.f11873.mo4017(this.f7450.f6982);
            }
        }
    }

    @Override // i.mh0
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final lh0 mo6167() {
        return this.f7451;
    }

    @Override // i.mh0
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void mo6168() {
        this.f7452.flush();
    }

    @Override // i.mh0
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final zf2 mo6169() {
        pw0 pw0Var = this.f7449;
        pw0Var.getClass();
        return pw0Var;
    }

    @Override // i.mh0
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean mo6170() {
        boolean z;
        pw0 pw0Var = this.f7449;
        if (pw0Var == null) {
            return false;
        }
        synchronized (pw0Var) {
            nw0 nw0Var = pw0Var.f11877;
            if (nw0Var.f10400) {
                if (nw0Var.f10401.m10396()) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    @Override // i.mh0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo6171() {
        pw0 pw0Var = this.f7449;
        pw0Var.getClass();
        pw0Var.f11878.close();
    }

    @Override // i.mh0
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final fg2 mo6172(v52 v52Var) {
        pw0 pw0Var = this.f7449;
        pw0Var.getClass();
        return pw0Var.f11877;
    }
}
