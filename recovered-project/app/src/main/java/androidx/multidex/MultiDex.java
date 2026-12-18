package androidx.multidex;

import dalvik.system.BaseDexClassLoader;
import i.bn1;
import i.en1;
import i.hb1;
import i.vs1;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.StringTokenizer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class MultiDex {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final boolean f1401;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final HashSet f1402 = new HashSet();

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r1 < 1) goto L18;
     */
    static {
        boolean z;
        String property = System.getProperty("java.vm.version");
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ".");
            String nextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
            String nextToken2 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
            if (nextToken != null && nextToken2 != null) {
                try {
                    int parseInt = Integer.parseInt(nextToken);
                    int parseInt2 = Integer.parseInt(nextToken2);
                    z = true;
                    if (parseInt <= 2) {
                        if (parseInt == 2) {
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                f1401 = z;
            }
        }
        z = false;
        f1401 = z;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m2391(File file) {
        file.mkdir();
        if (file.isDirectory()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            file.getPath();
        } else {
            file.getPath();
            parentFile.isDirectory();
            parentFile.isFile();
            parentFile.exists();
            parentFile.canRead();
            parentFile.canWrite();
        }
        hb1.m5790(file.getPath(), "Failed to create directory ");
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m2392(BaseDexClassLoader baseDexClassLoader, File file, ArrayList arrayList) {
        IOException[] iOExceptionArr;
        if (arrayList.isEmpty()) {
            return;
        }
        Object obj = m2395(baseDexClassLoader, "pathList").get(baseDexClassLoader);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList);
        Class<?>[] clsArr = {ArrayList.class, File.class, ArrayList.class};
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                Method declaredMethod = cls.getDeclaredMethod("makeDexElements", clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                Object[] objArr = (Object[]) declaredMethod.invoke(obj, arrayList3, file, arrayList2);
                Field m2395 = m2395(obj, "dexElements");
                Object[] objArr2 = (Object[]) m2395.get(obj);
                Class<?> componentType = objArr2.getClass().getComponentType();
                int length = objArr2.length;
                int length2 = objArr.length;
                Object[] objArr3 = (Object[]) Array.newInstance(componentType, length + length2);
                System.arraycopy(objArr2, 0, objArr3, 0, length);
                System.arraycopy(objArr, 0, objArr3, length, length2);
                m2395.set(obj, objArr3);
                if (arrayList2.size() > 0) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                    }
                    Field m23952 = m2395(obj, "dexElementsSuppressedExceptions");
                    IOException[] iOExceptionArr2 = (IOException[]) m23952.get(obj);
                    if (iOExceptionArr2 == null) {
                        iOExceptionArr = (IOException[]) arrayList2.toArray(new IOException[arrayList2.size()]);
                    } else {
                        int size = arrayList2.size();
                        int length3 = iOExceptionArr2.length;
                        IOException[] iOExceptionArr3 = new IOException[size + length3];
                        arrayList2.toArray(iOExceptionArr3);
                        System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList2.size(), length3);
                        iOExceptionArr = iOExceptionArr3;
                    }
                    m23952.set(obj, iOExceptionArr);
                    IOException iOException = new IOException("I/O exception during makeDexElement");
                    iOException.initCause((Throwable) arrayList2.get(0));
                    throw iOException;
                }
                return;
            } catch (NoSuchMethodException unused) {
            }
        }
        StringBuilder sb = new StringBuilder("Method makeDexElements with parameters ");
        sb.append(Arrays.asList(clsArr));
        Class<?> cls2 = obj.getClass();
        sb.append(" not found in ");
        sb.append(cls2);
        throw new NoSuchMethodException(sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
    
        if ((r3 instanceof dalvik.system.BaseDexClassLoader) == false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063 A[Catch: all -> 0x006d, TRY_ENTER, TRY_LEAVE, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x000b, B:9:0x0014, B:10:0x0018, B:16:0x0022, B:18:0x0029, B:19:0x0039, B:27:0x005c, B:29:0x0063, B:37:0x0065, B:38:0x0068, B:42:0x002d, B:47:0x0069, B:22:0x0047, B:24:0x004b, B:34:0x0053), top: B:3:0x0005, inners: #2, #5 }] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m2393(bn1 bn1Var, File file, File file2) {
        IOException e;
        ClassLoader classLoader;
        File file3;
        File file4;
        en1 en1Var;
        HashSet hashSet = f1402;
        synchronized (hashSet) {
            if (!hashSet.contains(file)) {
                hashSet.add(file);
                System.getProperty("java.vm.version");
                e = null;
                try {
                    classLoader = bn1Var.getClassLoader();
                } catch (RuntimeException unused) {
                }
            }
        }
        if (e != null) {
            throw e;
        }
        file3 = new File(file2, "code_cache");
        try {
            m2391(file3);
        } catch (IOException unused2) {
            file3 = new File(bn1Var.getFilesDir(), "code_cache");
            m2391(file3);
        }
        file4 = new File(file3, "secondary-dexes");
        m2391(file4);
        en1Var = new en1(file, file4);
        try {
            try {
                m2392((BaseDexClassLoader) classLoader, file4, en1Var.m5186(bn1Var, false));
            } catch (IOException unused3) {
                m2392((BaseDexClassLoader) classLoader, file4, en1Var.m5186(bn1Var, true));
            }
            try {
            } catch (IOException e2) {
                e = e2;
            }
            if (e != null) {
            }
        } finally {
            try {
                en1Var.close();
            } catch (IOException unused4) {
            }
        }
        file4 = new File(file3, "secondary-dexes");
        m2391(file4);
        en1Var = new en1(file, file4);
        m2392((BaseDexClassLoader) classLoader, file4, en1Var.m5186(bn1Var, false));
        if (e != null) {
        }
        if (e != null) {
        }
        classLoader = null;
        if (classLoader != null) {
            try {
                m2394(bn1Var);
            } catch (Throwable unused5) {
            }
            file3 = new File(file2, "code_cache");
            m2391(file3);
            file4 = new File(file3, "secondary-dexes");
            m2391(file4);
            en1Var = new en1(file, file4);
            m2392((BaseDexClassLoader) classLoader, file4, en1Var.m5186(bn1Var, false));
            if (e != null) {
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m2394(bn1 bn1Var) {
        File file = new File(bn1Var.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            file.getPath();
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    file2.getPath();
                    file2.length();
                    file2.delete();
                    file2.getPath();
                }
                file.delete();
            }
            file.getPath();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static Field m2395(Object obj, String str) {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        StringBuilder m9758 = vs1.m9758("Field ", str, " not found in ");
        m9758.append(obj.getClass());
        throw new NoSuchFieldException(m9758.toString());
    }
}
