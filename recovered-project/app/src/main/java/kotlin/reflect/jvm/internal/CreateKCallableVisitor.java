package kotlin.reflect.jvm.internal;

import com.google.firebase.messaging.Constants;
import i.jw0;
import i.zw2;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorVisitorEmptyBodies;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lkotlin/reflect/jvm/internal/CreateKCallableVisitor;", "Lkotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorVisitorEmptyBodies;", "Lkotlin/reflect/jvm/internal/DescriptorKCallable;", "Li/zw2;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "descriptor", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "visitPropertyDescriptor", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Li/zw2;)Lkotlin/reflect/jvm/internal/DescriptorKCallable;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "visitFunctionDescriptor", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Li/zw2;)Lkotlin/reflect/jvm/internal/DescriptorKCallable;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public class CreateKCallableVisitor extends DeclarationDescriptorVisitorEmptyBodies<DescriptorKCallable<?>, zw2> {
    private final KDeclarationContainerImpl container;

    public CreateKCallableVisitor(KDeclarationContainerImpl kDeclarationContainerImpl) {
        kDeclarationContainerImpl.getClass();
        this.container = kDeclarationContainerImpl;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorVisitorEmptyBodies, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public DescriptorKCallable<?> visitFunctionDescriptor(FunctionDescriptor functionDescriptor, zw2 zw2Var) {
        functionDescriptor.getClass();
        zw2Var.getClass();
        return new DescriptorKFunction(this.container, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorVisitorEmptyBodies, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
    public DescriptorKCallable<?> visitPropertyDescriptor(PropertyDescriptor propertyDescriptor, zw2 zw2Var) {
        int i2;
        propertyDescriptor.getClass();
        zw2Var.getClass();
        List<ReceiverParameterDescriptor> contextReceiverParameters = propertyDescriptor.getContextReceiverParameters();
        contextReceiverParameters.getClass();
        if (contextReceiverParameters.isEmpty()) {
            i2 = (propertyDescriptor.getDispatchReceiverParameter() != null ? 1 : 0) + (propertyDescriptor.getExtensionReceiverParameter() != null ? 1 : 0);
        } else {
            i2 = -1;
        }
        if (propertyDescriptor.isVar()) {
            if (i2 == -1) {
                return new DescriptorKMutablePropertyN(this.container, propertyDescriptor);
            }
            if (i2 == 0) {
                return new DescriptorKMutableProperty0(this.container, propertyDescriptor);
            }
            if (i2 == 1) {
                return new DescriptorKMutableProperty1(this.container, propertyDescriptor);
            }
            if (i2 == 2) {
                return new DescriptorKMutableProperty2(this.container, propertyDescriptor);
            }
        } else {
            if (i2 == -1) {
                return new DescriptorKPropertyN(this.container, propertyDescriptor);
            }
            if (i2 == 0) {
                return new DescriptorKProperty0(this.container, propertyDescriptor);
            }
            if (i2 == 1) {
                return new DescriptorKProperty1(this.container, propertyDescriptor);
            }
            if (i2 == 2) {
                return new DescriptorKProperty2(this.container, propertyDescriptor);
            }
        }
        jw0.m6370(propertyDescriptor, "Unsupported property: ");
        return null;
    }
}
