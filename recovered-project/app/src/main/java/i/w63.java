package i;

import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface w63 {
    /* renamed from: ۦۖۨ */
    default t63 mo8165(Class cls, on1 on1Var) {
        return mo3436(cls);
    }

    /* renamed from: ۦۖ۫ */
    default t63 mo3436(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    /* renamed from: ۦۖ۬ */
    default t63 mo5518(KClass kClass, on1 on1Var) {
        kClass.getClass();
        return mo8165(gi.m5602(kClass), on1Var);
    }
}
