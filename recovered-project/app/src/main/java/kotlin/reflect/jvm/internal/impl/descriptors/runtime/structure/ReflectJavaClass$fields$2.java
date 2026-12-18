package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i.mq0;
import i.vq0;
import java.lang.reflect.Field;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ReflectJavaClass$fields$2 extends vq0 implements mq0 {
    public static final ReflectJavaClass$fields$2 INSTANCE = new ReflectJavaClass$fields$2();

    public ReflectJavaClass$fields$2() {
        super(1, ReflectJavaField.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);
    }

    @Override // i.mq0
    public final ReflectJavaField invoke(Field field) {
        field.getClass();
        return new ReflectJavaField(field);
    }
}
