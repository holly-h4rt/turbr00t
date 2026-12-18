package acr.browser.lightning.constant;

import android.content.Context;
import android.text.TextUtils;
import com.google.firebase.messaging.Constants;
import com.turbr00t.idm.R;
import i.d43;
import i.f30;
import i.ox0;
import java.util.Locale;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class StartPageSettingsStore {
    public static final int DEFAULT_NEWS_CACHE_MINUTES = 5;
    private static final int MAX_NEWS_CACHE_MINUTES = 1440;
    private static final int MIN_NEWS_CACHE_MINUTES = 1;
    private static final NewsLanguageOption[] NEWS_LANGUAGE_OPTIONS;
    public static final String NEWS_PROVIDER_BING = "bing";
    public static final String NEWS_PROVIDER_GOOGLE = "google";
    private static final String PREF_KEY = "start_page_settings";
    private static final String[] BING_NEWS_LANGUAGE_OPTIONS = {"ar", "eu", "bn", "bg", "ca", "zh", "hr", "cs", "da", "nl", "en", "et", "fi", "fr", "gl", "de", "gu", "he", "hi", "hu", "is", "it", "ja", "kn", "ko", "lv", "lt", "ms", "ml", "mr", "no", "pl", "pt", "pa", "ro", "ru", "sr", "sk", "sl", "es", "sv", "ta", "te", "th", "tr", "uk", "vi"};
    private static final String[] BING_NEWS_COUNTRY_OPTIONS = {"AR", "AU", "AT", "BE", "BR", "CA", "CL", "DK", "FI", "FR", "DE", "HK", "IN", "ID", "IT", "JP", "KR", "MY", "MX", "NL", "NZ", "NO", "CN", "PL", "PT", "PH", "RU", "SA", "ZA", "ES", "SE", "CH", "TW", "TR", "GB", "US"};
    private static final String[] GOOGLE_NEWS_LOCALE_OPTIONS = {"US:en", "AU:en", "IL:en", "AR:es-419", "BW:en", "CA:en", "ET:en", "GH:en", "IN:en", "ID:en", "IE:en", "KE:en", "LV:en", "MY:en", "NA:en", "NZ:en", "NG:en", "PK:en", "PH:en", "SG:en", "ZA:en", "TZ:en", "UG:en", "GB:en", "ZW:en", "ID:id", "MY:ms", "ES:ca", "CZ:cs", "DE:de", "AT:de", "CH:de", "EE:et", "CL:es-419", "CO:es-419", "CU:es-419", "ES:es", "US:es-419", "MX:es-419", "PE:es-419", "VE:es-419", "BE:fr", "CA:fr", "FR:fr", "MA:fr", "SN:fr", "CH:fr", "IT:it", "LV:lv", "LT:lt", "HU:hu", "BE:nl", "NL:nl", "NO:no", "PL:pl", "BR:pt-419", "PT:pt-150", "RO:ro", "SK:sk", "SI:sl", "FI:fi", "SE:sv", "VN:vi", "TR:tr", "GR:el", "BG:bg", "RU:ru", "UA:ru", "RS:sr", "UA:uk", "IL:he", "AE:ar", "SA:ar", "LB:ar", "EG:ar", "IN:mr", "IN:hi", "BD:bn", "IN:bn", "IN:pa", "IN:gu", "IN:ta", "IN:te", "IN:ml", "TH:th", "CN:zh-Hans", "TW:zh-Hant", "HK:zh-Hant", "JP:ja", "KR:ko"};
    private static final String[] NEWS_COUNTRY_OPTIONS = buildNewsCountryOptions();
    private static final int[] NEWS_CACHE_MINUTE_OPTIONS = {1, 5, 10, 15, 30, 60, 180, 360, 720};

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class GoogleNewsLocale {
        private final String country;
        private final String editionLanguage;
        private final String language;
        private final String languageTag;

        public /* synthetic */ GoogleNewsLocale(int i2, String str, String str2, String str3, String str4) {
            this(str, str2, str3, str4);
        }

        private GoogleNewsLocale(String str, String str2, String str3, String str4) {
            this.country = str;
            this.language = str2;
            this.editionLanguage = str3;
            this.languageTag = str4;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class NewsLanguageOption {
        private final String label;
        private final String value;

        private NewsLanguageOption(String str, String str2) {
            this.value = str;
            this.label = str2;
        }

        public /* synthetic */ NewsLanguageOption(String str, String str2, int i2) {
            this(str, str2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Settings {
        private boolean imageSearchEnabled;
        private int newsCacheMinutes;
        private String newsCountry;
        private boolean newsFeedEnabled;
        private String newsLanguage;
        private String newsProvider;
        private boolean shortcutTilesEnabled;
        private boolean voiceSearchEnabled;

        private Settings() {
            this.imageSearchEnabled = true;
            this.voiceSearchEnabled = true;
            this.shortcutTilesEnabled = true;
            this.newsFeedEnabled = false;
            this.newsProvider = StartPageSettingsStore.NEWS_PROVIDER_BING;
            this.newsLanguage = "";
            this.newsCountry = "";
            this.newsCacheMinutes = 5;
        }

        public /* synthetic */ Settings(int i2) {
            this();
        }

        public int getNewsCacheMinutes() {
            return this.newsCacheMinutes;
        }

        public String getNewsCountry() {
            return this.newsCountry;
        }

        public String getNewsLanguage() {
            return this.newsLanguage;
        }

        public String getNewsProvider() {
            return this.newsProvider;
        }

        public boolean isImageSearchEnabled() {
            return this.imageSearchEnabled;
        }

        public boolean isNewsFeedEnabled() {
            return this.newsFeedEnabled;
        }

        public boolean isShortcutTilesEnabled() {
            return this.shortcutTilesEnabled;
        }

        public boolean isVoiceSearchEnabled() {
            return this.voiceSearchEnabled;
        }
    }

    static {
        int i2 = 0;
        NEWS_LANGUAGE_OPTIONS = new NewsLanguageOption[]{new NewsLanguageOption("ar", "Arabic", i2), new NewsLanguageOption("eu", "Basque", i2), new NewsLanguageOption("bn", "Bengali", i2), new NewsLanguageOption("bg", "Bulgarian", i2), new NewsLanguageOption("ca", "Catalan", i2), new NewsLanguageOption("zh", "Chinese", i2), new NewsLanguageOption("hr", "Croatian", i2), new NewsLanguageOption("cs", "Czech", i2), new NewsLanguageOption("da", "Danish", i2), new NewsLanguageOption("nl", "Dutch", i2), new NewsLanguageOption("en", "English", i2), new NewsLanguageOption("et", "Estonian", i2), new NewsLanguageOption("fi", "Finnish", i2), new NewsLanguageOption("fr", "French", i2), new NewsLanguageOption("gl", "Galician", i2), new NewsLanguageOption("de", "German", i2), new NewsLanguageOption("el", "Greek", i2), new NewsLanguageOption("gu", "Gujarati", i2), new NewsLanguageOption("he", "Hebrew", i2), new NewsLanguageOption("hi", "Hindi", i2), new NewsLanguageOption("hu", "Hungarian", i2), new NewsLanguageOption("is", "Icelandic", i2), new NewsLanguageOption("id", "Indonesian", i2), new NewsLanguageOption("it", "Italian", i2), new NewsLanguageOption("ja", "Japanese", i2), new NewsLanguageOption("kn", "Kannada", i2), new NewsLanguageOption("ko", "Korean", i2), new NewsLanguageOption("lv", "Latvian", i2), new NewsLanguageOption("lt", "Lithuanian", i2), new NewsLanguageOption("ms", "Malay", i2), new NewsLanguageOption("ml", "Malayalam", i2), new NewsLanguageOption("mr", "Marathi", i2), new NewsLanguageOption("no", "Norwegian", i2), new NewsLanguageOption("pl", "Polish", i2), new NewsLanguageOption("pt", "Portuguese", i2), new NewsLanguageOption("pa", "Punjabi", i2), new NewsLanguageOption("ro", "Romanian", i2), new NewsLanguageOption("ru", "Russian", i2), new NewsLanguageOption("sr", "Serbian", i2), new NewsLanguageOption("sk", "Slovak", i2), new NewsLanguageOption("sl", "Slovenian", i2), new NewsLanguageOption("es", "Spanish", i2), new NewsLanguageOption("sv", "Swedish", i2), new NewsLanguageOption("ta", "Tamil", i2), new NewsLanguageOption("te", "Telugu", i2), new NewsLanguageOption("th", "Thai", i2), new NewsLanguageOption("tr", "Turkish", i2), new NewsLanguageOption("uk", "Ukrainian", i2), new NewsLanguageOption("vi", "Vietnamese", i2)};
    }

    private StartPageSettingsStore() {
    }

    private static void applyScriptSettingsJson(Settings settings, JSONObject jSONObject) {
        settings.imageSearchEnabled = jSONObject.optBoolean("imageSearch", settings.imageSearchEnabled);
        settings.voiceSearchEnabled = jSONObject.optBoolean("voiceSearch", settings.voiceSearchEnabled);
        settings.shortcutTilesEnabled = jSONObject.optBoolean("shortcutTiles", settings.shortcutTilesEnabled);
        settings.newsFeedEnabled = jSONObject.optBoolean("newsFeed", settings.newsFeedEnabled);
        settings.newsProvider = normalizeNewsProvider(jSONObject.optString("newsProvider", settings.newsProvider));
        settings.newsLanguage = normalizeNewsLanguage(jSONObject.optString("newsLanguage", settings.newsLanguage));
        settings.newsCountry = normalizeNewsCountry(jSONObject.optString("newsCountry", settings.newsCountry));
        settings.newsCacheMinutes = normalizeNewsCacheMinutes(jSONObject.optInt("newsCacheMinutes", settings.newsCacheMinutes));
    }

    private static void applyStorageSettingsJson(Settings settings, JSONObject jSONObject) {
        settings.imageSearchEnabled = jSONObject.optBoolean("i", settings.imageSearchEnabled);
        settings.voiceSearchEnabled = jSONObject.optBoolean("v", settings.voiceSearchEnabled);
        settings.shortcutTilesEnabled = jSONObject.optBoolean("t", settings.shortcutTilesEnabled);
        settings.newsFeedEnabled = jSONObject.optBoolean("f", settings.newsFeedEnabled);
        settings.newsProvider = normalizeNewsProvider(jSONObject.optString("p", settings.newsProvider));
        settings.newsLanguage = normalizeNewsLanguage(jSONObject.optString("l", settings.newsLanguage));
        settings.newsCountry = normalizeNewsCountry(jSONObject.optString("c", settings.newsCountry));
        settings.newsCacheMinutes = normalizeNewsCacheMinutes(jSONObject.optInt("m", settings.newsCacheMinutes));
    }

    private static String[] buildNewsCountryOptions() {
        TreeSet treeSet = new TreeSet();
        for (String str : BING_NEWS_COUNTRY_OPTIONS) {
            treeSet.add(str);
        }
        for (String str2 : GOOGLE_NEWS_LOCALE_OPTIONS) {
            GoogleNewsLocale parseGoogleNewsLocale = parseGoogleNewsLocale(str2);
            if (parseGoogleNewsLocale != null) {
                treeSet.add(parseGoogleNewsLocale.country);
            }
        }
        return (String[]) treeSet.toArray(new String[0]);
    }

    public static String getBingNewsMarket(String str, String str2) {
        String normalizeNewsLanguage = normalizeNewsLanguage(str);
        String normalizeNewsCountry = normalizeNewsCountry(str2);
        normalizeNewsCountry.getClass();
        char c = 65535;
        switch (normalizeNewsCountry.hashCode()) {
            case 2097:
                if (normalizeNewsCountry.equals("AR")) {
                    c = 0;
                    break;
                }
                break;
            case 2099:
                if (normalizeNewsCountry.equals("AT")) {
                    c = 1;
                    break;
                }
                break;
            case 2100:
                if (normalizeNewsCountry.equals("AU")) {
                    c = 2;
                    break;
                }
                break;
            case 2115:
                if (normalizeNewsCountry.equals("BE")) {
                    c = 3;
                    break;
                }
                break;
            case 2128:
                if (normalizeNewsCountry.equals("BR")) {
                    c = 4;
                    break;
                }
                break;
            case 2142:
                if (normalizeNewsCountry.equals("CA")) {
                    c = 5;
                    break;
                }
                break;
            case 2149:
                if (normalizeNewsCountry.equals("CH")) {
                    c = 6;
                    break;
                }
                break;
            case 2153:
                if (normalizeNewsCountry.equals("CL")) {
                    c = 7;
                    break;
                }
                break;
            case 2155:
                if (normalizeNewsCountry.equals("CN")) {
                    c = '\b';
                    break;
                }
                break;
            case 2177:
                if (normalizeNewsCountry.equals("DE")) {
                    c = '\t';
                    break;
                }
                break;
            case 2183:
                if (normalizeNewsCountry.equals("DK")) {
                    c = '\n';
                    break;
                }
                break;
            case 2222:
                if (normalizeNewsCountry.equals("ES")) {
                    c = 11;
                    break;
                }
                break;
            case 2243:
                if (normalizeNewsCountry.equals("FI")) {
                    c = '\f';
                    break;
                }
                break;
            case 2252:
                if (normalizeNewsCountry.equals("FR")) {
                    c = '\r';
                    break;
                }
                break;
            case 2267:
                if (normalizeNewsCountry.equals("GB")) {
                    c = 14;
                    break;
                }
                break;
            case 2307:
                if (normalizeNewsCountry.equals("HK")) {
                    c = 15;
                    break;
                }
                break;
            case 2331:
                if (normalizeNewsCountry.equals("ID")) {
                    c = 16;
                    break;
                }
                break;
            case 2341:
                if (normalizeNewsCountry.equals("IN")) {
                    c = 17;
                    break;
                }
                break;
            case 2347:
                if (normalizeNewsCountry.equals("IT")) {
                    c = 18;
                    break;
                }
                break;
            case 2374:
                if (normalizeNewsCountry.equals("JP")) {
                    c = 19;
                    break;
                }
                break;
            case 2407:
                if (normalizeNewsCountry.equals("KR")) {
                    c = 20;
                    break;
                }
                break;
            case 2475:
                if (normalizeNewsCountry.equals("MX")) {
                    c = 21;
                    break;
                }
                break;
            case 2476:
                if (normalizeNewsCountry.equals("MY")) {
                    c = 22;
                    break;
                }
                break;
            case 2494:
                if (normalizeNewsCountry.equals("NL")) {
                    c = 23;
                    break;
                }
                break;
            case 2497:
                if (normalizeNewsCountry.equals("NO")) {
                    c = 24;
                    break;
                }
                break;
            case 2508:
                if (normalizeNewsCountry.equals("NZ")) {
                    c = 25;
                    break;
                }
                break;
            case 2552:
                if (normalizeNewsCountry.equals("PH")) {
                    c = 26;
                    break;
                }
                break;
            case 2556:
                if (normalizeNewsCountry.equals("PL")) {
                    c = 27;
                    break;
                }
                break;
            case 2627:
                if (normalizeNewsCountry.equals("RU")) {
                    c = 28;
                    break;
                }
                break;
            case 2642:
                if (normalizeNewsCountry.equals("SE")) {
                    c = 29;
                    break;
                }
                break;
            case 2686:
                if (normalizeNewsCountry.equals("TR")) {
                    c = 30;
                    break;
                }
                break;
            case 2691:
                if (normalizeNewsCountry.equals("TW")) {
                    c = 31;
                    break;
                }
                break;
            case 2718:
                if (normalizeNewsCountry.equals("US")) {
                    c = ' ';
                    break;
                }
                break;
            case 2855:
                if (normalizeNewsCountry.equals("ZA")) {
                    c = '!';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "es-AR";
            case 1:
                return "de-AT";
            case 2:
                return "en-AU";
            case 3:
                return "nl".equals(normalizeNewsLanguage) ? "nl-BE" : "fr-BE";
            case 4:
                return "pt-BR";
            case 5:
                return "fr".equals(normalizeNewsLanguage) ? "fr-CA" : "en-CA";
            case 6:
                return "de".equals(normalizeNewsLanguage) ? "de-CH" : "fr-CH";
            case 7:
                return "es-CL";
            case '\b':
                return "zh-CN";
            case '\t':
                return "de-DE";
            case '\n':
                return "da-DK";
            case 11:
                return "es-ES";
            case '\f':
                return "fi-FI";
            case '\r':
                return "fr-FR";
            case 14:
                return "en-GB";
            case 15:
                return "zh-HK";
            case 16:
                return "en-ID";
            case 17:
                return "en-IN";
            case 18:
                return "it-IT";
            case 19:
                return "ja-JP";
            case 20:
                return "ko-KR";
            case 21:
                return "es-MX";
            case 22:
                return "en-MY";
            case 23:
                return "nl-NL";
            case 24:
                return "no-NO";
            case 25:
                return "en-NZ";
            case 26:
                return "en-PH";
            case 27:
                return "pl-PL";
            case 28:
                return "ru-RU";
            case 29:
                return "sv-SE";
            case 30:
                return "tr-TR";
            case 31:
                return "zh-TW";
            case ' ':
                return "es".equals(normalizeNewsLanguage) ? "es-US" : "en-US";
            case '!':
                return "en-ZA";
            default:
                return "";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:144:0x0236. Please report as an issue. */
    public static String getBingSetLanguage(String str, String str2) {
        String normalizeNewsLanguage = normalizeNewsLanguage(str);
        String normalizeNewsCountry = normalizeNewsCountry(str2);
        normalizeNewsLanguage.getClass();
        char c = 65535;
        switch (normalizeNewsLanguage.hashCode()) {
            case 3121:
                if (normalizeNewsLanguage.equals("ar")) {
                    c = 0;
                    break;
                }
                break;
            case 3141:
                if (normalizeNewsLanguage.equals("bg")) {
                    c = 1;
                    break;
                }
                break;
            case 3148:
                if (normalizeNewsLanguage.equals("bn")) {
                    c = 2;
                    break;
                }
                break;
            case 3166:
                if (normalizeNewsLanguage.equals("ca")) {
                    c = 3;
                    break;
                }
                break;
            case 3184:
                if (normalizeNewsLanguage.equals("cs")) {
                    c = 4;
                    break;
                }
                break;
            case 3197:
                if (normalizeNewsLanguage.equals("da")) {
                    c = 5;
                    break;
                }
                break;
            case 3201:
                if (normalizeNewsLanguage.equals("de")) {
                    c = 6;
                    break;
                }
                break;
            case 3241:
                if (normalizeNewsLanguage.equals("en")) {
                    c = 7;
                    break;
                }
                break;
            case 3246:
                if (normalizeNewsLanguage.equals("es")) {
                    c = '\b';
                    break;
                }
                break;
            case 3247:
                if (normalizeNewsLanguage.equals("et")) {
                    c = '\t';
                    break;
                }
                break;
            case 3248:
                if (normalizeNewsLanguage.equals("eu")) {
                    c = '\n';
                    break;
                }
                break;
            case 3267:
                if (normalizeNewsLanguage.equals("fi")) {
                    c = 11;
                    break;
                }
                break;
            case 3276:
                if (normalizeNewsLanguage.equals("fr")) {
                    c = '\f';
                    break;
                }
                break;
            case 3301:
                if (normalizeNewsLanguage.equals("gl")) {
                    c = '\r';
                    break;
                }
                break;
            case 3310:
                if (normalizeNewsLanguage.equals("gu")) {
                    c = 14;
                    break;
                }
                break;
            case 3325:
                if (normalizeNewsLanguage.equals("he")) {
                    c = 15;
                    break;
                }
                break;
            case 3329:
                if (normalizeNewsLanguage.equals("hi")) {
                    c = 16;
                    break;
                }
                break;
            case 3338:
                if (normalizeNewsLanguage.equals("hr")) {
                    c = 17;
                    break;
                }
                break;
            case 3341:
                if (normalizeNewsLanguage.equals("hu")) {
                    c = 18;
                    break;
                }
                break;
            case 3370:
                if (normalizeNewsLanguage.equals("is")) {
                    c = 19;
                    break;
                }
                break;
            case 3371:
                if (normalizeNewsLanguage.equals("it")) {
                    c = 20;
                    break;
                }
                break;
            case 3383:
                if (normalizeNewsLanguage.equals("ja")) {
                    c = 21;
                    break;
                }
                break;
            case 3427:
                if (normalizeNewsLanguage.equals("kn")) {
                    c = 22;
                    break;
                }
                break;
            case 3428:
                if (normalizeNewsLanguage.equals("ko")) {
                    c = 23;
                    break;
                }
                break;
            case 3464:
                if (normalizeNewsLanguage.equals("lt")) {
                    c = 24;
                    break;
                }
                break;
            case 3466:
                if (normalizeNewsLanguage.equals("lv")) {
                    c = 25;
                    break;
                }
                break;
            case 3487:
                if (normalizeNewsLanguage.equals("ml")) {
                    c = 26;
                    break;
                }
                break;
            case 3493:
                if (normalizeNewsLanguage.equals("mr")) {
                    c = 27;
                    break;
                }
                break;
            case 3494:
                if (normalizeNewsLanguage.equals("ms")) {
                    c = 28;
                    break;
                }
                break;
            case 3518:
                if (normalizeNewsLanguage.equals("nl")) {
                    c = 29;
                    break;
                }
                break;
            case 3521:
                if (normalizeNewsLanguage.equals("no")) {
                    c = 30;
                    break;
                }
                break;
            case 3569:
                if (normalizeNewsLanguage.equals("pa")) {
                    c = 31;
                    break;
                }
                break;
            case 3580:
                if (normalizeNewsLanguage.equals("pl")) {
                    c = ' ';
                    break;
                }
                break;
            case 3588:
                if (normalizeNewsLanguage.equals("pt")) {
                    c = '!';
                    break;
                }
                break;
            case 3645:
                if (normalizeNewsLanguage.equals("ro")) {
                    c = '\"';
                    break;
                }
                break;
            case 3651:
                if (normalizeNewsLanguage.equals("ru")) {
                    c = '#';
                    break;
                }
                break;
            case 3672:
                if (normalizeNewsLanguage.equals("sk")) {
                    c = '$';
                    break;
                }
                break;
            case 3673:
                if (normalizeNewsLanguage.equals("sl")) {
                    c = '%';
                    break;
                }
                break;
            case 3679:
                if (normalizeNewsLanguage.equals("sr")) {
                    c = '&';
                    break;
                }
                break;
            case 3683:
                if (normalizeNewsLanguage.equals("sv")) {
                    c = '\'';
                    break;
                }
                break;
            case 3693:
                if (normalizeNewsLanguage.equals("ta")) {
                    c = '(';
                    break;
                }
                break;
            case 3697:
                if (normalizeNewsLanguage.equals("te")) {
                    c = ')';
                    break;
                }
                break;
            case 3700:
                if (normalizeNewsLanguage.equals("th")) {
                    c = '*';
                    break;
                }
                break;
            case 3710:
                if (normalizeNewsLanguage.equals("tr")) {
                    c = '+';
                    break;
                }
                break;
            case 3734:
                if (normalizeNewsLanguage.equals("uk")) {
                    c = ',';
                    break;
                }
                break;
            case 3763:
                if (normalizeNewsLanguage.equals("vi")) {
                    c = '-';
                    break;
                }
                break;
            case 3886:
                if (normalizeNewsLanguage.equals("zh")) {
                    c = '.';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case '\b':
            case '\t':
            case '\n':
            case 11:
            case '\f':
            case '\r':
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 31:
            case ' ':
            case '\"':
            case '#':
            case '$':
            case '%':
            case '&':
            case '\'':
            case '(':
            case ')':
            case '*':
            case '+':
            case ',':
            case '-':
                return normalizeNewsLanguage;
            case 7:
                if ("GB".equals(normalizeNewsCountry)) {
                    return "en-gb";
                }
                return "en";
            case 21:
                return "jp";
            case 30:
                return "nb";
            case '!':
                return "PT".equals(normalizeNewsCountry) ? "pt-pt" : "pt-br";
            case '.':
                return "CN".equals(normalizeNewsCountry) ? "zh-hans" : "zh-hant";
            default:
                return "en";
        }
    }

    private static String getCacheOptionLabel(Context context, int i2) {
        int i3;
        if (i2 == 1) {
            i3 = R.string.start_page_news_cache_1_minute;
        } else if (i2 == 5) {
            i3 = R.string.start_page_news_cache_5_minutes;
        } else if (i2 == 10) {
            i3 = R.string.start_page_news_cache_10_minutes;
        } else if (i2 == 15) {
            i3 = R.string.start_page_news_cache_15_minutes;
        } else if (i2 == 30) {
            i3 = R.string.start_page_news_cache_30_minutes;
        } else if (i2 == 60) {
            i3 = R.string.start_page_news_cache_1_hour;
        } else if (i2 == 180) {
            i3 = R.string.start_page_news_cache_3_hours;
        } else if (i2 == 360) {
            i3 = R.string.start_page_news_cache_6_hours;
        } else {
            if (i2 != 720) {
                return i2 + " min";
            }
            i3 = R.string.start_page_news_cache_12_hours;
        }
        return context.getString(i3);
    }

    public static String getGoogleNewsCountry(String str, String str2) {
        return resolveGoogleNewsLocale(str, str2).country;
    }

    public static String getGoogleNewsEditionLanguage(String str, String str2) {
        return resolveGoogleNewsLocale(str, str2).editionLanguage;
    }

    public static String getGoogleNewsLanguageTag(String str, String str2) {
        return resolveGoogleNewsLocale(str, str2).languageTag;
    }

    private static String getGoogleNewsLanguageTagForEdition(String str, String str2) {
        str2.getClass();
        char c = 65535;
        switch (str2.hashCode()) {
            case -979984573:
                if (str2.equals("pt-150")) {
                    c = 0;
                    break;
                }
                break;
            case -979981805:
                if (str2.equals("pt-419")) {
                    c = 1;
                    break;
                }
                break;
            case -372468771:
                if (str2.equals("zh-Hans")) {
                    c = 2;
                    break;
                }
                break;
            case -372468770:
                if (str2.equals("zh-Hant")) {
                    c = 3;
                    break;
                }
                break;
            case 3241:
                if (str2.equals("en")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "pt-PT";
            case 1:
                return "pt-BR";
            case 2:
                return "zh-CN";
            case 3:
                return "HK".equals(str) ? "zh-HK" : "zh-TW";
            case 4:
                return f30.m5292("en-", str);
            default:
                return str2;
        }
    }

    public static long getNewsCacheMaxAgeMs(Settings settings) {
        return normalizeNewsCacheMinutes(settings.newsCacheMinutes) * 60000;
    }

    private static JSONArray getNewsCacheOptions(Context context) {
        JSONArray jSONArray = new JSONArray();
        for (int i2 : NEWS_CACHE_MINUTE_OPTIONS) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", i2);
            jSONObject.put(Constants.ScionAnalytics.PARAM_LABEL, getCacheOptionLabel(context, i2));
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    private static JSONArray getNewsCountryOptions() {
        JSONArray jSONArray = new JSONArray();
        for (String str : NEWS_COUNTRY_OPTIONS) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str);
            jSONObject.put(Constants.ScionAnalytics.PARAM_LABEL, d43.m4429(new Locale("", str).getDisplayCountry(), str) + " (" + str + ")");
            jSONObject.put("bingMarket", isBingNewsCountrySupported(str) ? d43.m4429(getBingNewsMarket("en", str), str) : "");
            if (!isGoogleNewsCountrySupported(str)) {
                str = "";
            }
            jSONObject.put("googleCountry", str);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    private static JSONArray getNewsLanguageOptions(Context context) {
        JSONArray jSONArray = new JSONArray();
        for (NewsLanguageOption newsLanguageOption : NEWS_LANGUAGE_OPTIONS) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", newsLanguageOption.value);
            jSONObject.put(Constants.ScionAnalytics.PARAM_LABEL, d43.m4429(newsLanguageOption.label, newsLanguageOption.value) + " (" + newsLanguageOption.value + ")");
            String str = "";
            jSONObject.put("bingSetLang", isBingNewsLanguageSupported(newsLanguageOption.value) ? getBingSetLanguage(newsLanguageOption.value, "US") : "");
            if (isGoogleNewsLanguageSupported(newsLanguageOption.value)) {
                str = getGoogleNewsLanguageTag(newsLanguageOption.value, "US");
            }
            jSONObject.put("googleLanguage", str);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public static String getNewsLocaleOptionsJsonForScript(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("languages", getNewsLanguageOptions(context));
            jSONObject.put("countries", getNewsCountryOptions());
            jSONObject.put("cacheTimes", getNewsCacheOptions(context));
        } catch (JSONException unused) {
        }
        return jSONObject.toString().replace("<", "\\u003C").replace(">", "\\u003E").replace("&", "\\u0026");
    }

    public static Settings getSettings(Context context) {
        Settings settings = new Settings(0);
        String str = d43.m4567(context).f11168;
        if (!TextUtils.isEmpty(str)) {
            try {
                applyStorageSettingsJson(settings, new JSONObject(str));
            } catch (Exception unused) {
            }
        }
        return settings;
    }

    public static Settings getSettings(Context context, String str) {
        Settings settings = getSettings(context);
        if (!TextUtils.isEmpty(str)) {
            applyScriptSettingsJson(settings, new JSONObject(str));
        }
        return settings;
    }

    public static String getSettingsJsonForScript(Context context) {
        return toScriptJson(getSettings(context)).replace("<", "\\u003C").replace(">", "\\u003E").replace("&", "\\u0026");
    }

    public static boolean isBingNewsCountrySupported(String str) {
        String normalizeNewsCountry = normalizeNewsCountry(str);
        if (TextUtils.isEmpty(normalizeNewsCountry)) {
            return false;
        }
        for (String str2 : BING_NEWS_COUNTRY_OPTIONS) {
            if (str2.equals(normalizeNewsCountry)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isBingNewsLanguageSupported(String str) {
        String normalizeNewsLanguage = normalizeNewsLanguage(str);
        if (TextUtils.isEmpty(normalizeNewsLanguage)) {
            return false;
        }
        for (String str2 : BING_NEWS_LANGUAGE_OPTIONS) {
            if (str2.equals(normalizeNewsLanguage)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isGoogleNewsCountrySupported(String str) {
        String normalizeNewsCountry = normalizeNewsCountry(str);
        if (TextUtils.isEmpty(normalizeNewsCountry)) {
            return false;
        }
        for (String str2 : GOOGLE_NEWS_LOCALE_OPTIONS) {
            GoogleNewsLocale parseGoogleNewsLocale = parseGoogleNewsLocale(str2);
            if (parseGoogleNewsLocale != null && parseGoogleNewsLocale.country.equals(normalizeNewsCountry)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isGoogleNewsLanguageSupported(String str) {
        String normalizeNewsLanguage = normalizeNewsLanguage(str);
        if (TextUtils.isEmpty(normalizeNewsLanguage)) {
            return false;
        }
        for (String str2 : GOOGLE_NEWS_LOCALE_OPTIONS) {
            GoogleNewsLocale parseGoogleNewsLocale = parseGoogleNewsLocale(str2);
            if (parseGoogleNewsLocale != null && parseGoogleNewsLocale.language.equals(normalizeNewsLanguage)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isIsoCountryCode(String str) {
        if (str.length() != 2) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt < 'A' || charAt > 'Z') {
                return false;
            }
        }
        return true;
    }

    private static boolean isIsoLanguageCode(String str) {
        if (str.length() < 2 || str.length() > 3) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt < 'a' || charAt > 'z') {
                return false;
            }
        }
        return true;
    }

    public static boolean isNewsCountrySupported(String str) {
        String normalizeNewsCountry = normalizeNewsCountry(str);
        if (TextUtils.isEmpty(normalizeNewsCountry)) {
            return false;
        }
        for (String str2 : NEWS_COUNTRY_OPTIONS) {
            if (str2.equals(normalizeNewsCountry)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNewsLanguageSupported(String str) {
        String normalizeNewsLanguage = normalizeNewsLanguage(str);
        if (TextUtils.isEmpty(normalizeNewsLanguage)) {
            return false;
        }
        for (NewsLanguageOption newsLanguageOption : NEWS_LANGUAGE_OPTIONS) {
            if (newsLanguageOption.value.equals(normalizeNewsLanguage)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isProviderNewsCountrySupported(String str, String str2) {
        return NEWS_PROVIDER_GOOGLE.equals(normalizeNewsProvider(str)) ? isGoogleNewsCountrySupported(str2) : isBingNewsCountrySupported(str2);
    }

    private static boolean isProviderNewsLanguageSupported(String str, String str2) {
        return NEWS_PROVIDER_GOOGLE.equals(normalizeNewsProvider(str)) ? isGoogleNewsLanguageSupported(str2) : isBingNewsLanguageSupported(str2);
    }

    private static String normalizeGoogleNewsEditionLanguage(String str) {
        String trim = str.trim();
        return TextUtils.isEmpty(trim) ? "" : trim.startsWith("zh-") ? "zh" : trim.startsWith("pt-") ? "pt" : trim.startsWith("es-") ? "es" : normalizeNewsLanguage(trim);
    }

    public static int normalizeNewsCacheMinutes(int i2) {
        if (i2 >= 1 && i2 <= MAX_NEWS_CACHE_MINUTES) {
            for (int i3 : NEWS_CACHE_MINUTE_OPTIONS) {
                if (i3 == i2) {
                    return i2;
                }
            }
        }
        return 5;
    }

    public static String normalizeNewsCountry(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String replace = str.trim().replace('_', '-');
        if (TextUtils.isEmpty(replace) || "default".equalsIgnoreCase(replace)) {
            return "";
        }
        String[] split = replace.split("-");
        for (int length = split.length - 1; length >= 0; length--) {
            String upperCase = split[length].trim().toUpperCase(Locale.ROOT);
            if (isIsoCountryCode(upperCase)) {
                return upperCase;
            }
        }
        String upperCase2 = replace.toUpperCase(Locale.ROOT);
        return isIsoCountryCode(upperCase2) ? upperCase2 : "";
    }

    public static String normalizeNewsLanguage(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String replace = str.trim().replace('_', '-');
        if (TextUtils.isEmpty(replace) || "default".equalsIgnoreCase(replace)) {
            return "";
        }
        String[] split = replace.split("-");
        if (split.length == 0) {
            return "";
        }
        String lowerCase = split[0].trim().toLowerCase(Locale.ROOT);
        if ("iw".equals(lowerCase)) {
            lowerCase = "he";
        } else if ("in".equals(lowerCase)) {
            lowerCase = "id";
        } else if ("ji".equals(lowerCase)) {
            lowerCase = "yi";
        }
        return isIsoLanguageCode(lowerCase) ? lowerCase : "";
    }

    public static String normalizeNewsProvider(String str) {
        return !NEWS_PROVIDER_GOOGLE.equalsIgnoreCase(str) ? NEWS_PROVIDER_BING : NEWS_PROVIDER_GOOGLE;
    }

    private static GoogleNewsLocale parseGoogleNewsLocale(String str) {
        int indexOf = str.indexOf(58);
        if (indexOf > 0 && indexOf < str.length() - 1) {
            String normalizeNewsCountry = normalizeNewsCountry(str.substring(0, indexOf));
            String substring = str.substring(indexOf + 1);
            String normalizeGoogleNewsEditionLanguage = normalizeGoogleNewsEditionLanguage(substring);
            if (!TextUtils.isEmpty(normalizeNewsCountry) && !TextUtils.isEmpty(normalizeGoogleNewsEditionLanguage)) {
                return new GoogleNewsLocale(0, normalizeNewsCountry, normalizeGoogleNewsEditionLanguage, substring, getGoogleNewsLanguageTagForEdition(normalizeNewsCountry, substring));
            }
        }
        return null;
    }

    private static GoogleNewsLocale resolveGoogleNewsLocale(String str, String str2) {
        String normalizeNewsLanguage = normalizeNewsLanguage(str);
        String normalizeNewsCountry = normalizeNewsCountry(str2);
        GoogleNewsLocale googleNewsLocale = null;
        GoogleNewsLocale googleNewsLocale2 = null;
        GoogleNewsLocale googleNewsLocale3 = null;
        GoogleNewsLocale googleNewsLocale4 = null;
        for (String str3 : GOOGLE_NEWS_LOCALE_OPTIONS) {
            GoogleNewsLocale parseGoogleNewsLocale = parseGoogleNewsLocale(str3);
            if (parseGoogleNewsLocale != null) {
                if ("US".equals(parseGoogleNewsLocale.country) && "en".equals(parseGoogleNewsLocale.language)) {
                    googleNewsLocale3 = parseGoogleNewsLocale;
                }
                boolean equals = parseGoogleNewsLocale.country.equals(normalizeNewsCountry);
                boolean equals2 = parseGoogleNewsLocale.language.equals(normalizeNewsLanguage);
                if (equals) {
                    if (equals2) {
                        return parseGoogleNewsLocale;
                    }
                    if (googleNewsLocale4 == null) {
                        googleNewsLocale4 = parseGoogleNewsLocale;
                    }
                }
                if (equals && "en".equals(parseGoogleNewsLocale.language)) {
                    googleNewsLocale = parseGoogleNewsLocale;
                }
                if (equals2 && googleNewsLocale2 == null) {
                    googleNewsLocale2 = parseGoogleNewsLocale;
                }
            }
        }
        if (googleNewsLocale != null) {
            return googleNewsLocale;
        }
        if (googleNewsLocale4 != null) {
            return googleNewsLocale4;
        }
        if (googleNewsLocale2 != null) {
            return googleNewsLocale2;
        }
        if (googleNewsLocale3 != null) {
            return googleNewsLocale3;
        }
        return new GoogleNewsLocale(0, "US", "en", "en", "en-US");
    }

    public static String resolveNewsCountry(Context context, Settings settings) {
        return resolveNewsCountry(context, settings, settings.newsProvider);
    }

    public static String resolveNewsCountry(Context context, Settings settings, String str) {
        String normalizeNewsCountry = normalizeNewsCountry(settings.newsCountry);
        if (TextUtils.isEmpty(normalizeNewsCountry)) {
            normalizeNewsCountry = normalizeNewsCountry(d43.m4521(context));
        }
        if (TextUtils.isEmpty(normalizeNewsCountry)) {
            normalizeNewsCountry = normalizeNewsCountry(Locale.getDefault().getCountry());
        }
        return !isProviderNewsCountrySupported(str, normalizeNewsCountry) ? "US" : normalizeNewsCountry;
    }

    public static String resolveNewsLanguage(Context context, Settings settings) {
        return resolveNewsLanguage(context, settings, settings.newsProvider);
    }

    public static String resolveNewsLanguage(Context context, Settings settings, String str) {
        String normalizeNewsLanguage = normalizeNewsLanguage(settings.newsLanguage);
        if (TextUtils.isEmpty(normalizeNewsLanguage)) {
            String str2 = d43.m4567(context).f11010;
            if (str2 == null) {
                str2 = "";
            } else if (str2.equalsIgnoreCase("default")) {
                str2 = Locale.getDefault().getLanguage();
            }
            normalizeNewsLanguage = normalizeNewsLanguage(str2);
        }
        return !isProviderNewsLanguageSupported(str, normalizeNewsLanguage) ? "en" : normalizeNewsLanguage;
    }

    public static void saveSettings(Context context, String str) {
        Settings settings = getSettings(context, str);
        ox0 m4567 = d43.m4567(context);
        String storageJson = toStorageJson(settings);
        m4567.f11168 = storageJson;
        if (storageJson == null) {
            d43.m4566(d43.f4112).m7609(PREF_KEY);
        } else {
            d43.m4566(d43.f4112).m7590(PREF_KEY, storageJson);
        }
    }

    private static String toScriptJson(Settings settings) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("imageSearch", settings.imageSearchEnabled);
            jSONObject.put("voiceSearch", settings.voiceSearchEnabled);
            jSONObject.put("shortcutTiles", settings.shortcutTilesEnabled);
            jSONObject.put("newsFeed", settings.newsFeedEnabled);
            jSONObject.put("newsProvider", normalizeNewsProvider(settings.newsProvider));
            jSONObject.put("newsLanguage", normalizeNewsLanguage(settings.newsLanguage));
            jSONObject.put("newsCountry", normalizeNewsCountry(settings.newsCountry));
            jSONObject.put("newsCacheMinutes", normalizeNewsCacheMinutes(settings.newsCacheMinutes));
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    private static String toStorageJson(Settings settings) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("i", settings.imageSearchEnabled);
            jSONObject.put("v", settings.voiceSearchEnabled);
            jSONObject.put("t", settings.shortcutTilesEnabled);
            jSONObject.put("f", settings.newsFeedEnabled);
            jSONObject.put("p", normalizeNewsProvider(settings.newsProvider));
            jSONObject.put("l", normalizeNewsLanguage(settings.newsLanguage));
            jSONObject.put("c", normalizeNewsCountry(settings.newsCountry));
            jSONObject.put("m", normalizeNewsCacheMinutes(settings.newsCacheMinutes));
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }
}
