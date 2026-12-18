package kotlin.reflect.jvm.internal.types;

import i.cj2;
import i.mq0;
import i.y21;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.KTypeParameterOwnerImpl;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u0005B]\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u001e\u0010\f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u0012\u001e\u0010\u000e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0\t¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0097\u0001¢\u0006\u0004\b\u001b\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0019R \u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R \u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0014\u0010(\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0019R\u001e\u0010-\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030*0)8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b+\u0010,R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000.0)8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b/\u0010,R\u001e\u00102\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030)8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b1\u0010,R\u0016\u00105\u001a\u0004\u0018\u00018\u00008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u00104R\"\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00030\n8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b6\u0010$R\u0016\u0010;\u001a\u0004\u0018\u0001088\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010>\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b>\u0010=R\u0014\u0010?\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b?\u0010=R\u0014\u0010@\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b@\u0010=R\u0014\u0010A\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bA\u0010=R\u0014\u0010B\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bB\u0010=R\u0014\u0010C\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bC\u0010=R\u0014\u0010D\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bD\u0010=R\u0014\u0010E\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bE\u0010=R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020F0\n8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bG\u0010$¨\u0006I"}, d2 = {"Lkotlin/reflect/jvm/internal/types/MutableCollectionKClass;", "", "T", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "klass", "", "qualifiedName", "Lkotlin/Function1;", "", "Lkotlin/reflect/KTypeParameter;", "createTypeParameters", "Lkotlin/reflect/KType;", "createSupertypes", "<init>", "(Lkotlin/reflect/KClass;Ljava/lang/String;Li/mq0;Li/mq0;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "value", "isInstance", "Lkotlin/reflect/KClass;", "getKlass", "()Lkotlin/reflect/KClass;", "Ljava/lang/String;", "getQualifiedName", "typeParameters", "Ljava/util/List;", "getTypeParameters", "()Ljava/util/List;", "supertypes", "getSupertypes", "getSimpleName", "simpleName", "", "Lkotlin/reflect/KCallable;", "getMembers", "()Ljava/util/Collection;", "members", "Lkotlin/reflect/KFunction;", "getConstructors", "constructors", "getNestedClasses", "nestedClasses", "getObjectInstance", "()Ljava/lang/Object;", "objectInstance", "getSealedSubclasses", "sealedSubclasses", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "visibility", "isFinal", "()Z", "isOpen", "isAbstract", "isSealed", "isData", "isInner", "isCompanion", "isFun", "isValue", "", "getAnnotations", "annotations", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MutableCollectionKClass<T> implements KClass<T>, KTypeParameterOwnerImpl, TypeConstructorMarker {
    private final KClass<T> klass;
    private final String qualifiedName;
    private final List<KType> supertypes;
    private final List<KTypeParameter> typeParameters;

    public MutableCollectionKClass(KClass<T> kClass, String str, mq0 mq0Var, mq0 mq0Var2) {
        kClass.getClass();
        str.getClass();
        mq0Var.getClass();
        mq0Var2.getClass();
        this.klass = kClass;
        this.qualifiedName = str;
        this.typeParameters = (List) mq0Var.invoke(this);
        this.supertypes = (List) mq0Var2.invoke(this);
    }

    @Override // kotlin.reflect.KClass
    public boolean equals(Object other) {
        return (other instanceof MutableCollectionKClass) && y21.m9980(this.klass, ((MutableCollectionKClass) other).klass);
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        return this.klass.getAnnotations();
    }

    @Override // kotlin.reflect.KClass
    public Collection<KFunction<T>> getConstructors() {
        return this.klass.getConstructors();
    }

    @Override // kotlin.reflect.KClass, kotlin.reflect.KDeclarationContainer
    public Collection<KCallable<?>> getMembers() {
        return this.klass.getMembers();
    }

    @Override // kotlin.reflect.KClass
    public Collection<KClass<?>> getNestedClasses() {
        return this.klass.getNestedClasses();
    }

    @Override // kotlin.reflect.KClass
    public T getObjectInstance() {
        return this.klass.getObjectInstance();
    }

    @Override // kotlin.reflect.KClass
    public String getQualifiedName() {
        return this.qualifiedName;
    }

    @Override // kotlin.reflect.KClass
    public List<KClass<? extends T>> getSealedSubclasses() {
        return this.klass.getSealedSubclasses();
    }

    @Override // kotlin.reflect.KClass
    public String getSimpleName() {
        return cj2.m3993(getQualifiedName());
    }

    @Override // kotlin.reflect.KClass
    public List<KType> getSupertypes() {
        return this.supertypes;
    }

    @Override // kotlin.reflect.KClass
    public List<KTypeParameter> getTypeParameters() {
        return this.typeParameters;
    }

    @Override // kotlin.reflect.KClass
    public KVisibility getVisibility() {
        return this.klass.getVisibility();
    }

    @Override // kotlin.reflect.KClass
    public int hashCode() {
        return this.klass.hashCode();
    }

    @Override // kotlin.reflect.KClass
    public boolean isAbstract() {
        return this.klass.isAbstract();
    }

    @Override // kotlin.reflect.KClass
    public boolean isCompanion() {
        return this.klass.isCompanion();
    }

    @Override // kotlin.reflect.KClass
    public boolean isData() {
        return this.klass.isData();
    }

    @Override // kotlin.reflect.KClass
    public boolean isFinal() {
        return this.klass.isFinal();
    }

    @Override // kotlin.reflect.KClass
    public boolean isFun() {
        return this.klass.isFun();
    }

    @Override // kotlin.reflect.KClass
    public boolean isInner() {
        return this.klass.isInner();
    }

    @Override // kotlin.reflect.KClass
    public boolean isInstance(Object value) {
        return this.klass.isInstance(value);
    }

    @Override // kotlin.reflect.KClass
    public boolean isOpen() {
        return this.klass.isOpen();
    }

    @Override // kotlin.reflect.KClass
    public boolean isSealed() {
        return this.klass.isSealed();
    }

    @Override // kotlin.reflect.KClass
    public boolean isValue() {
        return this.klass.isValue();
    }

    public String toString() {
        return "MutableCollectionKClass(" + this.klass + ')';
    }
}
