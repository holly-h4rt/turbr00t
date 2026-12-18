package i;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class da implements lu2 {
    @Override // i.lu2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        Type genericComponentType;
        Type type = yv2Var.getType();
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    genericComponentType = cls.getComponentType();
                }
            }
            return null;
        }
        genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        return new ea(y92Var, y92Var.m10088(yv2.get(genericComponentType)), lt2.m6883(genericComponentType));
    }
}
