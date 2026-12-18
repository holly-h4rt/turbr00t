package i;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class os0 implements WildcardType {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Type f10868;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Type f10869;

    public os0(Type[] typeArr, Type[] typeArr2) {
        int length = typeArr2.length;
        if (length > 1) {
            jk.m6316("At most one lower bound is supported");
            throw null;
        }
        if (typeArr.length != 1) {
            jk.m6316("Exactly one upper bound must be specified");
            throw null;
        }
        if (length != 1) {
            Objects.requireNonNull(typeArr[0]);
            lt2.m6862(typeArr[0]);
            this.f10869 = null;
            this.f10868 = lt2.m6871(typeArr[0]);
            return;
        }
        Objects.requireNonNull(typeArr2[0]);
        lt2.m6862(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            jk.m6316("When lower bound is specified, upper bound must be Object");
            throw null;
        }
        this.f10869 = lt2.m6871(typeArr2[0]);
        this.f10868 = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && lt2.m6894(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f10869;
        return type != null ? new Type[]{type} : lt2.f9151;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f10868};
    }

    public final int hashCode() {
        Type type = this.f10869;
        return (this.f10868.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public final String toString() {
        Type type = this.f10869;
        if (type != null) {
            return "? super " + lt2.m6896(type);
        }
        Type type2 = this.f10868;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + lt2.m6896(type2);
    }
}
