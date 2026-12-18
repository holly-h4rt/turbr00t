package i;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mr2 extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ boolean f9825;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ur2 f9826;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr2(ur2 ur2Var, c01 c01Var, boolean z) {
        super(c01Var);
        this.f9826 = ur2Var;
        this.f9825 = z;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        ur2 ur2Var = this.f9826;
        List list = ur2Var.f14837;
        lr2 lr2Var = ur2Var.f14836;
        boolean z = ur2Var.f14833;
        boolean z2 = this.f9825;
        ur2Var.f14833 = z2;
        ur2Var.f14832 = "";
        if (!z2) {
            return z ? ur2Var.m9538().getTorrent().getFilesForFolderView(lr2Var) : new ArrayList(list);
        }
        ur2Var.m9538().getTorrent().resetFolderView(z ? ur2Var.m9538().getTorrent().getFilesForFolderView(lr2Var) : new ArrayList(list));
        return ur2Var.m9538().getTorrent().getFilesListForPath("", lr2Var);
    }

    @Override // i.bb1
    public final void onError2(Throwable th) {
        super.onError2(th);
        this.f9826.m9537();
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        ur2 ur2Var = this.f9826;
        ur2Var.m9543();
        ur2Var.m9542();
        ur2Var.addAll((Collection) obj);
        ur2Var.m9537();
    }
}
