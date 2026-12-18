package kotlin.reflect.jvm.internal.impl.renderer;

import i.ag0;
import i.g10;
import i.jw0;
import i.mq0;
import i.mw;
import i.zw2;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class DescriptorRenderer {
    public static final DescriptorRenderer COMPACT;
    public static final DescriptorRenderer COMPACT_WITHOUT_SUPERTYPES;
    public static final DescriptorRenderer COMPACT_WITH_MODIFIERS;
    public static final DescriptorRenderer COMPACT_WITH_SHORT_TYPES;
    public static final Companion Companion;
    public static final DescriptorRenderer DEBUG_TEXT;
    public static final DescriptorRenderer FQ_NAMES_IN_TYPES;
    public static final DescriptorRenderer FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS;
    public static final DescriptorRenderer HTML;
    public static final DescriptorRenderer ONLY_NAMES_WITH_SHORT_TYPES;
    public static final DescriptorRenderer SHORT_NAMES_IN_TYPES;
    public static final DescriptorRenderer WITHOUT_MODIFIERS;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ClassKind.values().length];
                try {
                    iArr[ClassKind.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ClassKind.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ClassKind.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ClassKind.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ClassKind.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0026. Please report as an issue. */
        public final String getClassifierKindPrefix(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters) {
            classifierDescriptorWithTypeParameters.getClass();
            if (classifierDescriptorWithTypeParameters instanceof TypeAliasDescriptor) {
                return "typealias";
            }
            if (classifierDescriptorWithTypeParameters instanceof ClassDescriptor) {
                ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorWithTypeParameters;
                if (!classDescriptor.isCompanionObject()) {
                    switch (WhenMappings.$EnumSwitchMapping$0[classDescriptor.getKind().ordinal()]) {
                        case 1:
                            return "class";
                        case 2:
                            return "interface";
                        case 3:
                            return "enum class";
                        case 4:
                            return "object";
                        case 5:
                            return "annotation class";
                        case 6:
                            return "enum entry";
                        default:
                            jw0.m6365();
                            break;
                    }
                } else {
                    return "companion object";
                }
            } else {
                mw.m7327(classifierDescriptorWithTypeParameters, "Unexpected classifier: ");
            }
            return null;
        }

        public final DescriptorRenderer withOptions(mq0 mq0Var) {
            mq0Var.getClass();
            DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
            mq0Var.invoke(descriptorRendererOptionsImpl);
            descriptorRendererOptionsImpl.lock();
            return new DescriptorRendererImpl(descriptorRendererOptionsImpl);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface ValueParametersHandler {

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class DEFAULT implements ValueParametersHandler {
            public static final DEFAULT INSTANCE = new DEFAULT();

            private DEFAULT() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            public void appendAfterValueParameter(ValueParameterDescriptor valueParameterDescriptor, int i2, int i3, StringBuilder sb) {
                valueParameterDescriptor.getClass();
                sb.getClass();
                if (i2 != i3 - 1) {
                    sb.append(", ");
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            public void appendAfterValueParameters(int i2, StringBuilder sb) {
                sb.getClass();
                sb.append(")");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            public void appendBeforeValueParameter(ValueParameterDescriptor valueParameterDescriptor, int i2, int i3, StringBuilder sb) {
                valueParameterDescriptor.getClass();
                sb.getClass();
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            public void appendBeforeValueParameters(int i2, StringBuilder sb) {
                sb.getClass();
                sb.append("(");
            }
        }

        void appendAfterValueParameter(ValueParameterDescriptor valueParameterDescriptor, int i2, int i3, StringBuilder sb);

        void appendAfterValueParameters(int i2, StringBuilder sb);

        void appendBeforeValueParameter(ValueParameterDescriptor valueParameterDescriptor, int i2, int i3, StringBuilder sb);

        void appendBeforeValueParameters(int i2, StringBuilder sb);
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        WITHOUT_MODIFIERS = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$0
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 WITHOUT_MODIFIERS$lambda$0;
                WITHOUT_MODIFIERS$lambda$0 = DescriptorRenderer.WITHOUT_MODIFIERS$lambda$0((DescriptorRendererOptions) obj);
                return WITHOUT_MODIFIERS$lambda$0;
            }
        });
        COMPACT_WITH_MODIFIERS = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$1
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 COMPACT_WITH_MODIFIERS$lambda$0;
                COMPACT_WITH_MODIFIERS$lambda$0 = DescriptorRenderer.COMPACT_WITH_MODIFIERS$lambda$0((DescriptorRendererOptions) obj);
                return COMPACT_WITH_MODIFIERS$lambda$0;
            }
        });
        COMPACT = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$2
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 COMPACT$lambda$0;
                COMPACT$lambda$0 = DescriptorRenderer.COMPACT$lambda$0((DescriptorRendererOptions) obj);
                return COMPACT$lambda$0;
            }
        });
        COMPACT_WITHOUT_SUPERTYPES = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$3
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 COMPACT_WITHOUT_SUPERTYPES$lambda$0;
                COMPACT_WITHOUT_SUPERTYPES$lambda$0 = DescriptorRenderer.COMPACT_WITHOUT_SUPERTYPES$lambda$0((DescriptorRendererOptions) obj);
                return COMPACT_WITHOUT_SUPERTYPES$lambda$0;
            }
        });
        COMPACT_WITH_SHORT_TYPES = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$4
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 COMPACT_WITH_SHORT_TYPES$lambda$0;
                COMPACT_WITH_SHORT_TYPES$lambda$0 = DescriptorRenderer.COMPACT_WITH_SHORT_TYPES$lambda$0((DescriptorRendererOptions) obj);
                return COMPACT_WITH_SHORT_TYPES$lambda$0;
            }
        });
        ONLY_NAMES_WITH_SHORT_TYPES = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$5
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 ONLY_NAMES_WITH_SHORT_TYPES$lambda$0;
                ONLY_NAMES_WITH_SHORT_TYPES$lambda$0 = DescriptorRenderer.ONLY_NAMES_WITH_SHORT_TYPES$lambda$0((DescriptorRendererOptions) obj);
                return ONLY_NAMES_WITH_SHORT_TYPES$lambda$0;
            }
        });
        FQ_NAMES_IN_TYPES = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$6
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 FQ_NAMES_IN_TYPES$lambda$0;
                FQ_NAMES_IN_TYPES$lambda$0 = DescriptorRenderer.FQ_NAMES_IN_TYPES$lambda$0((DescriptorRendererOptions) obj);
                return FQ_NAMES_IN_TYPES$lambda$0;
            }
        });
        FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$7
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS$lambda$0;
                FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS$lambda$0 = DescriptorRenderer.FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS$lambda$0((DescriptorRendererOptions) obj);
                return FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS$lambda$0;
            }
        });
        SHORT_NAMES_IN_TYPES = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$8
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 SHORT_NAMES_IN_TYPES$lambda$0;
                SHORT_NAMES_IN_TYPES$lambda$0 = DescriptorRenderer.SHORT_NAMES_IN_TYPES$lambda$0((DescriptorRendererOptions) obj);
                return SHORT_NAMES_IN_TYPES$lambda$0;
            }
        });
        DEBUG_TEXT = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$9
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 DEBUG_TEXT$lambda$0;
                DEBUG_TEXT$lambda$0 = DescriptorRenderer.DEBUG_TEXT$lambda$0((DescriptorRendererOptions) obj);
                return DEBUG_TEXT$lambda$0;
            }
        });
        HTML = companion.withOptions(new mq0() { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer$$Lambda$10
            @Override // i.mq0
            public Object invoke(Object obj) {
                zw2 HTML$lambda$0;
                HTML$lambda$0 = DescriptorRenderer.HTML$lambda$0((DescriptorRendererOptions) obj);
                return HTML$lambda$0;
            }
        });
    }

    public static final zw2 COMPACT$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setWithDefinedIn(false);
        descriptorRendererOptions.setModifiers(ag0.f2710);
        return zw2.f17509;
    }

    public static final zw2 COMPACT_WITHOUT_SUPERTYPES$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setWithDefinedIn(false);
        descriptorRendererOptions.setModifiers(ag0.f2710);
        descriptorRendererOptions.setWithoutSuperTypes(true);
        return zw2.f17509;
    }

    public static final zw2 COMPACT_WITH_MODIFIERS$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setWithDefinedIn(false);
        return zw2.f17509;
    }

    public static final zw2 COMPACT_WITH_SHORT_TYPES$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setModifiers(ag0.f2710);
        descriptorRendererOptions.setClassifierNamePolicy(ClassifierNamePolicy.SHORT.INSTANCE);
        descriptorRendererOptions.setParameterNameRenderingPolicy(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
        return zw2.f17509;
    }

    public static final zw2 DEBUG_TEXT$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setDebugMode(true);
        descriptorRendererOptions.setClassifierNamePolicy(ClassifierNamePolicy.FULLY_QUALIFIED.INSTANCE);
        descriptorRendererOptions.setModifiers(DescriptorRendererModifier.ALL);
        return zw2.f17509;
    }

    public static final zw2 FQ_NAMES_IN_TYPES$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setModifiers(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS);
        return zw2.f17509;
    }

    public static final zw2 FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setModifiers(DescriptorRendererModifier.ALL);
        return zw2.f17509;
    }

    public static final zw2 HTML$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setTextFormat(RenderingFormat.HTML);
        descriptorRendererOptions.setModifiers(DescriptorRendererModifier.ALL);
        return zw2.f17509;
    }

    public static final zw2 ONLY_NAMES_WITH_SHORT_TYPES$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setWithDefinedIn(false);
        descriptorRendererOptions.setModifiers(ag0.f2710);
        descriptorRendererOptions.setClassifierNamePolicy(ClassifierNamePolicy.SHORT.INSTANCE);
        descriptorRendererOptions.setWithoutTypeParameters(true);
        descriptorRendererOptions.setParameterNameRenderingPolicy(ParameterNameRenderingPolicy.NONE);
        descriptorRendererOptions.setReceiverAfterName(true);
        descriptorRendererOptions.setRenderCompanionObjectName(true);
        descriptorRendererOptions.setWithoutSuperTypes(true);
        descriptorRendererOptions.setStartFromName(true);
        return zw2.f17509;
    }

    public static final zw2 SHORT_NAMES_IN_TYPES$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setClassifierNamePolicy(ClassifierNamePolicy.SHORT.INSTANCE);
        descriptorRendererOptions.setParameterNameRenderingPolicy(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
        return zw2.f17509;
    }

    public static final zw2 WITHOUT_MODIFIERS$lambda$0(DescriptorRendererOptions descriptorRendererOptions) {
        descriptorRendererOptions.getClass();
        descriptorRendererOptions.setModifiers(ag0.f2710);
        return zw2.f17509;
    }

    public static /* synthetic */ String renderAnnotation$default(DescriptorRenderer descriptorRenderer, AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget, int i2, Object obj) {
        if (obj != null) {
            jw0.m6358("Super calls with default arguments not supported in this target, function: renderAnnotation");
            return null;
        }
        if ((i2 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        return descriptorRenderer.renderAnnotation(annotationDescriptor, annotationUseSiteTarget);
    }

    public abstract String render(DeclarationDescriptor declarationDescriptor);

    public abstract String renderAnnotation(AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget);

    public abstract String renderFlexibleType(String str, String str2, KotlinBuiltIns kotlinBuiltIns);

    public abstract String renderFqName(FqNameUnsafe fqNameUnsafe);

    public abstract String renderName(Name name, boolean z);

    public abstract String renderType(KotlinType kotlinType);

    public abstract String renderTypeProjection(TypeProjection typeProjection);

    public final DescriptorRenderer withOptions(mq0 mq0Var) {
        mq0Var.getClass();
        DescriptorRendererOptionsImpl copy = ((DescriptorRendererImpl) this).getOptions().copy();
        mq0Var.invoke(copy);
        copy.lock();
        return new DescriptorRendererImpl(copy);
    }
}
