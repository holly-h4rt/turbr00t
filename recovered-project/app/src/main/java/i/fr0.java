package i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class fr0 extends e0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, fr0> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected ax2 unknownFields;

    public fr0() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ax2.f2893;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static Object m5431(Method method, fr0 fr0Var, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(fr0Var, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            jk.m6320(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            if (e instanceof Error) {
                throw ((Error) e);
            }
            str = "Unexpected exception thrown by generated accessor method.";
            jk.m6320(str, e);
            return null;
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final boolean m5432(fr0 fr0Var, boolean z) {
        byte byteValue = ((Byte) fr0Var.mo5439(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        oz1 oz1Var = oz1.f11418;
        oz1Var.getClass();
        boolean mo8623 = oz1Var.m8018(fr0Var.getClass()).mo8623(fr0Var);
        if (!z) {
            return mo8623;
        }
        fr0Var.mo5439(2);
        return mo8623;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static fr0 m5433(Class cls) {
        fr0 fr0Var = defaultInstanceMap.get(cls);
        if (fr0Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                fr0Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                ab2.m3400("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (fr0Var == null) {
            fr0Var = (fr0) ((fr0) qx2.m8734(cls)).mo5439(6);
            if (fr0Var == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, fr0Var);
        }
        return fr0Var;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m5434(Class cls, fr0 fr0Var) {
        fr0Var.m5438();
        defaultInstanceMap.put(cls, fr0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        oz1 oz1Var = oz1.f11418;
        oz1Var.getClass();
        return oz1Var.m8018(getClass()).mo8628(this, (fr0) obj);
    }

    public final int hashCode() {
        if (m5437()) {
            oz1 oz1Var = oz1.f11418;
            oz1Var.getClass();
            return oz1Var.m8018(getClass()).mo8622(this);
        }
        int i2 = this.memoizedHashCode;
        if (i2 == 0) {
            oz1 oz1Var2 = oz1.f11418;
            oz1Var2.getClass();
            i2 = oz1Var2.m8018(getClass()).mo8622(this);
            this.memoizedHashCode = i2;
        }
        return i2;
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = pl1.f11738;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        pl1.m8224(this, sb, 0);
        return sb.toString();
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m5435(int i2) {
        if (i2 < 0) {
            jk.m6318(f30.m5276(i2, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i2 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final fr0 m5436() {
        return (fr0) mo5439(4);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m5437() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m5438() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // i.e0
    /* renamed from: ۦۖۨ */
    public final void mo5013(hr hrVar) {
        oz1 oz1Var = oz1.f11418;
        oz1Var.getClass();
        xb2 m8018 = oz1Var.m8018(getClass());
        mz mzVar = hrVar.f6816;
        if (mzVar == null) {
            mzVar = new mz(hrVar);
        }
        m8018.mo8621(this, mzVar);
    }

    @Override // i.e0
    /* renamed from: ۦۖ۫ */
    public final int mo5014(xb2 xb2Var) {
        if (m5437()) {
            if (xb2Var == null) {
                oz1 oz1Var = oz1.f11418;
                oz1Var.getClass();
                xb2Var = oz1Var.m8018(getClass());
            }
            int mo8624 = xb2Var.mo8624(this);
            if (mo8624 >= 0) {
                return mo8624;
            }
            jk.m6318(f30.m5276(mo8624, "serialized size must be non-negative, was "));
            return 0;
        }
        int i2 = this.memoizedSerializedSize & Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        if (xb2Var == null) {
            oz1 oz1Var2 = oz1.f11418;
            oz1Var2.getClass();
            xb2Var = oz1Var2.m8018(getClass());
        }
        int mo86242 = xb2Var.mo8624(this);
        m5435(mo86242);
        return mo86242;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public abstract Object mo5439(int i2);
}
