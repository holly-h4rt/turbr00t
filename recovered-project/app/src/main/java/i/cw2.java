package i;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class cw2 extends aw2 {

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public final Method f3905;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public final Method f3906;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public final Class f3907;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public final Constructor f3908;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final Method f3909;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public final Method f3910;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final Method f3911;

    public cw2() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            method2 = m4117(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method4 = cls2.getMethod("freeze", null);
            method5 = cls2.getMethod("abortCreation", null);
            method = mo4121(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            "Unable to collect necessary methods for class ".concat(e.getClass().getName());
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f3907 = cls;
        this.f3908 = constructor;
        this.f3905 = method2;
        this.f3906 = method3;
        this.f3910 = method4;
        this.f3911 = method5;
        this.f3909 = method;
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static Method m4117(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    @Override // i.aw2, i.bd3
    /* renamed from: ۥۡ۬ۗ */
    public final Typeface mo3555(Context context, xn0[] xn0VarArr, int i2) {
        Object obj;
        Typeface mo4120;
        boolean z;
        int length = xn0VarArr.length;
        Typeface typeface = null;
        if (length >= 1) {
            try {
                if (this.f3905 != null) {
                    HashMap hashMap = new HashMap();
                    for (xn0 xn0Var : xn0VarArr) {
                        if (xn0Var.f16342 == 0) {
                            Uri uri = xn0Var.f16345;
                            if (!hashMap.containsKey(uri)) {
                                hashMap.put(uri, qe3.m8534(context, uri));
                            }
                        }
                    }
                    Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                    try {
                        obj = this.f3908.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        obj = null;
                    }
                    if (obj != null) {
                        int i3 = 0;
                        boolean z2 = false;
                        while (true) {
                            Method method = this.f3911;
                            if (i3 < length) {
                                xn0 xn0Var2 = xn0VarArr[i3];
                                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(xn0Var2.f16345);
                                if (byteBuffer != null) {
                                    try {
                                        z = ((Boolean) this.f3906.invoke(obj, byteBuffer, Integer.valueOf(xn0Var2.f16344), null, Integer.valueOf(xn0Var2.f16346), Integer.valueOf(xn0Var2.f16343 ? 1 : 0))).booleanValue();
                                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                                        z = false;
                                    }
                                    if (!z) {
                                        method.invoke(obj, null);
                                    }
                                    z2 = true;
                                }
                                i3++;
                                z2 = z2;
                            } else {
                                if (!z2) {
                                    method.invoke(obj, null);
                                }
                                if (m4118(obj) && (mo4120 = mo4120(obj)) != null) {
                                    typeface = Typeface.create(mo4120, i2);
                                }
                            }
                        }
                    }
                } else {
                    xn0 m3766 = bd3.m3766(xn0VarArr, i2);
                    ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(m3766.f16345, "r", null);
                    if (openFileDescriptor != null) {
                        try {
                            Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(m3766.f16346).setItalic(m3766.f16343).build();
                            openFileDescriptor.close();
                            return build;
                        } finally {
                        }
                    }
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return typeface;
    }

    @Override // i.bd3
    /* renamed from: ۦۖۗ */
    public final Typeface mo3780(Context context, Resources resources, int i2, String str, int i3) {
        Object obj;
        if (this.f3905 == null) {
            return super.mo3780(context, resources, i2, str, i3);
        }
        try {
            obj = this.f3908.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        if (m4119(context, obj, str, 0, -1, -1, null)) {
            if (m4118(obj)) {
                return mo4120(obj);
            }
            return null;
        }
        try {
            this.f3911.invoke(obj, null);
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused2) {
            return null;
        }
    }

    @Override // i.aw2, i.bd3
    /* renamed from: ۦۖۜ */
    public final Typeface mo3556(Context context, un0 un0Var, Resources resources, int i2) {
        Object obj;
        if (this.f3905 == null) {
            return super.mo3556(context, un0Var, resources, i2);
        }
        try {
            obj = this.f3908.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        vn0[] vn0VarArr = un0Var.f14754;
        int length = vn0VarArr.length;
        int i3 = 0;
        while (i3 < length) {
            vn0 vn0Var = vn0VarArr[i3];
            String str = vn0Var.f15378;
            int i4 = vn0Var.f15374;
            int i5 = vn0Var.f15377;
            boolean z = vn0Var.f15379;
            FontVariationAxis[] fromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(vn0Var.f15376);
            cw2 cw2Var = this;
            Context context2 = context;
            if (!cw2Var.m4119(context2, obj, str, i4, i5, z ? 1 : 0, fromFontVariationSettings)) {
                try {
                    cw2Var.f3911.invoke(obj, null);
                    return null;
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    return null;
                }
            }
            i3++;
            this = cw2Var;
            context = context2;
        }
        cw2 cw2Var2 = this;
        if (cw2Var2.m4118(obj)) {
            return cw2Var2.mo4120(obj);
        }
        return null;
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public final boolean m4118(Object obj) {
        try {
            return ((Boolean) this.f3910.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public final boolean m4119(Context context, Object obj, String str, int i2, int i3, int i4, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f3905.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public Typeface mo4120(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f3907, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f3909.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public Method mo4121(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
