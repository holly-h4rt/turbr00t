package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dm2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ArrayList f4531 = new ArrayList();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f4532;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public am2 f4533;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f4534;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final em2 f4535;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f4536;

    public dm2(em2 em2Var, String str) {
        this.f4535 = em2Var;
        this.f4534 = str;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m4862(dm2 dm2Var, String str, lq0 lq0Var) {
        dm2Var.getClass();
        str.getClass();
        lq0Var.getClass();
        dm2Var.m4864(new l70(str, lq0Var), 0L);
    }

    public final String toString() {
        return this.f4534;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m4863(am2 am2Var, long j, boolean z) {
        Logger logger = this.f4535.f5144;
        am2Var.getClass();
        dm2 dm2Var = am2Var.f2790;
        if (dm2Var != this) {
            if (dm2Var != null) {
                jk.m6318("task is in multiple queues");
                return false;
            }
            am2Var.f2790 = this;
        }
        long nanoTime = System.nanoTime();
        long j2 = nanoTime + j;
        ArrayList arrayList = this.f4531;
        int indexOf = arrayList.indexOf(am2Var);
        if (indexOf != -1) {
            if (am2Var.f2787 <= j2) {
                Level level = Level.FINE;
                return false;
            }
            arrayList.remove(indexOf);
        }
        am2Var.f2787 = j2;
        Level level2 = Level.FINE;
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((am2) it.next()).f2787 - nanoTime > j) {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            i2 = arrayList.size();
        }
        arrayList.add(i2, am2Var);
        return i2 == 0;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m4864(am2 am2Var, long j) {
        am2Var.getClass();
        synchronized (this.f4535) {
            if (this.f4536) {
                boolean z = am2Var.f2788;
                Logger logger = this.f4535.f5144;
                if (!z) {
                    Level level = Level.FINE;
                    throw new RejectedExecutionException();
                }
                Level level2 = Level.FINE;
            } else if (m4863(am2Var, j, false)) {
                this.f4535.m5179(this);
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m4865() {
        em2 em2Var = this.f4535;
        String str = ve3.f15212;
        synchronized (em2Var) {
            this.f4536 = true;
            if (m4866()) {
                this.f4535.m5179(this);
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m4866() {
        am2 am2Var = this.f4533;
        if (am2Var != null && am2Var.f2788) {
            this.f4532 = true;
        }
        ArrayList arrayList = this.f4531;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((am2) arrayList.get(size)).f2788) {
                Logger logger = this.f4535.f5144;
                Level level = Level.FINE;
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m4867() {
        em2 em2Var = this.f4535;
        String str = ve3.f15212;
        synchronized (em2Var) {
            if (m4866()) {
                this.f4535.m5179(this);
            }
        }
    }
}
