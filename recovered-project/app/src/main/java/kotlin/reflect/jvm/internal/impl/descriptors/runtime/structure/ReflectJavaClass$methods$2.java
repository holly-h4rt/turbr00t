package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i.mq0;
import i.vq0;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ReflectJavaClass$methods$2 extends vq0 implements mq0 {
    public static final ReflectJavaClass$methods$2 INSTANCE = new ReflectJavaClass$methods$2();

    public ReflectJavaClass$methods$2() {
        super(1, ReflectJavaMethod.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);
    }

    @Override // i.mq0
    public final ReflectJavaMethod invoke(Method method) {
        method.getClass();
        return new ReflectJavaMethod(method);
    }
}
