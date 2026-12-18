package kotlin.reflect.jvm.internal.impl.builtins.functions;

import i.qe3;
import i.xf0;
import i.y21;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionInvokeDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class FunctionClassScope extends GivenFunctionsMemberScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassScope(StorageManager storageManager, FunctionClassDescriptor functionClassDescriptor) {
        super(storageManager, functionClassDescriptor);
        storageManager.getClass();
        functionClassDescriptor.getClass();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    public List<FunctionDescriptor> computeDeclaredFunctions() {
        FunctionInvokeDescriptor.Factory factory;
        FunctionClassDescriptor functionClassDescriptor;
        boolean z;
        ClassDescriptor containingClass = getContainingClass();
        containingClass.getClass();
        FunctionTypeKind functionTypeKind = ((FunctionClassDescriptor) containingClass).getFunctionTypeKind();
        if (y21.m9980(functionTypeKind, FunctionTypeKind.Function.INSTANCE)) {
            factory = FunctionInvokeDescriptor.Factory;
            functionClassDescriptor = (FunctionClassDescriptor) getContainingClass();
            z = false;
        } else {
            if (!y21.m9980(functionTypeKind, FunctionTypeKind.SuspendFunction.INSTANCE)) {
                return xf0.f16260;
            }
            factory = FunctionInvokeDescriptor.Factory;
            functionClassDescriptor = (FunctionClassDescriptor) getContainingClass();
            z = true;
        }
        return qe3.m8502(factory.create(functionClassDescriptor, z));
    }
}
