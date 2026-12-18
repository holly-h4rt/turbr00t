package i;

import acr.browser.lightning.activity.BrowserActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class pi implements n9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f11702;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f11703;

    public /* synthetic */ pi(BrowserActivity browserActivity, int i2) {
        this.f11703 = i2;
        this.f11702 = browserActivity;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f11703;
        BrowserActivity browserActivity = this.f11702;
        switch (i2) {
            case 0:
                browserActivity.lambda$onCreate$16((String) obj);
                return;
            case 1:
                browserActivity.lambda$connectVpn$140((String) obj);
                return;
            case 2:
                browserActivity.lambda$onExitButtonPressed$60((Boolean) obj);
                return;
            case 3:
                browserActivity.lambda$handleShortcutActionLongClick$70((Boolean) obj);
                return;
            case 4:
                browserActivity.lambda$handleShortcutActionLongClick$68((String) obj);
                return;
            case 5:
                browserActivity.lambda$handleShortcutActionLongClick$69((String) obj);
                return;
            case 6:
                browserActivity.lambda$disconnectVpn$142((String) obj);
                return;
            default:
                browserActivity.lambda$openTextSizePicker$85((Integer) obj);
                return;
        }
    }
}
