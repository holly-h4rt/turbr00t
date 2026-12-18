package i;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class y43 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final aa f16558;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final aa f16559;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final aa f16560;

    public y43(aa aaVar, aa aaVar2, aa aaVar3) {
        this.f16559 = aaVar;
        this.f16558 = aaVar2;
        this.f16560 = aaVar3;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m10034(a53 a53Var) {
        String concat;
        Throwable th;
        z43 mo10043;
        if (a53Var == null) {
            ((z43) this).f17142.writeString(null);
            return;
        }
        try {
            ((z43) this).f17142.writeString(m10042(a53Var.getClass()).getName());
            mo10043 = mo10043();
        } catch (ClassNotFoundException e) {
            concat = a53Var.getClass().getSimpleName().concat(" does not have a Parcelizer");
            th = e;
        }
        try {
            m10037(a53Var.getClass()).invoke(null, a53Var, mo10043);
            Parcel parcel = mo10043.f17142;
            int i2 = mo10043.f17145;
            if (i2 >= 0) {
                int i3 = mo10043.f17144.get(i2);
                int dataPosition = parcel.dataPosition();
                parcel.setDataPosition(i3);
                parcel.writeInt(dataPosition - i3);
                parcel.setDataPosition(dataPosition);
            }
        } catch (ClassNotFoundException e2) {
            concat = "VersionedParcel encountered ClassNotFoundException";
            th = e2;
            jk.m6320(concat, th);
        } catch (IllegalAccessException e3) {
            concat = "VersionedParcel encountered IllegalAccessException";
            th = e3;
            jk.m6320(concat, th);
        } catch (NoSuchMethodException e4) {
            concat = "VersionedParcel encountered NoSuchMethodException";
            th = e4;
            jk.m6320(concat, th);
        } catch (InvocationTargetException e5) {
            if (e5.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e5.getCause());
            }
            concat = "VersionedParcel encountered InvocationTargetException";
            th = e5;
            jk.m6320(concat, th);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public abstract boolean mo10035(int i2);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int m10036(int i2, int i3) {
        return mo10035(i3) ? ((z43) this).f17142.readInt() : i2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Method m10037(Class cls) {
        String name = cls.getName();
        aa aaVar = this.f16558;
        Method method = (Method) aaVar.get(name);
        if (method != null) {
            return method;
        }
        Class m10042 = m10042(cls);
        System.currentTimeMillis();
        Method declaredMethod = m10042.getDeclaredMethod("write", cls, y43.class);
        aaVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public abstract void mo10038(int i2);

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m10039(int i2, int i3) {
        mo10038(i3);
        ((z43) this).f17142.writeInt(i2);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Parcelable m10040(Parcelable parcelable, int i2) {
        if (!mo10035(i2)) {
            return parcelable;
        }
        return ((z43) this).f17142.readParcelable(z43.class.getClassLoader());
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final a53 m10041() {
        String str;
        Throwable th;
        String readString = ((z43) this).f17142.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (a53) m10044(readString).invoke(null, mo10043());
        } catch (ClassNotFoundException e) {
            str = "VersionedParcel encountered ClassNotFoundException";
            th = e;
            jk.m6320(str, th);
            return null;
        } catch (IllegalAccessException e2) {
            str = "VersionedParcel encountered IllegalAccessException";
            th = e2;
            jk.m6320(str, th);
            return null;
        } catch (NoSuchMethodException e3) {
            str = "VersionedParcel encountered NoSuchMethodException";
            th = e3;
            jk.m6320(str, th);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            str = "VersionedParcel encountered InvocationTargetException";
            th = e4;
            jk.m6320(str, th);
            return null;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Class m10042(Class cls) {
        String name = cls.getName();
        aa aaVar = this.f16560;
        Class cls2 = (Class) aaVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        aaVar.put(cls.getName(), cls3);
        return cls3;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public abstract z43 mo10043();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Method m10044(String str) {
        aa aaVar = this.f16559;
        Method method = (Method) aaVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, y43.class.getClassLoader()).getDeclaredMethod("read", y43.class);
        aaVar.put(str, declaredMethod);
        return declaredMethod;
    }
}
