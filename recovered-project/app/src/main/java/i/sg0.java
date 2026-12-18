package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class sg0 implements lu2 {
    @Override // i.lu2
    /* renamed from: ۦۖ۫ */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        Class rawType = yv2Var.getRawType();
        if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
            return null;
        }
        if (!rawType.isEnum()) {
            rawType = rawType.getSuperclass();
        }
        return new tg0(rawType);
    }
}
