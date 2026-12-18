package acr.browser.lightning.fragment;

import acr.browser.lightning.download.DownloadHandler;
import acr.browser.lightning.utils.SearchEngineChangeEvent;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.DismissListener;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.preference.Preference;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.turbr00t.idm.R;
import i.ar0;
import i.d43;
import i.ei1;
import i.gk0;
import i.m30;
import i.mi1;
import i.ox0;
import i.rz0;
import i.vk0;
import i.vs1;
import i.zq0;
import idm.internet.download.manager.ESwitchPreference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class GeneralSettingsFragment extends LightningPreferenceFragment implements Preference.OnPreferenceClickListener, Preference.OnPreferenceChangeListener {
    private static final int API = Build.VERSION.SDK_INT;
    private static final String DISABLE_PULL_REFRESH_BROWSER = "disable_pull_refresh_download_list";
    private static final String DONT_SELECT_URL_ON_ADDRESS_BAR_CLICK = "dont_sel_url_abc";
    private static final String REVERSE_IMAGE_SEARCH = "rv_img_srch";
    private static final String SETTINGS_COLORMODE = "cb_colormode";
    private static final String SETTINGS_DESKTOP_MODE_PERSISTENT = "cb_req_desktop_persist";
    private static final String SETTINGS_FLASH = "cb_flash";
    private static final String SETTINGS_HOME = "home";
    private static final String SETTINGS_IMAGES = "cb_images";
    private static final String SETTINGS_JAVASCRIPT = "cb_javascript";
    private static final String SETTINGS_PROXY = "proxy";
    private static final String SETTINGS_SEARCHENGINE = "search";
    private static final String SETTINGS_SHOW_FAB_DOWNLOAD = "fab_download_br";
    private static final String SETTINGS_SHOW_FAB_SWITCH_IDM = "fab_switch_idm";
    private static final String SETTINGS_SHOW_FAB_SWITCH_IDM_LEFT_SIDE = "fab_switch_idm_left_side";
    private static final String SETTINGS_SUGGESTIONS = "suggestions_choice";
    private static final String SETTINGS_USERAGENT = "agent";
    public static final int SKIP_EDITOR_BROWSER_DOWNLOAD_IMAGE_OPTION_INDEX = 9;
    private static final String SKIP_EDITOR_DOWNLOAD_CLICK = "skip_editor_download_click";
    private static final String SKIP_EDITOR_DOWNLOAD_ROW_CLICK = "skip_editor_row_click";
    private Preference home;
    private Activity mActivity;
    private int mAgentChoice;
    private String mDownloadLocation;
    private String mHomepage;
    private CharSequence[] mProxyChoices;
    private Preference reverseImageSearch;
    private Preference reverseImageSearchIncognito;
    private Preference searchengine;
    private Preference searchengineIncognito;
    private Preference searchsSuggestions;
    private Preference searchsSuggestionsIncognito;
    private Preference useragent;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.fragment.GeneralSettingsFragment$1 */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends DismissListener {
        final /* synthetic */ boolean val$incognito;

        public AnonymousClass1(boolean z) {
            r2 = z;
        }

        @Override // acr.browser.lightning.view.DismissListener
        public void onDialogDismiss(DialogInterface dialogInterface) {
            Preference preference;
            StringBuilder sb;
            boolean z = r2;
            GeneralSettingsFragment generalSettingsFragment = GeneralSettingsFragment.this;
            if (z) {
                preference = generalSettingsFragment.searchengineIncognito;
                sb = new StringBuilder();
            } else {
                preference = generalSettingsFragment.searchengine;
                sb = new StringBuilder();
            }
            sb.append(GeneralSettingsFragment.this.getString(R.string.custom_url));
            sb.append(": ");
            sb.append(d43.m4567(GeneralSettingsFragment.this.getActivity()).m7913(r2));
            preference.setSummary(sb.toString());
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.fragment.GeneralSettingsFragment$2 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$aspsine$multithreaddownload$util$IDMSettings$Suggestion;

        static {
            int[] iArr = new int[vs1.m9749(8).length];
            $SwitchMap$com$aspsine$multithreaddownload$util$IDMSettings$Suggestion = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$aspsine$multithreaddownload$util$IDMSettings$Suggestion[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$aspsine$multithreaddownload$util$IDMSettings$Suggestion[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$aspsine$multithreaddownload$util$IDMSettings$Suggestion[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$aspsine$multithreaddownload$util$IDMSettings$Suggestion[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$aspsine$multithreaddownload$util$IDMSettings$Suggestion[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$aspsine$multithreaddownload$util$IDMSettings$Suggestion[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$aspsine$multithreaddownload$util$IDMSettings$Suggestion[7] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class DownloadLocationTextWatcher implements TextWatcher {
        private final int errorColor;
        private final EditText getDownload;
        private final int regularColor;

        public DownloadLocationTextWatcher(EditText editText, int i2, int i3) {
            this.getDownload = editText;
            this.errorColor = i2;
            this.regularColor = i3;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.getDownload.setTextColor(!DownloadHandler.isWriteAccessAvailable(editable.toString()) ? this.errorColor : this.regularColor);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }
    }

    private void agentDialog() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.title_user_agent));
        this.mAgentChoice = d43.m4567(getActivity()).f11227;
        ei1Var.items(R.array.user_agent).itemsCallbackSingleChoice(this.mAgentChoice - 1, new ar0(this, 0)).positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    private void agentPicker() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.title_user_agent));
        ei1Var.input((CharSequence) null, d43.m4567(getActivity()).m7936(null, "", false), new vk0(9)).positiveText(getString(R.string.action_ok));
        ei1Var.onPositive(new ar0(this, 2));
        ei1Var.show();
    }

    private void getFlashChoice() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(this.mActivity.getString(R.string.title_flash));
        ei1Var.content(getString(R.string.flash)).cancelable(true).positiveText(getString(R.string.action_manual)).negativeText(getString(R.string.action_auto)).onPositive(new ar0(this, 4)).onNegative(new ar0(this, 5)).cancelListener(new gk0(this, 1));
        ei1Var.show();
    }

    private void homePicker() {
        this.mHomepage = d43.m4567(getActivity()).m7895();
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.title_custom_homepage));
        ei1Var.input((CharSequence) null, !this.mHomepage.startsWith("about:") ? this.mHomepage : "https://www.google.com", new vk0(10)).positiveText(getString(R.string.action_ok));
        ei1Var.onPositive(new ar0(this, 3));
        ei1Var.show();
    }

    private void homepageDialog() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.home));
        String m7895 = d43.m4567(getActivity()).m7895();
        this.mHomepage = m7895;
        m7895.getClass();
        int i2 = 2;
        char c = 65535;
        switch (m7895.hashCode()) {
            case -1145275824:
                if (m7895.equals("about:bookmarks")) {
                    c = 0;
                    break;
                }
                break;
            case 322841383:
                if (m7895.equals("about:blank")) {
                    c = 1;
                    break;
                }
                break;
            case 1396069548:
                if (m7895.equals("about:home")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                break;
            case 1:
                i2 = 1;
                break;
            case 2:
                i2 = 0;
                break;
            default:
                i2 = 3;
                break;
        }
        ei1Var.items(R.array.homepage).itemsCallbackSingleChoice(i2, new ar0(this, 1)).positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0309  */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v36 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void initPrefs() {
        ?? r6;
        Preference preference;
        String str;
        int i2;
        int i3;
        boolean z;
        Preference preference2;
        int i4;
        String str2;
        this.useragent = findPreference(SETTINGS_USERAGENT);
        this.home = findPreference(SETTINGS_HOME);
        this.searchengine = findPreference(SETTINGS_SEARCHENGINE);
        this.searchsSuggestions = findPreference(SETTINGS_SUGGESTIONS);
        this.reverseImageSearch = findPreference(REVERSE_IMAGE_SEARCH);
        this.searchengineIncognito = findPreference("search_inc");
        this.searchsSuggestionsIncognito = findPreference("suggestions_choice_inc");
        this.reverseImageSearchIncognito = findPreference("rv_img_srch_inc");
        this.searchengine.setTitle(TextUtils.concat(getString(R.string.title_search_engine), " (", d43.m4327(getString(R.string.normal_browser)), ")"));
        this.searchsSuggestions.setTitle(TextUtils.concat(getString(R.string.search_suggestions), " (", d43.m4327(getString(R.string.normal_browser)), ")"));
        this.reverseImageSearch.setTitle(TextUtils.concat(getString(R.string.search_by_image), " (", d43.m4327(getString(R.string.normal_browser)), ")"));
        this.searchengineIncognito.setTitle(TextUtils.concat(getString(R.string.title_search_engine), " (", d43.m4327(getString(R.string.incognito_browser)), ")"));
        this.searchsSuggestionsIncognito.setTitle(TextUtils.concat(getString(R.string.search_suggestions), " (", d43.m4327(getString(R.string.incognito_browser)), ")"));
        this.reverseImageSearchIncognito.setTitle(TextUtils.concat(getString(R.string.search_by_image), " (", d43.m4327(getString(R.string.incognito_browser)), ")"));
        ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference(SETTINGS_FLASH);
        ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference(DISABLE_PULL_REFRESH_BROWSER);
        ESwitchPreference eSwitchPreference3 = (ESwitchPreference) findPreference(SKIP_EDITOR_DOWNLOAD_CLICK);
        ESwitchPreference eSwitchPreference4 = (ESwitchPreference) findPreference("sdebdl");
        ESwitchPreference eSwitchPreference5 = (ESwitchPreference) findPreference("sdedio");
        ESwitchPreference eSwitchPreference6 = (ESwitchPreference) findPreference("ufnrfsfid");
        ESwitchPreference eSwitchPreference7 = (ESwitchPreference) findPreference(SETTINGS_IMAGES);
        ESwitchPreference eSwitchPreference8 = (ESwitchPreference) findPreference(SETTINGS_JAVASCRIPT);
        ESwitchPreference eSwitchPreference9 = (ESwitchPreference) findPreference(SETTINGS_COLORMODE);
        ESwitchPreference eSwitchPreference10 = (ESwitchPreference) findPreference(SETTINGS_SHOW_FAB_DOWNLOAD);
        ESwitchPreference eSwitchPreference11 = (ESwitchPreference) findPreference(SKIP_EDITOR_DOWNLOAD_ROW_CLICK);
        ESwitchPreference eSwitchPreference12 = (ESwitchPreference) findPreference(SETTINGS_SHOW_FAB_SWITCH_IDM);
        ESwitchPreference eSwitchPreference13 = (ESwitchPreference) findPreference(SETTINGS_DESKTOP_MODE_PERSISTENT);
        ESwitchPreference eSwitchPreference14 = (ESwitchPreference) findPreference(SETTINGS_SHOW_FAB_SWITCH_IDM_LEFT_SIDE);
        ESwitchPreference eSwitchPreference15 = (ESwitchPreference) findPreference(DONT_SELECT_URL_ON_ADDRESS_BAR_CLICK);
        findPreference("etrbtd").setOnPreferenceChangeListener(this);
        findPreference("use_simple_start_page").setOnPreferenceChangeListener(this);
        this.useragent.setOnPreferenceClickListener(this);
        this.home.setOnPreferenceClickListener(this);
        this.searchsSuggestions.setOnPreferenceClickListener(this);
        this.searchengine.setOnPreferenceClickListener(this);
        this.reverseImageSearch.setOnPreferenceClickListener(this);
        this.searchsSuggestionsIncognito.setOnPreferenceClickListener(this);
        this.searchengineIncognito.setOnPreferenceClickListener(this);
        this.reverseImageSearchIncognito.setOnPreferenceClickListener(this);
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
        eSwitchPreference11.f17777 = this;
        eSwitchPreference12.f17777 = this;
        eSwitchPreference13.f17777 = this;
        eSwitchPreference14.f17777 = this;
        eSwitchPreference15.f17777 = this;
        this.mAgentChoice = d43.m4567(getActivity()).f11227;
        this.mHomepage = d43.m4567(getActivity()).m7895();
        d43.m4567(getActivity()).getClass();
        this.mDownloadLocation = d43.m4601();
        this.mProxyChoices = getResources().getStringArray(R.array.proxy_choices_array);
        int i5 = API;
        if (i5 >= 19) {
            r6 = 0;
            d43.m4567(getActivity()).f11186 = 0;
        } else {
            r6 = 0;
        }
        setSearchEngineSummary(r6, true);
        setSearchEngineSummary(true, true);
        setSearchSuggestionSummary(r6);
        setSearchSuggestionSummary(true);
        setReverseImageSearchSummary(r6);
        setReverseImageSearchSummary(true);
        Activity activity = getActivity();
        CharSequence[] charSequenceArr = new CharSequence[1];
        charSequenceArr[r6] = getString(R.string.action_download);
        eSwitchPreference3.setTitle(d43.m4451(activity, R.string.skip_editor_download_clicked_captured_list, charSequenceArr));
        Activity activity2 = getActivity();
        CharSequence[] charSequenceArr2 = new CharSequence[1];
        charSequenceArr2[r6] = getString(R.string.request_desktop_site);
        eSwitchPreference13.setTitle(d43.m4451(activity2, R.string.make_request_desktop_site_persistent, charSequenceArr2));
        if (this.mHomepage.contains("about:home")) {
            i2 = R.string.action_homepage;
        } else {
            if (!this.mHomepage.contains("about:blank")) {
                boolean contains = this.mHomepage.contains("about:bookmarks");
                preference = this.home;
                if (!contains) {
                    str = this.mHomepage;
                    preference.setSummary(str);
                    i3 = this.mAgentChoice;
                    if (i3 == 1) {
                    }
                    preference2.setSummary(getString(i4));
                    int i6 = d43.m4567(getActivity()).f11186;
                    boolean z2 = d43.m4567(getActivity()).f11218;
                    boolean z3 = d43.m4567(getActivity()).f11211;
                    eSwitchPreference.setEnabled(i5 >= 19 ? true : z);
                    eSwitchPreference7.m10718(z2);
                    eSwitchPreference8.m10718(z3);
                    eSwitchPreference.m10718(i6 <= 0 ? true : z);
                }
                i2 = R.string.action_bookmarks;
                str = getString(i2);
                preference.setSummary(str);
                i3 = this.mAgentChoice;
                if (i3 == 1) {
                    z = false;
                    preference2 = this.useragent;
                    i4 = R.string.agent_default;
                } else if (i3 == 2) {
                    z = false;
                    preference2 = this.useragent;
                    i4 = R.string.agent_desktop;
                } else {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            z = false;
                        } else {
                            z = false;
                            String m7936 = d43.m4567(getActivity()).m7936(null, "", false);
                            boolean m4749 = d43.m4749(m7936);
                            Preference preference3 = this.useragent;
                            if (m4749) {
                                str2 = getString(R.string.agent_custom);
                            } else {
                                str2 = getString(R.string.agent_custom) + ": " + m7936;
                            }
                            preference3.setSummary(str2);
                        }
                        int i62 = d43.m4567(getActivity()).f11186;
                        boolean z22 = d43.m4567(getActivity()).f11218;
                        boolean z32 = d43.m4567(getActivity()).f11211;
                        eSwitchPreference.setEnabled(i5 >= 19 ? true : z);
                        eSwitchPreference7.m10718(z22);
                        eSwitchPreference8.m10718(z32);
                        eSwitchPreference.m10718(i62 <= 0 ? true : z);
                    }
                    z = false;
                    preference2 = this.useragent;
                    i4 = R.string.agent_mobile;
                }
                preference2.setSummary(getString(i4));
                int i622 = d43.m4567(getActivity()).f11186;
                boolean z222 = d43.m4567(getActivity()).f11218;
                boolean z322 = d43.m4567(getActivity()).f11211;
                eSwitchPreference.setEnabled(i5 >= 19 ? true : z);
                eSwitchPreference7.m10718(z222);
                eSwitchPreference8.m10718(z322);
                eSwitchPreference.m10718(i622 <= 0 ? true : z);
            }
            i2 = R.string.action_blank;
        }
        preference = this.home;
        str = getString(i2);
        preference.setSummary(str);
        i3 = this.mAgentChoice;
        if (i3 == 1) {
        }
        preference2.setSummary(getString(i4));
        int i6222 = d43.m4567(getActivity()).f11186;
        boolean z2222 = d43.m4567(getActivity()).f11218;
        boolean z3222 = d43.m4567(getActivity()).f11211;
        eSwitchPreference.setEnabled(i5 >= 19 ? true : z);
        eSwitchPreference7.m10718(z2222);
        eSwitchPreference8.m10718(z3222);
        eSwitchPreference.m10718(i6222 <= 0 ? true : z);
    }

    public boolean lambda$agentDialog$10(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        Preference preference;
        int i3;
        String str;
        ox0 m4567 = d43.m4567(getActivity());
        int i4 = i2 + 1;
        m4567.f11227 = i4;
        d43.m4566(d43.f4112).m7594(m4567.f11227, SETTINGS_USERAGENT);
        if (i4 == 1) {
            preference = this.useragent;
            i3 = R.string.agent_default;
        } else if (i4 == 2) {
            preference = this.useragent;
            i3 = R.string.agent_desktop;
        } else {
            if (i4 != 3) {
                if (i4 == 4) {
                    String m7936 = d43.m4567(getActivity()).m7936(null, "", false);
                    boolean m4749 = d43.m4749(m7936);
                    Preference preference2 = this.useragent;
                    if (m4749) {
                        str = getString(R.string.agent_custom);
                    } else {
                        str = getString(R.string.agent_custom) + ": " + m7936;
                    }
                    preference2.setSummary(str);
                    agentPicker();
                }
                return false;
            }
            preference = this.useragent;
            i3 = R.string.agent_mobile;
        }
        preference.setSummary(getString(i3));
        return false;
    }

    public static /* synthetic */ void lambda$agentPicker$11(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$agentPicker$12(mi1 mi1Var, m30 m30Var) {
        String str;
        String obj = mi1Var.f9660.getText().toString();
        ox0 m4567 = d43.m4567(getActivity());
        m4567.f11231 = obj;
        d43.m4566(d43.f4112).m7590("userAgentString", m4567.f11231);
        boolean m4749 = d43.m4749(obj);
        Preference preference = this.useragent;
        if (m4749) {
            str = getString(R.string.agent_custom);
        } else {
            str = getString(R.string.agent_custom) + ": " + obj;
        }
        preference.setSummary(str);
    }

    public /* synthetic */ void lambda$getFlashChoice$2(mi1 mi1Var, m30 m30Var) {
        d43.m4567(getActivity()).m7968(1);
    }

    public /* synthetic */ void lambda$getFlashChoice$3(mi1 mi1Var, m30 m30Var) {
        d43.m4567(getActivity()).m7968(2);
    }

    public /* synthetic */ void lambda$getFlashChoice$4(DialogInterface dialogInterface) {
        d43.m4567(getActivity()).m7968(0);
    }

    public static /* synthetic */ void lambda$homePicker$8(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$homePicker$9(mi1 mi1Var, m30 m30Var) {
        String obj = mi1Var.f9660.getText().toString();
        d43.m4567(getActivity()).m7961(obj);
        this.home.setSummary(obj);
    }

    public /* synthetic */ boolean lambda$homepageDialog$6(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        Preference preference;
        int i3;
        int i4 = i2 + 1;
        if (i4 == 1) {
            d43.m4567(getActivity()).m7961("about:home");
            preference = this.home;
            i3 = R.string.action_homepage;
        } else if (i4 == 2) {
            d43.m4567(getActivity()).m7961("about:blank");
            preference = this.home;
            i3 = R.string.action_blank;
        } else {
            if (i4 != 3) {
                if (i4 != 4) {
                    return false;
                }
                homePicker();
                return false;
            }
            d43.m4567(getActivity()).m7961("about:bookmarks");
            preference = this.home;
            i3 = R.string.action_bookmarks;
        }
        preference.setSummary(getString(i3));
        return false;
    }

    public boolean lambda$reverseImageSearchDialog$13(boolean z, mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        ox0 m4567 = d43.m4567(getActivity());
        if (z) {
            m4567.f11397 = i2;
        } else {
            m4567.f11308 = i2;
        }
        d43.m4566(d43.f4112).m7594(i2, z ? "rv_img_srch_inc" : REVERSE_IMAGE_SEARCH);
        setReverseImageSearchSummary(z);
        return false;
    }

    public boolean lambda$searchDialog$5(boolean z, mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        int[] iArr = ox0.f10925;
        if (i2 >= 2) {
            i2++;
        }
        boolean z2 = d43.m4567(getActivity()).m7910(z) != i2;
        ox0 m4567 = d43.m4567(getActivity());
        if (z) {
            m4567.f11393 = i2;
        } else {
            m4567.f11204 = i2;
        }
        d43.m4566(d43.f4112).m7594(i2, z ? "search_inc" : SETTINGS_SEARCHENGINE);
        if (z2) {
            rz0.m9086(getActivity(), new SearchEngineChangeEvent());
        }
        setSearchEngineSummary(z, false);
        return false;
    }

    public static /* synthetic */ void lambda$searchUrlPicker$0(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$searchUrlPicker$1(boolean z, mi1 mi1Var, m30 m30Var) {
        String m9734 = vs1.m9734(mi1Var.f9660);
        boolean m4273 = d43.m4273(d43.m4567(getActivity()).m7913(z), m9734);
        ox0 m4567 = d43.m4567(getActivity());
        if (z) {
            m4567.f11394 = m9734;
        } else {
            m4567.f11232 = m9734;
        }
        d43.m4566(d43.f4112).m7590(z ? "searchurl_inc" : "searchurl", m9734);
        if (m4273) {
            return;
        }
        rz0.m9086(getActivity(), new SearchEngineChangeEvent());
    }

    public /* synthetic */ boolean lambda$suggestionsDialog$7(boolean z, mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        int i3;
        ox0 m4567 = d43.m4567(getActivity());
        switch (i2) {
            case 0:
                i3 = 1;
                break;
            case 1:
                i3 = 2;
                break;
            case 2:
                i3 = 3;
                break;
            case 3:
                i3 = 4;
                break;
            case 4:
                i3 = 5;
                break;
            case 5:
                i3 = 6;
                break;
            case 6:
                i3 = 7;
                break;
            default:
                i3 = 8;
                break;
        }
        m4567.m7956(i3, z);
        setSearchSuggestionSummary(z);
        return false;
    }

    private void reverseImageSearchDialog(boolean z) {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(TextUtils.concat(getString(R.string.search_by_image), " (", getString(z ? R.string.incognito_browser : R.string.normal_browser), ")"));
        ox0 m4567 = d43.m4567(getActivity());
        ei1Var.items(getString(R.string.powered_by_google), getString(R.string.powered_by_x, "Bing"), getString(R.string.powered_by_x, "Yandex"), getString(R.string.powered_by_x, "SauceNAO"), getString(R.string.powered_by_sogou), getString(R.string.powered_by_x, "TinEye")).itemsCallbackSingleChoice(z ? m4567.f11397 : m4567.f11308, new zq0(this, z, 2)).positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    private void searchDialog(boolean z) {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(TextUtils.concat(getString(R.string.title_search_engine), " (", getString(z ? R.string.incognito_browser : R.string.normal_browser), ")"));
        CharSequence[] charSequenceArr = {getString(R.string.custom_url), "Google", "Bing", "Yahoo", "StartPage", "StartPage (Mobile)", "DuckDuckGo (Privacy)", "DuckDuckGo Lite (Privacy)", "Baidu (Chinese)", "Yandex (Russian)", "Yahoo (Japan)", "AOL", "Brave Search", "Yandex"};
        int m7910 = d43.m4567(getActivity()).m7910(z);
        if (m7910 > 2) {
            m7910--;
        }
        ei1Var.items(charSequenceArr).itemsCallbackSingleChoice(m7910, new zq0(this, z, 3)).positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    private void searchUrlPicker(boolean z) {
        String m7913 = d43.m4567(getActivity()).m7913(z);
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.custom_url));
        ei1Var.input((CharSequence) null, m7913, new vk0(8)).positiveText(getString(R.string.action_ok));
        ei1Var.onPositive(new zq0(this, z, 1)).dismissListener(new DismissListener() { // from class: acr.browser.lightning.fragment.GeneralSettingsFragment.1
            final /* synthetic */ boolean val$incognito;

            public AnonymousClass1(boolean z2) {
                r2 = z2;
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                Preference preference;
                StringBuilder sb;
                boolean z2 = r2;
                GeneralSettingsFragment generalSettingsFragment = GeneralSettingsFragment.this;
                if (z2) {
                    preference = generalSettingsFragment.searchengineIncognito;
                    sb = new StringBuilder();
                } else {
                    preference = generalSettingsFragment.searchengine;
                    sb = new StringBuilder();
                }
                sb.append(GeneralSettingsFragment.this.getString(R.string.custom_url));
                sb.append(": ");
                sb.append(d43.m4567(GeneralSettingsFragment.this.getActivity()).m7913(r2));
                preference.setSummary(sb.toString());
            }
        });
        ei1Var.show();
    }

    private void setReverseImageSearchSummary(boolean z) {
        String string;
        int i2;
        Preference preference = z ? this.reverseImageSearchIncognito : this.reverseImageSearch;
        ox0 m4567 = d43.m4567(getActivity());
        int i3 = z ? m4567.f11397 : m4567.f11308;
        if (i3 == 1) {
            string = getString(R.string.powered_by_x, "Bing");
        } else if (i3 == 2) {
            string = getString(R.string.powered_by_x, "Yandex");
        } else {
            if (i3 != 3) {
                if (i3 == 4) {
                    i2 = R.string.powered_by_sogou;
                } else if (i3 != 5) {
                    i2 = R.string.powered_by_google;
                } else {
                    string = getString(R.string.powered_by_x, "TinEye");
                }
                preference.setSummary(i2);
                return;
            }
            string = getString(R.string.powered_by_x, "SauceNAO");
        }
        preference.setSummary(string);
    }

    private void setSearchEngineSummary(boolean z, boolean z2) {
        String str;
        Preference preference = z ? this.searchengineIncognito : this.searchengine;
        switch (d43.m4567(getActivity()).m7910(z)) {
            case 0:
                if (!z2) {
                    searchUrlPicker(z);
                    return;
                }
                str = getString(R.string.custom_url) + ": " + d43.m4567(getActivity()).m7913(z);
                break;
            case 1:
                str = "Google";
                break;
            case 2:
            default:
                return;
            case 3:
                str = "Bing";
                break;
            case 4:
                str = "Yahoo";
                break;
            case 5:
                str = "StartPage";
                break;
            case 6:
                str = "StartPage (Mobile)";
                break;
            case 7:
                str = "DuckDuckGo";
                break;
            case 8:
                str = "DuckDuckGo Lite";
                break;
            case 9:
                str = "Baidu";
                break;
            case 10:
                str = "Yandex (Russian)";
                break;
            case 11:
                str = "Yahoo (Japan)";
                break;
            case 12:
                str = "AOL";
                break;
            case 13:
                str = "Brave Search";
                break;
            case 14:
                str = "Yandex";
                break;
        }
        preference.setSummary(str);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001a. Please report as an issue. */
    private void setSearchSuggestionSummary(boolean z) {
        int i2;
        String string;
        Preference preference = z ? this.searchsSuggestionsIncognito : this.searchsSuggestions;
        switch (vs1.m9748(d43.m4567(getActivity()).m7909(z))) {
            case 0:
                i2 = R.string.powered_by_google;
                preference.setSummary(i2);
                return;
            case 1:
                i2 = R.string.powered_by_duck;
                preference.setSummary(i2);
                return;
            case 2:
                i2 = R.string.powered_by_baidu;
                preference.setSummary(i2);
                return;
            case 3:
                string = getString(R.string.powered_by_x, "Yahoo");
                preference.setSummary(string);
                return;
            case 4:
                string = getString(R.string.powered_by_x, "Yahoo (Japan)");
                preference.setSummary(string);
                return;
            case 5:
                string = getString(R.string.powered_by_x, "AOL");
                preference.setSummary(string);
                return;
            case 6:
                string = getString(R.string.powered_by_x, "Brave Search");
                preference.setSummary(string);
                return;
            case 7:
                i2 = R.string.search_suggestions_off;
                preference.setSummary(i2);
                return;
            default:
                return;
        }
    }

    private void suggestionsDialog(boolean z) {
        ei1 ei1Var = new ei1(this.mActivity);
        int i2 = 4;
        ei1Var.title(TextUtils.concat(getString(R.string.search_suggestions), " (", getString(z ? R.string.incognito_browser : R.string.normal_browser), ")"));
        switch (vs1.m9748(d43.m4567(getActivity()).m7909(z))) {
            case 1:
                i2 = 1;
                break;
            case 2:
                i2 = 2;
                break;
            case 3:
                i2 = 3;
                break;
            case 4:
                break;
            case 5:
                i2 = 5;
                break;
            case 6:
                i2 = 6;
                break;
            case 7:
                i2 = 7;
                break;
            default:
                i2 = 0;
                break;
        }
        ei1Var.items(getString(R.string.powered_by_google), getString(R.string.powered_by_duck), getString(R.string.powered_by_baidu), getString(R.string.powered_by_x, "Yahoo"), getString(R.string.powered_by_x, "Yahoo (Japan)"), getString(R.string.powered_by_x, "AOL"), getString(R.string.powered_by_x, "Brave Search"), getString(R.string.search_suggestions_off)).itemsCallbackSingleChoice(i2, new zq0(this, z, 0)).positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment
    public String getTAG() {
        return GeneralSettingsFragment.class.getName();
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.preference_general);
        this.mActivity = getActivity();
        initPrefs();
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        if (obj == null) {
            return true;
        }
        boolean equals = obj instanceof Boolean ? Boolean.TRUE.equals(obj) : false;
        String key = preference.getKey();
        key.getClass();
        char c = 65535;
        switch (key.hashCode()) {
            case -1438140129:
                if (key.equals("ufnrfsfid")) {
                    c = 0;
                    break;
                }
                break;
            case -1303151261:
                if (key.equals(SKIP_EDITOR_DOWNLOAD_CLICK)) {
                    c = 1;
                    break;
                }
                break;
            case -1292800561:
                if (key.equals("etrbtd")) {
                    c = 2;
                    break;
                }
                break;
            case -907156554:
                if (key.equals("sdebdl")) {
                    c = 3;
                    break;
                }
                break;
            case -907154474:
                if (key.equals("sdedio")) {
                    c = 4;
                    break;
                }
                break;
            case 337861648:
                if (key.equals(SETTINGS_FLASH)) {
                    c = 5;
                    break;
                }
                break;
            case 379476902:
                if (key.equals(SETTINGS_COLORMODE)) {
                    c = 6;
                    break;
                }
                break;
            case 766826833:
                if (key.equals(SKIP_EDITOR_DOWNLOAD_ROW_CLICK)) {
                    c = 7;
                    break;
                }
                break;
            case 1129976367:
                if (key.equals(SETTINGS_SHOW_FAB_DOWNLOAD)) {
                    c = '\b';
                    break;
                }
                break;
            case 1174618177:
                if (key.equals("use_simple_start_page")) {
                    c = '\t';
                    break;
                }
                break;
            case 1194115278:
                if (key.equals(DISABLE_PULL_REFRESH_BROWSER)) {
                    c = '\n';
                    break;
                }
                break;
            case 1568974255:
                if (key.equals(SETTINGS_SHOW_FAB_SWITCH_IDM_LEFT_SIDE)) {
                    c = 11;
                    break;
                }
                break;
            case 1639593727:
                if (key.equals(DONT_SELECT_URL_ON_ADDRESS_BAR_CLICK)) {
                    c = '\f';
                    break;
                }
                break;
            case 1970575960:
                if (key.equals(SETTINGS_IMAGES)) {
                    c = '\r';
                    break;
                }
                break;
            case 2025380656:
                if (key.equals(SETTINGS_DESKTOP_MODE_PERSISTENT)) {
                    c = 14;
                    break;
                }
                break;
            case 2060386637:
                if (key.equals(SETTINGS_JAVASCRIPT)) {
                    c = 15;
                    break;
                }
                break;
            case 2083861343:
                if (key.equals(SETTINGS_SHOW_FAB_SWITCH_IDM)) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                d43.m4567(getActivity()).f11339 = equals;
                return true;
            case 1:
                d43.m4567(getActivity()).f11219 = equals;
                return true;
            case 2:
                d43.m4567(getActivity()).f11384 = equals;
                return true;
            case 3:
                d43.m4567(getActivity()).f10958 = equals;
                return true;
            case 4:
                d43.m4567(getActivity()).f11302 = equals;
                return true;
            case 5:
                if (!Utils.isFlashInstalled(this.mActivity) && equals) {
                    Utils.createInformativeDialog(this.mActivity, R.string.title_warning, R.string.dialog_adobe_not_installed);
                    d43.m4567(getActivity()).f11186 = 0;
                    break;
                } else {
                    if (equals) {
                        getFlashChoice();
                        return true;
                    }
                    d43.m4567(getActivity()).f11186 = 0;
                    return true;
                }
            case 6:
                d43.m4567(getActivity()).f11224 = equals;
                return true;
            case 7:
                d43.m4567(getActivity()).f11310 = equals;
                return true;
            case '\b':
                d43.m4567(getActivity()).f11315 = equals;
                return true;
            case '\t':
                d43.m4567(getActivity()).f11172 = equals;
                rz0.m9086(getActivity(), new SearchEngineChangeEvent());
                return true;
            case '\n':
                d43.m4567(getActivity()).f11184 = equals;
                return true;
            case 11:
                d43.m4567(getActivity()).f11337 = equals;
                return true;
            case '\f':
                d43.m4567(getActivity()).f11335 = equals;
                return true;
            case '\r':
                d43.m4567(getActivity()).f11218 = equals;
                return true;
            case 14:
                d43.m4567(getActivity()).f11297 = equals;
                return true;
            case 15:
                d43.m4567(getActivity()).f11211 = equals;
                return true;
            case 16:
                d43.m4567(getActivity()).f11319 = equals;
                return true;
        }
        return false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x0061. Please report as an issue. */
    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        String key = preference.getKey();
        key.getClass();
        char c = 65535;
        switch (key.hashCode()) {
            case -1012043365:
                if (key.equals(REVERSE_IMAGE_SEARCH)) {
                    c = 0;
                    break;
                }
                break;
            case -906336856:
                if (key.equals(SETTINGS_SEARCHENGINE)) {
                    c = 1;
                    break;
                }
                break;
            case -710141753:
                if (key.equals("search_inc")) {
                    c = 2;
                    break;
                }
                break;
            case 3208415:
                if (key.equals(SETTINGS_HOME)) {
                    c = 3;
                    break;
                }
                break;
            case 92750597:
                if (key.equals(SETTINGS_USERAGENT)) {
                    c = 4;
                    break;
                }
                break;
            case 1034743696:
                if (key.equals("suggestions_choice_inc")) {
                    c = 5;
                    break;
                }
                break;
            case 1715598138:
                if (key.equals("rv_img_srch_inc")) {
                    c = 6;
                    break;
                }
                break;
            case 2139097329:
                if (key.equals(SETTINGS_SUGGESTIONS)) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                reverseImageSearchDialog(false);
                return true;
            case 1:
                searchDialog(false);
                return true;
            case 2:
                searchDialog(true);
                return true;
            case 3:
                homepageDialog();
                return true;
            case 4:
                agentDialog();
                return true;
            case 5:
                suggestionsDialog(true);
                return true;
            case 6:
                reverseImageSearchDialog(true);
                return true;
            case 7:
                suggestionsDialog(false);
                return true;
            default:
                return false;
        }
    }
}
