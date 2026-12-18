package i;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pb2 implements w63 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final lb2 f11625;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final e81 f11626;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final v63 f11627;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Application f11628;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Bundle f11629;

    public pb2(Application application, ob2 ob2Var, Bundle bundle) {
        v63 v63Var;
        this.f11625 = ob2Var.getSavedStateRegistry();
        this.f11626 = ob2Var.getLifecycle();
        this.f11629 = bundle;
        this.f11628 = application;
        if (application != null) {
            v63Var = v63.f15031;
            if (v63Var == null) {
                v63Var = new v63(application);
                v63.f15031 = v63Var;
            }
        } else {
            v63Var = new v63(null);
        }
        this.f11627 = v63Var;
    }

    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object, i.x63] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final t63 m8164(Class cls, String str) {
        e81 e81Var = this.f11626;
        if (e81Var == null) {
            jw0.m6358("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom = d6.class.isAssignableFrom(cls);
        Application application = this.f11628;
        Constructor m8396 = qb2.m8396(cls, (!isAssignableFrom || application == null) ? qb2.f12169 : qb2.f12170);
        if (m8396 == null) {
            if (application != null) {
                return this.f11627.mo3436(cls);
            }
            if (x63.f16116 == null) {
                x63.f16116 = new Object();
            }
            return ji.m6275(cls);
        }
        lb2 lb2Var = this.f11625;
        lb2Var.getClass();
        eb2 m5576 = gi.m5576(lb2Var.m6742(str), this.f11629);
        fb2 fb2Var = new fb2(str, m5576);
        fb2Var.m5333(e81Var, lb2Var);
        d81 d81Var = ((n81) e81Var).f10101;
        if (d81Var == d81.f4274 || d81Var.compareTo(d81.f4275) >= 0) {
            lb2Var.m6740();
        } else {
            e81Var.mo5099(new c20(e81Var, lb2Var));
        }
        t63 m8395 = (!isAssignableFrom || application == null) ? qb2.m8395(cls, m8396, m5576) : qb2.m8395(cls, m8396, application, m5576);
        m8395.m9238("androidx.lifecycle.savedstate.vm.tag", fb2Var);
        return m8395;
    }

    @Override // i.w63
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final t63 mo8165(Class cls, on1 on1Var) {
        String str;
        fc2 fc2Var = ji.f7818;
        LinkedHashMap linkedHashMap = on1Var.f8038;
        String str2 = (String) linkedHashMap.get(fc2Var);
        if (str2 == null) {
            str = "VIEW_MODEL_KEY must always be provided by ViewModelProvider";
        } else {
            if (linkedHashMap.get(qk0.f12351) != null && linkedHashMap.get(qk0.f12352) != null) {
                Application application = (Application) linkedHashMap.get(v63.f15030);
                boolean isAssignableFrom = d6.class.isAssignableFrom(cls);
                Constructor m8396 = qb2.m8396(cls, (!isAssignableFrom || application == null) ? qb2.f12169 : qb2.f12170);
                return m8396 == null ? this.f11627.mo8165(cls, on1Var) : (!isAssignableFrom || application == null) ? qb2.m8395(cls, m8396, qk0.m8556(on1Var)) : qb2.m8395(cls, m8396, application, qk0.m8556(on1Var));
            }
            if (this.f11626 != null) {
                return m8164(cls, str2);
            }
            str = "SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.";
        }
        jk.m6318(str);
        return null;
    }

    @Override // i.w63
    /* renamed from: ۦۖ۫ */
    public final t63 mo3436(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m8164(cls, canonicalName);
        }
        jk.m6316("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // i.w63
    /* renamed from: ۦۖ۬ */
    public final t63 mo5518(KClass kClass, on1 on1Var) {
        kClass.getClass();
        return mo8165(gi.m5602(kClass), on1Var);
    }
}
