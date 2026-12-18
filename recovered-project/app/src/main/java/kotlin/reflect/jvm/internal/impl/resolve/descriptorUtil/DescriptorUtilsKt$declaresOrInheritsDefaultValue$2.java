package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import i.mq0;
import i.vq0;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class DescriptorUtilsKt$declaresOrInheritsDefaultValue$2 extends vq0 implements mq0 {
    public static final DescriptorUtilsKt$declaresOrInheritsDefaultValue$2 INSTANCE = new DescriptorUtilsKt$declaresOrInheritsDefaultValue$2();

    public DescriptorUtilsKt$declaresOrInheritsDefaultValue$2() {
        super(1, ValueParameterDescriptor.class, "declaresDefaultValue", "declaresDefaultValue()Z", 0);
    }

    @Override // i.mq0
    public final Boolean invoke(ValueParameterDescriptor valueParameterDescriptor) {
        valueParameterDescriptor.getClass();
        return Boolean.valueOf(valueParameterDescriptor.declaresDefaultValue());
    }
}
