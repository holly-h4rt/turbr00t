package kotlin.reflect.jvm.internal.impl.load.java.structure;

import i.mq0;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface JavaPackage extends JavaAnnotationOwner {
    Collection<JavaClass> getClasses(mq0 mq0Var);

    FqName getFqName();

    Collection<JavaPackage> getSubPackages();
}
