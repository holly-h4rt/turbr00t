package com.aspsine.multithreaddownload;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import i.d43;
import i.md2;
import i.p7;
import i.t2;
import i.xh0;
import i.y92;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class WebsiteSettingsInfo implements Parcelable {
    public static final int ADDITIONAL_RESOURCE_SNIFFER = 27;
    public static final int ALLOW_OPEN_EXTERNAL_APP = 28;
    public static final int ALLOW_OPEN_WINDOW = 3;
    public static final int ASK_OPEN_TAB = 4;
    public static final int BLOCK_ADS = 1;
    public static final int BLOCK_IMAGES = 10;
    public static final int BLOCK_THIRD_PARTY_COOKIES = 39;
    public static final int BLOCK_WEBRTC_LEAK = 59;
    public static final int BLOCK_WEBSITE = 50;
    public static final int BOTTOM_SHEET_BOTTOM_MARGIN = 67;
    private static final long BOTTOM_SHEET_BOTTOM_MARGIN_MASK = 2199023254528L;
    public static final int CAMERA_ACCESS = 41;
    public static final int CAMERA_ACCESS_INCOGNITO = 44;
    public static final int CAPTURE_RESOURCES = 20;
    public static final Parcelable.Creator<WebsiteSettingsInfo> CREATOR = new t2(19);
    public static final int DARK_MODE = 9;
    public static final int DESKTOP_MODE = 7;
    public static final int DISABLE_AUTOMATIC_SUBTITLE_CAPTURE = 29;
    public static final int DISABLE_DARK_MODE_IN_PREVIEW_DIALOG = 36;
    public static final int DISABLE_EXTRACT_LINKS_FROM_HTML_PAGE = 30;
    public static final int DISABLE_PULL_REFRESH = 21;
    public static final int DISABLE_SETTIMEOUT = 51;
    public static final int DONOT_TRACK = 14;
    public static final int DOWNLOAD_FAB_BOTTOM = 25;
    public static final int DRM_HANDLING = 15;
    public static final int ENABLE_COSMETIC_FILTERS = 31;
    public static final int ENABLE_DOWNLOAD_BUTTON_SOCIAL_MEDIA_POSTS_IF_SUPPORTED = 49;
    public static final int ENABLE_GENERIC_COSMETIC_FILTERS = 33;
    public static final int ENABLE_IFRAME_URL_CACHE = 32;
    private static final long FLAG_1_BOTTOM_SHEET_BOTTOM_MARGIN = 64;
    private static final long FLAG_1_MAINTAIN_PIP_ASPECT_RATIO = 1;
    private static final long FLAG_1_MATCH_VIDEO_REFRESH_RATE = 16;
    private static final long FLAG_1_MEDIA_PLAYBACK_ON_SCREEN_LOCK = 4;
    private static final long FLAG_1_OVERLAY_LONG_PRESS_SEEK = 128;
    private static final long FLAG_1_PASSWORD_SAVE_UPDATE_PROMPT = 2;
    private static final long FLAG_1_SKIP_ADBLOCKER_SCRIPTLETS_IN_CLOUDFLARE_FRAMES = 8;
    private static final long FLAG_1_TEXT_SIZE = 32;
    private static final long FLAG_ADDITIONAL_RESOURCE_SNIFFER = 134217728;
    private static final long FLAG_ALLOW_OPEN_EXTERNAL_APP = 1073741824;
    private static final long FLAG_ALLOW_OPEN_WINDOW = 8;
    private static final long FLAG_ASK_OPEN_TAB = 16;
    private static final long FLAG_BLOCK_ADS = 2;
    private static final long FLAG_BLOCK_IMAGES = 1024;
    private static final long FLAG_BLOCK_THIRD_PARTY_COOKIES = 2199023255552L;
    private static final long FLAG_BLOCK_WEBRTC_LEAK = 2305843009213693952L;
    private static final long FLAG_BLOCK_WEBSITE = 4503599627370496L;
    private static final long FLAG_CAMERA_ACCESS = 8796093022208L;
    private static final long FLAG_CAMERA_ACCESS_INCOGNITO = 70368744177664L;
    private static final long FLAG_CAPTURE_RESOURCES = 1048576;
    private static final long FLAG_COOKIES = 268435456;
    private static final long FLAG_DARK_MODE = 512;
    private static final long FLAG_DESKTOP_MODE = 128;
    private static final long FLAG_DISABLE_AUTOMATIC_SUBTITLE_CAPTURE = 2147483648L;
    private static final long FLAG_DISABLE_DARK_MODE_IN_PREVIEW_DIALOG = 274877906944L;
    private static final long FLAG_DISABLE_EXTRACT_LINKS_FROM_HTML_PAGE = 4294967296L;
    private static final long FLAG_DISABLE_PULL_REFRESH = 2097152;
    private static final long FLAG_DISABLE_SETTIMEOUT = 9007199254740992L;
    private static final long FLAG_DONOT_TRACK = 16384;
    private static final long FLAG_DOWNLOAD_FAB_BOTTOM = 33554432;
    private static final long FLAG_DRM_HANDLING = 32768;
    private static final long FLAG_ENABLE_COSMETIC_FILTERS = 8589934592L;
    private static final long FLAG_ENABLE_DOWNLOAD_BUTTON_SOCIAL_MEDIA_POSTS_IF_SUPPORTED = 2251799813685248L;
    private static final long FLAG_ENABLE_GENERIC_COSMETIC_FILTERS = 34359738368L;
    private static final long FLAG_ENABLE_IFRAME_URL_CACHE = 17179869184L;
    private static final long FLAG_FORCE_CONTEXT_MENU = 524288;
    private static final long FLAG_FORCE_TEXT_SELECTION = 262144;
    private static final long FLAG_FORCE_ZOOM = 131072;
    private static final long FLAG_FULLSCREEN_PLAY_LANDSCAPE = 65536;
    private static final long FLAG_HTTPS_EVERYWHERE = 536870912;
    private static final long FLAG_IGNORE_SSL_ERROR = 2048;
    private static final long FLAG_JAVASCRIPT = 4;
    private static final long FLAG_LOCATION_ACCESS = 35184372088832L;
    private static final long FLAG_LOCATION_ACCESS_INCOGNITO = 281474976710656L;
    private static final long FLAG_MEDIA_PLAYBACK_ON_MINIMIZE = 72057594037927936L;
    private static final long FLAG_MICROPHONE_ACCESS = 17592186044416L;
    private static final long FLAG_MICROPHONE_ACCESS_INCOGNITO = 140737488355328L;
    private static final long FLAG_OPEN_TAB_BACKGROUND = 32;
    private static final long FLAG_OVERLAY_TOOLBAR_POSITION = 144115188075855872L;
    private static final long FLAG_OVERLAY_VIDEO_PLAYER = 36028797018963968L;
    private static final long FLAG_OVERVIEW_MODE = 137438953472L;
    private static final long FLAG_PAGE_TRANSLATION = 18014398509481984L;
    private static final long FLAG_PASSWORD_MANAGER = 576460752303423488L;
    private static final long FLAG_POPUP_HANDLING = 256;
    private static final long FLAG_PREVIEW_OPEN_ALLOWED = 1099511627776L;
    private static final long FLAG_REMOVE_IDENTIFYING_HEADER = 8192;
    private static final long FLAG_RETURN_IDM_FAB_BOTTOM = 67108864;
    private static final long FLAG_SAVE_DATA = 4096;
    private static final long FLAG_SHOW_PAGE_TITLE_IN_CAPTURED_FILE_LIST = 549755813888L;
    private static final long FLAG_SKIP_EDITOR_BROWSER_DOWNLOAD = 4398046511104L;
    private static final long FLAG_SKIP_EDITOR_BROWSER_DOWNLOAD_IMAGE_OPTION = 562949953421312L;
    private static final long FLAG_SKIP_EDITOR_DOWNLOAD_MENU_CLICK = 8388608;
    private static final long FLAG_SKIP_EDITOR_ROW_CLICK = 4194304;
    private static final long FLAG_USER_AGENT = 64;
    private static final long FLAG_USE_4_SUBDOMAIN = 1;
    private static final long FLAG_USE_FILENAME_RETURNED_FROM_SERVER_FOR_IMAGE_DOWNLOAD = 1125899906842624L;
    private static final long FLAG_USE_WIDE_VIEWPORT = 68719476736L;
    private static final long FLAG_WEBSITE_TITLE_FILE_NAME = 16777216;
    public static final int FORCE_CONTEXT_MENU = 19;
    public static final int FORCE_TEXT_SELECTION = 18;
    public static final int FORCE_ZOOM = 17;
    public static final int FULLSCREEN_PLAY_LANDSCAPE = 16;
    public static final int IGNORE_SSL_ERROR = 11;
    public static final int JAVASCRIPT = 2;
    public static final int LOCATION_ACCESS = 43;
    public static final int LOCATION_ACCESS_INCOGNITO = 46;
    public static final int MAINTAIN_PIP_ASPECT_RATIO = 61;
    public static final int MATCH_VIDEO_REFRESH_RATE = 65;
    public static final int MEDIA_PLAYBACK_ON_MINIMIZE = 54;
    public static final int MEDIA_PLAYBACK_ON_SCREEN_LOCK = 63;
    public static final int MICROPHONE_ACCESS = 42;
    public static final int MICROPHONE_ACCESS_INCOGNITO = 45;
    public static final int OPEN_TAB_BACKGROUND = 5;
    public static final int OVERLAY_LONG_PRESS_SEEK = 68;
    public static final int OVERLAY_TOOLBAR_POSITION = 55;
    public static final int OVERLAY_VIDEO_PLAYER = 53;
    public static final int OVERVIEW_MODE = 35;
    public static final int PAGE_TRANSLATION = 52;
    public static final int PASSWORD_MANAGER = 57;
    public static final int PASSWORD_SAVE_UPDATE_PROMPT = 62;
    public static final int POPUP_HANDLING = 8;
    public static final int PREVIEW_OPEN_ALLOWED = 38;
    public static final int REMOVE_IDENTIFYING_HEADER = 13;
    public static final int RETURN_IDM_FAB_BOTTOM = 26;
    public static final int SAVE_DATA = 12;
    public static final int SHOW_PAGE_TITLE_IN_CAPTURED_FILE_LIST = 37;
    public static final int SKIP_ADBLOCKER_SCRIPTLETS_IN_CLOUDFLARE_FRAMES = 64;
    public static final int SKIP_EDITOR_BROWSER_DOWNLOAD = 40;
    public static final int SKIP_EDITOR_BROWSER_DOWNLOAD_IMAGE_OPTION = 47;
    public static final int SKIP_EDITOR_DOWNLOAD_MENU_CLICK = 23;
    public static final int SKIP_EDITOR_ROW_CLICK = 22;
    public static final int TEXT_SIZE = 66;
    private static final long TEXT_ZOOM_MASK = 1023;
    public static final int USER_AGENT = 6;
    public static final int USE_FILENAME_RETURNED_FROM_SERVER_FOR_IMAGE_DOWNLOAD = 48;
    public static final int USE_WIDE_VIEWPORT = 34;
    public static final int WEBSITE_TITLE_FILE_NAME = 24;
    private LinkedHashSet<String> additionalContentTypesInSniffer;
    private LinkedHashSet<String> additionalFileExtensionsInSniffer;

    @md2("g")
    @xh0
    private String additionalResourceContentTypes;

    @md2("f")
    @xh0
    private String additionalResourceExtensions;

    @md2("a")
    @xh0
    private String domain;

    @md2("b")
    @xh0
    private long features;

    @md2("i")
    @xh0
    private long features1;

    @md2("d")
    @xh0
    private long fourBitStore;

    @md2("h")
    @xh0
    private long fourBitStore1;

    @md2("k")
    @xh0
    private long fourBitStore2;

    @md2("id")
    @xh0
    private long id;
    private boolean manual;

    @md2("c")
    @xh0
    private long oneBitStore;

    @md2("j")
    @xh0
    private long oneBitStore1;
    private int position;
    private boolean selected;

    @md2("e")
    @xh0
    private String useragentText;

    public WebsiteSettingsInfo() {
        this.manual = true;
        this.oneBitStore = 0L;
        this.fourBitStore = 0L;
        this.fourBitStore1 = 0L;
        this.features1 = 0L;
        this.oneBitStore1 = 0L;
        this.fourBitStore2 = 0L;
        this.selected = false;
        this.position = -1;
    }

    public WebsiteSettingsInfo(Parcel parcel) {
        this.manual = true;
        this.oneBitStore = 0L;
        this.fourBitStore = 0L;
        this.fourBitStore1 = 0L;
        this.features1 = 0L;
        this.oneBitStore1 = 0L;
        this.fourBitStore2 = 0L;
        this.selected = false;
        this.position = -1;
        this.id = parcel.readLong();
        this.domain = parcel.readString();
        this.features = parcel.readLong();
        this.oneBitStore = parcel.readLong();
        this.fourBitStore = parcel.readLong();
        this.fourBitStore1 = parcel.readLong();
        this.features1 = parcel.readLong();
        this.oneBitStore1 = parcel.readLong();
        this.fourBitStore2 = parcel.readLong();
        this.useragentText = parcel.readString();
        this.additionalResourceExtensions = parcel.readString();
        this.additionalResourceContentTypes = parcel.readString();
        this.selected = parcel.readByte() != 0;
        this.position = parcel.readInt();
        this.manual = parcel.readByte() != 0;
    }

    public WebsiteSettingsInfo(String str, boolean z) {
        this.manual = true;
        this.oneBitStore = 0L;
        this.fourBitStore = 0L;
        this.fourBitStore1 = 0L;
        this.features1 = 0L;
        this.oneBitStore1 = 0L;
        this.fourBitStore2 = 0L;
        this.selected = false;
        this.position = -1;
        this.domain = str;
        setUseForSubDomain(z);
    }

    private int getFeatureValueFourBit(long j, int i2) {
        if ((this.features & j) == j) {
            return (int) ((i2 >= 32 ? this.fourBitStore1 >> (i2 - 32) : this.fourBitStore >> i2) & 15);
        }
        return -1;
    }

    private int getFeatureValueSingleBit(long j) {
        if ((this.features & j) == j) {
            return (this.oneBitStore & j) == j ? 1 : 0;
        }
        return -1;
    }

    private int getFeatureValueSingleBit1(long j) {
        if ((this.features1 & j) == j) {
            return (this.oneBitStore1 & j) == j ? 1 : 0;
        }
        return -1;
    }

    private WebsiteSettingsInfo setFeatureValueFourBit(long j, int i2, int i3) {
        long j2 = this.features;
        if (i2 < 0) {
            this.features = (~j) & j2;
        } else {
            this.features = j | j2;
            long j3 = 15 << i3;
            if (i3 >= 32) {
                this.fourBitStore1 = ((~j3) & this.fourBitStore1) | (i2 << (i3 - 32));
            } else {
                this.fourBitStore = ((~j3) & this.fourBitStore) | (i2 << i3);
            }
        }
        return this;
    }

    private WebsiteSettingsInfo setFeatureValueSingleBit(long j, int i2) {
        long j2 = this.features;
        if (i2 < 0) {
            this.features = (~j) & j2;
        } else {
            this.features = j2 | j;
            long j3 = this.oneBitStore;
            this.oneBitStore = i2 == 0 ? (~j) & j3 : j | j3;
        }
        return this;
    }

    private WebsiteSettingsInfo setFeatureValueSingleBit1(long j, int i2) {
        long j2 = this.features1;
        if (i2 < 0) {
            this.features1 = (~j) & j2;
        } else {
            this.features1 = j2 | j;
            long j3 = this.oneBitStore1;
            this.oneBitStore1 = i2 == 0 ? (~j) & j3 : j | j3;
        }
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAdblock() {
        return getFeatureValueSingleBit(2L);
    }

    public LinkedHashSet<String> getAdditionalContentTypesInSniffer() {
        if (this.additionalContentTypesInSniffer == null && !TextUtils.isEmpty(this.additionalResourceContentTypes)) {
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
            this.additionalContentTypesInSniffer = linkedHashSet;
            d43.m4207(this.additionalResourceContentTypes, linkedHashSet);
        }
        return this.additionalContentTypesInSniffer;
    }

    public LinkedHashSet<String> getAdditionalFileExtensionsInSniffer() {
        if (this.additionalFileExtensionsInSniffer == null && !TextUtils.isEmpty(this.additionalResourceExtensions)) {
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
            this.additionalFileExtensionsInSniffer = linkedHashSet;
            d43.m4207(this.additionalResourceExtensions, linkedHashSet);
        }
        return this.additionalFileExtensionsInSniffer;
    }

    public CharSequence getAdditionalFileTypeAndContentTypeInSnifferStr(String str, String str2, String str3, String str4) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) ": ");
        CharSequence m4327 = d43.m4327("N/A");
        LinkedHashSet<String> linkedHashSet = this.additionalFileExtensionsInSniffer;
        if (linkedHashSet == null || linkedHashSet.size() <= 0) {
            spannableStringBuilder.append(m4327);
        } else {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = this.additionalFileExtensionsInSniffer.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next.startsWith("!")) {
                    if (sb2.length() > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(next.substring(1));
                } else {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(next);
                }
            }
            if (sb2.length() == 0) {
                spannableStringBuilder.append(d43.m4327(sb));
            } else {
                spannableStringBuilder.append((CharSequence) "\n    ").append((CharSequence) str3).append((CharSequence) ": ").append(sb2.length() > 0 ? d43.m4327(sb2) : m4327);
                spannableStringBuilder.append((CharSequence) "\n    ").append((CharSequence) str4).append((CharSequence) ": ").append(sb.length() > 0 ? d43.m4327(sb) : m4327);
            }
        }
        spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) str2).append((CharSequence) ": ");
        LinkedHashSet<String> linkedHashSet2 = this.additionalContentTypesInSniffer;
        if (linkedHashSet2 == null || linkedHashSet2.size() <= 0) {
            spannableStringBuilder.append(m4327);
        } else {
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder();
            Iterator<String> it2 = this.additionalContentTypesInSniffer.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (next2.startsWith("!")) {
                    if (sb4.length() > 0) {
                        sb4.append(", ");
                    }
                    sb4.append(next2.substring(1));
                } else {
                    if (sb3.length() > 0) {
                        sb3.append(", ");
                    }
                    sb3.append(next2);
                }
            }
            if (sb4.length() == 0) {
                spannableStringBuilder.append(d43.m4327(sb3));
            } else {
                spannableStringBuilder.append((CharSequence) "\n    ").append((CharSequence) str3).append((CharSequence) ": ").append(sb4.length() > 0 ? d43.m4327(sb4) : m4327);
                SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) "\n    ").append((CharSequence) str4).append((CharSequence) ": ");
                if (sb3.length() > 0) {
                    m4327 = d43.m4327(sb3);
                }
                append.append(m4327);
            }
        }
        return spannableStringBuilder;
    }

    public String getAdditionalResourceContentTypes() {
        return this.additionalResourceContentTypes;
    }

    public String getAdditionalResourceExtensions() {
        return this.additionalResourceExtensions;
    }

    public int getAdditionalResourceSniffing() {
        return getFeatureValueFourBit(FLAG_ADDITIONAL_RESOURCE_SNIFFER, 12);
    }

    public int getAllowOpenExternalApp() {
        return getFeatureValueSingleBit(FLAG_ALLOW_OPEN_EXTERNAL_APP);
    }

    public int getAskOpenTab() {
        return getFeatureValueSingleBit(16L);
    }

    public int getBlockImages() {
        return getFeatureValueSingleBit(1024L);
    }

    public int getBlockThirdPartyCookiesEnabled() {
        return getFeatureValueSingleBit(FLAG_BLOCK_THIRD_PARTY_COOKIES);
    }

    public int getBlockWebRTCLeak() {
        return getFeatureValueSingleBit(FLAG_BLOCK_WEBRTC_LEAK);
    }

    public int getBlockWebsite() {
        return getFeatureValueSingleBit(FLAG_BLOCK_WEBSITE);
    }

    public int getBottomSheetBottomMargin() {
        if ((this.features1 & 64) == 0) {
            return -1;
        }
        return (int) ((this.fourBitStore2 & BOTTOM_SHEET_BOTTOM_MARGIN_MASK) >>> 10);
    }

    public int getCacheIFrameUrlsEnabled() {
        return getFeatureValueSingleBit(FLAG_ENABLE_IFRAME_URL_CACHE);
    }

    public int getCameraAccess(boolean z) {
        long j;
        int i2;
        if (z) {
            j = FLAG_CAMERA_ACCESS_INCOGNITO;
            i2 = 16;
        } else {
            j = FLAG_CAMERA_ACCESS;
            i2 = 20;
        }
        return getFeatureValueFourBit(j, i2);
    }

    public int getCaptureResources() {
        return getFeatureValueSingleBit(1048576L);
    }

    public int getCookies() {
        return getFeatureValueSingleBit(FLAG_COOKIES);
    }

    public int getCosmeticFiltersEnabled() {
        return getFeatureValueSingleBit(FLAG_ENABLE_COSMETIC_FILTERS);
    }

    public int getDarkMode() {
        return getFeatureValueSingleBit(512L);
    }

    public int getDesktopMode() {
        return getFeatureValueSingleBit(128L);
    }

    public int getDisableAutomaticSubtitleCaptureInBrowser() {
        return getFeatureValueSingleBit(FLAG_DISABLE_AUTOMATIC_SUBTITLE_CAPTURE);
    }

    public int getDisableDarkModeInPreviewDialog() {
        return getFeatureValueSingleBit(FLAG_DISABLE_DARK_MODE_IN_PREVIEW_DIALOG);
    }

    public int getDisablePull2Refresh() {
        return getFeatureValueSingleBit(2097152L);
    }

    public int getDisableSetTimeout() {
        return getFeatureValueSingleBit(FLAG_DISABLE_SETTIMEOUT);
    }

    public int getDoNotTrack() {
        return getFeatureValueSingleBit(16384L);
    }

    public String getDomain() {
        return this.domain;
    }

    public int getDownloadButtonAtBottom() {
        return getFeatureValueSingleBit(FLAG_DOWNLOAD_FAB_BOTTOM);
    }

    public int getDrmHandling() {
        return getFeatureValueFourBit(32768L, 8);
    }

    public int getEnableDownloadButtonInSocialMediaPostsIfSupported() {
        return getFeatureValueSingleBit(FLAG_ENABLE_DOWNLOAD_BUTTON_SOCIAL_MEDIA_POSTS_IF_SUPPORTED) == 0 ? 0 : 1;
    }

    public int getExtractLinksFromHtmlPageDisabled() {
        return getFeatureValueSingleBit(FLAG_DISABLE_EXTRACT_LINKS_FROM_HTML_PAGE);
    }

    public long getFeatures() {
        return this.features;
    }

    public long getFeatures1() {
        return this.features1;
    }

    public int getForceEnableContextMenu() {
        return getFeatureValueSingleBit(524288L);
    }

    public int getForceEnableText() {
        return getFeatureValueSingleBit(262144L);
    }

    public int getForceZoom() {
        return getFeatureValueSingleBit(131072L);
    }

    public long getFourBitStore() {
        return this.fourBitStore;
    }

    public long getFourBitStore1() {
        return this.fourBitStore1;
    }

    public long getFourBitStore2() {
        return this.fourBitStore2;
    }

    public int getGenericCosmeticFiltersEnabled() {
        return getFeatureValueSingleBit(FLAG_ENABLE_GENERIC_COSMETIC_FILTERS);
    }

    public int getHttpsEverywhere() {
        return getFeatureValueSingleBit(FLAG_HTTPS_EVERYWHERE);
    }

    public long getId() {
        return this.id;
    }

    public int getIgnoreSSLErrors() {
        return getFeatureValueSingleBit(2048L);
    }

    public int getJavascript() {
        return getFeatureValueSingleBit(4L);
    }

    public int getLocationAccess(boolean z) {
        long j;
        int i2;
        if (z) {
            j = FLAG_LOCATION_ACCESS_INCOGNITO;
            i2 = 32;
        } else {
            j = FLAG_LOCATION_ACCESS;
            i2 = 36;
        }
        return getFeatureValueFourBit(j, i2);
    }

    public int getMaintainPipAspectRatio() {
        return getFeatureValueSingleBit1(1L);
    }

    public int getMatchVideoRefreshRate() {
        return getFeatureValueSingleBit1(16L);
    }

    public int getMediaPlaybackOnMinimize() {
        return getFeatureValueFourBit(FLAG_MEDIA_PLAYBACK_ON_MINIMIZE, 44);
    }

    public int getMediaPlaybackOnScreenLock() {
        return getFeatureValueSingleBit1(4L);
    }

    public int getMicrophoneAccess(boolean z) {
        long j;
        int i2;
        if (z) {
            j = FLAG_MICROPHONE_ACCESS_INCOGNITO;
            i2 = 24;
        } else {
            j = FLAG_MICROPHONE_ACCESS;
            i2 = 28;
        }
        return getFeatureValueFourBit(j, i2);
    }

    public int getNewTabBackground() {
        return getFeatureValueSingleBit(32L);
    }

    public long getOneBitStore() {
        return this.oneBitStore;
    }

    public long getOneBitStore1() {
        return this.oneBitStore1;
    }

    public int getOpenNewWindow() {
        return getFeatureValueSingleBit(8L);
    }

    public int getOverlayLongPressSeek() {
        return getFeatureValueSingleBit1(128L);
    }

    public int getOverlayToolbarPosition() {
        return getFeatureValueFourBit(FLAG_OVERLAY_TOOLBAR_POSITION, 48);
    }

    public int getOverlayVideoPlayer() {
        return getFeatureValueSingleBit(FLAG_OVERLAY_VIDEO_PLAYER);
    }

    public int getOverviewModeEnabled() {
        return getFeatureValueSingleBit(FLAG_OVERVIEW_MODE);
    }

    public int getPageTranslation() {
        return getFeatureValueFourBit(FLAG_PAGE_TRANSLATION, 40);
    }

    public int getPasswordManagerEnabled() {
        return getFeatureValueSingleBit(FLAG_PASSWORD_MANAGER);
    }

    public int getPasswordSaveUpdatePromptEnabled() {
        return getFeatureValueSingleBit1(2L);
    }

    public int getPlayVideoLandscapeMode() {
        return getFeatureValueSingleBit(65536L);
    }

    public int getPopupHandling() {
        return getFeatureValueFourBit(256L, 4);
    }

    public int getPosition() {
        return this.position;
    }

    public int getPreviewOpenAllowed() {
        return getFeatureValueSingleBit(FLAG_PREVIEW_OPEN_ALLOWED);
    }

    public int getRemoveIdentifyingHeader() {
        return getFeatureValueSingleBit(8192L);
    }

    public int getReturn2IDMButtonAtBottom() {
        return getFeatureValueSingleBit(FLAG_RETURN_IDM_FAB_BOTTOM);
    }

    public int getSaveData() {
        return getFeatureValueSingleBit(4096L);
    }

    public int getShowPageTitleInCapturedList() {
        return getFeatureValueSingleBit(FLAG_SHOW_PAGE_TITLE_IN_CAPTURED_FILE_LIST);
    }

    public int getSkipAdblockerScriptletsInCloudflareFrames() {
        return getFeatureValueSingleBit1(8L);
    }

    public int getSkipDownloadEditorDownloadOptionClick() {
        return getFeatureValueSingleBit(FLAG_SKIP_EDITOR_DOWNLOAD_MENU_CLICK);
    }

    public int getSkipDownloadEditorOnBrowserDownload() {
        return getFeatureValueSingleBit(FLAG_SKIP_EDITOR_BROWSER_DOWNLOAD);
    }

    public int getSkipDownloadEditorOnBrowserDownloadImageOption() {
        return getFeatureValueSingleBit(FLAG_SKIP_EDITOR_BROWSER_DOWNLOAD_IMAGE_OPTION);
    }

    public int getSkipDownloadEditorRowClick() {
        return getFeatureValueSingleBit(FLAG_SKIP_EDITOR_ROW_CLICK);
    }

    public int getTextZoom() {
        if ((this.features1 & 32) == 0) {
            return -2;
        }
        return ((int) (this.fourBitStore2 & TEXT_ZOOM_MASK)) - 1;
    }

    public int getUseFileNameReturnedFromServerForImageDownload() {
        return getFeatureValueSingleBit(FLAG_USE_FILENAME_RETURNED_FROM_SERVER_FOR_IMAGE_DOWNLOAD);
    }

    public int getUseWideViewportEnabled() {
        return getFeatureValueSingleBit(FLAG_USE_WIDE_VIEWPORT);
    }

    public int getUseragent() {
        return getFeatureValueFourBit(64L, 0);
    }

    public String getUseragentText() {
        return this.useragentText;
    }

    public int getWebsiteTitleAsFileName() {
        return getFeatureValueSingleBit(FLAG_WEBSITE_TITLE_FILE_NAME);
    }

    public boolean isManual() {
        return this.manual;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isUseForSubDomain() {
        return getFeatureValueSingleBit(1L) == 1;
    }

    public boolean isValid() {
        return (this.features == 0 && this.features1 == 0) ? false : true;
    }

    public void reset() {
        this.features = 0L;
        this.features1 = 0L;
        this.oneBitStore = 0L;
        this.oneBitStore1 = 0L;
        this.fourBitStore = 0L;
        this.fourBitStore1 = 0L;
        this.fourBitStore2 = 0L;
        this.manual = true;
        this.useragentText = null;
        this.additionalResourceExtensions = null;
        this.additionalResourceContentTypes = null;
        this.additionalContentTypesInSniffer = null;
        this.additionalFileExtensionsInSniffer = null;
    }

    public void setAdblock(int i2) {
        setFeatureValueSingleBit(2L, i2);
    }

    public void setAdditionalResourceContentTypes(String str) {
        this.additionalResourceContentTypes = str;
        LinkedHashSet<String> linkedHashSet = this.additionalContentTypesInSniffer;
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            this.additionalContentTypesInSniffer = linkedHashSet;
        }
        d43.m4207(str, linkedHashSet);
    }

    public void setAdditionalResourceExtensions(String str) {
        this.additionalResourceExtensions = str;
        LinkedHashSet<String> linkedHashSet = this.additionalFileExtensionsInSniffer;
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            this.additionalFileExtensionsInSniffer = linkedHashSet;
        }
        d43.m4207(str, linkedHashSet);
    }

    public void setAdditionalResourceSniffing(int i2) {
        setFeatureValueFourBit(FLAG_ADDITIONAL_RESOURCE_SNIFFER, i2, 12);
    }

    public void setAllowOpenExternalApp(int i2) {
        setFeatureValueSingleBit(FLAG_ALLOW_OPEN_EXTERNAL_APP, i2);
    }

    public void setAskOpenTab(int i2) {
        setFeatureValueSingleBit(16L, i2);
    }

    public void setBlockImages(int i2) {
        setFeatureValueSingleBit(1024L, i2);
    }

    public void setBlockThirdPartyCookiesEnabled(int i2) {
        setFeatureValueSingleBit(FLAG_BLOCK_THIRD_PARTY_COOKIES, i2);
    }

    public void setBlockWebRTCLeak(int i2) {
        setFeatureValueSingleBit(FLAG_BLOCK_WEBRTC_LEAK, i2);
    }

    public void setBlockWebsite(int i2) {
        setFeatureValueSingleBit(FLAG_BLOCK_WEBSITE, i2);
    }

    public void setBottomSheetBottomMargin(int i2) {
        long j = this.features1;
        if (i2 < 0) {
            this.features1 = j & (-65);
        } else {
            this.features1 = j | 64;
            this.fourBitStore2 = (this.fourBitStore2 & (-2199023254529L)) | (i2 << 10);
        }
    }

    public void setCacheIFrameUrlsEnabled(int i2) {
        setFeatureValueSingleBit(FLAG_ENABLE_IFRAME_URL_CACHE, i2);
    }

    public void setCameraAccess(boolean z, int i2) {
        long j;
        int i3;
        if (z) {
            j = FLAG_CAMERA_ACCESS_INCOGNITO;
            i3 = 16;
        } else {
            j = FLAG_CAMERA_ACCESS;
            i3 = 20;
        }
        setFeatureValueFourBit(j, i2, i3);
    }

    public void setCaptureResources(int i2) {
        setFeatureValueSingleBit(1048576L, i2);
    }

    public void setCookies(int i2) {
        setFeatureValueSingleBit(FLAG_COOKIES, i2);
    }

    public void setCosmeticFiltersEnabled(int i2) {
        setFeatureValueSingleBit(FLAG_ENABLE_COSMETIC_FILTERS, i2);
    }

    public void setDarkMode(int i2) {
        setFeatureValueSingleBit(512L, i2);
    }

    public void setDesktopMode(int i2) {
        setFeatureValueSingleBit(128L, i2);
    }

    public void setDisableAutomaticSubtitleCaptureInBrowser(int i2) {
        setFeatureValueSingleBit(FLAG_DISABLE_AUTOMATIC_SUBTITLE_CAPTURE, i2);
    }

    public void setDisableDarkModeInPreviewDialog(int i2) {
        setFeatureValueSingleBit(FLAG_DISABLE_DARK_MODE_IN_PREVIEW_DIALOG, i2);
    }

    public void setDisablePull2Refresh(int i2) {
        setFeatureValueSingleBit(2097152L, i2);
    }

    public void setDisableSetTimeout(int i2) {
        setFeatureValueSingleBit(FLAG_DISABLE_SETTIMEOUT, i2);
    }

    public void setDoNotTrack(int i2) {
        setFeatureValueSingleBit(16384L, i2);
    }

    public WebsiteSettingsInfo setDomain(String str) {
        this.domain = str;
        return this;
    }

    public void setDownloadButtonAtBottom(int i2) {
        setFeatureValueSingleBit(FLAG_DOWNLOAD_FAB_BOTTOM, i2);
    }

    public void setDrmHandling(int i2) {
        setFeatureValueFourBit(32768L, i2, 8);
    }

    public void setEnableDownloadButtonInSocialMediaPostsIfSupported(int i2) {
        setFeatureValueSingleBit(FLAG_ENABLE_DOWNLOAD_BUTTON_SOCIAL_MEDIA_POSTS_IF_SUPPORTED, i2);
    }

    public void setExtractLinksFromHtmlPageDisabled(int i2) {
        setFeatureValueSingleBit(FLAG_DISABLE_EXTRACT_LINKS_FROM_HTML_PAGE, i2);
    }

    public void setFeatures(long j) {
        this.features = j;
    }

    public void setFeatures1(long j) {
        this.features1 = j;
    }

    public void setForceEnableContextMenu(int i2) {
        setFeatureValueSingleBit(524288L, i2);
    }

    public void setForceEnableText(int i2) {
        setFeatureValueSingleBit(262144L, i2);
    }

    public void setForceZoom(int i2) {
        setFeatureValueSingleBit(131072L, i2);
    }

    public void setFourBitStore(long j) {
        this.fourBitStore = j;
    }

    public void setFourBitStore1(long j) {
        this.fourBitStore1 = j;
    }

    public void setFourBitStore2(long j) {
        this.fourBitStore2 = j;
    }

    public void setGenericCosmeticFiltersEnabled(int i2) {
        setFeatureValueSingleBit(FLAG_ENABLE_GENERIC_COSMETIC_FILTERS, i2);
    }

    public void setHttpsEverywhere(int i2) {
        setFeatureValueSingleBit(FLAG_HTTPS_EVERYWHERE, i2);
    }

    public WebsiteSettingsInfo setId(long j) {
        this.id = j;
        return this;
    }

    public void setIgnoreSSLErrors(int i2) {
        setFeatureValueSingleBit(2048L, i2);
    }

    public void setJavascript(int i2) {
        setFeatureValueSingleBit(4L, i2);
    }

    public void setLocationAccess(boolean z, int i2) {
        long j;
        int i3;
        if (z) {
            j = FLAG_LOCATION_ACCESS_INCOGNITO;
            i3 = 32;
        } else {
            j = FLAG_LOCATION_ACCESS;
            i3 = 36;
        }
        setFeatureValueFourBit(j, i2, i3);
    }

    public void setMaintainPipAspectRatio(int i2) {
        setFeatureValueSingleBit1(1L, i2);
    }

    public void setManual(boolean z) {
        this.manual = z;
    }

    public void setMatchVideoRefreshRate(int i2) {
        setFeatureValueSingleBit1(16L, i2);
    }

    public void setMediaPlaybackOnMinimize(int i2) {
        setFeatureValueFourBit(FLAG_MEDIA_PLAYBACK_ON_MINIMIZE, i2, 44);
    }

    public void setMediaPlaybackOnScreenLock(int i2) {
        setFeatureValueSingleBit1(4L, i2);
    }

    public void setMicrophoneAccess(boolean z, int i2) {
        long j;
        int i3;
        if (z) {
            j = FLAG_MICROPHONE_ACCESS_INCOGNITO;
            i3 = 24;
        } else {
            j = FLAG_MICROPHONE_ACCESS;
            i3 = 28;
        }
        setFeatureValueFourBit(j, i2, i3);
    }

    public void setNewTabBackground(int i2) {
        setFeatureValueSingleBit(32L, i2);
    }

    public void setOneBitStore(long j) {
        this.oneBitStore = j;
    }

    public void setOneBitStore1(long j) {
        this.oneBitStore1 = j;
    }

    public void setOpenNewWindow(int i2) {
        setFeatureValueSingleBit(8L, i2);
    }

    public void setOverlayLongPressSeek(int i2) {
        setFeatureValueSingleBit1(128L, i2);
    }

    public void setOverlayToolbarPosition(int i2) {
        setFeatureValueFourBit(FLAG_OVERLAY_TOOLBAR_POSITION, i2, 48);
    }

    public void setOverlayVideoPlayer(int i2) {
        setFeatureValueSingleBit(FLAG_OVERLAY_VIDEO_PLAYER, i2);
    }

    public void setOverviewModeEnabled(int i2) {
        setFeatureValueSingleBit(FLAG_OVERVIEW_MODE, i2);
    }

    public void setPageTranslation(int i2) {
        setFeatureValueFourBit(FLAG_PAGE_TRANSLATION, i2, 40);
    }

    public void setPasswordManagerEnabled(int i2) {
        setFeatureValueSingleBit(FLAG_PASSWORD_MANAGER, i2);
    }

    public void setPasswordSaveUpdatePromptEnabled(int i2) {
        setFeatureValueSingleBit1(2L, i2);
    }

    public void setPlayVideoLandscapeMode(int i2) {
        setFeatureValueSingleBit(65536L, i2);
    }

    public void setPopupHandling(int i2) {
        setFeatureValueFourBit(256L, i2, 4);
    }

    public void setPosition(int i2) {
        this.position = i2;
    }

    public void setPreviewOpenAllowed(int i2) {
        setFeatureValueSingleBit(FLAG_PREVIEW_OPEN_ALLOWED, i2);
    }

    public void setRemoveIdentifyingHeader(int i2) {
        setFeatureValueSingleBit(8192L, i2);
    }

    public void setReturn2IDMButtonAtBottom(int i2) {
        setFeatureValueSingleBit(FLAG_RETURN_IDM_FAB_BOTTOM, i2);
    }

    public void setSaveData(int i2) {
        setFeatureValueSingleBit(4096L, i2);
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setShowPageTitleInCapturedList(int i2) {
        setFeatureValueSingleBit(FLAG_SHOW_PAGE_TITLE_IN_CAPTURED_FILE_LIST, i2);
    }

    public void setSkipAdblockerScriptletsInCloudflareFrames(int i2) {
        setFeatureValueSingleBit1(8L, i2);
    }

    public void setSkipDownloadEditorDownloadOptionClick(int i2) {
        setFeatureValueSingleBit(FLAG_SKIP_EDITOR_DOWNLOAD_MENU_CLICK, i2);
    }

    public void setSkipDownloadEditorOnBrowserDownload(int i2) {
        setFeatureValueSingleBit(FLAG_SKIP_EDITOR_BROWSER_DOWNLOAD, i2);
    }

    public void setSkipDownloadEditorOnBrowserDownloadImageOption(int i2) {
        setFeatureValueSingleBit(FLAG_SKIP_EDITOR_BROWSER_DOWNLOAD_IMAGE_OPTION, i2);
    }

    public void setSkipDownloadEditorRowClick(int i2) {
        setFeatureValueSingleBit(FLAG_SKIP_EDITOR_ROW_CLICK, i2);
    }

    public void setTextZoom(int i2) {
        long j = this.features1;
        if (i2 < -1) {
            this.features1 = j & (-33);
        } else {
            this.features1 = j | 32;
            this.fourBitStore2 = (this.fourBitStore2 & (-1024)) | (i2 < 10 ? 0 : Math.min(i2, 999) + 1);
        }
    }

    public void setUseFileNameReturnedFromServerForImageDownload(int i2) {
        setFeatureValueSingleBit(FLAG_USE_FILENAME_RETURNED_FROM_SERVER_FOR_IMAGE_DOWNLOAD, i2);
    }

    public void setUseForSubDomain(boolean z) {
        setFeatureValueSingleBit(1L, z ? 1 : 0);
    }

    public void setUseWideViewportEnabled(int i2) {
        setFeatureValueSingleBit(FLAG_USE_WIDE_VIEWPORT, i2);
    }

    public void setUseragent(int i2) {
        setFeatureValueFourBit(64L, i2, 0);
    }

    public void setUseragentText(String str) {
        this.useragentText = str;
    }

    public void setWebsiteTitleAsFileName(int i2) {
        setFeatureValueSingleBit(FLAG_WEBSITE_TITLE_FILE_NAME, i2);
    }

    public String toJsonForServer() {
        return ((y92) p7.m8078().f11545).m10100(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.id);
        parcel.writeString(this.domain);
        parcel.writeLong(this.features);
        parcel.writeLong(this.oneBitStore);
        parcel.writeLong(this.fourBitStore);
        parcel.writeLong(this.fourBitStore1);
        parcel.writeLong(this.features1);
        parcel.writeLong(this.oneBitStore1);
        parcel.writeLong(this.fourBitStore2);
        parcel.writeString(this.useragentText);
        parcel.writeString(this.additionalResourceExtensions);
        parcel.writeString(this.additionalResourceContentTypes);
        parcel.writeByte(this.selected ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.position);
        parcel.writeByte(this.manual ? (byte) 1 : (byte) 0);
    }
}
