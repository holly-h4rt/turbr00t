package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import i.jj2;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ReflectKotlinClassFinderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String toRuntimeFqName(ClassId classId) {
        String m6312 = jj2.m6312(classId.getRelativeClassName().asString(), '.', '$');
        if (classId.getPackageFqName().isRoot()) {
            return m6312;
        }
        return classId.getPackageFqName() + '.' + m6312;
    }
}
