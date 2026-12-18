package i;

import java.sql.Timestamp;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class xg2 implements lu2 {
    @Override // i.lu2
    /* renamed from: ۦۖ۫ */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        if (yv2Var.getRawType() == Timestamp.class) {
            return new yg2(y92Var.m10080(Date.class));
        }
        return null;
    }
}
