package i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class jz1 implements Cloneable {
    public static final HashMap O;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final bu0 f8052 = new bu0(5, 0);

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final hq f8053 = new hq(23);

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final Class[] f8054;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static final HashMap f8055;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final Class[] f8056;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final Class[] f8057;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Class f8058;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public m71 f8059;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ReentrantReadWriteLock f8060;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f8061;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public zy1 f8062;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Method f8063;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Method f8064;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public Object f8065;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Object[] f8066;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public tv2 f8067;

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        f8056 = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        f8057 = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        f8054 = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        O = new HashMap();
        f8055 = new HashMap();
    }

    public jz1(zy1 zy1Var) {
        this.f8064 = null;
        this.f8063 = null;
        this.f8059 = null;
        this.f8060 = new ReentrantReadWriteLock();
        this.f8066 = new Object[1];
        this.f8062 = zy1Var;
        if (zy1Var != null) {
            this.f8061 = zy1Var.f17519;
        }
    }

    public jz1(String str) {
        this.f8064 = null;
        this.f8063 = null;
        this.f8059 = null;
        this.f8060 = new ReentrantReadWriteLock();
        this.f8066 = new Object[1];
        this.f8061 = str;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [i.hl0, i.m71] */
    /* JADX WARN: Type inference failed for: r8v2, types: [i.jz1, i.hz1] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static jz1 m6383(String str, l71... l71VarArr) {
        m71 m71Var;
        int length = l71VarArr.length;
        boolean z = false;
        boolean z2 = false;
        for (l71 l71Var : l71VarArr) {
            if (l71Var != null) {
                z = true;
            } else {
                z2 = true;
            }
        }
        if (!z || z2) {
            m71Var = new m71(l71VarArr);
        } else {
            l71[] l71VarArr2 = new l71[length];
            for (int i2 = 0; i2 < length; i2++) {
                l71VarArr2[i2] = l71VarArr[i2];
            }
            ?? m71Var2 = new m71(l71VarArr2);
            m71Var2.f6720 = true;
            m71Var = m71Var2;
        }
        if (m71Var instanceof o21) {
            jz1 jz1Var = new jz1(str);
            jz1Var.f8058 = Integer.TYPE;
            jz1Var.f8059 = (o21) m71Var;
            return jz1Var;
        }
        if (!(m71Var instanceof hl0)) {
            jz1 jz1Var2 = new jz1(str);
            jz1Var2.f8059 = m71Var;
            jz1Var2.f8058 = l71VarArr[0].f8851;
            return jz1Var2;
        }
        hl0 hl0Var = (hl0) m71Var;
        ?? jz1Var3 = new jz1(str);
        jz1Var3.f8058 = Float.TYPE;
        jz1Var3.f8059 = hl0Var;
        jz1Var3.f6939 = hl0Var;
        return jz1Var3;
    }

    public final String toString() {
        return this.f8061 + ": " + this.f8059.toString();
    }

    /* renamed from: ۦۖۡ */
    public void mo5959(Object obj) {
        Object[] objArr = this.f8066;
        zy1 zy1Var = this.f8062;
        if (zy1Var != null) {
            zy1Var.mo3559(obj, mo5964());
        }
        if (this.f8064 != null) {
            try {
                objArr[0] = mo5964();
                this.f8064.invoke(obj, objArr);
            } catch (IllegalAccessException | InvocationTargetException e) {
                e.toString();
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Method m6384(Class cls, String str, Class cls2) {
        String str2 = this.f8061;
        int i2 = 0;
        if (str2 != null && str2.length() != 0) {
            str = str + Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
        }
        Method method = null;
        if (cls2 != null) {
            Class[] clsArr = this.f8058.equals(Float.class) ? f8056 : this.f8058.equals(Integer.class) ? f8057 : this.f8058.equals(Double.class) ? f8054 : new Class[]{this.f8058};
            int length = clsArr.length;
            while (true) {
                if (i2 >= length) {
                    Objects.toString(this.f8058);
                    break;
                }
                Class cls3 = clsArr[i2];
                Class<?>[] clsArr2 = {cls3};
                try {
                    try {
                        method = cls.getMethod(str, clsArr2);
                        this.f8058 = cls3;
                        break;
                    } catch (NoSuchMethodException unused) {
                        i2++;
                    }
                } catch (NoSuchMethodException unused2) {
                    method = cls.getDeclaredMethod(str, clsArr2);
                    method.setAccessible(true);
                    this.f8058 = cls3;
                    break;
                }
            }
        } else {
            try {
                return cls.getMethod(str, null);
            } catch (NoSuchMethodException e) {
                try {
                    method = cls.getDeclaredMethod(str, null);
                    method.setAccessible(true);
                } catch (NoSuchMethodException unused3) {
                    e.toString();
                }
            }
        }
        return method;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final Method m6385(Class cls, HashMap hashMap, String str, Class cls2) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f8060;
        try {
            reentrantReadWriteLock.writeLock().lock();
            HashMap hashMap2 = (HashMap) hashMap.get(cls);
            Method method = hashMap2 != null ? (Method) hashMap2.get(this.f8061) : null;
            if (method == null) {
                method = m6384(cls, str, cls2);
                if (hashMap2 == null) {
                    hashMap2 = new HashMap();
                    hashMap.put(cls, hashMap2);
                }
                hashMap2.put(this.f8061, method);
            }
            return method;
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [i.hl0, i.m71] */
    /* renamed from: ۦۖۦ */
    public void mo5960(float... fArr) {
        Class cls = Float.TYPE;
        this.f8058 = cls;
        int length = fArr.length;
        l71[] l71VarArr = new l71[Math.max(length, 2)];
        if (length == 1) {
            l71 l71Var = new l71();
            l71Var.f8850 = 0.0f;
            l71Var.f8851 = cls;
            l71VarArr[0] = l71Var;
            l71VarArr[1] = new l71(1.0f, fArr[0]);
        } else {
            l71VarArr[0] = new l71(0.0f, fArr[0]);
            for (int i2 = 1; i2 < length; i2++) {
                l71VarArr[i2] = new l71(i2 / (length - 1), fArr[i2]);
            }
        }
        ?? m71Var = new m71(l71VarArr);
        m71Var.f6720 = true;
        this.f8059 = m71Var;
    }

    /* renamed from: ۦۖۧ */
    public void mo5961(Class cls) {
        this.f8064 = m6385(cls, O, "set", this.f8058);
    }

    @Override // 
    /* renamed from: ۦۖۨ, reason: merged with bridge method [inline-methods] */
    public jz1 clone() {
        try {
            jz1 jz1Var = (jz1) super.clone();
            jz1Var.f8061 = this.f8061;
            jz1Var.f8062 = this.f8062;
            jz1Var.f8059 = this.f8059.mo5855();
            jz1Var.f8067 = this.f8067;
            return jz1Var;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* renamed from: ۦۖ۫ */
    public void mo5963(float f) {
        this.f8065 = this.f8059.mo5852(f);
    }

    /* renamed from: ۦۖ۬ */
    public Object mo5964() {
        return this.f8065;
    }
}
