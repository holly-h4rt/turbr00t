package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.FileNameView;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class y implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f221;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f222;

    public /* synthetic */ y(FileNameView fileNameView, int i2) {
        this.f221 = i2;
        this.f222 = fileNameView;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f221;
        FileNameView fileNameView = this.f222;
        if (i2 != 0) {
            BrowserActivity.AnonymousClass64.AnonymousClass1.lambda$onPostExecute$3(fileNameView, mi1Var, m30Var);
        } else {
            BrowserActivity.AnonymousClass63.AnonymousClass1.lambda$onPostExecute$3(fileNameView, mi1Var, m30Var);
        }
    }
}
