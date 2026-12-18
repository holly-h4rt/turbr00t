package i;

import android.app.Activity;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class s2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final Method f13271;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final Method f13272;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Method f13273;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final Handler f13274 = new Handler(Looper.getMainLooper());

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Field f13275;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Class f13276;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Field f13277;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        Class<?> cls;
        Field field;
        Field field2;
        Method declaredMethod;
        Class cls2;
        Method declaredMethod2;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f13276 = cls;
        try {
            field = Activity.class.getDeclaredField("mMainThread");
            field.setAccessible(true);
        } catch (Throwable unused2) {
            field = null;
        }
        f13275 = field;
        try {
            field2 = Activity.class.getDeclaredField("mToken");
            field2.setAccessible(true);
        } catch (Throwable unused3) {
            field2 = null;
        }
        f13277 = field2;
        Class cls3 = f13276;
        Class cls4 = Boolean.TYPE;
        if (cls3 != null) {
            try {
                declaredMethod = cls3.getDeclaredMethod("performStopActivity", IBinder.class, cls4, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
            }
            f13273 = declaredMethod;
            cls2 = f13276;
            if (cls2 != null) {
                try {
                    declaredMethod2 = cls2.getDeclaredMethod("performStopActivity", IBinder.class, cls4);
                    declaredMethod2.setAccessible(true);
                } catch (Throwable unused5) {
                }
                f13271 = declaredMethod2;
                f13272 = null;
            }
            declaredMethod2 = null;
            f13271 = declaredMethod2;
            f13272 = null;
        }
        declaredMethod = null;
        f13273 = declaredMethod;
        cls2 = f13276;
        if (cls2 != null) {
        }
        declaredMethod2 = null;
        f13271 = declaredMethod2;
        f13272 = null;
    }
}
