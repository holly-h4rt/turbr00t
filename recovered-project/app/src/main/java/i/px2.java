package i;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class px2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Unsafe f11893;

    public px2(Unsafe unsafe) {
        this.f11893 = unsafe;
    }

    /* renamed from: ۥۡ۬ۗ */
    public boolean mo7984() {
        Unsafe unsafe = this.f11893;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                qx2.m8740(th);
            }
        }
        return false;
    }

    /* renamed from: ۦۖۖ */
    public abstract boolean mo7610();

    /* renamed from: ۦۖۘ */
    public abstract void mo7611(Object obj, long j, float f);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m8273(Object obj, long j, int i2) {
        this.f11893.putInt(obj, j, i2);
    }

    /* renamed from: ۦۖۚ */
    public abstract void mo7612(Object obj, long j, byte b);

    /* renamed from: ۦۖۛ */
    public abstract void mo7613(Object obj, long j, double d);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m8274(Object obj, long j, Object obj2) {
        this.f11893.putObject(obj, j, obj2);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m8275(Object obj, long j, long j2) {
        this.f11893.putLong(obj, j, j2);
    }

    /* renamed from: ۦۖ۠ */
    public abstract float mo7614(long j, Object obj);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m8276(long j, Object obj) {
        return this.f11893.getInt(obj, j);
    }

    /* renamed from: ۦۖۢ */
    public abstract double mo7615(long j, Object obj);

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final long m8277(Field field) {
        return this.f11893.objectFieldOffset(field);
    }

    /* renamed from: ۦۖۥ */
    public abstract void mo7616(Object obj, long j, boolean z);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final long m8278(long j, Object obj) {
        return this.f11893.getLong(obj, j);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Object m8279(long j, Object obj) {
        return this.f11893.getObject(obj, j);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m8280(Class cls) {
        return this.f11893.arrayIndexScale(cls);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m8281(Class cls) {
        return this.f11893.arrayBaseOffset(cls);
    }

    /* renamed from: ۦۖ۬ */
    public abstract boolean mo7617(long j, Object obj);
}
