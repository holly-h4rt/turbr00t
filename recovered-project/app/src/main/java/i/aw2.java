package i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class aw2 extends bd3 {

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static Class f2878;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static Constructor f2879;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static boolean f2880;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static Method f2881;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static Method f2882;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static void m3553() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f2880) {
            return;
        }
        f2880 = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        f2879 = constructor;
        f2878 = cls;
        f2881 = method2;
        f2882 = method;
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static boolean m3554(Object obj, String str, int i2, boolean z) {
        m3553();
        try {
            return ((Boolean) f2881.invoke(obj, str, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            jw0.m6359(e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // i.bd3
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Typeface mo3555(Context context, xn0[] xn0VarArr, int i2) {
        File file;
        File m8508;
        Typeface createFromFile;
        String readlink;
        if (xn0VarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(bd3.m3766(xn0VarArr, i2).f16345, "r", null);
            if (openFileDescriptor == null) {
                if (openFileDescriptor == null) {
                    return null;
                }
                openFileDescriptor.close();
                return null;
            }
            try {
                try {
                    readlink = Os.readlink("/proc/self/fd/" + openFileDescriptor.getFd());
                } finally {
                }
            } catch (ErrnoException unused) {
            }
            try {
                if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                    file = new File(readlink);
                    if (file == null && file.canRead()) {
                        Typeface createFromFile2 = Typeface.createFromFile(file);
                        openFileDescriptor.close();
                        return createFromFile2;
                    }
                    FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                    m8508 = qe3.m8508(context);
                    if (m8508 != null) {
                        try {
                        } catch (RuntimeException unused2) {
                        } catch (Throwable th) {
                            m8508.delete();
                            throw th;
                        }
                        if (qe3.m8491(fileInputStream, m8508)) {
                            createFromFile = Typeface.createFromFile(m8508.getPath());
                            m8508.delete();
                            fileInputStream.close();
                            openFileDescriptor.close();
                            return createFromFile;
                        }
                        m8508.delete();
                    }
                    createFromFile = null;
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return createFromFile;
                }
                m8508 = qe3.m8508(context);
                if (m8508 != null) {
                }
                createFromFile = null;
                fileInputStream.close();
                openFileDescriptor.close();
                return createFromFile;
            } finally {
            }
            file = null;
            if (file == null) {
            }
            FileInputStream fileInputStream2 = new FileInputStream(openFileDescriptor.getFileDescriptor());
        } catch (IOException unused3) {
            return null;
        }
    }

    @Override // i.bd3
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Typeface mo3556(Context context, un0 un0Var, Resources resources, int i2) {
        m3553();
        try {
            Object newInstance = f2879.newInstance(null);
            for (vn0 vn0Var : un0Var.f14754) {
                File m8508 = qe3.m8508(context);
                if (m8508 == null) {
                    return null;
                }
                try {
                    if (qe3.m8487(m8508, resources, vn0Var.f15375) && m3554(newInstance, m8508.getPath(), vn0Var.f15377, vn0Var.f15379)) {
                        m8508.delete();
                    }
                } catch (RuntimeException unused) {
                } catch (Throwable th) {
                    m8508.delete();
                    throw th;
                }
                m8508.delete();
                return null;
            }
            m3553();
            Object newInstance2 = Array.newInstance((Class<?>) f2878, 1);
            Array.set(newInstance2, 0, newInstance);
            return (Typeface) f2882.invoke(null, newInstance2);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            jw0.m6359(e);
            return null;
        }
    }
}
