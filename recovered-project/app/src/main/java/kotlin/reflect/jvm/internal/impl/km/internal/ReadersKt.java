package kotlin.reflect.jvm.internal.impl.km.internal;

import i.e30;
import i.jk;
import i.jw0;
import i.xf0;
import i.y21;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.km.InconsistentKotlinMetadataException;
import kotlin.reflect.jvm.internal.impl.km.KmAnnotation;
import kotlin.reflect.jvm.internal.impl.km.KmClass;
import kotlin.reflect.jvm.internal.impl.km.KmClassifier;
import kotlin.reflect.jvm.internal.impl.km.KmConstantValue;
import kotlin.reflect.jvm.internal.impl.km.KmConstructor;
import kotlin.reflect.jvm.internal.impl.km.KmContract;
import kotlin.reflect.jvm.internal.impl.km.KmDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.km.KmEffect;
import kotlin.reflect.jvm.internal.impl.km.KmEffectExpression;
import kotlin.reflect.jvm.internal.impl.km.KmEffectInvocationKind;
import kotlin.reflect.jvm.internal.impl.km.KmEffectType;
import kotlin.reflect.jvm.internal.impl.km.KmEnumEntry;
import kotlin.reflect.jvm.internal.impl.km.KmFlexibleTypeUpperBound;
import kotlin.reflect.jvm.internal.impl.km.KmFunction;
import kotlin.reflect.jvm.internal.impl.km.KmLambda;
import kotlin.reflect.jvm.internal.impl.km.KmPackage;
import kotlin.reflect.jvm.internal.impl.km.KmProperty;
import kotlin.reflect.jvm.internal.impl.km.KmType;
import kotlin.reflect.jvm.internal.impl.km.KmTypeAlias;
import kotlin.reflect.jvm.internal.impl.km.KmTypeParameter;
import kotlin.reflect.jvm.internal.impl.km.KmTypeProjection;
import kotlin.reflect.jvm.internal.impl.km.KmValueParameter;
import kotlin.reflect.jvm.internal.impl.km.KmVariance;
import kotlin.reflect.jvm.internal.impl.km.KmVersion;
import kotlin.reflect.jvm.internal.impl.km.KmVersionRequirement;
import kotlin.reflect.jvm.internal.impl.km.KmVersionRequirementLevel;
import kotlin.reflect.jvm.internal.impl.km.KmVersionRequirementVersionKind;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.MetadataExtensions;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ReadersKt {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;

        static {
            int[] iArr = new int[ProtoBuf.TypeParameter.Variance.values().length];
            try {
                iArr[ProtoBuf.TypeParameter.Variance.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.TypeParameter.Variance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.TypeParameter.Variance.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProtoBuf.Type.Argument.Projection.values().length];
            try {
                iArr2[ProtoBuf.Type.Argument.Projection.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ProtoBuf.Type.Argument.Projection.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ProtoBuf.Type.Argument.Projection.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ProtoBuf.Type.Argument.Projection.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ProtoBuf.VersionRequirement.VersionKind.values().length];
            try {
                iArr3[ProtoBuf.VersionRequirement.VersionKind.LANGUAGE_VERSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[ProtoBuf.VersionRequirement.VersionKind.COMPILER_VERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ProtoBuf.VersionRequirement.VersionKind.API_VERSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[e30.values().length];
            try {
                iArr4[0] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[1] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[2] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[ProtoBuf.Effect.EffectType.values().length];
            try {
                iArr5[ProtoBuf.Effect.EffectType.RETURNS_CONSTANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr5[ProtoBuf.Effect.EffectType.CALLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[ProtoBuf.Effect.EffectType.RETURNS_NOT_NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[ProtoBuf.Effect.InvocationKind.values().length];
            try {
                iArr6[ProtoBuf.Effect.InvocationKind.AT_MOST_ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr6[ProtoBuf.Effect.InvocationKind.EXACTLY_ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr6[ProtoBuf.Effect.InvocationKind.AT_LEAST_ONCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[ProtoBuf.Expression.ConstantValue.values().length];
            try {
                iArr7[ProtoBuf.Expression.ConstantValue.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr7[ProtoBuf.Expression.ConstantValue.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr7[ProtoBuf.Expression.ConstantValue.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$6 = iArr7;
        }
    }

    public static final int getDefaultPropertyAccessorFlags(int i2) {
        Boolean bool = Flags.HAS_ANNOTATIONS.get(i2);
        bool.getClass();
        return Flags.getAccessorFlags(bool.booleanValue(), Flags.VISIBILITY.get(i2), Flags.MODALITY.get(i2), false, false, false);
    }

    public static final int getPropertyGetterFlags(ProtoBuf.Property property) {
        property.getClass();
        return property.hasGetterFlags() ? property.getGetterFlags() : getDefaultPropertyAccessorFlags(property.getFlags());
    }

    public static final int getPropertySetterFlags(ProtoBuf.Property property) {
        property.getClass();
        return property.hasSetterFlags() ? property.getSetterFlags() : getDefaultPropertyAccessorFlags(property.getFlags());
    }

    private static final int getTypeFlags(ProtoBuf.Type type) {
        boolean nullable = type.getNullable();
        return (nullable ? 1 : 0) + (type.getFlags() << 1);
    }

    private static final int getTypeParameterFlags(ProtoBuf.TypeParameter typeParameter) {
        return typeParameter.getReified() ? 1 : 0;
    }

    private static final KmValueParameter legacyCtxReceiverToParameter(KmType kmType) {
        KmValueParameter kmValueParameter = new KmValueParameter(0, "_");
        kmValueParameter.setType(kmType);
        return kmValueParameter;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        if (r2 == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final ProtoBuf.Type loadInlineClassUnderlyingType(ProtoBuf.Class r7, ReadContext readContext) {
        ProtoBuf.Type inlineClassUnderlyingType = ProtoTypeTableUtilKt.inlineClassUnderlyingType(r7, readContext.getTypes());
        if (inlineClassUnderlyingType != null) {
            return inlineClassUnderlyingType;
        }
        if (r7.hasInlineClassUnderlyingPropertyName()) {
            List<ProtoBuf.Property> propertyList = r7.getPropertyList();
            propertyList.getClass();
            Iterator<T> it = propertyList.iterator();
            boolean z = false;
            Object obj = null;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    ProtoBuf.Property property = (ProtoBuf.Property) next;
                    property.getClass();
                    if (ProtoTypeTableUtilKt.receiverType(property, readContext.getTypes()) == null && y21.m9980(readContext.get(property.getName()), readContext.get(r7.getInlineClassUnderlyingPropertyName()))) {
                        if (z) {
                            break;
                        }
                        z = true;
                        obj = next;
                    }
                }
            }
            obj = null;
            ProtoBuf.Property property2 = (ProtoBuf.Property) obj;
            if (property2 != null) {
                return ProtoTypeTableUtilKt.returnType(property2, readContext.getTypes());
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r6 != 3) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final KmVersionRequirement readVersionRequirement(int i2, ReadContext readContext) {
        ProtoBuf.VersionRequirement.VersionKind kind;
        KmVersionRequirementVersionKind kmVersionRequirementVersionKind;
        KmVersionRequirementLevel kmVersionRequirementLevel;
        KmVersionRequirement kmVersionRequirement = new KmVersionRequirement();
        VersionRequirement create = VersionRequirement.Companion.create(i2, readContext.getStrings(), readContext.getVersionRequirements$kotlin_metadata());
        if (create != null) {
            kind = create.getKind();
        } else {
            if (!readContext.getIgnoreUnknownVersionRequirements$kotlin_metadata()) {
                throw new InconsistentKotlinMetadataException("No VersionRequirement with the given id in the table", null, 2, null);
            }
            kind = null;
        }
        int i3 = kind == null ? -1 : WhenMappings.$EnumSwitchMapping$2[kind.ordinal()];
        if (i3 == -1) {
            kmVersionRequirementVersionKind = KmVersionRequirementVersionKind.UNKNOWN;
        } else if (i3 == 1) {
            kmVersionRequirementVersionKind = KmVersionRequirementVersionKind.LANGUAGE_VERSION;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    kmVersionRequirementVersionKind = KmVersionRequirementVersionKind.API_VERSION;
                }
                jw0.m6365();
                return null;
            }
            kmVersionRequirementVersionKind = KmVersionRequirementVersionKind.COMPILER_VERSION;
        }
        e30 level = create != null ? create.getLevel() : null;
        int i4 = level == null ? -1 : WhenMappings.$EnumSwitchMapping$3[level.ordinal()];
        if (i4 != -1) {
            if (i4 == 1) {
                kmVersionRequirementLevel = KmVersionRequirementLevel.WARNING;
            } else if (i4 == 2) {
                kmVersionRequirementLevel = KmVersionRequirementLevel.ERROR;
            }
            kmVersionRequirement.setKind(kmVersionRequirementVersionKind);
            kmVersionRequirement.setLevel(kmVersionRequirementLevel);
            kmVersionRequirement.setErrorCode(create == null ? create.getErrorCode() : null);
            kmVersionRequirement.setMessage(create != null ? create.getMessage() : null);
            if (create != null || (r8 = create.getVersion()) == null) {
                VersionRequirement.Version version = VersionRequirement.Version.INFINITY;
            }
            kmVersionRequirement.setVersion(new KmVersion(version.component1(), version.component2(), version.component3()));
            return kmVersionRequirement;
        }
        kmVersionRequirementLevel = KmVersionRequirementLevel.HIDDEN;
        kmVersionRequirement.setKind(kmVersionRequirementVersionKind);
        kmVersionRequirement.setLevel(kmVersionRequirementLevel);
        kmVersionRequirement.setErrorCode(create == null ? create.getErrorCode() : null);
        kmVersionRequirement.setMessage(create != null ? create.getMessage() : null);
        if (create != null) {
        }
        VersionRequirement.Version version2 = VersionRequirement.Version.INFINITY;
        kmVersionRequirement.setVersion(new KmVersion(version2.component1(), version2.component2(), version2.component3()));
        return kmVersionRequirement;
    }

    public static final KmClass toKmClass(ProtoBuf.Class r10, NameResolver nameResolver, boolean z, List<? extends Object> list) {
        r10.getClass();
        nameResolver.getClass();
        list.getClass();
        KmClass kmClass = new KmClass();
        ProtoBuf.TypeTable typeTable = r10.getTypeTable();
        typeTable.getClass();
        TypeTable typeTable2 = new TypeTable(typeTable);
        VersionRequirementTable.Companion companion = VersionRequirementTable.Companion;
        ProtoBuf.VersionRequirementTable versionRequirementTable = r10.getVersionRequirementTable();
        versionRequirementTable.getClass();
        ReadContext readContext = new ReadContext(nameResolver, typeTable2, companion.create(versionRequirementTable), z, null, list, 16, null);
        List<ProtoBuf.TypeParameter> typeParameterList = r10.getTypeParameterList();
        typeParameterList.getClass();
        ReadContext withTypeParameters$kotlin_metadata = readContext.withTypeParameters$kotlin_metadata(typeParameterList);
        kmClass.setFlags$kotlin_metadata(r10.getFlags());
        kmClass.setName(withTypeParameters$kotlin_metadata.className$kotlin_metadata(r10.getFqName()));
        List<ProtoBuf.TypeParameter> typeParameterList2 = r10.getTypeParameterList();
        typeParameterList2.getClass();
        List<KmTypeParameter> typeParameters = kmClass.getTypeParameters();
        for (ProtoBuf.TypeParameter typeParameter : typeParameterList2) {
            typeParameter.getClass();
            typeParameters.add(toKmTypeParameter(typeParameter, withTypeParameters$kotlin_metadata));
        }
        List<ProtoBuf.Type> supertypes = ProtoTypeTableUtilKt.supertypes(r10, withTypeParameters$kotlin_metadata.getTypes());
        List<KmType> supertypes2 = kmClass.getSupertypes();
        Iterator<T> it = supertypes.iterator();
        while (it.hasNext()) {
            supertypes2.add(toKmType((ProtoBuf.Type) it.next(), withTypeParameters$kotlin_metadata));
        }
        List<ProtoBuf.Constructor> constructorList = r10.getConstructorList();
        constructorList.getClass();
        List<KmConstructor> constructors = kmClass.getConstructors();
        for (ProtoBuf.Constructor constructor : constructorList) {
            constructor.getClass();
            constructors.add(toKmConstructor(constructor, withTypeParameters$kotlin_metadata));
        }
        List<ProtoBuf.Function> functionList = r10.getFunctionList();
        functionList.getClass();
        List<ProtoBuf.Property> propertyList = r10.getPropertyList();
        propertyList.getClass();
        List<ProtoBuf.TypeAlias> typeAliasList = r10.getTypeAliasList();
        typeAliasList.getClass();
        visitDeclarations(kmClass, functionList, propertyList, typeAliasList, withTypeParameters$kotlin_metadata);
        if (r10.hasCompanionObjectName()) {
            kmClass.setCompanionObject(withTypeParameters$kotlin_metadata.get(r10.getCompanionObjectName()));
        }
        List<Integer> nestedClassNameList = r10.getNestedClassNameList();
        nestedClassNameList.getClass();
        List<String> nestedClasses = kmClass.getNestedClasses();
        for (Integer num : nestedClassNameList) {
            num.getClass();
            nestedClasses.add(withTypeParameters$kotlin_metadata.get(num.intValue()));
        }
        Iterator<ProtoBuf.EnumEntry> it2 = r10.getEnumEntryList().iterator();
        while (true) {
            if (!it2.hasNext()) {
                List<Integer> sealedSubclassFqNameList = r10.getSealedSubclassFqNameList();
                sealedSubclassFqNameList.getClass();
                List<String> sealedSubclasses = kmClass.getSealedSubclasses();
                for (Integer num2 : sealedSubclassFqNameList) {
                    num2.getClass();
                    sealedSubclasses.add(withTypeParameters$kotlin_metadata.className$kotlin_metadata(num2.intValue()));
                }
                if (r10.hasInlineClassUnderlyingPropertyName()) {
                    kmClass.setInlineClassUnderlyingPropertyName(withTypeParameters$kotlin_metadata.get(r10.getInlineClassUnderlyingPropertyName()));
                }
                ProtoBuf.Type loadInlineClassUnderlyingType = loadInlineClassUnderlyingType(r10, withTypeParameters$kotlin_metadata);
                kmClass.setInlineClassUnderlyingType(loadInlineClassUnderlyingType != null ? toKmType(loadInlineClassUnderlyingType, withTypeParameters$kotlin_metadata) : null);
                List<ProtoBuf.Type> contextReceiverTypes = ProtoTypeTableUtilKt.contextReceiverTypes(r10, withTypeParameters$kotlin_metadata.getTypes());
                List<KmType> contextReceiverTypes2 = kmClass.getContextReceiverTypes();
                Iterator<T> it3 = contextReceiverTypes.iterator();
                while (it3.hasNext()) {
                    contextReceiverTypes2.add(toKmType((ProtoBuf.Type) it3.next(), withTypeParameters$kotlin_metadata));
                }
                List<Integer> versionRequirementList = r10.getVersionRequirementList();
                versionRequirementList.getClass();
                List<KmVersionRequirement> versionRequirements = kmClass.getVersionRequirements();
                for (Integer num3 : versionRequirementList) {
                    num3.getClass();
                    versionRequirements.add(readVersionRequirement(num3.intValue(), withTypeParameters$kotlin_metadata));
                }
                Iterator<T> it4 = withTypeParameters$kotlin_metadata.getExtensions$kotlin_metadata().iterator();
                while (it4.hasNext()) {
                    ((MetadataExtensions) it4.next()).readClassExtensions(kmClass, r10, withTypeParameters$kotlin_metadata);
                }
                return kmClass;
            }
            ProtoBuf.EnumEntry next = it2.next();
            if (!next.hasName()) {
                throw new InconsistentKotlinMetadataException("No name for EnumEntry", null, 2, null);
            }
            kmClass.getEnumEntries().add(withTypeParameters$kotlin_metadata.get(next.getName()));
            kmClass.getKmEnumEntries().add(toKmEnumEntry(next, withTypeParameters$kotlin_metadata));
        }
    }

    public static /* synthetic */ KmClass toKmClass$default(ProtoBuf.Class r0, NameResolver nameResolver, boolean z, List list, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            list = xf0.f16260;
        }
        return toKmClass(r0, nameResolver, z, list);
    }

    private static final KmConstructor toKmConstructor(ProtoBuf.Constructor constructor, ReadContext readContext) {
        KmConstructor kmConstructor = new KmConstructor(constructor.getFlags());
        List<ProtoBuf.ValueParameter> valueParameterList = constructor.getValueParameterList();
        valueParameterList.getClass();
        List<KmValueParameter> valueParameters = kmConstructor.getValueParameters();
        for (ProtoBuf.ValueParameter valueParameter : valueParameterList) {
            valueParameter.getClass();
            valueParameters.add(toKmValueParameter(valueParameter, readContext));
        }
        List<Integer> versionRequirementList = constructor.getVersionRequirementList();
        versionRequirementList.getClass();
        List<KmVersionRequirement> versionRequirements = kmConstructor.getVersionRequirements();
        for (Integer num : versionRequirementList) {
            num.getClass();
            versionRequirements.add(readVersionRequirement(num.intValue(), readContext));
        }
        Iterator<T> it = readContext.getExtensions$kotlin_metadata().iterator();
        while (it.hasNext()) {
            ((MetadataExtensions) it.next()).readConstructorExtensions(kmConstructor, constructor, readContext);
        }
        return kmConstructor;
    }

    private static final KmContract toKmContract(ProtoBuf.Contract contract, ReadContext readContext) {
        KmEffectType kmEffectType;
        KmContract kmContract = new KmContract();
        for (ProtoBuf.Effect effect : contract.getEffectList()) {
            if (effect.hasEffectType()) {
                ProtoBuf.Effect.EffectType effectType = effect.getEffectType();
                KmEffectInvocationKind kmEffectInvocationKind = null;
                if (effectType != null) {
                    int i2 = WhenMappings.$EnumSwitchMapping$4[effectType.ordinal()];
                    if (i2 == 1) {
                        kmEffectType = KmEffectType.RETURNS_CONSTANT;
                    } else if (i2 == 2) {
                        kmEffectType = KmEffectType.CALLS;
                    } else {
                        if (i2 != 3) {
                            jw0.m6365();
                            return null;
                        }
                        kmEffectType = KmEffectType.RETURNS_NOT_NULL;
                    }
                    if (effect.hasKind()) {
                        ProtoBuf.Effect.InvocationKind kind = effect.getKind();
                        if (kind != null) {
                            int i3 = WhenMappings.$EnumSwitchMapping$5[kind.ordinal()];
                            if (i3 == 1) {
                                kmEffectInvocationKind = KmEffectInvocationKind.AT_MOST_ONCE;
                            } else if (i3 == 2) {
                                kmEffectInvocationKind = KmEffectInvocationKind.EXACTLY_ONCE;
                            } else {
                                if (i3 != 3) {
                                    jw0.m6365();
                                    return null;
                                }
                                kmEffectInvocationKind = KmEffectInvocationKind.AT_LEAST_ONCE;
                            }
                        }
                    }
                    kmContract.getEffects().add(toKmEffect(effect, kmEffectType, kmEffectInvocationKind, readContext));
                }
                jk.m6316("Required value was null.");
                return null;
            }
        }
        return kmContract;
    }

    private static final KmEffect toKmEffect(ProtoBuf.Effect effect, KmEffectType kmEffectType, KmEffectInvocationKind kmEffectInvocationKind, ReadContext readContext) {
        KmEffect kmEffect = new KmEffect(kmEffectType, kmEffectInvocationKind);
        List<ProtoBuf.Expression> effectConstructorArgumentList = effect.getEffectConstructorArgumentList();
        effectConstructorArgumentList.getClass();
        List<KmEffectExpression> constructorArguments = kmEffect.getConstructorArguments();
        for (ProtoBuf.Expression expression : effectConstructorArgumentList) {
            expression.getClass();
            constructorArguments.add(toKmEffectExpression(expression, readContext));
        }
        if (effect.hasConclusionOfConditionalEffect()) {
            ProtoBuf.Expression conclusionOfConditionalEffect = effect.getConclusionOfConditionalEffect();
            conclusionOfConditionalEffect.getClass();
            kmEffect.setConclusion(toKmEffectExpression(conclusionOfConditionalEffect, readContext));
        }
        return kmEffect;
    }

    private static final KmEffectExpression toKmEffectExpression(ProtoBuf.Expression expression, ReadContext readContext) {
        Boolean bool;
        KmEffectExpression kmEffectExpression = new KmEffectExpression();
        kmEffectExpression.setFlags$kotlin_metadata(expression.getFlags());
        kmEffectExpression.setParameterIndex(expression.hasValueParameterReference() ? Integer.valueOf(expression.getValueParameterReference()) : null);
        if (expression.hasConstantValue()) {
            ProtoBuf.Expression.ConstantValue constantValue = expression.getConstantValue();
            if (constantValue != null) {
                int i2 = WhenMappings.$EnumSwitchMapping$6[constantValue.ordinal()];
                if (i2 == 1) {
                    bool = Boolean.TRUE;
                } else if (i2 == 2) {
                    bool = Boolean.FALSE;
                } else if (i2 == 3) {
                    bool = null;
                } else {
                    jw0.m6365();
                }
                kmEffectExpression.setConstantValue(new KmConstantValue(bool));
            } else {
                jk.m6316("Required value was null.");
            }
            return null;
        }
        ProtoBuf.Type isInstanceType = ProtoTypeTableUtilKt.isInstanceType(expression, readContext.getTypes());
        kmEffectExpression.setInstanceType(isInstanceType != null ? toKmType(isInstanceType, readContext) : null);
        List<ProtoBuf.Expression> andArgumentList = expression.getAndArgumentList();
        andArgumentList.getClass();
        List<KmEffectExpression> andArguments = kmEffectExpression.getAndArguments();
        for (ProtoBuf.Expression expression2 : andArgumentList) {
            expression2.getClass();
            andArguments.add(toKmEffectExpression(expression2, readContext));
        }
        List<ProtoBuf.Expression> orArgumentList = expression.getOrArgumentList();
        orArgumentList.getClass();
        List<KmEffectExpression> orArguments = kmEffectExpression.getOrArguments();
        for (ProtoBuf.Expression expression3 : orArgumentList) {
            expression3.getClass();
            orArguments.add(toKmEffectExpression(expression3, readContext));
        }
        return kmEffectExpression;
    }

    private static final KmEnumEntry toKmEnumEntry(ProtoBuf.EnumEntry enumEntry, ReadContext readContext) {
        KmEnumEntry kmEnumEntry = new KmEnumEntry(readContext.get(enumEntry.getName()));
        Iterator<T> it = readContext.getExtensions$kotlin_metadata().iterator();
        while (it.hasNext()) {
            ((MetadataExtensions) it.next()).readEnumEntryExtensions(kmEnumEntry, enumEntry, readContext);
        }
        return kmEnumEntry;
    }

    private static final KmFunction toKmFunction(ProtoBuf.Function function, ReadContext readContext) {
        KmFunction kmFunction = new KmFunction(function.getFlags(), readContext.get(function.getName()));
        List<ProtoBuf.TypeParameter> typeParameterList = function.getTypeParameterList();
        typeParameterList.getClass();
        ReadContext withTypeParameters$kotlin_metadata = readContext.withTypeParameters$kotlin_metadata(typeParameterList);
        List<ProtoBuf.TypeParameter> typeParameterList2 = function.getTypeParameterList();
        typeParameterList2.getClass();
        List<KmTypeParameter> typeParameters = kmFunction.getTypeParameters();
        for (ProtoBuf.TypeParameter typeParameter : typeParameterList2) {
            typeParameter.getClass();
            typeParameters.add(toKmTypeParameter(typeParameter, withTypeParameters$kotlin_metadata));
        }
        ProtoBuf.Type receiverType = ProtoTypeTableUtilKt.receiverType(function, withTypeParameters$kotlin_metadata.getTypes());
        kmFunction.setReceiverParameterType(receiverType != null ? toKmType(receiverType, withTypeParameters$kotlin_metadata) : null);
        List<ProtoBuf.ValueParameter> contextParameterList = function.getContextParameterList();
        contextParameterList.getClass();
        List<KmValueParameter> contextParameters = kmFunction.getContextParameters();
        for (ProtoBuf.ValueParameter valueParameter : contextParameterList) {
            valueParameter.getClass();
            contextParameters.add(toKmValueParameter(valueParameter, withTypeParameters$kotlin_metadata));
        }
        if (function.getContextParameterList().isEmpty()) {
            List<ProtoBuf.Type> contextReceiverTypeList = function.getContextReceiverTypeList();
            contextReceiverTypeList.getClass();
            if (!contextReceiverTypeList.isEmpty()) {
                List<ProtoBuf.Type> contextReceiverTypes = ProtoTypeTableUtilKt.contextReceiverTypes(function, withTypeParameters$kotlin_metadata.getTypes());
                List<KmValueParameter> contextParameters2 = kmFunction.getContextParameters();
                Iterator<T> it = contextReceiverTypes.iterator();
                while (it.hasNext()) {
                    contextParameters2.add(legacyCtxReceiverToParameter(toKmType((ProtoBuf.Type) it.next(), withTypeParameters$kotlin_metadata)));
                }
            }
        }
        List<ProtoBuf.ValueParameter> valueParameterList = function.getValueParameterList();
        valueParameterList.getClass();
        List<KmValueParameter> valueParameters = kmFunction.getValueParameters();
        for (ProtoBuf.ValueParameter valueParameter2 : valueParameterList) {
            valueParameter2.getClass();
            valueParameters.add(toKmValueParameter(valueParameter2, withTypeParameters$kotlin_metadata));
        }
        kmFunction.setReturnType(toKmType(ProtoTypeTableUtilKt.returnType(function, withTypeParameters$kotlin_metadata.getTypes()), withTypeParameters$kotlin_metadata));
        if (function.hasContract()) {
            ProtoBuf.Contract contract = function.getContract();
            contract.getClass();
            kmFunction.setContract(toKmContract(contract, withTypeParameters$kotlin_metadata));
        }
        List<Integer> versionRequirementList = function.getVersionRequirementList();
        versionRequirementList.getClass();
        List<KmVersionRequirement> versionRequirements = kmFunction.getVersionRequirements();
        for (Integer num : versionRequirementList) {
            num.getClass();
            versionRequirements.add(readVersionRequirement(num.intValue(), withTypeParameters$kotlin_metadata));
        }
        Iterator<T> it2 = withTypeParameters$kotlin_metadata.getExtensions$kotlin_metadata().iterator();
        while (it2.hasNext()) {
            ((MetadataExtensions) it2.next()).readFunctionExtensions(kmFunction, function, withTypeParameters$kotlin_metadata);
        }
        return kmFunction;
    }

    public static final KmLambda toKmLambda(ProtoBuf.Function function, NameResolver nameResolver, boolean z) {
        function.getClass();
        nameResolver.getClass();
        KmLambda kmLambda = new KmLambda();
        ProtoBuf.TypeTable typeTable = function.getTypeTable();
        typeTable.getClass();
        kmLambda.setFunction(toKmFunction(function, new ReadContext(nameResolver, new TypeTable(typeTable), VersionRequirementTable.Companion.getEMPTY(), z, null, null, 48, null)));
        return kmLambda;
    }

    public static final KmPackage toKmPackage(ProtoBuf.Package r10, NameResolver nameResolver, boolean z, List<? extends Object> list) {
        r10.getClass();
        nameResolver.getClass();
        list.getClass();
        KmPackage kmPackage = new KmPackage();
        ProtoBuf.TypeTable typeTable = r10.getTypeTable();
        typeTable.getClass();
        TypeTable typeTable2 = new TypeTable(typeTable);
        VersionRequirementTable.Companion companion = VersionRequirementTable.Companion;
        ProtoBuf.VersionRequirementTable versionRequirementTable = r10.getVersionRequirementTable();
        versionRequirementTable.getClass();
        ReadContext readContext = new ReadContext(nameResolver, typeTable2, companion.create(versionRequirementTable), z, null, list, 16, null);
        List<ProtoBuf.Function> functionList = r10.getFunctionList();
        functionList.getClass();
        List<ProtoBuf.Property> propertyList = r10.getPropertyList();
        propertyList.getClass();
        List<ProtoBuf.TypeAlias> typeAliasList = r10.getTypeAliasList();
        typeAliasList.getClass();
        visitDeclarations(kmPackage, functionList, propertyList, typeAliasList, readContext);
        Iterator<T> it = readContext.getExtensions$kotlin_metadata().iterator();
        while (it.hasNext()) {
            ((MetadataExtensions) it.next()).readPackageExtensions(kmPackage, r10, readContext);
        }
        return kmPackage;
    }

    public static /* synthetic */ KmPackage toKmPackage$default(ProtoBuf.Package r0, NameResolver nameResolver, boolean z, List list, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            list = xf0.f16260;
        }
        return toKmPackage(r0, nameResolver, z, list);
    }

    public static final KmProperty toKmProperty(ProtoBuf.Property property, ReadContext readContext) {
        property.getClass();
        readContext.getClass();
        KmProperty kmProperty = new KmProperty(property.getFlags(), readContext.get(property.getName()), getPropertyGetterFlags(property), getPropertySetterFlags(property));
        List<ProtoBuf.TypeParameter> typeParameterList = property.getTypeParameterList();
        typeParameterList.getClass();
        ReadContext withTypeParameters$kotlin_metadata = readContext.withTypeParameters$kotlin_metadata(typeParameterList);
        List<ProtoBuf.TypeParameter> typeParameterList2 = property.getTypeParameterList();
        typeParameterList2.getClass();
        List<KmTypeParameter> typeParameters = kmProperty.getTypeParameters();
        for (ProtoBuf.TypeParameter typeParameter : typeParameterList2) {
            typeParameter.getClass();
            typeParameters.add(toKmTypeParameter(typeParameter, withTypeParameters$kotlin_metadata));
        }
        ProtoBuf.Type receiverType = ProtoTypeTableUtilKt.receiverType(property, withTypeParameters$kotlin_metadata.getTypes());
        kmProperty.setReceiverParameterType(receiverType != null ? toKmType(receiverType, withTypeParameters$kotlin_metadata) : null);
        List<ProtoBuf.ValueParameter> contextParameterList = property.getContextParameterList();
        contextParameterList.getClass();
        List<KmValueParameter> contextParameters = kmProperty.getContextParameters();
        for (ProtoBuf.ValueParameter valueParameter : contextParameterList) {
            valueParameter.getClass();
            contextParameters.add(toKmValueParameter(valueParameter, withTypeParameters$kotlin_metadata));
        }
        if (property.getContextParameterList().isEmpty()) {
            List<ProtoBuf.Type> contextReceiverTypeList = property.getContextReceiverTypeList();
            contextReceiverTypeList.getClass();
            if (!contextReceiverTypeList.isEmpty()) {
                List<ProtoBuf.Type> contextReceiverTypes = ProtoTypeTableUtilKt.contextReceiverTypes(property, withTypeParameters$kotlin_metadata.getTypes());
                List<KmValueParameter> contextParameters2 = kmProperty.getContextParameters();
                Iterator<T> it = contextReceiverTypes.iterator();
                while (it.hasNext()) {
                    contextParameters2.add(legacyCtxReceiverToParameter(toKmType((ProtoBuf.Type) it.next(), withTypeParameters$kotlin_metadata)));
                }
            }
        }
        if (property.hasSetterValueParameter()) {
            ProtoBuf.ValueParameter setterValueParameter = property.getSetterValueParameter();
            setterValueParameter.getClass();
            kmProperty.setSetterParameter(toKmValueParameter(setterValueParameter, withTypeParameters$kotlin_metadata));
        }
        kmProperty.setReturnType(toKmType(ProtoTypeTableUtilKt.returnType(property, withTypeParameters$kotlin_metadata.getTypes()), withTypeParameters$kotlin_metadata));
        List<Integer> versionRequirementList = property.getVersionRequirementList();
        versionRequirementList.getClass();
        List<KmVersionRequirement> versionRequirements = kmProperty.getVersionRequirements();
        for (Integer num : versionRequirementList) {
            num.getClass();
            versionRequirements.add(readVersionRequirement(num.intValue(), withTypeParameters$kotlin_metadata));
        }
        Iterator<T> it2 = withTypeParameters$kotlin_metadata.getExtensions$kotlin_metadata().iterator();
        while (it2.hasNext()) {
            ((MetadataExtensions) it2.next()).readPropertyExtensions(kmProperty, property, withTypeParameters$kotlin_metadata);
        }
        return kmProperty;
    }

    private static final KmType toKmType(ProtoBuf.Type type, ReadContext readContext) {
        KmClassifier typeParameter;
        KmType kmType;
        KmVariance kmVariance;
        KmType kmType2 = new KmType(getTypeFlags(type));
        KmFlexibleTypeUpperBound kmFlexibleTypeUpperBound = null;
        kmFlexibleTypeUpperBound = null;
        if (type.hasClassName()) {
            typeParameter = new KmClassifier.Class(readContext.className$kotlin_metadata(type.getClassName()));
        } else if (type.hasTypeAliasName()) {
            typeParameter = new KmClassifier.TypeAlias(readContext.className$kotlin_metadata(type.getTypeAliasName()));
        } else if (type.hasTypeParameter()) {
            typeParameter = new KmClassifier.TypeParameter(type.getTypeParameter());
        } else {
            if (!type.hasTypeParameterName()) {
                throw new InconsistentKotlinMetadataException("No classifier (class, type alias or type parameter) recorded for Type", null, 2, null);
            }
            Integer typeParameterId$kotlin_metadata = readContext.getTypeParameterId$kotlin_metadata(type.getTypeParameterName());
            if (typeParameterId$kotlin_metadata == null) {
                throw new InconsistentKotlinMetadataException("No type parameter id for " + readContext.get(type.getTypeParameterName()), null, 2, null);
            }
            typeParameter = new KmClassifier.TypeParameter(typeParameterId$kotlin_metadata.intValue());
        }
        kmType2.setClassifier(typeParameter);
        for (ProtoBuf.Type.Argument argument : type.getArgumentList()) {
            ProtoBuf.Type.Argument.Projection projection = argument.getProjection();
            if (projection != null) {
                int i2 = WhenMappings.$EnumSwitchMapping$1[projection.ordinal()];
                if (i2 == 1) {
                    kmVariance = KmVariance.IN;
                } else if (i2 == 2) {
                    kmVariance = KmVariance.OUT;
                } else if (i2 == 3) {
                    kmVariance = KmVariance.INVARIANT;
                } else if (i2 == 4) {
                    kmVariance = null;
                } else {
                    jw0.m6365();
                }
                if (kmVariance != null) {
                    ProtoBuf.Type type2 = ProtoTypeTableUtilKt.type(argument, readContext.getTypes());
                    if (type2 == null) {
                        throw new InconsistentKotlinMetadataException("No type argument for non-STAR projection in Type", null, 2, null);
                    }
                    kmType2.getArguments().add(new KmTypeProjection(kmVariance, toKmType(type2, readContext)));
                } else {
                    kmType2.getArguments().add(KmTypeProjection.STAR);
                }
            } else {
                jk.m6316("Required value was null.");
            }
            return null;
        }
        ProtoBuf.Type abbreviatedType = ProtoTypeTableUtilKt.abbreviatedType(type, readContext.getTypes());
        kmType2.setAbbreviatedType(abbreviatedType != null ? toKmType(abbreviatedType, readContext) : null);
        ProtoBuf.Type outerType = ProtoTypeTableUtilKt.outerType(type, readContext.getTypes());
        kmType2.setOuterType(outerType != null ? toKmType(outerType, readContext) : null);
        ProtoBuf.Type flexibleUpperBound = ProtoTypeTableUtilKt.flexibleUpperBound(type, readContext.getTypes());
        if (flexibleUpperBound != null && (kmType = toKmType(flexibleUpperBound, readContext)) != null) {
            kmFlexibleTypeUpperBound = new KmFlexibleTypeUpperBound(kmType, type.hasFlexibleTypeCapabilitiesId() ? readContext.get(type.getFlexibleTypeCapabilitiesId()) : null);
        }
        kmType2.setFlexibleTypeUpperBound(kmFlexibleTypeUpperBound);
        Iterator<T> it = readContext.getExtensions$kotlin_metadata().iterator();
        while (it.hasNext()) {
            ((MetadataExtensions) it.next()).readTypeExtensions(kmType2, type, readContext);
        }
        return kmType2;
    }

    private static final KmTypeAlias toKmTypeAlias(ProtoBuf.TypeAlias typeAlias, ReadContext readContext) {
        KmTypeAlias kmTypeAlias = new KmTypeAlias(typeAlias.getFlags(), readContext.get(typeAlias.getName()));
        List<ProtoBuf.TypeParameter> typeParameterList = typeAlias.getTypeParameterList();
        typeParameterList.getClass();
        ReadContext withTypeParameters$kotlin_metadata = readContext.withTypeParameters$kotlin_metadata(typeParameterList);
        List<ProtoBuf.TypeParameter> typeParameterList2 = typeAlias.getTypeParameterList();
        typeParameterList2.getClass();
        List<KmTypeParameter> typeParameters = kmTypeAlias.getTypeParameters();
        for (ProtoBuf.TypeParameter typeParameter : typeParameterList2) {
            typeParameter.getClass();
            typeParameters.add(toKmTypeParameter(typeParameter, withTypeParameters$kotlin_metadata));
        }
        kmTypeAlias.setUnderlyingType(toKmType(ProtoTypeTableUtilKt.underlyingType(typeAlias, withTypeParameters$kotlin_metadata.getTypes()), withTypeParameters$kotlin_metadata));
        kmTypeAlias.setExpandedType(toKmType(ProtoTypeTableUtilKt.expandedType(typeAlias, withTypeParameters$kotlin_metadata.getTypes()), withTypeParameters$kotlin_metadata));
        List<ProtoBuf.Annotation> annotationList = typeAlias.getAnnotationList();
        annotationList.getClass();
        List<KmAnnotation> annotations = kmTypeAlias.getAnnotations();
        for (ProtoBuf.Annotation annotation : annotationList) {
            annotation.getClass();
            annotations.add(ReadUtilsKt.readAnnotation(annotation, withTypeParameters$kotlin_metadata.getStrings()));
        }
        List<Integer> versionRequirementList = typeAlias.getVersionRequirementList();
        versionRequirementList.getClass();
        List<KmVersionRequirement> versionRequirements = kmTypeAlias.getVersionRequirements();
        for (Integer num : versionRequirementList) {
            num.getClass();
            versionRequirements.add(readVersionRequirement(num.intValue(), withTypeParameters$kotlin_metadata));
        }
        Iterator<T> it = withTypeParameters$kotlin_metadata.getExtensions$kotlin_metadata().iterator();
        while (it.hasNext()) {
            ((MetadataExtensions) it.next()).readTypeAliasExtensions(kmTypeAlias, typeAlias, withTypeParameters$kotlin_metadata);
        }
        return kmTypeAlias;
    }

    private static final KmTypeParameter toKmTypeParameter(ProtoBuf.TypeParameter typeParameter, ReadContext readContext) {
        KmVariance kmVariance;
        ProtoBuf.TypeParameter.Variance variance = typeParameter.getVariance();
        KmTypeParameter kmTypeParameter = null;
        if (variance != null) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[variance.ordinal()];
            if (i2 == 1) {
                kmVariance = KmVariance.IN;
            } else if (i2 == 2) {
                kmVariance = KmVariance.OUT;
            } else if (i2 == 3) {
                kmVariance = KmVariance.INVARIANT;
            } else {
                jw0.m6365();
            }
            kmTypeParameter = new KmTypeParameter(getTypeParameterFlags(typeParameter), readContext.get(typeParameter.getName()), typeParameter.getId(), kmVariance);
            List<ProtoBuf.Type> upperBounds = ProtoTypeTableUtilKt.upperBounds(typeParameter, readContext.getTypes());
            List<KmType> upperBounds2 = kmTypeParameter.getUpperBounds();
            Iterator<T> it = upperBounds.iterator();
            while (it.hasNext()) {
                upperBounds2.add(toKmType((ProtoBuf.Type) it.next(), readContext));
            }
            Iterator<T> it2 = readContext.getExtensions$kotlin_metadata().iterator();
            while (it2.hasNext()) {
                ((MetadataExtensions) it2.next()).readTypeParameterExtensions(kmTypeParameter, typeParameter, readContext);
            }
        } else {
            jk.m6316("Required value was null.");
        }
        return kmTypeParameter;
    }

    private static final KmValueParameter toKmValueParameter(ProtoBuf.ValueParameter valueParameter, ReadContext readContext) {
        KmValueParameter kmValueParameter = new KmValueParameter(valueParameter.getFlags(), readContext.get(valueParameter.getName()));
        kmValueParameter.setType(toKmType(ProtoTypeTableUtilKt.type(valueParameter, readContext.getTypes()), readContext));
        ProtoBuf.Type varargElementType = ProtoTypeTableUtilKt.varargElementType(valueParameter, readContext.getTypes());
        kmValueParameter.setVarargElementType(varargElementType != null ? toKmType(varargElementType, readContext) : null);
        if (valueParameter.hasAnnotationParameterDefaultValue()) {
            ProtoBuf.Annotation.Argument.Value annotationParameterDefaultValue = valueParameter.getAnnotationParameterDefaultValue();
            annotationParameterDefaultValue.getClass();
            kmValueParameter.setAnnotationParameterDefaultValue(ReadUtilsKt.readAnnotationArgument(annotationParameterDefaultValue, readContext.getStrings()));
        }
        Iterator<T> it = readContext.getExtensions$kotlin_metadata().iterator();
        while (it.hasNext()) {
            ((MetadataExtensions) it.next()).readValueParameterExtensions(kmValueParameter, valueParameter, readContext);
        }
        return kmValueParameter;
    }

    private static final void visitDeclarations(KmDeclarationContainer kmDeclarationContainer, List<ProtoBuf.Function> list, List<ProtoBuf.Property> list2, List<ProtoBuf.TypeAlias> list3, ReadContext readContext) {
        List<KmFunction> functions = kmDeclarationContainer.getFunctions();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            functions.add(toKmFunction((ProtoBuf.Function) it.next(), readContext));
        }
        List<KmProperty> properties = kmDeclarationContainer.getProperties();
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            properties.add(toKmProperty((ProtoBuf.Property) it2.next(), readContext));
        }
        List<KmTypeAlias> typeAliases = kmDeclarationContainer.getTypeAliases();
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            typeAliases.add(toKmTypeAlias((ProtoBuf.TypeAlias) it3.next(), readContext));
        }
    }
}
