package acr.browser.lightning.view;

import acr.browser.lightning.view.IDMDownloadListener;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f511;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f512;

    public /* synthetic */ i(FileNameView fileNameView, int i2) {
        this.f511 = i2;
        this.f512 = fileNameView;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f511;
        FileNameView fileNameView = this.f512;
        if (i2 == 0) {
            IDMDownloadListener.AnonymousClass10.AnonymousClass1.lambda$onPostExecute$6(fileNameView, mi1Var, m30Var);
        } else if (i2 != 1) {
            IDMDownloadListener.AnonymousClass11.AnonymousClass2.lambda$onPostExecute$6(fileNameView, mi1Var, m30Var);
        } else {
            IDMDownloadListener.AnonymousClass11.AnonymousClass1.lambda$onPostExecute$1(fileNameView, mi1Var, m30Var);
        }
    }
}
