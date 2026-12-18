package i;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nb1 {
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReferenceArray f10181;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f10182;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f10183;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f10184;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f10177 = AtomicReferenceFieldUpdater.newUpdater(nb1.class, Object.class, "_next$volatile");

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final /* synthetic */ long f10180 = sa2.f13416.objectFieldOffset(nb1.class.getDeclaredField("_next$volatile"));

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f10178 = AtomicLongFieldUpdater.newUpdater(nb1.class, "_state$volatile");

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final ne0 f10179 = new ne0("REMOVE_FROZEN", 6);

    public nb1(int i2, boolean z) {
        this.f10183 = i2;
        this.f10182 = z;
        int i3 = i2 - 1;
        this.f10184 = i3;
        this.f10181 = new AtomicReferenceArray(i2);
        if (i3 > 1073741823 || (i2 & i3) != 0) {
            jk.m6318("Check failed.");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return r15;
     */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7521() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f10178;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) == 0) {
                int i2 = (int) (j & 1073741823);
                int i3 = this.f10184;
                int i4 = ((int) ((1152921503533105152L & j) >> 30)) & i3;
                int i5 = i3 & i2;
                if (i4 == i5) {
                    break;
                }
                AtomicReferenceArray atomicReferenceArray = this.f10181;
                Object obj = atomicReferenceArray.get(i5);
                boolean z = this.f10182;
                if (obj != null) {
                    if (obj instanceof mb1) {
                        break;
                    }
                    long j2 = (i2 + 1) & 1073741823;
                    if (atomicLongFieldUpdater.compareAndSet(this, j, (j & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i5, null);
                        break;
                    }
                    if (z) {
                        nb1 nb1Var = this;
                        while (true) {
                            long j3 = atomicLongFieldUpdater.get(nb1Var);
                            int i6 = (int) (j3 & 1073741823);
                            if ((j3 & 1152921504606846976L) != 0) {
                                nb1Var = nb1Var.m7522();
                            } else {
                                nb1 nb1Var2 = nb1Var;
                                if (f10178.compareAndSet(nb1Var2, j3, (j3 & (-1073741824)) | j2)) {
                                    nb1Var2.f10181.set(i6 & nb1Var2.f10184, null);
                                    nb1Var = null;
                                } else {
                                    nb1Var = nb1Var2;
                                }
                            }
                            if (nb1Var == null) {
                                break;
                            }
                        }
                    }
                } else if (z) {
                    break;
                }
            } else {
                return f10179;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final nb1 m7522() {
        long j;
        nb1 nb1Var;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f10178;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                nb1Var = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            nb1Var = this;
            if (atomicLongFieldUpdater.compareAndSet(nb1Var, j, j2)) {
                j = j2;
                break;
            }
            this = nb1Var;
        }
        return nb1Var.m7523(j);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final nb1 m7523(long j) {
        nb1 nb1Var;
        while (true) {
            f10177.getClass();
            Unsafe unsafe = sa2.f13416;
            long j2 = f10180;
            nb1 nb1Var2 = (nb1) unsafe.getObjectVolatile(this, j2);
            if (nb1Var2 != null) {
                return nb1Var2;
            }
            nb1 nb1Var3 = new nb1(this.f10183 << 1, this.f10182);
            int i2 = (int) (1073741823 & j);
            int i3 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i4 = this.f10184;
                int i5 = i2 & i4;
                if (i5 == (i4 & i3)) {
                    break;
                }
                Object obj = this.f10181.get(i5);
                if (obj == null) {
                    obj = new mb1(i2);
                }
                nb1Var3.f10181.set(nb1Var3.f10184 & i2, obj);
                i2++;
            }
            f10178.set(nb1Var3, (-1152921504606846977L) & j);
            while (true) {
                Unsafe unsafe2 = sa2.f13416;
                nb1Var = this;
                if (!unsafe2.compareAndSwapObject(nb1Var, f10180, (Object) null, nb1Var3) && unsafe2.getObjectVolatile(nb1Var, j2) == null) {
                    this = nb1Var;
                }
            }
            this = nb1Var;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m7524(Object obj) {
        nb1 nb1Var;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f10178;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) == 0) {
                int i2 = (int) (1073741823 & j);
                int i3 = (int) ((1152921503533105152L & j) >> 30);
                int i4 = this.f10184;
                if (((i3 + 2) & i4) == (i2 & i4)) {
                    break;
                }
                boolean z = this.f10182;
                AtomicReferenceArray atomicReferenceArray = this.f10181;
                if (!z && atomicReferenceArray.get(i3 & i4) != null) {
                    int i5 = this.f10183;
                    if (i5 < 1024 || ((i3 - i2) & 1073741823) > (i5 >> 1)) {
                        break;
                    }
                    nb1Var = this;
                } else {
                    nb1Var = this;
                    if (atomicLongFieldUpdater.compareAndSet(nb1Var, j, ((-1152921503533105153L) & j) | (((i3 + 1) & 1073741823) << 30))) {
                        atomicReferenceArray.set(i4 & i3, obj);
                        nb1 nb1Var2 = nb1Var;
                        while ((atomicLongFieldUpdater.get(nb1Var2) & 1152921504606846976L) != 0) {
                            nb1Var2 = nb1Var2.m7522();
                            AtomicReferenceArray atomicReferenceArray2 = nb1Var2.f10181;
                            int i6 = nb1Var2.f10184 & i3;
                            Object obj2 = atomicReferenceArray2.get(i6);
                            if ((obj2 instanceof mb1) && ((mb1) obj2).f9542 == i3) {
                                atomicReferenceArray2.set(i6, obj);
                            } else {
                                nb1Var2 = null;
                            }
                            if (nb1Var2 == null) {
                                break;
                            }
                        }
                        return 0;
                    }
                }
                this = nb1Var;
            } else if ((j & 2305843009213693952L) != 0) {
                return 2;
            }
        }
        return 1;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m7525() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f10178;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            nb1 nb1Var = this;
            if (atomicLongFieldUpdater.compareAndSet(nb1Var, j, 2305843009213693952L | j)) {
                return true;
            }
            this = nb1Var;
        }
    }
}
