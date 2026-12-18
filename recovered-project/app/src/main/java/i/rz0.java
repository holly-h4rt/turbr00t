package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.BrowserLauncher;
import acr.browser.lightning.activity.IncognitoActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.database.passwords.PasswordCredentialChangedException;
import acr.browser.lightning.database.passwords.PasswordCredentialTarget;
import acr.browser.lightning.database.passwords.PasswordDatabase;
import acr.browser.lightning.database.passwords.PasswordEntry;
import acr.browser.lightning.database.passwords.PasswordEntryComparator;
import acr.browser.lightning.database.passwords.PasswordManagerStorageException;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.ShortcutMenuStrip;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.BannerManager;
import acr.browser.lightning.view.BookmarksMap;
import acr.browser.lightning.view.BookmarksWriter;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.SslState;
import acr.browser.lightning.view.ThemedWebView;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.os.UserManager;
import android.os.storage.StorageManager;
import android.preference.PreferenceManager;
import android.provider.DocumentsContract;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.method.ScrollingMovementMethod;
import android.text.style.URLSpan;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.CheckBox;
import carbon.widget.RadioButton;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.BannerInfo;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.aspsine.multithreaddownload.core.TileInfo;
import com.aspsine.multithreaddownload.core.ToolbarMenuInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.aspsine.multithreaddownload.util.BrowserElementLongPressMenuOptionInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.aspsine.multithreaddownload.util.Resume;
import com.aspsine.multithreaddownload.util.Scheduler;
import com.google.firebase.messaging.Constants;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.IDMVpnService;
import idm.internet.download.manager.IntegerPair;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.TorrentDetails;
import idm.internet.download.manager.adblocker.HideElementInfo;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.URL;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class rz0 {
    public static final LinkedHashMap O;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static volatile List f13197;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static bz0 f13198;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static int f13208;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static final TreeSet f13214;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static boolean f13215;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static final AtomicInteger f13216;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static volatile boolean f13217;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static HashMap f13218;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final ConcurrentHashMap f13219;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final Object f13220;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static ResolveInfo f13221;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static boolean f13222;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static volatile zj0 f13223;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static volatile boolean f13226;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static volatile boolean f13227;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static volatile Map f13229;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static final String[] f13232;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static final bu0 f13233;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static String f13234;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static final char[] f13235;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static final Set f13236;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static TreeMap f13237;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static Integer f13238;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static String f13239;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static final LruCache f13240;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static final Object f13241;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static final AtomicBoolean f13242;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static BannerInfo f13243;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static final ConcurrentHashMap f13244;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static volatile oz0 f13245;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static Integer f13246;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static final Object f13247;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static final AtomicBoolean f13248;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static final AtomicInteger f13249;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final nd0[] f13212 = {new nd0(R.string.settings, 0), new nd0(R.string.site_settings, 12), new nd0(R.string.action_download, 1), new nd0(R.string.action_bookmarks, 2), new nd0(R.string.action_history, 3), new nd0(R.string.hint_password, 5), new nd0(R.string.browser_passwords, 15), new nd0(R.string.last_saved_tabs, 4), new nd0(R.string.hide_element_rules, 14), new nd0(R.string.userscripts, 16), new nd0(R.string.saved_pages, 6), new nd0(R.string.limit_number_of_part_for_domains, 7), new nd0(R.string.website_concurrent_limit, 8), new nd0(R.string.hosts_and_filters, 9), new nd0(R.string.drm_video_playback_response, 10), new nd0(R.string.force_enable_context_menu_choices, 11), new nd0(R.string.domain_to_app_mapping, 13)};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final ConcurrentHashMap f13211 = new ConcurrentHashMap();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final AtomicInteger f13213 = new AtomicInteger(0);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static volatile boolean f13206 = false;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final ConcurrentHashMap f13204 = new ConcurrentHashMap();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final HashSet f13205 = new HashSet();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final Handler f13209 = new Handler(Looper.getMainLooper());

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final Object f13210 = new Object();

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final AtomicBoolean f13207 = new AtomicBoolean(false);

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final WeakHashMap f13200 = new WeakHashMap();

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final AtomicBoolean f13201 = new AtomicBoolean(false);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final AtomicBoolean f13199 = new AtomicBoolean(false);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final AtomicBoolean f13203 = new AtomicBoolean(false);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final ConcurrentHashMap f13202 = new ConcurrentHashMap();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final Object f13195 = new Object();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final Object f13196 = new Object();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final AtomicBoolean f13230 = new AtomicBoolean(false);

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final AtomicBoolean f13231 = new AtomicBoolean(false);

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final AtomicBoolean f13225 = new AtomicBoolean(false);

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final Object f13224 = new Object();

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final Object f13228 = new Object();

    static {
        Map map = Collections.EMPTY_MAP;
        f13229 = map;
        O = new LinkedHashMap();
        f13219 = new ConcurrentHashMap();
        f13220 = new Object();
        f13222 = false;
        f13215 = false;
        f13216 = new AtomicInteger(1000000000);
        f13214 = new TreeSet(new k1(9));
        f13249 = new AtomicInteger(0);
        f13248 = new AtomicBoolean(false);
        f13244 = new ConcurrentHashMap();
        f13242 = new AtomicBoolean(false);
        f13247 = new Object();
        f13245 = new oz0(Collections.EMPTY_LIST, map, false, false, 0L);
        f13246 = null;
        f13238 = null;
        f13236 = Collections.newSetFromMap(new ConcurrentHashMap());
        f13237 = null;
        f13240 = new LruCache(2);
        f13241 = new Object();
        f13235 = new char[]{'\"', '\\', '\n', '\r', 8232, 8233};
        f13232 = new String[]{"\\\"", "\\\\", "\\n", "\\r", "\\u2028", "\\u2029"};
        f13233 = new bu0(3, (byte) 0);
    }

    public static List O() {
        List<ToolbarMenuInfo> list;
        try {
            if (f13197 == null) {
                if (TextUtils.isEmpty(d43.m4567(d43.f4112).f11350)) {
                    list = m8983();
                } else {
                    p7 m8078 = p7.m8078();
                    list = (List) ((y92) m8078.f11545).O(d43.m4567(d43.f4112).f11350, new lz0().getType());
                    ToolbarMenuInfo toolbarMenuInfo = null;
                    for (ToolbarMenuInfo toolbarMenuInfo2 : list) {
                        if (toolbarMenuInfo2.getActionId() == 54) {
                            toolbarMenuInfo = toolbarMenuInfo2;
                        }
                        du2 defaultIconAndNameByAction = ShortcutMenuStrip.getDefaultIconAndNameByAction(toolbarMenuInfo2.getActionId());
                        if (defaultIconAndNameByAction != null) {
                            toolbarMenuInfo2.setIconResLight(((Integer) defaultIconAndNameByAction.f4618).intValue()).setIconResDark(((Integer) defaultIconAndNameByAction.f4617).intValue()).setLabelRes(((Integer) defaultIconAndNameByAction.f4619).intValue());
                        }
                    }
                    if (toolbarMenuInfo != null) {
                        list.remove(toolbarMenuInfo);
                    }
                    if (list.size() > 1) {
                        Collections.sort(list, new k1(17));
                    }
                }
                synchronized (f13195) {
                    if (f13197 == null) {
                        f13197 = Collections.unmodifiableList(list);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return f13197;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۥۡۤۗ, reason: contains not printable characters */
    public static void m8931(DownloadService downloadService, String str, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2, int i2, boolean z3) {
        CharSequence m6569;
        iq1 iq1Var;
        try {
            Context applicationContext = downloadService.getApplicationContext();
            rq1 rq1Var = new rq1(applicationContext.getApplicationContext());
            NotificationManager notificationManager = rq1Var.f12998;
            ConcurrentHashMap concurrentHashMap = f13204;
            if (z || d43.m4567(applicationContext).f11043) {
                if (!d43.m4749(str)) {
                    boolean containsKey = concurrentHashMap.containsKey(1);
                    kq1 m9003 = m9003(downloadService, 1);
                    Notification notification = m9003.f8530;
                    if (!containsKey) {
                        eq1 eq1Var = new eq1(R.drawable.ic_action_ic_close, applicationContext.getString(R.string.exit).toUpperCase(applicationContext.getResources().getConfiguration().locale), PendingIntent.getService(applicationContext, 12, new Intent(applicationContext, (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_exit_service"), 201326592));
                        eq1 eq1Var2 = new eq1(R.drawable.ic_action_ic_start, applicationContext.getString(R.string.start_all).toUpperCase(applicationContext.getResources().getConfiguration().locale), PendingIntent.getService(applicationContext, 13, new Intent(applicationContext, (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_start_all"), 201326592));
                        eq1 eq1Var3 = new eq1(R.drawable.ic_action_ic_stop, applicationContext.getString(R.string.stop_all).toUpperCase(applicationContext.getResources().getConfiguration().locale), PendingIntent.getService(applicationContext, 14, new Intent(applicationContext, (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_stop_all_notification"), 201326592));
                        Bundle bundle = eq1Var.f5188;
                        if (bundle != null) {
                            bundle.putBoolean("pause", true);
                        }
                        Bundle bundle2 = eq1Var3.f5188;
                        if (bundle2 != null) {
                            bundle2.putBoolean("pause", true);
                        }
                        m9003.m6576(eq1Var);
                        m9003.m6576(eq1Var2);
                        m9003.m6576(eq1Var3);
                    }
                    if (charSequence == null || charSequence.length() <= 0) {
                        mq1 mq1Var = new mq1();
                        m6569 = kq1.m6569(str);
                        iq1Var = mq1Var;
                    } else {
                        mq1 mq1Var2 = new mq1();
                        m6569 = kq1.m6569(charSequence);
                        iq1Var = mq1Var2;
                    }
                    iq1Var.f7400 = m6569;
                    m9003.m6573(iq1Var);
                    m9003.f8519 = kq1.m6569(charSequence2.length() > 0 ? charSequence2 : applicationContext.getString(R.string.downloading_files));
                    m9003.f8520 = kq1.m6569(str);
                    notification.icon = t8.m9246(applicationContext);
                    m9003.m6574(2, z2);
                    m9003.m6574(16, !z2);
                    m9003.m6574(8, true);
                    notification.when = System.currentTimeMillis();
                    if (z3 && d43.m4567(applicationContext).f11038) {
                        m9003.f8513 = 100;
                        m9003.f8514 = i2;
                    } else {
                        m9003.f8513 = 0;
                        m9003.f8514 = 0;
                    }
                    m9003.f8524 = PendingIntent.getActivity(applicationContext, 0, new Intent(applicationContext, (Class<?>) MainActivity.class).setAction(Long.toString(System.currentTimeMillis())), 201326592);
                    if (z2) {
                        notification.when = 0L;
                    } else {
                        if (!m9072(applicationContext)) {
                            downloadService.stopForeground(true);
                            rq1Var.m8886(null, 1, m9003.m6578());
                            return;
                        }
                        m9003.m6573(null);
                        m9003.m6570(applicationContext.getString(R.string.started));
                        notification.when = System.currentTimeMillis();
                        m9003.m6572();
                        m9003.f8513 = 0;
                        m9003.f8514 = 0;
                    }
                    downloadService.startForeground(1, m9003.m6578());
                    return;
                }
                if (z || !d43.m4567(applicationContext).f11039) {
                    return;
                }
            }
            notificationManager.cancelAll();
            concurrentHashMap.clear();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۥۡۧۗ, reason: contains not printable characters */
    public static void m8932(WebView webView, boolean z) {
        if (webView instanceof ThemedWebView) {
            ((ThemedWebView) webView).setPreferredColorScheme(z);
        }
        m9077(webView.getSettings(), z);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static void m8933(EWebView eWebView, String str) {
        m8940(eWebView, str, new ce(eWebView, 5));
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static void m8934(WebView webView, String str, ValueCallback valueCallback) {
        if (webView != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    p7.m8078().m8117(new o7(webView, str, valueCallback, 29));
                }
            } catch (Exception unused) {
                valueCallback.onReceiveValue(null);
                return;
            }
        }
        valueCallback.onReceiveValue(null);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static PasswordEntry m8935(long j, String str) {
        List<PasswordEntry> m8969;
        oz0 oz0Var = f13245;
        if (oz0Var.f11417 && !oz0Var.f11414 && (m8969 = m8969(oz0Var, str)) != null) {
            for (PasswordEntry passwordEntry : m8969) {
                if (passwordEntry.getId() == j) {
                    return passwordEntry;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:287:0x0589, code lost:
    
        if (r32 <= 0) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x058b, code lost:
    
        r11 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x058f, code lost:
    
        r8.setComment(java.lang.String.valueOf(r11));
        r5.flush();
        r5.closeEntry();
        i.d43.m4387(r5);
        m9057(r4, r7);
        r6 = r36.setTotalFilterCount(0).setLocalSize(r7.m7021(false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x05af, code lost:
    
        if (r32 <= 0) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x05b1, code lost:
    
        r9 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x05b3, code lost:
    
        r6.setSourceSize(r9).setLocalLastUpdated(java.lang.System.currentTimeMillis()).setLastStatusText(r35.getString(com.turbr00t.idm.R.string.file_updated_successfully));
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x05c9, code lost:
    
        i.d43.m4387(r5);
        i.d43.m4408(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x058e, code lost:
    
        r11 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0206, code lost:
    
        if (r15.contains("text/html") != false) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05e1 A[Catch: all -> 0x05eb, TryCatch #3 {all -> 0x05eb, blocks: (B:179:0x047f, B:182:0x0485, B:203:0x045a, B:248:0x048d, B:249:0x049c, B:257:0x04bb, B:258:0x04ee, B:259:0x04ef, B:264:0x04fb, B:266:0x0503, B:268:0x0509, B:269:0x0524, B:282:0x0575, B:293:0x05c9, B:298:0x05da, B:299:0x05e0, B:302:0x05e1, B:303:0x05ea), top: B:98:0x0297 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0193 A[Catch: all -> 0x05f5, TryCatch #13 {all -> 0x05f5, blocks: (B:56:0x014f, B:64:0x0174, B:66:0x0193, B:67:0x019f), top: B:55:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ee A[Catch: all -> 0x0274, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x0274, blocks: (B:78:0x01ee, B:95:0x026f), top: B:76:0x01ec }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f3  */
    /* JADX WARN: Type inference failed for: r38v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.zip.ZipOutputStream, java.io.OutputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.zip.ZipOutputStream, java.io.OutputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.zip.ZipOutputStream, java.io.OutputStream, java.io.Closeable] */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m8936(Context context, final AdblockerListSource adblockerListSource, boolean z, int i2, final an1 an1Var, AtomicBoolean atomicBoolean) {
        boolean z2;
        boolean z3;
        AtomicBoolean atomicBoolean2;
        File file;
        lx0 lx0Var;
        w52 w52Var;
        String str;
        long j;
        w52 w52Var2;
        long j2;
        AdblockerListSource adblockerListSource2;
        w52 w52Var3;
        String str2;
        int i3;
        int i4;
        long j3;
        ExecutorService executorService;
        final String str3;
        String str4;
        final long j4;
        AdblockerListSource adblockerListSource3 = adblockerListSource;
        an1 an1Var2 = an1Var;
        try {
            atomicBoolean2 = an1Var2.f2793;
        } catch (Throwable th) {
            th = th;
        }
        if (!atomicBoolean2.get()) {
            int i5 = d43.m4567(context).f11040 ? 1 : i2;
            String m4525 = d43.m4525(context);
            int sourceType = adblockerListSource3.getSourceType();
            HashMap hashMap = v4.f14974;
            w52 w52Var4 = null;
            if (sourceType == 3) {
                lx0 lx0Var2 = new lx0(adblockerListSource3.getSourceUrl());
                if (lx0Var2.m7014()) {
                    lx0 lx0Var3 = new lx0(adblockerListSource3.getLocalPath(true));
                    File file2 = lx0Var3.f9191;
                    if (!z && lx0Var3.m7014() && lx0Var2.m7021(false) == adblockerListSource3.getSourceSize() && lx0Var2.m7020() == adblockerListSource3.getSourceLastModified()) {
                        atomicBoolean.set(true);
                        adblockerListSource3.setLocalLastUpdated(System.currentTimeMillis()).setLastStatusText(context.getString(R.string.file_not_changed));
                    } else {
                        FileInputStream m7012 = lx0Var2.m7012();
                        try {
                            if (file2.getParentFile() != null) {
                                new lx0(file2.getParentFile()).m7027();
                            }
                        } catch (Throwable unused) {
                        }
                        try {
                            ?? zipOutputStream = new ZipOutputStream(lx0Var3.m7009());
                            try {
                                byte[] bArr = new byte[8192];
                                ZipEntry zipEntry = new ZipEntry("s_" + d43.m4587(file2.getName(), ".txt"));
                                zipOutputStream.putNextEntry(zipEntry);
                                while (true) {
                                    int read = m7012.read(bArr);
                                    if (read == -1) {
                                        break;
                                    }
                                    zipOutputStream.write(bArr, 0, read);
                                }
                                zipEntry.setComment(String.valueOf(lx0Var2.m7021(false)));
                                zipOutputStream.flush();
                                zipOutputStream.closeEntry();
                                d43.m4387(zipOutputStream);
                                adblockerListSource3.setTotalFilterCount(0).setLocalSize(lx0Var3.m7021(false)).setSourceSize(lx0Var2.m7021(false)).setSourceLastModified(lx0Var2.m7020()).setLocalLastUpdated(System.currentTimeMillis()).setLastStatusText(context.getString(R.string.file_updated_successfully));
                                d43.m4387(zipOutputStream);
                                z3 = true;
                            } catch (Throwable th2) {
                                th = th2;
                                w52Var4 = zipOutputStream;
                                d43.m4387(w52Var4);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } else {
                    adblockerListSource3.setLastStatusText(context.getString(R.string.file_does_not_exist, lx0Var2.f9191.getAbsolutePath()));
                }
            } else if (adblockerListSource3.getSourceType() == 2) {
                try {
                    ?? r38 = "s_";
                    lx0 lx0Var4 = new lx0(adblockerListSource3.getLocalPath(true));
                    File file3 = lx0Var4.f9191;
                    try {
                        try {
                            try {
                                if (file3.getParentFile() != null) {
                                    file = file3;
                                    try {
                                        new lx0(file.getParentFile()).m7027();
                                    } catch (Throwable unused2) {
                                    }
                                    z42 z42Var = new z42();
                                    z42Var.m10302(d43.m4694(adblockerListSource3.getSourceUrl()));
                                    z42Var.m10306("Accept-Encoding", "gzip, deflate");
                                    z42Var.m10306("User-agent", m4525);
                                    z42Var.m10306("CONNECT_TIMEOUT", "45000");
                                    z42Var.m10306("READ_TIMEOUT", "45000");
                                    if (i5 <= 1) {
                                        lx0Var = lx0Var4;
                                        z42Var.m10306("Range", "bytes=0-");
                                    } else {
                                        lx0Var = lx0Var4;
                                    }
                                    w52 w52Var5 = an1Var2.m3523(d43.m4589(d43.m4567(context).m7973()).mo8060(z42Var.m10313())).execute();
                                    int mo8313 = w52Var5.mo8313();
                                    long m4484 = d43.m4484(w52Var5, mo8313 != 206);
                                    String m4471 = d43.m4471(d43.m4429(w52Var5.mo8325(), w52Var5.mo8315()), w52Var5, m4484, 0);
                                    if (atomicBoolean2.get()) {
                                        try {
                                            if (i5 > 1) {
                                                if (mo8313 == 206 || mo8313 == 200) {
                                                    try {
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        w52Var4 = w52Var5;
                                                        w52Var5 = w52Var4;
                                                        d43.m4387(w52Var5);
                                                        throw th;
                                                    }
                                                }
                                                z42 z42Var2 = new z42();
                                                z42Var2.m10302(d43.m4694(adblockerListSource.getSourceUrl()));
                                                z42Var2.m10306("Accept-Encoding", "gzip, deflate");
                                                z42Var2.m10306("User-agent", m4525);
                                                z42Var2.m10306("CONNECT_TIMEOUT", "45000");
                                                z42Var2.m10306("READ_TIMEOUT", "45000");
                                                w52 execute = an1Var2.m3523(d43.m4589(d43.m4567(context).m7973()).mo8060(z42Var2.m10313())).execute();
                                                try {
                                                    mo8313 = execute.mo8313();
                                                    long m44842 = d43.m4484(execute, mo8313 == 206);
                                                    String m44712 = d43.m4471(d43.m4429(execute.mo8325(), execute.mo8315()), execute, m44842, 0);
                                                    if (atomicBoolean2.get()) {
                                                        d43.m4387(execute);
                                                    } else {
                                                        w52Var = execute;
                                                        j = m44842;
                                                        str = m44712;
                                                        if (mo8313 == 206 && i5 > 1) {
                                                            j2 = i5;
                                                            if (j > j2) {
                                                                try {
                                                                    if (str.contains("text/html")) {
                                                                        throw new Exception(context.getString(R.string.web_page_received));
                                                                    }
                                                                    if (!z) {
                                                                        try {
                                                                            if (j == adblockerListSource.getSourceSize() && lx0Var.m7014()) {
                                                                                atomicBoolean.set(true);
                                                                                adblockerListSource2 = adblockerListSource;
                                                                                try {
                                                                                    adblockerListSource2.setLocalLastUpdated(System.currentTimeMillis()).setLastStatusText(context.getString(R.string.file_not_changed));
                                                                                    w52Var2 = w52Var;
                                                                                    d43.m4387(w52Var2);
                                                                                } catch (Throwable th5) {
                                                                                    th = th5;
                                                                                    w52Var4 = w52Var;
                                                                                    w52Var5 = w52Var4;
                                                                                    d43.m4387(w52Var5);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th6) {
                                                                            th = th6;
                                                                            adblockerListSource2 = adblockerListSource;
                                                                        }
                                                                    }
                                                                    final Context context2 = context;
                                                                    try {
                                                                        int min = (int) Math.min(j2, Math.max(1L, j / 102400));
                                                                        String contentEncoding = w52Var.getContentEncoding();
                                                                        long j5 = j;
                                                                        AtomicReference atomicReference = new AtomicReference();
                                                                        final CountDownLatch countDownLatch = new CountDownLatch(min);
                                                                        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(min);
                                                                        d43.m4387(w52Var);
                                                                        final lx0 lx0Var5 = new lx0(file.getParentFile().getAbsolutePath(), UUID.randomUUID().toString());
                                                                        AtomicReference atomicReference2 = atomicReference;
                                                                        final AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
                                                                        try {
                                                                            long j6 = j5 / min;
                                                                            int i6 = 0;
                                                                            String str5 = r38;
                                                                            while (i6 < min) {
                                                                                final long j7 = i6 * j6;
                                                                                final AtomicReference atomicReference3 = atomicReference2;
                                                                                long j8 = i6 == min + (-1) ? 0L : j7 + j6;
                                                                                try {
                                                                                    w52 w52Var6 = w52Var;
                                                                                    str2 = str5;
                                                                                    w52Var2 = w52Var6;
                                                                                    i3 = i6;
                                                                                    i4 = min;
                                                                                    j3 = j5;
                                                                                    executorService = newFixedThreadPool;
                                                                                    str3 = m4525;
                                                                                    str4 = contentEncoding;
                                                                                    j4 = j8;
                                                                                } catch (Throwable th7) {
                                                                                    th = th7;
                                                                                    w52Var2 = w52Var;
                                                                                    w52Var4 = w52Var2;
                                                                                    w52Var5 = w52Var4;
                                                                                    d43.m4387(w52Var5);
                                                                                    throw th;
                                                                                }
                                                                                try {
                                                                                    atomicReference2 = atomicReference3;
                                                                                    executorService.execute(new Runnable() { // from class: i.py0
                                                                                        @Override // java.lang.Runnable
                                                                                        public final void run() {
                                                                                            CountDownLatch countDownLatch2;
                                                                                            w52 w52Var7;
                                                                                            StringBuilder sb;
                                                                                            q61 m7018;
                                                                                            AtomicReference atomicReference4 = atomicReference3;
                                                                                            an1 an1Var3 = an1Var;
                                                                                            AdblockerListSource adblockerListSource4 = adblockerListSource;
                                                                                            String str6 = str3;
                                                                                            long j9 = j4;
                                                                                            long j10 = j7;
                                                                                            Context context3 = context2;
                                                                                            lx0 lx0Var6 = lx0Var5;
                                                                                            AtomicBoolean atomicBoolean4 = atomicBoolean3;
                                                                                            CountDownLatch countDownLatch3 = countDownLatch;
                                                                                            try {
                                                                                            } catch (Throwable th8) {
                                                                                                th = th8;
                                                                                                countDownLatch2 = countDownLatch3;
                                                                                            }
                                                                                            if (atomicReference4.get() != null || an1Var3.f2793.get()) {
                                                                                                countDownLatch2 = countDownLatch3;
                                                                                                HashMap hashMap2 = d43.O;
                                                                                                countDownLatch2.countDown();
                                                                                            }
                                                                                            z42 z42Var3 = new z42();
                                                                                            z42Var3.m10302(d43.m4694(adblockerListSource4.getSourceUrl()));
                                                                                            countDownLatch2 = countDownLatch3;
                                                                                            try {
                                                                                                z42Var3.m10306("Accept-Encoding", "gzip, deflate");
                                                                                                z42Var3.m10306("User-agent", str6);
                                                                                                z42Var3.m10306("CONNECT_TIMEOUT", "45000");
                                                                                                z42Var3.m10306("READ_TIMEOUT", "45000");
                                                                                                if (j9 > 0) {
                                                                                                    sb = new StringBuilder("bytes=");
                                                                                                    sb.append(j10);
                                                                                                    sb.append("-");
                                                                                                    sb.append(j9);
                                                                                                } else {
                                                                                                    StringBuilder sb2 = new StringBuilder("bytes=");
                                                                                                    sb2.append(j10);
                                                                                                    sb2.append("-");
                                                                                                    sb = sb2;
                                                                                                }
                                                                                                z42Var3.m10306("Range", sb.toString());
                                                                                                w52Var7 = an1Var3.m3523(d43.m4589(d43.m4567(context3).m7973()).mo8060(z42Var3.m10313())).execute();
                                                                                                try {
                                                                                                    int mo83132 = w52Var7.mo8313();
                                                                                                    if (atomicReference4.get() == null && !an1Var3.f2793.get()) {
                                                                                                        if (mo83132 != 206) {
                                                                                                            if (mo83132 == 200 || mo83132 == 416) {
                                                                                                                atomicBoolean4.set(true);
                                                                                                                throw new Exception(context3.getString(R.string.resume_not_supported));
                                                                                                            }
                                                                                                            throw new Exception(d43.m4429(w52Var7.message(), context3.getString(R.string.unsupported_response_code) + ": " + mo83132));
                                                                                                        }
                                                                                                        InputStream mo8316 = w52Var7.mo8316();
                                                                                                        synchronized (lx0Var6) {
                                                                                                            try {
                                                                                                                m7018 = lx0Var6.m7018(context3);
                                                                                                            } finally {
                                                                                                            }
                                                                                                        }
                                                                                                        m7018.m8355(j10);
                                                                                                        try {
                                                                                                            byte[] bArr2 = new byte[8192];
                                                                                                            while (true) {
                                                                                                                int read2 = mo8316.read(bArr2);
                                                                                                                if (read2 == -1 || atomicReference4.get() != null || an1Var3.f2793.get()) {
                                                                                                                    break;
                                                                                                                } else {
                                                                                                                    m7018.m8353(read2, bArr2);
                                                                                                                }
                                                                                                            }
                                                                                                            d43.m4387(m7018);
                                                                                                        } catch (Throwable th9) {
                                                                                                            d43.m4387(m7018);
                                                                                                            throw th9;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable th10) {
                                                                                                    th = th10;
                                                                                                    try {
                                                                                                        atomicReference4.set(th);
                                                                                                        d43.m4387(w52Var7);
                                                                                                        countDownLatch2.countDown();
                                                                                                    } catch (Throwable th11) {
                                                                                                        d43.m4387(w52Var7);
                                                                                                        countDownLatch2.countDown();
                                                                                                        throw th11;
                                                                                                    }
                                                                                                }
                                                                                            } catch (Throwable th12) {
                                                                                                th = th12;
                                                                                                w52Var7 = null;
                                                                                                atomicReference4.set(th);
                                                                                                d43.m4387(w52Var7);
                                                                                                countDownLatch2.countDown();
                                                                                            }
                                                                                            d43.m4387(w52Var7);
                                                                                            countDownLatch2.countDown();
                                                                                        }
                                                                                    });
                                                                                    i6 = i3 + 1;
                                                                                    w52Var = w52Var2;
                                                                                    str5 = str2;
                                                                                    context2 = context;
                                                                                    newFixedThreadPool = executorService;
                                                                                    contentEncoding = str4;
                                                                                    j5 = j3;
                                                                                    m4525 = str3;
                                                                                    min = i4;
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                    w52Var4 = w52Var2;
                                                                                    w52Var5 = w52Var4;
                                                                                    d43.m4387(w52Var5);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            w52 w52Var7 = w52Var;
                                                                            String str6 = str5;
                                                                            w52Var2 = w52Var7;
                                                                            String str7 = contentEncoding;
                                                                            long j9 = j5;
                                                                            ExecutorService executorService2 = newFixedThreadPool;
                                                                            try {
                                                                                countDownLatch.await();
                                                                                if (atomicBoolean2.get()) {
                                                                                    d43.m4408(lx0Var5);
                                                                                    try {
                                                                                        executorService2.shutdownNow();
                                                                                    } catch (Throwable unused3) {
                                                                                    }
                                                                                    try {
                                                                                        d43.m4387(w52Var2);
                                                                                    } catch (Throwable th9) {
                                                                                        th = th9;
                                                                                        adblockerListSource3 = adblockerListSource;
                                                                                        an1Var2 = an1Var;
                                                                                        adblockerListSource3.getName();
                                                                                        z2 = false;
                                                                                        d43.m4429(th.getMessage(), th.getClass().getSimpleName());
                                                                                        if (!an1Var2.f2793.get()) {
                                                                                            adblockerListSource3.setLastStatusText(d43.m4429(th.getMessage(), th.getClass().getSimpleName()));
                                                                                        }
                                                                                        z3 = z2;
                                                                                        return z3;
                                                                                    }
                                                                                } else {
                                                                                    try {
                                                                                        if (atomicReference2.get() != null) {
                                                                                            if (!atomicBoolean3.get()) {
                                                                                                throw ((Throwable) atomicReference2.get());
                                                                                            }
                                                                                            d43.m4408(lx0Var5);
                                                                                            try {
                                                                                                boolean m8936 = m8936(context, adblockerListSource, z, 1, an1Var, atomicBoolean);
                                                                                                try {
                                                                                                    d43.m4408(lx0Var5);
                                                                                                    try {
                                                                                                        executorService2.shutdownNow();
                                                                                                    } catch (Throwable unused4) {
                                                                                                    }
                                                                                                    d43.m4387(w52Var2);
                                                                                                    return m8936;
                                                                                                } catch (Throwable th10) {
                                                                                                    th = th10;
                                                                                                    w52Var4 = w52Var2;
                                                                                                    w52Var5 = w52Var4;
                                                                                                    d43.m4387(w52Var5);
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (Throwable th11) {
                                                                                                th = th11;
                                                                                                d43.m4408(lx0Var5);
                                                                                                try {
                                                                                                    executorService2.shutdownNow();
                                                                                                } catch (Throwable unused5) {
                                                                                                }
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            ?? m7013 = lx0Var5.m7013(str7);
                                                                                            try {
                                                                                                ?? zipOutputStream2 = new ZipOutputStream(lx0Var.m7009());
                                                                                                try {
                                                                                                    byte[] bArr2 = new byte[8192];
                                                                                                    ZipEntry zipEntry2 = new ZipEntry(str6 + d43.m4587(file.getName(), ".txt"));
                                                                                                    zipOutputStream2.putNextEntry(zipEntry2);
                                                                                                    while (true) {
                                                                                                        int read2 = m7013.read(bArr2);
                                                                                                        if (read2 == -1) {
                                                                                                            break;
                                                                                                        }
                                                                                                        zipOutputStream2.write(bArr2, 0, read2);
                                                                                                    }
                                                                                                    zipEntry2.setComment(String.valueOf(j9));
                                                                                                    zipOutputStream2.flush();
                                                                                                    zipOutputStream2.closeEntry();
                                                                                                    adblockerListSource.setTotalFilterCount(0).setLocalSize(lx0Var.m7021(false)).setSourceSize(j9).setLocalLastUpdated(System.currentTimeMillis()).setLastStatusText(context.getString(R.string.file_updated_successfully));
                                                                                                    d43.m4387(m7013);
                                                                                                    d43.m4387(zipOutputStream2);
                                                                                                    d43.m4408(lx0Var5);
                                                                                                    try {
                                                                                                        executorService2.shutdownNow();
                                                                                                    } catch (Throwable unused6) {
                                                                                                    }
                                                                                                    d43.m4387(w52Var2);
                                                                                                    z3 = true;
                                                                                                } catch (Throwable th12) {
                                                                                                    th = th12;
                                                                                                    w52Var4 = zipOutputStream2;
                                                                                                    w52 w52Var8 = w52Var4;
                                                                                                    w52Var4 = m7013;
                                                                                                    w52Var3 = w52Var8;
                                                                                                    d43.m4387(w52Var4);
                                                                                                    d43.m4387(w52Var3);
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (Throwable th13) {
                                                                                                th = th13;
                                                                                            }
                                                                                        } catch (Throwable th14) {
                                                                                            th = th14;
                                                                                            w52Var3 = null;
                                                                                        }
                                                                                    } catch (Throwable th15) {
                                                                                        th = th15;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th16) {
                                                                                th = th16;
                                                                            }
                                                                        } catch (Throwable th17) {
                                                                            th = th17;
                                                                            r38 = w52Var;
                                                                            w52Var5 = r38;
                                                                            d43.m4387(w52Var5);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th18) {
                                                                        th = th18;
                                                                    }
                                                                } catch (Throwable th19) {
                                                                    th = th19;
                                                                }
                                                            }
                                                        }
                                                        w52Var2 = w52Var;
                                                        long j10 = j;
                                                        lx0 lx0Var6 = lx0Var;
                                                        if (mo8313 == 200 && mo8313 != 206) {
                                                            throw new Exception(d43.m4429(w52Var2.message(), context.getString(R.string.unsupported_response_code) + ": " + mo8313));
                                                        }
                                                        if (!str.contains("text/html")) {
                                                            throw new Exception(context.getString(R.string.web_page_received));
                                                        }
                                                        if (z || j10 <= 0 || j10 != adblockerListSource.getSourceSize() || !lx0Var6.m7014()) {
                                                            InputStream mo8306 = w52Var2.mo8306();
                                                            lx0 lx0Var7 = new lx0(file.getParentFile().getAbsolutePath(), UUID.randomUUID().toString());
                                                            try {
                                                                ?? zipOutputStream3 = new ZipOutputStream(lx0Var7.m7009());
                                                                try {
                                                                    byte[] bArr3 = new byte[8192];
                                                                    ZipEntry zipEntry3 = new ZipEntry(((String) r38) + d43.m4587(file.getName(), ".txt"));
                                                                    zipOutputStream3.putNextEntry(zipEntry3);
                                                                    long j11 = 0L;
                                                                    while (true) {
                                                                        int read3 = mo8306.read(bArr3);
                                                                        if (read3 == -1) {
                                                                            break;
                                                                        }
                                                                        if (atomicBoolean2.get()) {
                                                                            d43.m4387(zipOutputStream3);
                                                                            d43.m4408(lx0Var7);
                                                                            d43.m4387(w52Var2);
                                                                            return false;
                                                                        }
                                                                        j11 += read3;
                                                                        zipOutputStream3.write(bArr3, 0, read3);
                                                                    }
                                                                    d43.m4387(w52Var2);
                                                                    z3 = true;
                                                                } catch (Throwable th20) {
                                                                    th = th20;
                                                                    w52Var4 = zipOutputStream3;
                                                                    d43.m4387(w52Var4);
                                                                    d43.m4408(lx0Var7);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th21) {
                                                                th = th21;
                                                            }
                                                        } else {
                                                            atomicBoolean.set(true);
                                                            adblockerListSource.setLocalLastUpdated(System.currentTimeMillis()).setLastStatusText(context.getString(R.string.file_not_changed));
                                                            d43.m4387(w52Var2);
                                                        }
                                                    }
                                                } catch (Throwable th22) {
                                                    th = th22;
                                                    w52Var4 = execute;
                                                    w52Var5 = w52Var4;
                                                    d43.m4387(w52Var5);
                                                    throw th;
                                                }
                                            }
                                            if (mo8313 == 206) {
                                                j2 = i5;
                                                if (j > j2) {
                                                }
                                            }
                                            w52Var2 = w52Var;
                                            long j102 = j;
                                            lx0 lx0Var62 = lx0Var;
                                            if (mo8313 == 200) {
                                            }
                                            if (!str.contains("text/html")) {
                                            }
                                        } catch (Throwable th23) {
                                            th = th23;
                                        }
                                        w52Var = w52Var5;
                                        str = m4471;
                                        j = m4484;
                                    } else {
                                        d43.m4387(w52Var5);
                                    }
                                    return false;
                                }
                                if (atomicBoolean2.get()) {
                                }
                                return false;
                            } catch (Throwable th24) {
                                th = th24;
                                adblockerListSource3 = adblockerListSource;
                            }
                            long m44843 = d43.m4484(w52Var5, mo8313 != 206);
                            String m44713 = d43.m4471(d43.m4429(w52Var5.mo8325(), w52Var5.mo8315()), w52Var5, m44843, 0);
                        } catch (Throwable th25) {
                            th = th25;
                        }
                        int mo83132 = w52Var5.mo8313();
                    } catch (Throwable th26) {
                        th = th26;
                    }
                    file = file3;
                    z42 z42Var3 = new z42();
                    z42Var3.m10302(d43.m4694(adblockerListSource3.getSourceUrl()));
                    z42Var3.m10306("Accept-Encoding", "gzip, deflate");
                    z42Var3.m10306("User-agent", m4525);
                    z42Var3.m10306("CONNECT_TIMEOUT", "45000");
                    z42Var3.m10306("READ_TIMEOUT", "45000");
                    if (i5 <= 1) {
                    }
                    w52 w52Var52 = an1Var2.m3523(d43.m4589(d43.m4567(context).m7973()).mo8060(z42Var3.m10313())).execute();
                } catch (Throwable th27) {
                    th = th27;
                }
            }
            return z3;
        }
        z2 = false;
        z3 = z2;
        return z3;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static Bitmap m8937(File file, String str, String str2, boolean z) {
        w52 w52Var;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        File m8977 = m8977(file, str);
        FileOutputStream fileOutputStream2 = null;
        try {
            URL url = new URL("https://www.google.com/s2/favicons?domain_url=" + Uri.encode(str2) + "&sz=32");
            z42 z42Var = new z42();
            z42Var.f17139 = url;
            z42Var.m10306("CONNECT_TIMEOUT", "10000");
            z42Var.m10306("READ_TIMEOUT", "10000");
            w52Var = d43.m4589(z).mo8060(z42Var.m10313()).execute();
        } catch (Throwable unused) {
            w52Var = null;
        }
        try {
            if (w52Var.mo8313() == 404) {
                try {
                    Utils.close(new FileOutputStream(m8977, false));
                } finally {
                    Utils.close((Closeable) null);
                }
            } else if (w52Var.mo8329()) {
                inputStream = w52Var.body().mo8306();
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
                    if (decodeStream != null) {
                        fileOutputStream = new FileOutputStream(m8977);
                        try {
                            decodeStream.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                            fileOutputStream.flush();
                            fileOutputStream2 = fileOutputStream;
                        } catch (Throwable unused2) {
                            Utils.close(inputStream);
                            Utils.close(fileOutputStream);
                            Utils.close(w52Var);
                            return null;
                        }
                    }
                    Utils.close(inputStream);
                    Utils.close(fileOutputStream2);
                    Utils.close(w52Var);
                    return decodeStream;
                } catch (Throwable unused3) {
                    fileOutputStream = null;
                }
            }
            Utils.close((Closeable) null);
        } catch (Throwable unused4) {
            inputStream = null;
            fileOutputStream = null;
            Utils.close(inputStream);
            Utils.close(fileOutputStream);
            Utils.close(w52Var);
            return null;
        }
        Utils.close(w52Var);
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [i.ne2, java.lang.Object] */
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static boolean m8938(Activity activity) {
        String str;
        Intent intent = new Intent(activity, (Class<?>) BrowserLauncher.class);
        intent.setAction("android.intent.action.VIEW");
        String str2 = d43.m4567(activity).f11156 ? "idm_plus_browser_shortcut_i" : "idm_plus_browser_shortcut";
        ?? obj = new Object();
        obj.f10227 = activity;
        obj.f10226 = str2;
        obj.f10224 = activity.getString(R.string.app_name_browser);
        obj.f10222 = activity.getString(R.string.app_name_browser);
        obj.f10223 = IconCompat.m2243(activity, t8.f13848[t8.m9241(activity)]);
        obj.f10228 = new Intent[]{intent};
        if (TextUtils.isEmpty(obj.f10224)) {
            str = "Shortcut must have a non-empty label";
        } else {
            Intent[] intentArr = obj.f10228;
            if (intentArr != null && intentArr.length != 0) {
                return pe2.m8185(activity, obj);
            }
            str = "Shortcut must have an intent";
        }
        jk.m6316(str);
        return false;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static Bitmap m8939(File file) {
        if (!file.exists() || file.length() <= 0) {
            return null;
        }
        return BitmapFactory.decodeFile(file.getPath());
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static void m8940(WebView webView, String str, n9 n9Var) {
        if (webView != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                p7.m8078().m8117(new o7(n9Var, webView, str, 28));
            } catch (Exception e) {
                if (n9Var != null) {
                    n9Var.mo1159(e);
                }
            }
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m8941(View view, int i2, boolean z) {
        if (view.getId() != i2) {
            view.setEnabled(z);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    m8941(viewGroup.getChildAt(i3), i2, z);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m8942(WebView webView, String str, String str2, Set set) {
        String m8971;
        Set set2;
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!f13226) {
            p7.m8078().m8117(new ja0(13, webView, new r50(webView.getUrl(), webView, str, set != null ? new LinkedHashSet(set) : null, str2, 7)));
            return;
        }
        m8947(webView);
        if (set == null || set.isEmpty()) {
            m8971 = m8971(str);
            if (m8971 == null) {
                set2 = Collections.EMPTY_SET;
            }
            m8940(webView, (str2 != null ? "" : str2.concat("\n")) + "if(location.hostname.toLowerCase().replace(/^(?:www\\.)+/,'')===" + JSONObject.quote(HideElementInfo.normalizeDomain(str)) + "){" + m8971 + "}", null);
        }
        du2 du2Var = (du2) f13229.get(HideElementInfo.normalizeDomain(str));
        set2 = du2Var == null ? new LinkedHashSet() : m8978((Map) du2Var.f4618, (Set) du2Var.f4617);
        set2.addAll(set);
        m8971 = m8954(set2);
        m8940(webView, (str2 != null ? "" : str2.concat("\n")) + "if(location.hostname.toLowerCase().replace(/^(?:www\\.)+/,'')===" + JSONObject.quote(HideElementInfo.normalizeDomain(str)) + "){" + m8971 + "}", null);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static Bitmap m8943(Context context, String str, boolean z, Bitmap bitmap) {
        Bitmap bitmap2;
        File cacheDir;
        Uri parse;
        if (str == null) {
            return bitmap;
        }
        try {
            cacheDir = context.getCacheDir();
            parse = Uri.parse(str);
        } catch (Throwable unused) {
            bitmap2 = null;
        }
        if (parse.getHost() == null || parse.getScheme() == null || "file://".startsWith(parse.getScheme())) {
            return bitmap;
        }
        File m8977 = m8977(cacheDir, str);
        File m89772 = m8977(cacheDir, parse.getHost());
        bitmap2 = m8939(m8977);
        if (bitmap2 == null) {
            try {
                bitmap2 = m8939(m89772);
            } catch (Throwable unused2) {
            }
        }
        boolean z2 = m89772.exists() && m89772.length() == 0;
        if (bitmap2 == null && (!m8977.exists() || m8977.length() != 0)) {
            bitmap2 = m8937(cacheDir, str, parse.toString(), z);
        }
        if (bitmap2 == null && parse.getPath() != null && !TextUtils.isEmpty(d43.m4251(parse.getPath(), "/")) && !z2) {
            bitmap2 = m8937(cacheDir, parse.getHost(), parse.getHost(), z);
        }
        return bitmap2 != null ? bitmap2 : bitmap;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m8944(StringBuilder sb, int i2, String str) {
        int length = str.length();
        char[] cArr = f13235;
        int length2 = cArr.length;
        int[] iArr = new int[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            iArr[i3] = str.indexOf(cArr[i3], i2);
        }
        while (true) {
            int i4 = -1;
            for (int i5 = 0; i5 < length2; i5++) {
                int i6 = iArr[i5];
                if (i6 >= 0 && (i4 < 0 || i6 < iArr[i4])) {
                    i4 = i5;
                }
            }
            if (i4 < 0) {
                sb.append((CharSequence) str, i2, length);
                return;
            }
            int i7 = iArr[i4];
            sb.append((CharSequence) str, i2, i7);
            sb.append(f13232[i4]);
            i2 = i7 + 1;
            iArr[i4] = str.indexOf(cArr[i4], i2);
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static Intent m8945(String str) {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(d43.m4429(str, "*/*"));
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent m8946(lx0 lx0Var) {
        Uri uri;
        String m6995;
        Iterator it;
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        intent.putExtra("android.content.extra.SHOW_ADVANCED", true);
        if (lx0Var != null) {
            File parentFile = lx0Var.f9191.getParentFile();
            if (!lx0Var.m7014() && parentFile != null) {
                lx0Var = new lx0(parentFile);
            }
            try {
                m6995 = lx0.m6995(lx0Var.f9191);
                it = lx0.m6949((StorageManager) d43.f4112.getSystemService("storage")).iterator();
            } catch (Throwable unused) {
            }
            while (it.hasNext()) {
                kx0 kx0Var = (kx0) it.next();
                boolean z = kx0Var.f8696;
                String str = kx0Var.f8694;
                String str2 = z ? "primary" : kx0Var.f8695;
                if (str2 != null && !TextUtils.isEmpty(str)) {
                    if (!m6995.equals(str)) {
                        if (m6995.startsWith(str + "/")) {
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(":");
                    sb.append(m6995.equals(str) ? "" : m6995.substring(str.length() + 1));
                    uri = DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", sb.toString());
                    if (uri != null) {
                        intent.putExtra("android.provider.extra.INITIAL_URI", uri);
                    }
                }
            }
            uri = null;
            if (uri != null) {
            }
        }
        return intent;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m8947(Object obj) {
        if (obj != null) {
            p7.m8078().m8117(new ym0(obj, 5));
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static boolean m8948(String str, String str2) {
        Set set = (Set) f13219.get(str);
        if (set != null && !TextUtils.isEmpty(str2)) {
            if (set.contains(str2 == null ? "" : str2.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m8949(MaterialEditText materialEditText, RadioButton radioButton, RadioButton radioButton2, MaterialEditText materialEditText2, MaterialEditText materialEditText3, MaterialEditText materialEditText4, MaterialEditText materialEditText5, MaterialEditText materialEditText6, TextView textView) {
        String trim;
        boolean contains;
        String sb;
        try {
            trim = materialEditText.getText().toString().trim();
            contains = trim.contains("*");
            if (!contains) {
                textView.setText(R.string.err_wildcard_missing);
            } else if (radioButton.isChecked()) {
                textView.setText(R.string.err_numbers_missing);
            } else if (radioButton2.isChecked()) {
                textView.setText(R.string.err_letters_missing);
            } else {
                textView.setText(R.string.err_no_wildcard);
            }
        } catch (Throwable unused) {
            return;
        }
        if (contains) {
            if (radioButton.isChecked()) {
                if (materialEditText2.getText().length() > 0 && materialEditText3.getText().length() > 0 && materialEditText4.getText().length() > 0) {
                    BigInteger bigInteger = new BigInteger(materialEditText2.getText().toString());
                    BigInteger bigInteger2 = new BigInteger(materialEditText3.getText().toString());
                    BigInteger bigInteger3 = new BigInteger(materialEditText4.getText().toString());
                    BigInteger bigInteger4 = BigInteger.ZERO;
                    if (bigInteger.compareTo(bigInteger4) >= 0 && bigInteger2.compareTo(bigInteger4) >= 0 && bigInteger3.compareTo(bigInteger4) > 0) {
                        StringBuilder sb2 = new StringBuilder();
                        if (bigInteger.compareTo(bigInteger2) <= 0) {
                            bigInteger2 = bigInteger;
                            bigInteger = bigInteger2;
                        }
                        if (bigInteger.subtract(bigInteger2).compareTo(BigInteger.valueOf(3L)) > 0) {
                            sb2.append(trim.replace("*", String.format("%0" + bigInteger3 + "d", bigInteger2)));
                            sb2.append("\n...\n");
                            sb2.append(trim.replace("*", String.format("%0" + bigInteger3 + "d", bigInteger.subtract(BigInteger.ONE))));
                            sb2.append("\n");
                            sb2.append(trim.replace("*", String.format("%0" + bigInteger3 + "d", bigInteger)));
                        } else if (bigInteger.subtract(bigInteger2).compareTo(bigInteger4) >= 0) {
                            while (bigInteger2.compareTo(bigInteger) <= 0) {
                                sb2.append(trim.replace("*", String.format("%0" + bigInteger3 + "d", bigInteger2)));
                                if (bigInteger2.compareTo(bigInteger) != 0) {
                                    sb2.append("\n");
                                }
                                bigInteger2 = bigInteger2.add(BigInteger.ONE);
                            }
                        }
                        if (sb2.length() > 0) {
                            sb = sb2.toString();
                            textView.setText(sb.trim());
                        }
                    }
                }
            } else if (radioButton2.isChecked() && materialEditText5.getText().toString().trim().length() > 0 && materialEditText6.getText().toString().trim().length() > 0) {
                int charAt = materialEditText5.getText().toString().trim().charAt(0);
                int charAt2 = materialEditText6.getText().toString().trim().charAt(0);
                StringBuilder sb3 = new StringBuilder();
                int i2 = charAt2;
                if (charAt <= charAt2) {
                    i2 = charAt;
                    charAt = charAt2;
                }
                int i3 = charAt - i2;
                if (i3 > 2) {
                    sb3.append(trim.replace("*", String.valueOf((char) i2)));
                    sb3.append("\n...\n");
                    sb3.append(trim.replace("*", String.valueOf((char) (charAt - 1))));
                    sb3.append("\n");
                    sb3.append(trim.replace("*", String.valueOf((char) charAt)));
                } else if (i3 >= 0) {
                    for (int i4 = i2; i4 <= charAt; i4++) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append((char) i4);
                        sb3.append(trim.replace("*", sb4.toString()));
                        if (i4 != charAt) {
                            sb3.append("\n");
                        }
                    }
                }
                if (sb3.length() > 0) {
                    sb = sb3.toString();
                    textView.setText(sb.trim());
                }
            }
            return;
        }
        textView.scrollTo(0, 0);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static /* synthetic */ WindowInsets m8950(Integer num, Integer num2, View view, WindowInsets windowInsets) {
        int i2 = -1;
        if (num != null) {
            int i3 = windowInsets.getInsets(WindowInsets.Type.statusBars()).top;
            View findViewWithTag = view.findViewWithTag("statusBarOverlay");
            if (findViewWithTag == null) {
                findViewWithTag = new View(view.getContext());
                findViewWithTag.setTag("statusBarOverlay");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, i3);
                layoutParams.gravity = 48;
                ((ViewGroup) view).addView(findViewWithTag, layoutParams);
            }
            findViewWithTag.setBackgroundColor(num.intValue());
            findViewWithTag.getLayoutParams().height = i3;
            findViewWithTag.requestLayout();
        }
        View findViewWithTag2 = view.findViewWithTag("navBarOverlay");
        if (num2 != null || findViewWithTag2 != null) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.navigationBars());
            int i4 = 80;
            if (findViewWithTag2 == null) {
                findViewWithTag2 = new View(view.getContext());
                findViewWithTag2.setTag("navBarOverlay");
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, insets.bottom);
                layoutParams2.gravity = 80;
                ((ViewGroup) view).addView(findViewWithTag2, layoutParams2);
            }
            if (num2 != null) {
                findViewWithTag2.setBackgroundColor(num2.intValue());
            }
            int i5 = insets.bottom;
            boolean z = false;
            boolean z2 = i5 == 0 && insets.right > 0;
            if (i5 == 0 && insets.left > 0) {
                z = true;
            }
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) findViewWithTag2.getLayoutParams();
            layoutParams3.width = z2 ? insets.right : z ? insets.left : -1;
            if (!z2 && !z) {
                i2 = insets.bottom;
            }
            layoutParams3.height = i2;
            if (z2) {
                i4 = 5;
            } else if (z) {
                i4 = 3;
            }
            layoutParams3.gravity = i4;
            findViewWithTag2.requestLayout();
        }
        return view.onApplyWindowInsets(windowInsets);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m8951(Context context, String str, String str2) {
        if (!"hide".equals(str) && !Constants.ScionAnalytics.PARAM_SOURCE.equals(str) && !"topic".equals(str)) {
            jk.m6316("Unknown news filter type");
            return;
        }
        String lowerCase = str2 == null ? "" : str2.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
        if (lowerCase.isEmpty()) {
            return;
        }
        ((Set) f13219.computeIfAbsent(str, new w4(10))).add(lowerCase);
        p7.m8078().m8121(new u80(context.getApplicationContext(), str, lowerCase));
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static SslState m8952(String str, SslState sslState) {
        if (sslState != null) {
            try {
                if (sslState.getType() != SslState.Type.VALID) {
                    return sslState;
                }
            } catch (Throwable unused) {
                return sslState;
            }
        }
        SslState sslState2 = (SslState) f13202.get(d43.m4615(str));
        return sslState2 != null ? sslState2 : sslState;
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static BrowserElementLongPressMenuOptionInfo m8953(Map map, String str, CharSequence charSequence, int i2) {
        BrowserElementLongPressMenuOptionInfo browserElementLongPressMenuOptionInfo = (BrowserElementLongPressMenuOptionInfo) map.get(str);
        BrowserElementLongPressMenuOptionInfo browserElementLongPressMenuOptionInfo2 = new BrowserElementLongPressMenuOptionInfo();
        browserElementLongPressMenuOptionInfo2.setId(str);
        browserElementLongPressMenuOptionInfo2.setName(charSequence);
        browserElementLongPressMenuOptionInfo2.setSelected(browserElementLongPressMenuOptionInfo == null || browserElementLongPressMenuOptionInfo.isSelected());
        if (browserElementLongPressMenuOptionInfo != null) {
            i2 = browserElementLongPressMenuOptionInfo.getOrderId();
        }
        browserElementLongPressMenuOptionInfo2.setOrderId(i2);
        return browserElementLongPressMenuOptionInfo2;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static String m8954(Set set) {
        y92 y92Var = d43.f4186;
        Collection collection = set;
        if (set == null) {
            collection = Collections.EMPTY_LIST;
        }
        return "(function(){var k=" + JSONObject.quote("__idm_hide_elements") + ",rules=" + y92Var.m10100(collection) + ";var state=document[k],signature=JSON.stringify(rules),a,i;if(!rules.length){if(state){if(state.node){if(state.node.parentNode)state.node.parentNode.removeChild(state.node);}else{a=[];for(i=0;i<document.adoptedStyleSheets.length;i++)if(document.adoptedStyleSheets[i]!==state.sheet)a.push(document.adoptedStyleSheets[i]);document.adoptedStyleSheets=a;}delete document[k];}return;}if(!state){state={sheet:null,node:null,signature:null,rejected:[]};if(typeof CSSStyleSheet==='function'&&typeof CSSStyleSheet.prototype.replaceSync==='function'&&'adoptedStyleSheets' in document){state.sheet=new CSSStyleSheet();}else{var parent=document.head||document.documentElement;if(!parent)return;state.node=document.createElement('style');parent.appendChild(state.node);state.sheet=state.node.sheet;}if(!state.sheet)throw new Error('Hide elements stylesheet unavailable');document[k]=state;}if(state.node){if(!state.node.parentNode){(document.head||document.documentElement).appendChild(state.node);state.signature=null;}state.sheet=state.node.sheet;}else{a=[];var attached=false;for(i=0;i<document.adoptedStyleSheets.length;i++){a.push(document.adoptedStyleSheets[i]);if(a[i]===state.sheet)attached=true;}if(!attached){a.push(state.sheet);document.adoptedStyleSheets=a;}}if(state.signature===signature)return;state.rejected=[];while(state.sheet.cssRules.length)state.sheet.deleteRule(0);for(i=0;i<rules.length;i++){try{document.querySelector(rules[i]);state.sheet.insertRule(rules[i]+' { display: none !important; }',state.sheet.cssRules.length);}catch(e){if(e.name!=='SyntaxError')throw e;state.rejected.push(rules[i]);}}state.signature=signature;})();\n";
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static String m8955(Context context, String str) {
        try {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            ConcurrentHashMap concurrentHashMap = f13244;
            String str2 = (String) concurrentHashMap.get(lowerCase);
            return str2 == null ? (String) concurrentHashMap.computeIfAbsent(lowerCase, new uy0(0, context, str)) : str2;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static String m8956(Context context, String str) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        String sb2 = sb.toString();
                        d43.m4387(bufferedReader);
                        return sb2;
                    }
                    if (sb.length() > 0) {
                        sb.append("\n");
                    }
                    sb.append(readLine);
                }
            } catch (Throwable th) {
                th = th;
                d43.m4387(bufferedReader);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static Drawable m8957(Context context, PackageManager packageManager, ApplicationInfo applicationInfo) {
        try {
            if (context.getPackageName().equals(applicationInfo.packageName)) {
                return ContextCompat.getDrawable(context, t8.f13850[t8.m9241(context)]);
            }
            if (applicationInfo.icon != 0) {
                int m4435 = d43.m4435(32.0f);
                Resources resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                int i2 = applicationInfo.icon;
                BitmapFactory.Options options = new BitmapFactory.Options();
                int i3 = 1;
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeResource(resourcesForApplication, i2, options);
                int i4 = options.outHeight;
                int i5 = options.outWidth;
                if (i4 > m4435 || i5 > m4435) {
                    int i6 = i4 / 2;
                    int i7 = i5 / 2;
                    while (i6 / i3 > m4435 && i7 / i3 > m4435) {
                        i3 <<= 1;
                    }
                }
                options.inSampleSize = i3;
                options.inJustDecodeBounds = false;
                Bitmap decodeResource = BitmapFactory.decodeResource(resourcesForApplication, i2, options);
                if (decodeResource != null) {
                    return new BitmapDrawable(context.getResources(), decodeResource);
                }
            }
            return packageManager.getApplicationIcon(applicationInfo.packageName);
        } catch (Throwable unused) {
            return ContextCompat.getDrawable(context, R.drawable.ic_android_icon);
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static String m8958(PackageManager packageManager, ApplicationInfo applicationInfo) {
        try {
            return d43.m4429(packageManager.getApplicationLabel(applicationInfo).toString(), applicationInfo.packageName);
        } catch (Throwable unused) {
            return applicationInfo.packageName;
        }
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static ArrayList m8959() {
        try {
            m9037();
            ArrayList arrayList = new ArrayList();
            for (BannerInfo bannerInfo : f13237.values()) {
                if (bannerInfo.isNormalBannerAd() && bannerInfo.shouldShowBasedOnTime()) {
                    arrayList.add(bannerInfo);
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return new ArrayList(0);
        }
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static Class m8960(Context context, boolean z) {
        if (z) {
            if (!acr.browser.lightning.activity.MainActivity.class.equals(BrowserActivity.getCurrentBrowserClass())) {
                if (IncognitoActivity.class.equals(BrowserActivity.getCurrentBrowserClass())) {
                    return IncognitoActivity.class;
                }
            }
            return acr.browser.lightning.activity.MainActivity.class;
        }
        if (d43.m4567(context).f11156) {
            return IncognitoActivity.class;
        }
        return acr.browser.lightning.activity.MainActivity.class;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static void m8961() {
        f13227 = false;
        for (Map.Entry entry : new LinkedHashMap(O).entrySet()) {
            if (O.remove(entry.getKey(), entry.getValue())) {
                try {
                    ((n9) entry.getValue()).mo1159(Boolean.valueOf(f13226));
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static void m8962(MainActivity mainActivity) {
        int taskId = mainActivity.getTaskId();
        if (taskId != -1) {
            Iterator it = new ArrayList(f13200.keySet()).iterator();
            while (it.hasNext()) {
                Activity activity = (Activity) it.next();
                if (activity != null && activity != mainActivity && !activity.isFinishing() && !activity.isDestroyed() && activity.getTaskId() == taskId) {
                    activity.finish();
                }
            }
        }
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static List m8963(String str) {
        oz0 oz0Var = f13245;
        if (!oz0Var.f11417 || oz0Var.f11414) {
            return null;
        }
        return m8969(oz0Var, str);
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static SpannableStringBuilder m8964(Activity activity, String str, String str2, double d) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder.append((CharSequence) d43.m4451(activity, R.string.language_x, str));
        }
        if (!TextUtils.isEmpty(str2)) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            spannableStringBuilder.append((CharSequence) d43.m4451(activity, R.string.resolution_x, str2));
        }
        if (d > 0.0d) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            spannableStringBuilder.append((CharSequence) d43.m4451(activity, R.string.duration_x, d43.m4252(d, false, true)));
        }
        return spannableStringBuilder;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static ArrayList m8965(SslError sslError) {
        ArrayList arrayList = new ArrayList(6);
        if (sslError.hasError(4)) {
            arrayList.add(Integer.valueOf(R.string.message_certificate_date_invalid));
        }
        if (sslError.hasError(1)) {
            arrayList.add(Integer.valueOf(R.string.message_certificate_expired));
        }
        if (sslError.hasError(2)) {
            arrayList.add(Integer.valueOf(R.string.message_certificate_domain_mismatch));
        }
        if (sslError.hasError(0)) {
            arrayList.add(Integer.valueOf(R.string.message_certificate_not_yet_valid));
        }
        if (sslError.hasError(3)) {
            arrayList.add(Integer.valueOf(R.string.message_certificate_untrusted));
        }
        if (sslError.hasError(5)) {
            arrayList.add(Integer.valueOf(R.string.message_certificate_invalid));
        }
        return arrayList;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static void m8966() {
        AtomicBoolean atomicBoolean = f13203;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                p7.m8078().m8122(new e5(8));
            } catch (Throwable unused) {
                atomicBoolean.set(false);
            }
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static String m8967(boolean z) {
        String format = ((SimpleDateFormat) d43.f4175.clone()).format(new Date());
        StringBuilder sb = new StringBuilder("1DM_Data_");
        String lowerCase = d43.m4429(Build.MODEL, Build.PRODUCT, Build.MANUFACTURER, Build.BRAND, "device").trim().toLowerCase(Locale.ROOT);
        StringBuilder sb2 = new StringBuilder(lowerCase.length());
        for (int i2 = 0; i2 < lowerCase.length(); i2++) {
            char charAt = lowerCase.charAt(i2);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= '0' && charAt <= '9')) {
                sb2.append(charAt);
            } else if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) != '-') {
                sb2.append('-');
            }
        }
        String replaceAll = sb2.toString().replaceAll("^-+|-+$", "").replaceAll("-{2,}", "-");
        String str = TextUtils.isEmpty(replaceAll) ? "device" : replaceAll;
        if (str.length() > 48) {
            str = str.substring(0, 48).replaceAll("-+$", "");
        }
        sb.append(str);
        sb.append("_");
        sb.append(format);
        sb.append("_");
        sb.append(UUID.randomUUID());
        sb.append(z ? "_encrypted" : "");
        sb.append(".1dmbak");
        return sb.toString().replaceAll("_{2,}", "_").replaceAll("-{2,}", "-");
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static List m8968(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return m8963(str);
        }
        m9041(d43.f4112, false);
        oz0 oz0Var = f13245;
        if (!oz0Var.f11417 || oz0Var.f11414) {
            return null;
        }
        return m8969(oz0Var, str);
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static List m8969(oz0 oz0Var, String str) {
        List list;
        String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(str);
        if (normalizeStoredTarget == null || (list = (List) oz0Var.f11415.get(normalizeStoredTarget)) == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static List m8970(Context context) {
        List unmodifiableList;
        Context applicationContext = context.getApplicationContext();
        synchronized (f13247) {
            try {
                unmodifiableList = Collections.unmodifiableList(new ArrayList(PasswordDatabase.getInstance(applicationContext).getGeneratedPasswordRecoveries()));
            } catch (PasswordManagerStorageException e) {
                m9033(e);
                throw e;
            }
        }
        return unmodifiableList;
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static String m8971(String str) {
        du2 du2Var;
        if (TextUtils.isEmpty(str) || (du2Var = (du2) f13229.get(HideElementInfo.normalizeDomain(str))) == null) {
            return null;
        }
        return (String) du2Var.f4619;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.sqlite.SQLiteOpenHelper, i.zj0] */
    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static zj0 m8972(Context context) {
        try {
            if (f13223 == null) {
                synchronized (f13224) {
                    if (f13223 == null) {
                        Context context2 = d43.f4112;
                        if (context == null) {
                            context = context2;
                        }
                        f13223 = new SQLiteOpenHelper(context.getApplicationContext(), "filterManager", (SQLiteDatabase.CursorFactory) null, 7);
                        f13223.getWritableDatabase();
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f13223;
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static int m8973(WebSettings webSettings) {
        try {
            if (m9014("ALGORITHMIC_DARKENING")) {
                if (ga3.f6051.mo5105()) {
                    return z93.m10344(webSettings).mo3398() ? 2 : 0;
                }
                throw ga3.m5497();
            }
        } catch (Throwable unused) {
        }
        l7 l7Var = ga3.f6056;
        if (l7Var.mo5106()) {
            return n7.m7477(webSettings);
        }
        if (l7Var.mo5105()) {
            return z93.m10344(webSettings).mo3397();
        }
        throw ga3.m5497();
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static Intent m8974(Context context) {
        return new Intent(context, (Class<?>) Downloader.class).putExtra("extra_same_app", true);
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static Map m8975(Activity activity) {
        if (f13218 == null) {
            f13218 = new HashMap();
            String string = PreferenceManager.getDefaultSharedPreferences(activity).getString("belpo", null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    p7 m8078 = p7.m8078();
                    for (BrowserElementLongPressMenuOptionInfo browserElementLongPressMenuOptionInfo : (List) ((y92) m8078.f11545).O(string, new mz0().getType())) {
                        f13218.put(browserElementLongPressMenuOptionInfo.getId(), browserElementLongPressMenuOptionInfo);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return f13218;
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static CharSequence m8976(Context context) {
        return TextUtils.concat(context.getString(R.string.title_download_location), "\n", d43.m4327(d43.m4567(context).m7897()));
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static File m8977(File file, String str) {
        return new File(file, "b_" + str.hashCode() + ".png");
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static LinkedHashSet m8978(Map map, Set set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (!set.contains(entry.getKey())) {
                linkedHashSet.add((String) entry.getValue());
            }
        }
        return linkedHashSet;
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static BookmarksMap m8979(Context context) {
        FileInputStream fileInputStream;
        BookmarksMap bookmarksMap = new BookmarksMap();
        File file = new File(context.getFilesDir(), BookmarksWriter.FILE_BOOKMARKS);
        BufferedReader bufferedReader = null;
        try {
            fileInputStream = (file.exists() && file.isFile()) ? new FileInputStream(file) : null;
            if (fileInputStream != null) {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream));
                    long j = 0;
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (readLine == null) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(readLine);
                            BookMarkItem bookMarkItem = new BookMarkItem();
                            bookMarkItem.setUuid(d43.m4429(jSONObject.optString(BookmarksWriter.KEY_UUID), UUID.randomUUID().toString()));
                            bookMarkItem.setTitle(jSONObject.getString(BookmarksWriter.TITLE));
                            String string = jSONObject.getString("url");
                            bookMarkItem.setUrl(string);
                            bookMarkItem.setFolder(jSONObject.getString(BookmarksWriter.FOLDER));
                            bookMarkItem.setOrder(jSONObject.getInt(BookmarksWriter.ORDER));
                            bookMarkItem.setFolderOrder(jSONObject.optInt(BookmarksWriter.FOLDER_ORDER));
                            bookMarkItem.setModifiedDate(jSONObject.optLong(BookmarksWriter.MOD_DATE));
                            bookMarkItem.setImageId(R.drawable.ic_bookmark);
                            if (bookMarkItem.getModifiedDate() <= 0) {
                                bookMarkItem.setModifiedDate(j <= 0 ? System.currentTimeMillis() : j + 1);
                            }
                            j = bookMarkItem.getModifiedDate();
                            bookmarksMap.put(string, bookMarkItem);
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            Utils.close(bufferedReader);
                            Utils.close(fileInputStream);
                            throw th;
                        }
                    }
                    bufferedReader = bufferedReader2;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            Utils.close(bufferedReader);
            Utils.close(fileInputStream);
            return bookmarksMap;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static CharSequence m8980(Context context, Calendar calendar, Calendar calendar2) {
        CharSequence format;
        if (calendar != null) {
            if (calendar2 != null) {
                try {
                    if (calendar2.get(1) == calendar.get(1)) {
                        if (calendar2.get(6) == calendar.get(6)) {
                            format = TextUtils.concat(context.getString(R.string.today), " - ", d43.f4060.format(calendar.getTime()));
                        } else if (calendar2.get(6) == calendar.get(6) + 1) {
                            format = TextUtils.concat(context.getString(R.string.yesterday), " - ", d43.f4060.format(calendar.getTime()));
                        }
                        return format;
                    }
                } catch (Exception unused) {
                }
            }
            format = d43.f4060.format(calendar.getTime());
            return format;
        }
        return "N/A";
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static StringPair m8981(AdBlock adBlock, String str, int i2, String str2) {
        gy[] cosmeticsFilters;
        String sb;
        String str3;
        String sb2;
        String str4 = null;
        if (adBlock == null || (cosmeticsFilters = adBlock.getCosmeticsFilters(i2, str)) == null) {
            return null;
        }
        HashSet hashSet = new HashSet(cosmeticsFilters.length);
        HashSet hashSet2 = new HashSet();
        for (gy gyVar : cosmeticsFilters) {
            if (gyVar != null) {
                if (!TextUtils.isEmpty(gyVar.f6383)) {
                    hashSet.add(gyVar.f6383);
                }
                String[] strArr = gyVar.f6384;
                if (strArr != null) {
                    for (String str5 : strArr) {
                        if (!TextUtils.isEmpty(str5)) {
                            hashSet2.add(str5);
                        }
                    }
                }
            }
        }
        String[] sharedCosmeticStylesheets = adBlock.getSharedCosmeticStylesheets();
        if (hashSet.isEmpty()) {
            sb = null;
        } else {
            String m9730 = vs1.m9730("(function(){try{if(document){if(typeof document.", str2, "!== 'undefined' && document.", str2, "!== null)return;var t=");
            String m97302 = vs1.m9730(";try{var s=new CSSStyleSheet();s.replaceSync(t);var a=[];for(var i=0;i<document.adoptedStyleSheets.length;i++)a.push(document.adoptedStyleSheets[i]);a.push(s);document.adoptedStyleSheets=a;document.", str2, "=1;}catch(e){var head=document.head||document.getElementsByTagName('head')[0];if(head){var style=document.createElement('style');style.textContent=t;head.appendChild(style);document.", str2, "=1;}}}}catch(fjgytsugdrtes){}})();\n");
            Iterator it = hashSet.iterator();
            int i3 = 23;
            while (it.hasNext()) {
                String str6 = (String) it.next();
                if (str6 != null) {
                    i3 = str6.length() + 1 + i3;
                }
            }
            StringBuilder sb3 = new StringBuilder(m97302.length() + m9730.length() + i3 + (i3 >> 3) + 2);
            sb3.append(m9730);
            sb3.append('\"');
            m8944(sb3, 0, "/* XTART */ ");
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                String str7 = (String) it2.next();
                if (str7 != null) {
                    if (sharedCosmeticStylesheets != null) {
                        int length = sharedCosmeticStylesheets.length;
                        for (int i4 = 0; i4 < length; i4++) {
                            str3 = sharedCosmeticStylesheets[i4];
                            if (str3 != null && str3.length() >= 16384 && str7.startsWith(str3)) {
                                break;
                            }
                        }
                    }
                    str3 = null;
                    if (str3 != null) {
                        Object obj = f13241;
                        synchronized (obj) {
                            if (str3 == f13239) {
                                sb2 = f13234;
                            } else {
                                StringBuilder sb4 = new StringBuilder(str3.length() + (str3.length() >> 3));
                                m8944(sb4, 0, str3);
                                sb2 = sb4.toString();
                                synchronized (obj) {
                                    f13239 = str3;
                                    f13234 = sb2;
                                }
                            }
                        }
                        sb3.append(sb2);
                    }
                    m8944(sb3, str3 != null ? str3.length() : 0, str7);
                    m8944(sb3, 0, "\n");
                }
            }
            m8944(sb3, 0, " /* XEND */");
            sb3.append('\"');
            sb3.append(m97302);
            sb = sb3.toString();
        }
        if (hashSet2.size() > 0) {
            StringBuilder sb5 = new StringBuilder();
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                String str8 = (String) it3.next();
                sb5.append("try{");
                sb5.append(str8);
                sb5.append("}catch(");
                sb5.append(m8994(10));
                sb5.append("){}\n");
            }
            str4 = sb5.toString();
            sb5.setLength(0);
        }
        return new StringPair(sb, str4);
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static int m8982(AudioManager audioManager) {
        if (audioManager == null) {
            try {
                audioManager = (AudioManager) d43.f4112.getSystemService("audio");
            } catch (Throwable unused) {
                return -1;
            }
        }
        int generateAudioSessionId = audioManager.generateAudioSessionId();
        f13236.add(Integer.valueOf(generateAudioSessionId));
        return generateAudioSessionId;
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static ArrayList m8983() {
        if (!d43.m4372(d43.f4112)) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(2);
        int[] iArr = {40, 41};
        for (int i2 = 0; i2 < 2; i2++) {
            int i3 = iArr[i2];
            du2 defaultIconAndNameByAction = ShortcutMenuStrip.getDefaultIconAndNameByAction(i3);
            ToolbarMenuInfo toolbarMenuInfo = new ToolbarMenuInfo();
            toolbarMenuInfo.setActionId(i3).setIconResLight(((Integer) defaultIconAndNameByAction.f4618).intValue()).setIconResDark(((Integer) defaultIconAndNameByAction.f4617).intValue()).setLabelRes(((Integer) defaultIconAndNameByAction.f4619).intValue());
            toolbarMenuInfo.setOrderId(arrayList.size());
            arrayList.add(toolbarMenuInfo);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static StringPair m8984(String str, X509Certificate x509Certificate) {
        StringPair stringPair;
        byte[] digest;
        try {
            digest = MessageDigest.getInstance(str).digest(x509Certificate.getEncoded());
        } catch (Throwable unused) {
        }
        if (digest != null) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            int i2 = 0;
            while (i2 < digest.length) {
                byte b = digest[i2];
                char[] cArr = d43.f4079;
                int i3 = (b >> 4) & 15;
                sb.append(cArr[i3]);
                int i4 = b & 15;
                sb.append(cArr[i4]);
                sb2.append(cArr[i3]);
                sb2.append(cArr[i4]);
                i2++;
                if (i2 != digest.length) {
                    sb.append(':');
                }
            }
            stringPair = new StringPair(sb.toString(), sb2.toString());
            return stringPair != null ? new StringPair("-", "-") : stringPair;
        }
        stringPair = null;
        if (stringPair != null) {
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static String m8985(Context context, Calendar calendar) {
        try {
            Context context2 = d43.f4112;
            if (context == null) {
                context = context2;
            }
            return (DateFormat.is24HourFormat(context) ? d43.f4218 : d43.f4209).format(calendar.getTime());
        } catch (Exception unused) {
            return "N/A";
        }
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static CharSequence m8986(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Spanned fromHtml = Html.fromHtml(TextUtils.concat("<a href='", str, "'>", str, "</a>").toString());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fromHtml);
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, fromHtml.length(), URLSpan.class)) {
                    if (d43.m4273(uRLSpan.getURL(), fromHtml)) {
                        spannableStringBuilder.setSpan(new hz0(context, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
                        spannableStringBuilder.removeSpan(uRLSpan);
                    }
                }
                return spannableStringBuilder;
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static ResolveInfo m8987(Context context) {
        if (f13221 == null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.fromParts("http", "", null)), 0);
                ArrayList arrayList = new ArrayList(queryIntentActivities.size());
                Iterator<ResolveInfo> it = queryIntentActivities.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ResolveInfo next = it.next();
                    Intent intent = new Intent();
                    intent.setAction("android.support.customtabs.action.CustomTabsService");
                    intent.setPackage(next.activityInfo.packageName);
                    if (packageManager.resolveService(intent, 0) != null) {
                        if ("com.android.chrome".equals(next.activityInfo.packageName)) {
                            f13221 = next;
                            break;
                        }
                        arrayList.add(next);
                    }
                }
                queryIntentActivities.clear();
                if (f13221 == null && arrayList.size() > 0) {
                    f13221 = (ResolveInfo) arrayList.get(0);
                }
                arrayList.clear();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return f13221;
    }

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public static String m8988(Context context, Calendar calendar) {
        try {
            Context context2 = d43.f4112;
            if (context == null) {
                context = context2;
            }
            return (DateFormat.is24HourFormat(context) ? d43.f4191 : d43.f4189).format(calendar.getTime());
        } catch (Exception unused) {
            return "N/A";
        }
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public static ArrayList m8989(BrowserActivity browserActivity, String str) {
        String str2 = d43.m4567(browserActivity).f11375;
        ArrayList arrayList = new ArrayList(4);
        if (TextUtils.isEmpty(str2)) {
            String m4642 = d43.m4642(browserActivity, false);
            if (!d43.m4749(m4642)) {
                StringBuilder m5294 = f30.m5294(m4642, "/Android/data/");
                m5294.append(browserActivity.getPackageName());
                m5294.append("/files");
                File file = new File(m5294.toString());
                file.mkdirs();
                if (file.canWrite()) {
                    File file2 = new File(file, "archive");
                    file2.mkdirs();
                    if (file2.canWrite()) {
                        arrayList.add(new StringPair(file2.getAbsolutePath(), str, false));
                    }
                }
            }
            String m46422 = d43.m4642(browserActivity, true);
            if (!d43.m4749(m46422)) {
                StringBuilder m52942 = f30.m5294(m46422, "/Android/data/");
                m52942.append(browserActivity.getPackageName());
                m52942.append("/files");
                File file3 = new File(m52942.toString());
                file3.mkdirs();
                if (file3.canWrite()) {
                    File file4 = new File(file3, "archive");
                    file4.mkdirs();
                    if (file4.canWrite()) {
                        arrayList.add(new StringPair(file4.getAbsolutePath(), str, false));
                    }
                }
            }
        } else {
            if (!new lx0(str2).m7005()) {
                throw new Exception(browserActivity.getString(R.string.write_access_denied_use_other_location));
            }
            arrayList.add(new StringPair(str2, str, false));
        }
        File filesDir = browserActivity.getFilesDir();
        filesDir.mkdirs();
        if (filesDir.canWrite()) {
            File file5 = new File(filesDir, "archive");
            file5.mkdirs();
            arrayList.add(new StringPair(file5.getAbsolutePath(), str, !TextUtils.isEmpty(str2)));
        }
        return arrayList;
    }

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public static void m8990(Context context, Intent intent, Exception exc) {
        try {
            if (m9065(context, intent, exc)) {
            } else {
                throw exc;
            }
        } catch (Exception e) {
            d43.m4243(context, e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004e, code lost:
    
        r4 = r4.getString(com.turbr00t.idm.R.string.unknown);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.String] */
    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m8991(Context context) {
        UserManager userManager;
        try {
            userManager = (UserManager) context.getSystemService("user");
        } catch (Throwable unused) {
            context = context.getString(R.string.unknown);
        }
        if (userManager != null) {
            long serialNumberForUser = userManager.getSerialNumberForUser(Process.myUserHandle());
            context = serialNumberForUser == 0 ? context.getString(R.string.owner) : TextUtils.concat(context.getString(R.string.other), " (", String.valueOf(serialNumberForUser), ")").toString();
            return context;
        }
        context = context.getString(R.string.unknown);
        return context;
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public static ArrayList m8992(Context context) {
        ArrayList arrayList = new ArrayList(4);
        try {
            if (!TextUtils.isEmpty(d43.m4567(context).f11375) && new lx0(d43.m4567(context).f11375).m7005()) {
                arrayList.add(d43.m4567(context).f11375);
            }
        } catch (Throwable unused) {
        }
        String m4642 = d43.m4642(context, false);
        if (!d43.m4749(m4642)) {
            StringBuilder m5294 = f30.m5294(m4642, "/Android/data/");
            m5294.append(context.getPackageName());
            m5294.append("/files");
            File file = new File(m5294.toString());
            file.mkdirs();
            if (file.canWrite()) {
                File file2 = new File(file, "archive");
                file2.mkdirs();
                if (file2.canWrite()) {
                    arrayList.add(file2.getAbsolutePath());
                }
            }
        }
        String m46422 = d43.m4642(context, true);
        if (!d43.m4749(m46422)) {
            StringBuilder m52942 = f30.m5294(m46422, "/Android/data/");
            m52942.append(context.getPackageName());
            m52942.append("/files");
            File file3 = new File(m52942.toString());
            file3.mkdirs();
            if (file3.canWrite()) {
                File file4 = new File(file3, "archive");
                file4.mkdirs();
                if (file4.canWrite()) {
                    arrayList.add(file4.getAbsolutePath());
                }
            }
        }
        File filesDir = context.getFilesDir();
        filesDir.mkdirs();
        if (filesDir.canWrite()) {
            File file5 = new File(filesDir, "archive");
            file5.mkdirs();
            if (file5.canWrite()) {
                arrayList.add(file5.getAbsolutePath());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public static ArrayList m8993(Serializable serializable) {
        ArrayList arrayList = new ArrayList();
        try {
            Object[] objArr = (Object[]) serializable;
            if (objArr != null) {
                for (Object obj : objArr) {
                    int m4499 = d43.m4499(-1, obj);
                    if (m4499 >= 0) {
                        arrayList.add(Integer.valueOf(m4499));
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public static String m8994(int i2) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        while (sb.length() < i2) {
            sb.append("abcdefghijklmnopqrstuvwxyz".charAt((int) (random.nextFloat() * 26.0f)));
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        if (i.t8.m9240(r5) == false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083 A[Catch: all -> 0x008e, TRY_LEAVE, TryCatch #1 {all -> 0x008e, blocks: (B:17:0x0058, B:19:0x0083), top: B:16:0x0058 }] */
    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TileInfo m8995(Context context, String str, int i2, int i3, String str2) {
        int i4;
        File file;
        int i5;
        TileInfo tileInfo = null;
        try {
            tileInfo = (TileInfo) ((y92) p7.m8078().f11545).m10087(TileInfo.class, d43.m4566(context).m7603(str, null));
        } catch (Throwable unused) {
        }
        if (tileInfo == null) {
            tileInfo = new TileInfo(i2, i3);
        } else {
            tileInfo.setActionId(i3);
        }
        tileInfo.setActionName(str2);
        switch (i3) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 13:
            case 14:
            case 15:
                tileInfo.setIconResDark(R.drawable.idm_browser_notification_white);
                i4 = R.drawable.idm_browser_notification;
                break;
            case 10:
            case 11:
            case 12:
            default:
                int[] iArr = t8.f13848;
                try {
                    i5 = d43.m4566(context).m7600(0, "app_icon");
                    break;
                } catch (Throwable unused2) {
                    break;
                }
        }
        tileInfo.setIconResLight(i4);
        try {
            file = new File(new File(context.getFilesDir(), "icons"), tileInfo.getIconKey() + ".png");
            if (file.exists()) {
                tileInfo.setIconBitmap(BitmapFactory.decodeFile(file.getAbsolutePath()));
            }
        } catch (Throwable unused3) {
        }
        return tileInfo;
        i5 = 0;
        tileInfo.setIconResDark(t8.m9244(i5, true));
        i4 = t8.m9244(i5, false);
        tileInfo.setIconResLight(i4);
        file = new File(new File(context.getFilesDir(), "icons"), tileInfo.getIconKey() + ".png");
        if (file.exists()) {
        }
        return tileInfo;
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public static String m8996(Context context, Calendar calendar) {
        try {
            Context context2 = d43.f4112;
            if (context == null) {
                context = context2;
            }
            return (DateFormat.is24HourFormat(context) ? d43.f4176 : d43.f4190).format(calendar.getTime());
        } catch (Exception unused) {
            return "N/A";
        }
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public static int m8997(Context context, int i2) {
        switch (d43.m4567(context).f10984) {
            case 1:
                return R.id.date_desc;
            case 2:
                return R.id.date_asc;
            case 3:
                return R.id.name_desc;
            case 4:
                return R.id.name_asc;
            case 5:
                return R.id.size_desc;
            case 6:
                return R.id.size_asc;
            case 7:
                return R.id.custom;
            default:
                return i2;
        }
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public static CharSequence m8998(Activity activity, boolean z) {
        try {
            String str = d43.m4567(activity).f11196;
            if (!TextUtils.isEmpty(str)) {
                Spanned fromHtml = Html.fromHtml(TextUtils.concat(z ? "<br/><br/><a href='" : "<a href='", str, "'>", activity.getString(R.string.help_telegram_idm_group), "</a>").toString());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fromHtml);
                for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, fromHtml.length(), URLSpan.class)) {
                    if (d43.m4273(uRLSpan.getURL(), str)) {
                        spannableStringBuilder.setSpan(new iz0(activity), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
                        spannableStringBuilder.removeSpan(uRLSpan);
                    }
                }
                return spannableStringBuilder;
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static ArrayList m8999(Context context, zf zfVar) {
        boolean m4716 = d43.m4716(context);
        ArrayList arrayList = new ArrayList();
        arrayList.add(uo1.m9516("idm_pref_show_file_types_filter", "nav_types_header", context.getString(R.string.types)));
        arrayList.add(uo1.m9514("nav_all_selection", context.getString(R.string.everything), m4716 ? R.drawable.ic_action_all_dark : R.drawable.ic_action_all_light));
        AtomicBoolean atomicBoolean = d43.f4106;
        if (atomicBoolean.get()) {
            arrayList.add(uo1.m9514("nav_torrent_selection", context.getString(R.string.torrents), m4716 ? R.drawable.ic_action_torrent_file_format_dark : R.drawable.ic_action_torrent_file_format_light));
        }
        arrayList.add(uo1.m9514("nav_compressed_selection", context.getString(R.string.compressed), m4716 ? R.drawable.ic_action_compressed_dark : R.drawable.ic_action_compressed_light));
        arrayList.add(uo1.m9514("nav_document_selection", context.getString(R.string.documents), m4716 ? R.drawable.ic_action_document_dark : R.drawable.ic_action_document_light));
        arrayList.add(uo1.m9514("nav_music_selection", context.getString(R.string.music), m4716 ? R.drawable.ic_action_music_dark : R.drawable.ic_action_music_light));
        arrayList.add(uo1.m9514("nav_video_selection", context.getString(R.string.videos), m4716 ? R.drawable.ic_action_video_dark : R.drawable.ic_action_video_light));
        arrayList.add(uo1.m9514("nav_subtitle_selection", context.getString(R.string.subtitles), m4716 ? R.drawable.ic_action_subtitle_dark : R.drawable.ic_action_subtitle_light));
        arrayList.add(uo1.m9514("nav_photo_selection", context.getString(R.string.photos), m4716 ? R.drawable.ic_action_photo_dark : R.drawable.ic_action_photo_light));
        arrayList.add(uo1.m9514("nav_program_selection", context.getString(R.string.programs), m4716 ? R.drawable.ic_action_program_dark : R.drawable.ic_action_program_light));
        arrayList.add(uo1.m9514("nav_other_selection", context.getString(R.string.others), m4716 ? R.drawable.ic_action_other_dark : R.drawable.ic_action_other_light));
        uo1 m9516 = uo1.m9516("idm_pref_show_time_filter", "nav_time_header", context.getString(R.string.time));
        m9516.f14788 = false;
        arrayList.add(m9516);
        String string = context.getString(R.string.today);
        int i2 = R.drawable.ic_action_calendar_light;
        arrayList.add(uo1.m9514("nav_today_selection", string, m4716 ? R.drawable.ic_action_calendar_dark : R.drawable.ic_action_calendar_light));
        arrayList.add(uo1.m9514("nav_week_selection", context.getString(R.string.this_week), m4716 ? R.drawable.ic_action_calendar_dark : R.drawable.ic_action_calendar_light));
        arrayList.add(uo1.m9514("nav_month_selection", context.getString(R.string.this_month), m4716 ? R.drawable.ic_action_calendar_dark : R.drawable.ic_action_calendar_light));
        arrayList.add(uo1.m9514("nav_year_selection", context.getString(R.string.this_year), m4716 ? R.drawable.ic_action_calendar_dark : R.drawable.ic_action_calendar_light));
        String string2 = context.getString(R.string.all_time);
        if (m4716) {
            i2 = R.drawable.ic_action_calendar_dark;
        }
        arrayList.add(uo1.m9514("nav_all_time_selection", string2, i2));
        arrayList.add(uo1.m9516("nav_download_selection", "nav_download_header", context.getString(R.string.action_download)));
        CharSequence m8976 = m8976(context);
        int i3 = m4716 ? R.drawable.ic_action_preview_dark : R.drawable.ic_action_preview_light;
        uo1 uo1Var = new uo1();
        uo1Var.f14794 = 3;
        uo1Var.f14795 = "nav_download_location_selection";
        uo1Var.f14802 = m8976;
        uo1Var.f14801 = 0;
        uo1Var.f14800 = i3;
        arrayList.add(uo1Var);
        arrayList.add(uo1.m9518("nav_download_count_selection", "idm_pref_download_count", TextUtils.concat(context.getString(R.string.number_downloads), " ", String.valueOf(d43.m4567(context).f11065)), 29, d43.m4567(context).f11065 - 1));
        arrayList.add(uo1.m9518("nav_number_parts_selection", "idm_pref_download_part", context.getString(R.string.no_of_parts, String.valueOf(d43.m4567(context).f11066)), 31, d43.m4567(context).f11066 - 1));
        arrayList.add(uo1.m9515("nav_speed_limit_selection", "idm_pref_speed_limiter", context.getString(R.string.enable_speed_limit_title), d43.m4567(context).f11057));
        uo1 m9515 = uo1.m9515("nav_speed_limit_cascade_selection", "idm_pref_speed_limiter_cascade", context.getString(R.string.speed_limiter_cascade_title), d43.m4567(context).f11055);
        m9515.f14797 = d43.m4567(context).f11057;
        arrayList.add(m9515);
        d43.m4567(context).getClass();
        String string3 = context.getString(R.string.download_speed_limit, d43.m4618(context, d43.m4566(context).m7600(100, "idm_pref_speed_limit"), false));
        d43.m4567(context).getClass();
        uo1 m9518 = uo1.m9518("nav_download_speed_limit_selection", "idm_pref_speed_limit", string3, 100, d43.m4566(context).m7600(100, "idm_pref_speed_limit"));
        m9518.f14797 = d43.m4567(context).f11057;
        arrayList.add(m9518);
        AtomicBoolean atomicBoolean2 = d43.f4101;
        if (atomicBoolean2.get()) {
            d43.m4567(context).getClass();
            String string4 = context.getString(R.string.upload_speed_limit, d43.m4618(context, d43.m4566(context).m7600(100, "idm_pref_up_speed_limit"), true));
            d43.m4567(context).getClass();
            uo1 m95182 = uo1.m9518("nav_upload_speed_limit_selection", "idm_pref_up_speed_limit", string4, 100, d43.m4566(context).m7600(100, "idm_pref_up_speed_limit"));
            m95182.f14797 = atomicBoolean.get() && d43.m4567(context).f11057;
            arrayList.add(m95182);
        }
        arrayList.add(uo1.m9515("nav_smart_download_selection", "idm_pref_smart_download", context.getString(R.string.smart_download), d43.m4567(context).f11008));
        arrayList.add(uo1.m9515("nav_switch_off_wifi_all_downloads_finish", "switch_off_wifi_all_downloads_finish", context.getString(R.string.switch_off_wifi_on_all_downloads_finish), d43.m4567(context).f11327));
        arrayList.add(uo1.m9515("nav_switch_off_wifi_all_downloads_finish_only", "switch_off_wifi_all_downloads_finish_only", context.getString(R.string.switch_off_wifi_on_all_downloads_finish_only), d43.m4567(context).f11329));
        arrayList.add(uo1.m9515("nav_idm_pref_remove_link_download_finish", "idm_pref_remove_link_download_finish", context.getString(R.string.remove_link_after_download_finish), zfVar.m10359("idm_pref_remove_link_download_finish", false)));
        arrayList.add(uo1.m9516("nav_options_selection", "nav_options_header", context.getString(R.string.options)));
        arrayList.add(uo1.m9515("nav_wifi_only_selection", "idm_pref_wifi", context.getString(R.string.wifi_only), d43.m4567(context).f11001));
        arrayList.add(uo1.m9518("nav_idm_pref_battery_limit", "idm_pref_battery_limit", context.getString(R.string.stop_downloads_battery_level_below_x, d43.m4567(context).f11160 > 0 ? vs1.m9731(new StringBuilder(), d43.m4567(context).f11160, "%") : context.getString(R.string.off)), 80, d43.m4567(context).f11160));
        arrayList.add(uo1.m9515("nav_advance_download_method_selection", "idm_pref_advance_download_method", context.getString(R.string.advance_download_method_title), d43.m4567(context).m7932()));
        arrayList.add(uo1.m9515("nav_disable_cataloguing_selection", "idm_pref_disable_cataloguing", context.getString(R.string.disable_cataloguing), d43.m4567(context).f11004));
        arrayList.add(uo1.m9515("nav_use_proxy_selection", "idm_pref_proxy", context.getString(R.string.use_proxy), d43.m4567(context).m7973()));
        atomicBoolean2.get();
        arrayList.add(uo1.m9515("nav_retry_selection", "idm_pref_retry", context.getString(R.string.retry), d43.m4567(context).f11024));
        arrayList.add(uo1.m9515("nav_create_empty_file_selection", "idm_pref_create_empty_file", context.getString(R.string.create_empty_file), d43.m4567(context).f11094));
        arrayList.add(uo1.m9515("nav_wake_lock_selection", "idm_pref_wake_lock", context.getString(R.string.acquire_wake_lock_title), d43.m4567(context).f11060));
        arrayList.add(uo1.m9515("nav_wifi_lock_selection", "idm_pref_wifi_lock", context.getString(R.string.acquire_wifi_lock_title), d43.m4567(context).f11059));
        arrayList.add(uo1.m9515("nav_auto_restart_non_resumable_links_selection", "idm_pref_auto_restart_non_resumable_links", context.getString(R.string.auto_restart_non_resumable_links_title), d43.m4567(context).f11152));
        arrayList.add(uo1.m9516("nav_notifications_selection", "nav_notifications_header", context.getString(R.string.pref_header_notifications)));
        arrayList.add(uo1.m9515("nav_enable_notifications_selection", "idm_pref_notifications", context.getString(R.string.pref_header_notifications), d43.m4567(context).f11043));
        arrayList.add(uo1.m9515("nav_play_sound_selection", "idm_pref_sound_options", context.getString(R.string.play_sound), d43.m4567(context).f10952));
        arrayList.add(uo1.m9515("nav_vibrate_selection", "idm_pref_vibrate_options", context.getString(R.string.pref_title_vibrate), d43.m4567(context).f11006));
        arrayList.add(uo1.m9515("nav_notification_window_overlay_selection", "idm_pref_show_window_overlay", context.getString(R.string.show_notification_window_overlay_title), d43.m4567(context).f11131 && d43.m4357(context)));
        arrayList.add(uo1.m9516("nav_app_settings_selection", "nav_app_settings_header", context.getString(R.string.app)));
        arrayList.add(uo1.m9515("nav_follow_system_theme", "folsystm", context.getString(R.string.follow_system_theme_title), d43.m4567(context).f11071));
        uo1 m9517 = uo1.m9517(context, "nav_theme_selection", "idm_pref_theme", context.getString(R.string.theme), R.array.pref_theme_titles, R.array.pref_theme_values, String.valueOf(d43.m4567(context).f11017));
        m9517.f14797 = !d43.m4567(context).f11071;
        arrayList.add(m9517);
        arrayList.add(uo1.m9517(context, "nav_language_selection", "idm_pref_language", context.getString(R.string.language), R.array.languages, R.array.languages_iso_code, d43.m4567(context).f11010));
        uo1 m9514 = uo1.m9514("nav_settings_selection", context.getString(R.string.settings), m4716 ? R.drawable.ic_action_settings_dark : R.drawable.ic_action_settings_light);
        m9514.f14788 = false;
        arrayList.add(m9514);
        arrayList.add(uo1.m9514("nav_app_icon_selection", context.getString(R.string.app_icon), m4716 ? R.drawable.ic_action_app_icon_dark : R.drawable.ic_action_app_icon_light));
        arrayList.add(uo1.m9514("nav_share_selection", context.getString(R.string.share_app), m4716 ? R.drawable.ic_action_share_dark : R.drawable.ic_action_share_light));
        arrayList.add(uo1.m9514("nav_password_manager_selection", context.getString(R.string.password_manager), m4716 ? R.drawable.ic_action_password_manager_dark : R.drawable.ic_action_password_manager_light));
        arrayList.add(uo1.m9514("nav_host_management_selection", context.getString(R.string.manage_adblock_hosts_and_filters), m4716 ? R.drawable.ic_action_hosts_management_dark : R.drawable.ic_action_hosts_management_light));
        arrayList.add(uo1.m9514("nav_userscript_list_selection", context.getString(R.string.userscripts), m4716 ? R.drawable.ic_action_userscripts_dark : R.drawable.ic_action_userscripts_light));
        arrayList.add(uo1.m9514("nav_site_settings_list_selection", context.getString(R.string.site_settings_list), m4716 ? R.drawable.ic_action_site_settings_dark : R.drawable.ic_action_site_settings_light));
        arrayList.add(uo1.m9514("nav_grabber_selection", context.getString(R.string.grabber), m4716 ? R.drawable.ic_action_grabber_dark : R.drawable.ic_action_grabber_light));
        arrayList.add(uo1.m9514("nav_batch_download_selection", context.getString(R.string.batch_download), m4716 ? R.drawable.ic_action_batch_download_dark : R.drawable.ic_action_batch_download_light));
        arrayList.add(uo1.m9514("nav_tutorials_selection", context.getString(R.string.tutorial_video), m4716 ? R.drawable.ic_action_tutorial_dark : R.drawable.ic_action_tutorial_light));
        arrayList.add(uo1.m9514("nav_faq_selection", context.getString(R.string.faqs), m4716 ? R.drawable.ic_action_faq_dark : R.drawable.ic_action_faq_light));
        arrayList.add(uo1.m9514("nav_saved_pages_selection", context.getString(R.string.saved_pages), m4716 ? R.drawable.ic_action_archive_dark : R.drawable.ic_action_archive_light));
        arrayList.add(uo1.m9514("nav_browser_selection", context.getString(R.string.browser), m4716 ? R.drawable.ic_action_browser_dark : R.drawable.ic_action_browser_light));
        arrayList.add(uo1.m9514("nav_storage_info_selection", context.getString(R.string.storage_info), m4716 ? R.drawable.ic_action_storage_info_dark : R.drawable.ic_action_storage_info_light));
        arrayList.add(uo1.m9514("nav_translate_selection", context.getString(R.string.help_translation), m4716 ? R.drawable.ic_action_language_dark : R.drawable.ic_action_language_light));
        arrayList.add(uo1.m9514("nav_exit_selection", context.getString(R.string.exit), m4716 ? R.drawable.ic_action_exit_dark : R.drawable.ic_action_exit_light));
        Iterator it = arrayList.iterator();
        uo1 uo1Var2 = null;
        while (it.hasNext()) {
            uo1 uo1Var3 = (uo1) it.next();
            if (uo1Var3.f14794 == 1) {
                uo1Var3.f14796 = zfVar.m10359(uo1Var3.f14795, uo1Var3.f14788);
                uo1Var3.f14798 = zfVar.m10359(uo1Var3.f14793, false);
                uo1Var2 = uo1Var3;
            } else if (uo1Var2 != null) {
                uo1Var3.f14796 = zfVar.m10359(uo1Var3.f14795, uo1Var3.f14788);
                uo1Var3.f14798 = uo1Var2.f14798;
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public static HashMap m9000(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("result");
            if (bundleExtra != null) {
                int[] intArray = bundleExtra.getIntArray("ids");
                int[] intArray2 = bundleExtra.getIntArray("states");
                int[] intArray3 = bundleExtra.getIntArray("retries");
                if (intArray != null && intArray2 != null && intArray3 != null && intArray.length == intArray2.length && intArray.length == intArray3.length) {
                    HashMap hashMap = new HashMap();
                    for (int i2 = 0; i2 < intArray.length; i2++) {
                        hashMap.put(Integer.valueOf(intArray[i2]), new IntegerPair(intArray2[i2], intArray3[i2]));
                    }
                    return hashMap;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static Bitmap m9001(MyAppCompatActivity myAppCompatActivity, int i2) {
        Bitmap bitmap;
        Integer valueOf = Integer.valueOf(i2);
        LruCache lruCache = f13240;
        Bitmap bitmap2 = (Bitmap) lruCache.get(valueOf);
        if (bitmap2 != null) {
            return bitmap2;
        }
        try {
            Drawable drawable = ContextCompat.getDrawable(myAppCompatActivity, i2);
            if (drawable != null) {
                if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null) {
                    return bitmap;
                }
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                    intrinsicWidth = d43.m4435(48.0f);
                    intrinsicHeight = intrinsicWidth;
                }
                Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                drawable.draw(canvas);
                lruCache.put(Integer.valueOf(i2), createBitmap);
                return createBitmap;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static CharSequence m9002(Activity activity) {
        int i2 = d43.m4567(activity).f11344;
        int i3 = d43.m4567(activity).f11340;
        if (i2 <= 0 && i3 <= 0) {
            return activity.getString(R.string.no);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i4 = R.string.from_bottom_to_top;
        if (i2 > 0) {
            spannableStringBuilder.append((CharSequence) activity.getString(R.string.left_edge_swipe_gesture)).append((CharSequence) ": ").append((CharSequence) activity.getString(d43.m4567(activity).f11341 ? R.string.from_top_to_bottom : R.string.from_bottom_to_top)).append((CharSequence) " -> ").append((CharSequence) activity.getString(R.string.value_x_dp, Integer.valueOf(i2)));
        }
        if (i3 > 0) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) activity.getString(R.string.right_edge_swipe_gesture)).append((CharSequence) ": ");
            if (d43.m4567(activity).f11342) {
                i4 = R.string.from_top_to_bottom;
            }
            append.append((CharSequence) activity.getString(i4)).append((CharSequence) " -> ").append((CharSequence) activity.getString(R.string.value_x_dp, Integer.valueOf(i3)));
        }
        return spannableStringBuilder;
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static kq1 m9003(Context context, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        ConcurrentHashMap concurrentHashMap = f13204;
        kq1 kq1Var = (kq1) concurrentHashMap.get(valueOf);
        if (kq1Var != null) {
            kq1Var.f8512 = d43.m4567(context).f11371 ? -1 : 0;
        } else {
            m9022(context);
            kq1Var = new kq1(context, "idm_plus_download_notification");
            kq1Var.f8530.when = System.currentTimeMillis();
            if (d43.m4567(context).f11371) {
                kq1Var.f8512 = -1;
            }
            if (Build.VERSION.SDK_INT >= 31) {
                kq1Var.f8531 = 1;
            }
            concurrentHashMap.put(Integer.valueOf(i2), kq1Var);
        }
        return kq1Var;
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static ArrayList m9004(Context context) {
        ArrayList arrayList = new ArrayList(11);
        arrayList.add(new HomeTabInfo(HomeTabInfo.ALL_FRAG_POS, 0, true, context.getString(R.string.tab_all).toUpperCase(context.getResources().getConfiguration().locale)));
        arrayList.add(new HomeTabInfo(HomeTabInfo.DOWNLOADING_FRAG_POS, 1, true, context.getString(R.string.tab_downloading).toUpperCase(context.getResources().getConfiguration().locale)));
        arrayList.add(new HomeTabInfo(HomeTabInfo.ACTIVE_FRAG_POS, 2, false, context.getString(R.string.active_downloads).toUpperCase(context.getResources().getConfiguration().locale)));
        arrayList.add(new HomeTabInfo(HomeTabInfo.INACTIVE_FRAG_POS, 3, false, context.getString(R.string.inactive_downloads).toUpperCase(context.getResources().getConfiguration().locale)));
        arrayList.add(new HomeTabInfo(HomeTabInfo.UNFINISHED_FRAG_POS, 4, false, context.getString(R.string.unfinished).toUpperCase(context.getResources().getConfiguration().locale)));
        arrayList.add(new HomeTabInfo(HomeTabInfo.STARTED_FRAG_POS, 5, false, context.getString(R.string.started).toUpperCase(context.getResources().getConfiguration().locale)));
        arrayList.add(new HomeTabInfo(HomeTabInfo.FINISHED_FRAG_POS, 6, true, context.getString(R.string.tab_finished).toUpperCase(context.getResources().getConfiguration().locale)));
        arrayList.add(new HomeTabInfo(HomeTabInfo.ERROR_FRAG_POS, 7, true, context.getString(R.string.tab_error).toUpperCase(context.getResources().getConfiguration().locale)));
        arrayList.add(new HomeTabInfo(HomeTabInfo.MISSING_FILES_FRAG_POS, 8, false, context.getString(R.string.missing_file).toUpperCase(context.getResources().getConfiguration().locale)));
        arrayList.add(new HomeTabInfo(HomeTabInfo.SCHEDULED_FILES_FRAG_POS, 9, true, context.getString(R.string.tab_scheduled_files).toUpperCase(context.getResources().getConfiguration().locale)));
        arrayList.add(new HomeTabInfo(HomeTabInfo.SCHEDULER_FRAG_POS, 10, true, context.getString(R.string.tab_scheduler).toUpperCase(context.getResources().getConfiguration().locale)));
        String str = d43.m4567(context).f11247;
        if (!TextUtils.isEmpty(str)) {
            try {
                p7 m8078 = p7.m8078();
                List<HomeTabInfo> list = (List) ((y92) m8078.f11545).O(str, new jz0().getType());
                if (list != null && list.size() > 0) {
                    HashMap hashMap = new HashMap(list.size());
                    for (HomeTabInfo homeTabInfo : list) {
                        hashMap.put(homeTabInfo.getKey(), homeTabInfo);
                    }
                    list.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        HomeTabInfo homeTabInfo2 = (HomeTabInfo) it.next();
                        HomeTabInfo homeTabInfo3 = (HomeTabInfo) hashMap.get(homeTabInfo2.getKey());
                        if (homeTabInfo3 != null) {
                            homeTabInfo2.setSelected(homeTabInfo3.isSelected());
                            homeTabInfo2.setOrderId(homeTabInfo3.getOrderId());
                        }
                    }
                    Collections.sort(arrayList, Comparator.comparingLong(new ud(2)));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return arrayList;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0018. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m9005(int i2, boolean z, boolean z2, boolean z3) {
        if (z3) {
            return z ? R.drawable.ic_action_browse_folder_dark : R.drawable.ic_action_browse_folder_light;
        }
        if (z2) {
            return z ? R.drawable.ic_action_folder_dark : R.drawable.ic_action_folder_light;
        }
        switch (i2) {
            case 1:
                return z ? R.drawable.ic_action_compressed_dark : R.drawable.ic_action_compressed_light;
            case 2:
                return z ? R.drawable.ic_action_document_dark : R.drawable.ic_action_document_light;
            case 3:
                return z ? R.drawable.ic_action_music_dark : R.drawable.ic_action_music_light;
            case 4:
                return z ? R.drawable.ic_action_video_dark : R.drawable.ic_action_video_light;
            case 5:
                return z ? R.drawable.ic_action_photo_dark : R.drawable.ic_action_photo_light;
            case 6:
                return z ? R.drawable.ic_action_program_dark : R.drawable.ic_action_program_light;
            case 7:
            default:
                return z ? R.drawable.ic_action_other_dark : R.drawable.ic_action_other_light;
            case 8:
                if (d43.f4106.get()) {
                    return z ? R.drawable.ic_action_torrent_file_format_dark : R.drawable.ic_action_torrent_file_format_light;
                }
                if (z) {
                }
                break;
            case 9:
                return z ? R.drawable.ic_action_subtitle_dark : R.drawable.ic_action_subtitle_light;
        }
    }

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public static boolean m9006(Context context) {
        try {
            for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) context.getSystemService("activity")).getRunningServices(Integer.MAX_VALUE)) {
                if (context.getPackageName().equals(runningServiceInfo.service.getPackageName()) && IDMVpnService.class.getName().equals(runningServiceInfo.service.getClassName())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public static boolean m9007() {
        if (Utils.getShortcutMenuStrip().isEnabled()) {
            Iterator it = mz.m7342(d43.f4112).m7407().iterator();
            while (it.hasNext()) {
                if (((MenuStripInfo) it.next()).getActionId() == 82) {
                    break;
                }
            }
        }
        List O2 = O();
        if (O2 != null) {
            Iterator it2 = O2.iterator();
            while (it2.hasNext()) {
                if (((ToolbarMenuInfo) it2.next()).getActionId() == 82) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public static boolean m9008(Context context, String str) {
        try {
            ResolveInfo m8987 = m8987(context);
            if (m8987 != null) {
                qm qmVar = new qm();
                if (!d43.m4567(context).f11145) {
                    ((Intent) qmVar.f12394).putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", ActivityOptions.makeCustomAnimation(context, R.anim.push_left_in, R.anim.push_left_out).toBundle());
                }
                yy m8659 = qmVar.m8659();
                Intent intent = (Intent) m8659.f17017;
                ActivityInfo activityInfo = m8987.activityInfo;
                intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                intent.setData(Uri.parse(str));
                ContextCompat.startActivity(context, intent, (Bundle) m8659.f17018);
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0079 -> B:16:0x0081). Please report as a decompilation issue!!! */
    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public static void m9009(Activity activity, String str) {
        try {
            ResolveInfo m8987 = m8987(activity);
            if (m8987 != null) {
                qm qmVar = new qm();
                if (!d43.m4567(activity).f11145) {
                    ((Intent) qmVar.f12394).putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", ActivityOptions.makeCustomAnimation(activity, R.anim.push_left_in, R.anim.push_left_out).toBundle());
                }
                yy m8659 = qmVar.m8659();
                Intent intent = (Intent) m8659.f17017;
                ActivityInfo activityInfo = m8987.activityInfo;
                intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                intent.setData(Uri.parse(str));
                ContextCompat.startActivity(activity, intent, (Bundle) m8659.f17018);
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (d43.m4655(activity, "com.android.chrome")) {
                Intent addFlags = new Intent("android.intent.action.VIEW", Uri.parse(str)).addFlags(268435456);
                addFlags.setPackage("com.android.chrome");
                activity.startActivity(addFlags);
            } else {
                d43.m4319(activity, str, false);
            }
        } catch (Throwable th2) {
            d43.m4315(activity, th2.getMessage(), 1);
        }
    }

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public static boolean m9010(String str, String str2, String str3) {
        return m8948("hide", str) || m8948(Constants.ScionAnalytics.PARAM_SOURCE, str2) || m8948("topic", str3);
    }

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public static void m9011() {
        f13207.set(false);
        try {
            Handler handler = f13209;
            Object obj = f13210;
            if (handler.hasMessages(0, obj)) {
                return;
            }
            handler.postAtTime(new e5(7), obj, SystemClock.uptimeMillis() + 3000);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public static boolean m9012(Context context) {
        for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) context.getSystemService("activity")).getRunningServices(Integer.MAX_VALUE)) {
            if (context.getPackageName().equals(runningServiceInfo.service.getPackageName()) && DownloadService.class.getName().equals(runningServiceInfo.service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public static boolean m9013(Context context) {
        try {
            if (m9014("FORCE_DARK")) {
                int i2 = d43.m4567(context).f11208;
                if (i2 == 1) {
                    return true;
                }
                if (i2 != 2) {
                    if (d43.m4716(context)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public static boolean m9014(String str) {
        try {
            if (str.equals("FORCE_DARK")) {
                if (bd3.m3759("ALGORITHMIC_DARKENING")) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            return bd3.m3759(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public static boolean m9015(Context context, boolean z, String... strArr) {
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                return z;
            }
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    return false;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                for (String str : strArr) {
                    if (str.equals(next.processName)) {
                        return true;
                    }
                }
            }
        } catch (RuntimeException unused) {
            return z;
        }
    }

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public static boolean m9016(kq1 kq1Var, int i2, AtomicBoolean atomicBoolean) {
        try {
            if (kq1Var.m6571() == null || !kq1Var.m6571().containsKey("download_action")) {
                return false;
            }
            atomicBoolean.set(kq1Var.m6571().getInt("download_action", -1) != i2);
            return !atomicBoolean.get();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public static void m9017(Resources.Theme theme, View view) {
        Integer num;
        if (view != null) {
            try {
                ox0 m4567 = d43.m4567(view.getContext());
                try {
                    TypedValue typedValue = new TypedValue();
                    theme.resolveAttribute(android.R.attr.windowBackground, typedValue, true);
                    num = Integer.valueOf(typedValue.data);
                } catch (Throwable unused) {
                    num = null;
                }
                Integer m7838 = m4567.m7838(num);
                ObjectAnimator ofInt = ObjectAnimator.ofInt(view, "backgroundColor", m7838.intValue(), Color.parseColor(d43.m4716(view.getContext()) ? "#99FFFFFF" : "#33000000"), m7838.intValue());
                ofInt.setDuration(1500L);
                ofInt.setEvaluator(new ArgbEvaluator());
                ofInt.setRepeatMode(2);
                ofInt.setRepeatCount(2);
                view.setTag(ofInt);
                ofInt.addListener(new kz0(view, 0));
                ofInt.start();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public static BannerInfo m9018() {
        try {
            if (f13243 == null) {
                BannerInfo bannerInfo = new BannerInfo();
                f13243 = bannerInfo;
                bannerInfo.setId(1L);
                f13243.setIcon("iVBORw0KGgoAAAANSUhEUgAAAOAAAADgCAMAAAAt85rTAAAAxlBMVEUAAAAFQmEHX40LfLcCJTwDQWEHX5AEOVoFRGQHYpIJgbwFS3AIZJQLhMIMhMMLg8EJdawHXYcIZZQIYY8MhML1lxQbGxsJZZW8dA////8Le7YvJhrJexBkfGjqjxMqhagahbc7LBlertfa7fa+3u/nlh2xdBjgixSGwuEKcaY/iZvdlSWaYxfPlDBIhY1bPhnYhRJwjHegkFSukUiJjmWUj1y/kz16elJ7URiNXBclkcg4gJZei4Sedi1uShhTfnqLeECo0+mEUgEYAAAAFHRSTlMAgPHxHEW0Lm3QtFni8eLRmZh7ZHOunJEAAAcySURBVHja7NhBbsIwEIVhUO3GsmU7jd+GbWDBGdj1/peqKiFECAkTN4UZ4+8Gv/B4HDZVVVVVVVVvQ2lnzPZFjHG62fybJtno8XrBdlqtXqe/IhgJn2nNRtUFsOOtXutoWjAVUtF56yS2HK6VOfFPB9UxnL2RVuX/fBAh6MzpY7UY5vgu63hyn75rdnlfB1GsKrsPiKrsvt/CsvuASO9zEMmS94Ok+/NaSwwUs/9GUknvl3t8I3oA+8PZERNIY8j3fX3cnR0wKUk+oJTAoATfoITAxzcp5+93QuDDe6YBY6RAWLE/IDEQc1OowBkxsBX7yCYGBpE7cEEg3GSfBmvUQCtxyS8J9EroZwQ1EE7iEqQHTt+jCbyRA6OULd/vB3YX+4ETbngpI9jvSEaB0PcD2X1IZAcaIe+07MBWyJrPDrRC/oxZOdCAm+zAj/cM3IKb4gNP/cD3Zc/3A7ghJzDzqVYDn+CHXTtMbRwGwjB8CX2h0BJNfmgXpJVT27JYg1nY+1+qf1LUQp3IM2iKTd8bPIws2cJk/dKnNE0p9Yu3dCgg+ZQDPhXy1NmDALsx4Mtc7mn3QOoj7uQGv2sg9QGPGv1+gT6jpsHuFNg71BW6PQJpQH0T7Q5II7aU7c6AxVdZtPsCFl+9cE/ACWAI128R/5u7qQMXcMpkmGkDrQOryTDTBkYw6w0vZWAPbs4aVrpA68BuNKx0gQMELYaTKtBDUiTDSBWYAfURagI9oD/CVkDqphwcXMipozJAhRGqAO0QUAqTLQOUlE1FCkA7OHzOTWTMCHHWrKcHXAqvFDrvIC6Z1fSACV8XIS+atfSAAxiJ16geMIGR+JVbD7iAkfiFVA9oA9oWyNQmB8ofwD+X964vgo8mPaDHpp5OpQvq6kxtcqB8gKfS82/2SagHJCcBcncZRWAHCZB71CsCkwaQzEoKwKwADN8JDAcHkhMBmQfh0YD4ATYEhqMv0XhgYPlhqTEQMXkyJR2gnQquNbDc0qkB/QhABVgavRrQbuedb80fga/nW7VEqwPsHTb2er3cej596PLeP9TlegUgMVbn9fSgX6hspNZAH7G58+URcEZt0bcFeuneWeLup74l0Duwmu/7XrAh59sBbQCzWewrBdsKSBHsZrGvFKkRcICgec33hM0NbYALRP0V+0pLCyA5CIXS9Vlyb+zc72ryMBTH8ZvwyA8aT9oXTwLjme2E0ZZS2/u/qtHpOMwxMMtJjdDvW33hh/yh1tQyAfCdYutifdK7PtD+I3Vh4SJOeWkDT6RQF7n+pJMaUAZQRRjrkyFUBr6RTl3c/JTelIGvpNRZx0evukBLf4lvugrFx7fR/dlwoPIM9XVVfK//RJ3FVxffq/qAOaoKPFFwXO9/9P8qLNzv77i3UzhQdwmavXTz+T2L76YqYBEGA3Uv07D/XSi+24qAyzVFoKVYoAjFFwckqwh8iQZKnf98tdrHAl8UgUcFoFTV9cKLBR6zBS7lBuRkwLqrLsPa1WFAVgX6VMCOyFeLzxN1QUCvCRxMKiCuF281ESEIaAZFoEUqYH+98V0xUR8EhFUElo4TAYve1Ze16PoiBMiujAdKo8ltFzXjThPYgiOuRQOq6L4YrSpwQqP/o5kU/m2iwaQKtACF5s9FaNW9PgKsBlAa0VBGNRh3usADwJRNDByUgdbBUDYZOKsDlFrkM0kboNW/de8AT1nkAWe1gFKLTJYhQwZQE1i6PISLz5V6QGlCDsLFh2mnC5RJ+vB16CETVB1YjsCD99IGAMZSHyg7KWCYHhQbQHZQPaA0ODxwEBssuWGXCihCNEwrxw3Epw6U7IhLxtOKeYNLo01+nHLGV6ZhpuQxNwZfzemOU0oHB0gmcYDkDisdaZ7xkGa72qH0YXZYOTfL7pIOKNl2VaJr13qsQCqHdlwF6cZ2WPnBEEHa43RI2nS0gru3DP6lOagNuAE34LO1AZ+9DfjsbcBn76O9O0p1GASiMHwiOlHiS6BwYHbg/jd4WyiUgmnS0Esd67eDnzPmNSPQuh8NbO/HUqfleqBeelEPXPoJTKgJ5dIJFdTMvHRCV1SxlxstE6pyL4EMqJJOHqHSo2rq5BGWjLrQySOkoM67LiZURmyQLiYkZ2yI7OAzo0zY4l0HExZO2CT2J1S6GZsCzU9ICl7INP4hVTLghUjbR6pkxkvZ9pEWcsFLkZaPVMmEHcnwkSrJgB2BZguVpGDXSqvPkKTz2OWz0cJCMuKAQJOFvBIcMhksVF4lj2PEXKHyys04KtHWt1R5E3CYT7Q0YuHNAvRZqORNBN4sNJJYWN1vn5A3pe3E+3wu4H0rm0+85zHNOGNxTSeq8k48zpmFbLVRC+9cxHnRkY/GRiL1EfeY7yy/8kkp+lWl8EkKeDh9p83KCz7Br5kNchLwMYs4tiVNMz7KhzWxEVnijH8R4iopZfclOSdZp+AxDMMwDMPwE/4AmjWnVmb/t0sAAAAASUVORK5CYII=");
                f13243.setTitle("Install <b>1DM+</b> for an Ad free experience and support developement of the app");
                f13243.setActionText("Install");
                f13243.setRefreshInterval(30000);
                f13243.setPackageName("com.turbr00t.idm");
                f13243.setTracking("utm_source=1DM&utm_medium=App&utm_campaign=DefaultBanner");
                f13243.setIgnoreIfInstalled(false);
                f13243.setActionBackgroundColor("#43A047");
                f13243.decode();
            }
        } catch (Throwable unused) {
        }
        return f13243;
    }

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public static void m9019(Window window) {
        IBinder windowToken;
        if (window != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) window.getContext().getSystemService("input_method");
                if (inputMethodManager == null || (windowToken = window.getDecorView().getWindowToken()) == null) {
                    return;
                }
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public static void m9020(EditText editText) {
        IBinder windowToken;
        if (editText != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
                if (inputMethodManager == null || (windowToken = editText.getWindowToken()) == null) {
                    return;
                }
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public static boolean m9021(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.endsWith(".idmbak") || lowerCase.endsWith(".1dmbak");
    }

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public static void m9022(Context context) {
        AtomicBoolean atomicBoolean = f13199;
        try {
            if (atomicBoolean.get()) {
                return;
            }
            if (context == null) {
                context = d43.f4112;
            }
            rq1 rq1Var = new rq1(context.getApplicationContext());
            try {
                NotificationChannel notificationChannel = new NotificationChannel("idm_plus_svr_notification", "Push notification", 4);
                notificationChannel.enableLights(true);
                notificationChannel.enableVibration(true);
                notificationChannel.setImportance(4);
                notificationChannel.setLockscreenVisibility(1);
                rq1Var.m8884(notificationChannel);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                NotificationChannel notificationChannel2 = new NotificationChannel("idm_plus_download_notification", "Download", 2);
                notificationChannel2.enableLights(false);
                notificationChannel2.enableVibration(false);
                notificationChannel2.setImportance(2);
                rq1Var.m8884(notificationChannel2);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                NotificationChannel notificationChannel3 = new NotificationChannel("idm_plus_download_service_notification", "Main service", 2);
                notificationChannel3.enableLights(false);
                notificationChannel3.enableVibration(false);
                notificationChannel3.setImportance(2);
                notificationChannel3.setLockscreenVisibility(-1);
                rq1Var.m8884(notificationChannel3);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            try {
                NotificationChannel notificationChannel4 = new NotificationChannel("idm_plus_download_maintenance_notification", "Maintenance", 2);
                notificationChannel4.enableLights(false);
                notificationChannel4.enableVibration(false);
                notificationChannel4.setImportance(2);
                notificationChannel4.setLockscreenVisibility(-1);
                rq1Var.m8884(notificationChannel4);
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
            try {
                NotificationChannel notificationChannel5 = new NotificationChannel("idm_plus_download_vpn_notification", "VPN", 2);
                notificationChannel5.enableLights(false);
                notificationChannel5.enableVibration(false);
                notificationChannel5.setImportance(2);
                notificationChannel5.setLockscreenVisibility(1);
                rq1Var.m8884(notificationChannel5);
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
            try {
                NotificationChannel notificationChannel6 = new NotificationChannel("idm_plus_userscript_notification", "Userscript", 3);
                notificationChannel6.enableLights(false);
                notificationChannel6.enableVibration(false);
                notificationChannel6.setImportance(3);
                notificationChannel6.setLockscreenVisibility(1);
                rq1Var.m8884(notificationChannel6);
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
            try {
                NotificationChannel notificationChannel7 = new NotificationChannel("idm_plus_userscript_silent_notification", "Userscript (silent)", 2);
                notificationChannel7.enableLights(false);
                notificationChannel7.enableVibration(false);
                notificationChannel7.setSound(null, null);
                notificationChannel7.setLockscreenVisibility(1);
                rq1Var.m8884(notificationChannel7);
            } catch (Throwable th7) {
                th7.printStackTrace();
            }
            atomicBoolean.set(true);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public static boolean m9023(Context context, Intent intent) {
        try {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            if (queryIntentActivities == null || queryIntentActivities.isEmpty()) {
                return true ^ m9065(context, intent, null);
            }
            return true;
        } catch (Exception e) {
            d43.m4243(context, e);
            return false;
        }
    }

    /* renamed from: ۦۛۖ, reason: contains not printable characters */
    public static void m9024(Activity activity, String str, String str2, String str3, boolean z, String str4, boolean z2) {
        m9029(activity, str, str2, str3, z, false, str4, z2, null, null, null, null);
    }

    /* renamed from: ۦۛۗ, reason: contains not printable characters */
    public static void m9025(Activity activity, String str) {
        try {
            HashSet hashSet = f13205;
            synchronized (hashSet) {
                hashSet.remove(str);
                if (hashSet.size() == 0 && d43.m4567(activity).m7979(activity)) {
                    kr2 kr2Var = DownloadService.f17625;
                    try {
                        Intent intent = new Intent();
                        intent.setAction("com.turbr00t.idm:ACTION_APP_STOPPED_OVERLAY_UPDATE");
                        activity.sendBroadcast(intent);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: ۦۛۘ, reason: contains not printable characters */
    public static void m9026(Context context, BannerInfo bannerInfo) {
        Intent addFlags;
        int i2 = 0;
        if (TextUtils.isEmpty(bannerInfo.getPackageName())) {
            try {
                String openWithPackageName = bannerInfo.getOpenWithPackageName();
                if (!TextUtils.isEmpty(openWithPackageName)) {
                    String[] split = openWithPackageName.split(",");
                    int length = split.length;
                    String str = null;
                    while (true) {
                        if (i2 < length) {
                            String str2 = split[i2];
                            if (str2.equals("customtabs")) {
                                if (m9008(context, bannerInfo.getFinalUrl())) {
                                    return;
                                } else {
                                    str = "com.android.chrome";
                                }
                            } else if (d43.m4655(context, str2)) {
                                addFlags = new Intent("android.intent.action.VIEW", Uri.parse(bannerInfo.getFinalUrl())).addFlags(268435456);
                                addFlags.setPackage(str2);
                                break;
                            }
                            i2++;
                        } else if (str != null && d43.m4655(context, str)) {
                            addFlags = new Intent("android.intent.action.VIEW", Uri.parse(bannerInfo.getFinalUrl())).addFlags(268435456);
                            addFlags.setPackage(str);
                        }
                    }
                    context.startActivity(addFlags);
                    return;
                }
                if (TextUtils.isEmpty(bannerInfo.getDeepLink())) {
                    throw new Exception();
                }
                Intent parseUri = bannerInfo.getDeepLink().toLowerCase(Locale.ROOT).startsWith("intent:") ? Intent.parseUri(bannerInfo.getDeepLink(), 1) : new Intent("android.intent.action.VIEW", Uri.parse(bannerInfo.getDeepLink()));
                parseUri.addFlags(268435456);
                d43.m4240(context, parseUri);
                return;
            } catch (Throwable unused) {
            }
        } else if (!d43.m4402(bannerInfo.getUrl())) {
            d43.m4289(context, bannerInfo.getPackageName(), d43.m4429(bannerInfo.getTracking()));
            return;
        }
        d43.m4370(context, bannerInfo.getFinalUrl(), true);
    }

    /* renamed from: ۦۛۙ, reason: contains not printable characters */
    public static boolean m9027(Activity activity, ArrayList arrayList, ArrayList arrayList2, HashMap hashMap, String str, String str2, String str3, boolean z, boolean z2, String str4) {
        try {
            if (arrayList.isEmpty()) {
                d43.m4315(activity, activity.getString(R.string.err_invalid_url), 1);
                return false;
            }
            Intent m8974 = m8974(activity);
            m8974.addFlags(268435456);
            m8974.setData(Uri.parse((String) arrayList.get(0)));
            m8974.putStringArrayListExtra("url_list", arrayList);
            if (!arrayList2.isEmpty()) {
                m8974.putStringArrayListExtra("url_list.filename", arrayList2);
            }
            m8974.putExtra("force_editor", true);
            m8974.putExtra("use_proxy", z);
            m8974.putExtra("secure_uri", z2);
            if (!TextUtils.isEmpty(str4)) {
                m8974.putExtra("extra_script_id", str4);
            }
            if (!hashMap.isEmpty()) {
                m8974.putExtra("extra_headers", hashMap);
            }
            if (!TextUtils.isEmpty(str)) {
                m8974.putExtra("extra_referer", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                m8974.putExtra("extra_cookies", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                m8974.putExtra("extra_useragent", str3);
            }
            return ((Boolean) p7.m8078().m8115(new hu0(5, activity, m8974), 5000L, Boolean.FALSE)).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            d43.m4315(activity, th.getMessage(), 1);
            return false;
        }
    }

    /* renamed from: ۦۛۚ, reason: contains not printable characters */
    public static void m9028(MyAppCompatActivity myAppCompatActivity, i01 i01Var, boolean z, String[] strArr) {
        myAppCompatActivity.setActivityResultListener(new hu0(6, myAppCompatActivity, i01Var));
        myAppCompatActivity.startActivityForResult(new Intent(myAppCompatActivity, (Class<?>) FolderPicker.class).putExtra("type", z ? 140 : me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipForegroundColor).putExtra("extra_file_extensions", strArr), 153);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (i.rz0.f13214.contains(r9) == false) goto L22;
     */
    /* renamed from: ۦۛۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m9029(Activity activity, String str, String str2, String str3, boolean z, boolean z2, String str4, boolean z3, HashMap hashMap, String str5, String str6, String str7) {
        try {
            Intent m8974 = m8974(activity);
            m8974.addFlags(268435456);
            m8974.setData(Uri.parse(str));
            if (!TextUtils.isEmpty(str7)) {
                m8974.putExtra("extra_audio_url", str7).putExtra("extra_download_and_merge", true);
            }
            m8974.putExtra("secure_uri", z3);
            m8974.putExtra("force_editor", true);
            m8974.putExtra("allow_empty_url", true);
            m8974.putExtra("hide_browser_option", true);
            m8974.putExtra("link_text_used_as_filename", z2);
            m8974.putExtra("use_proxy", z);
            if (!TextUtils.isEmpty(str5)) {
                m8974.putExtra("extra_script_id", str5);
            }
            if (!TextUtils.isEmpty(str6)) {
                m8974.putExtra("extra_download_id", str6);
            }
            if (hashMap != null && !hashMap.isEmpty()) {
                m8974.putExtra("extra_headers", hashMap);
            }
            if (!TextUtils.isEmpty(str4)) {
                if (z2) {
                    m9040();
                }
                m8974.putExtra("extra_filename", str4);
            }
            if (!TextUtils.isEmpty(str2)) {
                m8974.putExtra("extra_referer", str2);
            }
            String m4480 = d43.m4480(str);
            if (!TextUtils.isEmpty(m4480)) {
                m8974.putExtra("extra_cookies", m4480);
            }
            String str8 = null;
            if (!d43.m4270(str)) {
                try {
                    if (d43.m4725(activity)) {
                        str3 = d43.m4525(activity);
                    }
                    str8 = str3;
                } catch (Throwable unused) {
                }
                if (d43.m4749(str8)) {
                    str8 = d43.m4525(activity);
                }
            }
            if (!TextUtils.isEmpty(str8)) {
                m8974.putExtra("extra_useragent", str8);
            }
            p7.m8078().m8117(new ja0(12, activity, m8974));
        } catch (Throwable th) {
            th.printStackTrace();
            d43.m4315(activity, th.getMessage(), 1);
        }
    }

    /* renamed from: ۦۛۜ, reason: contains not printable characters */
    public static void m9030(c01 c01Var, Intent intent, boolean z, Runnable runnable) {
        Activity activity2 = c01Var.getActivity2();
        try {
            new x3(c01Var, z, intent, activity2, runnable).execute();
        } catch (Throwable th) {
            d43.m4243(activity2, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x000d, code lost:
    
        if (i.rz0.f13226 == false) goto L10;
     */
    /* renamed from: ۦۛ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m9031(Context context, String str, boolean z) {
        if (z || !f13226) {
            synchronized (f13228) {
                if (!z) {
                }
                Context applicationContext = context != null ? context.getApplicationContext() : d43.f4112;
                if (applicationContext != null) {
                    zj0 m8972 = m8972(applicationContext);
                    if (m8972 == null) {
                        throw new IllegalStateException("Unable to open hide elements database");
                    }
                    if (!f13226) {
                        str = null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    HashSet hashSet = new HashSet();
                    for (HideElementInfo hideElementInfo : str == null ? m8972.m10378(null) : m8972.m10378(str)) {
                        if (hideElementInfo != null && !TextUtils.isEmpty(hideElementInfo.getDomain()) && !TextUtils.isEmpty(hideElementInfo.getSelector())) {
                            LinkedHashMap linkedHashMap2 = (LinkedHashMap) linkedHashMap.get(hideElementInfo.getDomain());
                            if (linkedHashMap2 == null) {
                                linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap.put(hideElementInfo.getDomain(), linkedHashMap2);
                            }
                            linkedHashMap2.put(Long.valueOf(hideElementInfo.getId()), hideElementInfo.getSelector());
                            if (!hideElementInfo.isEnabled()) {
                                hashSet.add(Long.valueOf(hideElementInfo.getId()));
                            }
                        }
                    }
                    Set unmodifiableSet = hashSet.isEmpty() ? Collections.EMPTY_SET : Collections.unmodifiableSet(hashSet);
                    LinkedHashMap linkedHashMap3 = str == null ? new LinkedHashMap() : new LinkedHashMap(f13229);
                    if (str != null) {
                        linkedHashMap3.remove(str);
                    }
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        Map unmodifiableMap = Collections.unmodifiableMap((Map) entry.getValue());
                        linkedHashMap3.put((String) entry.getKey(), new du2(unmodifiableMap, unmodifiableSet, m8954(m8978(unmodifiableMap, unmodifiableSet))));
                    }
                    f13229 = Collections.unmodifiableMap(linkedHashMap3);
                    f13226 = true;
                }
            }
        }
    }

    /* renamed from: ۦۛ۠, reason: contains not printable characters */
    public static void m9032(Context context) {
        m9031(context, null, true);
    }

    /* renamed from: ۦۛۡ, reason: contains not printable characters */
    public static void m9033(PasswordManagerStorageException passwordManagerStorageException) {
        synchronized (f13247) {
            oz0 oz0Var = f13245;
            if (!oz0Var.f11414) {
                f13245 = new oz0(Collections.EMPTY_LIST, Collections.EMPTY_MAP, false, true, oz0Var.f11413 + 1);
            }
        }
    }

    /* renamed from: ۦۛۢ, reason: contains not printable characters */
    public static Object m9034(Context context, long j, nz0 nz0Var) {
        Object mo6371;
        Context applicationContext = context.getApplicationContext();
        synchronized (f13247) {
            if (j >= 0) {
                if (f13245.f11413 != j) {
                    throw new PasswordCredentialChangedException();
                }
            }
            PasswordDatabase passwordDatabase = PasswordDatabase.getInstance(applicationContext);
            try {
                mo6371 = nz0Var.mo6371(passwordDatabase);
                m9055(f13245.f11413 + 1, passwordDatabase.getAllPasswords());
            } catch (PasswordManagerStorageException e) {
                m9033(e);
                throw e;
            }
        }
        return mo6371;
    }

    /* renamed from: ۦۛۤ, reason: contains not printable characters */
    public static void m9035(Context context) {
        if (f13217) {
            return;
        }
        synchronized (f13220) {
            if (!f13217) {
                for (Map.Entry entry : mz.m7342(context.getApplicationContext()).m7404().entrySet()) {
                    ((Set) f13219.computeIfAbsent((String) entry.getKey(), new w4(11))).addAll((Collection) entry.getValue());
                }
                f13217 = true;
            }
        }
    }

    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    public static void m9036(Context context) {
        AtomicBoolean atomicBoolean = f13242;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                m8955(context, "userscript/polyfills.js");
                m8955(context, "userscript/document_start_runner.js");
                m8955(context, "element_picker.js");
                m8955(context, "element_long_press.js");
                m8955(context, "idm_iframe_agent.js");
                m8955(context, "idm_video_player.js");
                m8955(context, "idm_password_manager.js");
                m8955(context, "homepage.js");
                m8955(context, "service_worker_download.js");
            } catch (Throwable th) {
                atomicBoolean.set(false);
                throw th;
            }
        }
    }

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public static void m9037() {
        try {
            if (f13237 == null) {
                f13237 = new TreeMap(new k1(18));
                Iterator it = mz.m7342(d43.f4112).m7388().iterator();
                while (it.hasNext()) {
                    BannerInfo bannerInfo = (BannerInfo) it.next();
                    f13237.put(Long.valueOf(bannerInfo.getId()), bannerInfo);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public static boolean m9038(int i2, Activity activity, String str) {
        Intent m8945 = m8945(str);
        if (m9023(activity, m8945)) {
            try {
                activity.startActivityForResult(Intent.createChooser(m8945, activity.getString(R.string.title_file_chooser)), i2);
                return true;
            } catch (Exception e) {
                m8990(activity, m8945, e);
            }
        }
        return false;
    }

    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public static void m9039(Activity activity, lx0 lx0Var, int i2) {
        Intent m8946 = m8946(lx0Var);
        try {
            activity.startActivityForResult(m8946, i2);
        } catch (Exception e) {
            if (!m8946.hasExtra("android.provider.extra.INITIAL_URI")) {
                m8990(activity, m8946, e);
                return;
            }
            Intent m89462 = m8946(null);
            try {
                activity.startActivityForResult(m89462, i2);
            } catch (Exception e2) {
                m8990(activity, m89462, e2);
            }
        }
    }

    /* renamed from: ۦۛ۫, reason: contains not printable characters */
    public static void m9040() {
        TreeSet treeSet = f13214;
        if (treeSet.size() <= 0) {
            treeSet.add(d43.m4341("wzpujzcw"));
            treeSet.add(d43.m4341("wzpujzcw cowbz"));
            treeSet.add(d43.m4341("wzpujzcw asy"));
            treeSet.add(d43.m4341("wzpujzcw azybh"));
            treeSet.add(d43.m4341("wzpujzcw azybhq"));
            treeSet.add(d43.m4341("wzpujzcw axS"));
            treeSet.add(d43.m4341("wzpujzcw axI"));
            treeSet.add(d43.m4341("wzpujzcw aoqbi"));
            treeSet.add(d43.m4341("wzpujzcw uzp"));
            treeSet.add(d43.m4341("wzpujzcw ybwhz"));
            treeSet.add(d43.m4341("rcqd wzpujzcw"));
            treeSet.add(d43.m4341("rnhh wzpujzcw"));
            treeSet.add(d43.m4341("rnhh azybh"));
            treeSet.add(d43.m4341("qhuw"));
            treeSet.add(d43.m4341("qolabd"));
        }
    }

    /* renamed from: ۦۛ۬, reason: contains not printable characters */
    public static List m9041(Context context, boolean z) {
        Context applicationContext = context != null ? context.getApplicationContext() : d43.f4112;
        if (applicationContext != null) {
            context = applicationContext;
        }
        List list = null;
        if (context != null) {
            synchronized (f13247) {
                oz0 oz0Var = f13245;
                try {
                    if (!z) {
                        if (oz0Var.f11417) {
                            list = oz0Var.f11416;
                        } else if (oz0Var.f11414) {
                        }
                    }
                    m9055(f13245.f11413, PasswordDatabase.getInstance(context).getAllPasswords());
                    list = f13245.f11416;
                } catch (PasswordManagerStorageException e) {
                    m9033(e);
                    throw e;
                }
            }
        }
        return list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b1, code lost:
    
        if (r11.m6571() != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0140, code lost:
    
        if (r11.m6571() != null) goto L25;
     */
    /* renamed from: ۦۜۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m9042(Context context, kq1 kq1Var, DownloadInfo downloadInfo) {
        int i2;
        ArrayList arrayList = kq1Var.f8526;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (!downloadInfo.isFinished() || downloadInfo.isInProgress()) {
            if (downloadInfo.isInProgressWithoutQueued()) {
                i2 = 1;
                if (!m9016(kq1Var, 1, atomicBoolean)) {
                    try {
                        arrayList.clear();
                    } catch (Throwable unused) {
                    }
                    String upperCase = context.getString(R.string.pause).toUpperCase(context.getResources().getConfiguration().locale);
                    int id = downloadInfo.getId() + 19;
                    Intent putExtra = new Intent(context, (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_pause_notification").putExtra("extra_download_info_uuid", downloadInfo.getUUID());
                    HashMap hashMap = d43.O;
                    kq1Var.m6577(R.drawable.ic_action_ic_pause, upperCase, PendingIntent.getService(context, id, putExtra, 201326592));
                    kq1Var.m6577(R.drawable.ic_action_ic_stop, context.getString(R.string.stop).toUpperCase(context.getResources().getConfiguration().locale), PendingIntent.getService(context, downloadInfo.getId() + 19, new Intent(context, (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_stop_notification").putExtra("id", downloadInfo.getId() + 20).putExtra("extra_download_info_uuid", downloadInfo.getUUID()), 201326592));
                }
            } else {
                i2 = 2;
                if (!m9016(kq1Var, 2, atomicBoolean)) {
                    try {
                        arrayList.clear();
                    } catch (Throwable unused2) {
                    }
                    String upperCase2 = context.getString(R.string.resume).toUpperCase(context.getResources().getConfiguration().locale);
                    int id2 = downloadInfo.getId() + 19;
                    Intent putExtra2 = new Intent(context, (Class<?>) DownloadService.class).setAction(downloadInfo.isForceDownload() ? "com.turbr00t.idm:action_resume_force_notification" : "com.turbr00t.idm:action_resume_notification").putExtra("extra_download_info_uuid", downloadInfo.getUUID());
                    HashMap hashMap2 = d43.O;
                    kq1Var.m6577(R.drawable.ic_action_ic_start, upperCase2, PendingIntent.getService(context, id2, putExtra2, 201326592));
                    kq1Var.m6577(R.drawable.ic_action_ic_close, context.getString(R.string.action_cancel).toUpperCase(context.getResources().getConfiguration().locale), PendingIntent.getService(context, downloadInfo.getId() + 19, new Intent(context, (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_cancel_notification").putExtra("id", downloadInfo.getId() + 20), 201326592));
                }
            }
            kq1Var.m6571().putInt("download_action", i2);
        } else {
            try {
                arrayList.clear();
            } catch (Throwable unused3) {
            }
        }
        atomicBoolean.get();
    }

    /* renamed from: ۦۜۗ, reason: contains not printable characters */
    public static void m9043(ArrayList arrayList) {
        List unmodifiableList;
        String m10100;
        if (arrayList.size() == 0) {
            unmodifiableList = Collections.EMPTY_LIST;
            m10100 = "[]";
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ToolbarMenuInfo toolbarMenuInfo = (ToolbarMenuInfo) it.next();
                du2 defaultIconAndNameByAction = ShortcutMenuStrip.getDefaultIconAndNameByAction(toolbarMenuInfo.getActionId());
                if (defaultIconAndNameByAction != null) {
                    toolbarMenuInfo.setIconResLight(((Integer) defaultIconAndNameByAction.f4618).intValue()).setIconResDark(((Integer) defaultIconAndNameByAction.f4617).intValue()).setLabelRes(((Integer) defaultIconAndNameByAction.f4619).intValue());
                }
            }
            if (arrayList.size() > 1) {
                Collections.sort(arrayList, new k1(20));
            }
            unmodifiableList = Collections.unmodifiableList(new ArrayList(arrayList));
            m10100 = ((y92) p7.m8078().f11545).m10100(unmodifiableList);
        }
        synchronized (f13195) {
            f13197 = unmodifiableList;
        }
        d43.m4567(d43.f4112).m7835(m10100);
    }

    /* renamed from: ۦۜۘ, reason: contains not printable characters */
    public static String m9044(Context context, Bitmap bitmap) {
        FileOutputStream fileOutputStream;
        String str;
        if (bitmap == null) {
            return null;
        }
        try {
            str = context.getDir("assets", 0).getAbsolutePath() + "/" + System.currentTimeMillis() + ".png";
            fileOutputStream = new lx0(str).m7025(null);
        } catch (Throwable unused) {
            fileOutputStream = null;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            d43.m4387(fileOutputStream);
            return str;
        } catch (Throwable unused2) {
            d43.m4387(fileOutputStream);
            return null;
        }
    }

    /* renamed from: ۦۜۙ, reason: contains not printable characters */
    public static void m9045(Activity activity, String str, mk1 mk1Var) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_mega_login, (ViewGroup) null);
        WebView webView = (WebView) inflate.findViewById(R.id.preview);
        int i2 = 1;
        m9085(webView, str, true, true);
        int i3 = 4;
        webView.setVisibility(4);
        int i4 = 0;
        int i5 = 2;
        ((TextView) inflate.findViewById(R.id.mega_login_note)).setText(TextUtils.concat(d43.m4451(activity, R.string.mega_login_note_x, activity.getString(R.string.save_token).toUpperCase(activity.getResources().getConfiguration().locale)), "\n", d43.m4223(13, activity.getString(R.string.disclaimer_referral_commission))));
        MaterialProgressBar materialProgressBar = (MaterialProgressBar) inflate.findViewById(R.id.progressWheel);
        try {
            if (d43.m4716(activity)) {
                inflate.findViewById(R.id.previewLayout).setBackgroundColor(activity.getResources().getColor(R.color.background_dark));
            }
        } catch (Exception unused) {
        }
        try {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setCacheMode(-1);
            settings.setDatabaseEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
            settings.setUserAgentString(d43.m4524(activity, d43.m4573(activity)));
        } catch (Throwable unused2) {
        }
        vy0 vy0Var = new vy0(activity, i4);
        materialProgressBar.setVisibility(0);
        mi1 show = new ei1(activity).customView(inflate, false).cancelable(false).autoDismiss(false).positiveText(R.string.close).neutralText(R.string.save_token).showListener(new oj(inflate, activity, webView, vy0Var, str)).onNeutral(new hu0(i3, webView, vy0Var)).onPositive(new jw0(10)).dismissListener(new f50(i2, webView, mk1Var)).show();
        webView.setWebChromeClient(new wy0(materialProgressBar, webView, show));
        webView.setDownloadListener(new z8(i5));
        webView.setWebViewClient(new xy0(materialProgressBar, webView, show, i4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0346 A[Catch: all -> 0x0389, TryCatch #0 {all -> 0x0389, blocks: (B:39:0x0120, B:41:0x0138, B:42:0x013b, B:44:0x0146, B:47:0x014f, B:50:0x015d, B:52:0x0167, B:53:0x016a, B:55:0x0170, B:56:0x0177, B:58:0x01a1, B:61:0x01b0, B:64:0x01dc, B:66:0x01e2, B:67:0x0200, B:69:0x0208, B:71:0x0212, B:73:0x0232, B:76:0x0224, B:78:0x022a, B:80:0x0257, B:82:0x02a0, B:84:0x02a6, B:87:0x02e4, B:89:0x02f5, B:90:0x031f, B:92:0x0328, B:93:0x032c, B:95:0x0332, B:97:0x035d, B:99:0x037e, B:104:0x02fb, B:106:0x0301, B:107:0x02e0, B:108:0x0340, B:110:0x0346, B:111:0x0349, B:113:0x034f, B:114:0x035a, B:115:0x0352, B:117:0x0358, B:118:0x01fd), top: B:38:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x034f A[Catch: all -> 0x0389, TryCatch #0 {all -> 0x0389, blocks: (B:39:0x0120, B:41:0x0138, B:42:0x013b, B:44:0x0146, B:47:0x014f, B:50:0x015d, B:52:0x0167, B:53:0x016a, B:55:0x0170, B:56:0x0177, B:58:0x01a1, B:61:0x01b0, B:64:0x01dc, B:66:0x01e2, B:67:0x0200, B:69:0x0208, B:71:0x0212, B:73:0x0232, B:76:0x0224, B:78:0x022a, B:80:0x0257, B:82:0x02a0, B:84:0x02a6, B:87:0x02e4, B:89:0x02f5, B:90:0x031f, B:92:0x0328, B:93:0x032c, B:95:0x0332, B:97:0x035d, B:99:0x037e, B:104:0x02fb, B:106:0x0301, B:107:0x02e0, B:108:0x0340, B:110:0x0346, B:111:0x0349, B:113:0x034f, B:114:0x035a, B:115:0x0352, B:117:0x0358, B:118:0x01fd), top: B:38:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0352 A[Catch: all -> 0x0389, TryCatch #0 {all -> 0x0389, blocks: (B:39:0x0120, B:41:0x0138, B:42:0x013b, B:44:0x0146, B:47:0x014f, B:50:0x015d, B:52:0x0167, B:53:0x016a, B:55:0x0170, B:56:0x0177, B:58:0x01a1, B:61:0x01b0, B:64:0x01dc, B:66:0x01e2, B:67:0x0200, B:69:0x0208, B:71:0x0212, B:73:0x0232, B:76:0x0224, B:78:0x022a, B:80:0x0257, B:82:0x02a0, B:84:0x02a6, B:87:0x02e4, B:89:0x02f5, B:90:0x031f, B:92:0x0328, B:93:0x032c, B:95:0x0332, B:97:0x035d, B:99:0x037e, B:104:0x02fb, B:106:0x0301, B:107:0x02e0, B:108:0x0340, B:110:0x0346, B:111:0x0349, B:113:0x034f, B:114:0x035a, B:115:0x0352, B:117:0x0358, B:118:0x01fd), top: B:38:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x037e A[Catch: all -> 0x0389, TRY_LEAVE, TryCatch #0 {all -> 0x0389, blocks: (B:39:0x0120, B:41:0x0138, B:42:0x013b, B:44:0x0146, B:47:0x014f, B:50:0x015d, B:52:0x0167, B:53:0x016a, B:55:0x0170, B:56:0x0177, B:58:0x01a1, B:61:0x01b0, B:64:0x01dc, B:66:0x01e2, B:67:0x0200, B:69:0x0208, B:71:0x0212, B:73:0x0232, B:76:0x0224, B:78:0x022a, B:80:0x0257, B:82:0x02a0, B:84:0x02a6, B:87:0x02e4, B:89:0x02f5, B:90:0x031f, B:92:0x0328, B:93:0x032c, B:95:0x0332, B:97:0x035d, B:99:0x037e, B:104:0x02fb, B:106:0x0301, B:107:0x02e0, B:108:0x0340, B:110:0x0346, B:111:0x0349, B:113:0x034f, B:114:0x035a, B:115:0x0352, B:117:0x0358, B:118:0x01fd), top: B:38:0x0120 }] */
    /* renamed from: ۦۜۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s80 m9046(Context context, DownloadInfo downloadInfo, String str, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicReference atomicReference) {
        ArrayList arrayList;
        va3 m4574;
        String str2;
        String mo8308;
        String m4471;
        Object[] objArr;
        String m4536;
        ArrayList m4554;
        Resume resume;
        ck1 m4579;
        w52 w52Var = null;
        r3 = null;
        ArrayList arrayList2 = null;
        try {
            m4574 = d43.m4574(downloadInfo.getUri());
        } catch (Throwable unused) {
            arrayList = null;
        }
        if (m4574 != va3.NONE) {
            if (m4574 == va3.MEGA_FILE && (m4579 = d43.m4579(context, downloadInfo.getUri(), downloadInfo.isProxy(), atomicReference)) != null) {
                downloadInfo.setUri(m4579.f3768);
                downloadInfo.setReferer(m4579.f3767);
                String m4354 = d43.m4354(m4579.f3762);
                String m4459 = d43.m4459(d43.m4576("key", "iv", m4579.f3761, m4579.f3765));
                if (!TextUtils.isEmpty(downloadInfo.getName())) {
                    if (!downloadInfo.getName().contains(".")) {
                        String m4542 = d43.m4542(m4354, false);
                        if (!TextUtils.isEmpty(m4542)) {
                            m4354 = downloadInfo.getName() + m4542;
                        }
                    }
                    downloadInfo.setAdditionalFields(m4459);
                }
                downloadInfo.setName(m4354);
                downloadInfo.setName(d43.m4506(downloadInfo, false));
                downloadInfo.setAdditionalFields(m4459);
            }
            return new s80(downloadInfo, null);
        }
        try {
            str2 = d43.m4480(downloadInfo.getUri());
        } catch (Throwable unused2) {
            str2 = "";
        }
        String basicAuthorization = downloadInfo.getBasicAuthorization();
        downloadInfo.setCookies(str2);
        String userAgent = downloadInfo.getUserAgent();
        if (d43.m4749(userAgent) && !d43.m4270(downloadInfo.getUri())) {
            userAgent = d43.m4525(context);
        }
        String str3 = userAgent;
        int m7904 = d43.m4567(context).m7904();
        String refererAny = downloadInfo.getUseReferer() != 13 ? !d43.m4749(downloadInfo.getRefererAny()) ? downloadInfo.getRefererAny() : downloadInfo.getUri() : "";
        StringBuilder sb = new StringBuilder();
        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
        AtomicInteger atomicInteger = new AtomicInteger(downloadInfo.getSpecialType());
        Map<String, String> additionalHeadersMap = downloadInfo.getAdditionalHeadersMap();
        w52 m4590 = d43.m4590(sb, downloadInfo.getUri(), downloadInfo.isProxy(), str2, basicAuthorization, downloadInfo.getUser(), downloadInfo.getPass(), str3, downloadInfo.getUserAgent(), refererAny, m7904, "bytes=0-", d43.f4076, false, atomicBoolean3, atomicInteger, atomicReference, additionalHeadersMap);
        try {
            downloadInfo.setAdditionalHeaders(m4590.getAdditionalHeaders());
            mo8308 = m4590.mo8308(str3);
            downloadInfo.setSpecialType(atomicInteger.get());
            if (atomicBoolean3.get()) {
                downloadInfo.setUseReferer(13);
            }
            atomicBoolean.set(m4590.mo8313() == 200 || m4590.mo8313() == 206);
            long m4484 = d43.m4484(m4590, m4590.mo8313() == 206);
            if (m4484 > 0) {
                downloadInfo.setLength(m4484);
            }
            if (sb.length() > 0) {
                downloadInfo.setUri(sb.toString());
            }
            m4471 = d43.m4471(d43.m4429(sb, m4590.mo8325(), m4590.mo8315()), m4590, downloadInfo.getLength(), downloadInfo.getType());
            objArr = downloadInfo.getName() != null && downloadInfo.getName().contains(".");
            m4536 = d43.m4536(d43.m4429(sb, m4590.mo8325(), m4590.mo8315()), m4590.header("Content-Disposition"), m4471, null);
        } catch (Throwable unused3) {
            arrayList = null;
            w52Var = m4590;
            d43.m4387(w52Var);
            arrayList2 = arrayList;
            return new s80(downloadInfo, arrayList2);
        }
        if (!TextUtils.isEmpty(downloadInfo.getName())) {
            if (objArr == false && m4536.contains(".")) {
                m4536 = downloadInfo.getName() + m4536.substring(m4536.lastIndexOf(46));
            }
            if (!d43.f4106.get() && ((!d43.m4749(downloadInfo.getName()) && downloadInfo.getName().toLowerCase(Locale.ROOT).endsWith(".torrent")) || (!d43.m4749(m4471) && m4471.equalsIgnoreCase("application/x-bittorrent")))) {
                Torrent torrent = new Torrent();
                torrent.setSequential(d43.m4567(context).f11080);
                downloadInfo.setDir(d43.m4505(context, str, 8, false));
                downloadInfo.setTorrent(torrent);
                s80 s80Var = new s80(downloadInfo, null);
                d43.m4387(m4590);
                return s80Var;
            }
            m4554 = d43.m4554(false, false, m4590, downloadInfo.getUri(), sb.toString(), m4471, downloadInfo.getLength(), basicAuthorization, downloadInfo.getUser(), downloadInfo.getPass(), mo8308, null, downloadInfo.getRefererAny(), null, downloadInfo.isProxy(), new AtomicBoolean(), atomicBoolean2, null, atomicInteger, atomicReference, null, additionalHeadersMap, downloadInfo.getAudioUri());
            if (m4554 != null || m4554.size() <= 0) {
                if (!d43.m4749(m4471)) {
                    downloadInfo.setContentType(m4471);
                }
                if (m4590.mo8313() != 200) {
                    resume = Resume.NO;
                } else if (m4590.mo8313() == 206) {
                    resume = Resume.YES;
                }
                downloadInfo.setResume(resume);
            } else {
                vb1 m4538 = d43.m4538(m4554);
                downloadInfo.setSpecialType(atomicInteger.get());
                downloadInfo.setLength(m4538.f15136);
                downloadInfo.setResume(Resume.YES);
                downloadInfo.setConversionNeeded(m4538.m9635());
                downloadInfo.setRuntime(m4538.f15122);
                downloadInfo.setIdentifier(m4538.f15142);
                downloadInfo.setAdditionalHeaders(m4538.f15147);
                downloadInfo.setM3u8DecryptionKeyRequired(m4538.f15148);
                downloadInfo.setM3u8(true);
                downloadInfo.setLinkType(m4538.f15144 ? 2 : downloadInfo.getLinkType());
                String m9641 = m4538.m9641();
                if (TextUtils.isEmpty(downloadInfo.getName())) {
                    downloadInfo.setName(m9641);
                } else if (objArr == false && m9641.contains(".")) {
                    downloadInfo.setName(downloadInfo.getName() + m9641.substring(m9641.lastIndexOf(46)));
                }
                downloadInfo.setContentType(m4538.f15138);
                arrayList2 = m4538.f15139;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((ThreadInfo) it.next()).m2644(downloadInfo.getUUID());
                    }
                }
            }
            downloadInfo.setType(d43.m4533(downloadInfo.getName(), downloadInfo.getContentType()));
            if (!d43.m4273(downloadInfo.getUri(), m4590.mo8317())) {
                downloadInfo.setInitialUrl(m4590.mo8317());
            }
            d43.m4387(m4590);
            return new s80(downloadInfo, arrayList2);
        }
        downloadInfo.setName(m4536);
        if (!d43.f4106.get()) {
        }
        m4554 = d43.m4554(false, false, m4590, downloadInfo.getUri(), sb.toString(), m4471, downloadInfo.getLength(), basicAuthorization, downloadInfo.getUser(), downloadInfo.getPass(), mo8308, null, downloadInfo.getRefererAny(), null, downloadInfo.isProxy(), new AtomicBoolean(), atomicBoolean2, null, atomicInteger, atomicReference, null, additionalHeadersMap, downloadInfo.getAudioUri());
        if (m4554 != null) {
        }
        if (!d43.m4749(m4471)) {
        }
        if (m4590.mo8313() != 200) {
        }
        downloadInfo.setResume(resume);
        downloadInfo.setType(d43.m4533(downloadInfo.getName(), downloadInfo.getContentType()));
        if (!d43.m4273(downloadInfo.getUri(), m4590.mo8317())) {
        }
        d43.m4387(m4590);
        return new s80(downloadInfo, arrayList2);
    }

    /* renamed from: ۦۜۛ, reason: contains not printable characters */
    public static void m9047(TextView textView, long j, long j2, int i2, double d) {
        CharSequence concat;
        try {
            if (j > 0) {
                if (d > 0.0d) {
                    if (i2 > 0) {
                        concat = TextUtils.concat("~", d43.m4674(j, false), " (", textView.getContext().getString(R.string.n_parts, Integer.valueOf(i2)), ", ", textView.getContext().getString(R.string.duration_x, d43.m4252(d, false, false)).toLowerCase(textView.getContext().getResources().getConfiguration().locale), ")");
                    } else {
                        concat = TextUtils.concat(d43.m4674(j, false), " (" + textView.getContext().getString(R.string.n_bytes, String.valueOf(j)), ")");
                    }
                } else if (i2 > 0) {
                    concat = TextUtils.concat("~", d43.m4674(j, false), " (", textView.getContext().getString(R.string.n_parts, Integer.valueOf(i2)), ")");
                } else {
                    concat = TextUtils.concat(d43.m4674(j, false), " (" + textView.getContext().getString(R.string.n_bytes, String.valueOf(j)), ")");
                }
            } else if (j2 > 0) {
                concat = d > 0.0d ? TextUtils.concat("~", d43.m4674(j2, false), " (", textView.getContext().getString(R.string.n_parts, Integer.valueOf(i2)), ", ", textView.getContext().getString(R.string.duration_x, d43.m4252(d, false, false)).toLowerCase(textView.getContext().getResources().getConfiguration().locale), ")") : TextUtils.concat("~", d43.m4674(j2, false), " (", textView.getContext().getString(R.string.n_parts, Integer.valueOf(i2)), ")");
            } else if (d > 0.0d) {
                if (i2 > 0) {
                    concat = TextUtils.concat(textView.getContext().getString(R.string.unknown), " (", textView.getContext().getString(R.string.n_parts, Integer.valueOf(i2)), ", ", textView.getContext().getString(R.string.duration_x, d43.m4252(d, false, false)).toLowerCase(textView.getContext().getResources().getConfiguration().locale), ")");
                }
                concat = textView.getContext().getString(R.string.unknown);
            } else {
                if (i2 > 0) {
                    concat = TextUtils.concat(textView.getContext().getString(R.string.unknown), " (", textView.getContext().getString(R.string.n_parts, Integer.valueOf(i2)), ")");
                }
                concat = textView.getContext().getString(R.string.unknown);
            }
            textView.setText(concat);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۜۜ, reason: contains not printable characters */
    public static void m9048(boolean z, boolean z2) {
        int i2 = z ? z2 ? 3 : 2 : 1;
        try {
            AtomicInteger atomicInteger = f13249;
            if (atomicInteger.get() != i2) {
                atomicInteger.set(i2);
                PreferenceManager.getDefaultSharedPreferences(d43.f4112).edit().putInt("key_app_possibly_killed_flag", atomicInteger.get()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۜ۟, reason: contains not printable characters */
    public static void m9049() {
        try {
            f13197 = null;
            Utils.setShortcutMenuStrip(null);
            Utils.setRefreshToolbarShortcuts(null, true);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۜ۠, reason: contains not printable characters */
    public static void m9050() {
        m9061(false);
        try {
            f13209.removeCallbacksAndMessages(null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۜۡ, reason: contains not printable characters */
    public static void m9051(Context context, DownloadInfo downloadInfo) {
        try {
            if (downloadInfo.getId() <= 0) {
                ConcurrentHashMap concurrentHashMap = f13211;
                Integer num = (Integer) concurrentHashMap.get(downloadInfo.getUUID());
                if (num == null || num.intValue() <= 0) {
                    mz m9257 = t80.m9252().m9257();
                    int m7706 = ((om2) m9257.f9939).m7706(downloadInfo.getUUID());
                    Integer valueOf = Integer.valueOf(m7706);
                    if (m7706 > 0) {
                        concurrentHashMap.put(downloadInfo.getUUID(), valueOf);
                        downloadInfo.setId(m7706);
                    }
                } else {
                    downloadInfo.setId(num.intValue());
                }
                if (downloadInfo.getId() <= 0) {
                    return;
                }
            }
            new rq1(context.getApplicationContext()).m8885(downloadInfo.getId() + 20);
            f13204.remove(Integer.valueOf(downloadInfo.getId() + 20));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۜۢ, reason: contains not printable characters */
    public static void m9052(Context context, String str) {
        HashMap hashMap = f13218;
        if (hashMap != null) {
            hashMap.clear();
            f13218 = null;
        }
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString("belpo", d43.m4429(str)).commit();
    }

    /* renamed from: ۦۜۤ, reason: contains not printable characters */
    public static void m9053(Context context) {
        context.startActivity(Intent.makeRestartActivityTask(new Intent(context, (Class<?>) MainActivity.class).getComponent()));
        m9050();
    }

    /* renamed from: ۦۜۥ, reason: contains not printable characters */
    public static synchronized void m9054(String str, String str2, String str3, String str4) {
        synchronized (rz0.class) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    String[] split = str2.split(",");
                    HashSet hashSet = new HashSet(split.length);
                    for (String str5 : split) {
                        long m4247 = d43.m4247(str5, 0L);
                        if (m4247 > 0) {
                            hashSet.add(Long.valueOf(m4247));
                        }
                    }
                    if (hashSet.size() > 0) {
                        mz.m7342(d43.f4112).O(hashSet);
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    String[] split2 = str3.split(",");
                    HashSet hashSet2 = new HashSet(split2.length);
                    for (String str6 : split2) {
                        long m42472 = d43.m4247(str6, 0L);
                        if (m42472 > 0) {
                            hashSet2.add(Long.valueOf(m42472));
                        }
                    }
                    if (hashSet2.size() > 0) {
                        mz.m7342(d43.f4112).m7371(hashSet2);
                    }
                }
                if (!TextUtils.isEmpty(str4)) {
                    String[] split3 = str4.split(",");
                    HashSet hashSet3 = new HashSet(split3.length);
                    for (String str7 : split3) {
                        long m42473 = d43.m4247(str7, 0L);
                        if (m42473 > 0) {
                            hashSet3.add(Long.valueOf(m42473));
                        }
                    }
                    if (hashSet3.size() > 0) {
                        mz.m7342(d43.f4112).m7413(hashSet3);
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    mz.m7342(d43.f4112).m7440((List) ((y92) p7.m8078().f11545).O(str, new gz0().getType()));
                }
                if (!d43.m4567(d43.f4112).f10929) {
                    BannerManager.getInstance().load(!d43.m4567(d43.f4112).f11251);
                }
            } finally {
            }
        }
    }

    /* renamed from: ۦۜۦ, reason: contains not printable characters */
    public static void m9055(long j, List list) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashSet hashSet = new HashSet(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PasswordEntry passwordEntry = (PasswordEntry) it.next();
            String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(passwordEntry.getDomain());
            if (normalizeStoredTarget == null) {
                str = "Password-manager cache received an invalid credential target";
            } else if (passwordEntry.getId() <= 0 || !hashSet.add(Long.valueOf(passwordEntry.getId()))) {
                str = "Password-manager cache received a duplicate credential row id";
            } else {
                ((List) linkedHashMap.computeIfAbsent(normalizeStoredTarget, new w4(12))).add(passwordEntry);
            }
            jw0.m6367(str);
            return;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ArrayList arrayList = new ArrayList((Collection) entry.getValue());
            arrayList.sort(PasswordEntryComparator.BY_USERNAME);
            linkedHashMap2.put((String) entry.getKey(), Collections.unmodifiableList(arrayList));
        }
        ArrayList arrayList2 = new ArrayList(list);
        arrayList2.sort(PasswordEntryComparator.BY_HOST_AND_USERNAME);
        f13245 = new oz0(Collections.unmodifiableList(arrayList2), Collections.unmodifiableMap(linkedHashMap2), true, false, j);
    }

    /* renamed from: ۦۜۧ, reason: contains not printable characters */
    public static void m9056(Context context) {
        try {
            Scheduler m4625 = d43.m4625(context, true);
            if (!m4625.isEnabled() || d43.m4672(context)) {
                return;
            }
            d43.m4215(context, m4625, false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ۦۜۨ, reason: contains not printable characters */
    public static void m9057(lx0 lx0Var, lx0 lx0Var2) {
        Closeable closeable;
        File file = lx0Var.f9191;
        File file2 = lx0Var2.f9191;
        File parentFile = file.getParentFile();
        if ((parentFile == null || !parentFile.equals(file2.getParentFile()) || (file2.exists() && !file2.delete())) ? false : file.renameTo(file2)) {
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream m7012 = lx0Var.m7012();
            try {
                if (m7012 == null) {
                    throw new FileNotFoundException(file.getAbsolutePath());
                }
                FileOutputStream m7009 = lx0Var2.m7009();
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = m7012.read(bArr);
                    if (read == -1) {
                        m7009.flush();
                        d43.m4387(m7012);
                        d43.m4387(m7009);
                        return;
                    }
                    m7009.write(bArr, 0, read);
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = m7012;
                closeable = null;
                d43.m4387(fileInputStream);
                d43.m4387(closeable);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable = null;
        }
    }

    /* renamed from: ۦۜ۫, reason: contains not printable characters */
    public static void m9058(Context context) {
        try {
            new rq1(context.getApplicationContext()).f12998.cancelAll();
            f13204.clear();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۜ۬, reason: contains not printable characters */
    public static void m9059(Context context, HashMap hashMap) {
        if (m9012(context)) {
            if (hashMap != null) {
                m9082(context, new Intent(context, (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_refresh_settings").putExtra("items", hashMap));
                return;
            }
            HashMap hashMap2 = new HashMap();
            Iterator it = d43.m4566(context).m7606().iterator();
            while (it.hasNext()) {
                ot2 ot2Var = (ot2) it.next();
                try {
                    hashMap2.put(ot2Var.f10878, ot2Var.f10876);
                } catch (Throwable unused) {
                }
            }
            m9082(context, new Intent(context, (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_refresh_settings").putExtra("items", hashMap2));
            hashMap2.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [i.mq1, i.iq1] */
    /* renamed from: ۦ۟ۖ, reason: contains not printable characters */
    public static void m9060(Context context, DownloadInfo downloadInfo) {
        Intent action;
        try {
            rq1 rq1Var = new rq1(context.getApplicationContext());
            if (!d43.m4567(context).f11043) {
                rq1Var.f12998.cancelAll();
                f13204.clear();
                return;
            }
            if (downloadInfo.getId() <= 0) {
                ConcurrentHashMap concurrentHashMap = f13211;
                Integer num = (Integer) concurrentHashMap.get(downloadInfo.getUUID());
                if (num == null || num.intValue() <= 0) {
                    int m7706 = ((om2) t80.m9252().m9257().f9939).m7706(downloadInfo.getUUID());
                    Integer valueOf = Integer.valueOf(m7706);
                    if (m7706 > 0) {
                        concurrentHashMap.put(downloadInfo.getUUID(), valueOf);
                        downloadInfo.setId(m7706);
                    }
                } else {
                    downloadInfo.setId(num.intValue());
                }
                if (downloadInfo.getId() <= 0) {
                    return;
                }
            }
            if (!downloadInfo.isInProgress() && downloadInfo.isForceStopped()) {
                m9051(context, downloadInfo);
                return;
            }
            if (d43.m4567(context).f10961 && downloadInfo.isInProgress()) {
                try {
                    if (!((PowerManager) context.getSystemService("power")).isInteractive()) {
                        return;
                    }
                } catch (Throwable unused) {
                }
            }
            CharSequence notificationText = downloadInfo.getNotificationText(context);
            kq1 m9003 = m9003(context, downloadInfo.getId() + 20);
            ?? mq1Var = new mq1();
            mq1Var.f7400 = kq1.m6569(notificationText);
            m9003.m6573(mq1Var);
            m9003.f8519 = kq1.m6569(downloadInfo.getName());
            m9003.f8520 = kq1.m6569(notificationText);
            m9003.f8530.icon = t8.m9246(context);
            m9003.m6574(2, false);
            m9003.m6574(16, !downloadInfo.isInProgress());
            m9003.m6572();
            if (d43.m4567(context).f11038) {
                int progressPercentage = downloadInfo.getProgressPercentage();
                m9003.f8513 = 100;
                m9003.f8514 = progressPercentage;
            } else {
                m9003.f8513 = 0;
                m9003.f8514 = 0;
            }
            if (downloadInfo.isFinished()) {
                action = d43.m4611(context, downloadInfo);
                m9003.f8530.when = System.currentTimeMillis();
            } else {
                action = downloadInfo.isTorrent() ? new Intent(context, (Class<?>) TorrentDetails.class).putExtra("extra_title", downloadInfo.getName()).putExtra("extra_download_info_uuid", downloadInfo.getUUID()).setAction(Long.toString(System.currentTimeMillis())) : null;
            }
            if (action == null) {
                action = new Intent(context, (Class<?>) MainActivity.class).setAction(Long.toString(System.currentTimeMillis()));
            }
            m9003.f8524 = PendingIntent.getActivity(context, 0, action, 201326592);
            if (d43.m4567(context).O) {
                m9042(context, m9003, downloadInfo);
            } else {
                try {
                    m9003.f8526.clear();
                } catch (Throwable unused2) {
                }
            }
            rq1Var.m8886(null, downloadInfo.getId() + 20, m9003.m6578());
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: ۦ۟ۗ, reason: contains not printable characters */
    public static void m9061(boolean z) {
        bz0 bz0Var;
        f13201.set(z);
        Context context = d43.f4112;
        if (z && f13198 == null && context != null) {
            f13198 = new bz0(0);
            IntentFilter intentFilter = new IntentFilter("com.turbr00t.idm:action_service_stopped");
            intentFilter.addAction("com.turbr00t.idm:action_exit_app_ui");
            d43.m4734(context, f13198, intentFilter);
            return;
        }
        if (z || (bz0Var = f13198) == null) {
            return;
        }
        context.unregisterReceiver(bz0Var);
        f13198 = null;
    }

    /* renamed from: ۦ۟ۘ, reason: contains not printable characters */
    public static void m9062(MenuItem menuItem, int i2) {
        if (menuItem != null) {
            try {
                if (menuItem.getIcon() != null) {
                    menuItem.getIcon().mutate().setColorFilter(i2, PorterDuff.Mode.SRC_IN);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ۦ۟ۙ, reason: contains not printable characters */
    public static void m9063(Menu menu) {
        try {
            if (menu instanceof tk1) {
                ((tk1) menu).setOptionalIconsVisible(true);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦ۟ۚ, reason: contains not printable characters */
    public static void m9064(Activity activity) {
        new ei1(activity).canceledOnTouchOutside(false).title(R.string.information).content(d43.m4451(activity, R.string.smart_download_android_q_plus_issue, activity.getString(R.string.smart_download), activity.getString(R.string.my_app_name))).positiveText(R.string.action_ok).show();
    }

    /* renamed from: ۦ۟ۛ, reason: contains not printable characters */
    public static boolean m9065(Context context, Intent intent, Exception exc) {
        int componentEnabledSetting;
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 98816);
        if (queryIntentActivities == null || queryIntentActivities.isEmpty()) {
            throw new ActivityNotFoundException(context.getString(R.string.no_app_found_handle_request));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = 0;
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (activityInfo != null) {
                ApplicationInfo applicationInfo = activityInfo.applicationInfo;
                int applicationEnabledSetting = packageManager.getApplicationEnabledSetting(activityInfo.packageName);
                if (applicationEnabledSetting != 2 && applicationEnabledSetting != 3 && applicationEnabledSetting != 4 && ((applicationEnabledSetting != 0 || applicationInfo == null || applicationInfo.enabled) && (componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(activityInfo.packageName, activityInfo.name))) != 2 && componentEnabledSetting != 3 && componentEnabledSetting != 4 && (componentEnabledSetting != 0 || activityInfo.enabled))) {
                    if (exc != null) {
                        throw exc;
                    }
                    return false;
                }
                qz0 qz0Var = new qz0(context, packageManager, resolveInfo, i2);
                String str = qz0Var.f12614;
                qz0 qz0Var2 = (qz0) linkedHashMap.get(str);
                if (qz0Var2 == null || qz0Var.f12610 > qz0Var2.f12610) {
                    linkedHashMap.put(str, qz0Var);
                }
                i2++;
            }
        }
        if (linkedHashMap.isEmpty()) {
            if (exc != null) {
                throw exc;
            }
            throw new ActivityNotFoundException(context.getString(R.string.no_app_found_handle_request));
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.values());
        Collections.sort(arrayList, new k1(19));
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_disabled_picker_handlers, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(new fu0(context, arrayList));
        new ei1(context).title(R.string.file_picker_app_disabled_title).customView(inflate, false).canceledOnTouchOutside(false).positiveText(R.string.close).show();
        return true;
    }

    /* renamed from: ۦ۟ۜ, reason: contains not printable characters */
    public static void m9066(Context context, long j) {
        try {
            if (j <= 0) {
                InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.toggleSoftInput(2, 0);
                }
            } else {
                InputMethodManager inputMethodManager2 = (InputMethodManager) context.getSystemService("input_method");
                if (inputMethodManager2 != null) {
                    p7.m8078().m8118(new ym0(inputMethodManager2, 6), j);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦ۟۟, reason: contains not printable characters */
    public static void m9067(Context context, String str, String str2, boolean z) {
        Context applicationContext = context.getApplicationContext();
        synchronized (f13247) {
            try {
                PasswordDatabase.getInstance(applicationContext).stageGeneratedPasswordRecovery(str, "", str2, z);
            } catch (PasswordManagerStorageException e) {
                m9033(e);
                throw e;
            }
        }
    }

    /* renamed from: ۦ۟۠, reason: contains not printable characters */
    public static void m9068(je0 je0Var, Intent intent) {
        if (Build.VERSION.SDK_INT < 34) {
            je0Var.startActivityAndCollapse(intent);
        } else {
            HashMap hashMap = d43.O;
            je0Var.startActivityAndCollapse(PendingIntent.getActivity(je0Var, 0, intent, 201326592));
        }
    }

    /* renamed from: ۦ۟ۡ, reason: contains not printable characters */
    public static void m9069(ImageView imageView, TextView textView) {
        if (imageView == null || textView == null) {
            return;
        }
        int maxLines = textView.getMaxLines();
        textView.setHorizontallyScrolling(true);
        textView.setMaxLines(1);
        imageView.setOnClickListener(new qy0(textView, maxLines, imageView, 0));
    }

    /* renamed from: ۦ۟ۢ, reason: contains not printable characters */
    public static void m9070(View view) {
        m9069((ImageView) view.findViewById(R.id.linkToggle), (TextView) view.findViewById(R.id.link));
        m9069((ImageView) view.findViewById(R.id.video_link_toggle), (TextView) view.findViewById(R.id.video_link));
        m9069((ImageView) view.findViewById(R.id.audio_link_toggle), (TextView) view.findViewById(R.id.audio_link));
        m9069((ImageView) view.findViewById(R.id.referrer_toggle), (TextView) view.findViewById(R.id.referrer));
    }

    /* renamed from: ۦ۟ۤ, reason: contains not printable characters */
    public static void m9071(WifiManager wifiManager, boolean z) {
        try {
            if (wifiManager.setWifiEnabled(z)) {
                return;
            }
            m9082(d43.f4112, new Intent(z ? "idm.wft.app.ENABLE_WF" : "idm.wft.app.DISABLE_WF").setComponent(ComponentName.unflattenFromString("idm.wft.app/.TService")));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ۦ۟ۥ, reason: contains not printable characters */
    public static boolean m9072(Context context) {
        return true;
    }

    /* renamed from: ۦ۟ۦ, reason: contains not printable characters */
    public static MaterialEditText m9073(final MyAppCompatActivity myAppCompatActivity, String str, final AtomicBoolean atomicBoolean, i iVar, final oc1 oc1Var) {
        boolean z;
        int i2;
        String str2;
        MaterialEditText materialEditText;
        ImageView imageView;
        final CheckBox checkBox;
        MaterialEditText materialEditText2;
        final MaterialEditText materialEditText3;
        MaterialEditText materialEditText4;
        MaterialEditText materialEditText5;
        RadioButton radioButton;
        RadioButton radioButton2;
        final MaterialEditText materialEditText6;
        SeekBar seekBar;
        TextView textView;
        MaterialBetterSpinner materialBetterSpinner;
        TextView textView2;
        String str3;
        TextView textView3;
        MaterialEditText materialEditText7;
        SeekBar seekBar2;
        Context context;
        int i3;
        Context applicationContext = myAppCompatActivity.getApplicationContext();
        View inflate = myAppCompatActivity.getLayoutInflater().inflate(R.layout.new_download_batch, (ViewGroup) null, false);
        m9070(inflate);
        TextView textView4 = (TextView) inflate.findViewById(R.id.download_location);
        View findViewById = inflate.findViewById(R.id.previewLL);
        TextView textView5 = (TextView) inflate.findViewById(R.id.previewText);
        View findViewById2 = inflate.findViewById(R.id.numberLL);
        View findViewById3 = inflate.findViewById(R.id.letterLL);
        RadioButton radioButton3 = (RadioButton) inflate.findViewById(R.id.rbNumber);
        RadioButton radioButton4 = (RadioButton) inflate.findViewById(R.id.rbLetter);
        MaterialEditText materialEditText8 = (MaterialEditText) inflate.findViewById(R.id.fromNumber);
        final MaterialEditText materialEditText9 = (MaterialEditText) inflate.findViewById(R.id.toNumber);
        final MaterialEditText materialEditText10 = (MaterialEditText) inflate.findViewById(R.id.digitsNumber);
        final MaterialEditText materialEditText11 = (MaterialEditText) inflate.findViewById(R.id.fromLetter);
        MaterialEditText materialEditText12 = (MaterialEditText) inflate.findViewById(R.id.toLetter);
        CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.cbAdvanceOption);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.advanceSection);
        StringBuilder sb = new StringBuilder(d43.m4567(applicationContext).m7897() == null ? "" : d43.m4567(applicationContext).m7897());
        MaterialEditText materialEditText13 = (MaterialEditText) inflate.findViewById(R.id.link);
        final MaterialEditText materialEditText14 = (MaterialEditText) inflate.findViewById(R.id.referrer);
        MaterialEditText materialEditText15 = (MaterialEditText) inflate.findViewById(R.id.location);
        StringBuilder sb2 = sb;
        SeekBar seekBar3 = (SeekBar) inflate.findViewById(R.id.sliderThreadNum);
        SeekBar seekBar4 = (SeekBar) inflate.findViewById(R.id.sliderSpeed);
        TextView textView6 = (TextView) inflate.findViewById(R.id.speedText);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.fmDestBrowse);
        MaterialBetterSpinner materialBetterSpinner2 = (MaterialBetterSpinner) inflate.findViewById(R.id.userAgent);
        TextView textView7 = (TextView) inflate.findViewById(R.id.threadText);
        MaterialEditText materialEditText16 = (MaterialEditText) inflate.findViewById(R.id.user);
        MaterialEditText materialEditText17 = (MaterialEditText) inflate.findViewById(R.id.pass);
        CheckBox checkBox3 = (CheckBox) inflate.findViewById(R.id.savepassword);
        final CheckBox checkBox4 = (CheckBox) inflate.findViewById(R.id.use4Subdomain);
        TextView textView8 = (TextView) inflate.findViewById(R.id.errorMessage);
        final CheckBox checkBox5 = (CheckBox) inflate.findViewById(R.id.cbWifi);
        final CheckBox checkBox6 = (CheckBox) inflate.findViewById(R.id.cbRetry);
        final CheckBox checkBox7 = (CheckBox) inflate.findViewById(R.id.cbAdvanceDownload);
        final CheckBox checkBox8 = (CheckBox) inflate.findViewById(R.id.cbProxy);
        CheckBox checkBox9 = (CheckBox) inflate.findViewById(R.id.cbHidden);
        CheckBox checkBox10 = (CheckBox) inflate.findViewById(R.id.cbSdcard);
        final CheckBox checkBox11 = (CheckBox) inflate.findViewById(R.id.cbDiscardError);
        final CheckBox checkBox12 = (CheckBox) inflate.findViewById(R.id.cbDiscardDuplicate);
        final CheckBox checkBox13 = (CheckBox) inflate.findViewById(R.id.cbSkipServerConnection);
        final CheckBox checkBox14 = (CheckBox) inflate.findViewById(R.id.cbDisableFileMove);
        if (TextUtils.isEmpty(d43.m4567(applicationContext).f11188)) {
            z = false;
            i2 = 1;
        } else {
            z = false;
            checkBox14.setVisibility(0);
            i2 = 1;
            checkBox14.setChecked(!d43.m4567(applicationContext).m7948(false));
        }
        String m4505 = d43.m4505(applicationContext, sb2.toString(), 7, z);
        ((TextView) inflate.findViewById(R.id.userAgentHead)).setText(myAppCompatActivity.getString(R.string.title_user_agent) + ":");
        textView5.setMovementMethod(new ScrollingMovementMethod());
        materialEditText15.addTextChangedListener(new gc0(myAppCompatActivity, textView4, materialEditText15, atomicBoolean));
        CheckBox checkBox15 = checkBox9;
        radioButton3.setOnClickListener(new yy0(findViewById2, radioButton3, findViewById3, radioButton4, materialEditText13, materialEditText8, materialEditText9, materialEditText10, materialEditText11, materialEditText12, textView5, 0));
        radioButton4.setOnClickListener(new yy0(findViewById2, radioButton3, findViewById3, radioButton4, materialEditText13, materialEditText8, materialEditText9, materialEditText10, materialEditText11, materialEditText12, textView5, 1));
        final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        checkBox2.setOnCheckedChangeListener(new zy0(linearLayout, atomicBoolean2, 0));
        int m4483 = d43.m4483(applicationContext);
        checkBox11.m2624(m4483);
        checkBox11.setTextColor(m4483);
        checkBox5.m2624(m4483);
        checkBox5.setTextColor(m4483);
        radioButton3.performClick();
        boolean isDarkTheme = myAppCompatActivity.isDarkTheme();
        GradientDrawable gradientDrawable = new GradientDrawable();
        Integer m7862 = d43.m4567(myAppCompatActivity).m7862(null);
        if (m7862 == null) {
            m7862 = Integer.valueOf(myAppCompatActivity.getResources().getColor(isDarkTheme ? R.color.back_dark : R.color.cccccc));
        }
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(i2, m7862.intValue());
        findViewById.setBackgroundDrawable(gradientDrawable);
        textView8.setPaintFlags(textView8.getPaintFlags() | 8);
        textView8.setTextColor(d43.m4483(applicationContext));
        materialEditText15.setTextProgrammatically(m4505);
        boolean z2 = d43.m4567(applicationContext).f11004;
        checkBox15.setChecked(false);
        if (z2) {
            checkBox15.setVisibility(8);
            materialEditText = materialEditText15;
            str2 = m4505;
            imageView = imageView2;
        } else {
            ic0 ic0Var = new ic0(atomicBoolean, checkBox15, sb2, m4505, materialEditText15, imageView2);
            str2 = m4505;
            materialEditText = materialEditText15;
            imageView = imageView2;
            sb2 = sb2;
            checkBox15.setOnCheckedChangeListener(ic0Var);
        }
        materialEditText13.addTextChangedListener(new az0(materialEditText13, radioButton3, radioButton4, materialEditText8, materialEditText9, materialEditText10, materialEditText11, materialEditText12, textView5, materialEditText16, materialEditText17, checkBox4));
        materialEditText8.addTextChangedListener(new cz0(materialEditText13, radioButton3, radioButton4, materialEditText8, materialEditText9, materialEditText10, materialEditText11, materialEditText12, textView5, 0));
        materialEditText9.addTextChangedListener(new cz0(materialEditText13, radioButton3, radioButton4, materialEditText8, materialEditText9, materialEditText10, materialEditText11, materialEditText12, textView5, 1));
        materialEditText10.addTextChangedListener(new cz0(materialEditText13, radioButton3, radioButton4, materialEditText8, materialEditText9, materialEditText10, materialEditText11, materialEditText12, textView5, 2));
        materialEditText11.addTextChangedListener(new cz0(materialEditText13, radioButton3, radioButton4, materialEditText8, materialEditText9, materialEditText10, materialEditText11, materialEditText12, textView5, 3));
        materialEditText12.addTextChangedListener(new cz0(materialEditText13, radioButton3, radioButton4, materialEditText8, materialEditText9, materialEditText10, materialEditText11, materialEditText12, textView5, 4));
        MaterialEditText materialEditText18 = materialEditText;
        materialEditText16.addTextChangedListener(new lb0(materialEditText16, checkBox3, 2));
        materialEditText17.addTextChangedListener(new lb0(materialEditText17, checkBox3, 3));
        if (d43.m4567(applicationContext).m7925() && (d43.m4567(applicationContext).f11084 || d43.m4567(applicationContext).m7951(str2))) {
            checkBox10.setVisibility(0);
            checkBox10.setChecked(d43.m4567(applicationContext).m7951(str2));
            checkBox = checkBox3;
            materialEditText2 = materialEditText16;
            materialEditText4 = materialEditText12;
            materialEditText5 = materialEditText13;
            radioButton = radioButton3;
            radioButton2 = radioButton4;
            StringBuilder sb3 = sb2;
            seekBar = seekBar3;
            textView = textView6;
            materialBetterSpinner = materialBetterSpinner2;
            textView2 = textView7;
            str3 = str2;
            materialEditText3 = materialEditText17;
            materialEditText7 = materialEditText8;
            context = applicationContext;
            i3 = 1;
            textView3 = textView8;
            seekBar2 = seekBar4;
            dz0 dz0Var = new dz0(atomicBoolean, context, checkBox15, sb3, materialEditText18);
            checkBox15 = checkBox15;
            materialEditText6 = materialEditText18;
            checkBox10.setOnCheckedChangeListener(dz0Var);
        } else {
            checkBox = checkBox3;
            materialEditText2 = materialEditText16;
            materialEditText3 = materialEditText17;
            materialEditText4 = materialEditText12;
            materialEditText5 = materialEditText13;
            radioButton = radioButton3;
            radioButton2 = radioButton4;
            materialEditText6 = materialEditText18;
            seekBar = seekBar3;
            textView = textView6;
            materialBetterSpinner = materialBetterSpinner2;
            textView2 = textView7;
            str3 = str2;
            textView3 = textView8;
            materialEditText7 = materialEditText8;
            seekBar2 = seekBar4;
            context = applicationContext;
            i3 = 1;
        }
        imageView.setOnClickListener(new dc0(materialEditText6, myAppCompatActivity, str3, i3));
        rh1 rh1Var = new rh1(myAppCompatActivity, d43.m4567(context).m7854(null), new ArrayList(), i3);
        rh1Var.add(myAppCompatActivity.getString(R.string.agent_default));
        rh1Var.add(myAppCompatActivity.getString(R.string.agent_desktop));
        rh1Var.add(myAppCompatActivity.getString(R.string.agent_mobile));
        if (!d43.m4749(d43.m4567(context).f11091)) {
            rh1Var.add(myAppCompatActivity.getString(R.string.agent_custom));
        }
        materialBetterSpinner.setAdapter(rh1Var);
        materialBetterSpinner.setText((CharSequence) rh1Var.getItem(0));
        final StringBuilder sb4 = new StringBuilder();
        materialBetterSpinner.setOnItemClickListener(new h5(context, sb4));
        textView2.setText(Html.fromHtml(myAppCompatActivity.getString(R.string.no_of_parts, vs1.m9731(new StringBuilder("<b>"), d43.m4567(context).f11066, "</b>"))));
        try {
            seekBar.setOnSeekBarChangeListener(new tq2(textView2, myAppCompatActivity));
        } catch (Throwable unused) {
        }
        try {
            seekBar2.setOnSeekBarChangeListener(new ez0(textView, myAppCompatActivity, context));
        } catch (Throwable unused2) {
        }
        checkBox5.setChecked(d43.m4567(context).f11001);
        checkBox6.setChecked(d43.m4567(context).f11024);
        checkBox7.setChecked(d43.m4567(context).m7932());
        checkBox8.setChecked(false);
        seekBar2.setProgress(d43.m4602(d43.m4567(context).f11086, false));
        seekBar.setProgress(d43.m4567(context).f11066 - i3);
        final MaterialEditText materialEditText19 = materialEditText5;
        materialEditText19.setText(str);
        final CheckBox checkBox16 = checkBox15;
        final RadioButton radioButton5 = radioButton;
        final Context context2 = context;
        final RadioButton radioButton6 = radioButton2;
        final MaterialEditText materialEditText20 = materialEditText2;
        final MaterialEditText materialEditText21 = materialEditText4;
        final SeekBar seekBar5 = seekBar2;
        final TextView textView9 = textView3;
        final SeekBar seekBar6 = seekBar;
        final MaterialEditText materialEditText22 = materialEditText7;
        mi1 build = new ei1(myAppCompatActivity).cancelable(false).autoDismiss(false).title(myAppCompatActivity.getString(R.string.batch_download) + "!").customView(inflate, false).positiveText(myAppCompatActivity.getString(R.string.start)).negativeText(myAppCompatActivity.getString(R.string.action_cancel)).neutralText(myAppCompatActivity.getString(R.string.add)).onNegative(new jw0(12)).onPositive(new li1() { // from class: i.my0
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0280  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0350  */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v3 */
            /* JADX WARN: Type inference failed for: r1v4 */
            /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
            @Override // i.li1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                TextView textView10;
                String str4;
                int i4;
                TextView textView11;
                StringBuilder sb5;
                int i5;
                TextView textView12;
                String str5;
                View view;
                boolean z3;
                boolean z4;
                String str6;
                ry0 ry0Var;
                StringBuilder sb6;
                String string;
                TextView textView13 = textView9;
                MaterialEditText materialEditText23 = materialEditText19;
                MyAppCompatActivity myAppCompatActivity2 = myAppCompatActivity;
                MaterialEditText materialEditText24 = materialEditText6;
                RadioButton radioButton7 = radioButton5;
                MaterialEditText materialEditText25 = materialEditText14;
                CheckBox checkBox17 = checkBox11;
                CheckBox checkBox18 = checkBox12;
                CheckBox checkBox19 = checkBox13;
                CheckBox checkBox20 = checkBox5;
                CheckBox checkBox21 = checkBox6;
                CheckBox checkBox22 = checkBox7;
                CheckBox checkBox23 = checkBox8;
                SeekBar seekBar7 = seekBar6;
                SeekBar seekBar8 = seekBar5;
                StringBuilder sb7 = sb4;
                MaterialEditText materialEditText26 = materialEditText20;
                MaterialEditText materialEditText27 = materialEditText3;
                AtomicBoolean atomicBoolean3 = atomicBoolean2;
                CheckBox checkBox24 = checkBox;
                CheckBox checkBox25 = checkBox4;
                CheckBox checkBox26 = checkBox16;
                AtomicBoolean atomicBoolean4 = atomicBoolean;
                CheckBox checkBox27 = checkBox14;
                oc1 oc1Var2 = oc1Var;
                Context context3 = context2;
                try {
                    textView13.setText("");
                    textView13.setVisibility(8);
                    if (materialEditText23.getText().toString().trim().length() == 0) {
                        sb6 = new StringBuilder();
                        sb6.append(myAppCompatActivity2.getString(R.string.title_error));
                        sb6.append(": ");
                        string = myAppCompatActivity2.getString(R.string.err_no_download_link);
                    } else if (!materialEditText23.getText().toString().contains("*")) {
                        sb6 = new StringBuilder();
                        sb6.append(myAppCompatActivity2.getString(R.string.title_error));
                        sb6.append(": ");
                        string = myAppCompatActivity2.getString(R.string.err_wildcard_missing);
                    } else if (d43.m4749(d43.m4649(materialEditText24))) {
                        sb6 = new StringBuilder();
                        sb6.append(myAppCompatActivity2.getString(R.string.title_error));
                        sb6.append(": ");
                        string = myAppCompatActivity2.getString(R.string.err_no_download_location);
                    } else {
                        boolean isChecked = radioButton7.isChecked();
                        RadioButton radioButton8 = radioButton6;
                        if (isChecked || radioButton8.isChecked()) {
                            boolean isChecked2 = radioButton7.isChecked();
                            MaterialEditText materialEditText28 = materialEditText22;
                            MaterialEditText materialEditText29 = materialEditText9;
                            MaterialEditText materialEditText30 = materialEditText10;
                            MaterialEditText materialEditText31 = materialEditText11;
                            MaterialEditText materialEditText32 = materialEditText21;
                            try {
                                try {
                                    if (isChecked2) {
                                        if (materialEditText28.getText().length() == 0 || materialEditText29.getText().length() == 0 || materialEditText30.getText().length() == 0) {
                                            sb6 = new StringBuilder();
                                            sb6.append(myAppCompatActivity2.getString(R.string.title_error));
                                            sb6.append(": ");
                                            string = myAppCompatActivity2.getString(R.string.err_numbers_missing);
                                        }
                                    } else {
                                        if (!radioButton8.isChecked()) {
                                            z4 = false;
                                            str6 = ": ";
                                            String str7 = str6;
                                            textView10 = textView13;
                                            i4 = z4;
                                            str4 = str7;
                                            ry0Var = new ry0(materialEditText23, radioButton7, materialEditText28, materialEditText29, materialEditText30, radioButton8, materialEditText31, materialEditText32, myAppCompatActivity2, materialEditText25, materialEditText24, checkBox17, checkBox18, checkBox19, checkBox20, checkBox21, checkBox22, checkBox23, seekBar7, seekBar8, sb7, materialEditText26, materialEditText27, atomicBoolean3, checkBox24, checkBox25, checkBox26, atomicBoolean4, checkBox27, oc1Var2);
                                            if (checkBox20.isChecked() || d43.m4288(context3)) {
                                                ry0Var.run();
                                            } else {
                                                new ei1(myAppCompatActivity2).canceledOnTouchOutside(i4).content(Html.fromHtml(myAppCompatActivity2.getString(R.string.war_wifi_only_but_not_connected, "<b>" + myAppCompatActivity2.getString(R.string.wifi_only) + "</b>"))).positiveText(myAppCompatActivity2.getString(R.string.action_yes)).negativeText(myAppCompatActivity2.getString(R.string.action_no)).onPositive(new vb0(checkBox20, 1)).dismissListener(new k60(ry0Var, 3)).show();
                                            }
                                            mi1Var.dismiss();
                                            return;
                                        }
                                        try {
                                            if (materialEditText31.getText().toString().trim().length() == 0 || materialEditText32.getText().toString().trim().length() == 0) {
                                                textView13.setText(myAppCompatActivity2.getString(R.string.title_error) + ": " + myAppCompatActivity2.getString(R.string.err_letters_missing));
                                                z3 = false;
                                                try {
                                                    textView13.setVisibility(0);
                                                    return;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    textView10 = textView13;
                                                    str4 = ": ";
                                                    i4 = z3;
                                                    if (d43.m4749(th.getMessage())) {
                                                    }
                                                    sb5.append(myAppCompatActivity2.getString(i5));
                                                    str5 = sb5.toString();
                                                    textView12 = textView11;
                                                    textView12.setText(str5);
                                                    view = textView12;
                                                    view.setVisibility(i4);
                                                    return;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z3 = false;
                                        }
                                    }
                                    ry0Var = new ry0(materialEditText23, radioButton7, materialEditText28, materialEditText29, materialEditText30, radioButton8, materialEditText31, materialEditText32, myAppCompatActivity2, materialEditText25, materialEditText24, checkBox17, checkBox18, checkBox19, checkBox20, checkBox21, checkBox22, checkBox23, seekBar7, seekBar8, sb7, materialEditText26, materialEditText27, atomicBoolean3, checkBox24, checkBox25, checkBox26, atomicBoolean4, checkBox27, oc1Var2);
                                    if (checkBox20.isChecked()) {
                                    }
                                    ry0Var.run();
                                    mi1Var.dismiss();
                                    return;
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (d43.m4749(th.getMessage())) {
                                        String message = th.getMessage();
                                        Locale locale = Locale.ROOT;
                                        if (message.toLowerCase(locale).contains("permission denied")) {
                                            StringBuilder sb8 = new StringBuilder();
                                            sb8.append(myAppCompatActivity2.getString(R.string.title_error));
                                            sb8.append(str4);
                                            sb8.append(myAppCompatActivity2.getString(R.string.err_permission_denied));
                                            sb8.append(" (");
                                            sb8.append(myAppCompatActivity2.getString(R.string.tap_give_permission));
                                            sb8.append(")");
                                            TextView textView14 = textView10;
                                            textView14.setText(sb8);
                                            textView14.setTag(Integer.valueOf(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay));
                                            view = textView14;
                                            view.setVisibility(i4);
                                            return;
                                        }
                                        TextView textView15 = textView10;
                                        String str8 = str4;
                                        if (th.getMessage().toLowerCase(locale).contains("read-only file system") || th.getMessage().toLowerCase(locale).contains("read only file system") || th.getMessage().toLowerCase(locale).contains("readonly file system")) {
                                            sb5 = new StringBuilder();
                                            sb5.append(myAppCompatActivity2.getString(R.string.title_error));
                                            sb5.append(str8);
                                            i5 = R.string.err_read_only;
                                            textView11 = textView15;
                                        } else {
                                            if (!(th instanceof FileNotFoundException)) {
                                                str5 = myAppCompatActivity2.getString(R.string.title_error) + str8 + th.getMessage();
                                                textView12 = textView15;
                                                textView12.setText(str5);
                                                view = textView12;
                                                view.setVisibility(i4);
                                                return;
                                            }
                                            sb5 = new StringBuilder();
                                            sb5.append(myAppCompatActivity2.getString(R.string.title_error));
                                            sb5.append(str8);
                                            i5 = R.string.err_location_not_found;
                                            textView11 = textView15;
                                        }
                                    } else {
                                        textView11 = textView10;
                                        sb5 = new StringBuilder();
                                        sb5.append(myAppCompatActivity2.getString(R.string.title_error));
                                        sb5.append(str4);
                                        i5 = R.string.some_error_occurred;
                                    }
                                    sb5.append(myAppCompatActivity2.getString(i5));
                                    str5 = sb5.toString();
                                    textView12 = textView11;
                                    textView12.setText(str5);
                                    view = textView12;
                                    view.setVisibility(i4);
                                    return;
                                }
                                String str72 = str6;
                                textView10 = textView13;
                                i4 = z4;
                                str4 = str72;
                            } catch (Throwable th4) {
                                th = th4;
                                str4 = str6;
                                textView10 = textView13;
                                i4 = z4;
                            }
                            str6 = ": ";
                            z4 = false;
                        } else {
                            sb6 = new StringBuilder();
                            sb6.append(myAppCompatActivity2.getString(R.string.title_error));
                            sb6.append(": ");
                            string = myAppCompatActivity2.getString(R.string.err_no_wildcard);
                        }
                    }
                    sb6.append(string);
                    textView13.setText(sb6.toString());
                    textView13.setVisibility(0);
                } catch (Throwable th5) {
                    th = th5;
                    textView10 = textView13;
                    str4 = ": ";
                    i4 = 0;
                }
            }
        }).onNeutral(new li1() { // from class: i.ny0
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:62:0x03c4  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x048a  */
            /* JADX WARN: Type inference failed for: r31v0, types: [androidx.appcompat.widget.AppCompatEditText] */
            /* JADX WARN: Type inference failed for: r31v1 */
            /* JADX WARN: Type inference failed for: r31v2 */
            /* JADX WARN: Type inference failed for: r31v3 */
            /* JADX WARN: Type inference failed for: r31v4 */
            /* JADX WARN: Type inference failed for: r31v5 */
            /* JADX WARN: Type inference failed for: r31v6 */
            /* JADX WARN: Type inference failed for: r31v7 */
            @Override // i.li1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                TextView textView10;
                String str4;
                int i4;
                TextView textView11;
                StringBuilder sb5;
                int i5;
                String str5;
                int i6;
                MaterialEditText materialEditText23;
                CheckBox checkBox17;
                StringBuilder sb6;
                String string;
                TextView textView12 = textView9;
                MaterialEditText materialEditText24 = materialEditText19;
                MyAppCompatActivity myAppCompatActivity2 = myAppCompatActivity;
                MaterialEditText materialEditText25 = materialEditText6;
                RadioButton radioButton7 = radioButton5;
                MaterialEditText materialEditText26 = materialEditText14;
                CheckBox checkBox18 = checkBox11;
                CheckBox checkBox19 = checkBox12;
                CheckBox checkBox20 = checkBox13;
                CheckBox checkBox21 = checkBox5;
                CheckBox checkBox22 = checkBox6;
                CheckBox checkBox23 = checkBox7;
                CheckBox checkBox24 = checkBox8;
                SeekBar seekBar7 = seekBar6;
                SeekBar seekBar8 = seekBar5;
                StringBuilder sb7 = sb4;
                MaterialEditText materialEditText27 = materialEditText20;
                MaterialEditText materialEditText28 = materialEditText3;
                AtomicBoolean atomicBoolean3 = atomicBoolean2;
                CheckBox checkBox25 = checkBox;
                CheckBox checkBox26 = checkBox4;
                CheckBox checkBox27 = checkBox16;
                AtomicBoolean atomicBoolean4 = atomicBoolean;
                CheckBox checkBox28 = checkBox14;
                oc1 oc1Var2 = oc1Var;
                try {
                    textView12.setText("");
                    textView12.setVisibility(8);
                    if (materialEditText24.getText().toString().trim().length() == 0) {
                        sb6 = new StringBuilder();
                        sb6.append(myAppCompatActivity2.getString(R.string.title_error));
                        sb6.append(": ");
                        string = myAppCompatActivity2.getString(R.string.err_no_download_link);
                    } else if (!materialEditText24.getText().toString().contains("*")) {
                        sb6 = new StringBuilder();
                        sb6.append(myAppCompatActivity2.getString(R.string.title_error));
                        sb6.append(": ");
                        string = myAppCompatActivity2.getString(R.string.err_wildcard_missing);
                    } else if (d43.m4749(d43.m4649(materialEditText25))) {
                        sb6 = new StringBuilder();
                        sb6.append(myAppCompatActivity2.getString(R.string.title_error));
                        sb6.append(": ");
                        string = myAppCompatActivity2.getString(R.string.err_no_download_location);
                    } else {
                        boolean isChecked = radioButton7.isChecked();
                        RadioButton radioButton8 = radioButton6;
                        if (isChecked || radioButton8.isChecked()) {
                            boolean isChecked2 = radioButton7.isChecked();
                            ?? r31 = materialEditText22;
                            MaterialEditText materialEditText29 = materialEditText9;
                            MaterialEditText materialEditText30 = materialEditText10;
                            MaterialEditText materialEditText31 = materialEditText11;
                            MaterialEditText materialEditText32 = materialEditText21;
                            if (isChecked2) {
                                if (r31.getText().length() == 0 || materialEditText29.getText().length() == 0 || materialEditText30.getText().length() == 0) {
                                    sb6 = new StringBuilder();
                                    sb6.append(myAppCompatActivity2.getString(R.string.title_error));
                                    sb6.append(": ");
                                    string = myAppCompatActivity2.getString(R.string.err_numbers_missing);
                                }
                            } else if (radioButton8.isChecked()) {
                                try {
                                    if (materialEditText31.getText().toString().trim().length() == 0 || materialEditText32.getText().toString().trim().length() == 0) {
                                        StringBuilder sb8 = new StringBuilder();
                                        i6 = R.string.title_error;
                                        try {
                                            sb8.append(myAppCompatActivity2.getString(R.string.title_error));
                                            sb8.append(": ");
                                            sb8.append(myAppCompatActivity2.getString(R.string.err_letters_missing));
                                            textView12.setText(sb8.toString());
                                            textView12.setVisibility(0);
                                            return;
                                        } catch (Throwable th) {
                                            th = th;
                                            textView10 = textView12;
                                            i4 = i6;
                                            str4 = ": ";
                                            if (d43.m4749(th.getMessage())) {
                                                textView11 = textView10;
                                                sb5 = new StringBuilder();
                                                sb5.append(myAppCompatActivity2.getString(i4));
                                                sb5.append(str4);
                                                i5 = R.string.some_error_occurred;
                                            } else {
                                                String message = th.getMessage();
                                                Locale locale = Locale.ROOT;
                                                if (message.toLowerCase(locale).contains("permission denied")) {
                                                    StringBuilder sb9 = new StringBuilder();
                                                    sb9.append(myAppCompatActivity2.getString(i4));
                                                    sb9.append(str4);
                                                    sb9.append(myAppCompatActivity2.getString(R.string.err_permission_denied));
                                                    sb9.append(" (");
                                                    sb9.append(myAppCompatActivity2.getString(R.string.tap_give_permission));
                                                    sb9.append(")");
                                                    textView11 = textView10;
                                                    textView11.setText(sb9);
                                                    textView11.setTag(Integer.valueOf(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay));
                                                    textView11.setVisibility(0);
                                                    return;
                                                }
                                                textView11 = textView10;
                                                if (th.getMessage().toLowerCase(locale).contains("read-only file system") || th.getMessage().toLowerCase(locale).contains("read only file system") || th.getMessage().toLowerCase(locale).contains("readonly file system")) {
                                                    sb5 = new StringBuilder();
                                                    sb5.append(myAppCompatActivity2.getString(i4));
                                                    sb5.append(str4);
                                                    i5 = R.string.err_read_only;
                                                } else {
                                                    if (!(th instanceof FileNotFoundException)) {
                                                        str5 = myAppCompatActivity2.getString(i4) + str4 + th.getMessage();
                                                        textView11.setText(str5);
                                                        textView11.setVisibility(0);
                                                        return;
                                                    }
                                                    sb5 = new StringBuilder();
                                                    sb5.append(myAppCompatActivity2.getString(i4));
                                                    sb5.append(str4);
                                                    i5 = R.string.err_location_not_found;
                                                }
                                            }
                                            sb5.append(myAppCompatActivity2.getString(i5));
                                            str5 = sb5.toString();
                                            textView11.setText(str5);
                                            textView11.setVisibility(0);
                                            return;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    i6 = R.string.title_error;
                                }
                            }
                            try {
                                String trim = materialEditText24.getText().toString().trim();
                                ArrayList arrayList = new ArrayList();
                                try {
                                    if (radioButton7.isChecked()) {
                                        try {
                                            if (r31.getText().length() <= 0 || materialEditText29.getText().length() <= 0 || materialEditText30.getText().length() <= 0) {
                                                r31 = myAppCompatActivity2;
                                                materialEditText23 = materialEditText26;
                                                checkBox17 = checkBox18;
                                            } else {
                                                Editable text = r31.getText();
                                                r31 = myAppCompatActivity2;
                                                BigInteger bigInteger = new BigInteger(text.toString());
                                                materialEditText23 = materialEditText26;
                                                BigInteger bigInteger2 = new BigInteger(materialEditText29.getText().toString());
                                                checkBox17 = checkBox18;
                                                BigInteger bigInteger3 = new BigInteger(materialEditText30.getText().toString());
                                                BigInteger bigInteger4 = BigInteger.ZERO;
                                                if (bigInteger.compareTo(bigInteger4) >= 0 && bigInteger2.compareTo(bigInteger4) >= 0 && bigInteger3.compareTo(bigInteger4) > 0) {
                                                    if (bigInteger.compareTo(bigInteger2) > 0) {
                                                        bigInteger2 = bigInteger;
                                                        bigInteger = bigInteger2;
                                                    }
                                                    while (bigInteger.compareTo(bigInteger2) <= 0) {
                                                        arrayList.add(trim.replace("*", String.format("%0" + bigInteger3 + "d", bigInteger)));
                                                        bigInteger = bigInteger.add(BigInteger.ONE);
                                                        bigInteger2 = bigInteger2;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r31 = myAppCompatActivity2;
                                            textView10 = textView12;
                                            str4 = ": ";
                                            i4 = R.string.title_error;
                                            myAppCompatActivity2 = r31;
                                            if (d43.m4749(th.getMessage())) {
                                            }
                                            sb5.append(myAppCompatActivity2.getString(i5));
                                            str5 = sb5.toString();
                                            textView11.setText(str5);
                                            textView11.setVisibility(0);
                                            return;
                                        }
                                    } else {
                                        r31 = myAppCompatActivity2;
                                        materialEditText23 = materialEditText26;
                                        checkBox17 = checkBox18;
                                        if (radioButton8.isChecked() && materialEditText31.getText().toString().trim().length() > 0 && materialEditText32.getText().toString().trim().length() > 0) {
                                            char charAt = materialEditText31.getText().toString().trim().charAt(0);
                                            char charAt2 = materialEditText32.getText().toString().trim().charAt(0);
                                            int i7 = charAt;
                                            if (charAt > charAt2) {
                                                charAt2 = charAt;
                                                i7 = charAt2;
                                            }
                                            while (i7 <= charAt2) {
                                                StringBuilder sb10 = new StringBuilder();
                                                sb10.append((char) i7);
                                                arrayList.add(trim.replace("*", sb10.toString()));
                                                i7++;
                                            }
                                        }
                                    }
                                    String trim2 = materialEditText23.getText().toString().trim();
                                    String trim3 = materialEditText25.getText().toString().trim();
                                    boolean isChecked3 = checkBox17.isChecked();
                                    boolean isChecked4 = checkBox19.isChecked();
                                    boolean isChecked5 = checkBox20.isChecked();
                                    boolean isChecked6 = checkBox21.isChecked();
                                    boolean isChecked7 = checkBox22.isChecked();
                                    boolean isChecked8 = checkBox23.isChecked();
                                    boolean isChecked9 = checkBox24.isChecked();
                                    int progress = seekBar7.getProgress() + 1;
                                    int m4617 = d43.m4617(seekBar8.getProgress(), false);
                                    String sb11 = sb7.toString();
                                    String trim4 = materialEditText27.getText().toString().trim();
                                    String trim5 = materialEditText28.getText().toString().trim();
                                    boolean z3 = atomicBoolean3.get() && checkBox25.isChecked();
                                    boolean isChecked10 = checkBox26.isChecked();
                                    boolean isChecked11 = checkBox27.isChecked();
                                    boolean z4 = atomicBoolean4.get();
                                    boolean m2625 = checkBox28.m2625();
                                    textView10 = textView12;
                                    i4 = R.string.title_error;
                                    str4 = ": ";
                                    myAppCompatActivity2 = r31;
                                    try {
                                        new ug(myAppCompatActivity2, arrayList, trim2, trim3, isChecked3, isChecked4, isChecked5, isChecked6, isChecked7, isChecked8, isChecked9, false, progress, m4617, sb11, trim4, trim5, z3, isChecked10, isChecked11, z4, m2625, oc1Var2).execute();
                                        arrayList.clear();
                                        mi1Var.dismiss();
                                        return;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        if (d43.m4749(th.getMessage())) {
                                        }
                                        sb5.append(myAppCompatActivity2.getString(i5));
                                        str5 = sb5.toString();
                                        textView11.setText(str5);
                                        textView11.setVisibility(0);
                                        return;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                textView10 = textView12;
                                str4 = ": ";
                                i4 = R.string.title_error;
                            }
                        } else {
                            sb6 = new StringBuilder();
                            sb6.append(myAppCompatActivity2.getString(R.string.title_error));
                            sb6.append(": ");
                            string = myAppCompatActivity2.getString(R.string.err_no_wildcard);
                        }
                    }
                    sb6.append(string);
                    textView12.setText(sb6.toString());
                    textView12.setVisibility(0);
                } catch (Throwable th7) {
                    th = th7;
                    textView10 = textView12;
                    str4 = ": ";
                    i4 = R.string.title_error;
                }
            }
        }).build();
        if (iVar != null) {
            build.setOnDismissListener(iVar);
        }
        build.f9646 = new u4(3, inflate, build);
        build.show();
        return materialEditText6;
    }

    /* renamed from: ۦ۟ۧ, reason: contains not printable characters */
    public static void m9074(c01 c01Var, View view) {
        View findViewById = view.findViewById(R.id.storage_info);
        if (findViewById != null) {
            findViewById.setOnClickListener(new n2(c01Var, 8));
        }
    }

    /* renamed from: ۦ۟ۨ, reason: contains not printable characters */
    public static void m9075(Activity activity, String str, String str2, String str3) {
        if (activity == null || TextUtils.isEmpty(str)) {
            return;
        }
        p7.m8078().m8117(new xd(activity, str, str2, str3, 15));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:4|(1:6)(1:177)|7|(1:9)|10|11|12|(1:14)(5:(4:162|(1:164)(2:171|(1:173))|(1:170)(1:168)|169)|174|(1:166)|170|169)|(23:16|(1:18)(2:157|(1:159))|19|21|(1:23)(1:155)|24|26|27|(15:29|(1:31)(2:150|(1:152))|32|33|(9:35|36|37|38|(5:40|(2:42|(1:44))(2:82|(2:84|(1:86))(1:87))|45|(4:47|(5:51|52|(1:54)(1:(1:65)(1:(1:67)(2:68|(1:70)(1:71))))|(2:56|(1:58)(2:59|(1:61)(1:62)))|50)|49|50)|(1:79))|88|45|(0)|(1:79))|92|93|(5:(4:96|(1:98)(2:107|(1:109))|(1:106)(1:103)|104)|110|(1:101)|106|104)|(2:145|146)|112|(1:(5:115|(1:117)(2:139|(1:141)(1:142))|118|(2:120|(1:122)(1:137))|138)(1:143))(1:144)|123|(1:125)|126|(2:128|135)(1:136))|153|32|33|(0)|92|93|(0)|(0)|112|(0)(0)|123|(0)|126|(0)(0))|160|19|21|(0)(0)|24|26|27|(0)|153|32|33|(0)|92|93|(0)|(0)|112|(0)(0)|123|(0)|126|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01ca, code lost:
    
        r15 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01cb, code lost:
    
        r15.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x017a, code lost:
    
        if (r5.getUseragent() == 1) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0223 A[Catch: all -> 0x0230, TryCatch #0 {all -> 0x0230, blocks: (B:146:0x01d0, B:112:0x01d8, B:115:0x01e0, B:118:0x01f6, B:120:0x01fc, B:123:0x021d, B:125:0x0223, B:126:0x0226, B:128:0x022c, B:137:0x0205, B:139:0x01e8, B:142:0x01f0, B:143:0x020f), top: B:145:0x01d0, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x022c A[Catch: all -> 0x0230, TRY_LEAVE, TryCatch #0 {all -> 0x0230, blocks: (B:146:0x01d0, B:112:0x01d8, B:115:0x01e0, B:118:0x01f6, B:120:0x01fc, B:123:0x021d, B:125:0x0223, B:126:0x0226, B:128:0x022c, B:137:0x0205, B:139:0x01e8, B:142:0x01f0, B:143:0x020f), top: B:145:0x01d0, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x008a A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #6 {all -> 0x0096, blocks: (B:23:0x0086, B:155:0x008a), top: B:21:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086 A[Catch: all -> 0x0096, TRY_ENTER, TryCatch #6 {all -> 0x0096, blocks: (B:23:0x0086, B:155:0x008a), top: B:21:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7 A[Catch: all -> 0x00bd, TryCatch #8 {all -> 0x00bd, blocks: (B:27:0x0096, B:29:0x00a7, B:32:0x00b9, B:150:0x00af, B:153:0x00b7), top: B:26:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010c A[Catch: all -> 0x0195, TRY_LEAVE, TryCatch #4 {all -> 0x0195, blocks: (B:36:0x00c1, B:45:0x0106, B:47:0x010c, B:77:0x018b, B:79:0x0191, B:90:0x0102, B:38:0x00cd, B:40:0x00d7, B:42:0x00e1, B:44:0x00e7, B:82:0x00ec, B:84:0x00f2, B:86:0x00f8), top: B:35:0x00c1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0105 -> B:45:0x0106). Please report as a decompilation issue!!! */
    /* renamed from: ۦ۟۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m9076(LightningView lightningView, String str, boolean z) {
        Boolean bool;
        boolean z2;
        int i2;
        String defaultUserAgent;
        String m4516;
        WebsiteSettingsInfo m4679;
        boolean z3;
        boolean z4;
        boolean z5;
        try {
            EWebView webView = lightningView.getWebView();
            if (webView == null) {
                return;
            }
            boolean m3571 = ay2.m3571(str);
            WebSettings settings = webView.getSettings();
            Context context = webView.getContext();
            boolean z6 = true;
            WebsiteSettingsInfo m46792 = d43.m4679(str, true);
            int textZoom = m46792 != null ? m46792.getTextZoom() : -2;
            if (textZoom < -1) {
                textZoom = d43.m4567(context).m7912();
            }
            lightningView.setTextZoom(textZoom);
            try {
                if (m3571) {
                    settings.setJavaScriptEnabled(true);
                } else {
                    if (m46792 != null) {
                        if (m46792.getJavascript() == 1) {
                            z4 = true;
                        } else if (m46792.getJavascript() == 0) {
                            z4 = false;
                        }
                        settings.setJavaScriptEnabled((z4 || d43.m4567(context).m7927(d43.m4567(context).f11258)) ? false : true);
                    }
                    z4 = d43.m4567(context).f11211;
                    settings.setJavaScriptEnabled((z4 || d43.m4567(context).m7927(d43.m4567(context).f11258)) ? false : true);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (m46792 != null) {
                if (m46792.getOpenNewWindow() == 1) {
                    z5 = true;
                } else if (m46792.getOpenNewWindow() == 0) {
                    z5 = false;
                }
                settings.setSupportMultipleWindows(z5);
                if (m3571) {
                    settings.setLoadsImagesAutomatically(!d43.m4567(context).m7840(str, true));
                } else {
                    settings.setLoadsImagesAutomatically(true);
                }
                CookieManager cookieManager = CookieManager.getInstance();
                ox0 m4567 = d43.m4567(context);
                m4567.getClass();
                m4679 = d43.m4679(str, true);
                if (m4679 != null) {
                    if (m4679.getBlockThirdPartyCookiesEnabled() == 1) {
                        z3 = true;
                    } else if (m4679.getBlockThirdPartyCookiesEnabled() == 0) {
                        z3 = false;
                    }
                    cookieManager.setAcceptThirdPartyCookies(webView, !z3);
                    bool = null;
                    if (z) {
                        try {
                            String userAgentString = settings.getUserAgentString();
                            Context context2 = webView.getContext();
                            String webViewUserAgent = lightningView.getWebViewUserAgent();
                            try {
                                m4516 = d43.m4516(str);
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            if (!TextUtils.isEmpty(m4516)) {
                                String str2 = (String) d43.f4155.get(m4516);
                                if (str2 == null) {
                                    if (d43.m4231(str, m4516)) {
                                        webViewUserAgent = d43.m4525(context2);
                                    }
                                } else if (str2.length() != 0) {
                                    webViewUserAgent = str2;
                                } else if (TextUtils.isEmpty(webViewUserAgent)) {
                                    webViewUserAgent = d43.m4524(context2, "");
                                }
                                if (TextUtils.isEmpty(webViewUserAgent)) {
                                    boolean isDesktopMode = lightningView.isDesktopMode(str, true);
                                    Boolean valueOf = Boolean.valueOf(isDesktopMode);
                                    if (!isDesktopMode) {
                                        try {
                                            int i3 = d43.m4567(context).f11227;
                                            defaultUserAgent = i3 == 1 ? lightningView.getDefaultUserAgent() : i3 == 2 ? d43.m4525(context) : i3 == 3 ? d43.m4573(context) : i3 == 4 ? d43.m4567(context).m7936(null, lightningView.getDefaultUserAgent(), false) : d43.m4429(lightningView.getUserAgentString(), lightningView.getDefaultUserAgent());
                                            if (m46792 != null) {
                                                if (m46792.getUseragent() == 3) {
                                                    defaultUserAgent = d43.m4429(m46792.getUseragentText(), defaultUserAgent);
                                                } else if (m46792.getUseragent() == 2) {
                                                    defaultUserAgent = d43.m4573(context);
                                                }
                                            }
                                            webViewUserAgent = defaultUserAgent;
                                            bool = valueOf;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bool = valueOf;
                                            th.printStackTrace();
                                            if (m9014("FORCE_DARK")) {
                                            }
                                            if (bool == null) {
                                            }
                                            if (bool.booleanValue()) {
                                            }
                                            if (settings.getUseWideViewPort() != z6) {
                                            }
                                            if (settings.getLoadWithOverviewMode() != z2) {
                                            }
                                        }
                                    }
                                    defaultUserAgent = d43.m4525(context);
                                    webViewUserAgent = defaultUserAgent;
                                    bool = valueOf;
                                }
                                if (webViewUserAgent != null && (userAgentString == null || !userAgentString.equals(webViewUserAgent))) {
                                    lightningView.setWebViewUserAgentString(settings, str, webViewUserAgent, false);
                                }
                            }
                            webViewUserAgent = null;
                            if (TextUtils.isEmpty(webViewUserAgent)) {
                            }
                            if (webViewUserAgent != null) {
                                lightningView.setWebViewUserAgentString(settings, str, webViewUserAgent, false);
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            th.printStackTrace();
                            if (m9014("FORCE_DARK")) {
                            }
                            if (bool == null) {
                            }
                            if (bool.booleanValue()) {
                            }
                            if (settings.getUseWideViewPort() != z6) {
                            }
                            if (settings.getLoadWithOverviewMode() != z2) {
                            }
                        }
                    }
                    if (m9014("FORCE_DARK")) {
                        if (m46792 != null) {
                            if (m46792.getDarkMode() == 1) {
                                i2 = 1;
                            } else if (m46792.getDarkMode() == 0) {
                                i2 = 2;
                            }
                            m8932(webView, i2 != 1 || (i2 != 2 && d43.m4716(context)));
                        }
                        i2 = d43.m4567(context).f11208;
                        m8932(webView, i2 != 1 || (i2 != 2 && d43.m4716(context)));
                    }
                    if (bool == null) {
                        try {
                            bool = Boolean.valueOf(lightningView.isDesktopMode(str, true));
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                            return;
                        }
                    }
                    if (bool.booleanValue()) {
                        z2 = true;
                    } else if (m46792 != null) {
                        boolean z7 = m46792.getUseWideViewportEnabled() == 1 ? true : m46792.getUseWideViewportEnabled() == 0 ? false : d43.m4567(context).f11226;
                        if (m46792.getOverviewModeEnabled() != 1) {
                            if (m46792.getOverviewModeEnabled() == 0) {
                                z6 = z7;
                                z2 = false;
                            } else {
                                z6 = d43.m4567(context).f11201;
                            }
                        }
                        boolean z8 = z6;
                        z6 = z7;
                        z2 = z8;
                    } else {
                        z6 = d43.m4567(context).f11226;
                        z2 = d43.m4567(context).f11201;
                    }
                    if (settings.getUseWideViewPort() != z6) {
                        settings.setUseWideViewPort(z6);
                    }
                    if (settings.getLoadWithOverviewMode() != z2) {
                        settings.setLoadWithOverviewMode(z2);
                        return;
                    }
                    return;
                }
                z3 = m4567.f11223;
                cookieManager.setAcceptThirdPartyCookies(webView, !z3);
                bool = null;
                if (z) {
                }
                if (m9014("FORCE_DARK")) {
                }
                if (bool == null) {
                }
                if (bool.booleanValue()) {
                }
                if (settings.getUseWideViewPort() != z6) {
                }
                if (settings.getLoadWithOverviewMode() != z2) {
                }
            }
            z5 = d43.m4567(context).f11136;
            settings.setSupportMultipleWindows(z5);
            if (m3571) {
            }
            CookieManager cookieManager2 = CookieManager.getInstance();
            ox0 m45672 = d43.m4567(context);
            m45672.getClass();
            m4679 = d43.m4679(str, true);
            if (m4679 != null) {
            }
            z3 = m45672.f11223;
            cookieManager2.setAcceptThirdPartyCookies(webView, !z3);
            bool = null;
            if (z) {
            }
            if (m9014("FORCE_DARK")) {
            }
            if (bool == null) {
            }
            if (bool.booleanValue()) {
            }
            if (settings.getUseWideViewPort() != z6) {
            }
            if (settings.getLoadWithOverviewMode() != z2) {
            }
        } catch (Throwable th6) {
            th6.printStackTrace();
        }
    }

    /* renamed from: ۦ۟۬, reason: contains not printable characters */
    public static void m9077(WebSettings webSettings, boolean z) {
        if (m9014("ALGORITHMIC_DARKENING")) {
            if (ga3.f6051.mo5105()) {
                z93.m10344(webSettings).mo3395(z);
                return;
            }
        } else {
            if (!m9014("FORCE_DARK")) {
                return;
            }
            int i2 = z ? 2 : 0;
            l7 l7Var = ga3.f6056;
            if (l7Var.mo5106()) {
                n7.m7469(webSettings, i2);
                return;
            } else if (l7Var.mo5105()) {
                z93.m10344(webSettings).mo3393(i2);
                return;
            }
        }
        throw ga3.m5497();
    }

    /* renamed from: ۦ۠ۖ, reason: contains not printable characters */
    public static void m9078(Activity activity, View view, final Integer num, final Integer num2, boolean z) {
        Window window = activity.getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        if (Build.VERSION.SDK_INT >= 35) {
            window.getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: i.oy0
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return rz0.m8950(num, num2, view2, windowInsets);
                }
            });
        } else {
            if (num != null) {
                window.setStatusBarColor(num.intValue());
            }
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        if (!z || num == null || num.intValue() == 0) {
            return;
        }
        m9081(activity, view, d43.m4712(num.intValue(), true));
    }

    /* renamed from: ۦ۠ۗ, reason: contains not printable characters */
    public static void m9079(Activity activity, TextView textView, Editable editable) {
        if (activity == null || textView == null) {
            return;
        }
        try {
            if (d43.m4747(editable)) {
                textView.setText(activity.getString(R.string.download_1));
            } else {
                textView.setText(activity.getString(R.string.download_1));
                new d60(3, activity, editable, textView).execute();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦ۠ۘ, reason: contains not printable characters */
    public static void m9080(ETextView eTextView, ETextView eTextView2, SslCertificate sslCertificate, String str) {
        ETextView eTextView3;
        int i2;
        X509Certificate x509Certificate;
        nk nkVar = null;
        try {
            x509Certificate = sslCertificate.getX509Certificate();
        } catch (Throwable unused) {
        }
        if (x509Certificate != null) {
            StringPair m8984 = m8984(str, x509Certificate);
            if (!TextUtils.isEmpty(m8984.getKey())) {
                Context context = eTextView2.getContext();
                eTextView.setText(context.getString(R.string.x_fingerprint, str));
                eTextView2.setText(m8984.getKey());
                i2 = 0;
                if (!"-".equals(m8984.getKey())) {
                    eTextView3 = eTextView2;
                    try {
                        nkVar = new nk(context, eTextView3, str, m8984, 6);
                    } catch (Throwable unused2) {
                    }
                    eTextView3.setOnClickListener(nkVar);
                    eTextView.setVisibility(i2);
                    eTextView3.setVisibility(i2);
                }
                eTextView3 = eTextView2;
                eTextView3.setOnClickListener(nkVar);
                eTextView.setVisibility(i2);
                eTextView3.setVisibility(i2);
            }
        }
        eTextView3 = eTextView2;
        i2 = 8;
        eTextView3.setOnClickListener(nkVar);
        eTextView.setVisibility(i2);
        eTextView3.setVisibility(i2);
    }

    /* renamed from: ۦ۠ۙ, reason: contains not printable characters */
    public static void m9081(Activity activity, View view, boolean z) {
        if (view == null) {
            view = activity.findViewById(android.R.id.content);
        }
        if (view != null) {
            Window window = activity != null ? activity.getWindow() : null;
            if (window != null) {
                ed1 ed1Var = new ed1(window.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                (i2 >= 35 ? new dc3(window, ed1Var) : i2 >= 30 ? new dc3(window, ed1Var) : new bc3(window, ed1Var)).mo3737(!z);
                try {
                    Class<?> cls = window.getClass();
                    Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                    Field field = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE");
                    if (field != null) {
                        int i3 = field.getInt(cls2);
                        Class cls3 = Integer.TYPE;
                        cls.getMethod("setExtraFlags", cls3, cls3).invoke(window, Integer.valueOf(z ? i3 : 0), Integer.valueOf(i3));
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: ۦۡۖ, reason: contains not printable characters */
    public static void m9082(Context context, Intent intent) {
        try {
            try {
                context.startService(intent);
            } catch (Throwable unused) {
                context.startForegroundService(intent);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ۦۡۙ, reason: contains not printable characters */
    public static boolean m9083(Context context, Class cls, boolean z) {
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, (Class<?>) cls);
        int i2 = 2 >>> (z ? 1 : 0);
        if (packageManager.getComponentEnabledSetting(componentName) == i2) {
            return false;
        }
        packageManager.setComponentEnabledSetting(componentName, i2, 1);
        return true;
    }

    /* renamed from: ۦۤۧۗ, reason: contains not printable characters */
    public static void m9084(Context context, int i2) {
        int i3;
        switch (i2) {
            case R.id.custom /* 2131362405 */:
                i3 = 7;
                break;
            case R.id.date_asc /* 2131362425 */:
                i3 = 2;
                break;
            case R.id.date_desc /* 2131362428 */:
                i3 = 1;
                break;
            case R.id.name_asc /* 2131363026 */:
                i3 = 4;
                break;
            case R.id.name_desc /* 2131363027 */:
                i3 = 3;
                break;
            case R.id.size_asc /* 2131363371 */:
                i3 = 6;
                break;
            case R.id.size_desc /* 2131363372 */:
                i3 = 5;
                break;
            default:
                i3 = -1;
                break;
        }
        ox0 m4567 = d43.m4567(context);
        m4567.f10984 = i3;
        d43.m4566(d43.f4112).m7594(m4567.f10984, "idm_sort_id");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r7 != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        r6 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0048, code lost:
    
        if (r6.getDarkMode() == 0) goto L26;
     */
    /* renamed from: ۦۥۖۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m9085(WebView webView, String str, boolean z, boolean z2) {
        int i2;
        boolean z3;
        try {
            if (!m9014("FORCE_DARK")) {
                return false;
            }
            if (z) {
                ox0 m4567 = d43.m4567(webView.getContext());
                m4567.getClass();
                WebsiteSettingsInfo m4679 = d43.m4679(str, true);
                if (m4679 != null) {
                    if (m4679.getDisableDarkModeInPreviewDialog() == 1) {
                        z3 = true;
                    } else if (m4679.getDisableDarkModeInPreviewDialog() == 0) {
                        z3 = false;
                    }
                }
                z3 = m4567.f11383;
            }
            WebsiteSettingsInfo m46792 = z2 ? d43.m4679(str, true) : null;
            if (m46792 != null) {
                if (m46792.getDarkMode() == 1) {
                    i2 = 1;
                    if (i2 != 1 || (i2 != 2 && d43.m4716(webView.getContext()))) {
                        m8932(webView, true);
                        return true;
                    }
                    m8932(webView, false);
                    return false;
                }
            }
            i2 = d43.m4567(webView.getContext()).f11208;
            if (i2 != 1) {
            }
            m8932(webView, true);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: ۦۥۗۗ, reason: contains not printable characters */
    public static void m9086(Context context, Object obj) {
        try {
            p7.m8078().m8117(new ja0(11, context, obj));
        } catch (Throwable unused) {
        }
    }
}
