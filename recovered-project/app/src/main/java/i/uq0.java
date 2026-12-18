package i;

import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class uq0 extends bn implements tq0, KFunction {
    private final int arity;

    public uq0(Object obj, String str, int i2, String str2, int i3, Class cls) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.arity = i2;
    }

    @Override // i.bn
    public KCallable computeReflected() {
        return a42.f2510.function(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uq0) {
            uq0 uq0Var = (uq0) obj;
            if (getName().equals(uq0Var.getName()) && getSignature().equals(uq0Var.getSignature()) && y21.m9980(getBoundReceiver(), uq0Var.getBoundReceiver()) && y21.m9980(getOwner(), uq0Var.getOwner())) {
                return true;
            }
        } else if (obj instanceof KFunction) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // i.tq0
    public int getArity() {
        return this.arity;
    }

    @Override // i.bn
    public KFunction getReflected() {
        KCallable compute = compute();
        if (compute != this) {
            return (KFunction) compute;
        }
        throw new zx();
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // kotlin.reflect.KFunction
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // i.bn, kotlin.reflect.KCallable
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        KCallable compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
