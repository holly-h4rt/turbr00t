package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class em2 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final Logger f5135;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final em2 f5136;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public long f5137;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f5138;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f5139;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final ArrayList f5140;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final zh1 f5141;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f5142;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ArrayList f5143;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Logger f5144;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ed1 f5145;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f5146;

    static {
        Logger logger = Logger.getLogger(em2.class.getName());
        logger.getClass();
        f5135 = logger;
        f5136 = new em2(new ed1(new ue3(vs1.m9757(new StringBuilder(), ve3.f15212, " TaskRunner"), true)));
    }

    public em2(ed1 ed1Var) {
        Logger logger = f5135;
        logger.getClass();
        this.f5145 = ed1Var;
        this.f5144 = logger;
        this.f5146 = 10000;
        this.f5143 = new ArrayList();
        this.f5140 = new ArrayList();
        this.f5141 = new zh1(this, 21);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final void m5175(em2 em2Var, am2 am2Var, long j, boolean z) {
        String str = ve3.f15212;
        dm2 dm2Var = am2Var.f2790;
        dm2Var.getClass();
        if (dm2Var.f4533 != am2Var) {
            jk.m6318("Check failed.");
            return;
        }
        boolean z2 = dm2Var.f4532;
        dm2Var.f4532 = false;
        dm2Var.f4533 = null;
        em2Var.f5143.remove(dm2Var);
        if (j != -1 && !z2 && !dm2Var.f4536) {
            dm2Var.m4863(am2Var, j, true);
        }
        if (dm2Var.f4531.isEmpty()) {
            return;
        }
        em2Var.f5140.add(dm2Var);
        if (z) {
            return;
        }
        em2Var.m5176();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m5176() {
        String str = ve3.f15212;
        int i2 = this.f5138;
        if (i2 <= this.f5142) {
            this.f5138 = i2 + 1;
            zh1 zh1Var = this.f5141;
            zh1Var.getClass();
            ((ThreadPoolExecutor) this.f5145.f4996).execute(zh1Var);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final dm2 m5177() {
        int i2;
        synchronized (this) {
            i2 = this.f5146;
            this.f5146 = i2 + 1;
        }
        return new dm2(this, f30.m5276(i2, "Q"));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final am2 m5178() {
        boolean z;
        String str = ve3.f15212;
        while (true) {
            ArrayList arrayList = this.f5140;
            if (arrayList.isEmpty()) {
                return null;
            }
            long nanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long j = Long.MAX_VALUE;
            am2 am2Var = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                am2 am2Var2 = (am2) ((dm2) it.next()).f4531.get(0);
                long max = Math.max(0L, am2Var2.f2787 - nanoTime);
                if (max > 0) {
                    j = Math.min(max, j);
                } else {
                    if (am2Var != null) {
                        z = true;
                        break;
                    }
                    am2Var = am2Var2;
                }
            }
            ArrayList arrayList2 = this.f5143;
            if (am2Var != null) {
                String str2 = ve3.f15212;
                am2Var.f2787 = -1L;
                dm2 dm2Var = am2Var.f2790;
                dm2Var.getClass();
                dm2Var.f4531.remove(am2Var);
                arrayList.remove(dm2Var);
                dm2Var.f4533 = am2Var;
                arrayList2.add(dm2Var);
                if (z || (!this.f5139 && !arrayList.isEmpty())) {
                    m5176();
                }
                return am2Var;
            }
            if (this.f5139) {
                if (j >= this.f5137 - nanoTime) {
                    return null;
                }
                notify();
                return null;
            }
            this.f5139 = true;
            this.f5137 = nanoTime + j;
            try {
                try {
                    String str3 = ve3.f15212;
                    if (j > 0) {
                        long j2 = j / 1000000;
                        long j3 = j - (1000000 * j2);
                        if (j2 > 0 || j > 0) {
                            wait(j2, (int) j3);
                        }
                    }
                } catch (InterruptedException unused) {
                    String str4 = ve3.f15212;
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((dm2) arrayList2.get(size)).m4866();
                    }
                    for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
                        dm2 dm2Var2 = (dm2) arrayList.get(size2);
                        dm2Var2.m4866();
                        if (dm2Var2.f4531.isEmpty()) {
                            arrayList.remove(size2);
                        }
                    }
                }
            } finally {
                this.f5139 = false;
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5179(dm2 dm2Var) {
        dm2Var.getClass();
        String str = ve3.f15212;
        if (dm2Var.f4533 == null) {
            boolean isEmpty = dm2Var.f4531.isEmpty();
            ArrayList arrayList = this.f5140;
            if (isEmpty) {
                arrayList.remove(dm2Var);
            } else {
                byte[] bArr = te3.f14049;
                arrayList.getClass();
                if (!arrayList.contains(dm2Var)) {
                    arrayList.add(dm2Var);
                }
            }
        }
        if (this.f5139) {
            notify();
        } else {
            m5176();
        }
    }
}
