package i;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class gz1 extends bn implements KProperty {
    private final boolean syntheticJavaProperty;

    public gz1(Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.syntheticJavaProperty = (i2 & 2) == 2;
    }

    @Override // i.bn
    public KCallable compute() {
        return !this.syntheticJavaProperty ? super.compute() : this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gz1) {
            gz1 gz1Var = (gz1) obj;
            if (getOwner().equals(gz1Var.getOwner()) && getName().equals(gz1Var.getName()) && getSignature().equals(gz1Var.getSignature()) && y21.m9980(getBoundReceiver(), gz1Var.getBoundReceiver())) {
                return true;
            }
        } else if (obj instanceof KProperty) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // i.bn
    public KProperty getReflected() {
        if (this.syntheticJavaProperty) {
            jw0.m6358("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        KCallable compute = compute();
        if (compute != this) {
            return (KProperty) compute;
        }
        throw new zx();
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // kotlin.reflect.KProperty
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // kotlin.reflect.KProperty
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        KCallable compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
