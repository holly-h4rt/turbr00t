package i;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f22 implements wm, Cloneable {
    public volatile boolean O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final AtomicBoolean f5331;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Object f5332;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public nh0 f5333;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final rr1 f5334;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ma f5335;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final e22 f5336;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final h22 f5337;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f5338;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f5339;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f5340;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public kh0 f5341;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f5342;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public volatile kh0 f5343;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public boolean f5344;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f5345;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public g22 f5346;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f5347;

    public f22(rr1 rr1Var, ma maVar) {
        rr1Var.getClass();
        this.f5334 = rr1Var;
        this.f5335 = maVar;
        this.f5337 = (h22) rr1Var.f13030.f9939;
        rr1Var.f13022.getClass();
        e22 e22Var = new e22(this);
        e22Var.mo4017(rr1Var.f13034);
        this.f5336 = e22Var;
        this.f5331 = new AtomicBoolean();
        this.f5342 = true;
        this.f5338 = new CopyOnWriteArrayList();
        new AtomicReference((y21) maVar.f9491);
    }

    public final Object clone() {
        return new f22(this.f5334, this.f5335);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m5260(boolean z) {
        kh0 kh0Var;
        synchronized (this) {
            if (!this.f5342) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (kh0Var = this.f5343) != null) {
            ((mh0) kh0Var.f8429).cancel();
            ((f22) kh0Var.f8433).m5264(kh0Var, true, true, true, true, null);
        }
        this.f5341 = null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final v52 m5261() {
        ArrayList arrayList = new ArrayList();
        lr.m6826(this.f5334.f13027, arrayList);
        arrayList.add(new ki(this.f5334));
        arrayList.add(new ki(this.f5334.f13024));
        arrayList.add(new ki(this.f5334.f13016));
        arrayList.add(zm.f17415);
        lr.m6826(this.f5334.f13029, arrayList);
        arrayList.add(zm.f17416);
        ma maVar = this.f5335;
        rr1 rr1Var = this.f5334;
        i22 i22Var = new i22(this, arrayList, 0, null, maVar, rr1Var.f13038, rr1Var.f13039, rr1Var.f13036);
        boolean z = false;
        try {
            try {
                v52 m5980 = i22Var.m5980(maVar);
                if (this.O) {
                    te3.m9321(m5980);
                    throw new IOException("Canceled");
                }
                m5265(null);
                return m5980;
            } catch (IOException e) {
                z = true;
                IOException m5265 = m5265(e);
                m5265.getClass();
                throw m5265;
            }
        } catch (Throwable th) {
            if (!z) {
                m5265(null);
            }
            throw th;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final v52 m5262() {
        if (!this.f5331.compareAndSet(false, true)) {
            jk.m6318("Already Executed");
            return null;
        }
        this.f5336.m7646();
        Logger logger = lv1.f9168;
        this.f5332 = lv1.f9169.mo6918();
        try {
            p7 p7Var = this.f5334.f13028;
            synchronized (p7Var) {
                ((ArrayDeque) p7Var.f11545).add(this);
            }
            return m5261();
        } finally {
            p7 p7Var2 = this.f5334.f13028;
            p7Var2.getClass();
            p7.m8077(p7Var2, null, this, null, 5);
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final Socket m5263() {
        g22 g22Var = this.f5346;
        g22Var.getClass();
        String str = ve3.f15212;
        ArrayList arrayList = g22Var.f5889;
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (y21.m9980(((Reference) it.next()).get(), this)) {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            jk.m6318("Check failed.");
            return null;
        }
        arrayList.remove(i2);
        this.f5346 = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        g22Var.f5884 = System.nanoTime();
        h22 h22Var = this.f5337;
        ConcurrentLinkedQueue concurrentLinkedQueue = h22Var.f6421;
        dm2 dm2Var = h22Var.f6425;
        String str2 = ve3.f15212;
        if (!g22Var.f5895 && h22Var.f6424 != 0) {
            dm2Var.m4864(h22Var.f6422, 0L);
            return null;
        }
        g22Var.f5895 = true;
        concurrentLinkedQueue.remove(g22Var);
        if (concurrentLinkedQueue.isEmpty()) {
            dm2Var.m4867();
        }
        return g22Var.f5891;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0012, code lost:
    
        if (r3.f5339 == false) goto L9;
     */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IOException m5264(kh0 kh0Var, boolean z, boolean z2, boolean z3, boolean z4, IOException iOException) {
        boolean z5;
        boolean z6;
        kh0Var.getClass();
        if (!kh0Var.equals(this.f5343)) {
            return iOException;
        }
        synchronized (this) {
            z5 = false;
            if (z) {
            }
            if ((!z2 || !this.f5340) && ((!z4 || !this.f5344) && (!z3 || !this.f5345))) {
                z6 = false;
            }
            if (z) {
                this.f5339 = false;
            }
            if (z2) {
                this.f5340 = false;
            }
            if (z4) {
                this.f5344 = false;
            }
            if (z3) {
                this.f5345 = false;
            }
            boolean z7 = (this.f5339 || this.f5340 || this.f5344 || this.f5345) ? false : true;
            if (z7) {
                if (!this.f5342) {
                    z5 = true;
                }
            }
            boolean z8 = z5;
            z5 = z7;
            z6 = z8;
        }
        if (z5) {
            this.f5343 = null;
            g22 g22Var = this.f5346;
            if (g22Var != null) {
                synchronized (g22Var) {
                    g22Var.f5885++;
                }
            }
        }
        return z6 ? m5266(iOException) : iOException;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final IOException m5265(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.f5342) {
                this.f5342 = false;
                if (!this.f5339 && !this.f5340 && !this.f5344) {
                    if (!this.f5345) {
                        z = true;
                    }
                }
            }
        }
        return z ? m5266(iOException) : iOException;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final IOException m5266(IOException iOException) {
        IOException iOException2;
        Socket m5263;
        String str = ve3.f15212;
        g22 g22Var = this.f5346;
        if (g22Var != null) {
            synchronized (g22Var) {
                m5263 = m5263();
            }
            if (this.f5346 == null) {
                if (m5263 != null) {
                    ve3.m9672(m5263);
                }
            } else if (m5263 != null) {
                jk.m6318("Check failed.");
                return null;
            }
        }
        if (this.f5347 || !this.f5336.m7645()) {
            iOException2 = iOException;
        } else {
            iOException2 = new InterruptedIOException("timeout");
            if (iOException != null) {
                iOException2.initCause(iOException);
            }
        }
        if (iOException == null) {
            return iOException2;
        }
        iOException2.getClass();
        return iOException2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5267(g22 g22Var) {
        g22Var.getClass();
        String str = ve3.f15212;
        if (this.f5346 != null) {
            jk.m6318("Check failed.");
        } else {
            this.f5346 = g22Var;
            g22Var.f5889.add(new d22(this, this.f5332));
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5268() {
        if (this.O) {
            return;
        }
        this.O = true;
        kh0 kh0Var = this.f5343;
        if (kh0Var != null) {
            ((mh0) kh0Var.f8429).cancel();
        }
        Iterator it = this.f5338.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((h72) it.next()).cancel();
        }
    }
}
