package acr.browser.lightning.fragment;

import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.activity.SettingsActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.utils.VpnHelper;
import acr.browser.lightning.utils.WebUtils;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.preference.Preference;
import android.text.TextUtils;
import android.webkit.WebView;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.turbr00t.idm.R;
import i.ce;
import i.d43;
import i.ei1;
import i.gy1;
import i.hy1;
import i.m30;
import i.mi1;
import i.p7;
import i.qi;
import idm.internet.download.manager.ESwitchPreference;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PrivacySettingsFragment extends LightningPreferenceFragment implements Preference.OnPreferenceClickListener, Preference.OnPreferenceChangeListener {
    private static final String CUSTOM_DNS_SETTINGS = "custom_dns_settings";
    public static final int IGNORE_SSL_PREFERENCE_INDEX = 3;
    private static final String SETTINGS_BLOCK_WEBRTC_LEAK = "block_webrtc_leak";
    private static final String SETTINGS_CACHEEXIT = "clear_cache_exit";
    private static final String SETTINGS_CLEARCACHE = "clear_cache";
    private static final String SETTINGS_CLEARCOOKIES = "clear_cookies";
    private static final String SETTINGS_CLEARHISTORY = "clear_history";
    private static final String SETTINGS_CLEARWEBSTORAGE = "clear_webstorage";
    private static final String SETTINGS_COOKIEEXIT = "clear_cookies_exit";
    private static final String SETTINGS_DONOTTRACK = "do_not_track";
    private static final String SETTINGS_ENABLE_SECURE_INCOGNITO_MODE = "enable_secure_incognito_mode";
    private static final String SETTINGS_HISTORYEXIT = "clear_history_exit";
    private static final String SETTINGS_IDENTIFYINGHEADERS = "remove_identifying_headers";
    private static final String SETTINGS_IGNORE_SSL_ERROR = "issle";
    private static final String SETTINGS_PASSWORD_MANAGER = "password_manager";
    private static final String SETTINGS_SAVEPASSWORD = "password";
    private static final String SETTINGS_SAVE_DATA = "save_data";
    private static final String SETTINGS_THIRDPCOOKIES = "third_party";
    private static final String SETTINGS_WEBSTORAGEEXIT = "clear_webstorage_exit";
    private Preference customDNS;
    private Activity mActivity;

    @Inject
    HistoryDatabase mHistoryDatabase;
    private Handler mMessageHandler;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class MessageHandler extends Handler {
        final Activity mHandlerContext;

        public MessageHandler(Activity activity) {
            this.mHandlerContext = activity;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2;
            int i3 = message.what;
            if (i3 != 1) {
                if (i3 == 2) {
                    i2 = R.string.message_cookies_cleared;
                }
                super.handleMessage(message);
            }
            i2 = R.string.message_clear_history;
            Utils.showSnackbar(this.mHandlerContext, i2);
            super.handleMessage(message);
        }
    }

    private void clearCache() {
        WebView webView = new WebView(this.mActivity);
        WebUtils.clearCache(webView);
        webView.destroy();
        Utils.showSnackbar(this.mActivity, R.string.message_cache_cleared);
    }

    public void clearCookies() {
        WebUtils.clearCookies(getActivity());
        this.mMessageHandler.sendEmptyMessage(2);
    }

    private void clearCookiesDialog() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.title_clear_cookies));
        ei1Var.content(getString(R.string.dialog_cookies)).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new gy1(this, 0)).show();
    }

    public void clearHistory() {
        WebUtils.clearHistory(getActivity(), this.mHistoryDatabase);
        this.mMessageHandler.sendEmptyMessage(1);
    }

    private void clearHistoryDialog() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.title_clear_history));
        ei1Var.content(getString(R.string.dialog_history)).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new gy1(this, 1)).show();
    }

    private void clearWebStorage() {
        WebUtils.clearWebStorage();
        Utils.showSnackbar(getActivity(), R.string.message_web_storage_cleared);
    }

    private void initPrefs() {
        Preference findPreference = findPreference(SETTINGS_PASSWORD_MANAGER);
        Preference findPreference2 = findPreference(SETTINGS_CLEARCACHE);
        Preference findPreference3 = findPreference(SETTINGS_CLEARHISTORY);
        Preference findPreference4 = findPreference(SETTINGS_CLEARCOOKIES);
        Preference findPreference5 = findPreference(SETTINGS_CLEARWEBSTORAGE);
        this.customDNS = findPreference(CUSTOM_DNS_SETTINGS);
        ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference(SETTINGS_THIRDPCOOKIES);
        ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference(SETTINGS_CACHEEXIT);
        ESwitchPreference eSwitchPreference3 = (ESwitchPreference) findPreference(SETTINGS_HISTORYEXIT);
        ESwitchPreference eSwitchPreference4 = (ESwitchPreference) findPreference(SETTINGS_COOKIEEXIT);
        ESwitchPreference eSwitchPreference5 = (ESwitchPreference) findPreference(SETTINGS_WEBSTORAGEEXIT);
        ESwitchPreference eSwitchPreference6 = (ESwitchPreference) findPreference(SETTINGS_DONOTTRACK);
        ESwitchPreference eSwitchPreference7 = (ESwitchPreference) findPreference(SETTINGS_IDENTIFYINGHEADERS);
        ESwitchPreference eSwitchPreference8 = (ESwitchPreference) findPreference(SETTINGS_BLOCK_WEBRTC_LEAK);
        ESwitchPreference eSwitchPreference9 = (ESwitchPreference) findPreference(SETTINGS_SAVE_DATA);
        ESwitchPreference eSwitchPreference10 = (ESwitchPreference) findPreference(SETTINGS_IGNORE_SSL_ERROR);
        findPreference.setEnabled(true);
        findPreference.setOnPreferenceClickListener(this);
        this.customDNS.setOnPreferenceClickListener(this);
        findPreference(SETTINGS_ENABLE_SECURE_INCOGNITO_MODE).setOnPreferenceChangeListener(this);
        findPreference2.setOnPreferenceClickListener(this);
        findPreference3.setOnPreferenceClickListener(this);
        findPreference4.setOnPreferenceClickListener(this);
        findPreference5.setOnPreferenceClickListener(this);
        eSwitchPreference.f17777 = this;
        eSwitchPreference2.f17777 = this;
        eSwitchPreference3.f17777 = this;
        eSwitchPreference4.f17777 = this;
        eSwitchPreference5.f17777 = this;
        eSwitchPreference6.f17777 = this;
        eSwitchPreference7.f17777 = this;
        eSwitchPreference8.f17777 = this;
        eSwitchPreference9.f17777 = this;
        eSwitchPreference10.f17777 = this;
        eSwitchPreference2.m10718(d43.m4567(getActivity()).f11212);
        eSwitchPreference3.m10718(d43.m4567(getActivity()).f11230);
        eSwitchPreference4.m10718(d43.m4567(getActivity()).f11222);
        eSwitchPreference.m10718(d43.m4567(getActivity()).f11223);
        eSwitchPreference5.m10718(d43.m4567(getActivity()).f11241);
        boolean z = false;
        eSwitchPreference6.m10718(d43.m4567(getActivity()).f11263 && Utils.doesSupportHeaders());
        eSwitchPreference7.m10718(d43.m4567(getActivity()).f11265 && Utils.doesSupportHeaders());
        eSwitchPreference8.m10718(d43.m4567(getActivity()).f11260);
        if (d43.m4567(getActivity()).f11262 && Utils.doesSupportHeaders()) {
            z = true;
        }
        eSwitchPreference9.m10718(z);
        eSwitchPreference10.m10718(d43.m4567(getActivity()).f11266);
        eSwitchPreference6.setEnabled(Utils.doesSupportHeaders());
        eSwitchPreference9.setEnabled(Utils.doesSupportHeaders());
        eSwitchPreference7.setEnabled(Utils.doesSupportHeaders());
        eSwitchPreference7.setSummary("X-Requested-With, X-Wap-Profile");
        setCustomDNSSummary();
        eSwitchPreference.setEnabled(true);
        this.mMessageHandler = new MessageHandler(this.mActivity);
    }

    public /* synthetic */ void lambda$clearCookiesDialog$3(mi1 mi1Var, m30 m30Var) {
        p7.m8078().m8122(new hy1(this, 0));
    }

    public /* synthetic */ void lambda$clearHistoryDialog$2(mi1 mi1Var, m30 m30Var) {
        p7.m8078().m8122(new hy1(this, 1));
    }

    public static void lambda$onPreferenceClick$0(Context context, String str, String str2) {
        if (str2 == null) {
            d43.m4244(context, str, 1);
        } else {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            d43.m4315(context, str2, 1);
        }
    }

    public /* synthetic */ void lambda$onPreferenceClick$1(Boolean bool) {
        setCustomDNSSummary();
        if (Boolean.TRUE.equals(bool)) {
            boolean isEnabled = d43.m4567(getActivity()).m7870().isEnabled();
            qi qiVar = new qi(9, getActivity().getApplicationContext(), getString(isEnabled ? R.string.custom_dns_connected : R.string.custom_dns_disconnected));
            if (isEnabled) {
                VpnHelper.getInstance().restartVpn(getActivity(), (SettingsActivity) getActivity(), qiVar);
            } else {
                VpnHelper.getInstance().stopVpn(getActivity(), qiVar, true);
            }
        }
    }

    private void setCustomDNSSummary() {
        int i2;
        if (this.customDNS == null) {
            this.customDNS = findPreference(CUSTOM_DNS_SETTINGS);
        }
        CustomDNSInfo m7870 = d43.m4567(getActivity()).m7870();
        if (m7870 == null) {
            i2 = R.string.no;
        } else {
            if (m7870.isEnabled()) {
                String dnsServersForDisplay = m7870.getDnsServersForDisplay();
                boolean m4749 = d43.m4749(dnsServersForDisplay);
                Preference preference = this.customDNS;
                if (m4749) {
                    preference.setSummary(getString(R.string.yes));
                    return;
                } else {
                    preference.setSummary(dnsServersForDisplay);
                    return;
                }
            }
            i2 = R.string.state_disabled;
        }
        this.customDNS.setSummary(getString(i2));
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment
    public String getTAG() {
        return PrivacySettingsFragment.class.getName();
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        addPreferencesFromResource(R.xml.preference_privacy_o);
        this.mActivity = getActivity();
        initPrefs();
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        if (obj != null) {
            String key = preference.getKey();
            key.getClass();
            char c = 65535;
            switch (key.hashCode()) {
                case -1730123221:
                    if (key.equals(SETTINGS_DONOTTRACK)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1207453342:
                    if (key.equals(SETTINGS_IDENTIFYINGHEADERS)) {
                        c = 1;
                        break;
                    }
                    break;
                case -1188207973:
                    if (key.equals(SETTINGS_HISTORYEXIT)) {
                        c = 2;
                        break;
                    }
                    break;
                case -548501120:
                    if (key.equals(SETTINGS_COOKIEEXIT)) {
                        c = 3;
                        break;
                    }
                    break;
                case 100509634:
                    if (key.equals(SETTINGS_IGNORE_SSL_ERROR)) {
                        c = 4;
                        break;
                    }
                    break;
                case 183651628:
                    if (key.equals(SETTINGS_SAVE_DATA)) {
                        c = 5;
                        break;
                    }
                    break;
                case 439491086:
                    if (key.equals(SETTINGS_THIRDPCOOKIES)) {
                        c = 6;
                        break;
                    }
                    break;
                case 525742434:
                    if (key.equals(SETTINGS_ENABLE_SECURE_INCOGNITO_MODE)) {
                        c = 7;
                        break;
                    }
                    break;
                case 664396067:
                    if (key.equals(SETTINGS_BLOCK_WEBRTC_LEAK)) {
                        c = '\b';
                        break;
                    }
                    break;
                case 1020380100:
                    if (key.equals(SETTINGS_WEBSTORAGEEXIT)) {
                        c = '\t';
                        break;
                    }
                    break;
                case 1216985755:
                    if (key.equals(SETTINGS_SAVEPASSWORD)) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1338949869:
                    if (key.equals(SETTINGS_CACHEEXIT)) {
                        c = 11;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    d43.m4567(getActivity()).f11263 = ((Boolean) obj).booleanValue();
                    break;
                case 1:
                    d43.m4567(getActivity()).f11265 = ((Boolean) obj).booleanValue();
                    break;
                case 2:
                    d43.m4567(getActivity()).f11230 = ((Boolean) obj).booleanValue();
                    break;
                case 3:
                    d43.m4567(getActivity()).f11222 = ((Boolean) obj).booleanValue();
                    break;
                case 4:
                    d43.m4567(getActivity()).f11266 = ((Boolean) obj).booleanValue();
                    break;
                case 5:
                    d43.m4567(getActivity()).f11262 = ((Boolean) obj).booleanValue();
                    break;
                case 6:
                    d43.m4567(getActivity()).f11223 = ((Boolean) obj).booleanValue();
                    break;
                case 7:
                    d43.m4567(getActivity()).f11368 = ((Boolean) obj).booleanValue();
                    break;
                case '\b':
                    d43.m4567(getActivity()).f11260 = ((Boolean) obj).booleanValue();
                    return true;
                case '\t':
                    d43.m4567(getActivity()).f11241 = ((Boolean) obj).booleanValue();
                    return true;
                case '\n':
                    d43.m4567(getActivity()).f11205 = ((Boolean) obj).booleanValue();
                    return true;
                case 11:
                    d43.m4567(getActivity()).f11212 = ((Boolean) obj).booleanValue();
                    return true;
                default:
                    return false;
            }
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x004d. Please report as an issue. */
    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        String key = preference.getKey();
        key.getClass();
        char c = 65535;
        switch (key.hashCode()) {
            case -1984437113:
                if (key.equals(CUSTOM_DNS_SETTINGS)) {
                    c = 0;
                    break;
                }
                break;
            case -1812683614:
                if (key.equals(SETTINGS_CLEARHISTORY)) {
                    c = 1;
                    break;
                }
                break;
            case -1787428195:
                if (key.equals(SETTINGS_CLEARCOOKIES)) {
                    c = 2;
                    break;
                }
                break;
            case -1356829223:
                if (key.equals(SETTINGS_CLEARWEBSTORAGE)) {
                    c = 3;
                    break;
                }
                break;
            case -1258153200:
                if (key.equals(SETTINGS_CLEARCACHE)) {
                    c = 4;
                    break;
                }
                break;
            case -336091639:
                if (key.equals(SETTINGS_PASSWORD_MANAGER)) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                idm.internet.download.manager.a.m10864(getActivity(), new ce(this, 10));
                return true;
            case 1:
                clearHistoryDialog();
                return true;
            case 2:
                clearCookiesDialog();
                return true;
            case 3:
                clearWebStorage();
                return true;
            case 4:
                clearCache();
                return true;
            case 5:
                PasswordManagerActivity.launch(this.mActivity);
                return true;
            default:
                return false;
        }
    }
}
