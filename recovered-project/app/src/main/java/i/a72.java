package i;

import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class a72 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public e31 f2585;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final yy f2586;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public x62 f2587;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final LinkedHashMap f2588;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f2589;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f2590;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ThreadLocal f2591;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Executor f2592;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public zw f2593;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public z7 f2594;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.yy, java.lang.Object] */
    public a72() {
        new cs1(0, this, a72.class, "onClosed", "onClosed()V", 0, 2);
        ?? obj = new Object();
        obj.f17017 = new AtomicInteger(0);
        obj.f17018 = new AtomicBoolean(false);
        this.f2586 = obj;
        this.f2591 = new ThreadLocal();
        this.f2588 = new LinkedHashMap();
        this.f2589 = true;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Object m3358(boolean z, oq0 oq0Var, cx cxVar) {
        x62 x62Var = this.f2587;
        if (x62Var != null) {
            return x62Var.f16110.mo6771(z, oq0Var, cxVar);
        }
        y21.m10008("connectionManager");
        throw null;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean m3359() {
        x62 x62Var = this.f2587;
        if (x62Var == null) {
            y21.m10008("connectionManager");
            throw null;
        }
        bq0 bq0Var = x62Var.f16112;
        if (bq0Var != null) {
            return bq0Var.f3378.isOpen();
        }
        return false;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object m3360(Callable callable) {
        m3368();
        try {
            Object call = callable.call();
            m3363();
            return call;
        } finally {
            m3362();
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean m3361() {
        return m3359() && m3367().mo5686().m3820();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m3362() {
        m3367().mo5686().m3815();
        if (m3361()) {
            return;
        }
        e31 m3365 = m3365();
        m3365.f4827.m3853(m3365.f4823, m3365.f4824);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m3363() {
        m3367().mo5686().m3819();
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m3364(Runnable runnable) {
        m3368();
        try {
            runnable.run();
            m3363();
        } finally {
            m3362();
        }
    }

    /* renamed from: ۦۖ۠ */
    public we0 mo2608() {
        throw new dq1(0);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final e31 m3365() {
        e31 e31Var = this.f2585;
        if (e31Var != null) {
            return e31Var;
        }
        y21.m10008("internalTracker");
        throw null;
    }

    /* renamed from: ۦۖۢ */
    public abstract e31 mo2609();

    /* renamed from: ۦۖۤ */
    public LinkedHashMap mo2610() {
        int m6547 = kh1.m6547(nr.m7566(ag0.f2710, 10));
        if (m6547 < 16) {
            m6547 = 16;
        }
        return new LinkedHashMap(m6547);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final boolean m3366() {
        x62 x62Var = this.f2587;
        if (x62Var != null) {
            return x62Var.m9894() != null;
        }
        y21.m10008("connectionManager");
        throw null;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final nk2 m3367() {
        x62 x62Var = this.f2587;
        if (x62Var == null) {
            y21.m10008("connectionManager");
            throw null;
        }
        nk2 m9894 = x62Var.m9894();
        if (m9894 != null) {
            return m9894;
        }
        jk.m6318("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    /* renamed from: ۦۖۧ */
    public Set mo2611() {
        ag0 ag0Var = ag0.f2710;
        ArrayList arrayList = new ArrayList(nr.m7566(ag0Var, 10));
        Iterator<E> it = ag0Var.iterator();
        while (it.hasNext()) {
            arrayList.add(gi.m5601((Class) it.next()));
        }
        return lr.m6850(arrayList);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3368() {
        m3369();
        m3369();
        bq0 mo5686 = m3367().mo5686();
        if (!mo5686.m3820()) {
            lt2.m6910(new rv(m3365(), null, 2));
        }
        if (mo5686.f3378.isWriteAheadLoggingEnabled()) {
            mo5686.m3816();
        } else {
            mo5686.m3817();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3369() {
        if (this.f2590 || Looper.getMainLooper().getThread() != Thread.currentThread()) {
            return;
        }
        jk.m6318("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
    }

    /* renamed from: ۦۖ۬ */
    public List mo2612(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kh1.m6547(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(gi.m5602((KClass) entry.getKey()), entry.getValue());
        }
        return xf0.f16260;
    }
}
