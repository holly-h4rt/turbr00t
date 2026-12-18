package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qn0 implements ow {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f12413;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f12414;

    public /* synthetic */ qn0(Object obj, int i2) {
        this.f12414 = i2;
        this.f12413 = obj;
    }

    @Override // i.ow
    public final void accept(Object obj) {
        rn0 rn0Var = (rn0) obj;
        if (this.f12414 == 0) {
            if (rn0Var == null) {
                rn0Var = new rn0(-3);
            }
            ((yy) this.f12413).m10261(rn0Var);
            return;
        }
        synchronized (sn0.f13550) {
            df2 df2Var = sn0.f13547;
            ArrayList arrayList = (ArrayList) df2Var.get((String) this.f12413);
            if (arrayList != null) {
                df2Var.remove((String) this.f12413);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((ow) arrayList.get(i2)).accept(rn0Var);
                }
            }
        }
    }
}
