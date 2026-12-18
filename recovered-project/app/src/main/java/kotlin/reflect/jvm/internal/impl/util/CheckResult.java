package kotlin.reflect.jvm.internal.impl.util;

import i.g10;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class CheckResult {
    private final boolean isSuccess;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IllegalFunctionName extends CheckResult {
        public static final IllegalFunctionName INSTANCE = new IllegalFunctionName();

        private IllegalFunctionName() {
            super(false, null);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IllegalSignature extends CheckResult {
        private final String error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IllegalSignature(String str) {
            super(false, null);
            str.getClass();
            this.error = str;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class SuccessCheck extends CheckResult {
        public static final SuccessCheck INSTANCE = new SuccessCheck();

        private SuccessCheck() {
            super(true, null);
        }
    }

    private CheckResult(boolean z) {
        this.isSuccess = z;
    }

    public /* synthetic */ CheckResult(boolean z, g10 g10Var) {
        this(z);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }
}
