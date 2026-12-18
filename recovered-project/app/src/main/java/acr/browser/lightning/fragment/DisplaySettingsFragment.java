package acr.browser.lightning.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.preference.Preference;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.ce;
import i.d43;
import i.qi;
import i.rz0;
import idm.internet.download.manager.EListPreference;
import idm.internet.download.manager.ESwitchPreference;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DisplaySettingsFragment extends LightningPreferenceFragment implements Preference.OnPreferenceClickListener, Preference.OnPreferenceChangeListener {
    private static final String SETTINGS_FULLSCREEN = "fullscreen";
    private static final String SETTINGS_HIDESTATUSBAR = "fullScreenOption";
    private static final String SETTINGS_OVERVIEWMODE = "overViewMode";
    private static final String SETTINGS_REFLOW = "text_reflow";
    private static final String SETTINGS_SHOW_CURRENT_TAB_NUMBER = "sctnb";
    private static final String SETTINGS_SWAPTABS = "cb_swapdrawers";
    private static final String SETTINGS_TEXTSIZE = "text_size";
    private static final String SETTINGS_VIEWPORT = "wideViewPort";
    private static final String SETTINGS_WEBVIEW_DARK_MODE = "webview_dark_mode";
    private static final String SETTINGS_WEBVIEW_FORCE_ZOOM = "webview_force_zoom";
    private ESwitchPreference cbfullscreen;
    private ESwitchPreference cboverview;
    private ESwitchPreference cbreflow;
    private ESwitchPreference cbstatus;
    private ESwitchPreference cbviewport;
    private EListPreference lpWebviewDarkMode;
    private Preference textSize;

    private void initPrefs() {
        this.textSize = findPreference(SETTINGS_TEXTSIZE);
        this.lpWebviewDarkMode = (EListPreference) findPreference(SETTINGS_WEBVIEW_DARK_MODE);
        this.cbstatus = (ESwitchPreference) findPreference(SETTINGS_HIDESTATUSBAR);
        this.cbfullscreen = (ESwitchPreference) findPreference(SETTINGS_FULLSCREEN);
        this.cbviewport = (ESwitchPreference) findPreference(SETTINGS_VIEWPORT);
        this.cboverview = (ESwitchPreference) findPreference(SETTINGS_OVERVIEWMODE);
        this.cbreflow = (ESwitchPreference) findPreference(SETTINGS_REFLOW);
        ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference(SETTINGS_SWAPTABS);
        ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference(SETTINGS_WEBVIEW_FORCE_ZOOM);
        ESwitchPreference eSwitchPreference3 = (ESwitchPreference) findPreference(SETTINGS_SHOW_CURRENT_TAB_NUMBER);
        ESwitchPreference eSwitchPreference4 = (ESwitchPreference) findPreference("splt");
        findPreference("ddmpd").setOnPreferenceChangeListener(this);
        if (rz0.m9014("FORCE_DARK")) {
            setWebviewDarkModeSummary(d43.m4567(getActivity()).f11208);
            this.lpWebviewDarkMode.setOnPreferenceChangeListener(this);
        } else {
            this.lpWebviewDarkMode.setEnabled(false);
            this.lpWebviewDarkMode.setSummary(R.string.dark_mode_not_supported_update_webview_provider);
        }
        setTextSizeSummary(d43.m4567(getActivity()).m7912());
        this.cbstatus.setTitle(TextUtils.concat(getString(R.string.fullScreenOption), " (", d43.m4327(getString(R.string.x_not_supported_bottom_address_bar, "").trim()), ")"));
        this.textSize.setOnPreferenceClickListener(this);
        ESwitchPreference eSwitchPreference5 = this.cbstatus;
        eSwitchPreference5.f17777 = this;
        this.cbfullscreen.f17777 = this;
        this.cbviewport.f17777 = this;
        this.cboverview.f17777 = this;
        this.cbreflow.f17777 = this;
        eSwitchPreference.f17777 = this;
        eSwitchPreference2.f17777 = this;
        eSwitchPreference3.f17777 = this;
        eSwitchPreference4.f17777 = this;
        eSwitchPreference5.m10718(d43.m4567(getActivity()).f11207);
        this.cbfullscreen.m10718(d43.m4567(getActivity()).f11209);
        this.cbviewport.m10718(d43.m4567(getActivity()).f11226);
        this.cboverview.m10718(d43.m4567(getActivity()).f11201);
        this.cbreflow.m10718(d43.m4567(getActivity()).f11228);
        eSwitchPreference.m10718(d43.m4567(getActivity()).f11267);
        eSwitchPreference4.m10718(d43.m4567(getActivity()).f11362);
    }

    public /* synthetic */ void lambda$onPreferenceClick$0(Integer num) {
        if (num != null) {
            setTextSizeSummary(num.intValue());
        }
    }

    private void setTextSizeSummary(int i2) {
        String string;
        Preference preference = this.textSize;
        if (i2 > 0) {
            string = Math.min(i2, 999) + "%";
        } else {
            string = getString(R.string.agent_default);
        }
        preference.setSummary(string);
    }

    private void setWebviewDarkModeSummary(int i2) {
        this.lpWebviewDarkMode.setSummary(getString(i2 != 1 ? i2 != 2 ? R.string.based_on_theme : R.string.always_off : R.string.always_on));
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment
    public String getTAG() {
        return DisplaySettingsFragment.class.getName();
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.preference_display);
        initPrefs();
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        if (obj != null) {
            boolean equals = obj instanceof Boolean ? Boolean.TRUE.equals(obj) : false;
            String key = preference.getKey();
            key.getClass();
            char c = 65535;
            switch (key.hashCode()) {
                case -1846181715:
                    if (key.equals(SETTINGS_WEBVIEW_FORCE_ZOOM)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1442669860:
                    if (key.equals(SETTINGS_OVERVIEWMODE)) {
                        c = 1;
                        break;
                    }
                    break;
                case -730941133:
                    if (key.equals(SETTINGS_REFLOW)) {
                        c = 2;
                        break;
                    }
                    break;
                case -600769351:
                    if (key.equals(SETTINGS_VIEWPORT)) {
                        c = 3;
                        break;
                    }
                    break;
                case 3537061:
                    if (key.equals("splt")) {
                        c = 4;
                        break;
                    }
                    break;
                case 87133391:
                    if (key.equals(SETTINGS_SWAPTABS)) {
                        c = 5;
                        break;
                    }
                    break;
                case 95439521:
                    if (key.equals("ddmpd")) {
                        c = 6;
                        break;
                    }
                    break;
                case 109269208:
                    if (key.equals(SETTINGS_SHOW_CURRENT_TAB_NUMBER)) {
                        c = 7;
                        break;
                    }
                    break;
                case 110066619:
                    if (key.equals(SETTINGS_FULLSCREEN)) {
                        c = '\b';
                        break;
                    }
                    break;
                case 1270386694:
                    if (key.equals(SETTINGS_WEBVIEW_DARK_MODE)) {
                        c = '\t';
                        break;
                    }
                    break;
                case 2028948528:
                    if (key.equals(SETTINGS_HIDESTATUSBAR)) {
                        c = '\n';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    d43.m4567(getActivity()).f11187 = equals;
                    break;
                case 1:
                    d43.m4567(getActivity()).f11201 = equals;
                    break;
                case 2:
                    d43.m4567(getActivity()).f11228 = equals;
                    break;
                case 3:
                    d43.m4567(getActivity()).f11226 = equals;
                    break;
                case 4:
                    d43.m4567(getActivity()).f11362 = equals;
                    break;
                case 5:
                    d43.m4567(getActivity()).f11267 = equals;
                    break;
                case 6:
                    d43.m4567(getActivity()).f11383 = equals;
                    break;
                case 7:
                    d43.m4567(getActivity()).f11366 = equals;
                    break;
                case '\b':
                    d43.m4567(getActivity()).f11209 = equals;
                    break;
                case '\t':
                    int m4499 = d43.m4499(0, obj);
                    d43.m4567(getActivity()).f11208 = m4499;
                    setWebviewDarkModeSummary(m4499);
                    break;
                case '\n':
                    d43.m4567(getActivity()).f11207 = equals;
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        String key = preference.getKey();
        key.getClass();
        if (!key.equals(SETTINGS_TEXTSIZE)) {
            return false;
        }
        Activity activity = getActivity();
        ce ceVar = new ce(this, 3);
        Set set = idm.internet.download.manager.a.f18045;
        idm.internet.download.manager.a.m10881(activity, d43.m4567(activity).m7912(), new qi(4, activity, ceVar));
        return true;
    }
}
