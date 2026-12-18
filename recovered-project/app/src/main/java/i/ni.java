package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.content.Intent;
import android.view.View;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ni implements yk2, zk2, li1, ki1, y2, di1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10263;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f10264;

    public /* synthetic */ ni(BrowserActivity browserActivity, int i2) {
        this.f10263 = i2;
        this.f10264 = browserActivity;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        boolean lambda$openHideElementFiltersManager$113;
        lambda$openHideElementFiltersManager$113 = this.f10264.lambda$openHideElementFiltersManager$113(i2, i3, intent);
        return lambda$openHideElementFiltersManager$113;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f10263;
        BrowserActivity browserActivity = this.f10264;
        switch (i2) {
            case 2:
                browserActivity.lambda$onCreate$6(mi1Var, m30Var);
                return;
            case 3:
                browserActivity.lambda$onCreate$8(mi1Var, m30Var);
                return;
            case 4:
                browserActivity.lambda$onCreate$9(mi1Var, m30Var);
                return;
            case 5:
                browserActivity.lambda$onCreate$10(mi1Var, m30Var);
                return;
            case 6:
                browserActivity.lambda$onCreate$11(mi1Var, m30Var);
                return;
            case 7:
                browserActivity.lambda$openAgentPicker$89(mi1Var, m30Var);
                return;
            case 8:
                browserActivity.lambda$showDownloadDialogList$43(mi1Var, m30Var);
                return;
            case 9:
            case 11:
            case 12:
            case 13:
            case 16:
            case 19:
            default:
                browserActivity.lambda$onCreate$14(mi1Var, m30Var);
                return;
            case 10:
                browserActivity.lambda$openGrabber$137(mi1Var, m30Var);
                return;
            case 14:
                browserActivity.lambda$openLoginExternalBrowser$146(mi1Var, m30Var);
                return;
            case 15:
                browserActivity.lambda$openLoginExternalBrowser$147(mi1Var, m30Var);
                return;
            case 17:
                browserActivity.lambda$openQRCodeScanner$148("com.gstmaid.barcode.qrcode.scanner", mi1Var, m30Var);
                return;
            case 18:
                browserActivity.lambda$openQRCodeScanner$149("com.gstmaid.barcode.qrcode.scanner", mi1Var, m30Var);
                return;
            case 20:
                browserActivity.lambda$openSearchEngineDialog$83(mi1Var, m30Var);
                return;
            case 21:
                browserActivity.lambda$onCreate$13(mi1Var, m30Var);
                return;
        }
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        int i2 = this.f10263;
        BrowserActivity browserActivity = this.f10264;
        if (i2 == 13) {
            browserActivity.lambda$openLoginExternalBrowser$144(mi1Var, view);
        } else if (i2 != 16) {
            browserActivity.lambda$showDownloadDialogList$41(mi1Var, view);
        } else {
            browserActivity.lambda$showDownloadDialogList$46(mi1Var, view);
        }
    }

    @Override // i.zk2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void mo7545() {
        this.f10264.lambda$onCreate$5();
    }

    @Override // i.yk2
    /* renamed from: ۦۖ۫ */
    public boolean mo3794(SwipeRefreshLayout swipeRefreshLayout, View view) {
        boolean lambda$onCreate$4;
        lambda$onCreate$4 = this.f10264.lambda$onCreate$4(swipeRefreshLayout, view);
        return lambda$onCreate$4;
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$openPopupHandling$86;
        boolean lambda$openAgentDialog$87;
        int i3 = this.f10263;
        BrowserActivity browserActivity = this.f10264;
        if (i3 != 9) {
            lambda$openAgentDialog$87 = browserActivity.lambda$openAgentDialog$87(mi1Var, view, i2, charSequence);
            return lambda$openAgentDialog$87;
        }
        lambda$openPopupHandling$86 = browserActivity.lambda$openPopupHandling$86(mi1Var, view, i2, charSequence);
        return lambda$openPopupHandling$86;
    }
}
