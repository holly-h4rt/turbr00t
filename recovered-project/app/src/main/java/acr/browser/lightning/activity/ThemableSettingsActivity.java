package acr.browser.lightning.activity;

import acr.browser.lightning.app.BrowserApp;
import android.content.Context;
import android.os.Bundle;
import com.turbr00t.idm.R;
import i.d43;
import i.rz0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ThemableSettingsActivity extends AppCompatPreferenceActivity {
    @Override // acr.browser.lightning.activity.AppCompatPreferenceActivity
    public int getActivityTheme(Context context) {
        return isDarkTheme() ? R.style.Theme_SettingsTheme_Dark : R.style.Theme_SettingsTheme;
    }

    @Override // acr.browser.lightning.activity.AppCompatPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        rz0.m9050();
        BrowserApp.initApp(getApplication(), getApplicationContext());
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        try {
            Integer m7838 = d43.m4567(getApplicationContext()).m7838(null);
            if (m7838 != null) {
                getWindow().getDecorView().setBackgroundColor(m7838.intValue());
                getListView().setBackgroundColor(m7838.intValue());
            }
        } catch (Throwable unused) {
        }
    }
}
