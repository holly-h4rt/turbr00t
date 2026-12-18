package i;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v63 extends x63 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final fc2 f15030 = new fc2(16);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static v63 f15031;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Application f15032;

    public v63(Application application) {
        this.f15032 = application;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final t63 m9615(Class cls, Application application) {
        if (!d6.class.isAssignableFrom(cls)) {
            return ji.m6275(cls);
        }
        try {
            t63 t63Var = (t63) cls.getConstructor(Application.class).newInstance(application);
            t63Var.getClass();
            return t63Var;
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            jk.m6319("Cannot create an instance of ", cls, e);
            return null;
        }
    }

    @Override // i.x63, i.w63
    /* renamed from: ۦۖۨ */
    public final t63 mo8165(Class cls, on1 on1Var) {
        if (this.f15032 != null) {
            return mo3436(cls);
        }
        Application application = (Application) on1Var.f8038.get(f15030);
        if (application != null) {
            return m9615(cls, application);
        }
        if (!d6.class.isAssignableFrom(cls)) {
            return ji.m6275(cls);
        }
        jk.m6316("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override // i.x63, i.w63
    /* renamed from: ۦۖ۫ */
    public final t63 mo3436(Class cls) {
        Application application = this.f15032;
        if (application != null) {
            return m9615(cls, application);
        }
        jw0.m6358("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }
}
