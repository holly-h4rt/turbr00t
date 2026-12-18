package kotlin.reflect.jvm.internal.impl.types;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class TypeProjectionBase implements TypeProjection {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TypeProjection) {
            TypeProjection typeProjection = (TypeProjection) obj;
            if (isStarProjection() == typeProjection.isStarProjection() && getProjectionKind() == typeProjection.getProjectionKind() && getType().equals(typeProjection.getType())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = getProjectionKind().hashCode() * 31;
        if (TypeUtils.noExpectedType(getType())) {
            return hashCode + 19;
        }
        return hashCode + (isStarProjection() ? 17 : getType().hashCode());
    }

    public String toString() {
        if (isStarProjection()) {
            return "*";
        }
        if (getProjectionKind() == Variance.INVARIANT) {
            return getType().toString();
        }
        return getProjectionKind() + " " + getType();
    }
}
