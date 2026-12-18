package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class NameResolverUtilKt {
    public static final ClassId getClassId(NameResolver nameResolver, int i2) {
        nameResolver.getClass();
        return ClassId.Companion.fromString(nameResolver.getQualifiedClassName(i2), nameResolver.isLocalClassName(i2));
    }

    public static final Name getName(NameResolver nameResolver, int i2) {
        nameResolver.getClass();
        Name guessByFirstCharacter = Name.guessByFirstCharacter(nameResolver.getString(i2));
        guessByFirstCharacter.getClass();
        return guessByFirstCharacter;
    }
}
