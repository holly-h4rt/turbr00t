package kotlin.reflect.jvm.internal;

import i.az1;
import i.b42;
import i.bn;
import i.cz1;
import i.ez1;
import i.mw;
import i.p71;
import i.rq;
import i.tn1;
import i.tq0;
import i.un1;
import i.uq0;
import i.vk0;
import i.wn1;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.full.KClassifiers;
import kotlin.reflect.jvm.ReflectLambdaKt;
import kotlin.reflect.jvm.internal.types.TypeOfImplKt;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ReflectionFactoryImpl extends b42 {
    public static void clearCaches() {
        CachesKt.clearCaches();
        ModuleByClassLoaderKt.clearModuleByClassLoaderCache();
    }

    private static KDeclarationContainerImpl getOwner(bn bnVar) {
        KDeclarationContainer owner = bnVar.getOwner();
        return owner instanceof KDeclarationContainerImpl ? (KDeclarationContainerImpl) owner : EmptyContainerForLocal.INSTANCE;
    }

    public KClass createKotlinClass(Class cls) {
        return new KClassImpl(cls);
    }

    public KClass createKotlinClass(Class cls, String str) {
        return new KClassImpl(cls);
    }

    @Override // i.b42
    public KFunction function(uq0 uq0Var) {
        return new DescriptorKFunction(getOwner(uq0Var), uq0Var.getName(), uq0Var.getSignature(), uq0Var.getBoundReceiver());
    }

    @Override // i.b42
    public KClass getOrCreateKotlinClass(Class cls) {
        return CachesKt.getOrCreateKotlinClass(cls);
    }

    public KClass getOrCreateKotlinClass(Class cls, String str) {
        return CachesKt.getOrCreateKotlinClass(cls);
    }

    @Override // i.b42
    public KDeclarationContainer getOrCreateKotlinPackage(Class cls, String str) {
        return CachesKt.getOrCreateKotlinPackage(cls);
    }

    @Override // i.b42
    public KType mutableCollectionType(KType kType) {
        return TypeOfImplKt.createMutableCollectionKType(kType);
    }

    public KMutableProperty0 mutableProperty0(tn1 tn1Var) {
        getOwner(tn1Var);
        throw null;
    }

    @Override // i.b42
    public KMutableProperty1 mutableProperty1(un1 un1Var) {
        return new DescriptorKMutableProperty1(getOwner(un1Var), un1Var.getName(), un1Var.getSignature(), un1Var.getBoundReceiver());
    }

    public KMutableProperty2 mutableProperty2(wn1 wn1Var) {
        getOwner(wn1Var);
        throw null;
    }

    public KType nothingType(KType kType) {
        return TypeOfImplKt.createNothingType(kType);
    }

    public KType platformType(KType kType, KType kType2) {
        return TypeOfImplKt.createPlatformKType(kType, kType2);
    }

    @Override // i.b42
    public KProperty0 property0(az1 az1Var) {
        return new DescriptorKProperty0(getOwner(az1Var), az1Var.getName(), az1Var.getSignature(), az1Var.getBoundReceiver());
    }

    @Override // i.b42
    public KProperty1 property1(cz1 cz1Var) {
        return new DescriptorKProperty1(getOwner(cz1Var), cz1Var.getName(), cz1Var.getSignature(), cz1Var.getBoundReceiver());
    }

    @Override // i.b42
    public KProperty2 property2(ez1 ez1Var) {
        return new DescriptorKProperty2(getOwner(ez1Var), ez1Var.getName(), ez1Var.getSignature());
    }

    @Override // i.b42
    public String renderLambdaToString(p71 p71Var) {
        return renderLambdaToString((tq0) p71Var);
    }

    @Override // i.b42
    public String renderLambdaToString(tq0 tq0Var) {
        KFunction<?> reflect = ReflectLambdaKt.reflect(tq0Var);
        return reflect != null ? ReflectionObjectRenderer.INSTANCE.renderLambda(reflect) : super.renderLambdaToString(tq0Var);
    }

    public void setUpperBounds(KTypeParameter kTypeParameter, List<KType> list) {
    }

    @Override // i.b42
    public KType typeOf(KClassifier kClassifier, List<KTypeProjection> list, boolean z) {
        return kClassifier instanceof rq ? CachesKt.getOrCreateKType(((rq) kClassifier).getJClass(), list, z) : KClassifiers.createType(kClassifier, list, z, Collections.EMPTY_LIST);
    }

    public KTypeParameter typeParameter(Object obj, String str, KVariance kVariance, boolean z) {
        List<KTypeParameter> typeParameters;
        if (obj instanceof KClass) {
            typeParameters = ((KClass) obj).getTypeParameters();
        } else {
            if (!(obj instanceof KCallable)) {
                vk0.m9707(obj, "Type parameter container must be a class or a callable: ");
                return null;
            }
            typeParameters = ((KCallable) obj).getTypeParameters();
        }
        for (KTypeParameter kTypeParameter : typeParameters) {
            if (kTypeParameter.getName().equals(str)) {
                return kTypeParameter;
            }
        }
        mw.m7328("Type parameter ", str, " is not found in container: ", obj);
        return null;
    }
}
