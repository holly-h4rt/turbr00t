package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import i.jj2;
import i.jk;
import i.lr;
import i.mq0;
import i.mr;
import i.nr;
import i.ut1;
import i.xf0;
import i.y21;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.DeprecationCausedByFunctionNInfo;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JavaDescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DescriptorBasedDeprecationInfoKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class SignatureEnhancement {
    private final JavaTypeEnhancement typeEnhancement;

    public SignatureEnhancement(JavaTypeEnhancement javaTypeEnhancement) {
        javaTypeEnhancement.getClass();
        this.typeEnhancement = javaTypeEnhancement;
    }

    private final boolean containsFunctionN(KotlinType kotlinType) {
        return TypeUtils.contains(kotlinType, new mq0() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$4
            @Override // i.mq0
            public Object invoke(Object obj) {
                Boolean containsFunctionN$lambda$0;
                containsFunctionN$lambda$0 = SignatureEnhancement.containsFunctionN$lambda$0((UnwrappedType) obj);
                return containsFunctionN$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean containsFunctionN$lambda$0(UnwrappedType unwrappedType) {
        ClassifierDescriptor mo11013getDeclarationDescriptor = unwrappedType.getConstructor().mo11013getDeclarationDescriptor();
        if (mo11013getDeclarationDescriptor == null) {
            return Boolean.FALSE;
        }
        Name name = mo11013getDeclarationDescriptor.getName();
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
        return Boolean.valueOf(y21.m9980(name, javaToKotlinClassMap.getFUNCTION_N_FQ_NAME().shortName()) && y21.m9980(DescriptorUtilsKt.fqNameOrNull(mo11013getDeclarationDescriptor), javaToKotlinClassMap.getFUNCTION_N_FQ_NAME()));
    }

    private final KotlinType enhance(CallableMemberDescriptor callableMemberDescriptor, Annotated annotated, boolean z, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, TypeEnhancementInfo typeEnhancementInfo, boolean z2, mq0 mq0Var) {
        SignatureParts signatureParts = new SignatureParts(annotated, z, lazyJavaResolverContext, annotationQualifierApplicabilityType, false, 16, null);
        KotlinType kotlinType = (KotlinType) mq0Var.invoke(callableMemberDescriptor);
        Collection<? extends CallableMemberDescriptor> overriddenDescriptors = callableMemberDescriptor.getOverriddenDescriptors();
        overriddenDescriptors.getClass();
        ArrayList arrayList = new ArrayList(nr.m7566(overriddenDescriptors, 10));
        for (CallableMemberDescriptor callableMemberDescriptor2 : overriddenDescriptors) {
            callableMemberDescriptor2.getClass();
            arrayList.add((KotlinType) mq0Var.invoke(callableMemberDescriptor2));
        }
        return enhance(signatureParts, kotlinType, arrayList, typeEnhancementInfo, z2);
    }

    private final KotlinType enhance(SignatureParts signatureParts, KotlinType kotlinType, List<? extends KotlinType> list, TypeEnhancementInfo typeEnhancementInfo, boolean z) {
        return this.typeEnhancement.enhance(kotlinType, signatureParts.computeIndexedQualifiers(kotlinType, list, typeEnhancementInfo, z), signatureParts.getSkipRawTypeArguments());
    }

    public static /* synthetic */ KotlinType enhance$default(SignatureEnhancement signatureEnhancement, CallableMemberDescriptor callableMemberDescriptor, Annotated annotated, boolean z, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, TypeEnhancementInfo typeEnhancementInfo, boolean z2, mq0 mq0Var, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            z2 = false;
        }
        return signatureEnhancement.enhance(callableMemberDescriptor, annotated, z, lazyJavaResolverContext, annotationQualifierApplicabilityType, typeEnhancementInfo, z2, mq0Var);
    }

    public static /* synthetic */ KotlinType enhance$default(SignatureEnhancement signatureEnhancement, SignatureParts signatureParts, KotlinType kotlinType, List list, TypeEnhancementInfo typeEnhancementInfo, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            typeEnhancementInfo = null;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        return signatureEnhancement.enhance(signatureParts, kotlinType, list, typeEnhancementInfo, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final <D extends CallableMemberDescriptor> D enhanceSignature(D d, LazyJavaResolverContext lazyJavaResolverContext) {
        D d2;
        KotlinType kotlinType;
        PredefinedFunctionEnhancementInfo predefinedFunctionEnhancementInfo;
        KotlinType enhance$default;
        KotlinType returnType;
        ut1 ut1Var;
        Iterator it;
        KotlinType type;
        List<TypeEnhancementInfo> parametersInfo;
        String errorsSinceLanguageVersion;
        PropertyDescriptorImpl propertyDescriptorImpl;
        PropertyGetterDescriptorImpl getter;
        if (!(d instanceof JavaCallableMemberDescriptor)) {
            return d;
        }
        if (d.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && d.getOriginal().getOverriddenDescriptors().size() == 1) {
            return d;
        }
        LazyJavaResolverContext copyWithNewDefaultTypeQualifiers = ContextKt.copyWithNewDefaultTypeQualifiers(lazyJavaResolverContext, getDefaultAnnotations(d, lazyJavaResolverContext));
        if (!(d instanceof JavaPropertyDescriptor) || (getter = (propertyDescriptorImpl = (PropertyDescriptorImpl) d).getGetter()) == null || getter.isDefault()) {
            d2 = d;
        } else {
            PropertyGetterDescriptorImpl getter2 = propertyDescriptorImpl.getGetter();
            getter2.getClass();
            d2 = getter2;
        }
        if (d.getExtensionReceiverParameter() != null) {
            FunctionDescriptor functionDescriptor = d2 instanceof FunctionDescriptor ? (FunctionDescriptor) d2 : null;
            kotlinType = enhanceValueParameter(d, functionDescriptor != null ? (ValueParameterDescriptor) functionDescriptor.getUserData(JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER) : null, copyWithNewDefaultTypeQualifiers, null, false, new mq0() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$0
                @Override // i.mq0
                public Object invoke(Object obj) {
                    KotlinType enhanceSignature$lambda$0;
                    enhanceSignature$lambda$0 = SignatureEnhancement.enhanceSignature$lambda$0((CallableMemberDescriptor) obj);
                    return enhanceSignature$lambda$0;
                }
            });
        } else {
            kotlinType = null;
        }
        JavaMethodDescriptor javaMethodDescriptor = d instanceof JavaMethodDescriptor ? (JavaMethodDescriptor) d : null;
        int i2 = 0;
        if (javaMethodDescriptor != null) {
            SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
            DeclarationDescriptor containingDeclaration = javaMethodDescriptor.getContainingDeclaration();
            containingDeclaration.getClass();
            String signature = MethodSignatureBuildingUtilsKt.signature(signatureBuildingComponents, (ClassDescriptor) containingDeclaration, MethodSignatureMappingKt.computeJvmDescriptor$default(javaMethodDescriptor, false, false, 3, null));
            if (signature != null) {
                PredefinedFunctionEnhancementInfo predefinedFunctionEnhancementInfo2 = PredefinedEnhancementInfoKt.getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE().get(signature);
                if (predefinedFunctionEnhancementInfo2 == null) {
                    predefinedFunctionEnhancementInfo2 = null;
                } else {
                    if (predefinedFunctionEnhancementInfo2.getErrorsSinceLanguageVersion() != null && ((errorsSinceLanguageVersion = predefinedFunctionEnhancementInfo2.getErrorsSinceLanguageVersion()) == null || !jj2.m6307(errorsSinceLanguageVersion, "2.", false))) {
                        jk.m6318("Check failed.");
                        return null;
                    }
                    if (predefinedFunctionEnhancementInfo2.getErrorsSinceLanguageVersion() != null) {
                        predefinedFunctionEnhancementInfo2 = predefinedFunctionEnhancementInfo2.getWarningModeClone();
                    }
                }
                predefinedFunctionEnhancementInfo = predefinedFunctionEnhancementInfo2;
                if (predefinedFunctionEnhancementInfo != null) {
                    predefinedFunctionEnhancementInfo.getParametersInfo().size();
                    ((JavaMethodDescriptor) d).getValueParameters().size();
                }
                boolean z = (!UtilsKt.isJspecifyEnabledInStrictMode(lazyJavaResolverContext.getComponents().getJavaTypeEnhancementState()) || copyWithNewDefaultTypeQualifiers.getComponents().getSettings().getIgnoreNullabilityForErasedValueParameters()) && UtilsKt.hasErasedValueParameters(d);
                List<ValueParameterDescriptor> valueParameters = d2.getValueParameters();
                valueParameters.getClass();
                ArrayList arrayList = new ArrayList(nr.m7566(valueParameters, 10));
                for (final ValueParameterDescriptor valueParameterDescriptor : valueParameters) {
                    arrayList.add(enhanceValueParameter(d, valueParameterDescriptor, copyWithNewDefaultTypeQualifiers, (predefinedFunctionEnhancementInfo == null || (parametersInfo = predefinedFunctionEnhancementInfo.getParametersInfo()) == null) ? null : (TypeEnhancementInfo) lr.m6816(valueParameterDescriptor.getIndex(), parametersInfo), z, new mq0(valueParameterDescriptor) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$1
                        private final ValueParameterDescriptor arg$0;

                        {
                            this.arg$0 = valueParameterDescriptor;
                        }

                        @Override // i.mq0
                        public Object invoke(Object obj) {
                            KotlinType enhanceSignature$lambda$4$0;
                            enhanceSignature$lambda$4$0 = SignatureEnhancement.enhanceSignature$lambda$4$0(this.arg$0, (CallableMemberDescriptor) obj);
                            return enhanceSignature$lambda$4$0;
                        }
                    }));
                }
                PropertyDescriptor propertyDescriptor = !(d instanceof PropertyDescriptor) ? (PropertyDescriptor) d : null;
                enhance$default = enhance$default(this, d, d2, true, copyWithNewDefaultTypeQualifiers, (propertyDescriptor == null && JavaDescriptorUtilKt.isJavaField(propertyDescriptor)) ? AnnotationQualifierApplicabilityType.FIELD : AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE, predefinedFunctionEnhancementInfo == null ? predefinedFunctionEnhancementInfo.getReturnTypeInfo() : null, false, new mq0() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$2
                    @Override // i.mq0
                    public Object invoke(Object obj) {
                        KotlinType enhanceSignature$lambda$5;
                        enhanceSignature$lambda$5 = SignatureEnhancement.enhanceSignature$lambda$5((CallableMemberDescriptor) obj);
                        return enhanceSignature$lambda$5;
                    }
                }, 32, null);
                returnType = d.getReturnType();
                returnType.getClass();
                if (!containsFunctionN(returnType)) {
                    ReceiverParameterDescriptor extensionReceiverParameter = d.getExtensionReceiverParameter();
                    if (!((extensionReceiverParameter == null || (type = extensionReceiverParameter.getType()) == null) ? false : containsFunctionN(type))) {
                        List<ValueParameterDescriptor> valueParameters2 = d.getValueParameters();
                        valueParameters2.getClass();
                        if (!valueParameters2.isEmpty()) {
                            Iterator<T> it2 = valueParameters2.iterator();
                            while (it2.hasNext()) {
                                KotlinType type2 = ((ValueParameterDescriptor) it2.next()).getType();
                                type2.getClass();
                                if (!containsFunctionN(type2)) {
                                }
                            }
                        }
                        ut1Var = null;
                        if (kotlinType == null && enhance$default == null) {
                            if (!arrayList.isEmpty()) {
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    if (((KotlinType) it3.next()) != null) {
                                        break;
                                    }
                                }
                            }
                            if (ut1Var == null) {
                                return d;
                            }
                        }
                        JavaCallableMemberDescriptor javaCallableMemberDescriptor = (JavaCallableMemberDescriptor) d;
                        if (kotlinType == null) {
                            ReceiverParameterDescriptor extensionReceiverParameter2 = d.getExtensionReceiverParameter();
                            kotlinType = extensionReceiverParameter2 != null ? extensionReceiverParameter2.getType() : null;
                        }
                        ArrayList arrayList2 = new ArrayList(nr.m7566(arrayList, 10));
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                mr.m7317();
                                throw null;
                            }
                            KotlinType kotlinType2 = (KotlinType) next;
                            if (kotlinType2 == null) {
                                kotlinType2 = d.getValueParameters().get(i2).getType();
                                kotlinType2.getClass();
                            }
                            arrayList2.add(kotlinType2);
                            i2 = i3;
                        }
                        if (enhance$default == null) {
                            enhance$default = d.getReturnType();
                            enhance$default.getClass();
                        }
                        JavaCallableMemberDescriptor enhance = javaCallableMemberDescriptor.enhance(kotlinType, arrayList2, enhance$default, ut1Var);
                        enhance.getClass();
                        return enhance;
                    }
                }
                ut1Var = new ut1(DescriptorBasedDeprecationInfoKt.getDEPRECATED_FUNCTION_KEY(), new DeprecationCausedByFunctionNInfo(d));
                if (kotlinType == null) {
                    if (!arrayList.isEmpty()) {
                    }
                    if (ut1Var == null) {
                    }
                }
                JavaCallableMemberDescriptor javaCallableMemberDescriptor2 = (JavaCallableMemberDescriptor) d;
                if (kotlinType == null) {
                }
                ArrayList arrayList22 = new ArrayList(nr.m7566(arrayList, 10));
                it = arrayList.iterator();
                while (it.hasNext()) {
                }
                if (enhance$default == null) {
                }
                JavaCallableMemberDescriptor enhance2 = javaCallableMemberDescriptor2.enhance(kotlinType, arrayList22, enhance$default, ut1Var);
                enhance2.getClass();
                return enhance2;
            }
        }
        predefinedFunctionEnhancementInfo = null;
        if (predefinedFunctionEnhancementInfo != null) {
        }
        if (UtilsKt.isJspecifyEnabledInStrictMode(lazyJavaResolverContext.getComponents().getJavaTypeEnhancementState())) {
        }
        List<ValueParameterDescriptor> valueParameters3 = d2.getValueParameters();
        valueParameters3.getClass();
        ArrayList arrayList3 = new ArrayList(nr.m7566(valueParameters3, 10));
        while (r8.hasNext()) {
        }
        if (!(d instanceof PropertyDescriptor)) {
        }
        enhance$default = enhance$default(this, d, d2, true, copyWithNewDefaultTypeQualifiers, (propertyDescriptor == null && JavaDescriptorUtilKt.isJavaField(propertyDescriptor)) ? AnnotationQualifierApplicabilityType.FIELD : AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE, predefinedFunctionEnhancementInfo == null ? predefinedFunctionEnhancementInfo.getReturnTypeInfo() : null, false, new mq0() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$2
            @Override // i.mq0
            public Object invoke(Object obj) {
                KotlinType enhanceSignature$lambda$5;
                enhanceSignature$lambda$5 = SignatureEnhancement.enhanceSignature$lambda$5((CallableMemberDescriptor) obj);
                return enhanceSignature$lambda$5;
            }
        }, 32, null);
        returnType = d.getReturnType();
        returnType.getClass();
        if (!containsFunctionN(returnType)) {
        }
        ut1Var = new ut1(DescriptorBasedDeprecationInfoKt.getDEPRECATED_FUNCTION_KEY(), new DeprecationCausedByFunctionNInfo(d));
        if (kotlinType == null) {
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptor22 = (JavaCallableMemberDescriptor) d;
        if (kotlinType == null) {
        }
        ArrayList arrayList222 = new ArrayList(nr.m7566(arrayList3, 10));
        it = arrayList3.iterator();
        while (it.hasNext()) {
        }
        if (enhance$default == null) {
        }
        JavaCallableMemberDescriptor enhance22 = javaCallableMemberDescriptor22.enhance(kotlinType, arrayList222, enhance$default, ut1Var);
        enhance22.getClass();
        return enhance22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType enhanceSignature$lambda$0(CallableMemberDescriptor callableMemberDescriptor) {
        callableMemberDescriptor.getClass();
        ReceiverParameterDescriptor extensionReceiverParameter = callableMemberDescriptor.getExtensionReceiverParameter();
        extensionReceiverParameter.getClass();
        KotlinType type = extensionReceiverParameter.getType();
        type.getClass();
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType enhanceSignature$lambda$4$0(ValueParameterDescriptor valueParameterDescriptor, CallableMemberDescriptor callableMemberDescriptor) {
        callableMemberDescriptor.getClass();
        KotlinType type = callableMemberDescriptor.getValueParameters().get(valueParameterDescriptor.getIndex()).getType();
        type.getClass();
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType enhanceSignature$lambda$5(CallableMemberDescriptor callableMemberDescriptor) {
        callableMemberDescriptor.getClass();
        KotlinType returnType = callableMemberDescriptor.getReturnType();
        returnType.getClass();
        return returnType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enhanceTypeParameterBounds$lambda$0$0(UnwrappedType unwrappedType) {
        unwrappedType.getClass();
        return unwrappedType instanceof RawType;
    }

    private final KotlinType enhanceValueParameter(CallableMemberDescriptor callableMemberDescriptor, ValueParameterDescriptor valueParameterDescriptor, LazyJavaResolverContext lazyJavaResolverContext, TypeEnhancementInfo typeEnhancementInfo, boolean z, mq0 mq0Var) {
        LazyJavaResolverContext copyWithNewDefaultTypeQualifiers;
        return enhance(callableMemberDescriptor, valueParameterDescriptor, false, (valueParameterDescriptor == null || (copyWithNewDefaultTypeQualifiers = ContextKt.copyWithNewDefaultTypeQualifiers(lazyJavaResolverContext, valueParameterDescriptor.getAnnotations())) == null) ? lazyJavaResolverContext : copyWithNewDefaultTypeQualifiers, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, typeEnhancementInfo, z, mq0Var);
    }

    private final <D extends CallableMemberDescriptor> Annotations getDefaultAnnotations(D d, LazyJavaResolverContext lazyJavaResolverContext) {
        ClassifierDescriptor topLevelContainingClassifier = DescriptorUtilKt.getTopLevelContainingClassifier(d);
        if (topLevelContainingClassifier != null) {
            LazyJavaClassDescriptor lazyJavaClassDescriptor = topLevelContainingClassifier instanceof LazyJavaClassDescriptor ? (LazyJavaClassDescriptor) topLevelContainingClassifier : null;
            List<JavaAnnotation> moduleAnnotations = lazyJavaClassDescriptor != null ? lazyJavaClassDescriptor.getModuleAnnotations() : null;
            if (moduleAnnotations != null && !moduleAnnotations.isEmpty()) {
                ArrayList arrayList = new ArrayList(nr.m7566(moduleAnnotations, 10));
                Iterator<T> it = moduleAnnotations.iterator();
                while (it.hasNext()) {
                    arrayList.add(new LazyJavaAnnotationDescriptor(lazyJavaResolverContext, (JavaAnnotation) it.next(), true));
                }
                return Annotations.Companion.create(lr.m6844(d.getAnnotations(), arrayList));
            }
        }
        return d.getAnnotations();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <D extends CallableMemberDescriptor> Collection<D> enhanceSignatures(LazyJavaResolverContext lazyJavaResolverContext, Collection<? extends D> collection) {
        lazyJavaResolverContext.getClass();
        collection.getClass();
        ArrayList arrayList = new ArrayList(nr.m7566(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(enhanceSignature((CallableMemberDescriptor) it.next(), lazyJavaResolverContext));
        }
        return arrayList;
    }

    public final KotlinType enhanceSuperType(KotlinType kotlinType, LazyJavaResolverContext lazyJavaResolverContext) {
        kotlinType.getClass();
        lazyJavaResolverContext.getClass();
        KotlinType enhance$default = enhance$default(this, new SignatureParts(null, false, lazyJavaResolverContext, AnnotationQualifierApplicabilityType.TYPE_USE, true), kotlinType, xf0.f16260, null, false, 12, null);
        return enhance$default == null ? kotlinType : enhance$default;
    }

    public final List<KotlinType> enhanceTypeParameterBounds(TypeParameterDescriptor typeParameterDescriptor, List<? extends KotlinType> list, LazyJavaResolverContext lazyJavaResolverContext) {
        SignatureEnhancement signatureEnhancement;
        typeParameterDescriptor.getClass();
        list.getClass();
        lazyJavaResolverContext.getClass();
        ArrayList arrayList = new ArrayList(nr.m7566(list, 10));
        for (KotlinType kotlinType : list) {
            if (TypeUtilsKt.contains(kotlinType, new mq0() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$3
                @Override // i.mq0
                public Object invoke(Object obj) {
                    boolean enhanceTypeParameterBounds$lambda$0$0;
                    enhanceTypeParameterBounds$lambda$0$0 = SignatureEnhancement.enhanceTypeParameterBounds$lambda$0$0((UnwrappedType) obj);
                    return Boolean.valueOf(enhanceTypeParameterBounds$lambda$0$0);
                }
            })) {
                signatureEnhancement = this;
            } else {
                signatureEnhancement = this;
                KotlinType enhance$default = enhance$default(signatureEnhancement, new SignatureParts(typeParameterDescriptor, false, lazyJavaResolverContext, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false, 16, null), kotlinType, xf0.f16260, null, false, 12, null);
                if (enhance$default != null) {
                    kotlinType = enhance$default;
                }
            }
            arrayList.add(kotlinType);
            this = signatureEnhancement;
        }
        return arrayList;
    }
}
