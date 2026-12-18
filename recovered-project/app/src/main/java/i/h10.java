package i;

import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class h10 implements lu2 {
    public final String toString() {
        return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
    }

    @Override // i.lu2
    /* renamed from: ۦۖ۫ */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        if (yv2Var.getRawType() == Date.class) {
            return new k10(j10.f7508, 2, 2);
        }
        return null;
    }
}
