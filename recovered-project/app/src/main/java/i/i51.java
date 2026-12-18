package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class i51 implements a51 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7028 = AtomicReferenceFieldUpdater.newUpdater(i51.class, Object.class, "_state$volatile");

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7029;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ long f7030;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ long f7031;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = sa2.f13416;
        f7030 = unsafe.objectFieldOffset(i51.class.getDeclaredField("_state$volatile"));
        f7029 = AtomicReferenceFieldUpdater.newUpdater(i51.class, Object.class, "_parentHandle$volatile");
        f7031 = unsafe.objectFieldOffset(i51.class.getDeclaredField("_parentHandle$volatile"));
    }

    public i51(boolean z) {
        this._state$volatile = z ? b23.f2963 : b23.f2966;
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static String m5986(Object obj) {
        if (!(obj instanceof h51)) {
            return obj instanceof t11 ? !((t11) obj).isActive() ? "New" : "Active" : obj instanceof at ? "Cancelled" : "Completed";
        }
        h51 h51Var = (h51) obj;
        return h51Var.m5723() ? "Cancelling" : h51.f6473.get(h51Var) == 1 ? "Completing" : "Active";
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static eq m5987(kb1 kb1Var) {
        while (kb1Var.mo6501()) {
            kb1Var = kb1Var.m6504();
        }
        while (true) {
            kb1Var = kb1Var.m6503();
            if (!kb1Var.mo6501()) {
                if (kb1Var instanceof eq) {
                    return (eq) kb1Var;
                }
                if (kb1Var instanceof yp1) {
                    return null;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [i.kb1, i.yp1] */
    public final yp1 O(t11 t11Var) {
        yp1 mo4758 = t11Var.mo4758();
        if (mo4758 != null) {
            return mo4758;
        }
        if (t11Var instanceof tf0) {
            return new kb1();
        }
        if (t11Var instanceof d51) {
            m6013((d51) t11Var);
        } else {
            l50.m6675(t11Var, "State should have list: ");
        }
        return null;
    }

    @Override // i.ix
    public final jx getKey() {
        return p12.f11460;
    }

    @Override // i.a51
    public boolean isActive() {
        Object m6000 = m6000();
        return (m6000 instanceof t11) && ((t11) m6000).isActive();
    }

    @Override // i.a51
    public final boolean isCancelled() {
        Object m6000 = m6000();
        return (m6000 instanceof at) || ((m6000 instanceof h51) && ((h51) m6000).m5723());
    }

    @Override // i.a51
    public final boolean start() {
        int m6015;
        do {
            m6015 = m6015(m6000());
            if (m6015 == 0) {
                return false;
            }
        } while (m6015 != 1);
        return true;
    }

    public final String toString() {
        return (mo5413() + '{' + m5986(m6000()) + '}') + '@' + e10.m5020(this);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String mo5988() {
        return "Job was cancelled";
    }

    @Override // i.kx
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final kx mo5989(kx kxVar) {
        return y21.m10019(this, kxVar);
    }

    /* renamed from: ۦۖۗ */
    public boolean mo5156(Throwable th) {
        return (th instanceof CancellationException) || (m5990(th) && mo3921());
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        r0 = i.b23.f2969;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0037, code lost:
    
        if (r0 == i.b23.f2962) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00cb, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0021, code lost:
    
        r0 = m6010(r0, new i.at(false, m6007(r8)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r0 != i.b23.f2960) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
    
        if (r0 != i.b23.f2969) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
    
        r0 = null;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003f, code lost:
    
        r4 = m6000();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
    
        if ((r4 instanceof i.h51) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
    
        if ((r4 instanceof i.t11) == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        if (r1 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0088, code lost:
    
        r1 = m6007(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0008, code lost:
    
        if (mo3920() != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
    
        r5 = (i.t11) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        if (r5.isActive() == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009e, code lost:
    
        r5 = m6010(r4, new i.at(false, r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a9, code lost:
    
        if (r5 == i.b23.f2969) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ad, code lost:
    
        if (r5 == i.b23.f2960) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00af, code lost:
    
        r0 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000a, code lost:
    
        r0 = m6000();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b2, code lost:
    
        i.l50.m6675(r4, "Cannot happen in ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (m6009(r5, r1) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009b, code lost:
    
        r8 = i.b23.f2969;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ba, code lost:
    
        r0 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if ((r0 instanceof i.t11) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b8, code lost:
    
        r8 = i.b23.f2961;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0047, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0051, code lost:
    
        if (((i.h51) r4).m5729() != i.b23.f2965) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0053, code lost:
    
        r8 = i.b23.f2961;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0055, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0057, code lost:
    
        r5 = ((i.h51) r4).m5723();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x005e, code lost:
    
        if (r1 != null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0060, code lost:
    
        r1 = m6007(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0064, code lost:
    
        ((i.h51) r4).m5728(r1);
        r8 = ((i.h51) r4).m5725();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0071, code lost:
    
        if (r5 != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0073, code lost:
    
        r0 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0074, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0075, code lost:
    
        if (r0 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0077, code lost:
    
        m6017(((i.h51) r4).f6476, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if ((r0 instanceof i.h51) == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00bd, code lost:
    
        if (r0 == i.b23.f2969) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00c1, code lost:
    
        if (r0 == i.b23.f2962) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00c5, code lost:
    
        if (r0 == i.b23.f2961) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c7, code lost:
    
        mo3438(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (i.h51.f6473.get((i.h51) r0) == 1) goto L69;
     */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m5990(Object obj) {
        Object obj2 = b23.f2969;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public void mo5991(CancellationException cancellationException) {
        m5990(cancellationException);
    }

    /* renamed from: ۦۖۚ */
    public void mo3437(Object obj) {
        mo3438(obj);
    }

    @Override // i.a51
    /* renamed from: ۦۖۛ */
    public final x70 mo3327(mq0 mq0Var) {
        return m6002(true, new g31(mq0Var));
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean m5992(Throwable th) {
        if (!mo3439()) {
            boolean z = th instanceof CancellationException;
            dq m5999 = m5999();
            if (m5999 == null || m5999 == aq1.f2815) {
                return z;
            }
            if (!m5999.mo3543(th) && !z) {
                return false;
            }
        }
        return true;
    }

    @Override // i.kx
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ix mo5993(jx jxVar) {
        return y21.m9992(this, jxVar);
    }

    @Override // i.kx
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final kx mo5994(jx jxVar) {
        return y21.m10017(this, jxVar);
    }

    @Override // i.a51
    /* renamed from: ۦۖۢ */
    public void mo3328(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new b51(mo5988(), null, this);
        }
        mo5991(cancellationException);
    }

    /* renamed from: ۦۖۥ */
    public void mo3438(Object obj) {
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final Object m5995(Object obj) {
        Object m6010;
        do {
            m6010 = m6010(m6000(), obj);
            if (m6010 == b23.f2969) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                at atVar = obj instanceof at ? (at) obj : null;
                throw new IllegalStateException(str, atVar != null ? atVar.f2842 : null);
            }
        } while (m6010 == b23.f2960);
        return m6010;
    }

    /* renamed from: ۦۗۗ */
    public boolean mo3439() {
        return this instanceof yh;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        return true;
     */
    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m5996(Object obj) {
        while (true) {
            Object m6010 = m6010(m6000(), obj);
            if (m6010 == b23.f2969) {
                return false;
            }
            if (m6010 == b23.f2962) {
                break;
            }
            if (m6010 != b23.f2960) {
                mo3438(m6010);
                break;
            }
        }
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public boolean mo5997(Throwable th) {
        return false;
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public void mo5998(bt btVar) {
        throw btVar;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final dq m5999() {
        f7029.getClass();
        return (dq) sa2.f13416.getObjectVolatile(this, f7031);
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final Object m6000() {
        f7028.getClass();
        return sa2.f13416.getObjectVolatile(this, f7030);
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final void m6001(a51 a51Var) {
        aq1 aq1Var = aq1.f2815;
        if (a51Var != null) {
            a51Var.start();
            dq mo3331 = a51Var.mo3331(this);
            m6012(mo3331);
            if (m6000() instanceof t11) {
                return;
            } else {
                mo3331.mo3544();
            }
        }
        m6012(aq1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return r5;
     */
    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final x70 m6002(boolean z, d51 d51Var) {
        i51 i51Var;
        d51 d51Var2;
        aq1 aq1Var;
        Throwable th;
        int i2;
        d51Var.f4231 = this;
        loop0: while (true) {
            Object m6000 = this.m6000();
            if (m6000 instanceof tf0) {
                tf0 tf0Var = (tf0) m6000;
                if (tf0Var.f14055) {
                    while (true) {
                        f7028.getClass();
                        Unsafe unsafe = sa2.f13416;
                        long j = f7030;
                        i51Var = this;
                        d51Var2 = d51Var;
                        if (unsafe.compareAndSwapObject(i51Var, j, m6000, d51Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(i51Var, j) == m6000) {
                            this = i51Var;
                            d51Var = d51Var2;
                        }
                    }
                } else {
                    i51Var = this;
                    d51Var2 = d51Var;
                    i51Var.m6018(tf0Var);
                }
                this = i51Var;
                d51Var = d51Var2;
            } else {
                i51Var = this;
                d51Var2 = d51Var;
                boolean z2 = m6000 instanceof t11;
                aq1Var = aq1.f2815;
                if (z2) {
                    t11 t11Var = (t11) m6000;
                    yp1 mo4758 = t11Var.mo4758();
                    if (mo4758 == null) {
                        i51Var.m6013((d51) m6000);
                    } else {
                        if (d51Var2.mo4050()) {
                            h51 h51Var = t11Var instanceof h51 ? (h51) t11Var : null;
                            th = h51Var != null ? h51Var.m5725() : null;
                            if (th == null) {
                                i2 = 5;
                            } else if (!z) {
                                return aq1Var;
                            }
                        } else {
                            i2 = 1;
                        }
                        if (mo4758.m6508(d51Var2, i2)) {
                            break;
                        }
                    }
                    this = i51Var;
                    d51Var = d51Var2;
                } else {
                    if (!z) {
                        return aq1Var;
                    }
                    Object m60002 = i51Var.m6000();
                    at atVar = m60002 instanceof at ? (at) m60002 : null;
                    if (atVar != null) {
                        th = atVar.f2842;
                    }
                }
            }
        }
        d51Var2.mo4051(th);
        return aq1Var;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Throwable m6003(h51 h51Var, ArrayList arrayList) {
        Object obj;
        Throwable th;
        Object obj2 = null;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    break;
                }
            }
            th = (Throwable) obj;
            if (th == null) {
                Throwable th2 = (Throwable) arrayList.get(0);
                if (th2 instanceof en2) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        Throwable th3 = (Throwable) next;
                        if (th3 != th2 && (th3 instanceof en2)) {
                            obj2 = next;
                            break;
                        }
                    }
                    Throwable th4 = (Throwable) obj2;
                    if (th4 != null) {
                        return th4;
                    }
                }
                return th2;
            }
        } else {
            if (!h51Var.m5723()) {
                return null;
            }
            th = new b51(mo5988(), null, this);
        }
        return th;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final Object m6004(h51 h51Var, Object obj) {
        h51 h51Var2;
        Throwable th;
        Throwable m6003;
        i51 i51Var;
        h51 h51Var3;
        at atVar = obj instanceof at ? (at) obj : null;
        Throwable th2 = atVar != null ? atVar.f2842 : null;
        synchronized (h51Var) {
            try {
                h51Var.m5723();
                ArrayList<Throwable> m5724 = h51Var.m5724(th2);
                m6003 = m6003(h51Var, m5724);
                if (m6003 != null) {
                    try {
                        if (m5724.size() > 1) {
                            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(m5724.size()));
                            for (Throwable th3 : m5724) {
                                if (th3 != m6003 && th3 != m6003 && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                                    uv2.m9561(m6003, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        h51Var2 = h51Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                h51Var2 = h51Var;
                th = th5;
            }
        }
        if (m6003 != null && m6003 != th2) {
            obj = new at(false, m6003);
        }
        if (m6003 != null && (m5992(m6003) || mo5997(m6003))) {
            obj.getClass();
            at.f2841.compareAndSet((at) obj, 0, 1);
        }
        mo6016(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7028;
        Object u11Var = obj instanceof t11 ? new u11((t11) obj) : obj;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f7030;
            i51Var = this;
            h51Var3 = h51Var;
            if (unsafe.compareAndSwapObject(i51Var, j, h51Var3, u11Var) || unsafe.getObjectVolatile(i51Var, j) != h51Var3) {
                break;
            }
            this = i51Var;
            h51Var = h51Var3;
        }
        i51Var.m6006(h51Var3, obj);
        return obj;
    }

    /* renamed from: ۦۗۥ */
    public boolean mo3920() {
        return this instanceof xs;
    }

    @Override // i.kx
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final Object mo6005(Object obj, oq0 oq0Var) {
        return oq0Var.invoke(obj, this);
    }

    @Override // i.a51
    /* renamed from: ۦۗۧ */
    public final CancellationException mo3329() {
        CancellationException cancellationException;
        Object m6000 = m6000();
        if (m6000 instanceof h51) {
            Throwable m5725 = ((h51) m6000).m5725();
            if (m5725 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                cancellationException = m5725 instanceof CancellationException ? (CancellationException) m5725 : null;
                return cancellationException == null ? new b51(concat, m5725, this) : cancellationException;
            }
        } else if (!(m6000 instanceof t11)) {
            if (!(m6000 instanceof at)) {
                return new b51(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((at) m6000).f2842;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new b51(mo5988(), th, this) : cancellationException;
        }
        l50.m6675(this, "Job is still new or active: ");
        return null;
    }

    /* renamed from: ۦۗۨ */
    public boolean mo3921() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [i.bt, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable, i.bt] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m6006(t11 t11Var, Object obj) {
        dq m5999 = m5999();
        if (m5999 != null) {
            m5999.mo3544();
            m6012(aq1.f2815);
        }
        bt btVar = 0;
        at atVar = obj instanceof at ? (at) obj : null;
        Throwable th = atVar != null ? atVar.f2842 : null;
        if (t11Var instanceof d51) {
            try {
                ((d51) t11Var).mo4051(th);
                return;
            } catch (Throwable th2) {
                mo5998(new RuntimeException("Exception in completion handler " + t11Var + " for " + this, th2));
                return;
            }
        }
        yp1 mo4758 = t11Var.mo4758();
        if (mo4758 != null) {
            mo4758.m6508(new ea1(1), 1);
            Object m6510 = mo4758.m6510();
            m6510.getClass();
            kb1 kb1Var = (kb1) m6510;
            while (!kb1Var.equals(mo4758)) {
                if (kb1Var instanceof d51) {
                    try {
                        ((d51) kb1Var).mo4051(th);
                    } catch (Throwable th3) {
                        if (btVar != 0) {
                            uv2.m9561(btVar, th3);
                        } else {
                            btVar = new RuntimeException("Exception in completion handler " + kb1Var + " for " + this, th3);
                        }
                    }
                }
                kb1Var = kb1Var.m6503();
                btVar = btVar;
            }
            if (btVar != 0) {
                mo5998(btVar);
            }
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Throwable m6007(Object obj) {
        Throwable th;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        i51 i51Var = (i51) obj;
        Object m6000 = i51Var.m6000();
        if (m6000 instanceof h51) {
            th = ((h51) m6000).m5725();
        } else if (m6000 instanceof at) {
            th = ((at) m6000).f2842;
        } else {
            if (m6000 instanceof t11) {
                l50.m6675(m6000, "Cannot be cancelling child in this state: ");
                return r1;
            }
            th = null;
        }
        r1 = th instanceof CancellationException ? (CancellationException) th : null;
        if (r1 == null) {
            r1 = new b51("Parent job is ".concat(m5986(m6000)), th, i51Var);
        }
        return r1;
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public final boolean m6008(h51 h51Var, eq eqVar, Object obj) {
        while (bd3.m3755(eqVar.f5176, false, new g51(this, h51Var, eqVar, obj)) == aq1.f2815) {
            eqVar = m5987(eqVar);
            if (eqVar == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public final boolean m6009(t11 t11Var, Throwable th) {
        yp1 O = O(t11Var);
        if (O != null) {
            h51 h51Var = new h51(O, th);
            while (true) {
                f7028.getClass();
                Unsafe unsafe = sa2.f13416;
                long j = f7030;
                i51 i51Var = this;
                t11 t11Var2 = t11Var;
                if (!unsafe.compareAndSwapObject(i51Var, j, t11Var2, h51Var)) {
                    if (unsafe.getObjectVolatile(i51Var, j) != t11Var2) {
                        break;
                    }
                    this = i51Var;
                    t11Var = t11Var2;
                } else {
                    i51Var.m6017(O, th);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public final Object m6010(Object obj, Object obj2) {
        ne0 ne0Var;
        if (!(obj instanceof t11)) {
            return b23.f2969;
        }
        if ((!(obj instanceof tf0) && !(obj instanceof d51)) || (obj instanceof eq) || (obj2 instanceof at)) {
            t11 t11Var = (t11) obj;
            yp1 O = O(t11Var);
            if (O != null) {
                h51 h51Var = t11Var instanceof h51 ? (h51) t11Var : null;
                if (h51Var == null) {
                    h51Var = new h51(O, null);
                }
                synchronized (h51Var) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h51.f6473;
                    if (atomicIntegerFieldUpdater.get(h51Var) != 1) {
                        atomicIntegerFieldUpdater.set(h51Var, 1);
                        if (h51Var != t11Var) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7028;
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, t11Var, h51Var)) {
                                if (atomicReferenceFieldUpdater.get(this) != t11Var) {
                                    ne0Var = b23.f2960;
                                }
                            }
                        }
                        boolean m5723 = h51Var.m5723();
                        at atVar = obj2 instanceof at ? (at) obj2 : null;
                        if (atVar != null) {
                            h51Var.m5728(atVar.f2842);
                        }
                        Throwable m5725 = m5723 ? null : h51Var.m5725();
                        if (m5725 != null) {
                            m6017(O, m5725);
                        }
                        eq m5987 = m5987(O);
                        if (m5987 == null || !m6008(h51Var, m5987, obj2)) {
                            O.m6508(new ea1(2), 2);
                            eq m59872 = m5987(O);
                            if (m59872 == null || !m6008(h51Var, m59872, obj2)) {
                                return m6004(h51Var, obj2);
                            }
                        }
                        return b23.f2962;
                    }
                    ne0Var = b23.f2969;
                    return ne0Var;
                }
            }
        } else if (m6014((t11) obj, obj2)) {
            return obj2;
        }
        return b23.f2960;
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final void m6011(d51 d51Var) {
        i51 i51Var;
        while (true) {
            Object m6000 = this.m6000();
            if (!(m6000 instanceof d51)) {
                if (!(m6000 instanceof t11) || ((t11) m6000).mo4758() == null) {
                    return;
                }
                d51Var.m6502();
                return;
            }
            if (m6000 != d51Var) {
                return;
            }
            tf0 tf0Var = b23.f2963;
            while (true) {
                f7028.getClass();
                Unsafe unsafe = sa2.f13416;
                long j = f7030;
                i51Var = this;
                if (unsafe.compareAndSwapObject(i51Var, j, m6000, tf0Var)) {
                    return;
                }
                if (unsafe.getObjectVolatile(i51Var, j) != m6000) {
                    break;
                } else {
                    this = i51Var;
                }
            }
            this = i51Var;
        }
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final void m6012(dq dqVar) {
        f7029.getClass();
        sa2.f13416.putObjectVolatile(this, f7031, dqVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [i.kb1, i.yp1] */
    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final void m6013(d51 d51Var) {
        d51Var.m6507(new kb1());
        kb1 m6503 = d51Var.m6503();
        Object obj = d51Var;
        while (true) {
            f7028.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f7030;
            i51 i51Var = this;
            Object obj2 = obj;
            if (unsafe.compareAndSwapObject(i51Var, j, obj2, m6503) || unsafe.getObjectVolatile(i51Var, j) != obj2) {
                return;
            }
            this = i51Var;
            obj = obj2;
        }
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public final boolean m6014(t11 t11Var, Object obj) {
        Object u11Var = obj instanceof t11 ? new u11((t11) obj) : obj;
        while (true) {
            f7028.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f7030;
            i51 i51Var = this;
            t11 t11Var2 = t11Var;
            if (unsafe.compareAndSwapObject(i51Var, j, t11Var2, u11Var)) {
                i51Var.mo6016(obj);
                i51Var.m6006(t11Var2, obj);
                return true;
            }
            if (unsafe.getObjectVolatile(i51Var, j) != t11Var2) {
                return false;
            }
            this = i51Var;
            t11Var = t11Var2;
        }
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final int m6015(Object obj) {
        i51 i51Var;
        Unsafe unsafe;
        boolean z = obj instanceof tf0;
        long j = f7030;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7028;
        if (!z) {
            i51Var = this;
            if (obj instanceof s11) {
                yp1 yp1Var = ((s11) obj).f13262;
                do {
                    atomicReferenceFieldUpdater.getClass();
                    unsafe = sa2.f13416;
                    if (unsafe.compareAndSwapObject(i51Var, f7030, obj, yp1Var)) {
                        i51Var.mo6019();
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(i51Var, j) == obj);
                return -1;
            }
            return 0;
        }
        if (!((tf0) obj).f14055) {
            tf0 tf0Var = b23.f2963;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe2 = sa2.f13416;
                i51Var = this;
                Object obj2 = obj;
                if (!unsafe2.compareAndSwapObject(i51Var, f7030, obj2, tf0Var)) {
                    if (unsafe2.getObjectVolatile(i51Var, j) != obj2) {
                        break;
                    }
                    this = i51Var;
                    obj = obj2;
                } else {
                    break;
                }
            }
            i51Var.mo6019();
            return 1;
        }
        return 0;
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public void mo6016(Object obj) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable, i.bt] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final void m6017(yp1 yp1Var, Throwable th) {
        yp1Var.m6508(new ea1(4), 4);
        Object m6510 = yp1Var.m6510();
        m6510.getClass();
        kb1 kb1Var = (kb1) m6510;
        bt btVar = 0;
        while (!kb1Var.equals(yp1Var)) {
            if ((kb1Var instanceof d51) && ((d51) kb1Var).mo4050()) {
                try {
                    ((d51) kb1Var).mo4051(th);
                } catch (Throwable th2) {
                    if (btVar != 0) {
                        uv2.m9561(btVar, th2);
                    } else {
                        btVar = new RuntimeException("Exception in completion handler " + kb1Var + " for " + this, th2);
                    }
                }
            }
            kb1Var = kb1Var.m6503();
            btVar = btVar;
        }
        if (btVar != 0) {
            mo5998(btVar);
        }
        m5992(th);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.kb1, i.yp1] */
    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final void m6018(tf0 tf0Var) {
        ?? kb1Var = new kb1();
        s11 s11Var = tf0Var.f14055 ? kb1Var : new s11(kb1Var);
        while (true) {
            f7028.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f7030;
            i51 i51Var = this;
            tf0 tf0Var2 = tf0Var;
            if (unsafe.compareAndSwapObject(i51Var, j, tf0Var2, s11Var) || unsafe.getObjectVolatile(i51Var, j) != tf0Var2) {
                return;
            }
            this = i51Var;
            tf0Var = tf0Var2;
        }
    }

    @Override // i.a51
    /* renamed from: ۦۘۧ */
    public final x70 mo3330(boolean z, boolean z2, d31 d31Var) {
        return m6002(z2, z ? new f31(d31Var) : new g31(d31Var));
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public void mo6019() {
    }

    /* renamed from: ۦۘ۫ */
    public String mo5413() {
        return getClass().getSimpleName();
    }

    @Override // i.a51
    /* renamed from: ۦۘ۬ */
    public final dq mo3331(i51 i51Var) {
        i51 i51Var2;
        aq1 aq1Var;
        eq eqVar = new eq(i51Var);
        eqVar.f4231 = this;
        while (true) {
            Object m6000 = this.m6000();
            if (m6000 instanceof tf0) {
                tf0 tf0Var = (tf0) m6000;
                if (tf0Var.f14055) {
                    while (true) {
                        f7028.getClass();
                        Unsafe unsafe = sa2.f13416;
                        long j = f7030;
                        i51Var2 = this;
                        if (unsafe.compareAndSwapObject(i51Var2, j, m6000, eqVar)) {
                            return eqVar;
                        }
                        if (unsafe.getObjectVolatile(i51Var2, j) == m6000) {
                            this = i51Var2;
                        }
                    }
                } else {
                    i51Var2 = this;
                    i51Var2.m6018(tf0Var);
                }
            } else {
                i51Var2 = this;
                boolean z = m6000 instanceof t11;
                aq1Var = aq1.f2815;
                if (z) {
                    yp1 mo4758 = ((t11) m6000).mo4758();
                    if (mo4758 == null) {
                        i51Var2.m6013((d51) m6000);
                    } else {
                        if (mo4758.m6508(eqVar, 7)) {
                            return eqVar;
                        }
                        boolean m6508 = mo4758.m6508(eqVar, 3);
                        Object m60002 = i51Var2.m6000();
                        if (m60002 instanceof h51) {
                            r0 = ((h51) m60002).m5725();
                        } else {
                            at atVar = m60002 instanceof at ? (at) m60002 : null;
                            if (atVar != null) {
                                r0 = atVar.f2842;
                            }
                        }
                        eqVar.mo4051(r0);
                        if (m6508) {
                            return eqVar;
                        }
                    }
                } else {
                    Object m60003 = i51Var2.m6000();
                    at atVar2 = m60003 instanceof at ? (at) m60003 : null;
                    eqVar.mo4051(atVar2 != null ? atVar2.f2842 : null);
                }
            }
            this = i51Var2;
        }
        return aq1Var;
    }
}
