package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class gl implements ep {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6221;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final /* synthetic */ long f6225;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final /* synthetic */ long f6226;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6227;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final /* synthetic */ long f6228;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final /* synthetic */ long f6229;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final /* synthetic */ long f6230;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6231;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6232;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f6233;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f6222 = AtomicLongFieldUpdater.newUpdater(gl.class, "sendersAndCloseStatus$volatile");

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f6224 = AtomicLongFieldUpdater.newUpdater(gl.class, "receivers$volatile");

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f6223 = AtomicLongFieldUpdater.newUpdater(gl.class, "bufferEnd$volatile");

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f6219 = AtomicLongFieldUpdater.newUpdater(gl.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6220 = AtomicReferenceFieldUpdater.newUpdater(gl.class, Object.class, "sendSegment$volatile");

    static {
        Unsafe unsafe = sa2.f13416;
        f6228 = unsafe.objectFieldOffset(gl.class.getDeclaredField("sendSegment$volatile"));
        f6221 = AtomicReferenceFieldUpdater.newUpdater(gl.class, Object.class, "receiveSegment$volatile");
        f6230 = unsafe.objectFieldOffset(gl.class.getDeclaredField("receiveSegment$volatile"));
        f6231 = AtomicReferenceFieldUpdater.newUpdater(gl.class, Object.class, "bufferEndSegment$volatile");
        f6226 = unsafe.objectFieldOffset(gl.class.getDeclaredField("bufferEndSegment$volatile"));
        f6232 = AtomicReferenceFieldUpdater.newUpdater(gl.class, Object.class, "_closeCause$volatile");
        f6225 = unsafe.objectFieldOffset(gl.class.getDeclaredField("_closeCause$volatile"));
        f6227 = AtomicReferenceFieldUpdater.newUpdater(gl.class, Object.class, "closeHandler$volatile");
        f6229 = unsafe.objectFieldOffset(gl.class.getDeclaredField("closeHandler$volatile"));
    }

    public gl(int i2) {
        this.f6233 = i2;
        if (i2 < 0) {
            jk.m6317(f30.m5269(i2, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        ne0 ne0Var = il.f7308;
        this.bufferEnd$volatile = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f6223.get(this);
        lp lpVar = new lp(0L, null, this, 3);
        this.sendSegment$volatile = lpVar;
        this.receiveSegment$volatile = lpVar;
        if (m5663()) {
            lpVar = il.f7325;
            lpVar.getClass();
        }
        this.bufferEndSegment$volatile = lpVar;
        this._closeCause$volatile = il.f7310;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final int m5639(gl glVar, lp lpVar, int i2, Object obj, long j, Object obj2, boolean z) {
        lpVar.m6779(i2, obj);
        if (!z) {
            Object m6783 = lpVar.m6783(i2);
            if (m6783 == null) {
                if (glVar.m5657(j)) {
                    if (lpVar.m6784(i2, null, il.f7319)) {
                        return 1;
                    }
                } else {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (lpVar.m6784(i2, null, obj2)) {
                        return 2;
                    }
                }
            } else if (m6783 instanceof s93) {
                lpVar.m6779(i2, null);
                if (glVar.m5660(m6783, obj)) {
                    lpVar.m6780(i2, il.f7320);
                    return 0;
                }
                ne0 ne0Var = il.f7313;
                if (lpVar.f9074.getAndSet((i2 << 1) + 1, ne0Var) != ne0Var) {
                    lpVar.m6778(i2, true);
                }
                return 5;
            }
        }
        return glVar.m5676(lpVar, i2, obj, j, obj2, z);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final void m5640(gl glVar, Object obj, qn qnVar) {
        qnVar.resumeWith(new a62(glVar.m5672()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0126, code lost:
    
        r1.m4922();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0124, code lost:
    
        if (r6 < r7.get(r26)) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m5641(gl glVar, Object obj, bx bxVar) {
        Object obj2;
        ux uxVar;
        ux uxVar2;
        Object obj3;
        String str;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6220;
        atomicReferenceFieldUpdater.getClass();
        lp lpVar = (lp) sa2.f13416.getObjectVolatile(glVar, f6228);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6222;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(glVar);
            long j = andIncrement & 1152921504606846975L;
            boolean m5671 = glVar.m5671(andIncrement, false);
            int i2 = il.f7324;
            long j2 = i2;
            long j3 = j / j2;
            int i3 = (int) (j % j2);
            long j4 = lpVar.f12230;
            ux uxVar3 = ux.f14912;
            zw2 zw2Var = zw2.f17509;
            if (j4 != j3) {
                lp m5646 = glVar.m5646(j3, lpVar);
                if (m5646 != null) {
                    lpVar = m5646;
                } else if (m5671) {
                    obj2 = glVar.m5662(bxVar, obj);
                    if (obj2 != uxVar3) {
                        return zw2Var;
                    }
                }
            }
            int m5639 = m5639(glVar, lpVar, i3, obj, j, null, m5671);
            if (m5639 == 0) {
                lpVar.m4922();
                return zw2Var;
            }
            if (m5639 == 1) {
                return zw2Var;
            }
            if (m5639 != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6224;
                if (m5639 == 3) {
                    qn m3765 = bd3.m3765(y21.m9996(bxVar));
                    try {
                        int m56392 = m5639(glVar, lpVar, i3, obj, j, m3765, false);
                        if (m56392 != 0) {
                            if (m56392 != 1) {
                                if (m56392 == 2) {
                                    uxVar = uxVar3;
                                    m3765.mo3809(lpVar, i3 + i2);
                                } else if (m56392 != 4) {
                                    String str2 = "unexpected";
                                    if (m56392 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    lpVar.m4922();
                                    lpVar = (lp) atomicReferenceFieldUpdater.get(glVar);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(glVar);
                                        long j5 = andIncrement2 & 1152921504606846975L;
                                        boolean m56712 = glVar.m5671(andIncrement2, false);
                                        int i4 = il.f7324;
                                        long j6 = i4;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                        long j7 = j5 / j6;
                                        int i5 = (int) (j5 % j6);
                                        uxVar = uxVar3;
                                        if (lpVar.f12230 != j7) {
                                            lp m56462 = glVar.m5646(j7, lpVar);
                                            if (m56462 != null) {
                                                lpVar = m56462;
                                            } else {
                                                if (m56712) {
                                                    obj3 = obj;
                                                    break;
                                                }
                                                str = str2;
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                uxVar3 = uxVar;
                                            }
                                        }
                                        str = str2;
                                        obj3 = obj;
                                        int m56393 = m5639(glVar, lpVar, i5, obj3, j5, m3765, m56712);
                                        if (m56393 == 0) {
                                            break;
                                        }
                                        if (m56393 == 1) {
                                            break;
                                        }
                                        if (m56393 != 2) {
                                            if (m56393 == 3) {
                                                throw new IllegalStateException(str);
                                            }
                                            if (m56393 != 4) {
                                                if (m56393 == 5) {
                                                    lpVar.m4922();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                                uxVar3 = uxVar;
                                            } else if (j5 < atomicLongFieldUpdater2.get(glVar)) {
                                            }
                                        } else if (m56712) {
                                            lpVar.m8468();
                                        } else {
                                            m3765.mo3809(lpVar, i5 + i4);
                                        }
                                    }
                                    m5640(glVar, obj3, m3765);
                                } else {
                                    obj3 = obj;
                                    uxVar = uxVar3;
                                }
                                obj2 = m3765.m8664();
                                uxVar2 = uxVar;
                                if (obj2 != uxVar2) {
                                    obj2 = zw2Var;
                                }
                                if (obj2 != uxVar2) {
                                    return zw2Var;
                                }
                            } else {
                                uxVar = uxVar3;
                            }
                            m3765.resumeWith(zw2Var);
                            obj2 = m3765.m8664();
                            uxVar2 = uxVar;
                            if (obj2 != uxVar2) {
                            }
                            if (obj2 != uxVar2) {
                            }
                        } else {
                            uxVar = uxVar3;
                        }
                        lpVar.m4922();
                        m3765.resumeWith(zw2Var);
                        obj2 = m3765.m8664();
                        uxVar2 = uxVar;
                        if (obj2 != uxVar2) {
                        }
                        if (obj2 != uxVar2) {
                        }
                    } catch (Throwable th) {
                        m3765.O();
                        throw th;
                    }
                } else if (m5639 == 4) {
                    if (j < atomicLongFieldUpdater2.get(glVar)) {
                        lpVar.m4922();
                    }
                    obj2 = glVar.m5662(bxVar, obj);
                    if (obj2 != uxVar3) {
                        return zw2Var;
                    }
                } else if (m5639 == 5) {
                    lpVar.m4922();
                }
            } else {
                if (!m5671) {
                    return zw2Var;
                }
                lpVar.m8468();
                obj2 = glVar.m5662(bxVar, obj);
                if (obj2 != uxVar3) {
                    return zw2Var;
                }
            }
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static Object m5642(gl glVar, xb xbVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6221;
        atomicReferenceFieldUpdater.getClass();
        if (glVar == null) {
            mw.m7332();
            return null;
        }
        lp lpVar = (lp) sa2.f13416.getObjectVolatile(glVar, f6230);
        while (!glVar.m5668()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6224;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(glVar);
            long j = il.f7324;
            long j2 = andIncrement / j;
            int i2 = (int) (andIncrement % j);
            if (lpVar.f12230 != j2) {
                lp m5653 = glVar.m5653(j2, lpVar);
                if (m5653 != null) {
                    lpVar = m5653;
                } else {
                    continue;
                }
            }
            Object m5675 = glVar.m5675(lpVar, i2, andIncrement, null);
            Object obj = il.f7311;
            if (m5675 == obj) {
                jk.m6318("unexpected");
                return null;
            }
            Object obj2 = il.f7316;
            if (m5675 != obj2) {
                if (m5675 != il.f7312) {
                    lpVar.m4922();
                    return m5675;
                }
                qn m3765 = bd3.m3765(y21.m9996(xbVar));
                try {
                    Object m56752 = glVar.m5675(lpVar, i2, andIncrement, m3765);
                    if (m56752 != obj) {
                        if (m56752 == obj2) {
                            if (andIncrement < glVar.m5673()) {
                                lpVar.m4922();
                            }
                            lpVar = (lp) atomicReferenceFieldUpdater.get(glVar);
                            while (!glVar.m5668()) {
                                long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(glVar);
                                long j3 = il.f7324;
                                long j4 = andIncrement2 / j3;
                                i2 = (int) (andIncrement2 % j3);
                                if (lpVar.f12230 != j4) {
                                    lp m56532 = glVar.m5653(j4, lpVar);
                                    if (m56532 != null) {
                                        lpVar = m56532;
                                    } else {
                                        continue;
                                    }
                                }
                                m56752 = glVar.m5675(lpVar, i2, andIncrement2, m3765);
                                if (m56752 != il.f7311) {
                                    if (m56752 == il.f7316) {
                                        if (andIncrement2 < glVar.m5673()) {
                                            lpVar.m4922();
                                        }
                                    } else if (m56752 == il.f7312) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                }
                            }
                            m3765.resumeWith(new a62(glVar.m5648()));
                            return m3765.m8664();
                        }
                        lpVar.m4922();
                        m3765.mo3808(m56752, null);
                        return m3765.m8664();
                    }
                    m3765.mo3809(lpVar, i2);
                    return m3765.m8664();
                } catch (Throwable th) {
                    m3765.O();
                    throw th;
                }
            }
            if (andIncrement < glVar.m5673()) {
                lpVar.m4922();
            }
        }
        Throwable m5648 = glVar.m5648();
        int i3 = gh2.f6190;
        throw m5648;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m5643(gl glVar, cx cxVar) {
        el elVar;
        int i2;
        Object ipVar;
        lp lpVar;
        gl glVar2;
        String str;
        if (cxVar instanceof el) {
            elVar = (el) cxVar;
            int i3 = elVar.f5076;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                elVar.f5076 = i3 - Integer.MIN_VALUE;
                el elVar2 = elVar;
                Object obj = elVar2.f5074;
                i2 = elVar2.f5076;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    f6221.getClass();
                    lp lpVar2 = (lp) sa2.f13416.getObjectVolatile(glVar, f6230);
                    while (true) {
                        if (!glVar.m5668()) {
                            long andIncrement = f6224.getAndIncrement(glVar);
                            long j = il.f7324;
                            long j2 = andIncrement / j;
                            int i4 = (int) (andIncrement % j);
                            if (lpVar2.f12230 != j2) {
                                lp m5653 = glVar.m5653(j2, lpVar2);
                                if (m5653 == null) {
                                    glVar2 = glVar;
                                    glVar = glVar2;
                                } else {
                                    lpVar = m5653;
                                }
                            } else {
                                lpVar = lpVar2;
                            }
                            gl glVar3 = glVar;
                            Object m5675 = glVar3.m5675(lpVar, i4, andIncrement, null);
                            glVar2 = glVar3;
                            if (m5675 == il.f7311) {
                                str = "unexpected";
                                break;
                            }
                            if (m5675 == il.f7316) {
                                if (andIncrement < glVar2.m5673()) {
                                    lpVar.m4922();
                                }
                                lpVar2 = lpVar;
                                glVar = glVar2;
                            } else {
                                if (m5675 != il.f7312) {
                                    lpVar.m4922();
                                    return m5675;
                                }
                                elVar2.f5076 = 1;
                                Object m5665 = glVar2.m5665(lpVar, i4, andIncrement, elVar2);
                                ipVar = ux.f14912;
                                if (m5665 != ipVar) {
                                    return m5665;
                                }
                            }
                        } else {
                            ipVar = new ip(glVar.m5647());
                            break;
                        }
                    }
                    return ipVar;
                }
                if (i2 == 1) {
                    qk0.m8597(obj);
                    return ((kp) obj).f8493;
                }
                str = "call to 'resume' before 'invoke' with coroutine";
                jk.m6318(str);
                return null;
            }
        }
        elVar = new el(glVar, cxVar);
        el elVar22 = elVar;
        Object obj2 = elVar22.f5074;
        i2 = elVar22.f5076;
        if (i2 != 0) {
        }
        jk.m6318(str);
        return null;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static void m5644(gl glVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6219;
        if ((atomicLongFieldUpdater.addAndGet(glVar, 1L) & 4611686018427387904L) == 0) {
            return;
        }
        do {
        } while ((atomicLongFieldUpdater.get(glVar) & 4611686018427387904L) != 0);
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static boolean m5645(Object obj) {
        if (obj instanceof on) {
            return il.m6130((on) obj, zw2.f17509, null);
        }
        l50.m6675(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean O() {
        return m5671(f6222.get(this), false);
    }

    @Override // i.ep
    public final dl iterator() {
        return new dl(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x019c, code lost:
    
        r15 = r8;
        r3 = (i.lp) r3.m4923();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01a4, code lost:
    
        if (r3 != null) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        Iterator it;
        int i2;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        int i3 = (int) (f6222.get(this) >> 60);
        if (i3 != 2) {
            str2 = i3 == 3 ? "cancelled," : "closed,";
            sb.append("capacity=" + this.f6233 + ',');
            sb.append("data=[");
            f6221.getClass();
            Unsafe unsafe = sa2.f13416;
            int i4 = 0;
            f6220.getClass();
            Object objectVolatile = unsafe.getObjectVolatile(this, f6228);
            int i5 = 1;
            f6231.getClass();
            List m7318 = mr.m7318(unsafe.getObjectVolatile(this, f6230), objectVolatile, unsafe.getObjectVolatile(this, f6226));
            ArrayList arrayList = new ArrayList();
            for (Object obj : m7318) {
                if (((lp) obj) != il.f7325) {
                    arrayList.add(obj);
                }
            }
            it = arrayList.iterator();
            if (it.hasNext()) {
                jw0.m6360();
                return null;
            }
            Object next = it.next();
            if (it.hasNext()) {
                long j = ((lp) next).f12230;
                do {
                    Object next2 = it.next();
                    long j2 = ((lp) next2).f12230;
                    if (j > j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it.hasNext());
            }
            lp lpVar = (lp) next;
            long j3 = f6224.get(this);
            long m5673 = m5673();
            loop2: while (true) {
                int i6 = il.f7324;
                int i7 = i4;
                while (true) {
                    if (i7 >= i6) {
                        break;
                    }
                    i2 = i5;
                    long j4 = (lpVar.f12230 * il.f7324) + i7;
                    if (j4 >= m5673 && j4 >= j3) {
                        break loop2;
                    }
                    Object m6783 = lpVar.m6783(i7);
                    Object obj2 = lpVar.f9074.get(i7 << 1);
                    if (m6783 instanceof on) {
                        str = (j4 >= j3 || j4 < m5673) ? (j4 >= m5673 || j4 < j3) ? "cont" : "send" : "receive";
                    } else if (m6783 instanceof u22) {
                        str = "receiveCatching";
                    } else if (m6783 instanceof t93) {
                        str = "EB(" + m6783 + ')';
                    } else if (y21.m9980(m6783, il.f7318) || y21.m9980(m6783, il.f7322)) {
                        str = "resuming_sender";
                    } else {
                        if (m6783 != null && !m6783.equals(il.f7317) && !m6783.equals(il.f7320) && !m6783.equals(il.f7323) && !m6783.equals(il.f7313) && !m6783.equals(il.f7321) && !m6783.equals(il.f7314)) {
                            str = m6783.toString();
                        }
                        i7++;
                        i5 = i2;
                    }
                    sb.append(obj2 != null ? "(" + str + ',' + obj2 + ")," : str + ',');
                    i7++;
                    i5 = i2;
                }
                i5 = i2;
                i4 = 0;
            }
            if (sb.length() == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (sb.charAt(sb.length() - i2) == ',') {
                sb.deleteCharAt(sb.length() - i2).getClass();
            }
            sb.append("]");
            return sb.toString();
        }
        sb.append(str2);
        sb.append("capacity=" + this.f6233 + ',');
        sb.append("data=[");
        f6221.getClass();
        Unsafe unsafe2 = sa2.f13416;
        int i42 = 0;
        f6220.getClass();
        Object objectVolatile2 = unsafe2.getObjectVolatile(this, f6228);
        int i52 = 1;
        f6231.getClass();
        List m73182 = mr.m7318(unsafe2.getObjectVolatile(this, f6230), objectVolatile2, unsafe2.getObjectVolatile(this, f6226));
        ArrayList arrayList2 = new ArrayList();
        while (r2.hasNext()) {
        }
        it = arrayList2.iterator();
        if (it.hasNext()) {
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final lp m5646(long j, lp lpVar) {
        Object m9557;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        Unsafe unsafe;
        lp lpVar2 = lpVar;
        ne0 ne0Var = il.f7308;
        hl hlVar = hl.f6718;
        loop0: while (true) {
            m9557 = uv2.m9557(lpVar2, j, hlVar);
            if (lt2.m6886(m9557)) {
                break;
            }
            qc2 m6881 = lt2.m6881(m9557);
            while (true) {
                f6220.getClass();
                Unsafe unsafe2 = sa2.f13416;
                long j4 = f6228;
                qc2 qc2Var = (qc2) unsafe2.getObjectVolatile(this, j4);
                if (qc2Var.f12230 >= m6881.f12230) {
                    break loop0;
                }
                if (!m6881.m8469()) {
                    break;
                }
                do {
                    unsafe = sa2.f13416;
                    if (unsafe.compareAndSwapObject(this, f6228, qc2Var, m6881)) {
                        if (qc2Var.m8470()) {
                            qc2Var.m4920();
                        }
                    }
                } while (unsafe.getObjectVolatile(this, j4) == qc2Var);
                if (m6881.m8470()) {
                    m6881.m4920();
                }
            }
        }
        boolean m6886 = lt2.m6886(m9557);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6224;
        if (m6886) {
            O();
            if (lpVar2.f12230 * il.f7324 >= atomicLongFieldUpdater2.get(this)) {
                return null;
            }
        } else {
            lpVar2 = (lp) lt2.m6881(m9557);
            long j5 = lpVar2.f12230;
            if (j5 <= j) {
                return lpVar2;
            }
            long j6 = j5 * il.f7324;
            do {
                atomicLongFieldUpdater = f6222;
                j2 = atomicLongFieldUpdater.get(this);
                j3 = 1152921504606846975L & j2;
                if (j3 >= j6) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j3 + (((int) (j2 >> 60)) << 60)));
            if (j5 * il.f7324 >= atomicLongFieldUpdater2.get(this)) {
                return null;
            }
        }
        lpVar2.m4922();
        return null;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Throwable m5647() {
        f6232.getClass();
        return (Throwable) sa2.f13416.getObjectVolatile(this, f6225);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Throwable m5648() {
        Throwable m5647 = m5647();
        return m5647 == null ? new NoSuchElementException("Channel was closed") : m5647;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m5649(long j) {
        f6221.getClass();
        lp lpVar = (lp) sa2.f13416.getObjectVolatile(this, f6230);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6224;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.f6233 + j2, f6223.get(this))) {
                return;
            }
            gl glVar = this;
            if (atomicLongFieldUpdater.compareAndSet(glVar, j2, 1 + j2)) {
                long j3 = il.f7324;
                long j4 = j2 / j3;
                int i2 = (int) (j2 % j3);
                if (lpVar.f12230 != j4) {
                    lp m5653 = glVar.m5653(j4, lpVar);
                    if (m5653 != null) {
                        lpVar = m5653;
                    }
                }
                if (glVar.m5675(lpVar, i2, j2, null) != il.f7316 || j2 < glVar.m5673()) {
                    lpVar.m4922();
                }
            }
            this = glVar;
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m5650() {
        gl glVar;
        int i2;
        if (m5663()) {
            return;
        }
        f6231.getClass();
        lp lpVar = (lp) sa2.f13416.getObjectVolatile(this, f6226);
        loop0: while (true) {
            long andIncrement = f6223.getAndIncrement(this);
            long j = il.f7324;
            long j2 = andIncrement / j;
            if (this.m5673() <= andIncrement) {
                if (lpVar.f12230 < j2 && lpVar.m4923() != null) {
                    this.m5664(j2, lpVar);
                }
                m5644(this);
                return;
            }
            if (lpVar.f12230 != j2) {
                glVar = this;
                lp m5654 = glVar.m5654(j2, lpVar, andIncrement);
                if (m5654 != null) {
                    lpVar = m5654;
                } else {
                    continue;
                    this = glVar;
                }
            } else {
                glVar = this;
            }
            i2 = (int) (andIncrement % j);
            Object m6783 = lpVar.m6783(i2);
            boolean z = m6783 instanceof s93;
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6224;
            if (!z || andIncrement < atomicLongFieldUpdater.get(glVar) || !lpVar.m6784(i2, m6783, il.f7322)) {
                while (true) {
                    Object m67832 = lpVar.m6783(i2);
                    if (!(m67832 instanceof s93)) {
                        if (m67832 != il.f7321) {
                            if (m67832 != null) {
                                if (m67832 == il.f7319 || m67832 == il.f7323 || m67832 == il.f7320 || m67832 == il.f7313 || m67832 == il.f7314) {
                                    break loop0;
                                } else if (m67832 != il.f7318) {
                                    l50.m6675(m67832, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (lpVar.m6784(i2, m67832, il.f7317)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater.get(glVar)) {
                        if (lpVar.m6784(i2, m67832, new t93((s93) m67832))) {
                            break loop0;
                        }
                    } else if (lpVar.m6784(i2, m67832, il.f7322)) {
                        if (m5645(m67832)) {
                            break;
                        }
                    }
                }
            } else {
                if (m5645(m6783)) {
                    break;
                }
                lpVar.m6780(i2, il.f7321);
                lpVar.m8468();
                m5644(glVar);
            }
            this = glVar;
        }
        lpVar.m6780(i2, il.f7319);
        m5644(glVar);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean m5651(boolean z, Throwable th) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        gl glVar;
        boolean z2;
        long j;
        gl glVar2 = this;
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6222;
        if (z) {
            while (true) {
                long j2 = atomicLongFieldUpdater2.get(glVar2);
                if (((int) (j2 >> 60)) != 0) {
                    break;
                }
                ne0 ne0Var = il.f7308;
                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                if (atomicLongFieldUpdater2.compareAndSet(glVar2, j2, (j2 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                glVar2 = this;
                atomicLongFieldUpdater2 = atomicLongFieldUpdater;
            }
        }
        atomicLongFieldUpdater = atomicLongFieldUpdater2;
        ne0 ne0Var2 = il.f7310;
        while (true) {
            f6232.getClass();
            Unsafe unsafe = sa2.f13416;
            long j3 = f6225;
            glVar = this;
            if (unsafe.compareAndSwapObject(glVar, j3, ne0Var2, th)) {
                z2 = true;
                break;
            }
            if (unsafe.getObjectVolatile(glVar, j3) != ne0Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            while (true) {
                long j4 = atomicLongFieldUpdater.get(glVar);
                AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                if (atomicLongFieldUpdater3.compareAndSet(glVar, j4, (j4 & 1152921504606846975L) + 3458764513820540928L)) {
                    break;
                }
                atomicLongFieldUpdater = atomicLongFieldUpdater3;
            }
        } else {
            AtomicLongFieldUpdater atomicLongFieldUpdater4 = atomicLongFieldUpdater;
            while (true) {
                long j5 = atomicLongFieldUpdater4.get(glVar);
                int i2 = (int) (j5 >> 60);
                if (i2 == 0) {
                    j = (j5 & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j = (j5 & 1152921504606846975L) + 3458764513820540928L;
                }
                if (atomicLongFieldUpdater4.compareAndSet(glVar, j5, j)) {
                    break;
                }
                glVar = this;
            }
        }
        O();
        if (z2) {
            m5666();
        }
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0044, code lost:
    
        r1 = (i.lp) r1.m4915();
     */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lp m5652(long j) {
        Object m6783;
        long j2;
        lp m5656 = m5656();
        if (mo5669()) {
            lp lpVar = m5656;
            loop0: do {
                int i2 = il.f7324 - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (lpVar.f12230 * il.f7324) + i2;
                    if (j2 < f6224.get(this)) {
                        break loop0;
                    }
                    while (true) {
                        Object m67832 = lpVar.m6783(i2);
                        if (m67832 != null && m67832 != il.f7317) {
                            if (m67832 == il.f7319) {
                                break loop0;
                            }
                        } else {
                            if (lpVar.m6784(i2, m67832, il.f7314)) {
                                lpVar.m8468();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (lpVar != null);
            j2 = -1;
            if (j2 != -1) {
                m5649(j2);
            }
        }
        Object obj = null;
        loop3: for (lp lpVar2 = m5656; lpVar2 != null; lpVar2 = (lp) lpVar2.m4915()) {
            for (int i3 = il.f7324 - 1; -1 < i3; i3--) {
                if ((lpVar2.f12230 * il.f7324) + i3 < j) {
                    break loop3;
                }
                while (true) {
                    m6783 = lpVar2.m6783(i3);
                    if (m6783 != null && m6783 != il.f7317) {
                        if (!(m6783 instanceof t93)) {
                            if (!(m6783 instanceof s93)) {
                                break;
                            }
                            if (lpVar2.m6784(i3, m6783, il.f7314)) {
                                break;
                            }
                        } else {
                            if (lpVar2.m6784(i3, m6783, il.f7314)) {
                                m6783 = ((t93) m6783).f13891;
                                break;
                            }
                        }
                    } else {
                        if (lpVar2.m6784(i3, m6783, il.f7314)) {
                            lpVar2.m8468();
                            break;
                        }
                    }
                }
                obj = qk0.m8582(obj, m6783);
                lpVar2.m6778(i3, true);
            }
        }
        if (obj != null) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m5661((s93) arrayList.get(size), true);
                }
            } else {
                m5661((s93) obj, true);
            }
        }
        return m5656;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r7.m8470() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        r7.m4920();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cc, code lost:
    
        if (r15.m8470() == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ce, code lost:
    
        r15.m4920();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0059, code lost:
    
        r3 = r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0100  */
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lp m5653(long j, lp lpVar) {
        Object m9557;
        gl glVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        ne0 ne0Var = il.f7308;
        hl hlVar = hl.f6718;
        loop0: while (true) {
            m9557 = uv2.m9557(lpVar, j, hlVar);
            if (lt2.m6886(m9557)) {
                break;
            }
            qc2 m6881 = lt2.m6881(m9557);
            while (true) {
                f6221.getClass();
                Unsafe unsafe = sa2.f13416;
                long j3 = f6230;
                qc2 qc2Var = (qc2) unsafe.getObjectVolatile(this, j3);
                if (qc2Var.f12230 >= m6881.f12230) {
                    break loop0;
                }
                if (!m6881.m8469()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = sa2.f13416;
                    glVar = this;
                    if (unsafe2.compareAndSwapObject(glVar, f6230, qc2Var, m6881)) {
                        if (qc2Var.m8470()) {
                            qc2Var.m4920();
                        }
                    } else {
                        if (unsafe2.getObjectVolatile(glVar, j3) != qc2Var) {
                            break;
                        }
                        this = glVar;
                    }
                }
                this = glVar;
            }
        }
        if (lt2.m6886(m9557)) {
            glVar.O();
            if (lpVar.f12230 * il.f7324 >= glVar.m5673()) {
                return null;
            }
        } else {
            lp lpVar2 = (lp) lt2.m6881(m9557);
            long j4 = lpVar2.f12230;
            if (!glVar.m5663() && j <= f6223.get(glVar) / il.f7324) {
                while (true) {
                    f6231.getClass();
                    Unsafe unsafe3 = sa2.f13416;
                    long j5 = f6226;
                    qc2 qc2Var2 = (qc2) unsafe3.getObjectVolatile(glVar, j5);
                    if (qc2Var2.f12230 >= j4 || !lpVar2.m8469()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = sa2.f13416;
                        lpVar = lpVar2;
                        if (unsafe4.compareAndSwapObject(glVar, f6226, qc2Var2, lpVar2)) {
                            if (qc2Var2.m8470()) {
                                qc2Var2.m4920();
                            }
                        } else {
                            if (unsafe4.getObjectVolatile(glVar, j5) != qc2Var2) {
                                break;
                            }
                            lpVar2 = lpVar;
                        }
                    }
                    lpVar2 = lpVar;
                }
                if (j4 > j) {
                    return lpVar;
                }
                long j6 = j4 * il.f7324;
                do {
                    atomicLongFieldUpdater = f6224;
                    j2 = atomicLongFieldUpdater.get(glVar);
                    if (j2 >= j6) {
                        break;
                    }
                } while (!atomicLongFieldUpdater.compareAndSet(glVar, j2, j6));
                if (j4 * il.f7324 >= glVar.m5673()) {
                    return null;
                }
            }
            lpVar = lpVar2;
            if (j4 > j) {
            }
        }
        lpVar.m4922();
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r7.m8470() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        r7.m4920();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0059, code lost:
    
        r3 = r10;
     */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lp m5654(long j, lp lpVar, long j2) {
        Object m9557;
        gl glVar;
        ne0 ne0Var = il.f7308;
        hl hlVar = hl.f6718;
        loop0: while (true) {
            m9557 = uv2.m9557(lpVar, j, hlVar);
            if (lt2.m6886(m9557)) {
                break;
            }
            qc2 m6881 = lt2.m6881(m9557);
            while (true) {
                f6231.getClass();
                Unsafe unsafe = sa2.f13416;
                long j3 = f6226;
                qc2 qc2Var = (qc2) unsafe.getObjectVolatile(this, j3);
                if (qc2Var.f12230 >= m6881.f12230) {
                    break loop0;
                }
                if (!m6881.m8469()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = sa2.f13416;
                    glVar = this;
                    if (unsafe2.compareAndSwapObject(glVar, f6226, qc2Var, m6881)) {
                        if (qc2Var.m8470()) {
                            qc2Var.m4920();
                        }
                    } else {
                        if (unsafe2.getObjectVolatile(glVar, j3) != qc2Var) {
                            break;
                        }
                        this = glVar;
                    }
                }
                this = glVar;
            }
        }
        if (lt2.m6886(m9557)) {
            glVar.O();
            glVar.m5664(j, lpVar);
        } else {
            lp lpVar2 = (lp) lt2.m6881(m9557);
            long j4 = lpVar2.f12230;
            if (j4 <= j) {
                return lpVar2;
            }
            long j5 = j4 * il.f7324;
            if (f6223.compareAndSet(glVar, j2 + 1, j5)) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = f6219;
                if ((atomicLongFieldUpdater.addAndGet(glVar, j5 - j2) & 4611686018427387904L) == 0) {
                    return null;
                }
                do {
                } while ((atomicLongFieldUpdater.get(glVar) & 4611686018427387904L) != 0);
                return null;
            }
        }
        m5644(glVar);
        return null;
    }

    @Override // i.ep
    /* renamed from: ۦۖۡ */
    public final Object mo5191(ss ssVar) {
        return m5643(this, ssVar);
    }

    @Override // i.ep
    /* renamed from: ۦۖۢ */
    public final void mo5192(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m5651(true, cancellationException);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m5655(Throwable th) {
        return m5651(false, th);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final lp m5656() {
        f6231.getClass();
        Unsafe unsafe = sa2.f13416;
        Object objectVolatile = unsafe.getObjectVolatile(this, f6226);
        f6220.getClass();
        lp lpVar = (lp) unsafe.getObjectVolatile(this, f6228);
        if (lpVar.f12230 > ((lp) objectVolatile).f12230) {
            objectVolatile = lpVar;
        }
        f6221.getClass();
        lp lpVar2 = (lp) unsafe.getObjectVolatile(this, f6230);
        if (lpVar2.f12230 > ((lp) objectVolatile).f12230) {
            objectVolatile = lpVar2;
        }
        du duVar = (du) objectVolatile;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = du.f4611;
            Object m4917 = duVar.m4917();
            if (m4917 == uv2.f14904) {
                break;
            }
            du duVar2 = (du) m4917;
            if (duVar2 != null) {
                duVar = duVar2;
            } else if (duVar.m4919()) {
                break;
            }
        }
        return (lp) duVar;
    }

    @Override // i.ep
    /* renamed from: ۦۖۦ */
    public final Object mo5193() {
        lp lpVar;
        gl glVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6224;
        long j = atomicLongFieldUpdater.get(this);
        long j2 = f6222.get(this);
        if (m5671(j2, true)) {
            return new ip(m5647());
        }
        long j3 = j2 & 1152921504606846975L;
        jp jpVar = kp.f8492;
        if (j < j3) {
            Object obj = il.f7313;
            f6221.getClass();
            lp lpVar2 = (lp) sa2.f13416.getObjectVolatile(this, f6230);
            while (!this.m5668()) {
                long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
                long j4 = il.f7324;
                long j5 = andIncrement / j4;
                int i2 = (int) (andIncrement % j4);
                if (lpVar2.f12230 != j5) {
                    lp m5653 = this.m5653(j5, lpVar2);
                    if (m5653 == null) {
                        glVar = this;
                        this = glVar;
                    } else {
                        lpVar = m5653;
                    }
                } else {
                    lpVar = lpVar2;
                }
                glVar = this;
                Object m5675 = glVar.m5675(lpVar, i2, andIncrement, obj);
                lpVar2 = lpVar;
                if (m5675 == il.f7311) {
                    s93 s93Var = obj instanceof s93 ? (s93) obj : null;
                    if (s93Var != null) {
                        s93Var.mo3809(lpVar2, i2);
                    }
                    glVar.m5674(andIncrement);
                    lpVar2.m8468();
                } else {
                    if (m5675 != il.f7316) {
                        if (m5675 != il.f7312) {
                            lpVar2.m4922();
                            return m5675;
                        }
                        jk.m6318("unexpected");
                        return null;
                    }
                    if (andIncrement < glVar.m5673()) {
                        lpVar2.m4922();
                    }
                    this = glVar;
                }
            }
            return new ip(this.m5647());
        }
        return jpVar;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean m5657(long j) {
        return j < f6223.get(this) || j < f6224.get(this) + ((long) this.f6233);
    }

    @Override // i.zc2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Object mo5658(bx bxVar, Object obj) {
        return m5641(this, obj, bxVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c2, code lost:
    
        return r3;
     */
    @Override // i.zc2
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo5659(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6222;
        boolean z = false;
        long j = 1152921504606846975L;
        boolean z2 = m5671(atomicLongFieldUpdater.get(this), false) ? false : !m5657(r1 & 1152921504606846975L);
        jp jpVar = kp.f8492;
        if (!z2) {
            ar1 ar1Var = il.f7321;
            f6220.getClass();
            lp lpVar = (lp) sa2.f13416.getObjectVolatile(this, f6228);
            while (true) {
                long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
                long j2 = andIncrement & j;
                boolean m5671 = m5671(andIncrement, z);
                int i2 = il.f7324;
                long j3 = i2;
                long j4 = j2 / j3;
                int i3 = (int) (j2 % j3);
                if (lpVar.f12230 != j4) {
                    lp m5646 = m5646(j4, lpVar);
                    if (m5646 != null) {
                        lpVar = m5646;
                    } else {
                        if (m5671) {
                            return new ip(m5672());
                        }
                        z = false;
                        j = 1152921504606846975L;
                    }
                }
                int m5639 = m5639(this, lpVar, i3, obj, j2, ar1Var, m5671);
                zw2 zw2Var = zw2.f17509;
                if (m5639 == 0) {
                    lpVar.m4922();
                    break;
                }
                if (m5639 == 1) {
                    break;
                }
                if (m5639 == 2) {
                    if (m5671) {
                        lpVar.m8468();
                        return new ip(m5672());
                    }
                    s93 s93Var = ar1Var instanceof s93 ? (s93) ar1Var : null;
                    if (s93Var != null) {
                        s93Var.mo3809(lpVar, i3 + i2);
                    }
                    lpVar.m8468();
                    return jpVar;
                }
                if (m5639 == 3) {
                    jk.m6318("unexpected");
                    return null;
                }
                if (m5639 == 4) {
                    if (j2 < f6224.get(this)) {
                        lpVar.m4922();
                    }
                    return new ip(m5672());
                }
                if (m5639 == 5) {
                    lpVar.m4922();
                }
                z = false;
                j = 1152921504606846975L;
            }
        } else {
            return jpVar;
        }
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final boolean m5660(Object obj, Object obj2) {
        qn qnVar;
        Object obj3;
        if (obj instanceof u22) {
            qnVar = ((u22) obj).f14396;
            obj3 = new kp(obj2);
        } else {
            if (!(obj instanceof dl)) {
                if (obj instanceof on) {
                    return il.m6130((on) obj, obj2, null);
                }
                l50.m6675(obj, "Unexpected receiver type: ");
                return false;
            }
            dl dlVar = (dl) obj;
            qnVar = dlVar.f4513;
            qnVar.getClass();
            dlVar.f4513 = null;
            dlVar.f4512 = obj2;
            obj3 = Boolean.TRUE;
        }
        return il.m6130(qnVar, obj3, null);
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final void m5661(s93 s93Var, boolean z) {
        if (s93Var instanceof on) {
            ((bx) s93Var).resumeWith(new a62(z ? m5648() : m5672()));
            return;
        }
        if (s93Var instanceof u22) {
            ((u22) s93Var).f14396.resumeWith(new kp(new ip(m5647())));
            return;
        }
        if (!(s93Var instanceof dl)) {
            l50.m6675(s93Var, "Unexpected waiter: ");
            return;
        }
        dl dlVar = (dl) s93Var;
        qn qnVar = dlVar.f4513;
        qnVar.getClass();
        dlVar.f4513 = null;
        dlVar.f4512 = il.f7314;
        Throwable m5647 = dlVar.f4514.m5647();
        if (m5647 == null) {
            qnVar.resumeWith(Boolean.FALSE);
        } else {
            qnVar.resumeWith(new a62(m5647));
        }
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final Object m5662(bx bxVar, Object obj) {
        qn qnVar = new qn(1, y21.m9996(bxVar));
        qnVar.m8683();
        qnVar.resumeWith(new a62(m5672()));
        Object m8664 = qnVar.m8664();
        return m8664 != ux.f14912 ? zw2.f17509 : m8664;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final boolean m5663() {
        long j = f6223.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (r5.m8470() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        r5.m4920();
     */
    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5664(long j, lp lpVar) {
        gl glVar;
        lp lpVar2;
        lp lpVar3;
        while (lpVar.f12230 < j && (lpVar3 = (lp) lpVar.m4923()) != null) {
            lpVar = lpVar3;
        }
        while (true) {
            lp lpVar4 = lpVar;
            while (lpVar4.mo4916() && (lpVar2 = (lp) lpVar4.m4923()) != null) {
                lpVar4 = lpVar2;
            }
            while (true) {
                f6231.getClass();
                Unsafe unsafe = sa2.f13416;
                long j2 = f6226;
                qc2 qc2Var = (qc2) unsafe.getObjectVolatile(this, j2);
                if (qc2Var.f12230 >= lpVar4.f12230) {
                    return;
                }
                if (!lpVar4.m8469()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = sa2.f13416;
                    glVar = this;
                    if (unsafe2.compareAndSwapObject(glVar, f6226, qc2Var, lpVar4)) {
                        if (qc2Var.m8470()) {
                            qc2Var.m4920();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(glVar, j2) != qc2Var) {
                        break;
                    } else {
                        this = glVar;
                    }
                }
                this = glVar;
            }
            lpVar = lpVar4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5665(lp lpVar, int i2, long j, cx cxVar) {
        fl flVar;
        int i3;
        kp kpVar;
        lp lpVar2;
        if (cxVar instanceof fl) {
            flVar = (fl) cxVar;
            int i4 = flVar.f5661;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                flVar.f5661 = i4 - Integer.MIN_VALUE;
                Object obj = flVar.f5659;
                i3 = flVar.f5661;
                if (i3 != 0) {
                    qk0.m8597(obj);
                    flVar.f5661 = 1;
                    qn m3765 = bd3.m3765(y21.m9996(flVar));
                    try {
                        u22 u22Var = new u22(m3765);
                        Object m5675 = m5675(lpVar, i2, j, u22Var);
                        if (m5675 == il.f7311) {
                            u22Var.mo3809(lpVar, i2);
                        } else {
                            if (m5675 == il.f7316) {
                                if (j < m5673()) {
                                    lpVar.m4922();
                                }
                                lp lpVar3 = (lp) f6221.get(this);
                                while (true) {
                                    if (m5668()) {
                                        m3765.resumeWith(new kp(new ip(m5647())));
                                        break;
                                    }
                                    long andIncrement = f6224.getAndIncrement(this);
                                    long j2 = il.f7324;
                                    long j3 = andIncrement / j2;
                                    int i5 = (int) (andIncrement % j2);
                                    if (lpVar3.f12230 != j3) {
                                        lp m5653 = m5653(j3, lpVar3);
                                        if (m5653 != null) {
                                            lpVar2 = m5653;
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        lpVar2 = lpVar3;
                                    }
                                    Object m56752 = m5675(lpVar2, i5, andIncrement, u22Var);
                                    lp lpVar4 = lpVar2;
                                    if (m56752 == il.f7311) {
                                        u22Var.mo3809(lpVar4, i5);
                                        break;
                                    }
                                    if (m56752 == il.f7316) {
                                        if (andIncrement < m5673()) {
                                            lpVar4.m4922();
                                        }
                                        lpVar3 = lpVar4;
                                    } else {
                                        if (m56752 == il.f7312) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        lpVar4.m4922();
                                        kpVar = new kp(m56752);
                                    }
                                }
                            } else {
                                lpVar.m4922();
                                kpVar = new kp(m5675);
                            }
                            m3765.mo3808(kpVar, null);
                        }
                        obj = m3765.m8664();
                        ux uxVar = ux.f14912;
                        if (obj == uxVar) {
                            return uxVar;
                        }
                    } catch (Throwable th) {
                        m3765.O();
                        throw th;
                    }
                } else {
                    if (i3 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qk0.m8597(obj);
                }
                return ((kp) obj).f8493;
            }
        }
        flVar = new fl(this, cxVar);
        Object obj2 = flVar.f5659;
        i3 = flVar.f5661;
        if (i3 != 0) {
        }
        return ((kp) obj2).f8493;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m5666() {
        Object objectVolatile;
        gl glVar;
        loop0: while (true) {
            f6227.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f6229;
            objectVolatile = unsafe.getObjectVolatile(this, j);
            ne0 ne0Var = objectVolatile == null ? il.f7308 : il.f7309;
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                glVar = this;
                if (unsafe2.compareAndSwapObject(glVar, f6229, objectVolatile, ne0Var)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(glVar, j) != objectVolatile) {
                    break;
                } else {
                    this = glVar;
                }
            }
            this = glVar;
        }
        if (objectVolatile != null) {
            uv2.m9564(1, objectVolatile);
            ((mq0) objectVolatile).invoke(glVar.m5647());
        }
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final boolean m5667() {
        gl glVar;
        while (true) {
            f6221.getClass();
            Unsafe unsafe = sa2.f13416;
            long j = f6230;
            lp lpVar = (lp) unsafe.getObjectVolatile(this, j);
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6224;
            long j2 = atomicLongFieldUpdater.get(this);
            if (this.m5673() <= j2) {
                break;
            }
            long j3 = il.f7324;
            long j4 = j2 / j3;
            if (lpVar.f12230 != j4 && (lpVar = this.m5653(j4, lpVar)) == null) {
                if (((lp) unsafe.getObjectVolatile(this, j)).f12230 < j4) {
                    break;
                }
                glVar = this;
            } else {
                lpVar.m4922();
                int i2 = (int) (j2 % j3);
                while (true) {
                    Object m6783 = lpVar.m6783(i2);
                    if (m6783 == null || m6783 == il.f7317) {
                        if (lpVar.m6784(i2, m6783, il.f7323)) {
                            this.m5650();
                            break;
                        }
                    } else if (m6783 == il.f7319 || (m6783 != il.f7321 && m6783 != il.f7314 && m6783 != il.f7320 && m6783 != il.f7323 && (m6783 == il.f7322 || (m6783 != il.f7318 && j2 == atomicLongFieldUpdater.get(this))))) {
                        break;
                    }
                }
                glVar = this;
                f6224.compareAndSet(glVar, j2, j2 + 1);
            }
            this = glVar;
        }
        return false;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final boolean m5668() {
        return m5671(f6222.get(this), true);
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean mo5669() {
        return false;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m5670(py1 py1Var) {
        Unsafe unsafe;
        while (true) {
            f6227.getClass();
            Unsafe unsafe2 = sa2.f13416;
            long j = f6229;
            gl glVar = this;
            if (unsafe2.compareAndSwapObject(glVar, j, (Object) null, py1Var)) {
                return;
            }
            if (unsafe2.getObjectVolatile(glVar, j) != null) {
                while (true) {
                    Object objectVolatile = sa2.f13416.getObjectVolatile(glVar, j);
                    ne0 ne0Var = il.f7308;
                    if (objectVolatile != ne0Var) {
                        if (objectVolatile == il.f7309) {
                            jk.m6318("Another handler was already registered and successfully invoked");
                            return;
                        } else {
                            l50.m6675(objectVolatile, "Another handler is already registered: ");
                            return;
                        }
                    }
                    ne0 ne0Var2 = il.f7309;
                    do {
                        unsafe = sa2.f13416;
                        if (unsafe.compareAndSwapObject(glVar, f6229, ne0Var, ne0Var2)) {
                            py1Var.invoke(glVar.m5647());
                            return;
                        }
                    } while (unsafe.getObjectVolatile(glVar, j) == ne0Var);
                }
            } else {
                this = glVar;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0090, code lost:
    
        r10.m8468();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0084, code lost:
    
        r10.m6779(r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0097, code lost:
    
        r10 = (i.lp) r10.m4915();
     */
    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m5671(long j, boolean z) {
        int i2 = (int) (j >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        if (i2 == 2) {
            m5652(j & 1152921504606846975L);
            if (z && m5667()) {
                return false;
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(f30.m5276(i2, "unexpected close status: ").toString());
            }
            lp m5652 = m5652(j & 1152921504606846975L);
            Object obj = null;
            loop0: do {
                int i3 = il.f7324 - 1;
                while (true) {
                    if (-1 >= i3) {
                        break;
                    }
                    long j2 = (m5652.f12230 * il.f7324) + i3;
                    while (true) {
                        Object m6783 = m5652.m6783(i3);
                        if (m6783 == il.f7320) {
                            break loop0;
                        }
                        ne0 ne0Var = il.f7319;
                        AtomicLongFieldUpdater atomicLongFieldUpdater = f6224;
                        if (m6783 == ne0Var) {
                            if (j2 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (m5652.m6784(i3, m6783, il.f7314)) {
                                break;
                            }
                        } else if (m6783 != il.f7317 && m6783 != null) {
                            if (!(m6783 instanceof s93) && !(m6783 instanceof t93)) {
                                ne0 ne0Var2 = il.f7322;
                                if (m6783 == ne0Var2 || m6783 == il.f7318) {
                                    break loop0;
                                }
                                if (m6783 != ne0Var2) {
                                    break;
                                }
                            } else {
                                if (j2 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                s93 s93Var = m6783 instanceof t93 ? ((t93) m6783).f13891 : (s93) m6783;
                                if (m5652.m6784(i3, m6783, il.f7314)) {
                                    obj = qk0.m8582(obj, s93Var);
                                    break;
                                }
                            }
                        } else if (m5652.m6784(i3, m6783, il.f7314)) {
                            break;
                        }
                    }
                    i3--;
                }
            } while (m5652 != null);
            if (obj != null) {
                if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        m5661((s93) arrayList.get(size), false);
                    }
                } else {
                    m5661((s93) obj, false);
                }
            }
        }
        return true;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Throwable m5672() {
        Throwable m5647 = m5647();
        return m5647 == null ? new IllegalStateException("Channel was closed") : m5647;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final long m5673() {
        return f6222.get(this) & 1152921504606846975L;
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final void m5674(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        gl glVar = this;
        if (glVar.m5663()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f6223;
            if (atomicLongFieldUpdater.get(glVar) > j) {
                break;
            } else {
                glVar = this;
            }
        }
        int i2 = il.f7326;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6219;
            if (i3 < i2) {
                long j2 = atomicLongFieldUpdater.get(glVar);
                if (j2 == (atomicLongFieldUpdater2.get(glVar) & 4611686018427387903L) && j2 == atomicLongFieldUpdater.get(glVar)) {
                    return;
                } else {
                    i3++;
                }
            } else {
                while (true) {
                    long j3 = atomicLongFieldUpdater2.get(glVar);
                    if (atomicLongFieldUpdater2.compareAndSet(glVar, j3, (j3 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        glVar = this;
                    }
                }
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(glVar);
                    long j5 = atomicLongFieldUpdater2.get(glVar);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(glVar)) {
                        break;
                    }
                    if (!z) {
                        atomicLongFieldUpdater2.compareAndSet(this, j5, 4611686018427387904L + j6);
                    }
                    glVar = this;
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater2.get(glVar);
                    if (atomicLongFieldUpdater2.compareAndSet(glVar, j7, j7 & 4611686018427387903L)) {
                        return;
                    } else {
                        glVar = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0098, code lost:
    
        m5650();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return i.il.f7316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0070, code lost:
    
        m5650();
        r7 = r1.get(r9 << 1);
        r8.m6779(r9, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0084, code lost:
    
        if (r10 != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x002c, code lost:
    
        if (r8.m6784(r9, r0, i.il.f7320) != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r8.m6784(r9, r0, r12) != false) goto L53;
     */
    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5675(lp lpVar, int i2, long j, Object obj) {
        Object m6783 = lpVar.m6783(i2);
        AtomicReferenceArray atomicReferenceArray = lpVar.f9074;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6222;
        if (m6783 == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj != null) {
                }
                return il.f7312;
            }
        } else if (m6783 == il.f7319) {
        }
        while (true) {
            Object m67832 = lpVar.m6783(i2);
            if (m67832 != null && m67832 != il.f7317) {
                if (m67832 != il.f7319) {
                    ne0 ne0Var = il.f7321;
                    if (m67832 == ne0Var || m67832 == il.f7323) {
                        break;
                    }
                    if (m67832 == il.f7314) {
                        break;
                    }
                    if (m67832 != il.f7322 && lpVar.m6784(i2, m67832, il.f7318)) {
                        boolean z = m67832 instanceof t93;
                        if (z) {
                            m67832 = ((t93) m67832).f13891;
                        }
                        if (m5645(m67832)) {
                            lpVar.m6780(i2, il.f7320);
                        } else {
                            lpVar.m6780(i2, ne0Var);
                            lpVar.m8468();
                        }
                    }
                } else if (lpVar.m6784(i2, m67832, il.f7320)) {
                    break;
                }
            } else if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (lpVar.m6784(i2, m67832, il.f7323)) {
                    break;
                }
            } else {
                if (obj == null) {
                    break;
                }
                if (lpVar.m6784(i2, m67832, obj)) {
                    break;
                }
            }
        }
        m5650();
        return il.f7311;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return 4;
     */
    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m5676(lp lpVar, int i2, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object m6783 = lpVar.m6783(i2);
            if (m6783 == null) {
                if (!m5657(j) || z) {
                    if (z) {
                        if (lpVar.m6784(i2, null, il.f7321)) {
                            lpVar.m8468();
                            break;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (lpVar.m6784(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (lpVar.m6784(i2, null, il.f7319)) {
                    return 1;
                }
            } else {
                if (m6783 != il.f7317) {
                    ne0 ne0Var = il.f7313;
                    if (m6783 == ne0Var || m6783 == il.f7323) {
                        lpVar.m6779(i2, null);
                    } else {
                        ne0 ne0Var2 = il.f7314;
                        lpVar.m6779(i2, null);
                        if (m6783 == ne0Var2) {
                            O();
                        } else {
                            if (m6783 instanceof t93) {
                                m6783 = ((t93) m6783).f13891;
                            }
                            if (m5660(m6783, obj)) {
                                lpVar.m6780(i2, il.f7320);
                                return 0;
                            }
                            if (lpVar.f9074.getAndSet((i2 << 1) + 1, ne0Var) != ne0Var) {
                                lpVar.m6778(i2, true);
                            }
                        }
                    }
                    return 5;
                }
                if (lpVar.m6784(i2, m6783, il.f7319)) {
                    return 1;
                }
            }
        }
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final Object m5677(Object obj) {
        lp lpVar;
        int i2;
        gl glVar;
        Object obj2;
        ar1 ar1Var = il.f7319;
        f6220.getClass();
        lp lpVar2 = (lp) sa2.f13416.getObjectVolatile(this, f6228);
        while (true) {
            long andIncrement = f6222.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean m5671 = this.m5671(andIncrement, false);
            int i3 = il.f7324;
            long j2 = i3;
            long j3 = j / j2;
            int i4 = (int) (j % j2);
            if (lpVar2.f12230 != j3) {
                lpVar = this.m5646(j3, lpVar2);
                if (lpVar != null) {
                    glVar = this;
                    i2 = i4;
                } else {
                    if (m5671) {
                        return new ip(this.m5672());
                    }
                    obj2 = obj;
                    lpVar = lpVar2;
                    glVar = this;
                    this = glVar;
                    lpVar2 = lpVar;
                    obj = obj2;
                }
            } else {
                lpVar = lpVar2;
                i2 = i4;
                glVar = this;
            }
            obj2 = obj;
            int m5639 = m5639(glVar, lpVar, i2, obj2, j, ar1Var, m5671);
            zw2 zw2Var = zw2.f17509;
            if (m5639 == 0) {
                lpVar.m4922();
                return zw2Var;
            }
            if (m5639 == 1) {
                return zw2Var;
            }
            if (m5639 == 2) {
                if (m5671) {
                    lpVar.m8468();
                    return new ip(glVar.m5672());
                }
                s93 s93Var = ar1Var instanceof s93 ? (s93) ar1Var : null;
                if (s93Var != null) {
                    s93Var.mo3809(lpVar, i2 + i3);
                }
                glVar.m5649((lpVar.f12230 * j2) + i2);
                return zw2Var;
            }
            if (m5639 == 3) {
                jk.m6318("unexpected");
                return null;
            }
            if (m5639 == 4) {
                if (j < f6224.get(glVar)) {
                    lpVar.m4922();
                }
                return new ip(glVar.m5672());
            }
            if (m5639 == 5) {
                lpVar.m4922();
            }
            this = glVar;
            lpVar2 = lpVar;
            obj = obj2;
        }
    }
}
