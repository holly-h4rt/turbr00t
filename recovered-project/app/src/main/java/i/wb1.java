package i;

import acr.browser.lightning.view.OnRecyclerViewItemClickListener;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class wb1 implements li1, OnRecyclerViewItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ fc1 f15695;

    public /* synthetic */ wb1(fc1 fc1Var) {
        this.f15695 = fc1Var;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        p80 p80Var = this.f15695.f5508;
        if (p80Var != null) {
            p80Var.onCancel();
        }
        mi1Var.dismiss();
    }

    @Override // acr.browser.lightning.view.OnRecyclerViewItemClickListener
    public void onItemClick(int i2, Object obj) {
        fc1 fc1Var = this.f15695;
        try {
            fc1Var.m5347((vb1) obj);
        } catch (Exception e) {
            d43.m4315(fc1Var.f5518, e.getMessage(), 1);
        }
    }
}
