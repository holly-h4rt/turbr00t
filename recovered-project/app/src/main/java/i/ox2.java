package i;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ox2 extends px2 {
    @Override // i.px2
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean mo7984() {
        if (super.mo7984()) {
            try {
                Class<?> cls = this.f11893.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                qx2.m8740(th);
            }
        }
        return false;
    }

    @Override // i.px2
    /* renamed from: ۦۖۖ */
    public final boolean mo7610() {
        Unsafe unsafe = this.f11893;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (qx2.m8737() != null) {
                    Class<?> cls3 = this.f11893.getClass();
                    cls3.getMethod("getByte", cls2);
                    cls3.getMethod("putByte", cls2, Byte.TYPE);
                    cls3.getMethod("getInt", cls2);
                    cls3.getMethod("putInt", cls2, Integer.TYPE);
                    cls3.getMethod("getLong", cls2);
                    cls3.getMethod("putLong", cls2, cls2);
                    cls3.getMethod("copyMemory", cls2, cls2, cls2);
                    cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                    return true;
                }
            } catch (Throwable th) {
                qx2.m8740(th);
            }
        }
        return false;
    }

    @Override // i.px2
    /* renamed from: ۦۖۘ */
    public final void mo7611(Object obj, long j, float f) {
        this.f11893.putFloat(obj, j, f);
    }

    @Override // i.px2
    /* renamed from: ۦۖۚ */
    public final void mo7612(Object obj, long j, byte b) {
        this.f11893.putByte(obj, j, b);
    }

    @Override // i.px2
    /* renamed from: ۦۖۛ */
    public final void mo7613(Object obj, long j, double d) {
        this.f11893.putDouble(obj, j, d);
    }

    @Override // i.px2
    /* renamed from: ۦۖ۠ */
    public final float mo7614(long j, Object obj) {
        return this.f11893.getFloat(obj, j);
    }

    @Override // i.px2
    /* renamed from: ۦۖۢ */
    public final double mo7615(long j, Object obj) {
        return this.f11893.getDouble(obj, j);
    }

    @Override // i.px2
    /* renamed from: ۦۖۥ */
    public final void mo7616(Object obj, long j, boolean z) {
        this.f11893.putBoolean(obj, j, z);
    }

    @Override // i.px2
    /* renamed from: ۦۖ۬ */
    public final boolean mo7617(long j, Object obj) {
        return this.f11893.getBoolean(obj, j);
    }
}
