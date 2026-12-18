package i;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ki0 implements nh0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final LinkedBlockingDeque f8436;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final s22 f8437;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final em2 f8438;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final CopyOnWriteArrayList f8439;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public long f8440;

    public ki0(s22 s22Var, em2 em2Var) {
        em2Var.getClass();
        this.f8437 = s22Var;
        this.f8438 = em2Var;
        this.f8440 = Long.MIN_VALUE;
        this.f8439 = new CopyOnWriteArrayList();
        this.f8436 = new LinkedBlockingDeque();
    }

    @Override // i.nh0
    public final g22 find() {
        g72 m6554;
        long j;
        g72 g72Var;
        IOException iOException = null;
        while (true) {
            try {
                if (this.f8439.isEmpty() && !this.f8437.m9095(null)) {
                    m6553();
                    iOException.getClass();
                    throw iOException;
                }
                if (this.f8437.f13287.O) {
                    throw new IOException("Canceled");
                }
                ed1 ed1Var = this.f8438.f5145;
                long nanoTime = System.nanoTime();
                long j2 = this.f8440 - nanoTime;
                if (this.f8439.isEmpty() || j2 <= 0) {
                    m6554 = m6554();
                    j = 250000000;
                    this.f8440 = nanoTime + 250000000;
                } else {
                    j = j2;
                    m6554 = null;
                }
                if (m6554 == null) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f8439;
                    if (copyOnWriteArrayList.isEmpty() || (g72Var = (g72) this.f8436.poll(j, timeUnit)) == null) {
                        m6554 = null;
                    } else {
                        copyOnWriteArrayList.remove(g72Var.f5987);
                        m6554 = g72Var;
                    }
                    if (m6554 == null) {
                        continue;
                    }
                }
                if (m6554.f5986 == null && m6554.f5988 == null) {
                    m6553();
                    if (!m6554.f5987.mo5734()) {
                        m6554 = m6554.f5987.mo5731();
                    }
                    if (m6554.f5986 == null && m6554.f5988 == null) {
                        return m6554.f5987.mo5732();
                    }
                }
                Throwable th = m6554.f5988;
                if (th != null) {
                    if (!(th instanceof IOException)) {
                        throw th;
                    }
                    if (iOException == null) {
                        iOException = (IOException) th;
                    } else {
                        uv2.m9561(iOException, th);
                    }
                }
                h72 h72Var = m6554.f5986;
                if (h72Var != null) {
                    this.f8437.f13289.addFirst(h72Var);
                }
            } finally {
                m6553();
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m6553() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f8439;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            h72 h72Var = (h72) it.next();
            h72Var.cancel();
            h72 mo5733 = h72Var.mo5733();
            if (mo5733 != null) {
                this.f8437.f13289.addLast(mo5733);
            }
        }
        copyOnWriteArrayList.clear();
    }

    @Override // i.nh0
    /* renamed from: ۦۖ۫ */
    public final s22 mo5113() {
        return this.f8437;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final g72 m6554() {
        h72 hi0Var;
        s22 s22Var = this.f8437;
        if (!s22Var.m9095(null)) {
            return null;
        }
        try {
            hi0Var = s22Var.m9094();
        } catch (Throwable th) {
            hi0Var = new hi0(th);
        }
        if (hi0Var.mo5734()) {
            return new g72(hi0Var, null, null, 6);
        }
        if (hi0Var instanceof hi0) {
            return ((hi0) hi0Var).f6660;
        }
        this.f8439.add(hi0Var);
        this.f8438.m5177().m4864(new ji0(ve3.f15212 + " connect " + s22Var.f13294.f16060.m9398(), hi0Var, this), 0L);
        return null;
    }
}
