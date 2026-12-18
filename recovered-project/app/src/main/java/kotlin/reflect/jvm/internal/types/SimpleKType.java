package kotlin.reflect.jvm.internal.types;

import i.g10;
import i.lq0;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002Bu\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\f\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u001f\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b\t\u0010'R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b(\u0010%R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u000e\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b\u000e\u0010'R\u001a\u0010\u000f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b\u000f\u0010'R\u001a\u0010\u0010\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b\u0010\u0010'R \u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010'¨\u00060"}, d2 = {"Lkotlin/reflect/jvm/internal/types/SimpleKType;", "Lkotlin/reflect/jvm/internal/types/AbstractKType;", "Li/v61;", "Lkotlin/reflect/KClassifier;", "classifier", "", "Lkotlin/reflect/KTypeProjection;", "arguments", "", "isMarkedNullable", "", "annotations", "Lkotlin/reflect/KType;", "abbreviation", "isDefinitelyNotNullType", "isNothingType", "isSuspendFunctionType", "Lkotlin/reflect/KClass;", "mutableCollectionClass", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "computeJavaType", "<init>", "(Lkotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;Lkotlin/reflect/KType;ZZZLkotlin/reflect/KClass;Li/lq0;)V", "nullable", "makeNullableAsSpecified", "(Z)Lkotlin/reflect/jvm/internal/types/AbstractKType;", "isDefinitelyNotNull", "makeDefinitelyNotNullAsSpecified", "lowerBoundIfFlexible", "()Lkotlin/reflect/jvm/internal/types/AbstractKType;", "upperBoundIfFlexible", "Lkotlin/reflect/KClassifier;", "getClassifier", "()Lkotlin/reflect/KClassifier;", "Ljava/util/List;", "getArguments", "()Ljava/util/List;", "Z", "()Z", "getAnnotations", "Lkotlin/reflect/KType;", "getAbbreviation", "()Lkotlin/reflect/KType;", "Lkotlin/reflect/KClass;", "getMutableCollectionClass", "()Lkotlin/reflect/KClass;", "isRawType", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SimpleKType extends AbstractKType {
    private final KType abbreviation;
    private final List<Annotation> annotations;
    private final List<KTypeProjection> arguments;
    private final KClassifier classifier;
    private final boolean isDefinitelyNotNullType;
    private final boolean isMarkedNullable;
    private final boolean isNothingType;
    private final boolean isSuspendFunctionType;
    private final KClass<?> mutableCollectionClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SimpleKType(KClassifier kClassifier, List<KTypeProjection> list, boolean z, List<? extends Annotation> list2, KType kType, boolean z2, boolean z3, boolean z4, KClass<?> kClass, lq0 lq0Var) {
        super(lq0Var);
        kClassifier.getClass();
        list.getClass();
        list2.getClass();
        this.classifier = kClassifier;
        this.arguments = list;
        this.isMarkedNullable = z;
        this.annotations = list2;
        this.abbreviation = kType;
        this.isDefinitelyNotNullType = z2;
        this.isNothingType = z3;
        this.isSuspendFunctionType = z4;
        this.mutableCollectionClass = kClass;
    }

    public /* synthetic */ SimpleKType(KClassifier kClassifier, List list, boolean z, List list2, KType kType, boolean z2, boolean z3, boolean z4, KClass kClass, lq0 lq0Var, int i2, g10 g10Var) {
        this(kClassifier, list, z, list2, kType, z2, z3, z4, kClass, (i2 & 512) != 0 ? null : lq0Var);
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public KType getAbbreviation() {
        return this.abbreviation;
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        return this.annotations;
    }

    @Override // kotlin.reflect.KType
    public List<KTypeProjection> getArguments() {
        return this.arguments;
    }

    @Override // kotlin.reflect.KType
    public KClassifier getClassifier() {
        return this.classifier;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public KClass<?> getMutableCollectionClass() {
        return this.mutableCollectionClass;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    /* renamed from: isDefinitelyNotNullType, reason: from getter */
    public boolean getIsDefinitelyNotNullType() {
        return this.isDefinitelyNotNullType;
    }

    @Override // kotlin.reflect.KType
    /* renamed from: isMarkedNullable, reason: from getter */
    public boolean getIsMarkedNullable() {
        return this.isMarkedNullable;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    /* renamed from: isNothingType, reason: from getter */
    public boolean getIsNothingType() {
        return this.isNothingType;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public boolean isRawType() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    /* renamed from: isSuspendFunctionType, reason: from getter */
    public boolean getIsSuspendFunctionType() {
        return this.isSuspendFunctionType;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public AbstractKType lowerBoundIfFlexible() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public AbstractKType makeDefinitelyNotNullAsSpecified(boolean isDefinitelyNotNull) {
        return new SimpleKType(getClassifier(), getArguments(), getIsMarkedNullable() && !isDefinitelyNotNull, getAnnotations(), getAbbreviation(), isDefinitelyNotNull, getIsNothingType(), getIsSuspendFunctionType(), getMutableCollectionClass(), null, 512, null);
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public AbstractKType makeNullableAsSpecified(boolean nullable) {
        return new SimpleKType(getClassifier(), getArguments(), nullable, getAnnotations(), getAbbreviation(), false, getIsNothingType(), getIsSuspendFunctionType(), getMutableCollectionClass(), null, 512, null);
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public AbstractKType upperBoundIfFlexible() {
        return null;
    }
}
