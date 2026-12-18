package i;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.Properties;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kr implements lu2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8535;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final nw f8536;

    public /* synthetic */ kr(nw nwVar, int i2) {
        this.f8535 = i2;
        this.f8536 = nwVar;
    }

    @Override // i.lu2
    /* renamed from: ۦۖ۫ */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        Class cls;
        Type[] actualTypeArguments;
        int i2 = this.f8535;
        nw nwVar = this.f8536;
        cls = Object.class;
        if (i2 == 0) {
            Type type = yv2Var.getType();
            Class rawType = yv2Var.getRawType();
            if (!Collection.class.isAssignableFrom(rawType)) {
                return null;
            }
            Type m6882 = lt2.m6882(type, rawType, Collection.class);
            cls = m6882 instanceof ParameterizedType ? ((ParameterizedType) m6882).getActualTypeArguments()[0] : Object.class;
            return new jr(new v41(y92Var, y92Var.m10088(yv2.get(cls)), cls, 2), nwVar.m7578(yv2Var, false), 0);
        }
        Type type2 = yv2Var.getType();
        Class rawType2 = yv2Var.getRawType();
        if (!Map.class.isAssignableFrom(rawType2)) {
            return null;
        }
        if (Properties.class.isAssignableFrom(rawType2)) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            Type m68822 = lt2.m6882(type2, rawType2, Map.class);
            actualTypeArguments = m68822 instanceof ParameterizedType ? ((ParameterizedType) m68822).getActualTypeArguments() : new Type[]{cls, cls};
        }
        Type type3 = actualTypeArguments[0];
        Type type4 = actualTypeArguments[1];
        return new v41(this, new v41(y92Var, (type3 == Boolean.TYPE || type3 == Boolean.class) ? rv2.f13109 : y92Var.m10088(yv2.get(type3)), type3, 2), new v41(y92Var, y92Var.m10088(yv2.get(type4)), type4, 2), nwVar.m7578(yv2Var, false));
    }
}
