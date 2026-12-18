package kotlin.reflect.jvm.internal.impl.descriptors;

import i.mq0;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface SupertypeLoopChecker {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class EMPTY implements SupertypeLoopChecker {
        public static final EMPTY INSTANCE = new EMPTY();

        private EMPTY() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker
        public Collection<KotlinType> findLoopsInSupertypesAndDisconnect(TypeConstructor typeConstructor, Collection<? extends KotlinType> collection, mq0 mq0Var, mq0 mq0Var2) {
            typeConstructor.getClass();
            collection.getClass();
            mq0Var.getClass();
            mq0Var2.getClass();
            return collection;
        }
    }

    Collection<KotlinType> findLoopsInSupertypesAndDisconnect(TypeConstructor typeConstructor, Collection<? extends KotlinType> collection, mq0 mq0Var, mq0 mq0Var2);
}
