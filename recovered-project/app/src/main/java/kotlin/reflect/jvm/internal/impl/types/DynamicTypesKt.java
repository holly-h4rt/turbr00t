package kotlin.reflect.jvm.internal.impl.types;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class DynamicTypesKt {
    public static final boolean isDynamic(KotlinType kotlinType) {
        kotlinType.getClass();
        return kotlinType.unwrap() instanceof DynamicType;
    }
}
