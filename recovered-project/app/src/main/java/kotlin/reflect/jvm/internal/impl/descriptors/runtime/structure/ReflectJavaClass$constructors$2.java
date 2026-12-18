package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i.mq0;
import i.vq0;
import java.lang.reflect.Constructor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ReflectJavaClass$constructors$2 extends vq0 implements mq0 {
    public static final ReflectJavaClass$constructors$2 INSTANCE = new ReflectJavaClass$constructors$2();

    public ReflectJavaClass$constructors$2() {
        super(1, ReflectJavaConstructor.class, "<init>", "<init>(Ljava/lang/reflect/Constructor;)V", 0);
    }

    @Override // i.mq0
    public final ReflectJavaConstructor invoke(Constructor<?> constructor) {
        constructor.getClass();
        return new ReflectJavaConstructor(constructor);
    }
}
