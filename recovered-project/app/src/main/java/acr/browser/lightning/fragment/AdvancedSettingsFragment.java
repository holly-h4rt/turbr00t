package acr.browser.lightning.fragment;

import acr.browser.lightning.activity.UrlToAppMappingActivity;
import acr.browser.lightning.utils.SafeBrowsingChangeEvent;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.a5;
import i.b5;
import i.bd3;
import i.c5;
import i.d43;
import i.ei1;
import i.g4;
import i.hi1;
import i.m30;
import i.mi1;
import i.nx0;
import i.ox0;
import i.rz0;
import i.s4;
import i.ti;
import i.y4;
import i.z0;
import i.z4;
import idm.internet.download.manager.EEditTextPreference;
import idm.internet.download.manager.EListPreference;
import idm.internet.download.manager.ESwitchPreference;
import idm.internet.download.manager.FolderPicker;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AdvancedSettingsFragment extends LightningPreferenceFragment implements Preference.OnPreferenceClickListener, Preference.OnPreferenceChangeListener {
    private static final String ASK_NEW_TABS_OPEN = "ask_new_tabs_open";
    public static final int BOTTOM_SHEET_BOTTOM_MARGIN_INDEX = 5;
    private static final String CAPTURE_PAGE_TITLE = "capture_page_title";
    private static final String DOWNLOAD_LINK_CAPTURE_CLOSE_TAB = "download_link_capture_close_tab";
    private static final String INCOGNITO_DEFAULT = "incognito_default";
    private static final String NAVIGATION_GESTURE_OVERRIDE = "nav_gesture_override";
    private static final String OPEN_NEW_TABS_BACKGROUND = "open_new_tabs_background";
    private static final String POPUP_HANDLING = "popup_handling";
    public static final int POPUP_HANDLING_INDEX = 4;
    private static final String SETTINGS_ADDITIONAL_FILE_TYPES_IN_SNIFFER = "additional_file_types_in_sniffer";
    private static final String SETTINGS_COOKIESINKOGNITO = "incognito_cookies";
    private static final String SETTINGS_DRM_PROTECTION_HANDLE = "drm_protected_video_handling";
    private static final String SETTINGS_ENABLECOOKIES = "allow_cookies";
    private static final String SETTINGS_ENABLE_SELECTION_COPY_PASTE = "enable_selection_copy_paste";
    private static final String SETTINGS_RENDERINGMODE = "rendering_mode";
    private static final String SETTINGS_RESTORETABS = "restore_tabs";
    private static final String SETTINGS_TEXTENCODING = "text_encoding";
    private static final String SETTINGS_URLCONTENT = "url_contents";
    private static final String SET_WEBSITE_DOMAIN_TO_APP_MAPPING = "swdtamap";
    private static final String SHOW_PAGE_TITLE_CAPTURED_LIST = "sptcl";
    private static final String SHOW_TAB_CLOSED = "show_tab_closed";
    private static final String SHOW_TARGET_URL_IN_POPUP_MESSAGE = "stupm";
    private static final String WEBVIEW_SAFE_BROWSING_ENABLED = "wbsbe";
    private Preference bottomSheetBottomMargin;
    private Preference cbAdditionalFileTypesInSniffer;
    private Preference drmProtectionHandle;
    private Activity mActivity;
    private CharSequence[] mDrmProtectionHandleOptions;
    private CharSequence[] mShowMessageXBlockedOptions;
    private CharSequence[] mUrlOptions;
    private EListPreference popupHandling;
    private Preference renderingmode;
    private Preference showMessageXBlocked;
    private EEditTextPreference tabClosedSnackbarDurationMs;
    private Preference targetUrlMaxNumberOfLine;
    private Preference textEncoding;
    private Preference urlcontent;
    private Preference webpageSaveFolder;

    private void additionalFileTypesInSnifferPicker() {
        View inflate = this.mActivity.getLayoutInflater().inflate(R.layout.dialog_additional_file_type_sniffer, (ViewGroup) null);
        ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.disable);
        EditText editText = (EditText) inflate.findViewById(R.id.file_extension);
        EditText editText2 = (EditText) inflate.findViewById(R.id.content_type);
        ((TextView) inflate.findViewById(R.id.note_ignore_custom_type)).setTextColor(d43.m4483(this.mActivity));
        editText.setHint(TextUtils.concat(getString(R.string.sniffer_extension_note), "\n", getString(R.string.custom_sniffer_ignore_extension)));
        editText2.setHint(TextUtils.concat(getString(R.string.sniffer_content_type_note), "\n", getString(R.string.custom_sniffer_ignore_content_type)));
        eSwitch.setOnCheckedChangeListener(new a5(0, editText, editText2));
        editText.setText(TextUtils.join(" ", d43.m4567(getActivity()).f11244));
        editText2.setText(TextUtils.join(" ", d43.m4567(getActivity()).f11245));
        eSwitch.setChecked(d43.m4567(getActivity()).f11243);
        new ei1(this.mActivity).autoDismiss(false).canceledOnTouchOutside(false).title(R.string.capture_additional_file_type_sniffer).customView(inflate, false).neutralText(R.string.clear).negativeText(R.string.action_cancel).positiveText(R.string.action_save).onNeutral(new b5(editText, editText2, 0)).onNegative(new z0(28)).onPositive(new g4(this, editText, editText2, eSwitch, 1, false)).show();
    }

    private void drmProtectionHandlePicker() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.drm_protected_video_handling));
        ei1Var.items(this.mDrmProtectionHandleOptions).itemsCallbackSingleChoice(d43.m4567(getActivity()).f11240, new y4(this, 2));
        ei1Var.positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void initPrefs() {
        int i2;
        String string;
        int i3;
        Preference preference;
        int i4;
        this.mUrlOptions = this.mActivity.getResources().getStringArray(R.array.url_content_array);
        this.mDrmProtectionHandleOptions = this.mActivity.getResources().getStringArray(R.array.drm_protected_video_handle_array);
        this.mShowMessageXBlockedOptions = this.mActivity.getResources().getStringArray(R.array.show_message_x_blocked_array);
        this.renderingmode = findPreference(SETTINGS_RENDERINGMODE);
        this.textEncoding = findPreference(SETTINGS_TEXTENCODING);
        this.drmProtectionHandle = findPreference(SETTINGS_DRM_PROTECTION_HANDLE);
        this.urlcontent = findPreference(SETTINGS_URLCONTENT);
        this.popupHandling = (EListPreference) findPreference(POPUP_HANDLING);
        this.bottomSheetBottomMargin = findPreference("bsbm");
        this.showMessageXBlocked = findPreference("smbpndetc");
        ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference(ASK_NEW_TABS_OPEN);
        ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference(DOWNLOAD_LINK_CAPTURE_CLOSE_TAB);
        ESwitchPreference eSwitchPreference3 = (ESwitchPreference) findPreference(OPEN_NEW_TABS_BACKGROUND);
        ESwitchPreference eSwitchPreference4 = (ESwitchPreference) findPreference(INCOGNITO_DEFAULT);
        ESwitchPreference eSwitchPreference5 = (ESwitchPreference) findPreference(CAPTURE_PAGE_TITLE);
        ESwitchPreference eSwitchPreference6 = (ESwitchPreference) findPreference(SETTINGS_ENABLECOOKIES);
        ESwitchPreference eSwitchPreference7 = (ESwitchPreference) findPreference(SETTINGS_COOKIESINKOGNITO);
        ESwitchPreference eSwitchPreference8 = (ESwitchPreference) findPreference(SETTINGS_RESTORETABS);
        ESwitchPreference eSwitchPreference9 = (ESwitchPreference) findPreference(SETTINGS_ENABLE_SELECTION_COPY_PASTE);
        ESwitchPreference eSwitchPreference10 = (ESwitchPreference) findPreference(SHOW_TAB_CLOSED);
        this.tabClosedSnackbarDurationMs = (EEditTextPreference) findPreference("tab_closed_snackbar_duration_ms");
        ESwitchPreference eSwitchPreference11 = (ESwitchPreference) findPreference(SHOW_TARGET_URL_IN_POPUP_MESSAGE);
        ESwitchPreference eSwitchPreference12 = (ESwitchPreference) findPreference(WEBVIEW_SAFE_BROWSING_ENABLED);
        ESwitchPreference eSwitchPreference13 = (ESwitchPreference) findPreference("webview_debugging_enabled");
        ESwitchPreference eSwitchPreference14 = (ESwitchPreference) findPreference("sasicf");
        ESwitchPreference eSwitchPreference15 = (ESwitchPreference) findPreference(SHOW_PAGE_TITLE_CAPTURED_LIST);
        this.targetUrlMaxNumberOfLine = findPreference("tumnoc");
        this.cbAdditionalFileTypesInSniffer = findPreference(SETTINGS_ADDITIONAL_FILE_TYPES_IN_SNIFFER);
        this.webpageSaveFolder = findPreference("wbpsf");
        ESwitchPreference eSwitchPreference16 = (ESwitchPreference) findPreference("dstodb");
        ESwitchPreference eSwitchPreference17 = (ESwitchPreference) findPreference("pjstoap");
        findPreference("eodpus").setOnPreferenceChangeListener(this);
        findPreference("uwtaffsp").setOnPreferenceChangeListener(this);
        eSwitchPreference9.setDefaultValue(Boolean.valueOf(d43.m4567(getActivity()).f11189));
        this.renderingmode.setOnPreferenceClickListener(this);
        this.textEncoding.setOnPreferenceClickListener(this);
        this.drmProtectionHandle.setOnPreferenceClickListener(this);
        this.urlcontent.setOnPreferenceClickListener(this);
        this.showMessageXBlocked.setOnPreferenceClickListener(this);
        eSwitchPreference.f17777 = this;
        eSwitchPreference2.f17777 = this;
        eSwitchPreference3.f17777 = this;
        eSwitchPreference4.f17777 = this;
        eSwitchPreference5.f17777 = this;
        this.popupHandling.setOnPreferenceChangeListener(this);
        this.bottomSheetBottomMargin.setOnPreferenceClickListener(this);
        this.bottomSheetBottomMargin.setSummary(getString(R.string.value_x_dp, Integer.valueOf(Math.max(0, d43.m4567(getActivity()).f11387))));
        eSwitchPreference6.f17777 = this;
        eSwitchPreference7.f17777 = this;
        eSwitchPreference8.f17777 = this;
        eSwitchPreference9.f17777 = this;
        this.cbAdditionalFileTypesInSniffer.setOnPreferenceClickListener(this);
        eSwitchPreference10.f17777 = this;
        EEditTextPreference eEditTextPreference = this.tabClosedSnackbarDurationMs;
        if (eEditTextPreference != null) {
            eEditTextPreference.f17752 = getString(R.string.tab_closed_snackbar_duration_hint, 1000);
            this.tabClosedSnackbarDurationMs.setOnPreferenceChangeListener(this);
            updateTabClosedSnackbarDurationSummary();
        }
        eSwitchPreference11.f17777 = this;
        this.targetUrlMaxNumberOfLine.setOnPreferenceChangeListener(this);
        this.webpageSaveFolder.setOnPreferenceClickListener(this);
        if (rz0.m9014("SAFE_BROWSING_ENABLE")) {
            eSwitchPreference12.f17777 = this;
        } else {
            eSwitchPreference12.setEnabled(false);
            eSwitchPreference12.setSummary(R.string.safe_browsing_not_supported_update_webview_provider);
        }
        eSwitchPreference13.f17777 = this;
        eSwitchPreference14.f17777 = this;
        eSwitchPreference16.f17777 = this;
        eSwitchPreference17.f17777 = this;
        eSwitchPreference15.f17777 = this;
        Preference findPreference = findPreference(NAVIGATION_GESTURE_OVERRIDE);
        if (findPreference != null) {
            findPreference.setSummary(rz0.m9002(getActivity()));
            findPreference.setOnPreferenceClickListener(this);
        }
        findPreference(SET_WEBSITE_DOMAIN_TO_APP_MAPPING).setOnPreferenceClickListener(this);
        int i5 = d43.m4567(getActivity()).f11133;
        EListPreference eListPreference = this.popupHandling;
        if (i5 == 1) {
            i2 = R.string.popup_blocker_option_1;
        } else if (i5 == 2) {
            i2 = R.string.popup_blocker_option_2;
        } else if (i5 == 3) {
            i2 = R.string.popup_blocker_option_3;
        } else if (i5 == 4) {
            i2 = R.string.popup_blocker_option_4;
        } else {
            if (i5 != 5) {
                string = getString(R.string.agent_default);
                eListPreference.setSummary(string);
                i3 = d43.m4567(getActivity()).f11225;
                if (i3 != 0) {
                    preference = this.renderingmode;
                    i4 = R.string.name_normal;
                } else if (i3 == 1) {
                    preference = this.renderingmode;
                    i4 = R.string.name_inverted;
                } else if (i3 == 2) {
                    preference = this.renderingmode;
                    i4 = R.string.name_grayscale;
                } else {
                    if (i3 != 3) {
                        if (i3 == 4) {
                            preference = this.renderingmode;
                            i4 = R.string.name_increase_contrast;
                        }
                        setShowMessageXBlockedTitle(d43.m4567(getActivity()).f10959);
                        this.cbAdditionalFileTypesInSniffer.setSummary(d43.m4567(getActivity()).m7850(getActivity(), getString(R.string.file_extension), getString(R.string.content_type_mime_type), getString(R.string.ignore), getString(R.string.capture)));
                        this.targetUrlMaxNumberOfLine.setSummary(d43.m4567(getActivity()).f11380 > 0 ? getString(R.string.n_characters, Integer.valueOf(d43.m4567(getActivity()).f11380)) : getString(R.string.all));
                        this.webpageSaveFolder.setSummary(d43.m4429(d43.m4567(getActivity()).f11375, getString(R.string.agent_default)));
                        this.textEncoding.setSummary(d43.m4429(d43.m4567(getActivity()).f11242, "UTF-8"));
                        this.urlcontent.setSummary(this.mUrlOptions[d43.m4567(getActivity()).f11237]);
                        this.drmProtectionHandle.setSummary(this.mDrmProtectionHandleOptions[d43.m4567(getActivity()).f11240]);
                        eSwitchPreference.m10718(d43.m4567(getActivity()).f11155);
                        eSwitchPreference2.m10718(d43.m4567(getActivity()).f11147);
                        eSwitchPreference3.m10718(d43.m4567(getActivity()).f11153);
                        eSwitchPreference4.m10718(d43.m4567(getActivity()).f11156);
                        eSwitchPreference6.m10718(d43.m4567(getActivity()).f11213);
                        eSwitchPreference7.m10718(d43.m4567(getActivity()).f11210);
                        eSwitchPreference8.m10718(d43.m4567(getActivity()).f11202);
                        eSwitchPreference13.m10718(d43.m4567(getActivity()).f11381);
                        eSwitchPreference14.m10718(d43.m4567(getActivity()).f10930);
                    }
                    preference = this.renderingmode;
                    i4 = R.string.name_inverted_grayscale;
                }
                preference.setSummary(getString(i4));
                setShowMessageXBlockedTitle(d43.m4567(getActivity()).f10959);
                this.cbAdditionalFileTypesInSniffer.setSummary(d43.m4567(getActivity()).m7850(getActivity(), getString(R.string.file_extension), getString(R.string.content_type_mime_type), getString(R.string.ignore), getString(R.string.capture)));
                this.targetUrlMaxNumberOfLine.setSummary(d43.m4567(getActivity()).f11380 > 0 ? getString(R.string.n_characters, Integer.valueOf(d43.m4567(getActivity()).f11380)) : getString(R.string.all));
                this.webpageSaveFolder.setSummary(d43.m4429(d43.m4567(getActivity()).f11375, getString(R.string.agent_default)));
                this.textEncoding.setSummary(d43.m4429(d43.m4567(getActivity()).f11242, "UTF-8"));
                this.urlcontent.setSummary(this.mUrlOptions[d43.m4567(getActivity()).f11237]);
                this.drmProtectionHandle.setSummary(this.mDrmProtectionHandleOptions[d43.m4567(getActivity()).f11240]);
                eSwitchPreference.m10718(d43.m4567(getActivity()).f11155);
                eSwitchPreference2.m10718(d43.m4567(getActivity()).f11147);
                eSwitchPreference3.m10718(d43.m4567(getActivity()).f11153);
                eSwitchPreference4.m10718(d43.m4567(getActivity()).f11156);
                eSwitchPreference6.m10718(d43.m4567(getActivity()).f11213);
                eSwitchPreference7.m10718(d43.m4567(getActivity()).f11210);
                eSwitchPreference8.m10718(d43.m4567(getActivity()).f11202);
                eSwitchPreference13.m10718(d43.m4567(getActivity()).f11381);
                eSwitchPreference14.m10718(d43.m4567(getActivity()).f10930);
            }
            i2 = R.string.popup_blocker_option_5;
        }
        string = getString(i2);
        eListPreference.setSummary(string);
        i3 = d43.m4567(getActivity()).f11225;
        if (i3 != 0) {
        }
        preference.setSummary(getString(i4));
        setShowMessageXBlockedTitle(d43.m4567(getActivity()).f10959);
        this.cbAdditionalFileTypesInSniffer.setSummary(d43.m4567(getActivity()).m7850(getActivity(), getString(R.string.file_extension), getString(R.string.content_type_mime_type), getString(R.string.ignore), getString(R.string.capture)));
        this.targetUrlMaxNumberOfLine.setSummary(d43.m4567(getActivity()).f11380 > 0 ? getString(R.string.n_characters, Integer.valueOf(d43.m4567(getActivity()).f11380)) : getString(R.string.all));
        this.webpageSaveFolder.setSummary(d43.m4429(d43.m4567(getActivity()).f11375, getString(R.string.agent_default)));
        this.textEncoding.setSummary(d43.m4429(d43.m4567(getActivity()).f11242, "UTF-8"));
        this.urlcontent.setSummary(this.mUrlOptions[d43.m4567(getActivity()).f11237]);
        this.drmProtectionHandle.setSummary(this.mDrmProtectionHandleOptions[d43.m4567(getActivity()).f11240]);
        eSwitchPreference.m10718(d43.m4567(getActivity()).f11155);
        eSwitchPreference2.m10718(d43.m4567(getActivity()).f11147);
        eSwitchPreference3.m10718(d43.m4567(getActivity()).f11153);
        eSwitchPreference4.m10718(d43.m4567(getActivity()).f11156);
        eSwitchPreference6.m10718(d43.m4567(getActivity()).f11213);
        eSwitchPreference7.m10718(d43.m4567(getActivity()).f11210);
        eSwitchPreference8.m10718(d43.m4567(getActivity()).f11202);
        eSwitchPreference13.m10718(d43.m4567(getActivity()).f11381);
        eSwitchPreference14.m10718(d43.m4567(getActivity()).f10930);
    }

    public static /* synthetic */ void lambda$additionalFileTypesInSnifferPicker$5(EditText editText, EditText editText2, CompoundButton compoundButton, boolean z) {
        boolean z2 = !z;
        editText.setEnabled(z2);
        editText2.setEnabled(z2);
    }

    public static /* synthetic */ void lambda$additionalFileTypesInSnifferPicker$6(EditText editText, EditText editText2, mi1 mi1Var, m30 m30Var) {
        editText.setText("");
        editText2.setText("");
    }

    public void lambda$additionalFileTypesInSnifferPicker$8(EditText editText, EditText editText2, ESwitch eSwitch, mi1 mi1Var, m30 m30Var) {
        ox0 m4567 = d43.m4567(getActivity());
        String trim = editText.getText().toString().trim();
        Locale locale = Locale.ROOT;
        String lowerCase = trim.toLowerCase(locale);
        d43.m4207(lowerCase, m4567.f11244);
        d43.m4566(d43.f4112).m7590("sn_file_ext", lowerCase);
        ox0 m45672 = d43.m4567(getActivity());
        String lowerCase2 = editText2.getText().toString().trim().toLowerCase(locale);
        d43.m4207(lowerCase2, m45672.f11245);
        d43.m4566(d43.f4112).m7590("sn_content_type", lowerCase2);
        ox0 m45673 = d43.m4567(getActivity());
        boolean isChecked = eSwitch.isChecked();
        m45673.f11243 = isChecked;
        d43.m4566(d43.f4112).m7591("disable_custom_sniffing", isChecked);
        this.cbAdditionalFileTypesInSniffer.setSummary(d43.m4567(getActivity()).m7850(getActivity(), getString(R.string.file_extension), getString(R.string.content_type_mime_type), getString(R.string.ignore), getString(R.string.capture)));
        mi1Var.dismiss();
    }

    public boolean lambda$drmProtectionHandlePicker$11(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        ox0 m4567 = d43.m4567(getActivity());
        m4567.f11240 = i2;
        d43.m4566(d43.f4112).m7594(m4567.f11240, SETTINGS_DRM_PROTECTION_HANDLE);
        CharSequence[] charSequenceArr = this.mDrmProtectionHandleOptions;
        if (i2 >= charSequenceArr.length) {
            return false;
        }
        this.drmProtectionHandle.setSummary(charSequenceArr[i2]);
        return false;
    }

    public static /* synthetic */ void lambda$onPreferenceClick$0(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$onPreferenceClick$2(Preference preference, mi1 mi1Var, m30 m30Var) {
        int m4499 = d43.m4499(-1, mi1Var.f9660.getText());
        if (m4499 < 0) {
            mi1Var.f9660.setError(getString(R.string.invalid_number));
            return;
        }
        d43.m4567(this.mActivity).f11387 = m4499;
        d43.m4566(d43.f4112).m7594(m4499, "bsbm");
        preference.setSummary(getString(R.string.value_x_dp, Integer.valueOf(m4499)));
        mi1Var.dismiss();
    }

    public /* synthetic */ void lambda$onPreferenceClick$3(Preference preference) {
        preference.setSummary(rz0.m9002(getActivity()));
    }

    public boolean lambda$openShowMessageXBlockedPicker$4(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        HashSet hashSet;
        ox0 m4567 = d43.m4567(getActivity());
        if (numArr == null) {
            hashSet = null;
        } else {
            m4567.getClass();
            hashSet = new HashSet(Arrays.asList(numArr));
        }
        m4567.f10959 = hashSet;
        nx0 m4566 = d43.m4566(d43.f4112);
        HashSet hashSet2 = m4567.f10959;
        m4566.m7590("smbpndetc", hashSet2 == null ? "" : TextUtils.join(",", hashSet2));
        setShowMessageXBlockedTitle(d43.m4567(getActivity()).f10959);
        return false;
    }

    public boolean lambda$renderPicker$9(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        Preference preference;
        int i3;
        ox0 m4567 = d43.m4567(getActivity());
        m4567.f11225 = i2;
        d43.m4566(d43.f4112).m7594(m4567.f11225, SETTINGS_RENDERINGMODE);
        if (i2 == 0) {
            preference = this.renderingmode;
            i3 = R.string.name_normal;
        } else if (i2 == 1) {
            preference = this.renderingmode;
            i3 = R.string.name_inverted;
        } else if (i2 == 2) {
            preference = this.renderingmode;
            i3 = R.string.name_grayscale;
        } else if (i2 == 3) {
            preference = this.renderingmode;
            i3 = R.string.name_inverted_grayscale;
        } else {
            if (i2 != 4) {
                return false;
            }
            preference = this.renderingmode;
            i3 = R.string.name_increase_contrast;
        }
        preference.setSummary(getString(i3));
        return false;
    }

    public boolean lambda$textEncodingPicker$10(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        ox0 m4567 = d43.m4567(getActivity());
        String[] strArr = bd3.f3194;
        m4567.f11242 = strArr[i2];
        d43.m4566(d43.f4112).m7590(SETTINGS_TEXTENCODING, m4567.f11242);
        this.textEncoding.setSummary(strArr[i2]);
        return false;
    }

    public boolean lambda$urlBoxPicker$12(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        ox0 m4567 = d43.m4567(getActivity());
        m4567.f11237 = i2;
        d43.m4566(d43.f4112).m7594(m4567.f11237, SETTINGS_URLCONTENT);
        CharSequence[] charSequenceArr = this.mUrlOptions;
        if (i2 >= charSequenceArr.length) {
            return false;
        }
        this.urlcontent.setSummary(charSequenceArr[i2]);
        return false;
    }

    private void openShowMessageXBlockedPicker() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.show_message_when_blocked_x, ""));
        HashSet hashSet = d43.m4567(getActivity()).f10959;
        ei1Var.items(this.mShowMessageXBlockedOptions).itemsCallbackMultiChoice(hashSet == null ? new Integer[]{0, 1, 2, 3, 4, 5, 6, 7} : (Integer[]) hashSet.toArray(new Integer[0]), new y4(this, 1));
        ei1Var.positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    private void renderPicker() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.rendering_mode));
        ei1Var.items(this.mActivity.getString(R.string.name_normal), this.mActivity.getString(R.string.name_inverted), this.mActivity.getString(R.string.name_grayscale), this.mActivity.getString(R.string.name_inverted_grayscale), this.mActivity.getString(R.string.name_increase_contrast)).itemsCallbackSingleChoice(d43.m4567(getActivity()).f11225, new y4(this, 0));
        ei1Var.positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    private void setShowMessageXBlockedTitle(Set<Integer> set) {
        StringBuilder sb = new StringBuilder();
        if (set == null) {
            set = new HashSet<>(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7));
        }
        if (set.size() > 0) {
            for (Integer num : set) {
                if (num.intValue() >= 0 && num.intValue() < this.mShowMessageXBlockedOptions.length) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.mShowMessageXBlockedOptions[num.intValue()]);
                }
            }
        } else {
            sb.append("N/A");
        }
        this.showMessageXBlocked.setTitle(d43.m4451(getActivity(), R.string.show_message_when_blocked_x, sb.toString()));
    }

    private void textEncodingPicker() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.text_encoding));
        String[] strArr = bd3.f3194;
        ei1Var.items(strArr).itemsCallbackSingleChoice(Arrays.asList(strArr).indexOf(d43.m4429(d43.m4567(getActivity()).f11242, "UTF-8")), new y4(this, 3));
        ei1Var.positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    private void updateTabClosedSnackbarDurationSummary() {
        EEditTextPreference eEditTextPreference = this.tabClosedSnackbarDurationMs;
        if (eEditTextPreference != null) {
            eEditTextPreference.setSummary(getString(R.string.tab_closed_snackbar_duration_summary, Integer.valueOf(d43.m4567(this.mActivity).f11343)));
        }
    }

    private void urlBoxPicker() {
        ei1 ei1Var = new ei1(this.mActivity);
        ei1Var.title(getString(R.string.url_contents));
        ei1Var.items(this.mUrlOptions).itemsCallbackSingleChoice(d43.m4567(getActivity()).f11237, new y4(this, 4));
        ei1Var.positiveText(getString(R.string.action_ok));
        ei1Var.show();
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment
    public String getTAG() {
        return AdvancedSettingsFragment.class.getName();
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 140 && i3 == -1) {
            String stringExtra = intent == null ? null : intent.getStringExtra("result");
            if (stringExtra != null) {
                stringExtra = stringExtra.trim();
            }
            if (d43.m4749(stringExtra)) {
                return;
            }
            d43.m4567(getActivity()).f11375 = stringExtra;
            d43.m4566(d43.f4112).m7590("wbpsf", stringExtra);
            this.webpageSaveFolder.setSummary(d43.m4429(d43.m4567(getActivity()).f11375, getString(R.string.agent_default)));
        }
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.preference_advanced_q);
        this.mActivity = getActivity();
        initPrefs();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x000c. Please report as an issue. */
    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        String key;
        Preference preference2;
        String string;
        if (obj == null) {
            return true;
        }
        try {
            key = preference.getKey();
        } catch (Throwable unused) {
        }
        switch (key.hashCode()) {
            case -1950588136:
                if (key.equals(POPUP_HANDLING)) {
                    int parseInt = Integer.parseInt(obj.toString());
                    d43.m4567(getActivity()).f11133 = parseInt;
                    if (parseInt == 1) {
                        preference2 = this.popupHandling;
                        string = getString(R.string.popup_blocker_option_1);
                    } else if (parseInt == 2) {
                        preference2 = this.popupHandling;
                        string = getString(R.string.popup_blocker_option_2);
                    } else {
                        if (parseInt != 3) {
                            this.popupHandling.setSummary(parseInt != 4 ? parseInt != 5 ? getString(R.string.agent_default) : getString(R.string.popup_blocker_option_5) : getString(R.string.popup_blocker_option_4));
                            return true;
                        }
                        preference2 = this.popupHandling;
                        string = getString(R.string.popup_blocker_option_3);
                    }
                    preference2.setSummary(string);
                    return true;
                }
                return false;
            case -1816445017:
                if (key.equals(DOWNLOAD_LINK_CAPTURE_CLOSE_TAB)) {
                    d43.m4567(getActivity()).f11147 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case -1322281656:
                if (key.equals("dstodb")) {
                    d43.m4567(getActivity()).f10964 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case -1297821740:
                if (key.equals("eodpus")) {
                    d43.m4567(getActivity()).f11376 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case -931384836:
                if (key.equals(SETTINGS_COOKIESINKOGNITO)) {
                    d43.m4567(getActivity()).f11210 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case -909503353:
                if (key.equals("sasicf")) {
                    d43.m4567(getActivity()).f10930 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case -862577354:
                if (key.equals("tumnoc")) {
                    d43.m4567(getActivity()).f11380 = d43.m4499(0, obj);
                    preference2 = this.targetUrlMaxNumberOfLine;
                    string = d43.m4567(getActivity()).f11380 > 0 ? getString(R.string.n_characters, Integer.valueOf(d43.m4567(getActivity()).f11380)) : getString(R.string.all);
                    preference2.setSummary(string);
                    return true;
                }
                return false;
            case -597161940:
                if (key.equals("uwtaffsp")) {
                    d43.m4567(getActivity()).f10973 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case -534342365:
                if (key.equals("pjstoap")) {
                    d43.m4567(getActivity()).f10965 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case -338770514:
                if (key.equals(INCOGNITO_DEFAULT)) {
                    d43.m4567(getActivity()).f11156 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 92664684:
                if (key.equals("adibh")) {
                    d43.m4567(getActivity()).f11328 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 109656160:
                if (key.equals(SHOW_PAGE_TITLE_CAPTURED_LIST)) {
                    d43.m4567(getActivity()).f11382 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 109776689:
                if (key.equals(SHOW_TARGET_URL_IN_POPUP_MESSAGE)) {
                    d43.m4567(getActivity()).f11365 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 112932171:
                if (key.equals(WEBVIEW_SAFE_BROWSING_ENABLED)) {
                    d43.m4567(getActivity()).f11389 = ((Boolean) obj).booleanValue();
                    rz0.m9086(getActivity(), new SafeBrowsingChangeEvent(d43.m4567(getActivity()).f11389));
                    return true;
                }
                return false;
            case 202060697:
                if (key.equals(SETTINGS_ENABLECOOKIES)) {
                    d43.m4567(getActivity()).f11213 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 400418625:
                if (key.equals(CAPTURE_PAGE_TITLE)) {
                    d43.m4567(getActivity()).f11005 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 821347136:
                if (key.equals("tab_closed_snackbar_duration_ms")) {
                    ox0 m4567 = d43.m4567(getActivity());
                    int m4499 = d43.m4499(4000, obj.toString());
                    m4567.getClass();
                    m4567.f11343 = Math.max(m4499, 1000);
                    EEditTextPreference eEditTextPreference = this.tabClosedSnackbarDurationMs;
                    if (eEditTextPreference != null) {
                        eEditTextPreference.setText(String.valueOf(d43.m4567(getActivity()).f11343));
                    }
                    updateTabClosedSnackbarDurationSummary();
                }
                return false;
            case 1023232838:
                if (key.equals(ASK_NEW_TABS_OPEN)) {
                    d43.m4567(getActivity()).f11155 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 1302881915:
                if (key.equals(OPEN_NEW_TABS_BACKGROUND)) {
                    d43.m4567(getActivity()).f11153 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 1390086104:
                if (key.equals(SHOW_TAB_CLOSED)) {
                    d43.m4567(getActivity()).f11345 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 1648984719:
                if (key.equals(SETTINGS_RESTORETABS)) {
                    d43.m4567(getActivity()).f11202 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 1692290840:
                if (key.equals(SETTINGS_ENABLE_SELECTION_COPY_PASTE)) {
                    d43.m4567(getActivity()).f11189 = ((Boolean) obj).booleanValue();
                    return true;
                }
                return false;
            case 1872133162:
                if (key.equals("webview_debugging_enabled")) {
                    d43.m4567(getActivity()).f11381 = ((Boolean) obj).booleanValue();
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    LinkedHashMap linkedHashMap = rz0.O;
                    try {
                        WebView.setWebContentsDebuggingEnabled(booleanValue);
                        return true;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return true;
                    }
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x007e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        char c;
        ei1 onPositive;
        String key = preference.getKey();
        key.getClass();
        switch (key.hashCode()) {
            case -1727184010:
                if (key.equals(SETTINGS_RENDERINGMODE)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1434626182:
                if (key.equals(SETTINGS_DRM_PROTECTION_HANDLE)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -996641814:
                if (key.equals(SETTINGS_URLCONTENT)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -618887946:
                if (key.equals("smbpndetc")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -228477617:
                if (key.equals(SET_WEBSITE_DOMAIN_TO_APP_MAPPING)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3033180:
                if (key.equals("bsbm")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 72653861:
                if (key.equals(SETTINGS_TEXTENCODING)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 112929816:
                if (key.equals("wbpsf")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 379622814:
                if (key.equals(NAVIGATION_GESTURE_OVERRIDE)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 2041859218:
                if (key.equals(SETTINGS_ADDITIONAL_FILE_TYPES_IN_SNIFFER)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                renderPicker();
                return true;
            case 1:
                drmProtectionHandlePicker();
                return true;
            case 2:
                urlBoxPicker();
                return true;
            case 3:
                openShowMessageXBlockedPicker();
                return true;
            case 4:
                startActivity(new Intent(getActivity(), (Class<?>) UrlToAppMappingActivity.class));
                return true;
            case 5:
                onPositive = new ei1(this.mActivity).title(R.string.set_bottom_margin_dp).autoDismiss(false).canceledOnTouchOutside(false).inputType(2).input((CharSequence) "0", (CharSequence) String.valueOf(Math.max(0, d43.m4567(this.mActivity).f11387)), false, (hi1) new z0(29)).negativeText(R.string.action_cancel).positiveText(R.string.action_set).onNegative(new c5(0)).onPositive(new s4(1, this, preference));
                onPositive.show();
                return true;
            case 6:
                textEncodingPicker();
                return true;
            case 7:
                startActivityForResult(new Intent(getActivity(), (Class<?>) FolderPicker.class).putExtra("type", 140), 140);
                return true;
            case '\b':
                Activity activity = getActivity();
                z4 z4Var = new z4(0, this, preference);
                Set set = idm.internet.download.manager.a.f18045;
                View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_navigation_gesture_override, (ViewGroup) null);
                ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.left_top_to_bottom);
                ESwitch eSwitch2 = (ESwitch) inflate.findViewById(R.id.right_top_to_bottom);
                MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.left_height_dp);
                MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.right_height_dp);
                Object obj = new Object();
                materialEditText.setFilters(new InputFilter[]{obj});
                materialEditText2.setFilters(new InputFilter[]{obj});
                eSwitch.setChecked(d43.m4567(activity).f11341);
                materialEditText.setText(d43.m4567(activity).f11344 > 0 ? String.valueOf(d43.m4567(activity).f11344) : null);
                eSwitch2.setChecked(d43.m4567(activity).f11342);
                materialEditText2.setText(d43.m4567(activity).f11340 > 0 ? String.valueOf(d43.m4567(activity).f11340) : null);
                onPositive = new ei1(activity).title(R.string.override_system_navigation_gesture).canceledOnTouchOutside(false).negativeText(R.string.action_cancel).positiveText(R.string.action_save).neutralText(R.string.reset).customView(inflate, true).onPositive(new ti(activity, eSwitch, materialEditText, eSwitch2, materialEditText2, z4Var, 3)).onNeutral(new s4(16, activity, z4Var));
                onPositive.show();
                return true;
            case '\t':
                additionalFileTypesInSnifferPicker();
                return true;
            default:
                return false;
        }
    }
}
