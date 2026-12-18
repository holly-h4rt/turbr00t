package kotlin.reflect.jvm.internal.types;

import i.a42;
import i.b42;
import i.ja;
import i.mq0;
import i.nr;
import i.qe3;
import i.vs1;
import i.y21;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.full.KClassifiers;
import kotlin.reflect.jvm.internal.KTypeParameterImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.StandardKTypes;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000\u001a\u0015\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005\"\u0006\b\u0000\u0010\u0007\u0018\u0001H\u0082\b¨\u0006\b"}, d2 = {"getMutableCollectionKClass", "Lkotlin/reflect/jvm/internal/types/MutableCollectionKClass;", "mutableFqName", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "readonlyKClass", "Lkotlin/reflect/KClass;", "mutableClassOf", "T", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MutableCollectionKClassKt {
    public static final MutableCollectionKClass<?> getMutableCollectionKClass(final FqName fqName, final KClass<?> kClass) {
        fqName.getClass();
        kClass.getClass();
        return new MutableCollectionKClass<>(kClass, fqName.asString(), new mq0(kClass, fqName) { // from class: kotlin.reflect.jvm.internal.types.MutableCollectionKClassKt$$Lambda$0
            private final KClass arg$0;
            private final FqName arg$1;

            {
                this.arg$0 = kClass;
                this.arg$1 = fqName;
            }

            @Override // i.mq0
            public Object invoke(Object obj) {
                List mutableCollectionKClass$lambda$0;
                mutableCollectionKClass$lambda$0 = MutableCollectionKClassKt.getMutableCollectionKClass$lambda$0(this.arg$0, this.arg$1, (MutableCollectionKClass) obj);
                return mutableCollectionKClass$lambda$0;
            }
        }, new mq0(fqName, kClass) { // from class: kotlin.reflect.jvm.internal.types.MutableCollectionKClassKt$$Lambda$1
            private final FqName arg$0;
            private final KClass arg$1;

            {
                this.arg$0 = fqName;
                this.arg$1 = kClass;
            }

            @Override // i.mq0
            public Object invoke(Object obj) {
                List mutableCollectionKClass$lambda$1;
                mutableCollectionKClass$lambda$1 = MutableCollectionKClassKt.getMutableCollectionKClass$lambda$1(this.arg$0, this.arg$1, (MutableCollectionKClass) obj);
                return mutableCollectionKClass$lambda$1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getMutableCollectionKClass$lambda$0(KClass kClass, FqName fqName, MutableCollectionKClass mutableCollectionKClass) {
        mutableCollectionKClass.getClass();
        List<KTypeParameter> typeParameters = kClass.getTypeParameters();
        ArrayList arrayList = new ArrayList(nr.m7566(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            KTypeParameterImpl kTypeParameterImpl = new KTypeParameterImpl(mutableCollectionKClass, ((KTypeParameter) it.next()).getName(), (y21.m9980(fqName, StandardNames.FqNames.mutableIterable) || y21.m9980(fqName, StandardNames.FqNames.mutableIterator)) ? KVariance.OUT : KVariance.INVARIANT, false);
            kTypeParameterImpl.setUpperBounds(qe3.m8502(StandardKTypes.INSTANCE.getNULLABLE_ANY()));
            arrayList.add(kTypeParameterImpl);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getMutableCollectionKClass$lambda$1(FqName fqName, KClass kClass, MutableCollectionKClass mutableCollectionKClass) {
        KClass<?> kClass2;
        mutableCollectionKClass.getClass();
        if (y21.m9980(fqName, StandardNames.FqNames.mutableCollection)) {
            KType m3326 = a42.m3326(Iterable.class, KTypeProjection.INSTANCE.getSTAR());
            b42 b42Var = a42.f2510;
            KType mutableCollectionType = b42Var.mutableCollectionType(m3326);
            mutableCollectionType.getClass();
            kClass2 = ((AbstractKType) mutableCollectionType).getMutableCollectionClass();
            if (kClass2 == null) {
                throw new KotlinReflectionInternalError(vs1.m9738(b42Var, Iterable.class, new StringBuilder("No mutable collection class found: ")));
            }
        } else if (y21.m9980(fqName, StandardNames.FqNames.mutableList)) {
            KType m33262 = a42.m3326(Collection.class, KTypeProjection.INSTANCE.getSTAR());
            b42 b42Var2 = a42.f2510;
            KType mutableCollectionType2 = b42Var2.mutableCollectionType(m33262);
            mutableCollectionType2.getClass();
            kClass2 = ((AbstractKType) mutableCollectionType2).getMutableCollectionClass();
            if (kClass2 == null) {
                throw new KotlinReflectionInternalError(vs1.m9738(b42Var2, Collection.class, new StringBuilder("No mutable collection class found: ")));
            }
        } else if (y21.m9980(fqName, StandardNames.FqNames.mutableSet)) {
            KType m33263 = a42.m3326(Collection.class, KTypeProjection.INSTANCE.getSTAR());
            b42 b42Var3 = a42.f2510;
            KType mutableCollectionType3 = b42Var3.mutableCollectionType(m33263);
            mutableCollectionType3.getClass();
            kClass2 = ((AbstractKType) mutableCollectionType3).getMutableCollectionClass();
            if (kClass2 == null) {
                throw new KotlinReflectionInternalError(vs1.m9738(b42Var3, Collection.class, new StringBuilder("No mutable collection class found: ")));
            }
        } else if (y21.m9980(fqName, StandardNames.FqNames.mutableListIterator)) {
            KType m33264 = a42.m3326(Iterator.class, KTypeProjection.INSTANCE.getSTAR());
            b42 b42Var4 = a42.f2510;
            KType mutableCollectionType4 = b42Var4.mutableCollectionType(m33264);
            mutableCollectionType4.getClass();
            kClass2 = ((AbstractKType) mutableCollectionType4).getMutableCollectionClass();
            if (kClass2 == null) {
                throw new KotlinReflectionInternalError(vs1.m9738(b42Var4, Iterator.class, new StringBuilder("No mutable collection class found: ")));
            }
        } else {
            kClass2 = null;
        }
        List<KTypeParameter> typeParameters = mutableCollectionKClass.getTypeParameters();
        ArrayList arrayList = new ArrayList(nr.m7566(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            arrayList.add(KTypeProjection.INSTANCE.invariant(KClassifiers.createType$default((KTypeParameter) it.next(), null, false, null, 7, null)));
        }
        ArrayList m6227 = ja.m6227(new KClass[]{kClass, kClass2});
        ArrayList arrayList2 = new ArrayList(nr.m7566(m6227, 10));
        Iterator it2 = m6227.iterator();
        while (it2.hasNext()) {
            arrayList2.add(KClassifiers.createType$default((KClass) it2.next(), arrayList, false, null, 6, null));
        }
        return arrayList2;
    }
}
