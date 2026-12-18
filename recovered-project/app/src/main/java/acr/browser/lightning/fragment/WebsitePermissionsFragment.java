package acr.browser.lightning.fragment;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.utils.IPreferenceBinder;
import android.os.Bundle;
import android.preference.Preference;
import android.text.TextUtils;
import android.view.View;
import com.turbr00t.idm.R;
import i.d43;
import i.ei1;
import i.le1;
import i.mi1;
import idm.internet.download.manager.EListPreference;
import idm.internet.download.manager.ESwitchPreference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class WebsitePermissionsFragment extends LightningPreferenceFragment implements Preference.OnPreferenceClickListener, Preference.OnPreferenceChangeListener {
    public static final int CAMERA_INCOGNITO_PREFERENCE_INDEX = 3;
    public static final int CAMERA_NORMAL_PREFERENCE_INDEX = 0;
    public static final int LOCATION_INCOGNITO_PREFERENCE_INDEX = 5;
    public static final int LOCATION_NORMAL_PREFERENCE_INDEX = 2;
    public static final int MICROPHONE_INCOGNITO_PREFERENCE_INDEX = 4;
    public static final int MICROPHONE_NORMAL_PREFERENCE_INDEX = 1;
    private Preference openExternalApp;

    private void initPrefs() {
        EListPreference eListPreference = (EListPreference) findPreference("wbcmara");
        EListPreference eListPreference2 = (EListPreference) findPreference("wbmpara");
        EListPreference eListPreference3 = (EListPreference) findPreference("wbloara");
        EListPreference eListPreference4 = (EListPreference) findPreference("wbcmaraig");
        EListPreference eListPreference5 = (EListPreference) findPreference("wbmparaig");
        EListPreference eListPreference6 = (EListPreference) findPreference("wbloaraig");
        ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference("allow_new_window");
        this.openExternalApp = findPreference("a_o_e_app");
        ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference("pv_o_a");
        eListPreference.setOnPreferenceChangeListener(this);
        eListPreference2.setOnPreferenceChangeListener(this);
        eListPreference3.setOnPreferenceChangeListener(this);
        eListPreference4.setOnPreferenceChangeListener(this);
        eListPreference5.setOnPreferenceChangeListener(this);
        eListPreference6.setOnPreferenceChangeListener(this);
        eSwitchPreference.f17777 = this;
        this.openExternalApp.setOnPreferenceClickListener(this);
        eSwitchPreference2.f17777 = this;
        eListPreference.setTitle(TextUtils.concat(getString(R.string.allow_websites_request_x_permission, getString(R.string.permission_camera)), " (", getString(R.string.normal_browser), ")"));
        eListPreference2.setTitle(TextUtils.concat(getString(R.string.allow_websites_request_x_permission, getString(R.string.permission_microphone)), " (", getString(R.string.normal_browser), ")"));
        eListPreference3.setTitle(TextUtils.concat(getString(R.string.allow_websites_request_x_permission, getString(R.string.permission_location)), " (", getString(R.string.normal_browser), ")"));
        eListPreference4.setTitle(TextUtils.concat(getString(R.string.allow_websites_request_x_permission, getString(R.string.permission_camera)), " (", getString(R.string.incognito_browser), ")"));
        eListPreference5.setTitle(TextUtils.concat(getString(R.string.allow_websites_request_x_permission, getString(R.string.permission_microphone)), " (", getString(R.string.incognito_browser), ")"));
        eListPreference6.setTitle(TextUtils.concat(getString(R.string.allow_websites_request_x_permission, getString(R.string.permission_location)), " (", getString(R.string.incognito_browser), ")"));
        IPreferenceBinder.bindPreferenceSummaryToValue(eListPreference);
        IPreferenceBinder.bindPreferenceSummaryToValue(eListPreference2);
        IPreferenceBinder.bindPreferenceSummaryToValue(eListPreference3);
        IPreferenceBinder.bindPreferenceSummaryToValue(eListPreference4);
        IPreferenceBinder.bindPreferenceSummaryToValue(eListPreference5);
        IPreferenceBinder.bindPreferenceSummaryToValue(eListPreference6);
        setOpenExternalAppSummary(d43.m4567(getActivity()).f11289);
    }

    public boolean lambda$openExternalAppPicker$0(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        int i3 = i2 != 1 ? i2 != 2 ? -1 : 0 : 1;
        d43.m4567(getActivity()).f11289 = i3;
        d43.m4566(d43.f4112).m7594(i3, "a_o_e_app");
        setOpenExternalAppSummary(i3);
        return false;
    }

    private void openExternalAppPicker() {
        int i2;
        ei1 ei1Var = new ei1(getActivity());
        ei1Var.title(getString(R.string.allow_website_open_external_app));
        int i3 = d43.m4567(getActivity()).f11289;
        if (i3 != 0) {
            i2 = 1;
            if (i3 != 1) {
                i2 = 0;
            }
        } else {
            i2 = 2;
        }
        ei1Var.items(R.array.open_external_app_array).itemsCallbackSingleChoice(i2, new le1(this, 24));
        ei1Var.positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    private void setOpenExternalAppSummary(int i2) {
        this.openExternalApp.setSummary(getString(i2 != 0 ? i2 != 1 ? R.string.always_ask : R.string.action_allow : R.string.action_block));
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment
    public String getTAG() {
        return WebsitePermissionsFragment.class.getName();
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        addPreferencesFromResource(R.xml.preference_website_permissions);
        initPrefs();
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        if (obj == null) {
            return true;
        }
        String key = preference.getKey();
        key.getClass();
        char c = 65535;
        switch (key.hashCode()) {
            case -1004935520:
                if (key.equals("wbloaraig")) {
                    c = 0;
                    break;
                }
                break;
            case -976587048:
                if (key.equals("pv_o_a")) {
                    c = 1;
                    break;
                }
                break;
            case -459792359:
                if (key.equals("wbcmaraig")) {
                    c = 2;
                    break;
                }
                break;
            case -88802688:
                if (key.equals("wbmparaig")) {
                    c = 3;
                    break;
                }
                break;
            case 475993637:
                if (key.equals("allow_new_window")) {
                    c = 4;
                    break;
                }
                break;
            case 1139185083:
                if (key.equals("wbcmara")) {
                    c = 5;
                    break;
                }
                break;
            case 1147556354:
                if (key.equals("wbloara")) {
                    c = 6;
                    break;
                }
                break;
            case 1148509666:
                if (key.equals("wbmpara")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                d43.m4567(getActivity()).f10962 = d43.m4499(0, obj);
                return true;
            case 1:
                d43.m4567(getActivity()).f11284 = ((Boolean) obj).booleanValue();
                return true;
            case 2:
                d43.m4567(getActivity()).f11311 = d43.m4499(0, obj);
                return true;
            case 3:
                d43.m4567(getActivity()).f11309 = d43.m4499(0, obj);
                return true;
            case 4:
                d43.m4567(getActivity()).f11136 = ((Boolean) obj).booleanValue();
                return true;
            case 5:
                d43.m4567(getActivity()).f10954 = d43.m4499(0, obj);
                return true;
            case 6:
                d43.m4567(getActivity()).f10998 = d43.m4499(0, obj);
                return true;
            case 7:
                d43.m4567(getActivity()).f10956 = d43.m4499(0, obj);
                return true;
            default:
                return false;
        }
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        String key = preference.getKey();
        key.getClass();
        if (!key.equals("a_o_e_app")) {
            return false;
        }
        openExternalAppPicker();
        return true;
    }
}
