package i;

import acr.browser.lightning.activity.BrowserActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class mi implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9635;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f9636;

    public /* synthetic */ mi(BrowserActivity browserActivity, int i2) {
        this.f9635 = i2;
        this.f9636 = browserActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f9635;
        BrowserActivity browserActivity = this.f9636;
        switch (i2) {
            case 0:
                browserActivity.lambda$onCreate$15();
                return;
            case 1:
                browserActivity.lambda$onCreate$17();
                return;
            case 2:
                browserActivity.lambda$bookmarkItemClicked$163();
                return;
            case 3:
                browserActivity.lambda$new$1();
                return;
            case 4:
                browserActivity.closeAllTabs();
                return;
            case 5:
                browserActivity.reloadAllTabs();
                return;
            case 6:
                browserActivity.lambda$showCloseDialog$153();
                return;
            case 7:
                browserActivity.lambda$showCloseDialog$154();
                return;
            case 8:
                browserActivity.lambda$showCloseDialog$155();
                return;
            case 9:
                browserActivity.lambda$setTabView$158();
                return;
            case 10:
                browserActivity.lambda$removeTabView$157();
                return;
            case 11:
                browserActivity.lambda$requestUiRestoreAfterPip$182();
                return;
            case 12:
                browserActivity.setupToolbarShortcuts();
                return;
            case 13:
                browserActivity.lambda$handleShortcutActionClick$72();
                return;
            case 14:
                browserActivity.lambda$handleShortcutActionClick$73();
                return;
            case 15:
                browserActivity.lambda$onItemClick$90();
                return;
            case 16:
                browserActivity.setNavigationDrawerWidth();
                return;
            case 17:
                browserActivity.lambda$onItemClick$91();
                return;
            case 18:
                browserActivity.lambda$deleteHideElementFilters$110();
                return;
            case 19:
                browserActivity.lambda$onShowCustomView$181();
                return;
            default:
                browserActivity.lambda$saveHideElementFilter$99();
                return;
        }
    }
}
