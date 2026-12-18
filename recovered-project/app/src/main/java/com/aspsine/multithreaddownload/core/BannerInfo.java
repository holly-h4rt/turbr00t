package com.aspsine.multithreaddownload.core;

import acr.browser.lightning.view.BookmarksWriter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.text.Html;
import android.text.TextUtils;
import android.util.Base64;
import i.d43;
import i.f30;
import i.md2;
import i.xh0;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BannerInfo {

    @md2("a_bg_color")
    @xh0
    private String actionBackgroundColor;

    @md2("action_text")
    @xh0
    private String actionText;

    @md2("a_text_color")
    @xh0
    private String actionTextColor;

    @md2("adType")
    @xh0
    private int adType;

    @md2("bg_color")
    @xh0
    private String backgroundColor;
    private int colorActionBackgroundColor;
    private int colorActionTextColor;
    private int colorBackgroundColor;
    private int colorTitleTextColor;

    @md2("countries")
    @xh0
    private Set<String> countries;
    private CharSequence decodedTitle;

    @md2("deep_link")
    @xh0
    private String deepLink;

    @md2("disable")
    @xh0
    private boolean disable;

    @md2("end_time_epoch")
    @xh0
    private long endTimeEpoch;

    @md2("icon")
    @xh0
    private String icon;
    private Bitmap iconBitmap;
    private String iconDataUrl;

    @md2("id")
    @xh0
    private long id;

    @md2("ignore_installed")
    @xh0
    private boolean ignoreIfInstalled;

    @md2("no_countries")
    @xh0
    private Set<String> noCountries;

    @md2("o_package_name")
    @xh0
    private String openWithPackageName;

    @md2("package_name")
    @xh0
    private String packageName;

    @md2("ref_interval")
    @xh0
    private int refreshInterval;
    private long runtime;

    @md2("showIfPackagesInstalled")
    @xh0
    private Set<String> showIfPackagesInstalled;

    @md2("showIfPackagesNotInstalled")
    @xh0
    private Set<String> showIfPackagesNotInstalled;

    @md2("shown_counter")
    @xh0
    private long shownCounter;

    @md2("start_time_epoch")
    @xh0
    private long startTimeEpoch;

    @md2("strict_country")
    @xh0
    private boolean strictCountryMatch;

    @md2(BookmarksWriter.TITLE)
    @xh0
    private String title;

    @md2("t_text_color")
    @xh0
    private String titleTextColor;

    @md2("tracking")
    @xh0
    private String tracking;

    @md2("url")
    @xh0
    private String url;

    @md2("version")
    @xh0
    private int version;

    public BannerInfo() {
        this.colorBackgroundColor = 0;
        this.colorActionBackgroundColor = 0;
        this.colorTitleTextColor = 0;
        this.colorActionTextColor = 0;
        this.runtime = 0L;
    }

    public BannerInfo(long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, boolean z, String str8, String str9, String str10, boolean z2, Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, String str11, String str12, boolean z3, int i3, int i4, Bitmap bitmap, int i5, int i6, int i7, int i8, CharSequence charSequence, long j3, long j4, long j5) {
        this.id = j;
        this.shownCounter = j2;
        this.icon = str;
        this.title = str2;
        this.actionText = str3;
        this.backgroundColor = str4;
        this.actionBackgroundColor = str5;
        this.titleTextColor = str6;
        this.actionTextColor = str7;
        this.refreshInterval = i2;
        this.disable = z;
        this.url = str8;
        this.packageName = str9;
        this.tracking = str10;
        this.ignoreIfInstalled = z2;
        this.countries = set;
        this.noCountries = set2;
        this.showIfPackagesInstalled = set3;
        this.showIfPackagesNotInstalled = set4;
        this.openWithPackageName = str11;
        this.deepLink = str12;
        this.strictCountryMatch = z3;
        this.version = i3;
        this.adType = i4;
        this.iconBitmap = bitmap;
        this.colorBackgroundColor = i5;
        this.colorActionBackgroundColor = i6;
        this.colorTitleTextColor = i7;
        this.colorActionTextColor = i8;
        this.decodedTitle = charSequence;
        this.runtime = j3;
        this.startTimeEpoch = j4;
        this.endTimeEpoch = j5;
    }

    public BannerInfo copy() {
        return new BannerInfo(this.id, this.shownCounter, this.icon, this.title, this.actionText, this.backgroundColor, this.actionBackgroundColor, this.titleTextColor, this.actionTextColor, this.refreshInterval, this.disable, this.url, this.packageName, this.tracking, this.ignoreIfInstalled, this.countries, this.noCountries, this.showIfPackagesInstalled, this.showIfPackagesNotInstalled, this.openWithPackageName, this.deepLink, this.strictCountryMatch, this.version, this.adType, this.iconBitmap, this.colorBackgroundColor, this.colorActionBackgroundColor, this.colorTitleTextColor, this.colorActionTextColor, this.decodedTitle, this.runtime, this.startTimeEpoch, this.endTimeEpoch);
    }

    public boolean decode() {
        try {
            if (this.ignoreIfInstalled && !TextUtils.isEmpty(this.packageName) && d43.m4655(d43.f4112, this.packageName)) {
                return false;
            }
            if (this.endTimeEpoch > 0 && System.currentTimeMillis() > this.endTimeEpoch) {
                return false;
            }
            String m4521 = d43.m4521(d43.f4112);
            Set<String> set = this.countries;
            if (set != null && set.size() > 0) {
                if (TextUtils.isEmpty(m4521)) {
                    if (this.strictCountryMatch) {
                        return false;
                    }
                } else if (!this.countries.contains(m4521)) {
                    return false;
                }
            }
            Set<String> set2 = this.noCountries;
            if (set2 != null && set2.size() > 0) {
                if (TextUtils.isEmpty(m4521)) {
                    if (this.strictCountryMatch) {
                        return false;
                    }
                } else if (this.noCountries.contains(m4521)) {
                    return false;
                }
            }
            Set<String> set3 = this.showIfPackagesInstalled;
            if (set3 != null && set3.size() > 0) {
                Iterator<String> it = this.showIfPackagesInstalled.iterator();
                while (it.hasNext()) {
                    if (!d43.m4655(d43.f4112, it.next())) {
                    }
                }
                return false;
            }
            Set<String> set4 = this.showIfPackagesNotInstalled;
            if (set4 != null && set4.size() > 0) {
                Iterator<String> it2 = this.showIfPackagesNotInstalled.iterator();
                while (it2.hasNext()) {
                    if (d43.m4655(d43.f4112, it2.next())) {
                        return false;
                    }
                }
            }
            if (!TextUtils.isEmpty(this.icon) && isNormalBannerAd()) {
                byte[] decode = Base64.decode(this.icon.getBytes(), 2);
                this.iconBitmap = BitmapFactory.decodeByteArray(decode, 0, decode.length);
            }
            if (!TextUtils.isEmpty(this.backgroundColor)) {
                this.colorBackgroundColor = Color.parseColor(this.backgroundColor);
            }
            if (!TextUtils.isEmpty(this.actionBackgroundColor)) {
                this.colorActionBackgroundColor = Color.parseColor(this.actionBackgroundColor);
            }
            if (!TextUtils.isEmpty(this.titleTextColor)) {
                this.colorTitleTextColor = Color.parseColor(this.titleTextColor);
            }
            if (!TextUtils.isEmpty(this.actionTextColor)) {
                this.colorActionTextColor = Color.parseColor(this.actionTextColor);
            }
            if (!TextUtils.isEmpty(this.title)) {
                this.decodedTitle = Html.fromHtml(this.title);
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public String getActionBackgroundColor() {
        return this.actionBackgroundColor;
    }

    public String getActionText() {
        return this.actionText;
    }

    public String getActionTextColor() {
        return this.actionTextColor;
    }

    public int getAdType() {
        return this.adType;
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public int getColorActionBackgroundColor() {
        return this.colorActionBackgroundColor;
    }

    public int getColorActionTextColor() {
        return this.colorActionTextColor;
    }

    public int getColorBackgroundColor() {
        return this.colorBackgroundColor;
    }

    public int getColorTitleTextColor() {
        return this.colorTitleTextColor;
    }

    public Set<String> getCountries() {
        return this.countries;
    }

    public String getCountriesText() {
        Set<String> set = this.countries;
        if (set == null || set.size() == 0) {
            return null;
        }
        return TextUtils.join(",", this.countries);
    }

    public CharSequence getDecodedTitle() {
        return this.decodedTitle;
    }

    public String getDeepLink() {
        return this.deepLink;
    }

    public long getEndTimeEpoch() {
        return this.endTimeEpoch;
    }

    public String getFinalUrl() {
        boolean isEmpty = TextUtils.isEmpty(this.tracking);
        String str = this.url;
        if (isEmpty) {
            return str;
        }
        return TextUtils.concat(str, str.contains("?") ? "&" : "?", this.tracking).toString();
    }

    public String getIcon() {
        return this.icon;
    }

    public Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    public String getIconDataUrl() {
        String str = this.icon;
        if (str == null) {
            return "";
        }
        String str2 = this.iconDataUrl;
        if (str2 != null) {
            return str2;
        }
        boolean startsWith = str.startsWith("data:");
        String str3 = this.icon;
        String m5292 = startsWith ? str3 : f30.m5292("data:image/png;base64,", str3);
        this.iconDataUrl = m5292;
        return m5292;
    }

    public long getId() {
        return this.id;
    }

    public String getNoCountriesText() {
        Set<String> set = this.noCountries;
        if (set == null || set.size() == 0) {
            return null;
        }
        return TextUtils.join(",", this.noCountries);
    }

    public String getOpenWithPackageName() {
        return this.openWithPackageName;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getRefreshInterval() {
        return this.refreshInterval;
    }

    public long getRuntime() {
        return this.runtime;
    }

    public String getShowIfPackagesInstalled() {
        Set<String> set = this.showIfPackagesInstalled;
        if (set == null || set.size() == 0) {
            return null;
        }
        return TextUtils.join(",", this.showIfPackagesInstalled);
    }

    public String getShowIfPackagesNotInstalled() {
        Set<String> set = this.showIfPackagesNotInstalled;
        if (set == null || set.size() == 0) {
            return null;
        }
        return TextUtils.join(",", this.showIfPackagesNotInstalled);
    }

    public long getShownCounter() {
        return this.shownCounter;
    }

    public long getStartTimeEpoch() {
        return this.startTimeEpoch;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTitleTextColor() {
        return this.titleTextColor;
    }

    public String getTracking() {
        return this.tracking;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isDisable() {
        return this.disable;
    }

    public boolean isIgnoreIfInstalled() {
        return this.ignoreIfInstalled;
    }

    public boolean isNormalBannerAd() {
        return this.adType <= 0;
    }

    public boolean isStrictCountryMatch() {
        return this.strictCountryMatch;
    }

    public boolean isTileAd() {
        return this.adType == 1;
    }

    public void setActionBackgroundColor(String str) {
        this.actionBackgroundColor = str;
    }

    public void setActionText(String str) {
        this.actionText = str;
    }

    public void setActionTextColor(String str) {
        this.actionTextColor = str;
    }

    public void setAdType(int i2) {
        this.adType = i2;
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public void setCountries(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.countries = new HashSet(Arrays.asList(str.split(",")));
        } catch (Throwable unused) {
        }
    }

    public void setDeepLink(String str) {
        this.deepLink = str;
    }

    public void setDisable(boolean z) {
        this.disable = z;
    }

    public void setEndTimeEpoch(long j) {
        this.endTimeEpoch = j;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setIgnoreIfInstalled(boolean z) {
        this.ignoreIfInstalled = z;
    }

    public void setNoCountries(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.noCountries = new HashSet(Arrays.asList(str.split(",")));
        } catch (Throwable unused) {
        }
    }

    public void setOpenWithPackageName(String str) {
        this.openWithPackageName = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setRefreshInterval(int i2) {
        this.refreshInterval = i2;
    }

    public void setRuntime(long j) {
        this.runtime = j;
    }

    public void setShowIfPackagesInstalled(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.showIfPackagesInstalled = new HashSet(Arrays.asList(str.split(",")));
        } catch (Throwable unused) {
        }
    }

    public void setShowIfPackagesNotInstalled(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.showIfPackagesNotInstalled = new HashSet(Arrays.asList(str.split(",")));
        } catch (Throwable unused) {
        }
    }

    public void setShownCounter(long j) {
        this.shownCounter = j;
    }

    public void setStartTimeEpoch(long j) {
        this.startTimeEpoch = j;
    }

    public void setStrictCountryMatch(boolean z) {
        this.strictCountryMatch = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTitleTextColor(String str) {
        this.titleTextColor = str;
    }

    public void setTracking(String str) {
        this.tracking = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVersion(int i2) {
        this.version = i2;
    }

    public boolean shouldShowBasedOnTime() {
        return false;
    }
}
