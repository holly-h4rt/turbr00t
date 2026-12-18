package acr.browser.lightning.utils;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.IncognitoActivity;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.database.BookmarkManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.aspsine.multithreaddownload.core.ToolbarMenuInfo;
import com.turbr00t.idm.R;
import i.d43;
import i.du2;
import i.md2;
import i.mz;
import i.p7;
import i.qe2;
import i.rz0;
import i.t8;
import i.xh0;
import i.y92;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ShortcutMenuStrip {
    public static final int BOTTOM = 3;
    public static final int CENTER = 4;
    public static final int FILL = 5;
    public static final int FIT = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 2;
    public static final int TOP = 1;
    private static final Map<Integer, du2> mIconMap;

    @md2("a")
    @xh0
    private String backGroundColor;

    @md2("b")
    @xh0
    private String iconColor;

    @md2("i")
    @xh0
    private int minItemHeightOrWidth;

    @md2("c")
    @xh0
    private String textColor;

    @md2("d")
    @xh0
    private int position = 0;

    @md2("e")
    @xh0
    private int gravity = 1;

    @md2("f")
    @xh0
    private int thickness = 40;

    @md2("g")
    @xh0
    private boolean enabled = false;

    @md2("h")
    @xh0
    private boolean enableLabel = false;

    @md2("j")
    @xh0
    private boolean hideOnScroll = false;
    private final AtomicBoolean loading = new AtomicBoolean(false);
    private final List<MenuStripInfo> menuItems = new ArrayList();
    private final AtomicBoolean refreshNormal = new AtomicBoolean(false);
    private final AtomicBoolean refreshIncognito = new AtomicBoolean(false);

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Action {
        public static final int ADD_BOOKMARK = 34;
        public static final int ADD_BOOKMARK_ALL_TABS = 72;
        public static final int ADD_HOME_SCREEN = 25;
        public static final int ADD_TO_SHORTCUTS = 93;
        public static final int BATCH_DOWNLOAD = 69;
        public static final int BOOKMARKLET = 49;
        public static final int BOOKMARKS = 26;
        public static final int CAPTURED_DOWNLOADS = 76;
        public static final int CLEAR_BROWSING_DATA = 17;
        public static final int CLONE_TAB = 13;
        public static final int CLOSE_ALL_TABS = 6;
        public static final int CLOSE_CURRENT_TAB = 7;
        public static final int CLOSE_OTHER_TABS = 8;
        public static final int CONNECT_VPN = 80;
        public static final int COPY_ALL_TAB_LINKS = 74;
        public static final int COPY_LINK = 24;
        public static final int DARK_MODE = 2;
        public static final int DISABLED_FILTERS = 106;
        public static final int DISCONNECT_VPN = 81;
        public static final int DOMAIN_APP_MAPPING = 102;
        public static final int DOWNLOAD_COUNTER = 54;
        public static final int DOWNLOAD_FROM_CLIPBOARD = 67;
        public static final int DRM_PROTECTED_PLAY = 39;
        public static final int ENTER_BACKGROUND_PLAY = 89;
        public static final int ENTER_PIP_MODE = 88;
        public static final int EXIT_APP = 51;
        public static final int EXIT_BROWSER = 9;
        public static final int FIND_IN_PAGE = 23;
        public static final int FIX_CLOUDFLARE_ISSUE = 78;
        public static final int FORCE_VIDEO_FULLSCREEN = 91;
        public static final int FULLSCREEN = 47;
        public static final int GO_BACK = 40;
        public static final int GO_FORWARD = 41;
        public static final int GRABBER = 14;
        public static final int HAND_MODE = 44;
        public static final int HIDE_ELEMENT = 87;
        public static final int HIDE_STATUS_BAR = 46;
        public static final int HISTORY = 15;
        public static final int HOME_PAGE = 43;
        public static final int HOSTS_MANAGEMENT = 29;
        public static final int HOSTS_WHITELIST = 105;
        public static final int IDM_SETTINGS = 50;
        public static final int IMPORT_COOKIES = 77;
        public static final int INCOGNITO_SAVE_OPEN_TABS = 64;
        public static final int LOAD_ALL_LAZY_TABS = 63;
        public static final int LOGIN_USING_EXTERNAL_BROWSER = 12;
        public static final int MANAGE_HIDE_ELEMENTS = 92;
        public static final int MANUAL_FILTERS = 103;
        public static final int MENU_STRIP_SETTING = 1;
        public static final int NEW_TAB = 3;
        public static final int OPEN_DOWNLOAD_FOLDER = 65;
        public static final int OPEN_IN_APP = 68;
        public static final int OPEN_LAST_CLOSED_TAB = 66;
        public static final int OPEN_TAB_DRAWER = 60;
        public static final int OPEN_URLS_FROM_CLIPBOARD = 16;
        public static final int OPEN_URL_EDITOR = 45;
        public static final int PASSWORD_MANAGER = 90;
        public static final int POPUP_HANDLING = 38;
        public static final int PRINT_PAGE = 20;
        public static final int READER_MODE = 28;
        public static final int READ_ALOUD = 48;
        public static final int REFRESH_PAGE = 42;
        public static final int RELOAD_ALL_TABS = 62;
        public static final int REMEMBER_TABS_EXIT_APP = 52;
        public static final int REMEMBER_TABS_EXIT_BROWSER = 10;
        public static final int RETURN_IDM = 5;
        public static final int SAVED_PAGES = 22;
        public static final int SAVE_PAGE = 21;
        public static final int SCAN_QR_CODE = 11;
        public static final int SCROLL_PAGE_2_BOTTOM = 84;
        public static final int SCROLL_PAGE_2_TOP = 83;
        public static final int SEARCH = 75;
        public static final int SEARCH_ENGINE = 36;
        public static final int SETTINGS = 32;
        public static final int SETTINGS_ACCESSIBILITY = 100;
        public static final int SETTINGS_ADVANCED = 101;
        public static final int SETTINGS_BOOKMARKS = 96;
        public static final int SETTINGS_DISPLAY = 97;
        public static final int SETTINGS_GENERAL = 94;
        public static final int SETTINGS_MEDIA = 95;
        public static final int SETTINGS_PRIVACY = 98;
        public static final int SETTINGS_SEARCH = 33;
        public static final int SHARE_LINK = 27;
        public static final int SHARE_LINK_TO_BROWSER = 71;
        public static final int SITE_SETTINGS = 30;
        public static final int SITE_SETTINGS_WEBSITE = 31;
        public static final int SWITCH_TAB = 4;
        public static final int SWITCH_TO_NEXT_TAB = 56;
        public static final int SWITCH_TO_PREVIOUS_TAB = 55;
        public static final int TEXT_SIZE = 37;
        public static final int TOGGLE_DESKTOP_MODE = 53;
        public static final int TOGGLE_VPN = 79;
        public static final int TRANSLATE_PAGE = 86;
        public static final int URL_BACK_STACK = 57;
        public static final int URL_FORWARD_STACK = 58;
        public static final int URL_FULL_STACK = 59;
        public static final int USERSCRIPTS = 85;
        public static final int USERSCRIPT_INJECTED_MENU = 82;
        public static final int USERSCRIPT_LOGS = 107;
        public static final int USER_AGENT = 35;
        public static final int VIEW_ALL_PAGE_SOURCES_WITH = 70;
        public static final int VIEW_PAGE_RESOURCES = 61;
        public static final int VIEW_PAGE_SOURCE = 18;
        public static final int VIEW_PAGE_SOURCE_WITH = 19;
        public static final int WEBPAGE_SHORTCUT = 73;
        public static final int WEBSITE_PERMISSIONS = 99;
        public static final int WEBSITE_WHITELIST = 104;
    }

    static {
        Integer valueOf = Integer.valueOf(R.drawable.ic_action_userscripts_light);
        Integer valueOf2 = Integer.valueOf(R.drawable.ic_action_open_in_app_dark);
        Integer valueOf3 = Integer.valueOf(R.drawable.ic_action_open_in_app_light);
        Integer valueOf4 = Integer.valueOf(R.drawable.ic_action_desktop_dark);
        Integer valueOf5 = Integer.valueOf(R.drawable.ic_action_desktop_light);
        Integer valueOf6 = Integer.valueOf(R.drawable.ic_action_hosts_management_dark);
        Integer valueOf7 = Integer.valueOf(R.drawable.ic_action_hosts_management_light);
        Integer valueOf8 = Integer.valueOf(R.drawable.ic_action_share_dark);
        Integer valueOf9 = Integer.valueOf(R.drawable.ic_action_share_light);
        Integer valueOf10 = Integer.valueOf(R.drawable.ic_action_filled_star_dark);
        Integer valueOf11 = Integer.valueOf(R.drawable.ic_action_filled_star_light);
        Integer valueOf12 = Integer.valueOf(R.drawable.ic_action_add_home_dark);
        Integer valueOf13 = Integer.valueOf(R.drawable.ic_action_add_home_light);
        Integer valueOf14 = Integer.valueOf(R.drawable.ic_action_copy_dark);
        Integer valueOf15 = Integer.valueOf(R.drawable.ic_action_copy_light);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        mIconMap = linkedHashMap;
        linkedHashMap.size();
        linkedHashMap.put(1, new du2(Integer.valueOf(R.drawable.ic_action_strip_settings_light), Integer.valueOf(R.drawable.ic_action_strip_settings_dark), Integer.valueOf(R.string.shortcut_menu_strip_setting)));
        try {
            if (rz0.m9014("FORCE_DARK")) {
                linkedHashMap.put(2, new du2(Integer.valueOf(R.drawable.ic_action_dark_mode_light), Integer.valueOf(R.drawable.ic_action_dark_mode_dark), Integer.valueOf(R.string.toggle_dark_mode_browser)));
            }
        } catch (Throwable unused) {
        }
        Map<Integer, du2> map = mIconMap;
        map.put(3, new du2(Integer.valueOf(R.drawable.ic_action_plus_light), Integer.valueOf(R.drawable.ic_action_plus_dark), Integer.valueOf(R.string.action_new_tab)));
        map.put(4, new du2(Integer.valueOf(R.drawable.ic_action_incognito_light), Integer.valueOf(R.drawable.ic_action_incognito), Integer.valueOf(R.string.switch_incognito_normal)));
        map.put(5, new du2(Integer.valueOf(R.drawable.idm_notification), Integer.valueOf(R.drawable.idm_notification_white), Integer.valueOf(R.string.return_to_idm)));
        map.put(7, new du2(Integer.valueOf(R.drawable.ic_action_close_tab_current_light), Integer.valueOf(R.drawable.ic_action_close_tab_current_dark), Integer.valueOf(R.string.close_tab)));
        map.put(6, new du2(Integer.valueOf(R.drawable.ic_action_close_tab_all_light), Integer.valueOf(R.drawable.ic_action_close_tab_all_dark), Integer.valueOf(R.string.close_all_tabs)));
        map.put(8, new du2(Integer.valueOf(R.drawable.ic_action_close_tab_other_light), Integer.valueOf(R.drawable.ic_action_close_tab_other_dark), Integer.valueOf(R.string.close_other_tabs)));
        map.put(9, new du2(Integer.valueOf(R.drawable.ic_action_exit_browser_light), Integer.valueOf(R.drawable.ic_action_exit_browser_dark), Integer.valueOf(R.string.exit_browser)));
        map.put(10, new du2(Integer.valueOf(R.drawable.ic_action_remember_exit_browser_light), Integer.valueOf(R.drawable.ic_action_remember_exit_browser_dark), Integer.valueOf(R.string.remember_tabs_exit_browser)));
        map.put(51, new du2(Integer.valueOf(R.drawable.ic_action_exit_light), Integer.valueOf(R.drawable.ic_action_exit_dark), Integer.valueOf(R.string.exit_app)));
        map.put(52, new du2(Integer.valueOf(R.drawable.ic_action_remember_exit_light), Integer.valueOf(R.drawable.ic_action_remember_exit_dark), Integer.valueOf(R.string.remember_tabs_exit_app)));
        map.put(11, new du2(Integer.valueOf(R.drawable.ic_action_scan_qr_light), Integer.valueOf(R.drawable.ic_action_scan_qr_dark), Integer.valueOf(R.string.scan_qr_code)));
        map.put(12, new du2(Integer.valueOf(R.drawable.ic_action_login_light), Integer.valueOf(R.drawable.ic_action_login_dark), Integer.valueOf(R.string.login_external_browser)));
        map.put(13, new du2(Integer.valueOf(R.drawable.ic_action_clone_light), Integer.valueOf(R.drawable.ic_action_clone_dark), Integer.valueOf(R.string.clone_tab)));
        map.put(14, new du2(Integer.valueOf(R.drawable.ic_action_grabber_light), Integer.valueOf(R.drawable.ic_action_grabber_dark), Integer.valueOf(R.string.grabber)));
        map.put(15, new du2(Integer.valueOf(R.drawable.ic_history_light), Integer.valueOf(R.drawable.ic_history_dark), Integer.valueOf(R.string.action_history)));
        map.put(16, new du2(Integer.valueOf(R.drawable.ic_action_clipboard_light), Integer.valueOf(R.drawable.ic_action_clipboard_dark), Integer.valueOf(R.string.open_tab_from_clipboard)));
        map.put(17, new du2(Integer.valueOf(R.drawable.ic_action_clean_light), Integer.valueOf(R.drawable.ic_action_clean_dark), Integer.valueOf(R.string.clear_browsing_data)));
        map.put(18, new du2(Integer.valueOf(R.drawable.ic_action_page_source_light), Integer.valueOf(R.drawable.ic_action_page_source_dark), Integer.valueOf(R.string.view_page_source)));
        map.put(19, new du2(Integer.valueOf(R.drawable.ic_action_page_source_ext_light), Integer.valueOf(R.drawable.ic_action_page_source_ext_dark), Integer.valueOf(R.string.view_page_source_with)));
        map.put(20, new du2(Integer.valueOf(R.drawable.ic_action_print_light), Integer.valueOf(R.drawable.ic_action_print_dark), Integer.valueOf(R.string.print_page)));
        map.put(21, new du2(Integer.valueOf(R.drawable.ic_action_save_page_light), Integer.valueOf(R.drawable.ic_action_save_page_dark), Integer.valueOf(R.string.save_page)));
        map.put(22, new du2(Integer.valueOf(R.drawable.ic_action_archive_light), Integer.valueOf(R.drawable.ic_action_archive_dark), Integer.valueOf(R.string.saved_pages)));
        map.put(23, new du2(Integer.valueOf(R.drawable.ic_action_find_text_light), Integer.valueOf(R.drawable.ic_action_find_text_dark), Integer.valueOf(R.string.action_find)));
        map.put(24, new du2(valueOf15, valueOf14, Integer.valueOf(R.string.dialog_copy_link)));
        map.put(25, new du2(valueOf13, valueOf12, Integer.valueOf(R.string.add_home_screen)));
        map.put(93, new du2(valueOf13, valueOf12, Integer.valueOf(R.string.action_add_to_shortcuts)));
        map.put(26, new du2(valueOf11, valueOf10, Integer.valueOf(R.string.action_bookmarks)));
        map.put(27, new du2(valueOf9, valueOf8, Integer.valueOf(R.string.share_link)));
        map.put(71, new du2(valueOf9, valueOf8, Integer.valueOf(R.string.share_link_to_broswer)));
        map.put(28, new du2(Integer.valueOf(R.drawable.ic_action_reader_mode_light), Integer.valueOf(R.drawable.ic_action_reader_mode_dark), Integer.valueOf(R.string.reading_mode)));
        map.put(29, new du2(valueOf7, valueOf6, Integer.valueOf(R.string.hosts_and_filters)));
        map.put(30, new du2(Integer.valueOf(R.drawable.ic_action_site_settings_light), Integer.valueOf(R.drawable.ic_action_site_settings_dark), Integer.valueOf(R.string.site_settings_list)));
        map.put(31, new du2(Integer.valueOf(R.drawable.ic_action_add_site_settings_light), Integer.valueOf(R.drawable.ic_action_add_site_settings_dark), Integer.valueOf(R.string.site_settings)));
        map.put(32, new du2(Integer.valueOf(R.drawable.ic_action_settings_small_light), Integer.valueOf(R.drawable.ic_action_settings_small_dark), Integer.valueOf(R.string.browser_settings)));
        map.put(94, new du2(Integer.valueOf(R.drawable.ic_general_light), Integer.valueOf(R.drawable.ic_general_dark), Integer.valueOf(R.string.settings_general)));
        map.put(95, new du2(Integer.valueOf(R.drawable.ic_action_video_light), Integer.valueOf(R.drawable.ic_action_video_dark), Integer.valueOf(R.string.settings_media)));
        map.put(96, new du2(valueOf11, valueOf10, Integer.valueOf(R.string.bookmark_settings)));
        map.put(97, new du2(valueOf5, valueOf4, Integer.valueOf(R.string.settings_display)));
        map.put(98, new du2(Integer.valueOf(R.drawable.ic_action_privacy_light), Integer.valueOf(R.drawable.ic_action_privacy_dark), Integer.valueOf(R.string.settings_privacy)));
        map.put(99, new du2(Integer.valueOf(R.drawable.ic_action_permission_light), Integer.valueOf(R.drawable.ic_action_permission_dark), Integer.valueOf(R.string.website_permissions)));
        map.put(100, new du2(Integer.valueOf(R.drawable.ic_action_accessibility_light), Integer.valueOf(R.drawable.ic_action_accessibility_dark), Integer.valueOf(R.string.accessibility_settings)));
        map.put(101, new du2(Integer.valueOf(R.drawable.ic_advanced_light), Integer.valueOf(R.drawable.ic_advanced_dark), Integer.valueOf(R.string.settings_advanced)));
        map.put(102, new du2(valueOf3, valueOf2, Integer.valueOf(R.string.domain_to_app_mapping)));
        map.put(103, new du2(Integer.valueOf(R.drawable.ic_action_filter_light), Integer.valueOf(R.drawable.ic_action_filter_dark), Integer.valueOf(R.string.manual_filters)));
        map.put(104, new du2(Integer.valueOf(R.drawable.ic_action_ad_whitelist_light), Integer.valueOf(R.drawable.ic_action_ad_whitelist_dark), Integer.valueOf(R.string.manage_website_whitelist)));
        map.put(105, new du2(valueOf7, valueOf6, Integer.valueOf(R.string.manage_hosts_whitelist)));
        map.put(106, new du2(Integer.valueOf(R.drawable.ic_action_block_light), Integer.valueOf(R.drawable.ic_action_block_dark), Integer.valueOf(R.string.manage_disabled_filters)));
        map.put(107, new du2(valueOf, Integer.valueOf(R.drawable.ic_action_userscripts_dark), Integer.valueOf(R.string.userscript_logs)));
        map.put(33, new du2(Integer.valueOf(R.drawable.ic_action_settings_search_light), Integer.valueOf(R.drawable.ic_action_settings_search_dark), Integer.valueOf(R.string.settings_search)));
        map.put(34, new du2(Integer.valueOf(R.drawable.ic_action_add_bookmark_light), Integer.valueOf(R.drawable.ic_action_add_bookmark_dark), Integer.valueOf(R.string.action_add_bookmark)));
        map.put(72, new du2(Integer.valueOf(R.drawable.ic_action_add_bookmark_all_light), Integer.valueOf(R.drawable.ic_action_add_bookmark_all_dark), Integer.valueOf(R.string.bookmark_all_tabs)));
        map.put(35, new du2(Integer.valueOf(R.drawable.ic_action_user_agent_light), Integer.valueOf(R.drawable.ic_action_user_agent_dark), Integer.valueOf(R.string.title_user_agent)));
        map.put(36, new du2(Integer.valueOf(R.drawable.ic_action_search_engine_light), Integer.valueOf(R.drawable.ic_action_search_engine_dark), Integer.valueOf(R.string.title_search_engine)));
        map.put(37, new du2(Integer.valueOf(R.drawable.ic_action_text_size_light), Integer.valueOf(R.drawable.ic_action_text_size_dark), Integer.valueOf(R.string.title_text_size)));
        map.put(38, new du2(Integer.valueOf(R.drawable.ic_action_popup_blocker_light), Integer.valueOf(R.drawable.ic_action_popup_blocker_dark), Integer.valueOf(R.string.popup_handling)));
        map.put(39, new du2(Integer.valueOf(R.drawable.ic_action_drm_light), Integer.valueOf(R.drawable.ic_action_drm_dark), Integer.valueOf(R.string.drm_protected_video_handling)));
        map.put(40, new du2(Integer.valueOf(R.drawable.ic_action_arrow_back_light), Integer.valueOf(R.drawable.ic_action_arrow_back_dark), Integer.valueOf(R.string.go_back)));
        map.put(41, new du2(Integer.valueOf(R.drawable.ic_action_arrow_forward_light), Integer.valueOf(R.drawable.ic_action_arrow_forward_dark), Integer.valueOf(R.string.go_forward)));
        map.put(42, new du2(Integer.valueOf(R.drawable.ic_action_refresh_light), Integer.valueOf(R.drawable.ic_action_refresh_dark), Integer.valueOf(R.string.refresh_page)));
        map.put(43, new du2(Integer.valueOf(R.drawable.ic_action_home_light), Integer.valueOf(R.drawable.ic_action_home_dark), Integer.valueOf(R.string.home)));
        map.put(44, new du2(Integer.valueOf(R.drawable.ic_action_hand_light), Integer.valueOf(R.drawable.ic_action_hand_dark), Integer.valueOf(R.string.title_hand_mode)));
        map.put(45, new du2(Integer.valueOf(R.drawable.ic_action_link_light), Integer.valueOf(R.drawable.ic_action_link_dark), Integer.valueOf(R.string.open_page_url_download_editor)));
        map.put(46, new du2(Integer.valueOf(R.drawable.ic_action_hide_status_bar_light), Integer.valueOf(R.drawable.ic_action_hide_status_bar_dark), Integer.valueOf(R.string.fullScreenOption)));
        map.put(47, new du2(Integer.valueOf(R.drawable.ic_action_fullscreen_light), Integer.valueOf(R.drawable.ic_action_fullscreen_dark), Integer.valueOf(R.string.fullscreen)));
        map.put(48, new du2(Integer.valueOf(R.drawable.ic_action_speak_light), Integer.valueOf(R.drawable.ic_action_speak_dark), Integer.valueOf(R.string.read_webpage_aloud)));
        map.put(49, new du2(Integer.valueOf(R.drawable.ic_action_bookmarklet_light), Integer.valueOf(R.drawable.ic_action_bookmarklet_dark), Integer.valueOf(R.string.bookmarklet)));
        map.put(50, new du2(Integer.valueOf(R.drawable.ic_action_idm_settings_light), Integer.valueOf(R.drawable.ic_action_idm_settings_dark), Integer.valueOf(R.string.idm_settings)));
        map.put(53, new du2(valueOf5, valueOf4, Integer.valueOf(R.string.toggle_desktop_mode)));
        map.put(55, new du2(Integer.valueOf(R.drawable.ic_action_switch_previous_tab_light), Integer.valueOf(R.drawable.ic_action_switch_previous_tab_dark), Integer.valueOf(R.string.switch_to_previous_tab)));
        map.put(56, new du2(Integer.valueOf(R.drawable.ic_action_switch_next_tab_light), Integer.valueOf(R.drawable.ic_action_switch_next_tab_dark), Integer.valueOf(R.string.switch_to_next_tab)));
        map.put(57, new du2(Integer.valueOf(R.drawable.ic_action_url_back_stack_light), Integer.valueOf(R.drawable.ic_action_url_back_stack_dark), Integer.valueOf(R.string.url_back_stack)));
        map.put(58, new du2(Integer.valueOf(R.drawable.ic_action_url_forward_stack_light), Integer.valueOf(R.drawable.ic_action_url_forward_stack_dark), Integer.valueOf(R.string.url_forward_stack)));
        map.put(59, new du2(Integer.valueOf(R.drawable.ic_action_url_full_stack_light), Integer.valueOf(R.drawable.ic_action_url_full_stack_dark), Integer.valueOf(R.string.url_stack)));
        map.put(60, new du2(Integer.valueOf(R.drawable.ic_action_tab_light), Integer.valueOf(R.drawable.ic_action_tab_dark), Integer.valueOf(R.string.tabs)));
        map.put(61, new du2(Integer.valueOf(R.drawable.ic_action_view_page_resources_light), Integer.valueOf(R.drawable.ic_action_view_page_resources_dark), Integer.valueOf(R.string.view_page_resources)));
        map.put(62, new du2(Integer.valueOf(R.drawable.ic_action_refresh_all_light), Integer.valueOf(R.drawable.ic_action_refresh_all_dark), Integer.valueOf(R.string.reload_all_tabs)));
        map.put(63, new du2(Integer.valueOf(R.drawable.ic_action_refresh_lazy_light), Integer.valueOf(R.drawable.ic_action_refresh_lazy_dark), Integer.valueOf(R.string.load_all_lazy_tabs)));
        map.put(64, new du2(Integer.valueOf(R.drawable.ic_action_regular_save_light), Integer.valueOf(R.drawable.ic_action_regular_save_dark), Integer.valueOf(R.string.save_open_tabs_restore_next_launch)));
        map.put(65, new du2(Integer.valueOf(R.drawable.ic_action_browse_folder_light), Integer.valueOf(R.drawable.ic_action_browse_folder_dark), Integer.valueOf(R.string.open_download_folder)));
        map.put(66, new du2(Integer.valueOf(R.drawable.ic_action_undo_closed_tab_light), Integer.valueOf(R.drawable.ic_action_undo_closed_tab_dark), Integer.valueOf(R.string.open_last_closed_tab)));
        map.put(67, new du2(Integer.valueOf(R.drawable.ic_action_download_clipboard_light), Integer.valueOf(R.drawable.ic_action_download_clipboard_dark), Integer.valueOf(R.string.download_link_from_clipboard)));
        map.put(68, new du2(valueOf3, valueOf2, Integer.valueOf(R.string.open_in_app)));
        map.put(69, new du2(Integer.valueOf(R.drawable.ic_action_batch_download_light), Integer.valueOf(R.drawable.ic_action_batch_download_dark), Integer.valueOf(R.string.batch_download)));
        map.put(70, new du2(Integer.valueOf(R.drawable.ic_action_page_source_all_ext_light), Integer.valueOf(R.drawable.ic_action_page_source_all_ext_dark), Integer.valueOf(R.string.view_all_page_sources_with)));
        map.put(73, new du2(Integer.valueOf(R.drawable.ic_action_web_light), Integer.valueOf(R.drawable.ic_action_web_dark), Integer.valueOf(R.string.webpage_shortcut)));
        map.put(74, new du2(valueOf15, valueOf14, Integer.valueOf(R.string.copy_all_tab_links)));
        map.put(75, new du2(Integer.valueOf(R.drawable.ic_action_search_light), Integer.valueOf(R.drawable.ic_action_search_dark), Integer.valueOf(R.string.search_hint)));
        map.put(76, new du2(Integer.valueOf(R.drawable.ic_action_toolbar_download_light), Integer.valueOf(R.drawable.ic_action_toolbar_download), Integer.valueOf(R.string.captured_links)));
        map.put(77, new du2(Integer.valueOf(R.drawable.ic_action_cookie_light), Integer.valueOf(R.drawable.ic_action_cookie_dark), Integer.valueOf(R.string.import_cookies)));
        map.put(78, new du2(Integer.valueOf(R.drawable.ic_action_cloudflare_light), Integer.valueOf(R.drawable.ic_action_cloudflare_dark), Integer.valueOf(R.string.fix_cloudflare_issue)));
        map.put(82, new du2(Integer.valueOf(R.drawable.ic_action_extension_light), Integer.valueOf(R.drawable.ic_action_extension_dark), Integer.valueOf(R.string.menu_injected_by_userscripts)));
        map.put(83, new du2(Integer.valueOf(R.drawable.ic_action_scroll_top_light), Integer.valueOf(R.drawable.ic_action_scroll_top_dark), Integer.valueOf(R.string.scroll_to_top)));
        map.put(84, new du2(Integer.valueOf(R.drawable.ic_action_scroll_bottom_light), Integer.valueOf(R.drawable.ic_action_scroll_bottom_dark), Integer.valueOf(R.string.scroll_to_bottom)));
        map.put(85, new du2(valueOf, Integer.valueOf(R.drawable.ic_action_userscripts_dark), Integer.valueOf(R.string.userscripts)));
        map.put(86, new du2(Integer.valueOf(R.drawable.ic_action_translate_light), Integer.valueOf(R.drawable.ic_action_translate_dark), Integer.valueOf(R.string.translate_page)));
        map.put(79, new du2(Integer.valueOf(R.drawable.ic_action_toggle_vpn_light), Integer.valueOf(R.drawable.ic_action_toggle_vpn_dark), Integer.valueOf(R.string.toggle_custom_dns)));
        map.put(80, new du2(Integer.valueOf(R.drawable.ic_action_connect_vpn_light), Integer.valueOf(R.drawable.ic_action_connect_vpn_dark), Integer.valueOf(R.string.connect_custom_dns)));
        map.put(81, new du2(Integer.valueOf(R.drawable.ic_action_disconnect_vpn_light), Integer.valueOf(R.drawable.ic_action_disconnect_vpn_dark), Integer.valueOf(R.string.disconnect_custom_dns)));
        map.put(87, new du2(Integer.valueOf(R.drawable.ic_action_hide_element_light), Integer.valueOf(R.drawable.ic_action_hide_element_dark), Integer.valueOf(R.string.hide_element)));
        map.put(92, new du2(Integer.valueOf(R.drawable.ic_action_manage_hide_elements_light), Integer.valueOf(R.drawable.ic_action_manage_hide_elements_dark), Integer.valueOf(R.string.manage_hide_elements)));
        map.put(91, new du2(Integer.valueOf(R.drawable.ic_action_fullscreen_light), Integer.valueOf(R.drawable.ic_action_fullscreen_dark), Integer.valueOf(R.string.force_video_fullscreen)));
        map.put(88, new du2(Integer.valueOf(R.drawable.ic_action_pip_mode_light), Integer.valueOf(R.drawable.ic_action_pip_mode_dark), Integer.valueOf(R.string.action_enter_pip)));
        map.put(89, new du2(Integer.valueOf(R.drawable.ic_action_background_play_light), Integer.valueOf(R.drawable.ic_action_background_play_dark), Integer.valueOf(R.string.action_background_play)));
        map.put(90, new du2(Integer.valueOf(R.drawable.ic_action_password_manager_light), Integer.valueOf(R.drawable.ic_action_password_manager_dark), Integer.valueOf(R.string.password_manager)));
    }

    public static du2 getDefaultIconAndNameByAction(int i2) {
        return getIconsAndName(d43.f4112, i2);
    }

    public static ToolbarMenuInfo getDownloadCounterInfo() {
        ToolbarMenuInfo toolbarMenuInfo = new ToolbarMenuInfo();
        toolbarMenuInfo.setActionId(54);
        toolbarMenuInfo.setIconResLight(R.drawable.ic_download_light);
        toolbarMenuInfo.setIconResDark(R.drawable.ic_download_dark);
        toolbarMenuInfo.setLabelRes(R.string.download_button);
        toolbarMenuInfo.setSelected(d43.m4567(d43.f4112).f11318);
        return toolbarMenuInfo;
    }

    private static du2 getIconsAndName(Context context, int i2) {
        if (i2 != 5) {
            return mIconMap.get(Integer.valueOf(i2));
        }
        int m9241 = t8.m9241(context);
        return new du2(Integer.valueOf(t8.m9244(m9241, false)), Integer.valueOf(t8.m9244(m9241, true)), Integer.valueOf(R.string.return_to_idm));
    }

    public static List<MenuStripInfo> getItemsForSelection(Context context, BookmarkManager bookmarkManager) {
        Map<Integer, du2> map = mIconMap;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<Integer, du2> entry : map.entrySet()) {
            if (entry.getKey().intValue() != 73 && entry.getKey().intValue() != 49) {
                du2 iconsAndName = getIconsAndName(context, entry.getKey().intValue());
                MenuStripInfo labelRes = new MenuStripInfo().setActionId(entry.getKey().intValue()).setIconResLight(((Integer) iconsAndName.f4618).intValue()).setIconResDark(((Integer) iconsAndName.f4617).intValue()).setLabelRes(((Integer) iconsAndName.f4619).intValue());
                if (labelRes.getActionId() == 64) {
                    labelRes.setLabelAdditional(context.getString(R.string.incognito));
                }
                arrayList.add(labelRes);
            }
        }
        int i2 = 1;
        if (bookmarkManager != null) {
            for (BookMarkItem bookMarkItem : bookmarkManager.getAllJavascriptBookmarks(context, true)) {
                arrayList.add(new MenuStripInfo().setActionId(49).setData(bookMarkItem.getUuid()).setIconResLight(R.drawable.ic_action_bookmarklet_light).setIconResDark(R.drawable.ic_action_bookmarklet_dark).setLabelRes(R.string.bookmarklet).setLabelAdditional(bookMarkItem.getTitle()));
            }
        }
        Collections.sort(arrayList, new qe2(context, i2));
        return arrayList;
    }

    public static List<ToolbarMenuInfo> getItemsForSelectionToolbar(Context context, BookmarkManager bookmarkManager) {
        Map<Integer, du2> map = mIconMap;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<Integer, du2> entry : map.entrySet()) {
            if (entry.getKey().intValue() != 73 && entry.getKey().intValue() != 49) {
                ToolbarMenuInfo toolbarMenuInfo = new ToolbarMenuInfo();
                du2 iconsAndName = getIconsAndName(context, entry.getKey().intValue());
                toolbarMenuInfo.setActionId(entry.getKey().intValue()).setIconResLight(((Integer) iconsAndName.f4618).intValue()).setIconResDark(((Integer) iconsAndName.f4617).intValue()).setLabelRes(((Integer) iconsAndName.f4619).intValue());
                if (toolbarMenuInfo.getActionId() == 64) {
                    toolbarMenuInfo.setLabelAdditional(context.getString(R.string.incognito));
                }
                arrayList.add(toolbarMenuInfo);
            }
        }
        if (bookmarkManager != null) {
            for (BookMarkItem bookMarkItem : bookmarkManager.getAllJavascriptBookmarks(context, true)) {
                ToolbarMenuInfo toolbarMenuInfo2 = new ToolbarMenuInfo();
                toolbarMenuInfo2.setActionId(49).setData(bookMarkItem.getUuid()).setIconResLight(R.drawable.ic_action_bookmarklet_light).setIconResDark(R.drawable.ic_action_bookmarklet_dark).setLabelRes(R.string.bookmarklet).setLabelAdditional(bookMarkItem.getTitle());
                arrayList.add(toolbarMenuInfo2);
            }
        }
        Collections.sort(arrayList, new qe2(context, 0));
        return arrayList;
    }

    public static MenuStripInfo getWebpageShortcut() {
        du2 du2Var = mIconMap.get(73);
        return new MenuStripInfo(73, null, "", false, ((Integer) du2Var.f4618).intValue(), ((Integer) du2Var.f4617).intValue(), ((Integer) du2Var.f4619).intValue(), null, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getItemsForSelection$0(Context context, MenuStripInfo menuStripInfo, MenuStripInfo menuStripInfo2) {
        return d43.m4389(menuStripInfo.getName(context).toString(), menuStripInfo2.getName(context).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getItemsForSelectionToolbar$1(Context context, ToolbarMenuInfo toolbarMenuInfo, ToolbarMenuInfo toolbarMenuInfo2) {
        return d43.m4389(toolbarMenuInfo.getName(context).toString(), toolbarMenuInfo2.getName(context).toString());
    }

    public static ShortcutMenuStrip newInstance() {
        return new ShortcutMenuStrip();
    }

    public static ShortcutMenuStrip newInstance(String str) {
        return TextUtils.isEmpty(str) ? new ShortcutMenuStrip() : (ShortcutMenuStrip) ((y92) p7.m8078().f11545).m10087(ShortcutMenuStrip.class, str);
    }

    public static Bitmap tryGetBitmap(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return BitmapFactory.decodeFile(str);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public void addMenuStripSettingIfEmpty() {
        if (this.menuItems.size() == 0) {
            this.menuItems.add(new MenuStripInfo(1, null, "", false, R.drawable.ic_action_strip_settings_light, R.drawable.ic_action_strip_settings_dark, R.string.shortcut_menu_strip_setting, null, null, false));
        }
    }

    public String getBackGroundColor() {
        return this.backGroundColor;
    }

    public int getGravity() {
        return this.gravity;
    }

    public String getIconColor() {
        return this.iconColor;
    }

    public List<MenuStripInfo> getMenuItems() {
        return this.menuItems;
    }

    public List<MenuStripInfo> getMenuItemsCopy(boolean z) {
        ArrayList arrayList = new ArrayList(this.menuItems.size());
        Iterator<MenuStripInfo> it = this.menuItems.iterator();
        if (z) {
            while (it.hasNext()) {
                arrayList.add(it.next().copySettingsOnly());
            }
        } else {
            while (it.hasNext()) {
                MenuStripInfo next = it.next();
                if (next.getActionId() != 64) {
                    arrayList.add(next.copySettingsOnly());
                }
            }
        }
        return arrayList;
    }

    public int getMinItemHeightOrWidth() {
        return this.minItemHeightOrWidth;
    }

    public int getMinItemHeightOrWidthPixel() {
        return d43.m4435(this.minItemHeightOrWidth);
    }

    public int getPosition() {
        return this.position;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public int getThickness() {
        return this.thickness;
    }

    public int getThicknessPixel() {
        return d43.m4435(this.thickness);
    }

    public int getThicknessResolved(Resources resources) {
        float integer;
        int i2 = this.thickness;
        if (i2 > 0) {
            integer = i2;
        } else {
            integer = resources.getInteger(this.enableLabel ? R.integer.menustrip_label_min_width : R.integer.menustrip_no_label_min_width);
        }
        return d43.m4435(integer);
    }

    public boolean hasMenu() {
        return this.menuItems.size() > 0;
    }

    public boolean isEnableLabel() {
        return this.enableLabel;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isHideOnScroll() {
        return this.hideOnScroll;
    }

    public boolean isHorizontal() {
        int i2 = this.position;
        return i2 == 1 || i2 == 3;
    }

    public boolean isLoading() {
        return this.loading.get();
    }

    public boolean isRefresh(BrowserActivity browserActivity) {
        return (browserActivity instanceof IncognitoActivity ? this.refreshIncognito : this.refreshNormal).get();
    }

    public void loadMenuItems(Context context, BookmarkManager bookmarkManager) {
        du2 iconsAndName;
        BookMarkItem bookMarkItem;
        try {
            this.loading.set(true);
            this.menuItems.clear();
            ArrayList m7407 = mz.m7342(context).m7407();
            List<BookMarkItem> allJavascriptBookmarks = bookmarkManager.getAllJavascriptBookmarks(context, false);
            HashMap hashMap = new HashMap(allJavascriptBookmarks.size());
            for (BookMarkItem bookMarkItem2 : allJavascriptBookmarks) {
                if (!TextUtils.isEmpty(bookMarkItem2.getUuid())) {
                    hashMap.put(bookMarkItem2.getUuid(), bookMarkItem2);
                }
            }
            File file = new File(context.getFilesDir(), "icons");
            allJavascriptBookmarks.clear();
            Iterator it = m7407.iterator();
            while (it.hasNext()) {
                MenuStripInfo menuStripInfo = (MenuStripInfo) it.next();
                try {
                    iconsAndName = getIconsAndName(context, menuStripInfo.getActionId());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (iconsAndName != null) {
                    if (menuStripInfo.getActionId() == 49 && !TextUtils.isEmpty(menuStripInfo.getData()) && (bookMarkItem = (BookMarkItem) hashMap.get(menuStripInfo.getData())) != null) {
                        menuStripInfo.setLabelAdditional(bookMarkItem.getTitle());
                    }
                    menuStripInfo.setLabelRes(((Integer) iconsAndName.f4619).intValue());
                    menuStripInfo.setIconBitmap(tryGetBitmap(menuStripInfo.getIconFile(file).getAbsolutePath()));
                    menuStripInfo.setIconResLight(((Integer) iconsAndName.f4618).intValue());
                    menuStripInfo.setIconResDark(((Integer) iconsAndName.f4617).intValue());
                    if (menuStripInfo.getActionId() == 64) {
                        menuStripInfo.setLabelAdditional(context.getString(R.string.incognito));
                    }
                    this.menuItems.add(menuStripInfo);
                }
            }
            hashMap.clear();
        } finally {
            this.loading.set(false);
        }
    }

    public void replace(List<MenuStripInfo> list) {
        this.menuItems.clear();
        this.menuItems.addAll(list);
    }

    public void setBackGroundColor(String str) {
        this.backGroundColor = str;
    }

    public void setEnableLabel(boolean z) {
        this.enableLabel = z;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setGravity(int i2) {
        this.gravity = i2;
    }

    public void setHideOnScroll(boolean z) {
        this.hideOnScroll = z;
    }

    public void setIconColor(String str) {
        this.iconColor = str;
    }

    public void setMinItemHeightOrWidth(int i2) {
        this.minItemHeightOrWidth = i2;
    }

    public void setPosition(int i2) {
        this.position = i2;
    }

    public ShortcutMenuStrip setRefresh(BrowserActivity browserActivity, boolean z) {
        AtomicBoolean atomicBoolean;
        if (browserActivity == null) {
            this.refreshNormal.set(z);
        } else if (!(browserActivity instanceof IncognitoActivity)) {
            atomicBoolean = this.refreshNormal;
            atomicBoolean.set(z);
            return this;
        }
        atomicBoolean = this.refreshIncognito;
        atomicBoolean.set(z);
        return this;
    }

    public void setTextColor(String str) {
        this.textColor = str;
    }

    public void setThickness(int i2) {
        this.thickness = i2;
    }
}
