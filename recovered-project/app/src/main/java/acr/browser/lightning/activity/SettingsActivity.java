package acr.browser.lightning.activity;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.fragment.AccessibilitySettingsFragment;
import acr.browser.lightning.fragment.AdvancedSettingsFragment;
import acr.browser.lightning.fragment.BookmarkSettingsFragment;
import acr.browser.lightning.fragment.DisplaySettingsFragment;
import acr.browser.lightning.fragment.GeneralSettingsFragment;
import acr.browser.lightning.fragment.MediaSettingsFragment;
import acr.browser.lightning.fragment.PrivacySettingsFragment;
import acr.browser.lightning.fragment.WebsitePermissionsFragment;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import com.turbr00t.idm.R;
import i.d43;
import i.rz0;
import i.t80;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SettingsActivity extends ThemableSettingsActivity {
    private CharSequence activityTile;
    private CharSequence initialTitle;
    private Toolbar toolbar;
    public static final String TAB_GENERAL_FRAGMENT_NAME = GeneralSettingsFragment.class.getName();
    public static final String TAB_BOOKMARK_FRAGMENT_NAME = BookmarkSettingsFragment.class.getName();
    public static final String TAB_DISPLAY_FRAGMENT_NAME = DisplaySettingsFragment.class.getName();
    public static final String TAB_PRIVACY_FRAGMENT_NAME = PrivacySettingsFragment.class.getName();
    public static final String TAB_WEBSITE_PERMISSION_FRAGMENT_NAME = WebsitePermissionsFragment.class.getName();
    public static final String TAB_ACCESSIBILITY_FRAGMENT_NAME = AccessibilitySettingsFragment.class.getName();
    public static final String TAB_MEDIA_FRAGMENT_NAME = MediaSettingsFragment.class.getName();
    public static final String TAB_ADVANCE_FRAGMENT_NAME = AdvancedSettingsFragment.class.getName();

    @Override // android.preference.PreferenceActivity
    public boolean isValidFragment(String str) {
        return GeneralSettingsFragment.class.getName().equals(str) || BookmarkSettingsFragment.class.getName().equals(str) || DisplaySettingsFragment.class.getName().equals(str) || PrivacySettingsFragment.class.getName().equals(str) || WebsitePermissionsFragment.class.getName().equals(str) || AccessibilitySettingsFragment.class.getName().equals(str) || MediaSettingsFragment.class.getName().equals(str) || AdvancedSettingsFragment.class.getName().equals(str);
    }

    @Override // android.preference.PreferenceActivity
    public void onBuildHeaders(List<PreferenceActivity.Header> list) {
        loadHeadersFromResource(R.xml.preferences_headers, list);
        Iterator<PreferenceActivity.Header> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().titleRes == R.string.debug_title && BrowserApp.isRelease()) {
                it.remove();
            }
        }
    }

    @Override // acr.browser.lightning.activity.ThemableSettingsActivity, acr.browser.lightning.activity.AppCompatPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
        LinearLayout linearLayout = (LinearLayout) viewGroup.getChildAt(0);
        LinearLayout linearLayout2 = (LinearLayout) View.inflate(this, R.layout.toolbar_settings, null);
        viewGroup.removeAllViews();
        linearLayout2.addView(linearLayout);
        viewGroup.addView(linearLayout2);
        this.toolbar = (Toolbar) linearLayout2.findViewById(R.id.toolbar);
        String string = getString(R.string.settings);
        this.activityTile = string;
        this.toolbar.setTitle(string);
        setSupportActionBar(this.toolbar);
        getSupportActionBar().mo3418(true);
        rz0.f13231.set(true);
        rz0.f13225.set(true);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_search, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (findItem != null) {
            try {
                if (m7873 != null) {
                    rz0.m9062(findItem, m7873.intValue());
                } else if (!isDarkTheme()) {
                    findItem.setIcon(R.drawable.ic_action_search_light);
                }
                findItem.setVisible(this.activityTile.equals(this.initialTitle));
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    @Override // acr.browser.lightning.activity.AppCompatPreferenceActivity, android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        d43.m4561(getApplicationContext(), true);
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            super.onBackPressed();
            return true;
        }
        if (menuItem.getItemId() != R.id.action_search) {
            return super.onOptionsItemSelected(menuItem);
        }
        idm.internet.download.manager.a.m10891(this);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        t80.m9254().m9270(strArr, iArr);
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // acr.browser.lightning.activity.AppCompatPreferenceActivity, android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i2) {
        super.onTitleChanged(charSequence, i2);
        try {
            if (charSequence == getActivity2().getApplicationContext().getString(R.string.settings)) {
                charSequence = getActivity2().getString(R.string.settings);
            }
            if (this.initialTitle == null) {
                this.initialTitle = charSequence;
            }
            Toolbar toolbar = this.toolbar;
            if (toolbar != null) {
                try {
                    MenuItem findItem = toolbar.getMenu().findItem(R.id.action_search);
                    if (findItem != null) {
                        findItem.setVisible(TextUtils.isEmpty(charSequence) || this.activityTile.equals(charSequence));
                    }
                } catch (Throwable unused) {
                }
                this.toolbar.setTitle(d43.m4429(charSequence, this.initialTitle));
            }
        } catch (Throwable unused2) {
        }
    }
}
