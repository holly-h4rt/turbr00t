package acr.browser.lightning.browser;

import acr.browser.lightning.utils.Animate;
import acr.browser.lightning.view.LightningView;
import android.content.Intent;
import android.view.View;
import i.li1;
import i.n9;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public interface BrowserView {
    void closeBrowser(boolean z, boolean z2);

    void closeOtherBrowser();

    String getString(int i2);

    String getString(int i2, Object... objArr);

    void hideSnackView();

    boolean isActivityInFocus();

    boolean isDrawerClosedOrClosing();

    void notifyTabViewAdded(int i2);

    void notifyTabViewChanged(int i2, int i3, boolean z);

    void notifyTabViewInitialized();

    void notifyTabViewRemoved(int i2, LightningView lightningView);

    void onCurrentTabChanged(LightningView lightningView, LightningView lightningView2);

    void removeTabView();

    void runOnFocusReceived(n9 n9Var, Intent intent);

    void setNavigationButtonState(LightningView lightningView);

    void setTabView(View view, boolean z, boolean z2, Animate animate);

    void showBlockedLocalFileDialog(li1 li1Var);

    void showSnackView(CharSequence charSequence, CharSequence charSequence2, Runnable runnable, boolean z, int i2);

    void updateDownloadCount(String str, int i2, boolean z);

    void updateProgress(int i2);

    void updateTabNumber(int i2);

    void updateUrl(String str, boolean z);
}
