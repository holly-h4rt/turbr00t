package acr.browser.lightning.activity;

import acr.browser.lightning.app.BrowserApp;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.turbr00t.idm.R;
import i.d43;
import i.ox0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class ThemableBrowserActivity extends MyAppCompatActivity {
    private boolean mShouldRunOnResumeActions = false;
    private boolean mShowTabsInDrawer;

    @Override // acr.browser.lightning.activity.MyAppCompatActivity
    public int getActivityTheme(Context context) {
        return isDarkTheme() ? R.style.Theme_DarkTheme : R.style.Theme_LightTheme;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            BrowserApp.getAppComponent().inject(this);
        } catch (Exception unused) {
        }
        ox0 m4567 = d43.m4567(getApplicationContext());
        isTablet();
        m4567.getClass();
        this.mShowTabsInDrawer = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.mShouldRunOnResumeActions = true;
        ox0 m4567 = d43.m4567(getApplicationContext());
        isTablet();
        m4567.getClass();
        if (!this.mShowTabsInDrawer) {
            restart();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.mShouldRunOnResumeActions) {
            this.mShouldRunOnResumeActions = false;
            onWindowVisibleToUserAfterResume();
        }
    }

    public void onWindowVisibleToUserAfterResume() {
    }

    public void restart() {
        finish();
        startActivity(new Intent(this, getClass()));
    }
}
