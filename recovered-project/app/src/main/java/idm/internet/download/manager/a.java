package idm.internet.download.manager;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.activity.SettingsActivity;
import acr.browser.lightning.activity.WebsiteSettingsListActivity;
import acr.browser.lightning.adapters.ActionableAdapter;
import acr.browser.lightning.adapters.SearchableAdapter;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.controller.UIController;
import acr.browser.lightning.dialog.IActionableDialogStringResProvider;
import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.PageTranslator;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.BookmarksWriter;
import acr.browser.lightning.view.FileNameView;
import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.PinchWebview;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.TorrentFile;
import com.aspsine.multithreaddownload.Tracker;
import com.aspsine.multithreaddownload.core.TileInfo;
import com.aspsine.multithreaddownload.util.AdblockerSettingsInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.dropbox.core.util.IOUtil;
import com.google.firebase.messaging.Constants;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.a60;
import i.ai1;
import i.ak0;
import i.ay2;
import i.b40;
import i.c01;
import i.c50;
import i.c60;
import i.ce;
import i.d43;
import i.d60;
import i.de;
import i.du2;
import i.dy0;
import i.e40;
import i.ei1;
import i.ek;
import i.f30;
import i.g4;
import i.g62;
import i.h30;
import i.h40;
import i.he0;
import i.hi1;
import i.i60;
import i.j40;
import i.jk;
import i.k4;
import i.k60;
import i.ke;
import i.kt2;
import i.l40;
import i.li1;
import i.lr2;
import i.lx0;
import i.m01;
import i.ma;
import i.mi1;
import i.mk1;
import i.mm;
import i.mw;
import i.mz;
import i.n9;
import i.o60;
import i.o7;
import i.oj;
import i.ox0;
import i.p2;
import i.p50;
import i.p60;
import i.p7;
import i.pt0;
import i.q60;
import i.r4;
import i.r60;
import i.rh1;
import i.rq2;
import i.rz0;
import i.s30;
import i.s4;
import i.sq2;
import i.t40;
import i.t8;
import i.t80;
import i.ti;
import i.u02;
import i.u30;
import i.ui;
import i.vd2;
import i.vj;
import i.vk;
import i.vk0;
import i.vs1;
import i.w40;
import i.x3;
import i.x50;
import i.xd;
import i.xe;
import i.xh1;
import i.xm2;
import i.xz2;
import i.y40;
import i.yi;
import i.z4;
import i.z50;
import i.z8;
import i.zw1;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.DownloaderForSkipEditor;
import idm.internet.download.manager.userscript.UserScript;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.IntConsumer;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final AtomicLong f18047 = new AtomicLong(0);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final ConcurrentHashMap f18046 = new ConcurrentHashMap();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Set f18048 = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Set f18045 = Collections.newSetFromMap(new WeakHashMap());

    public static void O(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x1000, code lost:
    
        if (i.d43.m4273(r2.m10474(), r2.m10473()) != false) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0d38, code lost:
    
        if (i.d43.m4273(r2.m10474(), r2.m10473()) != false) goto L214;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0b98 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0bc6 A[Catch: all -> 0x105b, TryCatch #8 {all -> 0x105b, blocks: (B:40:0x0b87, B:122:0x0b98, B:50:0x0c06, B:54:0x0c1c, B:57:0x0d3a, B:63:0x0ca7, B:65:0x0cb8, B:68:0x0cf1, B:70:0x0d02, B:72:0x0d44, B:74:0x0d55, B:42:0x0bc6, B:44:0x0bce, B:46:0x0bd4, B:48:0x0c00, B:49:0x0c04, B:234:0x09c8, B:235:0x0a7b, B:236:0x0b41, B:237:0x0a11, B:239:0x0a24, B:240:0x0a81, B:242:0x0a92, B:243:0x0acc, B:245:0x0add, B:246:0x0b07, B:248:0x0b18, B:249:0x0b45, B:251:0x0b4b, B:253:0x0b51, B:255:0x0b7f, B:256:0x0b84), top: B:121:0x0b98 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0c19  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0ca7 A[Catch: all -> 0x105b, TryCatch #8 {all -> 0x105b, blocks: (B:40:0x0b87, B:122:0x0b98, B:50:0x0c06, B:54:0x0c1c, B:57:0x0d3a, B:63:0x0ca7, B:65:0x0cb8, B:68:0x0cf1, B:70:0x0d02, B:72:0x0d44, B:74:0x0d55, B:42:0x0bc6, B:44:0x0bce, B:46:0x0bd4, B:48:0x0c00, B:49:0x0c04, B:234:0x09c8, B:235:0x0a7b, B:236:0x0b41, B:237:0x0a11, B:239:0x0a24, B:240:0x0a81, B:242:0x0a92, B:243:0x0acc, B:245:0x0add, B:246:0x0b07, B:248:0x0b18, B:249:0x0b45, B:251:0x0b4b, B:253:0x0b51, B:255:0x0b7f, B:256:0x0b84), top: B:121:0x0b98 }] */
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m10843(Activity activity, String str, int i2, boolean z) {
        XmlResourceParser xmlResourceParser;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i3;
        String string;
        CharSequence concat;
        String replaceAll;
        CharSequence concat2;
        String str8 = ", ";
        String str9 = ". ";
        String str10 = ".";
        String str11 = " ";
        String str12 = ".ts";
        ArrayList arrayList = new ArrayList();
        try {
            XmlResourceParser xml = activity.getResources().getXml(i2);
            String str13 = "";
            int i4 = -1;
            String str14 = "";
            String str15 = str14;
            while (xml.getEventType() != 1) {
                try {
                    if (xml.getEventType() == 2) {
                        str2 = str9;
                        if (d43.m4339(xml.getName(), "PreferenceScreen")) {
                            str14 = m10850(xml, BookmarksWriter.TITLE);
                            if (str14.startsWith("@")) {
                                int m4248 = d43.m4248(str14.substring(1));
                                str14 = activity.getString(m4248);
                                str15 = activity.getApplicationContext().getString(m4248);
                            } else {
                                str5 = str8;
                                str3 = str10;
                                str4 = str11;
                                str7 = str12;
                                str6 = str13;
                                str15 = str14;
                            }
                        } else {
                            try {
                                str7 = str12;
                                str6 = str13;
                                try {
                                    AppSettingInfo appSettingInfo = new AppSettingInfo(str, str14, str15, z);
                                    appSettingInfo.m10463(m10850(xml, "key"));
                                    if (!TextUtils.isEmpty(appSettingInfo.m10471())) {
                                        int i5 = i4 + 1;
                                        try {
                                            appSettingInfo.m10466(i5);
                                            i3 = i5;
                                            try {
                                            } catch (Throwable unused) {
                                                str5 = str8;
                                                str3 = str10;
                                            }
                                        } catch (Throwable unused2) {
                                            str5 = str8;
                                            str3 = str10;
                                            str4 = str11;
                                            i3 = i5;
                                        }
                                        if (d43.m4339(appSettingInfo.m10471(), "fullScreenOption")) {
                                            try {
                                                appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.fullScreenOption), " (", activity.getString(R.string.x_not_supported_bottom_address_bar, str6).trim(), ")").toString());
                                                concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.fullScreenOption), " (", activity.getApplicationContext().getString(R.string.x_not_supported_bottom_address_bar, str6).trim(), ")");
                                            } catch (Throwable unused3) {
                                                str3 = str10;
                                                str5 = str8;
                                                str4 = str11;
                                                i4 = i3;
                                                xml.next();
                                                str9 = str2;
                                                str12 = str7;
                                                str13 = str6;
                                                str8 = str5;
                                                str11 = str4;
                                                str10 = str3;
                                            }
                                        } else if (d43.m4339(appSettingInfo.m10471(), "search")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.title_search_engine), " (", activity.getString(R.string.normal_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.title_search_engine), " (", activity.getApplicationContext().getString(R.string.normal_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "suggestions_choice")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.search_suggestions), " (", activity.getString(R.string.normal_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.search_suggestions), " (", activity.getApplicationContext().getString(R.string.normal_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "rv_img_srch")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.search_by_image), " (", activity.getString(R.string.normal_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.search_by_image), " (", activity.getApplicationContext().getString(R.string.normal_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "search_inc")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.title_search_engine), " (", activity.getString(R.string.incognito_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.title_search_engine), " (", activity.getApplicationContext().getString(R.string.incognito_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "suggestions_choice_inc")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.search_suggestions), " (", activity.getString(R.string.incognito_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.search_suggestions), " (", activity.getApplicationContext().getString(R.string.incognito_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "rv_img_srch_inc")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.search_by_image), " (", activity.getString(R.string.incognito_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.search_by_image), " (", activity.getApplicationContext().getString(R.string.incognito_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "wbcmara")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.allow_websites_request_x_permission, activity.getString(R.string.permission_camera)), " (", activity.getString(R.string.normal_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.allow_websites_request_x_permission, activity.getApplicationContext().getString(R.string.permission_camera)), " (", activity.getApplicationContext().getString(R.string.normal_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "wbmpara")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.allow_websites_request_x_permission, activity.getString(R.string.permission_microphone)), " (", activity.getString(R.string.normal_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.allow_websites_request_x_permission, activity.getApplicationContext().getString(R.string.permission_microphone)), " (", activity.getApplicationContext().getString(R.string.normal_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "wbloara")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.allow_websites_request_x_permission, activity.getString(R.string.permission_location)), " (", activity.getString(R.string.normal_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.allow_websites_request_x_permission, activity.getApplicationContext().getString(R.string.permission_location)), " (", activity.getApplicationContext().getString(R.string.normal_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "wbcmaraig")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.allow_websites_request_x_permission, activity.getString(R.string.permission_camera)), " (", activity.getString(R.string.incognito_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.allow_websites_request_x_permission, activity.getApplicationContext().getString(R.string.permission_camera)), " (", activity.getApplicationContext().getString(R.string.incognito_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "wbmparaig")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.allow_websites_request_x_permission, activity.getString(R.string.permission_microphone)), " (", activity.getString(R.string.incognito_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.allow_websites_request_x_permission, activity.getApplicationContext().getString(R.string.permission_microphone)), " (", activity.getApplicationContext().getString(R.string.incognito_browser), ")");
                                        } else if (d43.m4339(appSettingInfo.m10471(), "wbloaraig")) {
                                            appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.allow_websites_request_x_permission, activity.getString(R.string.permission_location)), " (", activity.getString(R.string.incognito_browser), ")").toString());
                                            concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.allow_websites_request_x_permission, activity.getApplicationContext().getString(R.string.permission_location)), " (", activity.getApplicationContext().getString(R.string.incognito_browser), ")");
                                        } else {
                                            if (d43.m4339(appSettingInfo.m10471(), "skip_editor_download_click")) {
                                                appSettingInfo.m10464(activity.getString(R.string.skip_editor_download_clicked_captured_list, activity.getString(R.string.action_download)));
                                                replaceAll = activity.getApplicationContext().getString(R.string.skip_editor_download_clicked_captured_list, activity.getApplicationContext().getString(R.string.action_download));
                                            } else if (d43.m4339(appSettingInfo.m10471(), "cb_req_desktop_persist")) {
                                                appSettingInfo.m10464(activity.getString(R.string.make_request_desktop_site_persistent, activity.getString(R.string.request_desktop_site)));
                                                replaceAll = activity.getApplicationContext().getString(R.string.make_request_desktop_site_persistent, activity.getApplicationContext().getString(R.string.request_desktop_site));
                                            } else if (d43.m4339(appSettingInfo.m10471(), "add_browser_launcher")) {
                                                appSettingInfo.m10464(activity.getString(R.string.add_browser_launcher_desc, activity.getString(R.string.app_name_browser)));
                                                replaceAll = activity.getApplicationContext().getString(R.string.add_browser_launcher_desc, activity.getApplicationContext().getString(R.string.app_name_browser));
                                            } else if (d43.m4339(appSettingInfo.m10471(), "shortcuts_address_bar")) {
                                                appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.shortcuts_address_bar), " (", activity.getString(R.string.note_shortcuts_address_bar), ")").toString());
                                                concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.shortcuts_address_bar), " (", activity.getApplicationContext().getString(R.string.note_shortcuts_address_bar), ")");
                                            } else if (d43.m4339(appSettingInfo.m10471(), "idm_pref_primary_tile")) {
                                                appSettingInfo.m10464(activity.getString(R.string.select_x_tile_action, activity.getString(R.string.primary)));
                                                replaceAll = activity.getApplicationContext().getString(R.string.select_x_tile_action, activity.getApplicationContext().getString(R.string.primary));
                                            } else if (d43.m4339(appSettingInfo.m10471(), "idm_pref_secondary_tile")) {
                                                appSettingInfo.m10464(activity.getString(R.string.select_x_tile_action, activity.getString(R.string.secondary)));
                                                replaceAll = activity.getApplicationContext().getString(R.string.select_x_tile_action, activity.getApplicationContext().getString(R.string.secondary));
                                            } else if (d43.m4339(appSettingInfo.m10471(), "idm_pref_tertiary_tile")) {
                                                appSettingInfo.m10464(activity.getString(R.string.select_x_tile_action, activity.getString(R.string.third)));
                                                replaceAll = activity.getApplicationContext().getString(R.string.select_x_tile_action, activity.getApplicationContext().getString(R.string.third));
                                            } else if (d43.m4339(appSettingInfo.m10471(), "idm_pref_quaternary_tile")) {
                                                appSettingInfo.m10464(activity.getString(R.string.select_x_tile_action, activity.getString(R.string.fourth)));
                                                replaceAll = activity.getApplicationContext().getString(R.string.select_x_tile_action, activity.getApplicationContext().getString(R.string.fourth));
                                            } else if (d43.m4339(appSettingInfo.m10471(), "idm_pref_close_app_on_exit_click")) {
                                                appSettingInfo.m10464(activity.getString(R.string.close_app_on_exit_click_in_notification, activity.getString(R.string.exit)));
                                                replaceAll = activity.getApplicationContext().getString(R.string.close_app_on_exit_click_in_notification, activity.getApplicationContext().getString(R.string.exit));
                                            } else if (d43.m4339(appSettingInfo.m10471(), "idm_convert_ts_files_ffmpeg_error")) {
                                                appSettingInfo.m10464(activity.getString(R.string.merge_files_as_x_audio_video_conversion_fail, str7));
                                                replaceAll = activity.getApplicationContext().getString(R.string.merge_files_as_x_audio_video_conversion_fail, str7);
                                            } else if (d43.m4339(appSettingInfo.m10471(), "idm_convert_ts_files_ffmpeg")) {
                                                appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.convert_ts_files), " (", activity.getString(R.string.note_file_conversion_subtitle_out_of_sync), ")").toString());
                                                concat2 = TextUtils.concat(activity.getApplicationContext().getString(R.string.convert_ts_files), " (", activity.getApplicationContext().getString(R.string.note_file_conversion_subtitle_out_of_sync), ")");
                                            } else if (d43.m4339(appSettingInfo.m10471(), "idm_pref_select_default_app_open_file_types")) {
                                                appSettingInfo.m10464(activity.getString(R.string.select_default_app_to_open_x_files, str6).replaceAll("\\s+", str11));
                                                replaceAll = activity.getApplicationContext().getString(R.string.select_default_app_to_open_x_files, str6).replaceAll("\\s+", str11);
                                            } else if (d43.m4339(appSettingInfo.m10471(), "idm_pref_advance_download_method")) {
                                                appSettingInfo.f17549 = TextUtils.concat(d43.m4519(activity.getString(R.string.advance_download_method_desc_full).trim(), str10).trim(), str2, activity.getString(R.string.advance_download_method_desc)).toString();
                                                appSettingInfo.f17553 = TextUtils.concat(d43.m4519(activity.getApplicationContext().getString(R.string.advance_download_method_desc_full).trim(), str10).trim(), str2, activity.getApplicationContext().getString(R.string.advance_download_method_desc)).toString();
                                                str3 = str10;
                                                if (d43.m4339(appSettingInfo.m10471(), "create_browser_shortcut")) {
                                                    String m10850 = m10850(xml, "summary");
                                                    if (m10850 != null) {
                                                        if (m10850.startsWith("@")) {
                                                            int m42482 = d43.m4248(m10850.substring(1));
                                                            appSettingInfo.f17549 = activity.getString(m42482);
                                                            appSettingInfo.f17553 = activity.getApplicationContext().getString(m42482);
                                                            if (d43.m4273(appSettingInfo.m10475(), appSettingInfo.m10468())) {
                                                                appSettingInfo.f17553 = null;
                                                            }
                                                        } else {
                                                            appSettingInfo.f17549 = m10850;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        appSettingInfo.f17549 = activity.getString(R.string.create_browser_shortcut_desc, activity.getString(R.string.app_name_browser));
                                                        appSettingInfo.f17553 = activity.getApplicationContext().getString(R.string.create_browser_shortcut_desc, activity.getApplicationContext().getString(R.string.app_name_browser));
                                                    } catch (Throwable unused4) {
                                                        str5 = str8;
                                                        str4 = str11;
                                                        i4 = i3;
                                                        xml.next();
                                                        str9 = str2;
                                                        str12 = str7;
                                                        str13 = str6;
                                                        str8 = str5;
                                                        str11 = str4;
                                                        str10 = str3;
                                                    }
                                                }
                                                if (!d43.m4339(appSettingInfo.m10471(), "nav_gesture_override")) {
                                                    String[] strArr = {activity.getString(R.string.note_override_system_navigation_gesture), activity.getString(R.string.left_edge_swipe_gesture), activity.getString(R.string.from_top_to_bottom), activity.getString(R.string.from_bottom_to_top), activity.getString(R.string.height_dp), activity.getString(R.string.right_edge_swipe_gesture)};
                                                    String[] strArr2 = {activity.getApplicationContext().getString(R.string.note_override_system_navigation_gesture), activity.getApplicationContext().getString(R.string.left_edge_swipe_gesture), activity.getApplicationContext().getString(R.string.from_top_to_bottom), activity.getApplicationContext().getString(R.string.from_bottom_to_top), activity.getApplicationContext().getString(R.string.height_dp), activity.getApplicationContext().getString(R.string.right_edge_swipe_gesture)};
                                                    appSettingInfo.m10470(TextUtils.join("`~>", strArr));
                                                    appSettingInfo.m10465(TextUtils.join("`~>", strArr2));
                                                    if (d43.m4273(appSettingInfo.m10474(), appSettingInfo.m10473())) {
                                                        appSettingInfo.m10465(null);
                                                    }
                                                    str5 = str8;
                                                    str4 = str11;
                                                    arrayList.add(appSettingInfo);
                                                    i4 = i3;
                                                } else if (d43.m4339(appSettingInfo.m10471(), "url_contents")) {
                                                    appSettingInfo.m10470(TextUtils.join("`~>", activity.getResources().getStringArray(R.array.url_content_array)));
                                                    appSettingInfo.m10465(TextUtils.join("`~>", activity.getApplicationContext().getResources().getStringArray(R.array.url_content_array)));
                                                    if (d43.m4273(appSettingInfo.m10474(), appSettingInfo.m10473())) {
                                                        appSettingInfo.m10465(null);
                                                    }
                                                    str5 = str8;
                                                    str4 = str11;
                                                    arrayList.add(appSettingInfo);
                                                    i4 = i3;
                                                } else if (d43.m4339(appSettingInfo.m10471(), "drm_protected_video_handling")) {
                                                    appSettingInfo.m10470(TextUtils.join("`~>", activity.getResources().getStringArray(R.array.drm_protected_video_handle_array)));
                                                    appSettingInfo.m10465(TextUtils.join("`~>", activity.getApplicationContext().getResources().getStringArray(R.array.drm_protected_video_handle_array)));
                                                } else {
                                                    if (d43.m4339(appSettingInfo.m10471(), "rendering_mode")) {
                                                        str5 = str8;
                                                        try {
                                                            String[] strArr3 = {activity.getString(R.string.name_normal), activity.getString(R.string.name_inverted), activity.getString(R.string.name_grayscale), activity.getString(R.string.name_inverted_grayscale), activity.getString(R.string.name_increase_contrast)};
                                                            str4 = str11;
                                                            try {
                                                                String[] strArr4 = {activity.getApplicationContext().getString(R.string.name_normal), activity.getApplicationContext().getString(R.string.name_inverted), activity.getApplicationContext().getString(R.string.name_grayscale), activity.getApplicationContext().getString(R.string.name_inverted_grayscale), activity.getApplicationContext().getString(R.string.name_increase_contrast)};
                                                                appSettingInfo.m10470(TextUtils.join("`~>", strArr3));
                                                                appSettingInfo.m10465(TextUtils.join("`~>", strArr4));
                                                                if (d43.m4273(appSettingInfo.m10474(), appSettingInfo.m10473())) {
                                                                }
                                                                arrayList.add(appSettingInfo);
                                                            } catch (Throwable unused5) {
                                                            }
                                                        } catch (Throwable unused6) {
                                                            str4 = str11;
                                                            i4 = i3;
                                                            xml.next();
                                                            str9 = str2;
                                                            str12 = str7;
                                                            str13 = str6;
                                                            str8 = str5;
                                                            str11 = str4;
                                                            str10 = str3;
                                                        }
                                                        i4 = i3;
                                                    } else {
                                                        str5 = str8;
                                                        str4 = str11;
                                                        if (d43.m4339(appSettingInfo.m10471(), "idm_pref_primary_tile", "idm_pref_secondary_tile", "idm_pref_tertiary_tile", "idm_pref_quaternary_tile")) {
                                                            ArrayList m10845 = m10845(activity);
                                                            ArrayList m108452 = m10845(activity.getApplicationContext());
                                                            appSettingInfo.m10470(TextUtils.join("`~>", m10845));
                                                            appSettingInfo.m10465(TextUtils.join("`~>", m108452));
                                                            if (d43.m4273(appSettingInfo.m10474(), appSettingInfo.m10473())) {
                                                            }
                                                            arrayList.add(appSettingInfo);
                                                            i4 = i3;
                                                        } else if (d43.m4339(appSettingInfo.m10471(), "seactioncond")) {
                                                            CharSequence[] charSequenceArr = {d43.m4519(activity.getString(R.string.download_exists), "!"), activity.getString(R.string.note_download_link_exists_but_file_doesnt_exist), d43.m4519(activity.getString(R.string.file_exists), "!")};
                                                            CharSequence[] charSequenceArr2 = {d43.m4519(activity.getApplicationContext().getString(R.string.download_exists), "!"), activity.getApplicationContext().getString(R.string.note_download_link_exists_but_file_doesnt_exist), d43.m4519(activity.getApplicationContext().getString(R.string.file_exists), "!")};
                                                            appSettingInfo.m10470(TextUtils.join("`~>", charSequenceArr));
                                                            appSettingInfo.m10465(TextUtils.join("`~>", charSequenceArr2));
                                                            if (d43.m4273(appSettingInfo.m10474(), appSettingInfo.m10473())) {
                                                            }
                                                            arrayList.add(appSettingInfo);
                                                            i4 = i3;
                                                        } else if (d43.m4339(appSettingInfo.m10471(), "idm_pref_information_shown_window_overlay")) {
                                                            String[] strArr5 = {activity.getString(R.string.file_name), activity.getString(R.string.progress), activity.getString(R.string.speed), activity.getString(R.string.eta)};
                                                            String[] strArr6 = {activity.getApplicationContext().getString(R.string.file_name), activity.getApplicationContext().getString(R.string.progress), activity.getApplicationContext().getString(R.string.speed), activity.getApplicationContext().getString(R.string.eta)};
                                                            appSettingInfo.m10470(TextUtils.join("`~>", strArr5));
                                                            appSettingInfo.m10465(TextUtils.join("`~>", strArr6));
                                                            if (d43.m4273(appSettingInfo.m10474(), appSettingInfo.m10473())) {
                                                            }
                                                            arrayList.add(appSettingInfo);
                                                            i4 = i3;
                                                        } else if (d43.m4339(appSettingInfo.m10471(), "idm_pref_move_files_download_finish")) {
                                                            String[] strArr7 = {activity.getString(R.string.disable_file_move), activity.getString(R.string.target_location), activity.getString(R.string.enable_file_move_non_torrent), activity.getString(R.string.enable_file_move_torrent), activity.getString(R.string.move_files_only_different_storage), activity.getString(R.string.disable_cataloging_target_location)};
                                                            String[] strArr8 = {activity.getApplicationContext().getString(R.string.disable_file_move), activity.getApplicationContext().getString(R.string.target_location), activity.getApplicationContext().getString(R.string.enable_file_move_non_torrent), activity.getApplicationContext().getString(R.string.enable_file_move_torrent), activity.getApplicationContext().getString(R.string.move_files_only_different_storage), activity.getApplicationContext().getString(R.string.disable_cataloging_target_location)};
                                                            appSettingInfo.m10470(TextUtils.join("`~>", strArr7));
                                                            appSettingInfo.m10465(TextUtils.join("`~>", strArr8));
                                                            if (d43.m4273(appSettingInfo.m10474(), appSettingInfo.m10473())) {
                                                            }
                                                            arrayList.add(appSettingInfo);
                                                            i4 = i3;
                                                        } else {
                                                            if (d43.m4339(appSettingInfo.m10471(), "idm_pref_select_tabs")) {
                                                                ArrayList m9004 = rz0.m9004(activity);
                                                                ArrayList m90042 = rz0.m9004(activity.getApplicationContext());
                                                                appSettingInfo.m10470(TextUtils.join("`~>", m9004));
                                                                appSettingInfo.m10465(TextUtils.join("`~>", m90042));
                                                            } else {
                                                                try {
                                                                    String m108502 = m10850(xml, "entries");
                                                                    if (m108502 != null && m108502.startsWith("@")) {
                                                                        int m42483 = d43.m4248(m108502.substring(1));
                                                                        appSettingInfo.m10470(TextUtils.join("`~>", activity.getResources().getStringArray(m42483)));
                                                                        appSettingInfo.m10465(TextUtils.join("`~>", activity.getApplicationContext().getResources().getStringArray(m42483)));
                                                                        if (d43.m4273(appSettingInfo.m10474(), appSettingInfo.m10473())) {
                                                                            appSettingInfo.m10465(null);
                                                                        }
                                                                    }
                                                                } catch (Throwable unused7) {
                                                                }
                                                            }
                                                            arrayList.add(appSettingInfo);
                                                            i4 = i3;
                                                        }
                                                    }
                                                    appSettingInfo.m10465(null);
                                                    arrayList.add(appSettingInfo);
                                                    i4 = i3;
                                                }
                                            } else {
                                                if (d43.m4339(appSettingInfo.m10471(), "switch_off_wifi_all_downloads_finish")) {
                                                    str3 = str10;
                                                    appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.switch_off_wifi_on_all_downloads_finish), " (", activity.getString(R.string.feature_not_supported_android_x, "10+"), ")").toString());
                                                    concat = TextUtils.concat(activity.getApplicationContext().getString(R.string.switch_off_wifi_on_all_downloads_finish), " (", activity.getApplicationContext().getString(R.string.feature_not_supported_android_x, "10+"), ")");
                                                } else {
                                                    str3 = str10;
                                                    if (d43.m4339(appSettingInfo.m10471(), "switch_off_wifi_all_downloads_finish_only")) {
                                                        appSettingInfo.m10464(TextUtils.concat(activity.getString(R.string.switch_off_wifi_on_all_downloads_finish_only), " (", activity.getString(R.string.feature_not_supported_android_x, "10+"), ")").toString());
                                                        concat = TextUtils.concat(activity.getApplicationContext().getString(R.string.switch_off_wifi_on_all_downloads_finish_only), " (", activity.getApplicationContext().getString(R.string.feature_not_supported_android_x, "10+"), ")");
                                                    } else {
                                                        if (d43.m4339(appSettingInfo.m10471(), "smbpndetc")) {
                                                            appSettingInfo.m10464(activity.getString(R.string.show_message_when_blocked_x, TextUtils.join(str8, activity.getResources().getStringArray(R.array.show_message_x_blocked_array))));
                                                            string = activity.getApplicationContext().getString(R.string.show_message_when_blocked_x, TextUtils.join(str8, activity.getApplicationContext().getResources().getStringArray(R.array.show_message_x_blocked_array)));
                                                        } else if (d43.m4339(appSettingInfo.m10471(), "usstdmtf")) {
                                                            appSettingInfo.m10464(activity.getString(R.string.use_separate_service_to_delete_m3u8_temp_files_by_using_x, activity.getString(R.string.remove_left_over_part_files)));
                                                            string = activity.getApplicationContext().getString(R.string.use_separate_service_to_delete_m3u8_temp_files_by_using_x, activity.getApplicationContext().getString(R.string.remove_left_over_part_files));
                                                        } else if (d43.m4339(appSettingInfo.m10471(), "pdit1dmplus")) {
                                                            appSettingInfo.m10464(activity.getString(R.string.use_1dm_plus_to_download_links_sent_to_x_by_other_apps, activity.getString(R.string.my_app_name)));
                                                            string = activity.getApplicationContext().getString(R.string.use_1dm_plus_to_download_links_sent_to_x_by_other_apps, activity.getApplicationContext().getString(R.string.my_app_name));
                                                        } else {
                                                            String m108503 = m10850(xml, BookmarksWriter.TITLE);
                                                            if (m108503 != null) {
                                                                if (m108503.startsWith("@")) {
                                                                    int m42484 = d43.m4248(m108503.substring(1));
                                                                    appSettingInfo.m10464(activity.getString(m42484));
                                                                    appSettingInfo.m10467(activity.getApplicationContext().getString(m42484));
                                                                    if (d43.m4273(appSettingInfo.m10472(), appSettingInfo.m10469())) {
                                                                        appSettingInfo.m10467(null);
                                                                    }
                                                                } else {
                                                                    appSettingInfo.m10464(m108503);
                                                                }
                                                            }
                                                            if (d43.m4339(appSettingInfo.m10471(), "create_browser_shortcut")) {
                                                            }
                                                            if (!d43.m4339(appSettingInfo.m10471(), "nav_gesture_override")) {
                                                            }
                                                        }
                                                        appSettingInfo.m10467(string);
                                                        if (d43.m4339(appSettingInfo.m10471(), "create_browser_shortcut")) {
                                                        }
                                                        if (!d43.m4339(appSettingInfo.m10471(), "nav_gesture_override")) {
                                                        }
                                                    }
                                                }
                                                string = concat.toString();
                                                appSettingInfo.m10467(string);
                                                if (d43.m4339(appSettingInfo.m10471(), "create_browser_shortcut")) {
                                                }
                                                if (!d43.m4339(appSettingInfo.m10471(), "nav_gesture_override")) {
                                                }
                                            }
                                            appSettingInfo.m10467(replaceAll);
                                            str3 = str10;
                                            if (d43.m4339(appSettingInfo.m10471(), "create_browser_shortcut")) {
                                            }
                                            if (!d43.m4339(appSettingInfo.m10471(), "nav_gesture_override")) {
                                            }
                                        }
                                        replaceAll = concat2.toString();
                                        appSettingInfo.m10467(replaceAll);
                                        str3 = str10;
                                        if (d43.m4339(appSettingInfo.m10471(), "create_browser_shortcut")) {
                                        }
                                        if (!d43.m4339(appSettingInfo.m10471(), "nav_gesture_override")) {
                                        }
                                    }
                                } catch (Throwable unused8) {
                                }
                                str5 = str8;
                                str3 = str10;
                                str4 = str11;
                            } catch (Throwable unused9) {
                            }
                        }
                        xml.next();
                        str9 = str2;
                        str12 = str7;
                        str13 = str6;
                        str8 = str5;
                        str11 = str4;
                        str10 = str3;
                    } else {
                        str2 = str9;
                    }
                    str5 = str8;
                    str3 = str10;
                    str4 = str11;
                    str7 = str12;
                    str6 = str13;
                    xml.next();
                    str9 = str2;
                    str12 = str7;
                    str13 = str6;
                    str8 = str5;
                    str11 = str4;
                    str10 = str3;
                } catch (Throwable th) {
                    th = th;
                    xmlResourceParser = xml;
                    HashMap hashMap = d43.O;
                    if (xmlResourceParser != null) {
                        try {
                            xmlResourceParser.close();
                        } catch (Throwable unused10) {
                        }
                    }
                    throw th;
                }
            }
            HashMap hashMap2 = d43.O;
            try {
                xml.close();
            } catch (Throwable unused11) {
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            xmlResourceParser = null;
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static CharSequence m10844(Activity activity, int i2) {
        if (i2 >= 0) {
            Iterator it = m10845(activity).iterator();
            while (it.hasNext()) {
                xm2 xm2Var = (xm2) it.next();
                int i3 = xm2Var.f16339;
                CharSequence charSequence = xm2Var.f16338;
                if (i3 == i2) {
                    return (i3 == 16 || !d43.m4719(activity)) ? charSequence : TextUtils.concat(charSequence, "\n\n", d43.m4327(activity.getString(R.string.note_tile_disable_battery_optimization_for_x, activity.getString(R.string.my_app_name))));
                }
            }
        }
        return "N/A";
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static ArrayList m10845(Context context) {
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(new xm2(16, context.getString(R.string.disable)));
        arrayList.add(new xm2(1, context.getString(R.string.start_pause_all_downloads)));
        arrayList.add(new xm2(2, context.getString(R.string.start_pause_scheduled_downloads)));
        arrayList.add(new xm2(4, context.getString(R.string.download_link_from_clipboard)));
        arrayList.add(new xm2(5, context.getString(R.string.open_x, context.getString(R.string.my_app_name))));
        arrayList.add(new xm2(6, context.getString(R.string.open_x, context.getString(R.string.app_name_browser))));
        arrayList.add(new xm2(7, context.getString(R.string.open_x_with_urls, context.getString(R.string.app_name_browser))));
        arrayList.add(new xm2(13, context.getString(R.string.open_new_tab_normal_browser)));
        arrayList.add(new xm2(8, context.getString(R.string.open_x, context.getString(R.string.incognito_browser))));
        arrayList.add(new xm2(9, context.getString(R.string.open_x_with_urls, context.getString(R.string.incognito_browser))));
        arrayList.add(new xm2(14, context.getString(R.string.open_new_tab_incognito_browser)));
        arrayList.add(new xm2(11, context.getString(R.string.exit_app)));
        arrayList.add(new xm2(12, context.getString(R.string.exit_service)));
        arrayList.add(new xm2(10, context.getString(R.string.exit_app_and_service)));
        arrayList.add(new xm2(15, context.getString(R.string.read_webpage_aloud)));
        return arrayList;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m10846(Activity activity, CharSequence charSequence, Runnable runnable, boolean z) {
        ei1 cancelable = new ei1(activity).title(R.string.confirm).autoDismiss(true).cancelable(false);
        if (!z) {
            charSequence = d43.m4451(activity, R.string.q_confirm_x, charSequence);
        }
        cancelable.content(charSequence).positiveText(R.string.action_yes).negativeText(R.string.action_cancel).onPositive(new r4(runnable, 2)).show();
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static String m10847(int i2, Activity activity, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString("message", null);
                if (!TextUtils.isEmpty(optString)) {
                    return optString;
                }
                String optString2 = jSONObject.optString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, null);
                if (!TextUtils.isEmpty(optString2)) {
                    return optString2;
                }
            } catch (JSONException unused) {
            }
        }
        return activity.getString(R.string.feedback_http_error, Integer.valueOf(i2));
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m10848(Dialog dialog, c01 c01Var) {
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (c01Var != null) {
            try {
                if ((c01Var instanceof Downloader) || (c01Var instanceof DownloaderForSkipEditor) || !(c01Var instanceof Activity)) {
                    c01Var.close();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m10849(View view, ArrayList arrayList) {
        if (view.getVisibility() == 0) {
            if ((view instanceof SurfaceView) && view.isShown() && view.getWidth() > 0 && view.getHeight() > 0) {
                arrayList.add((SurfaceView) view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    m10849(viewGroup.getChildAt(i2), arrayList);
                }
            }
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static String m10850(XmlResourceParser xmlResourceParser, String str) {
        for (int i2 = 0; i2 < xmlResourceParser.getAttributeCount(); i2++) {
            if (d43.m4339(str, xmlResourceParser.getAttributeName(i2))) {
                return xmlResourceParser.getAttributeValue(i2);
            }
        }
        return null;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static String m10851(int i2, int i3, Context context, boolean z) {
        String string = context.getString(R.string.warn_add_filter_list_x_y, Integer.valueOf(i2), NumberFormat.getIntegerInstance(context.getResources().getConfiguration().locale).format(i3));
        if (!z) {
            return string;
        }
        StringBuilder m5294 = f30.m5294(string, " ");
        m5294.append(context.getString(R.string.warn_filter_list_http));
        return m5294.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m10852(Map map, ImageView imageView, ETextView eTextView, ETextView eTextView2, int i2) {
        du2 du2Var = (du2) map.get(d43.m4429(d43.m4567(eTextView.getContext()).m7843(i2, null)));
        if (du2Var == null) {
            du2Var = d43.m4567(eTextView.getContext()).m7842(eTextView.getContext(), i2);
        }
        if (du2Var != null) {
            Object obj = du2Var.f4618;
            Object obj2 = du2Var.f4617;
            Object obj3 = du2Var.f4619;
            if (obj3 == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setImageDrawable((Drawable) obj3);
                imageView.setVisibility(0);
            }
            CharSequence charSequence = (CharSequence) obj2;
            if (!TextUtils.isEmpty(charSequence)) {
                map.put((String) obj2, du2Var);
            }
            CharSequence charSequence2 = (CharSequence) obj;
            if (!TextUtils.isEmpty(charSequence2) && !d43.m4273(charSequence2, charSequence)) {
                eTextView.setText(charSequence2);
                eTextView2.setText(charSequence);
                eTextView2.setVisibility(0);
                return;
            }
            eTextView.setText(charSequence);
        } else {
            imageView.setVisibility(8);
            eTextView.setText("-");
        }
        eTextView2.setVisibility(8);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m10853(final Activity activity, final String str, final String str2, final boolean z, final String str3, boolean z2, final View view, Bitmap bitmap, String str4, Runnable runnable) {
        int i2;
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_submit_feedback, (ViewGroup) null, false);
        View findViewById = inflate.findViewById(R.id.categoryLayout);
        final MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) inflate.findViewById(R.id.category);
        final MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.message);
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.includeScreenshot);
        final CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.includeDeviceInfo);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.viewDeviceInfo);
        final AtomicReference atomicReference = new AtomicReference(bitmap);
        final AtomicReference atomicReference2 = new AtomicReference(str4);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        String[] strArr = {activity.getString(R.string.feedback_category_bug_report), activity.getString(R.string.feedback_category_feature_request), activity.getString(R.string.feedback_category_app_request), activity.getString(R.string.other)};
        final String[] strArr2 = {activity.getString(R.string.feedback_category_bug_report_code), activity.getString(R.string.feedback_category_feature_request_code), activity.getString(R.string.feedback_category_app_request_code), "other"};
        if (z) {
            materialBetterSpinner.setAdapter(new rh1(activity, d43.m4567(activity).m7854(null), Arrays.asList(strArr), 1));
            materialBetterSpinner.setSelectedIndexAndText(0);
            materialBetterSpinner.setOnItemClickListener(new yi(materialBetterSpinner, 4));
            i2 = 8;
        } else {
            i2 = 8;
            findViewById.setVisibility(8);
        }
        if (!z2) {
            checkBox.setVisibility(i2);
        }
        imageView.setOnClickListener(new k4(activity, atomicReference2, atomicBoolean, 5));
        new ei1(activity).autoDismiss(false).canceledOnTouchOutside(false).title(R.string.submit_feedback_issue).customView(inflate, true).positiveText(R.string.action_submit).negativeText(R.string.action_cancel).onNegative(new mw(25)).onPositive(new li1() { // from class: i.u40
            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                MaterialBetterSpinner materialBetterSpinner2 = MaterialBetterSpinner.this;
                int selectedIndex = materialBetterSpinner2.getSelectedIndex();
                String str5 = z ? (selectedIndex < 0 || selectedIndex >= 4) ? null : strArr2[selectedIndex] : str3;
                boolean isEmpty = TextUtils.isEmpty(str5);
                Activity activity2 = activity;
                if (isEmpty) {
                    materialBetterSpinner2.setError(activity2.getString(R.string.select_an_option));
                    return;
                }
                MaterialEditText materialEditText2 = materialEditText;
                String m4649 = d43.m4649(materialEditText2);
                if (TextUtils.isEmpty(m4649)) {
                    materialEditText2.setError(activity2.getString(R.string.please_enter_valid_x, activity2.getString(R.string.feedback_message).toLowerCase(activity2.getResources().getConfiguration().locale)));
                } else {
                    CheckBox checkBox3 = checkBox;
                    new h60(mi1Var, checkBox3.getVisibility() == 0 && checkBox3.isChecked(), atomicReference, activity2, view, checkBox2.isChecked(), atomicReference2, str5, str, str2, m4649, mi1Var).execute();
                }
            }
        }).dismissListener(new ek(atomicReference, runnable)).show();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static SpannableStringBuilder m10854(Activity activity, ak0 ak0Var, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str2 = ak0Var.f2765;
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) activity.getString(R.string.filter_list_from_x, str2)).append('\n');
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ak0Var.f2764);
        spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "\n\n");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(d43.m4483(activity)), length2, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m10855(Context context, DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo != null) {
            try {
                if (TextUtils.isEmpty(downloadInfo.getScriptId()) || TextUtils.isEmpty(downloadInfo.getScriptDownloadId())) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("extra_script_id", downloadInfo.getScriptId());
                bundle.putString("extra_download_id", downloadInfo.getScriptDownloadId());
                bundle.putString("eventType", z ? "onerror" : "onload");
                if (z) {
                    bundle.putString(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "not_succeeded");
                    bundle.putString("details", "Download canceled");
                } else {
                    bundle.putString("finalUrl", d43.m4429(downloadInfo.getUri(), downloadInfo.getInitialUrl()));
                    if (downloadInfo.isAudioVideo()) {
                        bundle.putString("audioUrl", downloadInfo.getAudioUri());
                    }
                }
                Intent intent = new Intent("com.turbr00t.idm:action_userscript_download_event");
                intent.setPackage(context.getPackageName());
                intent.putParcelableArrayListExtra("events", new ArrayList<>(Collections.singletonList(bundle)));
                context.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m10856(Activity activity) {
        String str;
        String sb;
        StringBuilder sb2;
        String string;
        Context applicationContext = activity.getApplicationContext();
        try {
            str = String.valueOf(mz.m7342(applicationContext).m7392());
        } catch (Throwable unused) {
            str = "N/A";
        }
        StringBuilder sb3 = new StringBuilder(new h30(applicationContext).m5714(d43.m4719(applicationContext)));
        sb3.append(activity.getString(R.string.user));
        sb3.append(": ");
        sb3.append(rz0.m8991(applicationContext));
        sb3.append("\n");
        sb3.append(activity.getString(R.string.x_cpu_y_ram_z_open_tabs, String.valueOf(Runtime.getRuntime().availableProcessors()), d43.m4644(applicationContext), str));
        sb3.append("\n");
        sb3.append(activity.getString(R.string.theme));
        sb3.append(": ");
        ox0 m4567 = d43.m4567(activity);
        boolean m7921 = m4567.m7921();
        if (m4567.m7923()) {
            int i2 = m4567.f11018;
            String str2 = "";
            String str3 = i2 == 2 ? m4567.f11278 : i2 == 3 ? m4567.f11271 : "";
            boolean isEmpty = TextUtils.isEmpty(str3);
            int i3 = R.string.theme_light_custom;
            if (!isEmpty) {
                StringBuilder sb4 = new StringBuilder();
                if (m7921) {
                    i3 = R.string.theme_dark_custom;
                }
                sb4.append(activity.getString(i3));
                sb4.append(" (");
                sb4.append(str3);
                sb4.append(") ");
                int i4 = m4567.f11018;
                if (i4 == 2) {
                    str2 = m4567.f11279;
                } else if (i4 == 3) {
                    str2 = m4567.f11268;
                }
                sb4.append(activity.getString(R.string.by_x, str2));
                sb = sb4.toString();
                sb3.append(sb);
                sb3.append("\n");
                sb3.append(activity.getString(R.string.title_download_location));
                sb3.append(": ");
                String m9757 = vs1.m9757(sb3, d43.m4429(d43.m4567(applicationContext).m7897(), "-"), "\n");
                Charset charset = StandardCharsets.UTF_8;
                byte[] bytes = m9757.getBytes(charset);
                return bytes.length <= 16384 ? new String(bytes, 0, IOUtil.DEFAULT_COPY_BUFFER_SIZE, charset) : m9757;
            }
            sb2 = new StringBuilder();
            if (m7921) {
                i3 = R.string.theme_dark_custom;
            }
            sb2.append(activity.getString(i3));
            sb2.append(" ");
            string = activity.getString(R.string.by_you);
        } else {
            sb2 = new StringBuilder();
            sb2.append(activity.getString(m7921 ? R.string.theme_dark : R.string.theme_light));
            sb2.append(" (");
            sb2.append(activity.getString(R.string.agent_default));
            string = ")";
        }
        sb2.append(string);
        sb = sb2.toString();
        sb3.append(sb);
        sb3.append("\n");
        sb3.append(activity.getString(R.string.title_download_location));
        sb3.append(": ");
        String m97572 = vs1.m9757(sb3, d43.m4429(d43.m4567(applicationContext).m7897(), "-"), "\n");
        Charset charset2 = StandardCharsets.UTF_8;
        byte[] bytes2 = m97572.getBytes(charset2);
        if (bytes2.length <= 16384) {
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m10857(int i2, pt0 pt0Var) {
        String str;
        if (pt0Var != null) {
            String str2 = pt0Var.f11818;
            if (!TextUtils.isEmpty(str2)) {
                InetAddress.getByName(str2);
                if (i2 != 1 || m10871(pt0Var.f11819)) {
                    return;
                }
                str = "Invalid DoT TLS hostname";
                mw.m7326(str);
            }
        }
        str = "Invalid DNS";
        mw.m7326(str);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m10858(Activity activity, WebView webView, ak0 ak0Var, boolean z) {
        Set set = f18045;
        if (set.contains(activity) || m10875(activity)) {
            return;
        }
        if (!z) {
            try {
                he0.m5796(webView, activity.getString(R.string.page_wants_to_add_filter_list), 5000).setAction(R.string.add, new r60(6, activity, ak0Var)).show();
                return;
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (m10879(activity) || !set.add(activity)) {
            return;
        }
        new d60(0, activity, activity.getApplicationContext(), ak0Var).execute();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m10859(View view, View view2, Bitmap bitmap, float f) {
        if (view2 == null || !view2.isShown() || view2.getWidth() <= 0 || view2.getHeight() <= 0) {
            return;
        }
        view.getLocationOnScreen(new int[2]);
        view2.getLocationOnScreen(new int[2]);
        Canvas canvas = new Canvas(bitmap);
        canvas.save();
        canvas.scale(f, f);
        canvas.translate(r0[0] - r1[0], r0[1] - r1[1]);
        view2.draw(canvas);
        canvas.restore();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Bitmap m10860(Activity activity, View view) {
        if (p7.m8078().m8103()) {
            jk.m6318("Screenshot capture must run on the background executor");
            return null;
        }
        o60 o60Var = new o60(activity);
        String str = o60Var.f10568;
        p7.m8078().m8117(new o7(o60Var, activity, view, 20));
        int i2 = 12;
        try {
            if (!o60Var.f10567.await(5L, TimeUnit.SECONDS)) {
                o60Var.f10565 = true;
                p7.m8078().m8117(new i.n1(o60Var, i2));
                throw new IOException(str);
            }
            try {
                IOException iOException = o60Var.f10562;
                if (iOException != null) {
                    throw iOException;
                }
                Canvas canvas = new Canvas(o60Var.f10563);
                Iterator it = o60Var.f10566.iterator();
                while (it.hasNext()) {
                    p60 p60Var = (p60) it.next();
                    canvas.drawBitmap(p60Var.f11532, p60Var.f11531, p60Var.f11533, (Paint) null);
                }
                Bitmap bitmap = o60Var.f10561;
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
                Bitmap bitmap2 = o60Var.f10563;
                o60Var.f10563 = null;
                return bitmap2;
            } finally {
                o60Var.m7630();
            }
        } catch (InterruptedException e) {
            o60Var.f10565 = true;
            p7.m8078().m8117(new i.n1(o60Var, i2));
            Thread.currentThread().interrupt();
            throw new IOException(str, e);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m10861(Activity activity, Bitmap bitmap) {
        int i2;
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream)) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray.length <= 9437184) {
                return Base64.encodeToString(byteArray, 2);
            }
            i2 = R.string.feedback_screenshot_too_large;
        } else {
            i2 = R.string.feedback_screenshot_capture_failed;
        }
        vk0.m9708(activity.getString(i2));
        return null;
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static void m10862(Activity activity, CustomDNSInfo customDNSInfo, boolean z, ke keVar, n9 n9Var) {
        String string = activity.getString(z ? R.string.custom_dns_servers_ipv6 : R.string.custom_dns_servers_ipv4, activity.getString(R.string.custom_dns_servers));
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_custom_dns_entries, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.noRecord);
        textView.setTextColor(d43.m4483(activity));
        s30 s30Var = new s30((LinearLayout) inflate.findViewById(R.id.dns_entries_container), customDNSInfo, z, activity, r4, textView);
        Runnable[] runnableArr = {s30Var};
        s30Var.run();
        new ei1(activity).title(string).customView(inflate, true).neutralText(R.string.add_dns_server).positiveText(R.string.done_label).autoDismiss(false).onNeutral(new de(activity, customDNSInfo, z, runnableArr, n9Var, 1)).onPositive(new mw(13)).dismissListener(new i.i(keVar, 2)).show();
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static void m10863(BrowserActivity browserActivity, LightningView lightningView, String str) {
        String str2;
        if (lightningView == null || TextUtils.isEmpty(str) || ay2.m3571(str)) {
            throw new Exception(browserActivity.getString(R.string.invalid_url));
        }
        String m4508 = d43.m4508(str);
        ConcurrentHashMap concurrentHashMap = f18046;
        Integer num = (Integer) concurrentHashMap.get(m4508);
        int i2 = 0;
        if (num != null) {
            concurrentHashMap.put(m4508, Integer.valueOf(num.intValue() + 1));
            if (num.intValue() > 0) {
                lightningView.stopLoading();
                AtomicReference atomicReference = new AtomicReference();
                PreviewBottomSheet.newInstance(str, Boolean.TRUE, null, new ce(atomicReference, 2), false, d43.m4567(d43.f4112).f11258).setOnDismissListener((DialogInterface.OnDismissListener) new t40(lightningView, atomicReference, str, i2)).show(browserActivity);
                return;
            }
            str2 = str;
        } else {
            str2 = str;
            concurrentHashMap.put(m4508, 1);
        }
        View inflate = browserActivity.getLayoutInflater().inflate(R.layout.dialog_cloudflare_issue, (ViewGroup) null);
        MaterialProgressBar materialProgressBar = (MaterialProgressBar) inflate.findViewById(R.id.progressWheel);
        WebView webView = (WebView) inflate.findViewById(R.id.preview);
        try {
            if (browserActivity.isDarkTheme()) {
                inflate.findViewById(R.id.previewLayout).setBackgroundColor(browserActivity.getResources().getColor(R.color.background_dark));
            }
        } catch (Exception unused) {
        }
        try {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setCacheMode(-1);
            settings.setDatabaseEnabled(true);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setAllowContentAccess(true);
            settings.setAllowFileAccess(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setSupportMultipleWindows(false);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            String userAgent = lightningView.getUserAgent();
            if (TextUtils.isEmpty(userAgent)) {
                userAgent = d43.m4524(browserActivity, d43.m4573(browserActivity));
            }
            settings.setUserAgentString(userAgent);
        } catch (Throwable unused2) {
        }
        new ei1(browserActivity).title(R.string.fix_cloudflare_issue).canceledOnTouchOutside(false).customView(inflate, true).positiveText(R.string.action_cancel).showListener(new oj(materialProgressBar, lightningView, webView, str2, 1)).dismissListener(new i.i(webView, 4)).show();
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static void m10864(final Activity activity, n9 n9Var) {
        CustomDNSInfo m7870 = d43.m4567(activity).m7870();
        CustomDNSInfo m78702 = d43.m4567(activity).m7870();
        CustomDNSInfo customDNSInfo = m78702 == null ? new CustomDNSInfo() : new CustomDNSInfo(m78702);
        ViewGroup viewGroup = (ViewGroup) activity.getLayoutInflater().inflate(R.layout.dialog_custom_dns, (ViewGroup) null);
        final ESwitch eSwitch = (ESwitch) viewGroup.findViewById(R.id.enabled);
        final MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) viewGroup.findViewById(R.id.type);
        final ESwitch eSwitch2 = (ESwitch) viewGroup.findViewById(R.id.autoConnect);
        final ESwitch eSwitch3 = (ESwitch) viewGroup.findViewById(R.id.disconnectOnExit);
        ETextView eTextView = (ETextView) viewGroup.findViewById(R.id.dnsIpv4Label);
        final MaterialBetterSpinner materialBetterSpinner2 = (MaterialBetterSpinner) viewGroup.findViewById(R.id.dnsIpv4);
        ETextView eTextView2 = (ETextView) viewGroup.findViewById(R.id.dnsIpv6Label);
        final MaterialBetterSpinner materialBetterSpinner3 = (MaterialBetterSpinner) viewGroup.findViewById(R.id.dnsIpv6);
        materialBetterSpinner.setDropDownWidthBounds(viewGroup);
        materialBetterSpinner2.setDropDownWidthBounds(viewGroup);
        materialBetterSpinner3.setDropDownWidthBounds(viewGroup);
        View findViewById = viewGroup.findViewById(R.id.dnsIpv6Select);
        View findViewById2 = viewGroup.findViewById(R.id.dnsIpv6Layout);
        Integer m7854 = d43.m4567(d43.f4112).m7854(null);
        final CustomDNSInfo customDNSInfo2 = customDNSInfo;
        materialBetterSpinner.setAdapter(new rh1(activity, m7854, Arrays.asList(activity.getString(R.string.custom_dns_type_dns), "DoT", "DoH"), 3));
        final int i2 = 1;
        final String[] strArr = new String[1];
        final String[] strArr2 = new String[1];
        final xd xdVar = new xd(customDNSInfo2, eTextView, eTextView2, findViewById2, 8);
        final ke keVar = new ke(customDNSInfo2, materialBetterSpinner2, activity, m7854, materialBetterSpinner3, strArr, strArr2, 1);
        final int i3 = 0;
        if (customDNSInfo2.getType() == 1) {
            materialBetterSpinner.setSelectedIndexAndText(1);
        } else if (customDNSInfo2.getType() == 2) {
            materialBetterSpinner.setSelectedIndexAndText(2);
        } else {
            materialBetterSpinner.setSelectedIndexAndText(0);
        }
        xdVar.run();
        keVar.run();
        materialBetterSpinner2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.p40
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i4, long j) {
                int i5 = i3;
                CustomDNSInfo customDNSInfo3 = customDNSInfo2;
                MaterialBetterSpinner materialBetterSpinner4 = materialBetterSpinner2;
                String[] strArr3 = strArr;
                if (i5 != 0) {
                    strArr3[0] = null;
                    materialBetterSpinner4.setSelectedIndex(i4);
                    customDNSInfo3.setDnsServerIpv6(CustomDNSInfo.extractAddressFromOption(adapterView.getItemAtPosition(i4).toString()));
                } else {
                    strArr3[0] = null;
                    materialBetterSpinner4.setSelectedIndex(i4);
                    customDNSInfo3.setDnsServerIpv4(CustomDNSInfo.extractAddressFromOption(adapterView.getItemAtPosition(i4).toString()));
                }
            }
        });
        materialBetterSpinner3.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.p40
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i4, long j) {
                int i5 = i2;
                CustomDNSInfo customDNSInfo3 = customDNSInfo2;
                MaterialBetterSpinner materialBetterSpinner4 = materialBetterSpinner3;
                String[] strArr3 = strArr2;
                if (i5 != 0) {
                    strArr3[0] = null;
                    materialBetterSpinner4.setSelectedIndex(i4);
                    customDNSInfo3.setDnsServerIpv6(CustomDNSInfo.extractAddressFromOption(adapterView.getItemAtPosition(i4).toString()));
                } else {
                    strArr3[0] = null;
                    materialBetterSpinner4.setSelectedIndex(i4);
                    customDNSInfo3.setDnsServerIpv4(CustomDNSInfo.extractAddressFromOption(adapterView.getItemAtPosition(i4).toString()));
                }
            }
        });
        final int i4 = 0;
        viewGroup.findViewById(R.id.dnsIpv4Select).setOnClickListener(new View.OnClickListener() { // from class: i.q40
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n9 n9Var2;
                boolean z;
                int i5 = i4;
                final String[] strArr3 = strArr;
                final ke keVar2 = keVar;
                final CustomDNSInfo customDNSInfo3 = customDNSInfo2;
                Activity activity2 = activity;
                if (i5 != 0) {
                    z = true;
                    final char c = 1 == true ? 1 : 0;
                    n9Var2 = new n9() { // from class: i.v40
                        @Override // i.n9
                        /* renamed from: ۦۖ۫ */
                        public final void mo1159(Object obj) {
                            int i6 = c;
                            ke keVar3 = keVar2;
                            CustomDNSInfo customDNSInfo4 = customDNSInfo3;
                            String[] strArr4 = strArr3;
                            String str = (String) obj;
                            if (i6 != 0) {
                                strArr4[0] = str;
                                customDNSInfo4.setDnsServerIpv6(str);
                            } else {
                                strArr4[0] = str;
                                customDNSInfo4.setDnsServerIpv4(str);
                            }
                            keVar3.run();
                        }
                    };
                } else {
                    z = false;
                    final Object[] objArr = 0 == true ? 1 : 0;
                    n9Var2 = new n9() { // from class: i.v40
                        @Override // i.n9
                        /* renamed from: ۦۖ۫ */
                        public final void mo1159(Object obj) {
                            int i6 = objArr;
                            ke keVar3 = keVar2;
                            CustomDNSInfo customDNSInfo4 = customDNSInfo3;
                            String[] strArr4 = strArr3;
                            String str = (String) obj;
                            if (i6 != 0) {
                                strArr4[0] = str;
                                customDNSInfo4.setDnsServerIpv6(str);
                            } else {
                                strArr4[0] = str;
                                customDNSInfo4.setDnsServerIpv4(str);
                            }
                            keVar3.run();
                        }
                    };
                }
                idm.internet.download.manager.a.m10862(activity2, customDNSInfo3, z, keVar2, n9Var2);
            }
        });
        final int i5 = 1;
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: i.q40
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n9 n9Var2;
                boolean z;
                int i52 = i5;
                final String[] strArr3 = strArr2;
                final ke keVar2 = keVar;
                final CustomDNSInfo customDNSInfo3 = customDNSInfo2;
                Activity activity2 = activity;
                if (i52 != 0) {
                    z = true;
                    final int c = 1 == true ? 1 : 0;
                    n9Var2 = new n9() { // from class: i.v40
                        @Override // i.n9
                        /* renamed from: ۦۖ۫ */
                        public final void mo1159(Object obj) {
                            int i6 = c;
                            ke keVar3 = keVar2;
                            CustomDNSInfo customDNSInfo4 = customDNSInfo3;
                            String[] strArr4 = strArr3;
                            String str = (String) obj;
                            if (i6 != 0) {
                                strArr4[0] = str;
                                customDNSInfo4.setDnsServerIpv6(str);
                            } else {
                                strArr4[0] = str;
                                customDNSInfo4.setDnsServerIpv4(str);
                            }
                            keVar3.run();
                        }
                    };
                } else {
                    z = false;
                    final int objArr = 0 == true ? 1 : 0;
                    n9Var2 = new n9() { // from class: i.v40
                        @Override // i.n9
                        /* renamed from: ۦۖ۫ */
                        public final void mo1159(Object obj) {
                            int i6 = objArr;
                            ke keVar3 = keVar2;
                            CustomDNSInfo customDNSInfo4 = customDNSInfo3;
                            String[] strArr4 = strArr3;
                            String str = (String) obj;
                            if (i6 != 0) {
                                strArr4[0] = str;
                                customDNSInfo4.setDnsServerIpv6(str);
                            } else {
                                strArr4[0] = str;
                                customDNSInfo4.setDnsServerIpv4(str);
                            }
                            keVar3.run();
                        }
                    };
                }
                idm.internet.download.manager.a.m10862(activity2, customDNSInfo3, z, keVar2, n9Var2);
            }
        });
        eSwitch.setChecked(customDNSInfo2.isEnabled());
        eSwitch2.setChecked(customDNSInfo2.isAutoConnect());
        eSwitch3.setChecked(customDNSInfo2.isDisconnectOnExit());
        materialBetterSpinner.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.r40
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i6, long j) {
                MaterialBetterSpinner.this.setSelectedIndex(i6);
                customDNSInfo2.setType(i6);
                strArr[0] = null;
                strArr2[0] = null;
                xdVar.run();
                keVar.run();
            }
        });
        new ei1(activity).title(R.string.custom_dns_settings).canceledOnTouchOutside(false).autoDismiss(false).customView((View) viewGroup, true).positiveText(R.string.action_save).negativeText(R.string.action_cancel).neutralText(R.string.agent_default).onPositive(new vk(materialBetterSpinner2, customDNSInfo2, materialBetterSpinner3, eSwitch, activity, eSwitch2, eSwitch3, n9Var, m7870, 1)).onNeutral(new li1() { // from class: i.s40
            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                MaterialBetterSpinner materialBetterSpinner4 = MaterialBetterSpinner.this;
                materialBetterSpinner4.setEnabled(false);
                MaterialBetterSpinner materialBetterSpinner5 = materialBetterSpinner2;
                materialBetterSpinner5.setEnabled(false);
                MaterialBetterSpinner materialBetterSpinner6 = materialBetterSpinner3;
                materialBetterSpinner6.setEnabled(false);
                strArr[0] = null;
                strArr2[0] = null;
                CustomDNSInfo customDNSInfo3 = customDNSInfo2;
                customDNSInfo3.setDefault(false);
                eSwitch.setChecked(customDNSInfo3.isEnabled());
                eSwitch2.setChecked(customDNSInfo3.isAutoConnect());
                eSwitch3.setChecked(customDNSInfo3.isDisconnectOnExit());
                if (customDNSInfo3.getType() == 1) {
                    materialBetterSpinner4.setSelectedIndexAndText(1);
                } else if (customDNSInfo3.getType() == 2) {
                    materialBetterSpinner4.setSelectedIndexAndText(2);
                } else {
                    materialBetterSpinner4.setSelectedIndexAndText(0);
                }
                xdVar.run();
                keVar.run();
                materialBetterSpinner4.setEnabled(true);
                materialBetterSpinner5.setEnabled(true);
                materialBetterSpinner6.setEnabled(true);
            }
        }).onNegative(new mw(24)).show();
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static void m10865(MaterialBetterSpinner materialBetterSpinner, List list, String str) {
        if (!TextUtils.isEmpty(str)) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (str.equals(CustomDNSInfo.extractAddressFromOption((String) list.get(i2)))) {
                    materialBetterSpinner.setSelectedIndexAndText(i2);
                    return;
                }
            }
        }
        materialBetterSpinner.setSelectedIndexAndText(0);
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static void m10866(final Activity activity, final c01 c01Var, final TileInfo tileInfo) {
        final boolean m4716 = d43.m4716(activity);
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_set_icon_and_label, (ViewGroup) null);
        inflate.findViewById(R.id.subtitleLL).setVisibility(0);
        final ImageView imageView = (ImageView) inflate.findViewById(R.id.icon);
        EditText editText = (EditText) inflate.findViewById(R.id.label);
        EditText editText2 = (EditText) inflate.findViewById(R.id.subtitle);
        final Integer m7856 = d43.m4567(d43.f4112).m7856(null);
        if (m7856 != null) {
            imageView.setColorFilter(m7856.intValue());
        }
        if (tileInfo.getIconBitmap() != null) {
            imageView.setImageBitmap(tileInfo.getIconBitmap());
        } else {
            imageView.setImageResource(m4716 ? tileInfo.getIconResDark() : tileInfo.getIconResLight());
        }
        editText.setText(tileInfo.getLabel());
        editText2.setText(tileInfo.getSubtitle());
        final AtomicReference atomicReference = new AtomicReference(tileInfo.getIconBitmap());
        inflate.findViewById(R.id.action_edit).setOnClickListener(new u30(activity, 0));
        inflate.findViewById(R.id.action_reset).setOnClickListener(new View.OnClickListener() { // from class: i.v30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                atomicReference.set(null);
                Integer num = m7856;
                ImageView imageView2 = imageView;
                if (num != null) {
                    imageView2.setColorFilter(num.intValue());
                }
                boolean z = m4716;
                TileInfo tileInfo2 = tileInfo;
                imageView2.setImageResource(z ? tileInfo2.getIconResDark() : tileInfo2.getIconResLight());
            }
        });
        new ei1(activity).title(tileInfo.getActionName()).canceledOnTouchOutside(false).customView(inflate, false).positiveText(activity.getString(R.string.action_set)).negativeText(activity.getString(R.string.action_cancel)).onPositive(new g4(tileInfo, editText, editText2, atomicReference, 9, false)).showListener(new DialogInterface.OnShowListener() { // from class: i.w30
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Activity activity2 = activity;
                ((vw0) activity2).setActivityResultListener(new y30(activity2, imageView, tileInfo, c01Var, m7856, atomicReference, m4716));
            }
        }).dismissListener(new k60(activity, 1)).show();
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static void m10867(c01 c01Var, String str, String str2, n9 n9Var, Intent... intentArr) {
        new xe(c01Var, c01Var.getActivity2(), intentArr, str2, str, n9Var).execute();
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static boolean m10868(MaterialBetterSpinner materialBetterSpinner, CustomDNSInfo customDNSInfo, boolean z, String str) {
        if (!TextUtils.isEmpty(str)) {
            List<String> allDnsOptionsForDropdown = customDNSInfo.getAllDnsOptionsForDropdown(customDNSInfo.getType(), z);
            for (int size = CustomDNSInfo.getPresetDnsOptions(customDNSInfo.getType(), z).size(); size < allDnsOptionsForDropdown.size(); size++) {
                if (str.equals(CustomDNSInfo.extractAddressFromOption(allDnsOptionsForDropdown.get(size)))) {
                    materialBetterSpinner.setSelectedIndexAndText(size);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static void m10869(c01 c01Var, CharSequence charSequence, IActionableDialogStringResProvider iActionableDialogStringResProvider, List list, n9 n9Var, List list2, String str, boolean z) {
        AtomicReference atomicReference = new AtomicReference();
        Activity activity2 = c01Var.getActivity2();
        View inflate = activity2.getLayoutInflater().inflate(R.layout.dialog_actionable_list, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.search);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        TextView textView = (TextView) inflate.findViewById(R.id.noRecord);
        textView.setTextColor(d43.m4483(d43.f4112));
        ActionableAdapter actionableAdapter = new ActionableAdapter(textView, list, null);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(actionableAdapter);
        int i2 = 3;
        editText.addTextChangedListener(new ai1(actionableAdapter, i2));
        ((CheckBox) inflate.findViewById(R.id.select_all)).setOnCheckedChangeListener(new xh1(actionableAdapter, i2));
        mi1 build = new ei1(activity2).title(TextUtils.concat(charSequence, " (", String.valueOf(list.size()), ")")).autoDismiss(false).cancelable(false).customView(inflate, false).positiveText(iActionableDialogStringResProvider.getActionText(activity2)).neutralText(R.string.close).negativeText(str, d43.m4746(list2)).onPositive(new l40(actionableAdapter, iActionableDialogStringResProvider, activity2, n9Var, atomicReference, c01Var, z, inflate)).onNegative(new ti(c01Var, charSequence, str, iActionableDialogStringResProvider, list2, n9Var, 4)).onNeutral(new mw(23)).build();
        atomicReference.set(build);
        build.show();
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static void m10870(final Activity activity, final dy0 dy0Var) {
        int m9241 = t8.m9241(activity);
        LayoutInflater from = LayoutInflater.from(activity);
        View inflate = from.inflate(R.layout.dialog_app_icon_chooser, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.icons);
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(R.dimen.md_dialog_frame_margin);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        int i2 = -dimensionPixelSize;
        layoutParams.setMargins(i2, layoutParams.topMargin, i2, layoutParams.bottomMargin);
        layoutParams.setMarginStart(i2);
        layoutParams.setMarginEnd(i2);
        final mi1 build = new ei1(activity).title(R.string.app_icon).canceledOnTouchOutside(false).customView(inflate, true).negativeText(R.string.action_cancel).build();
        for (int i3 = 0; i3 < 5; i3++) {
            final int i4 = t8.f13851[i3];
            View inflate2 = from.inflate(R.layout.object_app_icon_choice, (ViewGroup) linearLayout, false);
            ((ImageView) inflate2.findViewById(R.id.icon)).setImageResource(t8.m9242(i4));
            TextView textView = (TextView) inflate2.findViewById(R.id.title);
            textView.setText(t8.f13853[t8.m9240(i4) ? i4 : 0]);
            textView.setTypeface(null, i4 == m9241 ? 1 : 0);
            inflate2.setSelected(i4 == m9241);
            inflate2.setOnClickListener(new View.OnClickListener() { // from class: i.b50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mi1 mi1Var = mi1.this;
                    Activity activity2 = activity;
                    int i5 = i4;
                    IntConsumer intConsumer = dy0Var;
                    mi1Var.dismiss();
                    int[] iArr = t8.f13848;
                    Context applicationContext = activity2.getApplicationContext();
                    ox0 m4567 = d43.m4567(applicationContext);
                    m4567.f11185 = i5;
                    d43.m4566(d43.f4112).m7594(m4567.f11185, "app_icon");
                    rz0.m9049();
                    p7.m8078().m8122(new y7(applicationContext, 2));
                    if (intConsumer != null) {
                        intConsumer.accept(i5);
                    }
                }
            });
            linearLayout.addView(inflate2);
        }
        build.show();
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static boolean m10871(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String trim = str.trim();
        return d43.m4292(trim) && !d43.m4744(trim);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static void m10872(Activity activity, boolean z, String str, ce ceVar, mk1 mk1Var) {
        AtomicReference atomicReference = new AtomicReference();
        String str2 = d43.m4567(activity).f10990;
        String str3 = d43.m4567(activity).f11363;
        boolean z2 = d43.m4567(activity).f11258;
        String m9757 = vs1.m9757(zw1.m10437("https://accounts.google.com/o/oauth2/auth?client_id=", str2, "&redirect_uri=", str3, "&response_type=code&scope="), str, "&access_type=offline&prompt=consent");
        View inflate = activity.getLayoutInflater().inflate(R.layout.link_preview, (ViewGroup) null);
        WebView webView = (WebView) inflate.findViewById(R.id.preview);
        int i2 = 1;
        rz0.m9085(webView, m9757, true, true);
        inflate.findViewById(R.id.progressWheel).setVisibility(8);
        if (z) {
            try {
                inflate.findViewById(R.id.previewLayout).setBackgroundColor(activity.getResources().getColor(R.color.background_dark));
            } catch (Exception unused) {
            }
        }
        StringBuilder sb = new StringBuilder(d43.m4567(activity).m7893());
        try {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setCacheMode(-1);
            settings.setDatabaseEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
            settings.setUserAgentString(sb.toString());
        } catch (Throwable unused2) {
        }
        int i3 = 0;
        mi1 build = new ei1(activity).autoDismiss(false).customView(inflate, false).cancelable(false).title(activity.getString(R.string.google_drive_access_token)).positiveText(activity.getString(R.string.close)).neutralText(activity.getString(R.string.title_user_agent)).showListener(new h40(webView, m9757, i3)).onPositive(new mw(18)).onNeutral(new i.m1(activity, sb, webView, 15)).dismissListener(new z50(atomicReference, webView, mk1Var, i3)).build();
        webView.setDownloadListener(new z8(i2));
        webView.setWebViewClient(new a60(str3, webView, build, activity, str2, sb, z2, atomicReference, ceVar));
        build.show();
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static boolean m10873(String str) {
        if (TextUtils.isEmpty(str) || !d43.m4277(str)) {
            return false;
        }
        try {
            URL url = new URL(str);
            String lowerCase = d43.m4429(url.getProtocol()).toLowerCase(Locale.ROOT);
            if (TextUtils.isEmpty(url.getHost())) {
                return false;
            }
            return d43.m4273(lowerCase, "https");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static String m10874(Context context, DownloadInfo downloadInfo, String str, boolean z) {
        try {
            if (t80.m9252().m9257().m7450(downloadInfo.getUUID(), downloadInfo.getDir(), str) == 1) {
                downloadInfo.setName(str);
                return null;
            }
        } catch (Throwable unused) {
        }
        return (!z || new lx0(downloadInfo.getDir(), str).m7037(downloadInfo.getName())) ? context.getString(R.string.some_error_occurred_try_again) : context.getString(R.string.renamed_not_recorded, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static boolean m10875(Activity activity) {
        if (!(activity instanceof q60) || !((q60) activity).isRebuildingFilters()) {
            return false;
        }
        d43.m4315(activity, activity.getString(R.string.rebuilding_filters_close_screen), 1);
        return true;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static void m10876(Activity activity, boolean z, String str, String str2, String str3, String str4, String str5, Map map, boolean z2, boolean z3, String str6, boolean z4, boolean z5) {
        m10877(null, null, activity, null, null, z3 ? u02.image : u02.media, str, str2, str3, str4, str5, str6, map, z, z2, false, z4, z5, false);
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static void m10877(final AdBlock adBlock, final IDMDownloadListener iDMDownloadListener, final Activity activity, final n9 n9Var, final n9 n9Var2, final u02 u02Var, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final Map map, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6) {
        p7 m8078;
        Runnable runnable;
        if (!(activity instanceof FragmentActivity) || d43.m4567(activity).f11376) {
            m8078 = p7.m8078();
            runnable = new Runnable() { // from class: i.k40
                /* JADX WARN: Removed duplicated region for block: B:36:0x01c9  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0208  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x0214  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x0268  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x028a  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x0242  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x020a  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    String str7;
                    ei1 positiveText;
                    q30 q30Var;
                    u02 u02Var2;
                    ei1 ei1Var;
                    n9 n9Var3;
                    AtomicBoolean atomicBoolean;
                    int i2;
                    u02 u02Var3;
                    WebChromeClient k50Var;
                    boolean isEmpty;
                    String m5288;
                    String str8;
                    String str9 = str4;
                    ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                    Activity activity2 = activity;
                    View inflate = activity2.getLayoutInflater().inflate(R.layout.link_preview_with_refresh, (ViewGroup) null);
                    SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) inflate.findViewById(R.id.swipe);
                    Integer m7844 = d43.m4567(activity2).m7844(null);
                    if (m7844 != null) {
                        swipeRefreshLayout.setColorSchemeColors(m7844.intValue());
                    } else if (d43.m4716(activity2)) {
                        swipeRefreshLayout.setColorSchemeResources(R.color.ff80cbc4);
                    } else {
                        swipeRefreshLayout.setColorSchemeResources(R.color.accent);
                    }
                    final PinchWebview pinchWebview = (PinchWebview) inflate.findViewById(R.id.preview);
                    pinchWebview.setVisibility(4);
                    pinchWebview.setIncognito(z);
                    final String str10 = str;
                    boolean m9085 = rz0.m9085(pinchWebview, str10, true, true);
                    MaterialProgressBar materialProgressBar = (MaterialProgressBar) inflate.findViewById(R.id.progressWheel);
                    try {
                        if (d43.m4716(activity2)) {
                            inflate.findViewById(R.id.previewLayout).setBackgroundColor(activity2.getResources().getColor(R.color.background_dark));
                        }
                    } catch (Exception unused) {
                    }
                    int i3 = 0;
                    try {
                        WebSettings settings = pinchWebview.getSettings();
                        settings.setJavaScriptEnabled(!d43.m4567(activity2).m7927(d43.m4567(activity2).f11258));
                        if (z6) {
                            settings.setLoadsImagesAutomatically(false);
                        }
                        settings.setDomStorageEnabled(true);
                        settings.setCacheMode(-1);
                        settings.setDatabaseEnabled(true);
                        settings.setSupportZoom(true);
                        settings.setBuiltInZoomControls(true);
                        settings.setDisplayZoomControls(false);
                        settings.setAllowContentAccess(true);
                        settings.setAllowFileAccess(true);
                        settings.setJavaScriptCanOpenWindowsAutomatically(true);
                        settings.setSupportMultipleWindows(false);
                        settings.setUseWideViewPort(true);
                        settings.setLoadWithOverviewMode(true);
                        settings.setMediaPlaybackRequiresUserGesture(false);
                        if (TextUtils.isEmpty(str9)) {
                            settings.setUserAgentString(d43.m4524(activity2, d43.m4573(activity2)));
                        } else {
                            settings.setUserAgentString(str9);
                        }
                    } catch (Throwable unused2) {
                    }
                    try {
                        if (rz0.m9014("DOCUMENT_START_SCRIPT")) {
                            String m8955 = rz0.m8955(activity2, "idm_video_player.js");
                            if (!TextUtils.isEmpty(m8955)) {
                                da3.m4805(pinchWebview, m8955, Collections.singleton("*"));
                            }
                            String m89552 = rz0.m8955(activity2, "idm_iframe_agent.js");
                            if (!TextUtils.isEmpty(m89552)) {
                                da3.m4805(pinchWebview, m89552, Collections.singleton("*"));
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                    materialProgressBar.setVisibility(0);
                    swipeRefreshLayout.setOnChildScrollUpCallback(new bi1(pinchWebview, 26));
                    swipeRefreshLayout.setOnRefreshListener(new s4(21, swipeRefreshLayout, pinchWebview));
                    ei1 dismissListener = new ei1(activity2).canceledOnTouchOutside(false).customView(inflate, false).showListener(new ya(pinchWebview, 2)).dismissListener(new f50(i3, pinchWebview, newSingleThreadExecutor));
                    n9 n9Var4 = n9Var;
                    boolean z7 = z4;
                    String str11 = str2;
                    boolean z8 = z5;
                    u02 u02Var4 = u02Var;
                    if (n9Var4 != null) {
                        positiveText = dismissListener.negativeText(activity2.getString(R.string.close)).positiveText(activity2.getString(R.string.action_download));
                        q30Var = new q30(activity2, str10, z7, str11, str9, z8, n9Var4);
                        u02Var2 = u02Var4;
                        ei1Var = dismissListener;
                        str7 = str11;
                    } else {
                        str7 = str11;
                        if (u02Var4 != u02.media && u02Var4 != u02.image) {
                            dismissListener.positiveText(activity2.getString(R.string.close));
                            u02Var2 = u02Var4;
                            ei1Var = dismissListener;
                            n9Var3 = n9Var2;
                            if (n9Var3 != null) {
                                ei1Var.neutralText(activity2.getString(R.string.dialog_open_new_tab));
                                ei1Var.onNeutral(new s4(13, n9Var3, str10));
                            }
                            ei1Var.show();
                            final AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
                            final IDMDownloadListener iDMDownloadListener2 = iDMDownloadListener;
                            final String str12 = str7;
                            int i4 = 0;
                            DownloadListener downloadListener = new DownloadListener() { // from class: i.r30
                                @Override // android.webkit.DownloadListener
                                public final void onDownloadStart(String str13, String str14, String str15, String str16, long j) {
                                    String str17;
                                    IDMDownloadListener iDMDownloadListener3 = IDMDownloadListener.this;
                                    PinchWebview pinchWebview2 = pinchWebview;
                                    if (iDMDownloadListener3 != null) {
                                        str17 = str16;
                                        iDMDownloadListener3.onDownloadStart(str13, d43.m4429(d43.m4402(pinchWebview2.getUrl()) ? pinchWebview2.getUrl() : null, str12), str14, str15, str17, j, false, null);
                                    } else {
                                        str17 = str16;
                                    }
                                    AtomicBoolean atomicBoolean3 = atomicBoolean2;
                                    if (atomicBoolean3.get()) {
                                        atomicBoolean3.set(false);
                                        int m4533 = d43.m4533(d43.m4536(str13, str15, str17, null), str17);
                                        if (m4533 == 3 || m4533 == 4 || m4533 == 5) {
                                            return;
                                        }
                                        CharSequence[] charSequenceArr = {str13};
                                        String str18 = str10;
                                        if (d43.m4273(str18, charSequenceArr)) {
                                            pinchWebview2.loadDataWithBaseURL(str18, "<!DOCTYPE html><html><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no\"><head></head><body style='margin: 10px 10px 10px 15px;'><p style='text-align: center; color: red;'>Unable to preview</p></body></html>", "text/html", "utf-8", null);
                                        }
                                    }
                                }
                            };
                            PinchWebview pinchWebview2 = pinchWebview;
                            pinchWebview2.setDownloadListener(downloadListener);
                            AdBlock adBlock2 = adBlock;
                            atomicBoolean = new AtomicBoolean(adBlock2 == null);
                            if (atomicBoolean.get()) {
                                i2 = 1;
                                u02Var3 = u02Var2;
                                pinchWebview2.setWebViewClient(new j50(m9085, pinchWebview2, materialProgressBar, swipeRefreshLayout));
                                k50Var = new k50(materialProgressBar, swipeRefreshLayout, i4);
                            } else {
                                AtomicReference atomicReference = new AtomicReference();
                                StringBuilder sb = new StringBuilder();
                                h50 h50Var = new h50(adBlock2, str10, atomicBoolean, str7, atomicReference, m9085, pinchWebview2, materialProgressBar, swipeRefreshLayout);
                                pinchWebview2 = pinchWebview2;
                                pinchWebview2.setWebViewClient(h50Var);
                                i2 = 1;
                                u02Var3 = u02Var2;
                                k50Var = new i50(atomicBoolean, atomicReference, sb, newSingleThreadExecutor, adBlock2, materialProgressBar, swipeRefreshLayout);
                            }
                            pinchWebview2.setWebChromeClient(k50Var);
                            isEmpty = TextUtils.isEmpty(str7);
                            boolean z9 = z2;
                            if (isEmpty) {
                                if (u02Var3 != u02.media) {
                                    HashMap hashMap = new HashMap(i2);
                                    hashMap.put(LightningView.HEADER_REFERER, str7);
                                    pinchWebview2.loadUrl(str10, hashMap);
                                    return;
                                } else {
                                    atomicBoolean2.set(false);
                                    m5288 = z9 ? f30.m5288("<!DOCTYPE html><html><meta name='viewport' content='width=device-width, height=device-height'><head><style>body{margin: 0;height: 100%;} audio{position: absolute; top: 0; right: 0; bottom: 0; left: 0; margin: auto; max-width: 100%; max-height: 100%; user-select: none;}</style></head><body><audio controls width='100%' height='100%'><source src='", str10, "'></audio></body></html>") : f30.m5288("<!DOCTYPE html><html><meta name='viewport' content='width=device-width, height=device-height'><head><style>body{margin: 0;height: 100%;} video{position: absolute; top: 0; right: 0; bottom: 0; left: 0; margin: auto; max-width: 100%; max-height: 100%; user-select: none;}</style></head><body><video controls width='100%' height='100%'><source src='", str10, "'></video></body></html>");
                                    str8 = str7;
                                }
                            } else if (u02Var3 != u02.media) {
                                pinchWebview2.loadUrl(str10);
                                return;
                            } else {
                                atomicBoolean2.set(false);
                                m5288 = z9 ? f30.m5288("<!DOCTYPE html><html><meta name='viewport' content='width=device-width, height=device-height'><head><style>body{margin: 0;height: 100%;} audio{position: absolute; top: 0; right: 0; bottom: 0; left: 0; margin: auto; max-width: 100%; max-height: 100%; user-select: none;}</style></head><body><audio controls width='100%' height='100%'><source src='", str10, "'></audio></body></html>") : f30.m5288("<!DOCTYPE html><html><meta name='viewport' content='width=device-width, height=device-height'><head><style>body{margin: 0;height: 100%;} video{position: absolute; top: 0; right: 0; bottom: 0; left: 0; margin: auto; max-width: 100%; max-height: 100%; user-select: none;}</style></head><body><video controls width='100%' height='100%'><source src='", str10, "'></video></body></html>");
                                str8 = str10;
                            }
                            pinchWebview2.loadDataWithBaseURL(str8, m5288, "text/html", "utf-8", null);
                        }
                        positiveText = dismissListener.negativeText(activity2.getString(R.string.close)).positiveText(activity2.getString(R.string.action_download));
                        u02Var2 = u02Var4;
                        ei1Var = dismissListener;
                        q30Var = new q30(activity2, str10, str7, str9, z8, str6, z7);
                    }
                    positiveText.onPositive(q30Var);
                    n9Var3 = n9Var2;
                    if (n9Var3 != null) {
                    }
                    ei1Var.show();
                    final AtomicBoolean atomicBoolean22 = new AtomicBoolean(true);
                    final IDMDownloadListener iDMDownloadListener22 = iDMDownloadListener;
                    final String str122 = str7;
                    int i42 = 0;
                    DownloadListener downloadListener2 = new DownloadListener() { // from class: i.r30
                        @Override // android.webkit.DownloadListener
                        public final void onDownloadStart(String str13, String str14, String str15, String str16, long j) {
                            String str17;
                            IDMDownloadListener iDMDownloadListener3 = IDMDownloadListener.this;
                            PinchWebview pinchWebview22 = pinchWebview;
                            if (iDMDownloadListener3 != null) {
                                str17 = str16;
                                iDMDownloadListener3.onDownloadStart(str13, d43.m4429(d43.m4402(pinchWebview22.getUrl()) ? pinchWebview22.getUrl() : null, str122), str14, str15, str17, j, false, null);
                            } else {
                                str17 = str16;
                            }
                            AtomicBoolean atomicBoolean3 = atomicBoolean22;
                            if (atomicBoolean3.get()) {
                                atomicBoolean3.set(false);
                                int m4533 = d43.m4533(d43.m4536(str13, str15, str17, null), str17);
                                if (m4533 == 3 || m4533 == 4 || m4533 == 5) {
                                    return;
                                }
                                CharSequence[] charSequenceArr = {str13};
                                String str18 = str10;
                                if (d43.m4273(str18, charSequenceArr)) {
                                    pinchWebview22.loadDataWithBaseURL(str18, "<!DOCTYPE html><html><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no\"><head></head><body style='margin: 10px 10px 10px 15px;'><p style='text-align: center; color: red;'>Unable to preview</p></body></html>", "text/html", "utf-8", null);
                                }
                            }
                        }
                    };
                    PinchWebview pinchWebview22 = pinchWebview;
                    pinchWebview22.setDownloadListener(downloadListener2);
                    AdBlock adBlock22 = adBlock;
                    atomicBoolean = new AtomicBoolean(adBlock22 == null);
                    if (atomicBoolean.get()) {
                    }
                    pinchWebview22.setWebChromeClient(k50Var);
                    isEmpty = TextUtils.isEmpty(str7);
                    boolean z92 = z2;
                    if (isEmpty) {
                    }
                    pinchWebview22.loadDataWithBaseURL(str8, m5288, "text/html", "utf-8", null);
                }
            };
        } else {
            m8078 = p7.m8078();
            runnable = n9Var2 == null ? new Runnable() { // from class: i.f40
                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity2 = activity;
                    String str7 = str;
                    PreviewBottomSheet.newInstance(z, str7, str2, str3, str4, str5, map, u02Var, z2, str6, n9Var, new qi(3, activity2, str7), true, iDMDownloadListener, adBlock, z4, z5, z6).show(activity2);
                }
            } : new Runnable() { // from class: i.g40
                @Override // java.lang.Runnable
                public final void run() {
                    PreviewBottomSheet.newInstance(z, str, str2, str3, str4, str5, map, u02Var, z2, str6, n9Var, n9Var2, z3, iDMDownloadListener, adBlock, z4, z5, z6).show(activity);
                }
            };
        }
        m8078.m8117(runnable);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static void m10878(Activity activity, WebView webView, String str, boolean z, n9 n9Var) {
        if (f18048.contains(activity)) {
            return;
        }
        if (z) {
            m10884(activity, str, n9Var);
            return;
        }
        try {
            he0.m5796(webView, activity.getString(R.string.userscript_page_wants_install), 5000).setAction(R.string.install, new k4((Object) activity, str, (Object) n9Var, 4)).show();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static boolean m10879(Activity activity) {
        return activity.isFinishing() || activity.isDestroyed();
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static mi1 m10880(final Activity activity) {
        final ox0 m4567 = d43.m4567(activity);
        boolean z = false;
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_translation_settings, (ViewGroup) null, false);
        ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.sw_translate_enabled);
        TextView textView = (TextView) inflate.findViewById(R.id.sp_translate_language_label);
        TextView textView2 = (TextView) inflate.findViewById(R.id.sp_translate_mode_label);
        TextView textView3 = (TextView) inflate.findViewById(R.id.tv_never_languages_label);
        final MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) inflate.findViewById(R.id.sp_translate_language);
        final MaterialBetterSpinner materialBetterSpinner2 = (MaterialBetterSpinner) inflate.findViewById(R.id.sp_translate_mode);
        TextView textView4 = (TextView) inflate.findViewById(R.id.tv_never_languages);
        TextView textView5 = (TextView) inflate.findViewById(R.id.tv_translate_powered_by);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_translate_google_logo);
        TextView textView6 = (TextView) inflate.findViewById(R.id.tv_translate_brand_translate);
        eSwitch.setChecked(m4567.f10928);
        textView5.setText(R.string.powered_by);
        textView6.setText(R.string.translate);
        AtomicReference atomicReference = new AtomicReference();
        p7.m8078().m8116(new z4(20, activity, atomicReference), new xd(atomicReference, imageView, textView6, textView5, 7));
        LinkedHashMap<String, String> languages = PageTranslator.getLanguages();
        final ArrayList arrayList = new ArrayList(languages.keySet());
        ArrayList arrayList2 = new ArrayList(languages.values());
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            boolean z2 = z;
            CharSequence[] charSequenceArr = new CharSequence[2];
            charSequenceArr[z2 ? 1 : 0] = languages.get(str);
            charSequenceArr[1] = str;
            arrayList3.add(new kt2(str, d43.m4429(charSequenceArr), z2));
            eSwitch = eSwitch;
            z = false;
        }
        final ESwitch eSwitch2 = eSwitch;
        Integer m7854 = m4567.m7854(null);
        String translationLanguage = PageTranslator.getTranslationLanguage(m4567);
        materialBetterSpinner.setAdapter(new rh1(activity, m7854, arrayList2, 1));
        int indexOf = arrayList.indexOf(translationLanguage);
        if (indexOf >= 0) {
            materialBetterSpinner.setSelectedIndexAndText(indexOf);
        } else if (!arrayList.isEmpty()) {
            materialBetterSpinner.setSelectedIndexAndText(0);
        }
        materialBetterSpinner.setOnItemClickListener(new yi(materialBetterSpinner, 3));
        materialBetterSpinner.setCallback(new t80(activity, arrayList3, materialBetterSpinner, 8));
        int i2 = 4;
        int[] iArr = {1, 2, 3, 4};
        List asList = Arrays.asList(activity.getString(R.string.never_translate), activity.getString(R.string.translate_offer), activity.getString(R.string.translate_auto), activity.getString(R.string.always_translate));
        final int i3 = m4567.f10939;
        materialBetterSpinner2.setAdapter(new rh1(activity, m7854, asList, 1));
        int max = Math.max(0, Arrays.binarySearch(iArr, i3));
        if (max >= asList.size()) {
            max = 0;
        }
        if (max < asList.size()) {
            materialBetterSpinner2.setText((CharSequence) asList.get(max));
            materialBetterSpinner2.setTag(Integer.valueOf(iArr[max]));
        }
        materialBetterSpinner2.setOnItemClickListener(new ui(materialBetterSpinner2, iArr, 1));
        ke keVar = new ke(eSwitch2, materialBetterSpinner, materialBetterSpinner2, textView4, textView, textView2, textView3, 2);
        eSwitch2.setOnCheckedChangeListener(new xh1(keVar, i2));
        keVar.run();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet m7907 = m4567.m7907();
        if (m7907 != null) {
            linkedHashSet.addAll(m7907);
        }
        m10885(textView4, linkedHashSet, languages);
        textView4.setOnClickListener(new c50(arrayList, languages, linkedHashSet, activity, textView4, 0));
        return new ei1(activity).autoDismiss(false).canceledOnTouchOutside(false).title(R.string.translation_settings).customView(inflate, true).positiveText(R.string.action_save).negativeText(R.string.action_cancel).onNegative(new mw(14)).onPositive(new li1() { // from class: i.z30
            /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
            /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
            @Override // i.li1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                String str2;
                ComponentCallbacks2 componentCallbacks2;
                boolean isChecked = eSwitch2.isChecked();
                ox0 ox0Var = ox0.this;
                ox0Var.f10928 = isChecked;
                int selectedIndex = materialBetterSpinner.getSelectedIndex();
                if (selectedIndex >= 0) {
                    ArrayList arrayList4 = arrayList;
                    if (selectedIndex < arrayList4.size()) {
                        str2 = (String) arrayList4.get(selectedIndex);
                        ox0Var.f10935 = str2;
                        MaterialBetterSpinner materialBetterSpinner3 = materialBetterSpinner2;
                        ox0Var.f10939 = !(materialBetterSpinner3.getTag() instanceof Integer) ? ((Integer) materialBetterSpinner3.getTag()).intValue() : i3;
                        StringBuilder sb = new StringBuilder();
                        for (String str3 : linkedHashSet) {
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            sb.append(str3);
                        }
                        ox0Var.f10940 = sb.toString();
                        ox0Var.f11214 = null;
                        p7.m8078().m8122(new ht2(ox0Var, 1));
                        mi1Var.dismiss();
                        componentCallbacks2 = activity;
                        if (componentCallbacks2 instanceof UIController) {
                            return;
                        }
                        ((UIController) componentCallbacks2).onTranslationSettingsChanged();
                        return;
                    }
                }
                str2 = null;
                ox0Var.f10935 = str2;
                MaterialBetterSpinner materialBetterSpinner32 = materialBetterSpinner2;
                ox0Var.f10939 = !(materialBetterSpinner32.getTag() instanceof Integer) ? ((Integer) materialBetterSpinner32.getTag()).intValue() : i3;
                StringBuilder sb2 = new StringBuilder();
                while (r2.hasNext()) {
                }
                ox0Var.f10940 = sb2.toString();
                ox0Var.f11214 = null;
                p7.m8078().m8122(new ht2(ox0Var, 1));
                mi1Var.dismiss();
                componentCallbacks2 = activity;
                if (componentCallbacks2 instanceof UIController) {
                }
            }
        }).show();
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static void m10881(Activity activity, int i2, n9 n9Var) {
        int i3 = 0;
        new ei1(activity).canceledOnTouchOutside(false).autoDismiss(false).title(activity.getString(R.string.title_text_size) + " %").inputType(2).inputRange(2, 3).input((CharSequence) null, (CharSequence) (i2 > 0 ? String.valueOf(Math.min(i2, 999)) : null), true, (hi1) new mw(20)).positiveText(R.string.action_save).negativeText(R.string.action_cancel).neutralText(R.string.preview).onPositive(new j40(n9Var, i3)).onNegative(new mw(22)).onNeutral(new b40(activity, 1)).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static void m10882(Activity activity, DialogInterface dialogInterface, DownloadInfo downloadInfo, TextView textView) {
        List<TorrentFile> arrayList;
        boolean z = d43.m4567(activity).f11296;
        lr2 lr2Var = new lr2();
        e40 e40Var = new e40(activity, lr2Var, downloadInfo, z, textView);
        if ((activity instanceof c01) || (dialogInterface instanceof c01)) {
            new x3((c01) (dialogInterface instanceof c01 ? dialogInterface : activity), downloadInfo, z, lr2Var, e40Var).execute();
            return;
        }
        if (downloadInfo.isTorrent()) {
            Torrent torrent = downloadInfo.getTorrent();
            arrayList = z ? torrent.getFilesListInitialFolderMode(lr2Var) : torrent.getFilesList(lr2Var);
        } else {
            arrayList = new ArrayList<>();
        }
        e40Var.mo1159(arrayList);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [i.xz2, i.r] */
    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static void m10883(Activity activity, UserScript userScript, n9 n9Var, Runnable runnable) {
        if (!(activity instanceof MyAppCompatActivity)) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        MyAppCompatActivity myAppCompatActivity = (MyAppCompatActivity) activity;
        boolean z = n9Var != null && userScript.isMenuUsed() && (Utils.getShortcutMenuStrip().isEnabled() || TextUtils.isEmpty(d43.m4567(activity).f11350));
        ?? rVar = new i.r();
        rVar.f16464 = userScript;
        rVar.f16465 = new mm(n9Var, z, myAppCompatActivity, activity, (xz2) rVar);
        if (runnable != null) {
            rVar.setOnDismissListener(new i.i(runnable, 3));
        }
        try {
            rVar.show(myAppCompatActivity);
            if (z || !userScript.isMenuUsed() || userScript.isMenuOptional()) {
                return;
            }
            new i60(myAppCompatActivity, activity).execute();
        } catch (RuntimeException e) {
            if (runnable == null) {
                throw e;
            }
            runnable.run();
            throw e;
        }
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static void m10884(Activity activity, String str, n9 n9Var) {
        Activity activity2;
        if (m10879(activity)) {
            return;
        }
        Set set = f18048;
        if (!set.add(activity)) {
            return;
        }
        try {
            activity2 = activity;
            try {
                new c60(activity2, activity, str, n9Var, new p2(activity, 2)).execute();
            } catch (Error | RuntimeException e) {
                e = e;
                Throwable th = e;
                set.remove(activity2);
                throw th;
            }
        } catch (Error | RuntimeException e2) {
            e = e2;
            activity2 = activity;
        }
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static void m10885(TextView textView, LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap) {
        if (linkedHashSet.isEmpty()) {
            textView.setText(R.string.translate_never_languages_summary);
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String str2 = (String) linkedHashMap.get(str);
            if (str2 != null) {
                str = str2;
            }
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(str);
        }
        textView.setText(sb.toString());
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static void m10886(final Activity activity, final AtomicBoolean atomicBoolean) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_adblocker_filter_settings, (ViewGroup) null);
        final ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.use_hosts_to_block_website);
        final ESwitch eSwitch2 = (ESwitch) inflate.findViewById(R.id.enable_cosmetic_filters);
        final ESwitch eSwitch3 = (ESwitch) inflate.findViewById(R.id.enable_generic_cosmetic_filters);
        final ESwitch eSwitch4 = (ESwitch) inflate.findViewById(R.id.save_raw_filter_lines);
        final ESwitch eSwitch5 = (ESwitch) inflate.findViewById(R.id.enable_auto_update);
        final EditText editText = (EditText) inflate.findViewById(R.id.auto_update_interval);
        final EditText editText2 = (EditText) inflate.findViewById(R.id.number_of_parts);
        final AdblockerSettingsInfo m4460 = d43.m4460(d43.f4112);
        eSwitch.setChecked(m4460.isUseHostEntriesToBlockWebsites());
        eSwitch2.setChecked(m4460.isUseCosmeticFilters());
        eSwitch3.setChecked(m4460.isUseGenericCosmeticFilters());
        eSwitch3.setEnabled(m4460.isUseCosmeticFilters());
        eSwitch4.setChecked(m4460.isSaveRawFilterLines());
        eSwitch5.setChecked(m4460.isEnableAutoUpdate());
        editText.setEnabled(m4460.isEnableAutoUpdate());
        if (m4460.getFilterAutoUpdateIntervalInDays() > 0) {
            editText.setText(String.valueOf(m4460.getFilterAutoUpdateIntervalInDays()));
        }
        if (m4460.getNumberOfPartsForDownload() > 0) {
            editText2.setText(String.valueOf(m4460.getNumberOfPartsForDownload()));
        }
        eSwitch5.setOnCheckedChangeListener(new vj(editText, 2));
        eSwitch2.setOnCheckedChangeListener(new xh1(eSwitch3, 2));
        new ei1(activity).title(R.string.filter_settings).autoDismiss(false).canceledOnTouchOutside(false).customView(inflate, false).positiveText(R.string.action_save).negativeText(R.string.action_cancel).onNegative(new mw(21)).onPositive(new li1() { // from class: i.o40
            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                if (idm.internet.download.manager.a.m10875(activity)) {
                    return;
                }
                new s50(mi1Var, m4460, eSwitch4, atomicBoolean, eSwitch, eSwitch2, eSwitch3, eSwitch5, editText, editText2, mi1Var).execute();
            }
        }).show();
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static void m10887(c01 c01Var, DownloadInfo downloadInfo, String str, String str2, g62 g62Var, n9 n9Var) {
        Activity activity2 = c01Var.getActivity2();
        FileNameView fileNameView = (FileNameView) activity2.getLayoutInflater().inflate(R.layout.layout_filename, (ViewGroup) null);
        fileNameView.setFileName(downloadInfo.getName());
        new ei1(activity2).title(str).canceledOnTouchOutside(false).autoDismiss(false).customView((View) fileNameView, true).neutralText(R.string.reset).positiveText(str2).negativeText(R.string.action_cancel).onNegative(new mw(28)).onNeutral(new y40(fileNameView, 0)).onPositive(new ma(fileNameView, activity2, downloadInfo, c01Var, g62Var, n9Var)).show();
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static mi1 m10888(Activity activity, String str, boolean z, List list, m01 m01Var) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_searchable_list, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.search);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        TextView textView = (TextView) inflate.findViewById(R.id.noRecord);
        textView.setTextColor(d43.m4483(d43.f4112));
        SearchableAdapter searchableAdapter = new SearchableAdapter(textView, z, null, list);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(searchableAdapter);
        editText.addTextChangedListener(new x50(searchableAdapter, 0));
        mi1 build = new ei1(activity).title(TextUtils.concat(str, " (", String.valueOf(list.size()), ")")).autoDismiss(true).canceledOnTouchOutside(false).customView(inflate, false).positiveText(R.string.close).build();
        searchableAdapter.setListener(new s4(17, m01Var, build));
        build.show();
        return build;
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static void m10889(final IDMSettingsActivity iDMSettingsActivity, final int i2, final Runnable runnable) {
        int i3;
        String string;
        Class cls;
        String str;
        final ArrayList m10845 = m10845(iDMSettingsActivity);
        ox0 m4567 = d43.m4567(iDMSettingsActivity);
        int i4 = i2 != 4 ? i2 != 5 ? i2 != 6 ? m4567.f11272 : m4567.f11313 : m4567.f11317 : m4567.f11316;
        if (i4 >= 0) {
            i3 = 0;
            while (i3 < m10845.size()) {
                if (((xm2) m10845.get(i3)).f16339 == i4) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        i3 = -1;
        int i5 = i3;
        if (i2 == 4) {
            string = iDMSettingsActivity.getString(R.string.secondary);
            cls = IDMTileServiceSecondary.class;
            str = "tile2info";
        } else if (i2 == 5) {
            string = iDMSettingsActivity.getString(R.string.third);
            cls = IDMTileServiceTertiary.class;
            str = "tile3info";
        } else if (i2 != 6) {
            string = iDMSettingsActivity.getString(R.string.primary);
            cls = IDMTileServicePrimary.class;
            str = "tile1info";
        } else {
            string = iDMSettingsActivity.getString(R.string.fourth);
            cls = IDMTileServiceQuaternary.class;
            str = "tile4info";
        }
        final Class cls2 = cls;
        final String str2 = str;
        String str3 = string;
        final AtomicReference atomicReference = new AtomicReference();
        new ei1(iDMSettingsActivity).autoDismiss(false).canceledOnTouchOutside(false).title(iDMSettingsActivity.getString(R.string.select_x_tile_action, str3)).titleRightIcon(d43.m4716(iDMSettingsActivity) ? R.drawable.ic_action_edit_regular_dark : R.drawable.ic_action_edit_regular_light, new w40(m10845, i4, iDMSettingsActivity, str3, atomicReference, str2, i2)).items(m10845).itemsCallbackSingleChoice(i5, new mw(26)).positiveText(R.string.action_save).negativeText(R.string.action_cancel).onNegative(new mw(27)).onPositive(new li1() { // from class: i.x40
            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                if (mi1Var.m7286() == -1) {
                    he0.m5797(R.string.select_an_option, mi1Var.f9645).show();
                } else {
                    new e50(mi1Var, m10845, mi1Var, iDMSettingsActivity, str2, atomicReference, cls2, i2, runnable).execute();
                }
            }
        }).show();
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static void m10890(Activity activity, DownloadInfo downloadInfo, rq2 rq2Var, sq2 sq2Var) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_tracker, (ViewGroup) null, false);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.tracker_box);
        ArrayList arrayList = new ArrayList();
        if (downloadInfo.getTorrent().getNewTrackers() != null) {
            for (String str : downloadInfo.getTorrent().getNewTrackers()) {
                if (!arrayList.contains(str) && !str.equalsIgnoreCase("REMOVE") && !str.equalsIgnoreCase("ADD")) {
                    arrayList.add(str);
                }
            }
        } else {
            Tracker[] trackersWithDefaultTrackersIfRequiredCached = downloadInfo.getTorrent().getTrackersWithDefaultTrackersIfRequiredCached(activity);
            if (trackersWithDefaultTrackersIfRequiredCached != null) {
                for (Tracker tracker : trackersWithDefaultTrackersIfRequiredCached) {
                    String announceUrl = tracker.getAnnounceUrl();
                    if (!arrayList.contains(announceUrl) && !announceUrl.equalsIgnoreCase("REMOVE") && !announceUrl.equalsIgnoreCase("ADD")) {
                        arrayList.add(announceUrl);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("\n");
        }
        materialEditText.setText(sb.toString());
        arrayList.clear();
        sb.setLength(0);
        new ei1(activity).title(activity.getString(R.string.edit_trackers) + "(" + activity.getString(R.string.one_per_line) + ")").negativeText(R.string.action_cancel).positiveText(R.string.action_ok).customView(inflate, true).onPositive(new i.m1(materialEditText, downloadInfo, rq2Var, 14)).dismissListener(sq2Var).show();
    }

    /* JADX WARN: Type inference failed for: r2v24, types: [idm.internet.download.manager.AppSettingInfo, java.lang.Object] */
    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static void m10891(Activity activity) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = f18047;
            if (currentTimeMillis - atomicLong.get() >= 2000) {
                atomicLong.set(currentTimeMillis);
                ArrayList arrayList = new ArrayList();
                String str = IDMSettingsActivity.f17843;
                arrayList.add(new AppSettingInfo(str, activity.getString(R.string.settings_general), activity.getApplicationContext().getString(R.string.settings_general), false));
                String str2 = IDMSettingsActivity.f17844;
                arrayList.add(new AppSettingInfo(str2, activity.getString(R.string.automation), activity.getApplicationContext().getString(R.string.automation), false));
                String str3 = IDMSettingsActivity.f17849;
                arrayList.add(new AppSettingInfo(str3, activity.getString(R.string.notification_settings), activity.getApplicationContext().getString(R.string.notification_settings), false));
                String str4 = IDMSettingsActivity.f17850;
                arrayList.add(new AppSettingInfo(str4, activity.getString(R.string.retry_settings), activity.getApplicationContext().getString(R.string.retry_settings), false));
                String str5 = IDMSettingsActivity.f17847;
                arrayList.add(new AppSettingInfo(str5, activity.getString(R.string.proxy_settings), activity.getApplicationContext().getString(R.string.proxy_settings), false));
                String str6 = IDMSettingsActivity.f17845;
                arrayList.add(new AppSettingInfo(str6, activity.getString(R.string.torrent_settings), activity.getApplicationContext().getString(R.string.torrent_settings), false));
                String str7 = IDMSettingsActivity.f17846;
                arrayList.add(new AppSettingInfo(str7, activity.getString(R.string.settings_advanced), activity.getApplicationContext().getString(R.string.settings_advanced), false));
                String str8 = IDMSettingsActivity.f17848;
                arrayList.add(new AppSettingInfo(str8, activity.getString(R.string.overlay_notification_window), activity.getApplicationContext().getString(R.string.overlay_notification_window), false));
                arrayList.addAll(m10843(activity, str, R.xml.pref_general_n, false));
                arrayList.addAll(m10843(activity, str2, R.xml.pref_automation, false));
                arrayList.addAll(m10843(activity, str3, R.xml.pref_notification, false));
                arrayList.addAll(m10843(activity, str4, R.xml.pref_retry, false));
                arrayList.addAll(m10843(activity, str5, R.xml.pref_proxy, false));
                arrayList.addAll(m10843(activity, str6, R.xml.pref_torrent, false));
                arrayList.addAll(m10843(activity, str7, R.xml.pref_advanced, false));
                arrayList.addAll(m10843(activity, str8, R.xml.pref_overlay, false));
                String str9 = SettingsActivity.TAB_GENERAL_FRAGMENT_NAME;
                arrayList.add(new AppSettingInfo(str9, activity.getString(R.string.settings_general), activity.getApplicationContext().getString(R.string.settings_general), true));
                String str10 = SettingsActivity.TAB_MEDIA_FRAGMENT_NAME;
                arrayList.add(new AppSettingInfo(str10, activity.getString(R.string.settings_media), activity.getApplicationContext().getString(R.string.settings_media), true));
                String str11 = SettingsActivity.TAB_BOOKMARK_FRAGMENT_NAME;
                arrayList.add(new AppSettingInfo(str11, activity.getString(R.string.bookmark_settings), activity.getApplicationContext().getString(R.string.bookmark_settings), true));
                String str12 = SettingsActivity.TAB_DISPLAY_FRAGMENT_NAME;
                arrayList.add(new AppSettingInfo(str12, activity.getString(R.string.settings_display), activity.getApplicationContext().getString(R.string.settings_display), true));
                String str13 = SettingsActivity.TAB_PRIVACY_FRAGMENT_NAME;
                arrayList.add(new AppSettingInfo(str13, activity.getString(R.string.settings_privacy), activity.getApplicationContext().getString(R.string.settings_privacy), true));
                String str14 = SettingsActivity.TAB_WEBSITE_PERMISSION_FRAGMENT_NAME;
                arrayList.add(new AppSettingInfo(str14, activity.getString(R.string.website_permissions), activity.getApplicationContext().getString(R.string.website_permissions), true));
                String string = activity.getString(R.string.site_settings_list);
                String string2 = activity.getApplicationContext().getString(R.string.site_settings_list);
                ?? obj = new Object();
                obj.f17542 = -1;
                obj.f17543 = -1;
                obj.f17554 = -1;
                obj.f17555 = -1;
                obj.f17544 = true;
                obj.f17545 = string;
                obj.f17547 = string2;
                obj.f17541 = WebsiteSettingsListActivity.class;
                arrayList.add(obj);
                String str15 = SettingsActivity.TAB_ACCESSIBILITY_FRAGMENT_NAME;
                arrayList.add(new AppSettingInfo(str15, activity.getString(R.string.accessibility_settings), activity.getApplicationContext().getString(R.string.accessibility_settings), true));
                String str16 = SettingsActivity.TAB_ADVANCE_FRAGMENT_NAME;
                arrayList.add(new AppSettingInfo(str16, activity.getString(R.string.settings_advanced), activity.getApplicationContext().getString(R.string.settings_advanced), true));
                arrayList.addAll(m10843(activity, str9, R.xml.preference_general, true));
                arrayList.addAll(m10843(activity, str10, R.xml.preference_media, true));
                arrayList.addAll(m10843(activity, str11, R.xml.preference_bookmarks, true));
                arrayList.addAll(m10843(activity, str12, R.xml.preference_display, true));
                arrayList.addAll(m10843(activity, str13, R.xml.preference_privacy_o, true));
                arrayList.addAll(m10843(activity, str14, R.xml.preference_website_permissions, true));
                arrayList.addAll(m10843(activity, str15, R.xml.preference_accessibility, true));
                arrayList.addAll(m10843(activity, str16, R.xml.preference_advanced_q, true));
                new vd2(arrayList).show(activity);
            }
        } catch (Throwable th) {
            d43.m4315(activity, th.getMessage(), 1);
        }
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static void m10892(Activity activity, boolean z) {
        Map m8975 = rz0.m8975(activity);
        ArrayList arrayList = new ArrayList();
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.ALL_FRAG_POS, activity.getString(R.string.open_link_download_editor), 1));
        arrayList.add(rz0.m8953(m8975, "14", activity.getString(R.string.preview), 2));
        arrayList.add(rz0.m8953(m8975, "18", TextUtils.concat(activity.getString(R.string.preview), " (", activity.getString(R.string.block), ")"), 3));
        arrayList.add(rz0.m8953(m8975, "19", activity.getString(R.string.hide_element), 4));
        arrayList.add(rz0.m8953(m8975, "20", activity.getString(R.string.hide_element_open_panel), 5));
        arrayList.add(rz0.m8953(m8975, "17", activity.getString(R.string.open_in_app), 6));
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.DOWNLOADING_FRAG_POS, activity.getString(R.string.dialog_open_new_tab), 7));
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.ACTIVE_FRAG_POS, activity.getString(R.string.dialog_open_background_tab), 8));
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.INACTIVE_FRAG_POS, activity.getString(R.string.dialog_open_incognito_tab), 9));
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.UNFINISHED_FRAG_POS, activity.getString(R.string.copy_link_text), 10));
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.FINISHED_FRAG_POS, activity.getString(R.string.dialog_copy_link), 11));
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.ERROR_FRAG_POS, activity.getString(R.string.share_link), 12));
        arrayList.add(rz0.m8953(m8975, "15", activity.getString(R.string.preview_image), 13));
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.MISSING_FILES_FRAG_POS, activity.getString(R.string.view_image), 14));
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.SCHEDULED_FILES_FRAG_POS, activity.getString(R.string.dialog_download_image), 15));
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.SCHEDULER_FRAG_POS, activity.getString(R.string.search_by_image), 16));
        arrayList.add(rz0.m8953(m8975, HomeTabInfo.STARTED_FRAG_POS, activity.getString(R.string.copy_image_link), 17));
        arrayList.add(rz0.m8953(m8975, "12", activity.getString(R.string.share_image_link), 18));
        arrayList.add(rz0.m8953(m8975, "13", activity.getString(R.string.share_image), 19));
        arrayList.add(rz0.m8953(m8975, "16", activity.getString(R.string.open_image_in_google_lens), 20));
        Collections.sort(arrayList, Comparator.comparingInt(new i.d(2)));
        new ReorderableSelectableDialog(activity, arrayList, z, true, true, true, activity.getString(R.string.select_reorder_menu_items), new p50(activity)).show();
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static void m10893(final c01 c01Var, boolean z, final DownloadInfo downloadInfo, final List list, boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final Runnable runnable, final boolean z7, boolean z8) {
        final Activity activity2 = c01Var.getActivity2();
        boolean z9 = true;
        int i2 = 0;
        final String[] strArr = z2 ? new String[]{activity2.getString(R.string.do_nothing), activity2.getString(R.string.add_duplicate_file), activity2.getString(R.string.rename_file_and_download), activity2.getString(R.string.overwrite_file_remove_download), activity2.getString(R.string.open_file)} : new String[]{activity2.getString(R.string.do_nothing), activity2.getString(R.string.add_duplicate_file), activity2.getString(R.string.rename_file_and_download), activity2.getString(R.string.redownload_file_remove_download)};
        ei1 title = new ei1(activity2).autoDismiss(false).titleRightIcon(d43.m4716(activity2) ? R.drawable.ic_action_settings_small_dark : R.drawable.ic_action_settings_small_light, new b40(activity2, i2), !z8).canceledOnTouchOutside(false).title(z ? R.string.download_exists : R.string.file_exists);
        CharSequence m4384 = d43.m4384(d43.m4483(activity2), activity2.getString(R.string.note_download_link_exists_but_file_doesnt_exist));
        if (!z2 && z) {
            z9 = false;
        }
        title.content(m4384, z9).items(strArr).itemsCallbackSingleChoice(0, new mw(17)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).onNegative(new i.m1(c01Var, activity2, downloadInfo, 13)).cancelListener(new DialogInterface.OnCancelListener() { // from class: i.c40
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                c01 c01Var2 = c01.this;
                if (c01Var2 instanceof DownloaderForSkipEditor) {
                    idm.internet.download.manager.a.m10855(activity2.getApplicationContext(), downloadInfo, true);
                    ((DownloaderForSkipEditor) c01Var2).finish();
                }
            }
        }).onPositive(new li1() { // from class: i.d40
            @Override // i.li1
            public final void onClick(final mi1 mi1Var, m30 m30Var) {
                xg0 w50Var;
                Activity activity = activity2;
                String[] strArr2 = strArr;
                try {
                    int m7286 = mi1Var.m7286();
                    final c01 c01Var2 = c01.this;
                    final DownloadInfo downloadInfo2 = downloadInfo;
                    boolean z10 = z7;
                    final Runnable runnable2 = runnable;
                    if (m7286 == 0) {
                        w50Var = new v50(c01Var2, downloadInfo2, z10, runnable2, activity, mi1Var, c01Var2);
                    } else {
                        final boolean z11 = z3;
                        final boolean z12 = z4;
                        final Activity activity3 = activity;
                        final List list2 = list;
                        final boolean z13 = z5;
                        final boolean z14 = z6;
                        try {
                            if (m7286 == 1) {
                                w50Var = new w50(c01Var2, downloadInfo2, z11, z12, list2, activity3, z13, runnable2, z14, mi1Var, c01Var2, 0);
                            } else {
                                if (m7286 == 2) {
                                    try {
                                        idm.internet.download.manager.a.m10887(c01Var2, downloadInfo2, activity3.getString(R.string.rename_file_and_download) + "!", activity3.getString(z13 ? R.string.action_download : R.string.add), new g62() { // from class: i.m40
                                            @Override // i.g62
                                            /* renamed from: ۦۖ۫ */
                                            public final String mo5488(Object obj) {
                                                DownloadInfo downloadInfo3 = DownloadInfo.this;
                                                boolean z15 = z12;
                                                List list3 = list2;
                                                Activity activity4 = activity3;
                                                try {
                                                    downloadInfo3.resetDynamicData(false, false).setName((String) obj);
                                                    try {
                                                        t80.m9252().m9258(downloadInfo3.getUUID());
                                                    } catch (Throwable unused) {
                                                    }
                                                    if (z11) {
                                                        try {
                                                            t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo3.getUri()), downloadInfo3.getUser(), downloadInfo3.getPass(), z15);
                                                        } catch (Throwable unused2) {
                                                        }
                                                    }
                                                    if (!t80.m9252().m9257().m7422(downloadInfo3, list3)) {
                                                        throw new IllegalStateException(activity4.getString(R.string.some_error_occurred));
                                                    }
                                                    if (z13) {
                                                        DownloadService.m10560(d43.f4112, downloadInfo3, false);
                                                    }
                                                    return null;
                                                } catch (Throwable th) {
                                                    return d43.m4429(th.getMessage(), activity4.getString(R.string.some_error_occurred_try_again));
                                                }
                                            }
                                        }, new n9() { // from class: i.n40
                                            @Override // i.n9
                                            /* renamed from: ۦۖ۫ */
                                            public final void mo1159(Object obj) {
                                                String str = (String) obj;
                                                boolean isEmpty = TextUtils.isEmpty(str);
                                                Activity activity4 = activity3;
                                                if (!isEmpty) {
                                                    d43.m4315(activity4, str, 1);
                                                    return;
                                                }
                                                Runnable runnable3 = runnable2;
                                                if (runnable3 != null) {
                                                    runnable3.run();
                                                }
                                                boolean z15 = z13;
                                                DownloadInfo downloadInfo3 = downloadInfo2;
                                                if (!z15) {
                                                    idm.internet.download.manager.a.m10855(activity4.getApplicationContext(), downloadInfo3, false);
                                                }
                                                if (z14 && !d43.m4567(d43.f4112).f11030) {
                                                    d43.m4244(d43.f4112, activity4.getString(z15 ? R.string.downloading_file : R.string.added_file, downloadInfo3.getName()), 1);
                                                }
                                                idm.internet.download.manager.a.m10848(mi1Var, c01Var2);
                                            }
                                        });
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        activity = activity3;
                                        d43.m4315(activity, th.getMessage(), 1);
                                        return;
                                    }
                                }
                                if (m7286 != 3) {
                                    if (z10 && runnable2 != null) {
                                        runnable2.run();
                                    }
                                    idm.internet.download.manager.a.m10855(activity3.getApplicationContext(), downloadInfo2, true);
                                    if (m7286 == 4 && strArr2.length >= 5) {
                                        d43.m4297(activity3, downloadInfo2);
                                    }
                                    idm.internet.download.manager.a.m10848(mi1Var, c01Var2);
                                    return;
                                }
                                activity3 = activity3;
                                w50Var = new w50(c01Var2, downloadInfo2, z11, z12, list2, activity3, z13, runnable2, z14, mi1Var, c01Var2, 1);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            activity = activity3;
                        }
                    }
                    w50Var.execute();
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }).show();
    }
}
