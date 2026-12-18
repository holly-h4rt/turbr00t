package i;

import java.util.Collections;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.ReflectionFactoryImpl;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class a42 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final KClass[] f2509;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final b42 f2510;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [i.b42] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9 */
    static {
        ?? r0;
        try {
            r0 = (b42) ReflectionFactoryImpl.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            r0 = 0;
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        f2510 = r0;
        f2509 = new KClass[0];
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static KType m3326(Class cls, KTypeProjection kTypeProjection) {
        b42 b42Var = f2510;
        return b42Var.typeOf(b42Var.getOrCreateKotlinClass(cls), Collections.singletonList(kTypeProjection), false);
    }
}
