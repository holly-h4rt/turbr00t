package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import i.mq0;
import i.vq0;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class LazyJavaClassMemberScope$computeNonDeclaredFunctions$4 extends vq0 implements mq0 {
    public LazyJavaClassMemberScope$computeNonDeclaredFunctions$4(Object obj) {
        super(obj, "searchMethodsInSupertypesWithoutBuiltinMagic", 1, "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, LazyJavaClassMemberScope.class);
    }

    @Override // i.mq0
    public final Collection<SimpleFunctionDescriptor> invoke(Name name) {
        Collection<SimpleFunctionDescriptor> searchMethodsInSupertypesWithoutBuiltinMagic;
        name.getClass();
        searchMethodsInSupertypesWithoutBuiltinMagic = ((LazyJavaClassMemberScope) this.receiver).searchMethodsInSupertypesWithoutBuiltinMagic(name);
        return searchMethodsInSupertypesWithoutBuiltinMagic;
    }
}
