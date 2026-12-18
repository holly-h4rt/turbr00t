package i;

import android.content.Context;
import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kh0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Object f8429;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Object f8430;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f8431;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f8432;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object f8433;

    public kh0(Context context, String str, gb gbVar, boolean z, boolean z2) {
        context.getClass();
        gbVar.getClass();
        this.f8433 = context;
        this.f8430 = str;
        this.f8429 = gbVar;
        this.f8432 = z;
        this.f8431 = z2;
    }

    public kh0(f22 f22Var, nh0 nh0Var, mh0 mh0Var) {
        nh0Var.getClass();
        this.f8433 = f22Var;
        this.f8430 = nh0Var;
        this.f8429 = mh0Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static IOException m6537(kh0 kh0Var, boolean z, IOException iOException, int i2) {
        boolean z2 = (i2 & 4) == 0;
        boolean z3 = (i2 & 8) == 0;
        if (iOException != null) {
            kh0Var.m6538(iOException);
        }
        return ((f22) kh0Var.f8433).m5264(kh0Var, z3 && !z, z2 && !z, z2 && z, z3 && z, iOException);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m6538(IOException iOException) {
        this.f8431 = true;
        ((mh0) this.f8429).mo6167().mo5468((f22) this.f8433, iOException);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [i.yy, java.lang.Object] */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public yy m6539() {
        f22 f22Var = (f22) this.f8433;
        if (f22Var.f5347) {
            jk.m6318("Check failed.");
            return null;
        }
        f22Var.f5347 = true;
        f22Var.f5336.m7645();
        synchronized (f22Var) {
            if (f22Var.f5343 == null) {
                throw new IllegalStateException("Check failed.");
            }
            if (f22Var.f5344 || f22Var.f5345) {
                throw new IllegalStateException("Check failed.");
            }
            if (f22Var.f5339) {
                throw new IllegalStateException("Check failed.");
            }
            if (!f22Var.f5340) {
                throw new IllegalStateException("Check failed.");
            }
            f22Var.f5340 = false;
            f22Var.f5344 = true;
            f22Var.f5345 = true;
        }
        lh0 mo6167 = ((mh0) this.f8429).mo6167();
        mo6167.getClass();
        g22 g22Var = (g22) mo6167;
        g22Var.f5891.setSoTimeout(0);
        g22Var.mo5467();
        ?? obj = new Object();
        mh0 mh0Var = (mh0) this.f8429;
        obj.f17017 = new ih0(this, mh0Var.mo6169().mo8085(), -1L, true);
        obj.f17018 = new jh0(this, mh0Var.mo6169().getSource(), -1L, true);
        return obj;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public u52 m6540(boolean z) {
        try {
            u52 mo6164 = ((mh0) this.f8429).mo6164(z);
            if (mo6164 != null) {
                mo6164.f14448 = this;
            }
            return mo6164;
        } catch (IOException e) {
            m6538(e);
            throw e;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ih0 m6541(ma maVar, boolean z) {
        this.f8432 = z;
        h52 h52Var = (h52) maVar.f9496;
        h52Var.getClass();
        long contentLength = h52Var.contentLength();
        return new ih0(this, ((mh0) this.f8429).mo6163(maVar, contentLength), contentLength, false);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public g22 m6542() {
        lh0 mo6167 = ((mh0) this.f8429).mo6167();
        g22 g22Var = mo6167 instanceof g22 ? (g22) mo6167 : null;
        if (g22Var != null) {
            return g22Var;
        }
        jk.m6318("no connection for CONNECT tunnels");
        return null;
    }
}
