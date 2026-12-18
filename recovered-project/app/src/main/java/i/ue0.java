package i;

import android.os.Build;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ue0 extends qe3 {

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ ve0 f14630;

    public ue0(ve0 ve0Var) {
        this.f14630 = ve0Var;
    }

    @Override // i.qe3
    /* renamed from: ۦۘۢ */
    public final void mo3959(p7 p7Var) {
        ve0 ve0Var = this.f14630;
        ve0Var.f15207 = p7Var;
        p7 p7Var2 = ve0Var.f15207;
        af0 af0Var = ve0Var.f15206;
        ve0Var.f15205 = new t80(p7Var2, af0Var.f2702, af0Var.f2701, Build.VERSION.SDK_INT >= 34 ? gf0.m5540() : b23.m3645());
        af0 af0Var2 = ve0Var.f15206;
        ArrayList arrayList = new ArrayList();
        af0Var2.f2705.writeLock().lock();
        try {
            af0Var2.f2706 = 1;
            arrayList.addAll(af0Var2.f2704);
            af0Var2.f2704.clear();
            af0Var2.f2705.writeLock().unlock();
            af0Var2.f2700.post(new ye0(arrayList, af0Var2.f2706, (Throwable) null));
        } catch (Throwable th) {
            af0Var2.f2705.writeLock().unlock();
            throw th;
        }
    }

    @Override // i.qe3
    /* renamed from: ۦۘۥ */
    public final void mo3960(Throwable th) {
        this.f14630.f15206.m3469(th);
    }
}
