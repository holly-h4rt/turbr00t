package kotlin.reflect.jvm.internal.impl.util;

import i.f30;
import i.g10;
import i.zw1;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.util.Check;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ValueParameterCountCheck implements Check {
    private final String description;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class AtLeast extends ValueParameterCountCheck {
        private final int n;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AtLeast(int i2) {
            super(r0.toString(), null);
            StringBuilder m10439 = zw1.m10439(i2, "must have at least ", " value parameter");
            m10439.append(i2 > 1 ? "s" : "");
            this.n = i2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        public boolean check(FunctionDescriptor functionDescriptor) {
            functionDescriptor.getClass();
            return functionDescriptor.getValueParameters().size() >= this.n;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Equals extends ValueParameterCountCheck {
        private final int n;

        public Equals(int i2) {
            super(f30.m5269(i2, "must have exactly ", " value parameters"), null);
            this.n = i2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        public boolean check(FunctionDescriptor functionDescriptor) {
            functionDescriptor.getClass();
            return functionDescriptor.getValueParameters().size() == this.n;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class NoValueParameters extends ValueParameterCountCheck {
        public static final NoValueParameters INSTANCE = new NoValueParameters();

        private NoValueParameters() {
            super("must have no value parameters", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        public boolean check(FunctionDescriptor functionDescriptor) {
            functionDescriptor.getClass();
            return functionDescriptor.getValueParameters().isEmpty();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class SingleValueParameter extends ValueParameterCountCheck {
        public static final SingleValueParameter INSTANCE = new SingleValueParameter();

        private SingleValueParameter() {
            super("must have a single value parameter", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        public boolean check(FunctionDescriptor functionDescriptor) {
            functionDescriptor.getClass();
            return functionDescriptor.getValueParameters().size() == 1;
        }
    }

    private ValueParameterCountCheck(String str) {
        this.description = str;
    }

    public /* synthetic */ ValueParameterCountCheck(String str, g10 g10Var) {
        this(str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public String getDescription() {
        return this.description;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    public /* bridge */ String invoke(FunctionDescriptor functionDescriptor) {
        return Check.DefaultImpls.invoke(this, functionDescriptor);
    }
}
