package i;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h51 implements t11 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ long f6471;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ long f6472;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6474;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final yp1 f6476;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6473 = AtomicIntegerFieldUpdater.newUpdater(h51.class, "_isCompleting$volatile");

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6475 = AtomicReferenceFieldUpdater.newUpdater(h51.class, Object.class, "_rootCause$volatile");

    static {
        Unsafe unsafe = sa2.f13416;
        f6472 = unsafe.objectFieldOffset(h51.class.getDeclaredField("_rootCause$volatile"));
        f6474 = AtomicReferenceFieldUpdater.newUpdater(h51.class, Object.class, "_exceptionsHolder$volatile");
        f6471 = unsafe.objectFieldOffset(h51.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public h51(yp1 yp1Var, Throwable th) {
        this.f6476 = yp1Var;
        this._rootCause$volatile = th;
    }

    @Override // i.t11
    public final boolean isActive() {
        return m5725() == null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finishing[cancelling=");
        sb.append(m5723());
        sb.append(", completing=");
        sb.append(f6473.get(this) == 1);
        sb.append(", rootCause=");
        sb.append(m5725());
        sb.append(", exceptions=");
        sb.append(m5729());
        sb.append(", list=");
        sb.append(this.f6476);
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m5723() {
        return m5725() != null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ArrayList m5724(Throwable th) {
        ArrayList arrayList;
        Object m5729 = m5729();
        if (m5729 == null) {
            arrayList = new ArrayList(4);
        } else if (m5729 instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(m5729);
            arrayList = arrayList2;
        } else {
            if (!(m5729 instanceof ArrayList)) {
                l50.m6675(m5729, "State is ");
                return null;
            }
            arrayList = (ArrayList) m5729;
        }
        Throwable m5725 = m5725();
        if (m5725 != null) {
            arrayList.add(0, m5725);
        }
        if (th != null && !th.equals(m5725)) {
            arrayList.add(th);
        }
        m5726(b23.f2965);
        return arrayList;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Throwable m5725() {
        f6475.getClass();
        return (Throwable) sa2.f13416.getObjectVolatile(this, f6472);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m5726(Object obj) {
        f6474.getClass();
        sa2.f13416.putObjectVolatile(this, f6471, obj);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m5727(Throwable th) {
        f6475.getClass();
        sa2.f13416.putObjectVolatile(this, f6472, th);
    }

    @Override // i.t11
    /* renamed from: ۦۖۨ */
    public final yp1 mo4758() {
        return this.f6476;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5728(Throwable th) {
        Throwable m5725 = m5725();
        if (m5725 == null) {
            m5727(th);
            return;
        }
        if (th != m5725) {
            Object m5729 = m5729();
            if (m5729 == null) {
                m5726(th);
                return;
            }
            if (!(m5729 instanceof Throwable)) {
                if (m5729 instanceof ArrayList) {
                    ((ArrayList) m5729).add(th);
                    return;
                } else {
                    l50.m6675(m5729, "State is ");
                    return;
                }
            }
            if (th != m5729) {
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(m5729);
                arrayList.add(th);
                m5726(arrayList);
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object m5729() {
        f6474.getClass();
        return sa2.f13416.getObjectVolatile(this, f6471);
    }
}
