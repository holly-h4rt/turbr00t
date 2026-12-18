package i;

import androidx.fragment.app.Fragment;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class oo0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final df2 f10830 = new df2(0);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static Class m7741(ClassLoader classLoader, String str) {
        df2 df2Var = f10830;
        df2 df2Var2 = (df2) df2Var.get(classLoader);
        if (df2Var2 == null) {
            df2Var2 = new df2(0);
            df2Var.put(classLoader, df2Var2);
        }
        Class cls = (Class) df2Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        df2Var2.put(str, cls2);
        return cls2;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static Class m7742(ClassLoader classLoader, String str) {
        try {
            return m7741(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(f30.m5288("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(f30.m5288("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public abstract Fragment mo7743(String str);
}
