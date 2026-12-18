package acr.browser.lightning.utils;

import android.content.Context;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.RingtonePreference;
import android.text.Html;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.d43;
import i.f30;
import idm.internet.download.manager.ERingtonePreference;
import idm.internet.download.manager.ESwitchPreference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class IPreferenceBinder {
    private static final Preference.OnPreferenceChangeListener sBindPreferenceSummaryToValueListener = new Preference.OnPreferenceChangeListener() { // from class: acr.browser.lightning.utils.IPreferenceBinder.1
        private String getStars(int i2) {
            return i2 <= 0 ? "" : "********";
        }

        @Override // android.preference.Preference.OnPreferenceChangeListener
        public boolean onPreferenceChange(Preference preference, Object obj) {
            int i2;
            String string;
            Context context;
            int i3;
            if (obj != null) {
                String obj2 = obj.toString();
                if (preference instanceof ListPreference) {
                    ListPreference listPreference = (ListPreference) preference;
                    int findIndexOfValue = listPreference.findIndexOfValue(obj2);
                    preference.setSummary(findIndexOfValue >= 0 ? listPreference.getEntries()[findIndexOfValue] : null);
                    try {
                        if (preference.getKey().equals("idm_pref_proxy_type")) {
                            preference.getPreferenceManager().findPreference("idm_pref_proxy_host").setEnabled(findIndexOfValue > 0);
                            preference.getPreferenceManager().findPreference("idm_pref_proxy_port").setEnabled(findIndexOfValue > 0);
                            preference.getPreferenceManager().findPreference("idm_pref_proxy_user").setEnabled(findIndexOfValue > 0);
                            preference.getPreferenceManager().findPreference("idm_pref_proxy_pass").setEnabled(findIndexOfValue > 0);
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        if (preference.getKey().equals("idm_pref_customize_progress_bar")) {
                            int m4499 = d43.m4499(0, obj2);
                            preference.setSummary(m4499 == 4 ? TextUtils.concat(preference.getContext().getString(R.string.display_progress_x, "%% + MB / MB"), " (", d43.m4327(preference.getContext().getString(R.string.fixed)), ")") : m4499 == 3 ? TextUtils.concat(preference.getContext().getString(R.string.display_progress_x, "%% + MB / MB"), " (", d43.m4327(preference.getContext().getString(R.string.dynamic)), ")") : m4499 == 2 ? TextUtils.concat(preference.getContext().getString(R.string.display_progress_1), " (", d43.m4327(preference.getContext().getString(R.string.fixed)), ")") : m4499 == 1 ? TextUtils.concat(preference.getContext().getString(R.string.display_progress_1), " (", d43.m4327(preference.getContext().getString(R.string.dynamic)), ")") : preference.getContext().getString(R.string.display_progress_2));
                            return true;
                        }
                    } catch (Exception unused2) {
                    }
                } else if ((preference instanceof RingtonePreference) || (preference instanceof ERingtonePreference)) {
                    if (TextUtils.isEmpty(obj2)) {
                        i2 = R.string.pref_ringtone_silent;
                    } else if (TextUtils.isEmpty(obj2) || RingtoneManager.getDefaultType(Uri.parse(obj2)) != 2) {
                        Ringtone ringtone = RingtoneManager.getRingtone(preference.getContext(), Uri.parse(obj2));
                        if (ringtone == null) {
                            preference.setSummary((CharSequence) null);
                        } else {
                            preference.setSummary(ringtone.getTitle(preference.getContext()));
                        }
                    } else {
                        i2 = R.string.default_notification_sound;
                    }
                    preference.setSummary(i2);
                } else {
                    if (preference.getKey().equals("idm_pref_delete_links_after_days")) {
                        int m44992 = d43.m4499(-1, obj2);
                        Context context2 = preference.getContext();
                        preference.setSummary(m44992 >= 0 ? Html.fromHtml(context2.getString(R.string.remove_links_after_desc, f30.m5269(m44992, "<b>", "</b>"))) : context2.getString(R.string.action_no));
                        d43.m4567(preference.getContext()).f11142 = m44992;
                        return true;
                    }
                    if (preference.getKey().equals("idm_pref_proxy_pass")) {
                        string = !d43.m4749(obj2) ? getStars(obj2.length()) : "";
                    } else if (preference.getKey().equals("idm_pref_retry_interval") || preference.getKey().equals("idm_pref_timeout")) {
                        Context context3 = preference.getContext();
                        if (d43.m4749(obj2)) {
                            obj2 = "0";
                        }
                        string = context3.getString(R.string.n_seconds, obj2);
                    } else {
                        if (!preference.getKey().equals("idm_pref_retry_count") || d43.m4499(0, obj2) > 0) {
                            if (preference.getKey().equals("dturl")) {
                                if (TextUtils.isEmpty(obj2)) {
                                    obj2 = preference.getContext().getString(R.string.action_no);
                                }
                            } else if (obj instanceof Boolean) {
                                if (((Boolean) obj).booleanValue()) {
                                    context = preference.getContext();
                                    i3 = R.string.action_yes;
                                } else {
                                    string = preference.getContext().getString(R.string.action_no);
                                }
                            }
                            preference.setSummary(obj2);
                        } else {
                            context = preference.getContext();
                            i3 = R.string.unlimited_retries;
                        }
                        string = context.getString(i3);
                    }
                    preference.setSummary(string);
                }
            }
            return true;
        }
    };

    public static void bindPreferenceSummaryToValue(Preference preference) {
        bindPreferenceSummaryToValue(preference, false);
    }

    public static void bindPreferenceSummaryToValue(Preference preference, String str) {
        if (preference != null) {
            Preference.OnPreferenceChangeListener onPreferenceChangeListener = sBindPreferenceSummaryToValueListener;
            preference.setOnPreferenceChangeListener(onPreferenceChangeListener);
            try {
                onPreferenceChangeListener.onPreferenceChange(preference, d43.m4566(preference.getContext()).m7603(preference.getKey(), str));
            } catch (Throwable unused) {
            }
        }
    }

    public static void bindPreferenceSummaryToValue(Preference preference, boolean z) {
        if (preference != null) {
            Preference.OnPreferenceChangeListener onPreferenceChangeListener = sBindPreferenceSummaryToValueListener;
            preference.setOnPreferenceChangeListener(onPreferenceChangeListener);
            onPreferenceChangeListener.onPreferenceChange(preference, preference instanceof ESwitchPreference ? Boolean.valueOf(d43.m4566(preference.getContext()).m7605(preference.getKey(), z)) : d43.m4566(preference.getContext()).m7603(preference.getKey(), ""));
        }
    }
}
