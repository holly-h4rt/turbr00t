package kotlin.reflect.jvm.internal;

import i.a42;
import i.f30;
import i.gi;
import i.jj2;
import i.jw0;
import i.l50;
import i.lq0;
import i.lr;
import i.mq0;
import i.y21;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.full.KCallables;
import kotlin.reflect.jvm.KClassesJvm;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.RenderingUtilsKt;
import kotlin.reflect.jvm.internal.types.AbstractKType;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00062\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\t¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00060\u0019j\u0002`\u001a*\u00060\u0019j\u0002`\u001a2\u0006\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010!\u001a\u00020 *\u00060\u0019j\u0002`\u001a2\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010#\u001a\u00020 *\u00060\u0019j\u0002`\u001a2\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0002¢\u0006\u0004\b#\u0010\"J\u001f\u0010%\u001a\u00020 *\u00060\u0019j\u0002`\u001a2\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u00062\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0002¢\u0006\u0004\b'\u0010(J%\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0014\u001a\u00020)2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030*H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020 *\u00060\u0019j\u0002`\u001a2\u0006\u0010\u0014\u001a\u00020)H\u0002¢\u0006\u0004\b/\u00100JI\u00106\u001a\u00020 *\u00060\u0019j\u0002`\u001a2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030*2\u0006\u00101\u001a\u00020,2\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00105\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b6\u00107J5\u00109\u001a\u00020 *\u00060\u0019j\u0002`\u001a2\f\u00108\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00105\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lkotlin/reflect/jvm/internal/ReflectionObjectRenderer;", "", "<init>", "()V", "Lkotlin/reflect/KProperty;", "property", "", "renderProperty", "(Lkotlin/reflect/KProperty;)Ljava/lang/String;", "Lkotlin/reflect/KFunction;", "function", "renderFunction", "(Lkotlin/reflect/KFunction;)Ljava/lang/String;", "lambda", "renderLambda", "Lkotlin/reflect/KParameter;", "parameter", "renderParameter", "(Lkotlin/reflect/KParameter;)Ljava/lang/String;", "Lkotlin/reflect/KType;", "type", "", "renderRawArgumentPrefix", "renderType", "(Lkotlin/reflect/KType;Z)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "receiver", "appendReceiverType", "(Ljava/lang/StringBuilder;Lkotlin/reflect/KParameter;)Ljava/lang/StringBuilder;", "Lkotlin/reflect/KCallable;", "callable", "Li/zw2;", "appendReceivers", "(Ljava/lang/StringBuilder;Lkotlin/reflect/KCallable;)V", "appendContexts", "name", "appendName", "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "renderCallable", "(Lkotlin/reflect/KCallable;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/types/AbstractKType;", "Lkotlin/reflect/KClass;", "klass", "Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;", "getTypeClassFqName", "(Lkotlin/reflect/jvm/internal/types/AbstractKType;Lkotlin/reflect/KClass;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;", "renderFunctionType", "(Ljava/lang/StringBuilder;Lkotlin/reflect/jvm/internal/types/AbstractKType;)V", "classFqName", "", "Lkotlin/reflect/KTypeProjection;", "allArguments", "isMarkedNullable", "renderSimpleType", "(Ljava/lang/StringBuilder;Lkotlin/reflect/KClass;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;Ljava/util/List;ZZ)V", "typeArguments", "renderTypeArgumentsAndNullability", "(Ljava/lang/StringBuilder;Ljava/util/List;ZZ)V", "lowerRendered", "upperRendered", "renderFlexibleType", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ReflectionObjectRenderer {
    public static final ReflectionObjectRenderer INSTANCE = new ReflectionObjectRenderer();

    /* compiled from: RBMods */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KParameter.Kind.values().length];
            try {
                iArr[KParameter.Kind.INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KParameter.Kind.CONTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KParameter.Kind.EXTENSION_RECEIVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KParameter.Kind.VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ReflectionObjectRenderer() {
    }

    private final void appendContexts(StringBuilder sb, KCallable<?> kCallable) {
        List<KParameter> contextParameters = KCallables.getContextParameters(kCallable);
        if (contextParameters.isEmpty()) {
            return;
        }
        lr.m6820(contextParameters, sb, null, "context(", ") ", new mq0() { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$0
            @Override // i.mq0
            public Object invoke(Object obj) {
                CharSequence appendContexts$lambda$0;
                appendContexts$lambda$0 = ReflectionObjectRenderer.appendContexts$lambda$0((KParameter) obj);
                return appendContexts$lambda$0;
            }
        }, 50);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence appendContexts$lambda$0(KParameter kParameter) {
        kParameter.getClass();
        String name = kParameter.getName();
        if (name == null) {
            name = "_";
        }
        return name + ": " + kParameter.getType();
    }

    private final void appendName(StringBuilder sb, String str) {
        Name identifier = Name.identifier(str);
        identifier.getClass();
        sb.append(RenderingUtilsKt.render$default(identifier, false, 1, null));
    }

    private final StringBuilder appendReceiverType(StringBuilder sb, KParameter kParameter) {
        sb.append(renderType$default(this, kParameter.getType(), false, 2, null));
        sb.append(".");
        return sb;
    }

    private final void appendReceivers(StringBuilder sb, KCallable<?> kCallable) {
        kCallable.getClass();
        List<KParameter> receiverParameters = ((ReflectKCallable) kCallable).getReceiverParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : receiverParameters) {
            KParameter kParameter = (KParameter) obj;
            if (kParameter.getKind() == KParameter.Kind.INSTANCE || kParameter.getKind() == KParameter.Kind.EXTENSION_RECEIVER) {
                arrayList.add(obj);
            }
        }
        KParameter kParameter2 = (KParameter) lr.m6816(0, arrayList);
        if (kParameter2 != null) {
            INSTANCE.appendReceiverType(sb, kParameter2);
        }
        KParameter kParameter3 = (KParameter) lr.m6816(1, arrayList);
        if (kParameter3 != null) {
            ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
            sb.append("(");
            reflectionObjectRenderer.appendReceiverType(sb, kParameter3).append(")");
        }
    }

    private final FqNameUnsafe getTypeClassFqName(AbstractKType type, KClass<?> klass) {
        if (type.getIsNothingType()) {
            return StandardNames.FqNames.nothing;
        }
        KClass<?> mutableCollectionClass = type.getMutableCollectionClass();
        if (mutableCollectionClass != null) {
            klass = mutableCollectionClass;
        }
        String qualifiedName = klass.getQualifiedName();
        if (qualifiedName != null) {
            return new FqNameUnsafe(qualifiedName);
        }
        return null;
    }

    private final String renderCallable(KCallable<?> callable) {
        if (callable instanceof KProperty) {
            return renderProperty((KProperty) callable);
        }
        if (callable instanceof KFunction) {
            return renderFunction((KFunction) callable);
        }
        l50.m6675(callable, "Illegal callable: ");
        return null;
    }

    private final String renderFlexibleType(final String lowerRendered, String upperRendered) {
        StringBuilder sb;
        char c;
        if (y21.m9980(lowerRendered, jj2.m6308(upperRendered, "?", ""))) {
            return jj2.m6308(upperRendered, "?", "!");
        }
        if (jj2.m6306(upperRendered, "?", false)) {
            if ((lowerRendered + '?').equals(upperRendered)) {
                sb = new StringBuilder();
                sb.append(lowerRendered);
                c = '!';
                sb.append(c);
                return sb.toString();
            }
        }
        if (("(" + lowerRendered + ")?").equals(upperRendered)) {
            return f30.m5288("(", lowerRendered, ")!");
        }
        String renderFlexibleMutabilityOrArrayElementVarianceType$default = RenderingUtilsKt.renderFlexibleMutabilityOrArrayElementVarianceType$default(lowerRendered, upperRendered, new lq0(lowerRendered) { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$5
            private final String arg$0;

            {
                this.arg$0 = lowerRendered;
            }

            @Override // i.lq0
            public Object invoke() {
                String renderFlexibleType$lambda$0;
                renderFlexibleType$lambda$0 = ReflectionObjectRenderer.renderFlexibleType$lambda$0(this.arg$0);
                return renderFlexibleType$lambda$0;
            }
        }, new lq0(lowerRendered) { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$6
            private final String arg$0;

            {
                this.arg$0 = lowerRendered;
            }

            @Override // i.lq0
            public Object invoke() {
                String renderFlexibleType$lambda$1;
                renderFlexibleType$lambda$1 = ReflectionObjectRenderer.renderFlexibleType$lambda$1(this.arg$0);
                return renderFlexibleType$lambda$1;
            }
        }, null, 16, null);
        if (renderFlexibleMutabilityOrArrayElementVarianceType$default != null) {
            return renderFlexibleMutabilityOrArrayElementVarianceType$default;
        }
        sb = new StringBuilder("(");
        sb.append(lowerRendered);
        sb.append("..");
        sb.append(upperRendered);
        c = ')';
        sb.append(c);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String renderFlexibleType$lambda$0(String str) {
        String str2 = StandardNames.COLLECTIONS_PACKAGE_FQ_NAME.asString() + '.';
        if (!jj2.m6307(str, str2, false)) {
            str2 = null;
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String renderFlexibleType$lambda$1(String str) {
        String str2 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME.asString() + '.';
        if (!jj2.m6307(str, str2, false)) {
            str2 = null;
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renderFunction$lambda$0$0(KParameter kParameter) {
        kParameter.getClass();
        return renderType$default(INSTANCE, kParameter.getType(), false, 2, null);
    }

    private final void renderFunctionType(StringBuilder sb, AbstractKType abstractKType) {
        if (abstractKType.getIsMarkedNullable()) {
            sb.append("(");
        }
        if (abstractKType.getIsSuspendFunctionType()) {
            sb.append("suspend ");
        }
        lr.m6820(lr.m6822(abstractKType.getArguments()), sb, null, "(", ") -> ", null, R.styleable.AppCompatTheme_tooltipForegroundColor);
        sb.append(lr.m6846(abstractKType.getArguments()));
        if (abstractKType.getIsMarkedNullable()) {
            sb.append(")?");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renderLambda$lambda$0$1(KParameter kParameter) {
        kParameter.getClass();
        return renderType$default(INSTANCE, kParameter.getType(), false, 2, null);
    }

    private final void renderSimpleType(StringBuilder sb, KClass<?> kClass, FqNameUnsafe fqNameUnsafe, List<KTypeProjection> list, boolean z, boolean z2) {
        ReflectionObjectRenderer reflectionObjectRenderer;
        StringBuilder sb2;
        boolean z3;
        String render;
        if (kClass.getTypeParameters().size() >= list.size() || gi.m5602(kClass).getDeclaringClass() == null) {
            reflectionObjectRenderer = this;
            sb2 = sb;
            z3 = z2;
            render = RenderingUtilsKt.render(fqNameUnsafe);
        } else {
            Class declaringClass = gi.m5602(kClass).getDeclaringClass();
            declaringClass.getClass();
            reflectionObjectRenderer = this;
            sb2 = sb;
            z3 = z2;
            reflectionObjectRenderer.renderSimpleType(sb2, a42.f2510.getOrCreateKotlinClass(declaringClass), fqNameUnsafe.parent(), lr.m6830(kClass.getTypeParameters().size(), list), false, z3);
            sb2.append(".");
            render = RenderingUtilsKt.render$default(fqNameUnsafe.shortName(), false, 1, null);
        }
        sb2.append(render);
        reflectionObjectRenderer.renderTypeArgumentsAndNullability(sb2, lr.m6837(kClass.getTypeParameters().size(), list), z, z3);
    }

    public static /* synthetic */ String renderType$default(ReflectionObjectRenderer reflectionObjectRenderer, KType kType, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return reflectionObjectRenderer.renderType(kType, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renderType$lambda$0$1(Name name) {
        name.getClass();
        return RenderingUtilsKt.render$default(name, false, 1, null);
    }

    private final void renderTypeArgumentsAndNullability(StringBuilder sb, List<KTypeProjection> list, boolean z, final boolean z2) {
        StringBuilder sb2;
        if (list.isEmpty()) {
            sb2 = sb;
        } else {
            sb2 = sb;
            lr.m6820(list, sb2, null, "<", ">", new mq0(z2) { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$4
                private final boolean arg$0;

                {
                    this.arg$0 = z2;
                }

                @Override // i.mq0
                public Object invoke(Object obj) {
                    CharSequence renderTypeArgumentsAndNullability$lambda$0;
                    renderTypeArgumentsAndNullability$lambda$0 = ReflectionObjectRenderer.renderTypeArgumentsAndNullability$lambda$0(this.arg$0, (KTypeProjection) obj);
                    return renderTypeArgumentsAndNullability$lambda$0;
                }
            }, 50);
        }
        if (z) {
            sb2.append("?");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renderTypeArgumentsAndNullability$lambda$0(boolean z, KTypeProjection kTypeProjection) {
        kTypeProjection.getClass();
        return (z ? "(raw) " : "") + kTypeProjection;
    }

    public final String renderFunction(KFunction<?> function) {
        function.getClass();
        StringBuilder sb = new StringBuilder();
        ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
        reflectionObjectRenderer.appendContexts(sb, function);
        sb.append("fun ");
        reflectionObjectRenderer.appendReceivers(sb, function);
        reflectionObjectRenderer.appendName(sb, function.getName());
        lr.m6820(KCallables.getValueParameters(function), sb, ", ", "(", ")", new mq0() { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$1
            @Override // i.mq0
            public Object invoke(Object obj) {
                CharSequence renderFunction$lambda$0$0;
                renderFunction$lambda$0$0 = ReflectionObjectRenderer.renderFunction$lambda$0$0((KParameter) obj);
                return renderFunction$lambda$0$0;
            }
        }, 48);
        sb.append(": ");
        sb.append(renderType$default(reflectionObjectRenderer, function.getReturnType(), false, 2, null));
        return sb.toString();
    }

    public final String renderLambda(KFunction<?> lambda) {
        lambda.getClass();
        StringBuilder sb = new StringBuilder();
        KParameter extensionReceiverParameter = KCallables.getExtensionReceiverParameter(lambda);
        if (extensionReceiverParameter != null) {
            sb.append(renderType$default(INSTANCE, extensionReceiverParameter.getType(), false, 2, null));
            sb.append(".");
        }
        lr.m6820(KCallables.getValueParameters(lambda), sb, ", ", "(", ")", new mq0() { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$2
            @Override // i.mq0
            public Object invoke(Object obj) {
                CharSequence renderLambda$lambda$0$1;
                renderLambda$lambda$0$1 = ReflectionObjectRenderer.renderLambda$lambda$0$1((KParameter) obj);
                return renderLambda$lambda$0$1;
            }
        }, 48);
        sb.append(" -> ");
        sb.append(renderType$default(INSTANCE, lambda.getReturnType(), false, 2, null));
        return sb.toString();
    }

    public final String renderParameter(KParameter parameter) {
        String str;
        StringBuilder sb;
        parameter.getClass();
        int i2 = WhenMappings.$EnumSwitchMapping$0[parameter.getKind().ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                sb = new StringBuilder("context parameter ");
            } else if (i2 == 3) {
                str = "extension receiver parameter";
            } else {
                if (i2 != 4) {
                    jw0.m6365();
                    return null;
                }
                sb = new StringBuilder("parameter #");
                sb.append(parameter.getIndex());
                sb.append(' ');
            }
            sb.append(parameter.getName());
            str = sb.toString();
        } else {
            str = "instance parameter";
        }
        return str + " of " + INSTANCE.renderCallable(((ReflectKParameter) parameter).getCallable());
    }

    public final String renderProperty(KProperty<?> property) {
        property.getClass();
        StringBuilder sb = new StringBuilder();
        ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
        reflectionObjectRenderer.appendContexts(sb, property);
        sb.append(property instanceof KMutableProperty ? "var " : "val ");
        reflectionObjectRenderer.appendReceivers(sb, property);
        reflectionObjectRenderer.appendName(sb, property.getName());
        sb.append(": ");
        sb.append(renderType$default(reflectionObjectRenderer, property.getReturnType(), false, 2, null));
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String renderType(KType type, boolean renderRawArgumentPrefix) {
        String str;
        type.getClass();
        AbstractKType abstractKType = (AbstractKType) type;
        if (abstractKType.getIsRawType()) {
            AbstractKType lowerBound = abstractKType.getLowerBound();
            lowerBound.getClass();
            return renderType(lowerBound, true);
        }
        AbstractKType lowerBound2 = abstractKType.getLowerBound();
        AbstractKType upperBound = abstractKType.getUpperBound();
        if (lowerBound2 != null && upperBound != null) {
            return renderFlexibleType(renderType$default(this, lowerBound2, false, 2, null), renderType$default(this, upperBound, false, 2, null));
        }
        StringBuilder sb = new StringBuilder();
        KType abbreviation = abstractKType.getAbbreviation();
        if (abbreviation != null) {
            sb.append(abbreviation);
            sb.append(" /* = ");
        }
        KClassifier classifier = type.getClassifier();
        if (classifier instanceof KTypeParameter) {
            INSTANCE.appendName(sb, ((KTypeParameter) classifier).getName());
            if (!type.getIsMarkedNullable()) {
                if (abstractKType.getIsDefinitelyNotNullType()) {
                    str = " & Any";
                }
                if (abstractKType.getAbbreviation() != null) {
                    sb.append(" */");
                }
                return sb.toString();
            }
            str = "?";
            sb.append(str);
            if (abstractKType.getAbbreviation() != null) {
            }
            return sb.toString();
        }
        if (classifier instanceof KClass) {
            ReflectionObjectRenderer reflectionObjectRenderer = INSTANCE;
            KClass<?> kClass = (KClass) classifier;
            FqNameUnsafe typeClassFqName = reflectionObjectRenderer.getTypeClassFqName(abstractKType, kClass);
            if (typeClassFqName == null) {
                typeClassFqName = new FqNameUnsafe(KClassesJvm.getJvmName(kClass));
            }
            FqNameUnsafe fqNameUnsafe = typeClassFqName;
            if (!FunctionTypesKt.isNumberedFunctionClassFqName(fqNameUnsafe) || type.getArguments().contains(KTypeProjection.INSTANCE.getSTAR())) {
                reflectionObjectRenderer.renderSimpleType(sb, kClass, fqNameUnsafe, type.getArguments(), type.getIsMarkedNullable(), renderRawArgumentPrefix);
            } else {
                reflectionObjectRenderer.renderFunctionType(sb, abstractKType);
            }
        } else if (classifier instanceof KTypeAliasImpl) {
            lr.m6820(((KTypeAliasImpl) classifier).getFqName().pathSegments(), sb, ".", null, null, new mq0() { // from class: kotlin.reflect.jvm.internal.ReflectionObjectRenderer$$Lambda$3
                @Override // i.mq0
                public Object invoke(Object obj) {
                    CharSequence renderType$lambda$0$1;
                    renderType$lambda$0$1 = ReflectionObjectRenderer.renderType$lambda$0$1((Name) obj);
                    return renderType$lambda$0$1;
                }
            }, 60);
            INSTANCE.renderTypeArgumentsAndNullability(sb, type.getArguments(), type.getIsMarkedNullable(), renderRawArgumentPrefix);
        } else {
            str = "???";
            sb.append(str);
        }
        if (abstractKType.getAbbreviation() != null) {
        }
        return sb.toString();
    }
}
