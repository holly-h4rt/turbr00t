package i;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ms0 implements GenericArrayType {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Type f9831;

    public ms0(Type type) {
        Objects.requireNonNull(type);
        this.f9831 = lt2.m6871(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && lt2.m6894(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f9831;
    }

    public final int hashCode() {
        return this.f9831.hashCode();
    }

    public final String toString() {
        return lt2.m6896(this.f9831) + "[]";
    }
}
