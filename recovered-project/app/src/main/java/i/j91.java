package i;

import acr.browser.lightning.view.LightningWebClient;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class j91 implements di1, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7643;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningWebClient f7644;

    public /* synthetic */ j91(LightningWebClient lightningWebClient, int i2) {
        this.f7643 = i2;
        this.f7644 = lightningWebClient;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f7643;
        LightningWebClient lightningWebClient = this.f7644;
        if (i2 == 1) {
            lightningWebClient.lambda$onReceivedSslError$13(mi1Var, m30Var);
            return;
        }
        if (i2 == 2) {
            lightningWebClient.lambda$onReceivedSslError$15(mi1Var, m30Var);
        } else if (i2 != 3) {
            lightningWebClient.lambda$onRenderProcessGone$31(mi1Var, m30Var);
        } else {
            lightningWebClient.lambda$onRenderProcessGone$29(mi1Var, m30Var);
        }
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        this.f7644.lambda$onReceivedSslError$10(mi1Var, view);
    }
}
