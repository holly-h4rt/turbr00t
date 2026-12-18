package kotlin.reflect;

import i.mq0;
import i.vq0;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* synthetic */ class ParameterizedTypeImpl$getTypeName$1$1 extends vq0 implements mq0 {
    public static final ParameterizedTypeImpl$getTypeName$1$1 INSTANCE = new ParameterizedTypeImpl$getTypeName$1$1();

    public ParameterizedTypeImpl$getTypeName$1$1() {
        super(1, TypesJVMKt.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
    }

    @Override // i.mq0
    public final String invoke(Type type) {
        String typeToString;
        type.getClass();
        typeToString = TypesJVMKt.typeToString(type);
        return typeToString;
    }
}
