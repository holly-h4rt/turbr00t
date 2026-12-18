package i;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nx0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Object f10423;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f10424;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f10425 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f10426;

    public /* synthetic */ nx0() {
    }

    public nx0(int i2, Pattern pattern, boolean z) {
        this.f10424 = i2;
        this.f10423 = pattern;
        this.f10426 = z;
    }

    public nx0(byte[] bArr, int i2) {
        this.f10423 = bArr;
        this.f10424 = i2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static HashMap m7589() {
        HashMap hashMap = new HashMap();
        hashMap.put("enableflash", "cb_flash");
        hashMap.put("blockimages", "cb_images");
        hashMap.put("cache", "clear_cache_exit");
        hashMap.put("cookies", "allow_cookies");
        hashMap.put("fullscreen", "fullscreen");
        hashMap.put("hidestatus", "fullScreenOption");
        hashMap.put("home", "home");
        hashMap.put("incognitocookies", "incognito_cookies");
        hashMap.put("java", "cb_javascript");
        hashMap.put("overviewmode", "overViewMode");
        hashMap.put("newwindows", "allow_new_window");
        hashMap.put("restoreclosed", "restore_tabs");
        hashMap.put("passwords", "password");
        hashMap.put("search", "search");
        hashMap.put("searchurl", "searchurl");
        hashMap.put("textreflow", "text_reflow");
        hashMap.put("textsize", "text_size");
        hashMap.put("wideviewport", "wideViewPort");
        hashMap.put("agentchoose", "agent");
        hashMap.put("userAgentString", "userAgentString");
        hashMap.put("clearHistoryExit", "clear_history_exit");
        hashMap.put("clearCookiesExit", "clear_cookies_exit");
        hashMap.put("renderMode", "rendering_mode");
        hashMap.put("thirdParty", "third_party");
        hashMap.put("colorMode", "cb_colormode");
        hashMap.put("urlContent", "url_contents");
        hashMap.put("invertColors", "invertColors");
        hashMap.put("readingTextSize", "readingTextSize");
        hashMap.put("textEncoding", "text_encoding");
        hashMap.put("clearWebStorageExit", "clear_webstorage_exit");
        hashMap.put("doNotTrack", "do_not_track");
        hashMap.put("removeIdentifyingHeaders", "remove_identifying_headers");
        hashMap.put("swapBookmarksAndTabs", "cb_swapdrawers");
        hashMap.put("searchSuggestions", "suggestions_choice");
        return hashMap;
    }

    public String toString() {
        if (this.f10425 != 0) {
            return super.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("nx0(@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append("){name=");
        return vs1.m9757(sb, (String) ((p7) this.f10423).f11547, "}");
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean m7590(String str, String str2) {
        if (!m7604()) {
            return false;
        }
        toString();
        return m7592(str2, str);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean m7591(String str, boolean z) {
        if (!m7604()) {
            return false;
        }
        toString();
        return m7592(Boolean.valueOf(z), str);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean m7592(Object obj, String str) {
        Context context;
        p7 p7Var = (p7) this.f10423;
        if (TextUtils.isEmpty(str)) {
            jk.m6316("Preference key value cannot be empty.");
            return false;
        }
        if (!p7Var.m8094(str, null, obj)) {
            return false;
        }
        if ("idm_pref_smart_download".equals(str) && ((Context) p7Var.f11549) != null) {
            try {
                String valueOf = String.valueOf(obj);
                if ("true".equalsIgnoreCase(valueOf) || "false".equalsIgnoreCase(valueOf)) {
                    PreferenceManager.getDefaultSharedPreferences((Context) p7Var.f11549).edit().putBoolean(str, Boolean.parseBoolean(valueOf)).apply();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if ("app_icon".equals(str) && (context = (Context) p7Var.f11549) != null) {
            try {
                context.getSharedPreferences("app_icon_copy", 0).edit().putInt(str, Integer.parseInt(String.valueOf(obj))).apply();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return true;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m7593(int i2) {
        p7 p7Var = (p7) this.f10423;
        if (i2 < 2) {
            try {
                Map<String, ?> all = ((Context) p7Var.f11549).getSharedPreferences("settings", 0).getAll();
                if (all != null) {
                    ArrayList arrayList = new ArrayList();
                    HashMap m7589 = m7589();
                    try {
                        for (String str : all.keySet()) {
                            arrayList.add(new de2((Context) p7Var.f11549, "settings", str, m7589.containsKey(str) ? (String) m7589.get(str) : str));
                        }
                    } catch (Throwable unused) {
                    }
                    m7589.clear();
                    m7602((de2[]) arrayList.toArray(new de2[0]));
                    arrayList.clear();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean m7594(int i2, String str) {
        if (!m7604()) {
            return false;
        }
        toString();
        return m7592(Integer.valueOf(i2), str);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public void m7595() {
        HashMap hashMap;
        String str;
        String str2;
        String str3;
        String str4 = "idm_pref_customize_progress_bar";
        p7 p7Var = (p7) this.f10423;
        try {
            p7Var.getClass();
            ArrayList arrayList = new ArrayList();
            HashMap m7589 = m7589();
            try {
                str = "idm_pref_show_file_types_filter";
                try {
                    Map<String, ?> all = ((Context) p7Var.f11549).getSharedPreferences("settings", 0).getAll();
                    if (all != null) {
                        Iterator<String> it = all.keySet().iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            if (m7589.containsKey(next)) {
                                hashMap = m7589;
                                str3 = (String) m7589.get(next);
                            } else {
                                hashMap = m7589;
                                str3 = next;
                            }
                            Iterator<String> it2 = it;
                            try {
                                str2 = str4;
                                try {
                                    arrayList.add(new de2((Context) p7Var.f11549, "settings", next, str3));
                                    m7589 = hashMap;
                                    it = it2;
                                    str4 = str2;
                                } catch (Throwable unused) {
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
                hashMap = m7589;
            } catch (Throwable unused4) {
                hashMap = m7589;
                str = "idm_pref_show_file_types_filter";
            }
            str2 = str4;
            String str5 = ((Context) p7Var.f11549).getPackageName() + "_preferences";
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_theme", "idm_pref_theme"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_language", "idm_pref_language"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_smart_download", "idm_pref_smart_download"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_smart_download_all", "idm_pref_smart_download_all"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_auto_open_webpage_browser", "idm_pref_auto_open_webpage_browser"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_disable_cataloguing", "idm_pref_disable_cataloguing"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "download_folder", "download_folder_new"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "internal_card_path", "internal_card_path"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "external_card_path", "external_card_path"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_wifi", "idm_pref_wifi"));
            String str6 = str2;
            arrayList.add(new de2((Context) p7Var.f11549, str5, str6, str6));
            String str7 = str;
            arrayList.add(new de2((Context) p7Var.f11549, str5, str7, str7));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_show_time_filter", "idm_pref_show_time_filter"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_show_multi_part", "idm_pref_show_multi_part"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_vibrate", "idm_pref_vibrate"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_sound", "idm_pref_sound"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_sound_ringtone", "idm_pref_sound_ringtone"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_notifications", "idm_pref_notifications"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_show_progressbar_notification", "idm_pref_show_progressbar_notification"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_clear_notifications", "idm_pref_clear_notifications"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_disable_toast_download_added_started", "idm_pref_disable_toast_download_added_started"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_combine_notifications", "idm_pref_combine_notifications"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_combine_notifications_show_detailed", "idm_pref_combine_notifications_show_detailed"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_show_toast_error", "idm_pref_show_toast_error"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_show_toast_complete", "idm_pref_show_toast_complete"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_retry", "idm_pref_retry"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_retry_count", "idm_pref_retry_count"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_retry_interval", "idm_pref_retry_interval"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_proxy", "idm_pref_proxy"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_proxy_type", "idm_pref_proxy_type"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_proxy_host", "idm_pref_proxy_host"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_proxy_port", "idm_pref_proxy_port"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_proxy_user", "idm_pref_proxy_user"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_proxy_pass", "idm_pref_proxy_pass"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_download_count", "idm_pref_download_count"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_download_part", "idm_pref_download_part"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_speed_limiter", "idm_pref_speed_limiter"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_timeout", "idm_pref_timeout"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_speed_limit", "idm_pref_speed_limit"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_use_media_provider", "idm_pref_use_media_provider"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_wifi_lock", "idm_pref_wifi_lock"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_create_empty_file", "idm_pref_create_empty_file"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_hide_vpn_message", "idm_pref_hide_vpn_message"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_user_agent", "idm_pref_user_agent"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "idm_pref_user_agent_index", "idm_pref_user_agent_index"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "theme_custom_dark_colors", "theme_custom_dark_colors"));
            arrayList.add(new de2((Context) p7Var.f11549, str5, "theme_custom_light_colors", "theme_custom_light_colors"));
            hashMap.clear();
            m7602((de2[]) arrayList.toArray(new de2[0]));
            arrayList.clear();
            try {
                HashMap m7383 = t80.m9252().m9257().m7383();
                HashMap hashMap2 = new HashMap();
                for (Map.Entry entry : m7383.entrySet()) {
                    try {
                        String m6954 = lx0.m6954((Context) p7Var.f11549, Uri.parse((String) entry.getValue()), true);
                        if (!d43.m4749(m6954)) {
                            hashMap2.put((String) entry.getKey(), m6954);
                        }
                    } catch (Throwable unused5) {
                    }
                }
                t80.m9252().m9257().m7429(hashMap2);
            } catch (Throwable unused6) {
            }
        } catch (Throwable unused7) {
            p7Var.getClass();
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public void m7596(int i2, int i3) {
        throw new IllegalStateException("Can't downgrade " + this + " from version " + i2 + " to " + i3);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean m7597(String str, float f) {
        if (!m7604()) {
            return false;
        }
        toString();
        return m7592(Float.valueOf(f), str);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean m7598(long j, String str) {
        if (!m7604()) {
            return false;
        }
        toString();
        return m7592(Long.valueOf(j), str);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public long m7599(long j, String str) {
        try {
            String m7603 = m7603(str, "");
            return m7603 != null ? Long.parseLong(m7603) : j;
        } catch (Throwable unused) {
            return j;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int m7600(int i2, String str) {
        try {
            String m7603 = m7603(str, "");
            return m7603 != null ? Integer.parseInt(m7603) : i2;
        } catch (Throwable unused) {
            return i2;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean m7601(String str, String str2) {
        Pattern pattern = (Pattern) this.f10423;
        int i2 = this.f10424;
        if (i2 == 1) {
            return true;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                return pattern.matcher(str).find();
            }
            if (i2 == 4) {
                if (!this.f10426) {
                    return pattern.matcher(str).matches();
                }
                if (str2 != null && pattern.matcher(str2).matches()) {
                    return true;
                }
            }
        } else if (str.startsWith("http://") || str.startsWith("https://") || str.startsWith("ftp://") || str.startsWith("file://")) {
            return true;
        }
        return false;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public void m7602(de2... de2VarArr) {
        ot2 m8106;
        p7 p7Var = (p7) this.f10423;
        for (de2 de2Var : de2VarArr) {
            SharedPreferences sharedPreferences = de2Var.f4397;
            String str = de2Var.f4396;
            if (sharedPreferences.contains(str)) {
                Object obj = de2Var.f4397.getAll().get(str);
                if ((obj instanceof Integer) || (obj instanceof String) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Boolean) || obj == null) {
                    String str2 = de2Var.f4395;
                    p7Var.m8094(str2, str, obj);
                    Objects.toString(obj);
                    toString();
                    Objects.toString(obj);
                    m8106 = p7Var.m8106(str2);
                } else {
                    toString();
                    m8106 = null;
                }
                de2Var.m4814(m8106);
            } else {
                de2Var.toString();
                toString();
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public String m7603(String str, String str2) {
        try {
            ot2 m8106 = ((p7) this.f10423).m8106(str);
            return m8106 != null ? m8106.f10876 : str2;
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean m7604() {
        if (!this.f10426) {
            int i2 = this.f10424;
            synchronized (this) {
                if (i2 < 1) {
                    throw new IllegalArgumentException("Version must be >= 1, was " + i2);
                }
                try {
                    int m8104 = ((p7) this.f10423).m8104();
                    if (m8104 != i2) {
                        if (m8104 == 0) {
                            toString();
                            m7595();
                        } else {
                            if (m8104 > i2) {
                                toString();
                                m7596(m8104, i2);
                                throw null;
                            }
                            toString();
                            m7593(m8104);
                        }
                        ((p7) this.f10423).m8111(i2);
                    }
                    this.f10426 = true;
                } catch (nt2 e) {
                    e.printStackTrace();
                }
            }
        }
        return this.f10426;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean m7605(String str, boolean z) {
        try {
            String m7603 = m7603(str, "");
            if (m7603 == null) {
                return z;
            }
            if (m7603.equalsIgnoreCase("true")) {
                return true;
            }
            if (m7603.equalsIgnoreCase("false")) {
                return false;
            }
            return z;
        } catch (Exception unused) {
            return z;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ArrayList m7606() {
        p7 p7Var = (p7) this.f10423;
        qt2 m9262 = ((t80) p7Var.f11545).m9262();
        m9262.f12514 = 2;
        m9262.f12517 = (String) p7Var.f11547;
        Uri m8697 = m9262.m8697();
        yr0 yr0Var = (yr0) p7Var.f11548;
        yr0Var.getClass();
        try {
            return yr0Var.m10212(m8697);
        } catch (nt2 unused) {
            return new ArrayList();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float m7607(String str, float f) {
        try {
            String m7603 = m7603(str, "");
            return m7603 != null ? Float.parseFloat(m7603) : f;
        } catch (Throwable unused) {
            return f;
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int m7608() {
        int i2 = this.f10424;
        byte[] bArr = (byte[]) this.f10423;
        if (i2 >= bArr.length) {
            return 0;
        }
        byte b = bArr[i2];
        int i3 = b & 255;
        if (!this.f10426) {
            this.f10426 = true;
            return i3 >> 4;
        }
        this.f10426 = false;
        this.f10424 = i2 + 1;
        return b & 15;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public void m7609(String str) {
        if (m7604()) {
            toString();
            p7 p7Var = (p7) this.f10423;
            if (str == null) {
                p7Var.getClass();
                jk.m6316("null is not valid. use clear or wipe to delete all preferences");
                return;
            }
            qt2 m9262 = ((t80) p7Var.f11545).m9262();
            m9262.f12514 = 2;
            m9262.f12517 = (String) p7Var.f11547;
            m9262.f12515 = str;
            Uri m8697 = m9262.m8697();
            yr0 yr0Var = (yr0) p7Var.f11548;
            yr0Var.getClass();
            try {
                yr0Var.f16945.getContentResolver().delete(m8697, null, null);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
