package i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bw2 extends bd3 {

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static final Class f3473;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static final Constructor f3474;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static final Method f3475;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static final Method f3476;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            method2 = null;
        }
        f3474 = constructor;
        f3473 = cls;
        f3475 = method2;
        f3476 = method;
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static Typeface m3867(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) f3473, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f3476.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static boolean m3868(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z) {
        try {
            return ((Boolean) f3475.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Override // i.bd3
    /* renamed from: ۥۡ۬ۗ */
    public final Typeface mo3555(Context context, xn0[] xn0VarArr, int i2) {
        Object obj;
        try {
            obj = f3474.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        df2 df2Var = new df2(0);
        for (xn0 xn0Var : xn0VarArr) {
            Uri uri = xn0Var.f16345;
            ByteBuffer byteBuffer = (ByteBuffer) df2Var.get(uri);
            if (byteBuffer == null) {
                byteBuffer = qe3.m8534(context, uri);
                df2Var.put(uri, byteBuffer);
            }
            if (byteBuffer == null || !m3868(obj, byteBuffer, xn0Var.f16344, xn0Var.f16346, xn0Var.f16343)) {
                return null;
            }
        }
        Typeface m3867 = m3867(obj);
        if (m3867 != null) {
            return Typeface.create(m3867, i2);
        }
        return null;
    }

    @Override // i.bd3
    /* renamed from: ۦۖۜ */
    public final Typeface mo3556(Context context, un0 un0Var, Resources resources, int i2) {
        Object obj;
        MappedByteBuffer mappedByteBuffer;
        try {
            obj = f3474.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        for (vn0 vn0Var : un0Var.f14754) {
            int i3 = vn0Var.f15375;
            File m8508 = qe3.m8508(context);
            if (m8508 != null) {
                try {
                    if (qe3.m8487(m8508, resources, i3)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(m8508);
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                mappedByteBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                            } finally {
                                break;
                            }
                        } catch (IOException unused2) {
                            mappedByteBuffer = null;
                        }
                        if (mappedByteBuffer == null && m3868(obj, mappedByteBuffer, vn0Var.f15374, vn0Var.f15377, vn0Var.f15379)) {
                        }
                    }
                } finally {
                    m8508.delete();
                }
            }
            mappedByteBuffer = null;
            return mappedByteBuffer == null ? null : null;
        }
        return m3867(obj);
    }
}
