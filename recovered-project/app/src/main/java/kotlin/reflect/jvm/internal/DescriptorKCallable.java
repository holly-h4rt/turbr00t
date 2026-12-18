package kotlin.reflect.jvm.internal;

import i.ab2;
import i.bx;
import i.gi;
import i.ja;
import i.jk;
import i.lq0;
import i.lr;
import i.mr;
import i.mw;
import i.nr;
import i.pr;
import i.s71;
import i.u71;
import i.ut1;
import i.vk0;
import i.xf0;
import i.y21;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.reflect.KParameter;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVisibility;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.ReflectJvmMapping;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.types.DescriptorKType;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\t\u001a\u00028\u00002\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u00028\u00002\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0011\u001a\u00028\u00002\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\u00028\u00002\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b$\u0010%R.\u0010)\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020' (*\n\u0012\u0004\u0012\u00020'\u0018\u00010\u00140\u00140&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*RD\u0010-\u001a2\u0012.\u0012,\u0012\u0004\u0012\u00020\f (*\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010+j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`,0+j\b\u0012\u0004\u0012\u00020\f`,0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010*RD\u0010.\u001a2\u0012.\u0012,\u0012\u0004\u0012\u00020\f (*\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010+j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`,0+j\b\u0012\u0004\u0012\u00020\f`,0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*R\"\u00100\u001a\u0010\u0012\f\u0012\n (*\u0004\u0018\u00010/0/0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010*R.\u00102\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u000201 (*\n\u0012\u0004\u0012\u000201\u0018\u00010\u00140\u00140&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010*R2\u00103\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007 (*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00060&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010*R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020'0\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\f0\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\f0\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u00109R\u0014\u0010A\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020B0\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u00109R\u0016\u0010H\u001a\u0004\u0018\u00010E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010I\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010K\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010JR\u0014\u0010L\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0014\u0010M\u001a\u0002058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bM\u0010JR\u0014\u0010P\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lkotlin/reflect/jvm/internal/DescriptorKCallable;", "R", "Lkotlin/reflect/jvm/internal/ReflectKCallable;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "<init>", "()V", "", "", "args", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", "", "Lkotlin/reflect/KParameter;", "callBy", "(Ljava/util/Map;)Ljava/lang/Object;", "Li/bx;", "continuationArgument", "callDefaultMethod", "(Ljava/util/Map;Li/bx;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;", "computeContextParameters", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/util/List;", "getAbsentArguments", "()[Ljava/lang/Object;", "parameter", "", "getParameterTypeSize", "(Lkotlin/reflect/KParameter;)I", "callAnnotationConstructor", "Lkotlin/reflect/KType;", "type", "defaultEmptyArray", "(Lkotlin/reflect/KType;)Ljava/lang/Object;", "Ljava/lang/reflect/Type;", "extractContinuationArgument", "()Ljava/lang/reflect/Type;", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "", "kotlin.jvm.PlatformType", "_annotations", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "_receiverParameters", "_parameters", "Lkotlin/reflect/jvm/internal/types/DescriptorKType;", "_returnType", "Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "_typeParameters", "_absentArguments", "Li/s71;", "", "parametersNeedMFVCFlattening", "Li/s71;", "getAnnotations", "()Ljava/util/List;", "annotations", "getReceiverParameters", "receiverParameters", "getParameters", "parameters", "getReturnType", "()Lkotlin/reflect/KType;", "returnType", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "typeParameters", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "visibility", "isFinal", "()Z", "isOpen", "isAbstract", "isAnnotationConstructor", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "descriptor", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class DescriptorKCallable<R> implements KTypeParameterOwnerImpl, ReflectKCallable<R> {
    private final ReflectProperties.LazySoftVal<Object[]> _absentArguments;
    private final ReflectProperties.LazySoftVal<List<Annotation>> _annotations;
    private final ReflectProperties.LazySoftVal<ArrayList<KParameter>> _parameters;
    private final ReflectProperties.LazySoftVal<ArrayList<KParameter>> _receiverParameters;
    private final ReflectProperties.LazySoftVal<DescriptorKType> _returnType;
    private final ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> _typeParameters;
    private final s71 parametersNeedMFVCFlattening;

    public DescriptorKCallable() {
        ReflectProperties.LazySoftVal<List<Annotation>> lazySoft = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$0
            private final DescriptorKCallable arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.lq0
            public Object invoke() {
                List _annotations$lambda$0;
                _annotations$lambda$0 = DescriptorKCallable._annotations$lambda$0(this.arg$0);
                return _annotations$lambda$0;
            }
        });
        lazySoft.getClass();
        this._annotations = lazySoft;
        ReflectProperties.LazySoftVal<ArrayList<KParameter>> lazySoft2 = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$1
            private final DescriptorKCallable arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.lq0
            public Object invoke() {
                ArrayList _receiverParameters$lambda$0;
                _receiverParameters$lambda$0 = DescriptorKCallable._receiverParameters$lambda$0(this.arg$0);
                return _receiverParameters$lambda$0;
            }
        });
        lazySoft2.getClass();
        this._receiverParameters = lazySoft2;
        ReflectProperties.LazySoftVal<ArrayList<KParameter>> lazySoft3 = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$2
            private final DescriptorKCallable arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.lq0
            public Object invoke() {
                ArrayList _parameters$lambda$0;
                _parameters$lambda$0 = DescriptorKCallable._parameters$lambda$0(this.arg$0);
                return _parameters$lambda$0;
            }
        });
        lazySoft3.getClass();
        this._parameters = lazySoft3;
        ReflectProperties.LazySoftVal<DescriptorKType> lazySoft4 = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$3
            private final DescriptorKCallable arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.lq0
            public Object invoke() {
                DescriptorKType _returnType$lambda$0;
                _returnType$lambda$0 = DescriptorKCallable._returnType$lambda$0(this.arg$0);
                return _returnType$lambda$0;
            }
        });
        lazySoft4.getClass();
        this._returnType = lazySoft4;
        ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> lazySoft5 = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$4
            private final DescriptorKCallable arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.lq0
            public Object invoke() {
                List _typeParameters$lambda$0;
                _typeParameters$lambda$0 = DescriptorKCallable._typeParameters$lambda$0(this.arg$0);
                return _typeParameters$lambda$0;
            }
        });
        lazySoft5.getClass();
        this._typeParameters = lazySoft5;
        ReflectProperties.LazySoftVal<Object[]> lazySoft6 = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$5
            private final DescriptorKCallable arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.lq0
            public Object invoke() {
                Object[] _absentArguments$lambda$0;
                _absentArguments$lambda$0 = DescriptorKCallable._absentArguments$lambda$0(this.arg$0);
                return _absentArguments$lambda$0;
            }
        });
        lazySoft6.getClass();
        this._absentArguments = lazySoft6;
        this.parametersNeedMFVCFlattening = y21.m9989(u71.f14476, new lq0(this) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$6
            private final DescriptorKCallable arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.lq0
            public Object invoke() {
                boolean parametersNeedMFVCFlattening$lambda$0;
                parametersNeedMFVCFlattening$lambda$0 = DescriptorKCallable.parametersNeedMFVCFlattening$lambda$0(this.arg$0);
                return Boolean.valueOf(parametersNeedMFVCFlattening$lambda$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] _absentArguments$lambda$0(DescriptorKCallable descriptorKCallable) {
        int i2;
        List<KParameter> parameters = descriptorKCallable.getParameters();
        int size = (descriptorKCallable.isSuspend() ? 1 : 0) + parameters.size();
        if (((Boolean) descriptorKCallable.parametersNeedMFVCFlattening.getValue()).booleanValue()) {
            i2 = 0;
            for (KParameter kParameter : parameters) {
                i2 += kParameter.getKind() == KParameter.Kind.VALUE ? descriptorKCallable.getParameterTypeSize(kParameter) : 0;
            }
        } else if (parameters.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it = parameters.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (((KParameter) it.next()).getKind() == KParameter.Kind.VALUE && (i2 = i2 + 1) < 0) {
                    throw new ArithmeticException("Count overflow has happened.");
                }
            }
        }
        int i3 = (i2 + 31) / 32;
        Object[] objArr = new Object[size + i3 + 1];
        for (KParameter kParameter2 : parameters) {
            if (kParameter2.isOptional() && !UtilKt.isInlineClassType(kParameter2.getType())) {
                objArr[kParameter2.getIndex()] = UtilKt.defaultPrimitiveValue(ReflectJvmMapping.getJavaType(kParameter2.getType()));
            } else if (kParameter2.isVararg()) {
                objArr[kParameter2.getIndex()] = descriptorKCallable.defaultEmptyArray(kParameter2.getType());
            }
        }
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[size + i4] = 0;
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _annotations$lambda$0(DescriptorKCallable descriptorKCallable) {
        return UtilKt.computeAnnotations(descriptorKCallable.getDescriptor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList _parameters$lambda$0(DescriptorKCallable descriptorKCallable) {
        final CallableMemberDescriptor descriptor = descriptorKCallable.getDescriptor();
        ArrayList arrayList = new ArrayList();
        if (!ReflectKCallableKt.isBound(descriptorKCallable)) {
            arrayList.addAll(descriptorKCallable.getReceiverParameters());
        }
        int size = descriptor.getValueParameters().size();
        for (final int i2 = 0; i2 < size; i2++) {
            arrayList.add(new DescriptorKParameter(descriptorKCallable, arrayList.size(), KParameter.Kind.VALUE, new lq0(descriptor, i2) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$10
                private final CallableMemberDescriptor arg$0;
                private final int arg$1;

                {
                    this.arg$0 = descriptor;
                    this.arg$1 = i2;
                }

                @Override // i.lq0
                public Object invoke() {
                    ParameterDescriptor _parameters$lambda$0$0;
                    _parameters$lambda$0$0 = DescriptorKCallable._parameters$lambda$0$0(this.arg$0, this.arg$1);
                    return _parameters$lambda$0$0;
                }
            }));
        }
        if (descriptorKCallable.isAnnotationConstructor() && (descriptor instanceof JavaCallableMemberDescriptor) && arrayList.size() > 1) {
            pr.m8238(arrayList, new Comparator() { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$_parameters$lambda$0$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return gi.m5584(((KParameter) t).getName(), ((KParameter) t2).getName());
                }
            });
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterDescriptor _parameters$lambda$0$0(CallableMemberDescriptor callableMemberDescriptor, int i2) {
        ValueParameterDescriptor valueParameterDescriptor = callableMemberDescriptor.getValueParameters().get(i2);
        valueParameterDescriptor.getClass();
        return valueParameterDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList _receiverParameters$lambda$0(DescriptorKCallable descriptorKCallable) {
        ArrayList arrayList = new ArrayList();
        final ReceiverParameterDescriptor instanceReceiverParameter = UtilKt.getInstanceReceiverParameter(descriptorKCallable.getDescriptor());
        if (instanceReceiverParameter != null) {
            arrayList.add(new DescriptorKParameter(descriptorKCallable, arrayList.size(), KParameter.Kind.INSTANCE, new lq0(instanceReceiverParameter) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$7
                private final ReceiverParameterDescriptor arg$0;

                {
                    this.arg$0 = instanceReceiverParameter;
                }

                @Override // i.lq0
                public Object invoke() {
                    ParameterDescriptor _receiverParameters$lambda$0$0;
                    _receiverParameters$lambda$0$0 = DescriptorKCallable._receiverParameters$lambda$0$0(this.arg$0);
                    return _receiverParameters$lambda$0$0;
                }
            }));
        }
        final List<ValueParameterDescriptor> computeContextParameters = descriptorKCallable.computeContextParameters(descriptorKCallable.getDescriptor());
        int size = computeContextParameters.size();
        for (final int i2 = 0; i2 < size; i2++) {
            arrayList.add(new DescriptorKParameter(descriptorKCallable, arrayList.size(), KParameter.Kind.CONTEXT, new lq0(computeContextParameters, i2) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$8
                private final List arg$0;
                private final int arg$1;

                {
                    this.arg$0 = computeContextParameters;
                    this.arg$1 = i2;
                }

                @Override // i.lq0
                public Object invoke() {
                    ParameterDescriptor _receiverParameters$lambda$0$1;
                    _receiverParameters$lambda$0$1 = DescriptorKCallable._receiverParameters$lambda$0$1(this.arg$0, this.arg$1);
                    return _receiverParameters$lambda$0$1;
                }
            }));
        }
        final ReceiverParameterDescriptor extensionReceiverParameter = descriptorKCallable.getDescriptor().getExtensionReceiverParameter();
        if (extensionReceiverParameter != null) {
            arrayList.add(new DescriptorKParameter(descriptorKCallable, arrayList.size(), KParameter.Kind.EXTENSION_RECEIVER, new lq0(extensionReceiverParameter) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$9
                private final ReceiverParameterDescriptor arg$0;

                {
                    this.arg$0 = extensionReceiverParameter;
                }

                @Override // i.lq0
                public Object invoke() {
                    ParameterDescriptor _receiverParameters$lambda$0$2;
                    _receiverParameters$lambda$0$2 = DescriptorKCallable._receiverParameters$lambda$0$2(this.arg$0);
                    return _receiverParameters$lambda$0$2;
                }
            }));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterDescriptor _receiverParameters$lambda$0$0(ReceiverParameterDescriptor receiverParameterDescriptor) {
        return receiverParameterDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterDescriptor _receiverParameters$lambda$0$1(List list, int i2) {
        return (ParameterDescriptor) list.get(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterDescriptor _receiverParameters$lambda$0$2(ReceiverParameterDescriptor receiverParameterDescriptor) {
        return receiverParameterDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DescriptorKType _returnType$lambda$0(final DescriptorKCallable descriptorKCallable) {
        KotlinType returnType = descriptorKCallable.getDescriptor().getReturnType();
        returnType.getClass();
        return new DescriptorKType(returnType, new lq0(descriptorKCallable) { // from class: kotlin.reflect.jvm.internal.DescriptorKCallable$$Lambda$11
            private final DescriptorKCallable arg$0;

            {
                this.arg$0 = descriptorKCallable;
            }

            @Override // i.lq0
            public Object invoke() {
                Type _returnType$lambda$0$0;
                _returnType$lambda$0$0 = DescriptorKCallable._returnType$lambda$0$0(this.arg$0);
                return _returnType$lambda$0$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type _returnType$lambda$0$0(DescriptorKCallable descriptorKCallable) {
        Type extractContinuationArgument = descriptorKCallable.extractContinuationArgument();
        return extractContinuationArgument == null ? descriptorKCallable.getCaller().getReturnType() : extractContinuationArgument;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _typeParameters$lambda$0(DescriptorKCallable descriptorKCallable) {
        List<TypeParameterDescriptor> typeParameters = descriptorKCallable.getDescriptor().getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(nr.m7566(typeParameters, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : typeParameters) {
            typeParameterDescriptor.getClass();
            arrayList.add(new KTypeParameterImpl(descriptorKCallable, typeParameterDescriptor));
        }
        return arrayList;
    }

    private final R callAnnotationConstructor(Map<KParameter, ? extends Object> args) {
        List<KParameter> parameters = getParameters();
        ArrayList arrayList = new ArrayList(nr.m7566(parameters, 10));
        Iterator<T> it = parameters.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                Caller<?> defaultCaller = getDefaultCaller();
                if (defaultCaller == null) {
                    mw.m7331(getDescriptor(), "This callable does not support a default call: ");
                    return null;
                }
                try {
                    return (R) defaultCaller.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e) {
                    throw new IllegalCallableAccessException(e);
                }
            }
            KParameter kParameter = (KParameter) it.next();
            if (args.containsKey(kParameter)) {
                obj = args.get(kParameter);
                if (obj == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + kParameter + ')');
                }
            } else if (kParameter.isOptional()) {
                continue;
            } else {
                if (!kParameter.isVararg()) {
                    vk0.m9707(kParameter, "No argument provided for a required parameter: ");
                    return null;
                }
                obj = defaultEmptyArray(kParameter.getType());
            }
            arrayList.add(obj);
        }
    }

    private final List<ValueParameterDescriptor> computeContextParameters(CallableMemberDescriptor callableMemberDescriptor) {
        ut1 ut1Var;
        CallableMemberDescriptor callableMemberDescriptor2 = callableMemberDescriptor;
        if (callableMemberDescriptor2 instanceof DeserializedSimpleFunctionDescriptor) {
            DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor = (DeserializedSimpleFunctionDescriptor) callableMemberDescriptor2;
            ut1Var = new ut1(deserializedSimpleFunctionDescriptor.getNameResolver(), deserializedSimpleFunctionDescriptor.getProto().getContextParameterList());
        } else if (callableMemberDescriptor2 instanceof DeserializedPropertyDescriptor) {
            DeserializedPropertyDescriptor deserializedPropertyDescriptor = (DeserializedPropertyDescriptor) callableMemberDescriptor2;
            ut1Var = new ut1(deserializedPropertyDescriptor.getNameResolver(), deserializedPropertyDescriptor.getProto().getContextParameterList());
        } else {
            if (callableMemberDescriptor2 instanceof PropertyAccessorDescriptor) {
                PropertyDescriptor correspondingProperty = ((PropertyAccessorDescriptor) callableMemberDescriptor2).getCorrespondingProperty();
                DeserializedPropertyDescriptor deserializedPropertyDescriptor2 = correspondingProperty instanceof DeserializedPropertyDescriptor ? (DeserializedPropertyDescriptor) correspondingProperty : null;
                if (deserializedPropertyDescriptor2 != null) {
                    ut1Var = new ut1(deserializedPropertyDescriptor2.getNameResolver(), deserializedPropertyDescriptor2.getProto().getContextParameterList());
                }
            }
            ut1Var = null;
        }
        if (ut1Var == null) {
            return xf0.f16260;
        }
        NameResolver nameResolver = (NameResolver) ut1Var.f14851;
        List list = (List) ut1Var.f14852;
        List<ReceiverParameterDescriptor> contextReceiverParameters = callableMemberDescriptor2.getContextReceiverParameters();
        contextReceiverParameters.getClass();
        ArrayList arrayList = new ArrayList(nr.m7566(contextReceiverParameters, 10));
        int i2 = 0;
        for (Object obj : contextReceiverParameters) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                mr.m7317();
                throw null;
            }
            ReceiverParameterDescriptor receiverParameterDescriptor = (ReceiverParameterDescriptor) obj;
            Annotations annotations = receiverParameterDescriptor.getAnnotations();
            Name guessByFirstCharacter = Name.guessByFirstCharacter(nameResolver.getString(((ProtoBuf.ValueParameter) list.get(i2)).getName()));
            guessByFirstCharacter.getClass();
            KotlinType type = receiverParameterDescriptor.getType();
            type.getClass();
            SourceElement source = receiverParameterDescriptor.getSource();
            source.getClass();
            arrayList.add(new ValueParameterDescriptorImpl(callableMemberDescriptor2, null, i2, annotations, guessByFirstCharacter, type, false, false, false, null, source));
            callableMemberDescriptor2 = callableMemberDescriptor;
            i2 = i3;
        }
        return arrayList;
    }

    private final Object defaultEmptyArray(KType type) {
        Class m5602 = gi.m5602(KTypesJvm.getJvmErasure(type));
        if (!m5602.isArray()) {
            throw new KotlinReflectionInternalError(ab2.AnonymousClass0.m("Cannot instantiate the default empty array of type ", m5602.getSimpleName(), ", because it is not an array type"));
        }
        Object newInstance = Array.newInstance(m5602.getComponentType(), 0);
        newInstance.getClass();
        return newInstance;
    }

    private final Type extractContinuationArgument() {
        Type[] lowerBounds;
        if (!isSuspend()) {
            return null;
        }
        Object m6847 = lr.m6847(getCaller().getParameterTypes());
        ParameterizedType parameterizedType = m6847 instanceof ParameterizedType ? (ParameterizedType) m6847 : null;
        if (!y21.m9980(parameterizedType != null ? parameterizedType.getRawType() : null, bx.class)) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        actualTypeArguments.getClass();
        Object m6223 = ja.m6223(actualTypeArguments);
        WildcardType wildcardType = m6223 instanceof WildcardType ? (WildcardType) m6223 : null;
        if (wildcardType == null || (lowerBounds = wildcardType.getLowerBounds()) == null) {
            return null;
        }
        return (Type) ja.m6228(lowerBounds);
    }

    private final Object[] getAbsentArguments() {
        return (Object[]) this._absentArguments.invoke().clone();
    }

    private final int getParameterTypeSize(KParameter parameter) {
        if (!((Boolean) this.parametersNeedMFVCFlattening.getValue()).booleanValue()) {
            jk.m6316("Check if parametersNeedMFVCFlattening is true before");
            return 0;
        }
        if (!UtilKt.getNeedsMultiFieldValueClassFlattening(parameter.getType())) {
            return 1;
        }
        KType type = parameter.getType();
        type.getClass();
        List<Method> mfvcUnboxMethods = ValueClassAwareCallerKt.getMfvcUnboxMethods(TypeSubstitutionKt.asSimpleType(((DescriptorKType) type).getType()));
        mfvcUnboxMethods.getClass();
        return mfvcUnboxMethods.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parametersNeedMFVCFlattening$lambda$0(DescriptorKCallable descriptorKCallable) {
        List<KParameter> parameters = descriptorKCallable.getParameters();
        if (parameters != null && parameters.isEmpty()) {
            return false;
        }
        Iterator<T> it = parameters.iterator();
        while (it.hasNext()) {
            if (UtilKt.getNeedsMultiFieldValueClassFlattening(((KParameter) it.next()).getType())) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KCallable
    public R call(Object... args) {
        args.getClass();
        try {
            return (R) getCaller().call(args);
        } catch (IllegalAccessException e) {
            throw new IllegalCallableAccessException(e);
        }
    }

    @Override // kotlin.reflect.KCallable
    public R callBy(Map<KParameter, ? extends Object> args) {
        args.getClass();
        return isAnnotationConstructor() ? callAnnotationConstructor(args) : callDefaultMethod(args, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0108, code lost:
    
        return null;
     */
    @Override // kotlin.reflect.jvm.internal.ReflectKCallable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public R callDefaultMethod(Map<KParameter, ? extends Object> args, bx continuationArgument) {
        args.getClass();
        List<KParameter> parameters = getParameters();
        boolean z = false;
        if (parameters.isEmpty()) {
            try {
                return (R) getCaller().call(isSuspend() ? new bx[]{continuationArgument} : new bx[0]);
            } catch (IllegalAccessException e) {
                throw new IllegalCallableAccessException(e);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters.size();
        Object[] absentArguments = getAbsentArguments();
        if (isSuspend()) {
            absentArguments[parameters.size()] = continuationArgument;
        }
        boolean booleanValue = ((Boolean) this.parametersNeedMFVCFlattening.getValue()).booleanValue();
        Iterator<KParameter> it = parameters.iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                KParameter next = it.next();
                int parameterTypeSize = booleanValue ? getParameterTypeSize(next) : 1;
                if (args.containsKey(next)) {
                    absentArguments[next.getIndex()] = args.get(next);
                } else if (next.isOptional()) {
                    if (booleanValue) {
                        int i3 = i2 + parameterTypeSize;
                        for (int i4 = i2; i4 < i3; i4++) {
                            int i5 = (i4 / 32) + size;
                            Object obj = absentArguments[i5];
                            obj.getClass();
                            absentArguments[i5] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i4 % 32)));
                        }
                    } else {
                        int i6 = (i2 / 32) + size;
                        Object obj2 = absentArguments[i6];
                        obj2.getClass();
                        absentArguments[i6] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i2 % 32)));
                    }
                    z = true;
                } else if (!next.isVararg()) {
                    vk0.m9707(next, "No argument provided for a required parameter: ");
                    break;
                }
                if (next.getKind() == KParameter.Kind.VALUE) {
                    i2 += parameterTypeSize;
                }
            } else {
                if (!z) {
                    try {
                        return (R) getCaller().call(Arrays.copyOf(absentArguments, size));
                    } catch (IllegalAccessException e2) {
                        throw new IllegalCallableAccessException(e2);
                    }
                }
                Caller<?> defaultCaller = getDefaultCaller();
                if (defaultCaller != null) {
                    try {
                        return (R) defaultCaller.call(absentArguments);
                    } catch (IllegalAccessException e3) {
                        throw new IllegalCallableAccessException(e3);
                    }
                }
                mw.m7331(getDescriptor(), "This callable does not support a default call: ");
            }
        }
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        List<Annotation> invoke = this._annotations.invoke();
        invoke.getClass();
        return invoke;
    }

    public abstract CallableMemberDescriptor getDescriptor();

    @Override // kotlin.reflect.KCallable
    public List<KParameter> getParameters() {
        ArrayList<KParameter> invoke = this._parameters.invoke();
        invoke.getClass();
        return invoke;
    }

    @Override // kotlin.reflect.jvm.internal.ReflectKCallable
    public List<KParameter> getReceiverParameters() {
        ArrayList<KParameter> invoke = this._receiverParameters.invoke();
        invoke.getClass();
        return invoke;
    }

    @Override // kotlin.reflect.KCallable
    public KType getReturnType() {
        DescriptorKType invoke = this._returnType.invoke();
        invoke.getClass();
        return invoke;
    }

    @Override // kotlin.reflect.jvm.internal.KTypeParameterOwnerImpl, kotlin.reflect.KCallable
    public List<KTypeParameter> getTypeParameters() {
        List<KTypeParameterImpl> invoke = this._typeParameters.invoke();
        invoke.getClass();
        return invoke;
    }

    @Override // kotlin.reflect.KCallable
    public KVisibility getVisibility() {
        DescriptorVisibility visibility = getDescriptor().getVisibility();
        visibility.getClass();
        return UtilKt.toKVisibility(visibility);
    }

    @Override // kotlin.reflect.KCallable
    public boolean isAbstract() {
        return getDescriptor().getModality() == Modality.ABSTRACT;
    }

    public final boolean isAnnotationConstructor() {
        return y21.m9980(getName(), "<init>") && getContainer().getJClass().isAnnotation();
    }

    @Override // kotlin.reflect.KCallable
    public boolean isFinal() {
        return getDescriptor().getModality() == Modality.FINAL;
    }

    @Override // kotlin.reflect.KCallable
    public boolean isOpen() {
        return getDescriptor().getModality() == Modality.OPEN;
    }
}
