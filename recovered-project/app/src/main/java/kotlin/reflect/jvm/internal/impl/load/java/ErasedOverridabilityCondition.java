package kotlin.reflect.jvm.internal.impl.load.java;

import i.cd2;
import i.ck0;
import i.ed2;
import i.el0;
import i.ia;
import i.ja;
import i.mq0;
import i.mr;
import i.os2;
import i.xf0;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OverridingUtil.OverrideCompatibilityInfo.Result.values().length];
            try {
                iArr[OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    public ExternalOverridabilityCondition.Contract getContract() {
        return ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    public ExternalOverridabilityCondition.Result isOverridable(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        callableDescriptor.getClass();
        callableDescriptor2.getClass();
        if (callableDescriptor2 instanceof JavaMethodDescriptor) {
            JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) callableDescriptor2;
            List<TypeParameterDescriptor> typeParameters = javaMethodDescriptor.getTypeParameters();
            typeParameters.getClass();
            if (typeParameters.isEmpty()) {
                OverridingUtil.OverrideCompatibilityInfo basicOverridabilityProblem = OverridingUtil.getBasicOverridabilityProblem(callableDescriptor, callableDescriptor2);
                if ((basicOverridabilityProblem != null ? basicOverridabilityProblem.getResult() : null) == null) {
                    List<ValueParameterDescriptor> valueParameters = javaMethodDescriptor.getValueParameters();
                    valueParameters.getClass();
                    ia iaVar = new ia(valueParameters, 1);
                    ErasedOverridabilityCondition$$Lambda$0 erasedOverridabilityCondition$$Lambda$0 = new mq0() { // from class: kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition$$Lambda$0
                        @Override // i.mq0
                        public Object invoke(Object obj) {
                            KotlinType type;
                            type = ((ValueParameterDescriptor) obj).getType();
                            return type;
                        }
                    };
                    erasedOverridabilityCondition$$Lambda$0.getClass();
                    os2 os2Var = new os2(iaVar, erasedOverridabilityCondition$$Lambda$0);
                    KotlinType returnType = javaMethodDescriptor.getReturnType();
                    returnType.getClass();
                    el0 m5116 = ed2.m5116(ja.m6215(new cd2[]{os2Var, new ia(returnType, 3)}));
                    ReceiverParameterDescriptor extensionReceiverParameter = javaMethodDescriptor.getExtensionReceiverParameter();
                    ck0 ck0Var = new ck0(ed2.m5116(ja.m6215(new cd2[]{m5116, new ia(mr.m7319(extensionReceiverParameter != null ? extensionReceiverParameter.getType() : null), 1)})));
                    while (true) {
                        if (ck0Var.hasNext()) {
                            KotlinType kotlinType = (KotlinType) ck0Var.next();
                            if (!kotlinType.getArguments().isEmpty() && !(kotlinType.unwrap() instanceof RawTypeImpl)) {
                                break;
                            }
                        } else {
                            CallableDescriptor substitute = callableDescriptor.substitute(new RawSubstitution(null, 1, null).buildSubstitutor());
                            if (substitute != null) {
                                if (substitute instanceof SimpleFunctionDescriptor) {
                                    SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) substitute;
                                    List<TypeParameterDescriptor> typeParameters2 = simpleFunctionDescriptor.getTypeParameters();
                                    typeParameters2.getClass();
                                    if (!typeParameters2.isEmpty()) {
                                        substitute = simpleFunctionDescriptor.newCopyBuilder().setTypeParameters(xf0.f16260).build();
                                        substitute.getClass();
                                    }
                                }
                                OverridingUtil.OverrideCompatibilityInfo.Result result = OverridingUtil.DEFAULT.isOverridableByWithoutExternalConditions(substitute, callableDescriptor2, false).getResult();
                                result.getClass();
                                if (WhenMappings.$EnumSwitchMapping$0[result.ordinal()] == 1) {
                                    return ExternalOverridabilityCondition.Result.OVERRIDABLE;
                                }
                            }
                        }
                    }
                }
            }
        }
        return ExternalOverridabilityCondition.Result.UNKNOWN;
    }
}
