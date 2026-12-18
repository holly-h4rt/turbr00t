package i;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class qx2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final boolean f12573;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final long f12574;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final boolean f12575;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final boolean f12576;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Class f12577;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Unsafe f12578;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final px2 f12579;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    static {
        px2 px2Var;
        Field m8737;
        Unsafe m8735 = m8735();
        f12578 = m8735;
        f12577 = u5.f14444;
        boolean m8738 = m8738(Long.TYPE);
        boolean m87382 = m8738(Integer.TYPE);
        char c = 1;
        int i2 = 0;
        if (m8735 != null) {
            if (!u5.m9447()) {
                px2Var = new px2(m8735);
            } else if (m8738) {
                px2Var = new nx2(m8735, c == true ? 1 : 0);
            } else if (m87382) {
                px2Var = new nx2(m8735, i2);
            }
            f12579 = px2Var;
            f12575 = px2Var != null ? false : px2Var.mo7610();
            f12573 = px2Var != null ? false : px2Var.mo7984();
            f12574 = m8732(byte[].class);
            m8732(boolean[].class);
            m8733(boolean[].class);
            m8732(int[].class);
            m8733(int[].class);
            m8732(long[].class);
            m8733(long[].class);
            m8732(float[].class);
            m8733(float[].class);
            m8732(double[].class);
            m8733(double[].class);
            m8732(Object[].class);
            m8733(Object[].class);
            m8737 = m8737();
            if (m8737 != null && px2Var != null) {
                px2Var.m8277(m8737);
            }
            f12576 = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
        }
        px2Var = null;
        f12579 = px2Var;
        f12575 = px2Var != null ? false : px2Var.mo7610();
        f12573 = px2Var != null ? false : px2Var.mo7984();
        f12574 = m8732(byte[].class);
        m8732(boolean[].class);
        m8733(boolean[].class);
        m8732(int[].class);
        m8733(int[].class);
        m8732(long[].class);
        m8733(long[].class);
        m8732(float[].class);
        m8733(float[].class);
        m8732(double[].class);
        m8733(double[].class);
        m8732(Object[].class);
        m8733(Object[].class);
        m8737 = m8737();
        if (m8737 != null) {
            px2Var.m8277(m8737);
        }
        f12576 = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m8727(Object obj, long j, int i2) {
        f12579.m8273(obj, j, i2);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m8728(Object obj, long j, long j2) {
        f12579.m8275(obj, j, j2);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m8729(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int m8276 = f12579.m8276(j2, obj);
        int i2 = ((~((int) j)) & 3) << 3;
        m8727(obj, j2, ((b & 255) << i2) | (m8276 & (~(255 << i2))));
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m8730(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i2 = (((int) j) & 3) << 3;
        m8727(obj, j2, ((b & 255) << i2) | (f12579.m8276(j2, obj) & (~(255 << i2))));
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m8731(Object obj, long j, Object obj2) {
        f12579.m8274(obj, j, obj2);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static int m8732(Class cls) {
        if (f12573) {
            return f12579.m8281(cls);
        }
        return -1;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m8733(Class cls) {
        if (f12573) {
            f12579.m8280(cls);
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static Object m8734(Class cls) {
        try {
            return f12578.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static Unsafe m8735() {
        try {
            return (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m8736(byte[] bArr, long j, byte b) {
        f12579.mo7612(bArr, f12574 + j, b);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static Field m8737() {
        Field field;
        Field field2;
        Field field3 = null;
        if (u5.m9447()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field != null && field.getType() == Long.TYPE) {
            field3 = field;
        }
        return field3;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static boolean m8738(Class cls) {
        if (u5.m9447()) {
            try {
                Class cls2 = f12577;
                Class cls3 = Boolean.TYPE;
                cls2.getMethod("peekLong", cls, cls3);
                cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
                Class cls4 = Integer.TYPE;
                cls2.getMethod("pokeInt", cls, cls4, cls3);
                cls2.getMethod("peekInt", cls, cls3);
                cls2.getMethod("pokeByte", cls, Byte.TYPE);
                cls2.getMethod("peekByte", cls);
                cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
                cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m8739(long j, Object obj) {
        return ((byte) ((f12579.m8276((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8740(Throwable th) {
        Logger logger = Logger.getLogger(qx2.class.getName());
        Level level = Level.WARNING;
        Objects.toString(th);
        logger.getClass();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m8741(long j, Object obj) {
        return ((byte) ((f12579.m8276((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }
}
