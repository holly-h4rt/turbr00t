package kotlin.reflect.jvm.internal;

import i.a42;
import i.b42;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lkotlin/reflect/jvm/internal/StandardKTypes;", "", "<init>", "()V", "ANY", "Lkotlin/reflect/KType;", "getANY", "()Lkotlin/reflect/KType;", "NULLABLE_ANY", "getNULLABLE_ANY", "CLONEABLE", "getCLONEABLE", "SERIALIZABLE", "getSERIALIZABLE", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StandardKTypes {
    private static final KType ANY;
    private static final KType CLONEABLE;
    public static final StandardKTypes INSTANCE = new StandardKTypes();
    private static final KType NULLABLE_ANY;
    private static final KType SERIALIZABLE;

    static {
        b42 b42Var = a42.f2510;
        KClass orCreateKotlinClass = b42Var.getOrCreateKotlinClass(Object.class);
        List list = Collections.EMPTY_LIST;
        ANY = b42Var.typeOf(orCreateKotlinClass, list, false);
        NULLABLE_ANY = b42Var.typeOf(b42Var.getOrCreateKotlinClass(Object.class), list, true);
        CLONEABLE = b42Var.typeOf(b42Var.getOrCreateKotlinClass(Cloneable.class), list, false);
        SERIALIZABLE = b42Var.typeOf(b42Var.getOrCreateKotlinClass(Serializable.class), list, false);
    }

    private StandardKTypes() {
    }

    public final KType getANY() {
        return ANY;
    }

    public final KType getCLONEABLE() {
        return CLONEABLE;
    }

    public final KType getNULLABLE_ANY() {
        return NULLABLE_ANY;
    }

    public final KType getSERIALIZABLE() {
        return SERIALIZABLE;
    }
}
