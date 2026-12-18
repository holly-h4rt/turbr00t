package acr.browser.lightning.controller;

import acr.browser.lightning.activity.TabsManager;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.utils.Animate;
import acr.browser.lightning.utils.IEnableSwipeRefreshCallback;
import acr.browser.lightning.view.LightningView;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.fragment.app.FragmentManager;
import i.c01;
import java.util.Collection;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public interface UIController extends IEnableSwipeRefreshCallback {
    void bookmarkButtonClicked();

    void bookmarkItemClicked(BookMarkItem bookMarkItem);

    void changeToolbarBackground(Bitmap bitmap, Drawable drawable);

    void closeBookmarksDrawer();

    void closeEmptyTab();

    c01 getLoadingOverlaySubject();

    FragmentManager getSupportFragmentManager();

    LightningView getTabById(int i2);

    TabsManager getTabModel();

    int getUiColor();

    boolean getUseDarkTheme();

    void hideActionBar();

    void hideSnackView();

    boolean isCurrentTab(int i2);

    boolean isDarkTheme();

    boolean isDesktopMode(LightningView lightningView, String str, boolean z);

    boolean isUserscriptInjectedMenuSupported();

    void loadUrls(List<String> list);

    void newTabButtonClicked();

    void newTabButtonLongClicked();

    void onBackButtonLongPressed(View view);

    void onBackButtonPressed();

    void onCloseWindow(int i2);

    void onCloseWindow(LightningView lightningView);

    void onCreateWindow(LightningView lightningView, String str, Message message, boolean z, boolean z2);

    void onExitButtonPressed(boolean z);

    void onForwardButtonLongPressed(View view);

    void onForwardButtonPressed();

    void onHideCustomView();

    void onHomeButtonPressed();

    void onMediaProgressFromJs(int i2, double d, double d2, boolean z, boolean z2, String str, String str2, String str3, Boolean bool, double d3, int i3, int i4, boolean z3, int i5, boolean z4, double d4, double d5, double d6, double d7);

    void onPageFinished(LightningView lightningView, String str);

    void onPageStarted(LightningView lightningView, boolean z);

    void onRendererWebViewGone(WebView webView);

    void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback);

    void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback, int i2);

    void onTranslationOffer(LightningView lightningView, String str);

    void onTranslationPageChanged(LightningView lightningView);

    void onTranslationRequested(LightningView lightningView, String str, boolean z);

    void onTranslationSettingsChanged();

    void onTranslationStateChanged(LightningView lightningView, String str, boolean z, String str2);

    void openReadingMode(LightningView lightningView, String str);

    void refreshSelectedTabs(Collection<Integer> collection);

    void requestDesktopMode(LightningView lightningView, String str, boolean z);

    void setDesktopMode(LightningView lightningView, boolean z);

    void setNavigationButtonState(LightningView lightningView);

    void setRefreshing(LightningView lightningView, boolean z);

    void showActionBar(boolean z);

    void showCloseDialog(int i2, boolean z, boolean z2);

    void showFileChooser(ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams);

    void showSnackView(CharSequence charSequence, CharSequence charSequence2, Runnable runnable, boolean z, int i2);

    void showTabIfCurrent(int i2);

    void tabChanged(LightningView lightningView, boolean z);

    void tabClicked(int i2, Animate animate);

    void tabCloseClicked(int i2);

    void tabCloseClicked(LightningView lightningView);

    void updateHistory(String str, String str2);

    void updateProgress(int i2);

    void updateSSlState(LightningView lightningView);

    void updateTabNumber(int i2);

    void updateUrl(String str, boolean z);
}
