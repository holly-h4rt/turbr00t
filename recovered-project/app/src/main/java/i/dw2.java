package i;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dw2 extends cw2 {
    @Override // i.cw2
    /* renamed from: ۦۘۙ */
    public final Typeface mo4120(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f3907, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f3909.invoke(null, newInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            jw0.m6359(e);
            return null;
        }
    }

    @Override // i.cw2
    /* renamed from: ۦۙ۫ */
    public final Method mo4121(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
