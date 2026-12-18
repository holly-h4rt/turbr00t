package acr.browser.lightning.activity;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.utils.ProxyChangeEvent;
import acr.browser.lightning.utils.SafeBrowsingChangeEvent;
import acr.browser.lightning.utils.SearchEngineChangeEvent;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.CookieManager;
import androidx.core.content.ContextCompat;
import com.turbr00t.idm.R;
import i.d43;
import i.hr1;
import i.ir1;
import i.rz0;
import i.tj2;
import i.uj2;
import i.z80;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MainActivity extends BrowserActivity {
    public static boolean areTabsSaved;
    public static boolean deleteSavedTabs;
    public static boolean isCreated;
    public static boolean isExitClicked;
    public static boolean isRememberTabExitClicked;

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateCookiePreference$0(uj2 uj2Var) {
        try {
            CookieManager.getInstance().setAcceptCookie(d43.m4567(getApplicationContext()).f11213);
            ((hr1) uj2Var).m5923();
        } catch (Throwable unused) {
        }
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetAccentColor(int i2) {
        return i2;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetBackgroundColor(int i2) {
        return i2;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetDialogBackgroundColor(int i2) {
        return i2;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetDisabledTextColor(int i2) {
        return i2;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetDividerColor(int i2) {
        return i2;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetIconColor(int i2) {
        return i2;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetPopupBackgroundColor(int i2) {
        return i2;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetPopupIconColor(int i2) {
        return i2;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetPopupTextColor(int i2) {
        return i2;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetTextColor(int i2) {
        return i2;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.ww0
    public int getBottomSheetToolbarColor(int i2) {
        if (getUseDarkTheme() && !d43.m4567(getApplicationContext()).m7923()) {
            return ContextCompat.getColor(this, R.color.snackview_bg_color);
        }
        if (isToolbarBackgroundWhite()) {
            return -1;
        }
        return super.getBottomSheetToolbarColor(i2);
    }

    @Override // acr.browser.lightning.activity.BrowserActivity
    public boolean isIncognito() {
        return false;
    }

    @Override // acr.browser.lightning.view.SearchActionView.Callback
    public boolean isToolbarBackgroundWhite() {
        return d43.m4567(getApplicationContext()).m7872(null) == null && !d43.m4567(getApplicationContext()).m7921();
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, acr.browser.lightning.activity.ThemableBrowserActivity, acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        rz0.m9050();
        BrowserApp.initApp(getApplication(), getApplicationContext());
        super.onCreate(bundle);
        isCreated = true;
        isExitClicked = false;
        isRememberTabExitClicked = false;
        deleteSavedTabs = false;
        areTabsSaved = false;
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        isCreated = false;
        areTabsSaved = false;
        if (isExitClicked) {
            clearSavedState();
            isExitClicked = false;
        }
        if (deleteSavedTabs) {
            clearSavedState();
            deleteSavedTabs = false;
        }
        super.onDestroy();
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, i.tt, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (!this.closeApp.get() && intent != null) {
            AtomicBoolean atomicBoolean = this.closeApp;
            atomicBoolean.set(intent.getBooleanExtra("close_app", atomicBoolean.get()));
        }
        super.onNewIntent(intent);
        if (BrowserActivity.isActivityFinishTrigger(intent)) {
            isCreated = false;
            closeBrowser(false, true);
            return;
        }
        if (BrowserActivity.isPanicTrigger(intent)) {
            isCreated = false;
            panicClean();
        } else {
            if (handleActivityLauncher(intent)) {
                return;
            }
            isCreated = true;
            isExitClicked = false;
            isRememberTabExitClicked = false;
            deleteSavedTabs = false;
            areTabsSaved = false;
            handleNewIntent(intent);
        }
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isExitClicked || isRememberTabExitClicked || deleteSavedTabs || areTabsSaved) {
            return;
        }
        saveOpenTabs();
    }

    @Override // acr.browser.lightning.activity.BrowserActivity
    @tj2
    public void onProxyRefreshed(ProxyChangeEvent proxyChangeEvent) {
        super.onProxyRefreshed(proxyChangeEvent);
    }

    @Override // acr.browser.lightning.activity.BrowserActivity
    @tj2
    public void onSafeBrowsingChanged(SafeBrowsingChangeEvent safeBrowsingChangeEvent) {
        super.onSafeBrowsingChanged(safeBrowsingChangeEvent);
    }

    @Override // acr.browser.lightning.activity.BrowserActivity
    @tj2
    public void onSearchEngineChanged(SearchEngineChangeEvent searchEngineChangeEvent) {
        super.onSearchEngineChanged(searchEngineChangeEvent);
    }

    @Override // acr.browser.lightning.activity.BrowserActivity
    public ir1 updateCookiePreference() {
        return new ir1(new z80(this, 25));
    }

    @Override // acr.browser.lightning.activity.BrowserActivity, acr.browser.lightning.controller.UIController
    public void updateHistory(String str, String str2) {
        addItemToHistory(str, str2);
    }
}
