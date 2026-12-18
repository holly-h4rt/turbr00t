package i;

import java.util.List;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class b42 {
    private static final String KOTLIN_JVM_FUNCTIONS = "kotlin.jvm.functions.";

    public KFunction function(uq0 uq0Var) {
        return uq0Var;
    }

    public KClass getOrCreateKotlinClass(Class cls) {
        return new sq(cls);
    }

    public KDeclarationContainer getOrCreateKotlinPackage(Class cls, String str) {
        return new gt1(cls);
    }

    public KType mutableCollectionType(KType kType) {
        xv2 xv2Var = (xv2) kType;
        KClassifier classifier = kType.getClassifier();
        List<KTypeProjection> arguments = kType.getArguments();
        xv2Var.getClass();
        return new xv2(classifier, arguments, xv2Var.f16421 | 2);
    }

    public KMutableProperty1 mutableProperty1(un1 un1Var) {
        return un1Var;
    }

    public KProperty0 property0(az1 az1Var) {
        return az1Var;
    }

    public KProperty1 property1(cz1 cz1Var) {
        return cz1Var;
    }

    public KProperty2 property2(ez1 ez1Var) {
        return ez1Var;
    }

    public String renderLambdaToString(p71 p71Var) {
        return renderLambdaToString((tq0) p71Var);
    }

    public String renderLambdaToString(tq0 tq0Var) {
        String obj = tq0Var.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith(KOTLIN_JVM_FUNCTIONS) ? obj.substring(21) : obj;
    }

    public KType typeOf(KClassifier kClassifier, List list, boolean z) {
        kClassifier.getClass();
        list.getClass();
        return new xv2(kClassifier, list, z ? 1 : 0);
    }
}
