package kotlin.reflect.jvm.internal.impl.load.java;

import i.jw0;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public /* synthetic */ class JavaClassFinder$$Util {
    public static /* synthetic */ JavaPackage findPackage$default(JavaClassFinder javaClassFinder, FqName fqName, boolean z, int i2, Object obj) {
        if (obj != null) {
            jw0.m6358("Super calls with default arguments not supported in this target, function: findPackage");
            return null;
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        return javaClassFinder.findPackage(fqName, z);
    }
}
