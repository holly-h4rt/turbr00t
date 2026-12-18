package i;

import acr.browser.lightning.view.FileNameView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class y40 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16550;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f16551;

    public /* synthetic */ y40(FileNameView fileNameView, int i2) {
        this.f16550 = i2;
        this.f16551 = fileNameView;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f16550;
        FileNameView fileNameView = this.f16551;
        if (i2 == 0) {
            fileNameView.setFileName("");
        } else {
            mi1Var.dismiss();
            fileNameView.requestFocusName();
        }
    }
}
