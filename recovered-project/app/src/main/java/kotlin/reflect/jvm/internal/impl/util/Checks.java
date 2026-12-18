package kotlin.reflect.jvm.internal.impl.util;

import i.g10;
import i.mq0;
import i.n42;
import i.y21;
import java.util.Arrays;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.util.CheckResult;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class Checks {
    private final mq0 additionalCheck;
    private final Check[] checks;
    private final Name name;
    private final Collection<Name> nameList;
    private final n42 regex;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(n42 n42Var, Check[] checkArr, mq0 mq0Var) {
        this((Name) null, n42Var, (Collection<Name>) null, mq0Var, (Check[]) Arrays.copyOf(checkArr, checkArr.length));
        n42Var.getClass();
        checkArr.getClass();
        mq0Var.getClass();
    }

    public /* synthetic */ Checks(n42 n42Var, Check[] checkArr, mq0 mq0Var, int i2, g10 g10Var) {
        this(n42Var, checkArr, (i2 & 4) != 0 ? new mq0() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.3
            @Override // i.mq0
            public final Void invoke(FunctionDescriptor functionDescriptor) {
                functionDescriptor.getClass();
                return null;
            }
        } : mq0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(Collection<Name> collection, Check[] checkArr, mq0 mq0Var) {
        this((Name) null, (n42) null, collection, mq0Var, (Check[]) Arrays.copyOf(checkArr, checkArr.length));
        collection.getClass();
        checkArr.getClass();
        mq0Var.getClass();
    }

    public /* synthetic */ Checks(Collection collection, Check[] checkArr, mq0 mq0Var, int i2, g10 g10Var) {
        this((Collection<Name>) collection, checkArr, (i2 & 4) != 0 ? new mq0() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.4
            @Override // i.mq0
            public final Void invoke(FunctionDescriptor functionDescriptor) {
                functionDescriptor.getClass();
                return null;
            }
        } : mq0Var);
    }

    private Checks(Name name, n42 n42Var, Collection<Name> collection, mq0 mq0Var, Check... checkArr) {
        this.name = name;
        this.regex = n42Var;
        this.nameList = collection;
        this.additionalCheck = mq0Var;
        this.checks = checkArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(Name name, Check[] checkArr, mq0 mq0Var) {
        this(name, (n42) null, (Collection<Name>) null, mq0Var, (Check[]) Arrays.copyOf(checkArr, checkArr.length));
        name.getClass();
        checkArr.getClass();
        mq0Var.getClass();
    }

    public /* synthetic */ Checks(Name name, Check[] checkArr, mq0 mq0Var, int i2, g10 g10Var) {
        this(name, checkArr, (i2 & 4) != 0 ? new mq0() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.2
            @Override // i.mq0
            public final Void invoke(FunctionDescriptor functionDescriptor) {
                functionDescriptor.getClass();
                return null;
            }
        } : mq0Var);
    }

    public final CheckResult checkAll(FunctionDescriptor functionDescriptor) {
        functionDescriptor.getClass();
        for (Check check : this.checks) {
            String invoke = check.invoke(functionDescriptor);
            if (invoke != null) {
                return new CheckResult.IllegalSignature(invoke);
            }
        }
        String str = (String) this.additionalCheck.invoke(functionDescriptor);
        return str != null ? new CheckResult.IllegalSignature(str) : CheckResult.SuccessCheck.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r2.regex.m7460(r0) != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isApplicable(FunctionDescriptor functionDescriptor) {
        functionDescriptor.getClass();
        if (this.name == null || y21.m9980(functionDescriptor.getName(), this.name)) {
            if (this.regex != null) {
                String asString = functionDescriptor.getName().asString();
                asString.getClass();
            }
            Collection<Name> collection = this.nameList;
            if (collection == null || collection.contains(functionDescriptor.getName())) {
                return true;
            }
        }
        return false;
    }
}
