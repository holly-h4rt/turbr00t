package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ra2 implements s71, Serializable {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final AtomicReferenceFieldUpdater f12839 = AtomicReferenceFieldUpdater.newUpdater(ra2.class, Object.class, "_value");

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ long f12840 = sa2.f13416.objectFieldOffset(ra2.class.getDeclaredField("_value"));
    private volatile Object _value;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public volatile lq0 f12841;

    public ra2(lq0 lq0Var) {
        lq0Var.getClass();
        this.f12841 = lq0Var;
        this._value = p12.f11456;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new a21(getValue());
    }

    @Override // i.s71
    public final Object getValue() {
        ra2 ra2Var;
        Object obj = this._value;
        p12 p12Var = p12.f11456;
        if (obj != p12Var) {
            return obj;
        }
        lq0 lq0Var = this.f12841;
        if (lq0Var != null) {
            Object invoke = lq0Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12839;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = sa2.f13416;
                long j = f12840;
                ra2Var = this;
                if (!unsafe.compareAndSwapObject(ra2Var, j, p12Var, invoke)) {
                    if (unsafe.getObjectVolatile(ra2Var, j) != p12Var) {
                        break;
                    }
                    this = ra2Var;
                } else {
                    ra2Var.f12841 = null;
                    return invoke;
                }
            }
        } else {
            ra2Var = this;
        }
        return ra2Var._value;
    }

    public final String toString() {
        return this._value != p12.f11456 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
