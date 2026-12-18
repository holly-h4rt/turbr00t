package i;

import acr.browser.lightning.view.Barcode;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.LightningWebClient;
import acr.browser.lightning.view.WebKitFlavorCompat;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LruCache;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.google.firebase.messaging.Constants;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.userscript.Resource;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.UserScriptLog;
import idm.internet.download.manager.userscript.activities.UserscriptNotificationActivity;
import j$.util.DesugarTimeZone;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.R;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lz2 implements q01 {

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static rr1 f9220;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static nm f9225;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f9234;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public String f9235;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public volatile boolean f9236;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public mi1 f9239;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ed1 f9241;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ed1 f9242;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public volatile EWebView f9245;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public yy2 f9247;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Context f9252;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final SharedPreferences f9253;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final LightningView f9254;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final NotificationManager f9255;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public String f9262;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public dz2 f9263;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public String f9264;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public dz2 f9267;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public volatile boolean f9269;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public SharedPreferences.Editor f9271;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static final Object f9221 = new Object();

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static final LruCache f9222 = new LruCache(8);

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static final fc2 f9223 = new fc2(12);

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static final ExecutorService f9224 = Executors.newFixedThreadPool(20);

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static final ThreadPoolExecutor f9216 = new ThreadPoolExecutor(2, 2, 0, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(32));

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static final Handler f9214 = new Handler(Looper.getMainLooper());

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static final ReentrantLock f9215 = new ReentrantLock();

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static final ScheduledExecutorService f9218 = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static final Set f9219 = Collections.singleton("*");

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static final Set f9217 = Collections.singleton("document-start");

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static final Set f9212 = Collections.unmodifiableSet(new HashSet(Arrays.asList("document-body", "document-end", "document-idle")));

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static final ConcurrentHashMap f9213 = new ConcurrentHashMap();

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static final ci0 f9210 = new ci0(16, 0.75f, true, 2);

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static final ConcurrentHashMap f9211 = new ConcurrentHashMap();

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static final AtomicInteger f9232 = new AtomicInteger(0);

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static final Set f9233 = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public static final AtomicInteger f9228 = new AtomicInteger(11111);

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static final AtomicInteger f9229 = new AtomicInteger(99999999);

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static final AtomicBoolean f9227 = new AtomicBoolean(false);

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static final bz0 f9230 = new bz0(1 == true ? 1 : 0);

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static final HashSet f9231 = new HashSet(Arrays.asList("no-referrer", "no-referrer-when-downgrade", "same-origin", "origin", "strict-origin", "origin-when-cross-origin", "strict-origin-when-cross-origin", "unsafe-url"));

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public static final fc2 f9226 = new fc2(13);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f9251 = "IWRRSID_" + UUID.randomUUID();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public volatile boolean f9250 = false;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ConcurrentHashMap f9243 = new ConcurrentHashMap();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ConcurrentHashMap f9244 = new ConcurrentHashMap();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Set f9248 = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final LinkedHashMap f9249 = new LinkedHashMap();

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final ConcurrentHashMap f9246 = new ConcurrentHashMap();

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final AtomicLong f9240 = new AtomicLong(-1);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ConcurrentHashMap f9237 = new ConcurrentHashMap();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f9238 = new Object();

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f9270 = 0;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f9268 = -1;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final ConcurrentHashMap f9265 = new ConcurrentHashMap();
    public final ConcurrentHashMap O = new ConcurrentHashMap();

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final Set f9266 = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final Set f9258 = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final Set f9259 = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final ConcurrentHashMap f9256 = new ConcurrentHashMap();

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final ConcurrentHashMap f9257 = new ConcurrentHashMap();

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final AtomicInteger f9260 = new AtomicInteger();

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final ConcurrentHashMap f9261 = new ConcurrentHashMap();

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final ConcurrentHashMap f9272 = new ConcurrentHashMap();

    public lz2(Context context, EWebView eWebView, LightningView lightningView) {
        this.f9252 = context;
        this.f9245 = eWebView;
        this.f9254 = lightningView;
        f9233.add(this);
        this.f9253 = k13.m6389(context).f8113;
        this.f9255 = (NotificationManager) context.getSystemService("notification");
        m7140();
        try {
            AtomicBoolean atomicBoolean = f9227;
            synchronized (atomicBoolean) {
                if (!atomicBoolean.get()) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("idmp.userscript.notification.CLICK");
                    intentFilter.addAction("idmp.userscript.notification.DISMISS");
                    intentFilter.addAction("com.turbr00t.idm:action_userscript_download_event");
                    ContextCompat.registerReceiver(context.getApplicationContext(), f9230, intentFilter, 4);
                    atomicBoolean.set(true);
                }
            }
        } catch (RuntimeException unused) {
        }
    }

    public static void O(bz2 bz2Var) {
        if (bz2Var != null) {
            bz2Var.m3873();
            if (bz2Var.f3508 != null) {
                ci0 ci0Var = f9210;
                synchronized (ci0Var) {
                    jz2 jz2Var = (jz2) ci0Var.get(bz2Var.f3508);
                    if (jz2Var != null && jz2Var.f8068 == bz2Var) {
                        ci0Var.remove(bz2Var.f3508);
                    }
                }
            }
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static void m7049(Map map, z42 z42Var, String str) {
        String str2;
        Set set;
        em emVar = new em(1, (byte) 0);
        if (map != null) {
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry != null && "Connection".equalsIgnoreCase((String) entry.getKey())) {
                        str2 = (String) entry.getValue();
                        break;
                    }
                }
            }
            str2 = null;
            if (TextUtils.isEmpty(str2)) {
                set = Collections.EMPTY_SET;
            } else {
                HashSet hashSet = new HashSet();
                for (String str3 : str2.split(",")) {
                    String trim = str3.trim();
                    if (!TextUtils.isEmpty(trim)) {
                        hashSet.add(trim.toLowerCase(Locale.ROOT));
                    }
                }
                set = hashSet;
            }
            for (Map.Entry entry2 : map.entrySet()) {
                if (entry2 == null || TextUtils.isEmpty((CharSequence) entry2.getKey()) || entry2.getValue() == null) {
                    jk.m6316("Invalid WebView request header");
                    return;
                } else if (!m7085((String) entry2.getKey()) && !set.contains(((String) entry2.getKey()).toLowerCase(Locale.ROOT))) {
                    emVar.m5168((String) entry2.getKey(), (String) entry2.getValue());
                    z42Var.m10306((String) entry2.getKey(), (String) entry2.getValue());
                }
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        emVar.m5168("User-Agent", str);
        z42Var.m10306("User-Agent", str);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static int m7050(String str, String str2) {
        Iterator it = m7079(str).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (Objects.equals(str2, ((JSONObject) it.next()).getString("name"))) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0071  */
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p22 m7051(Context context, boolean z, boolean z2, hz2 hz2Var) {
        nm nmVar;
        bc bcVar;
        qr1 m8895 = f9220.m8895();
        if (z) {
            nmVar = null;
        } else {
            nm nmVar2 = f9225;
            if (nmVar2 == null) {
                nmVar2 = new nm(m7059(context));
                f9225 = nmVar2;
            }
            nmVar = nmVar2;
        }
        m8895.f12460 = nmVar;
        hq hqVar = fx.f5793;
        m8895.f12459 = hqVar;
        if (hz2Var == null) {
            m8895.m8694(Proxy.NO_PROXY);
        } else {
            String str = hz2Var.f6941;
            Proxy.Type type = hz2Var.f6943;
            m8895.m8694(new Proxy(type, InetSocketAddress.createUnresolved(hz2Var.f6942, hz2Var.f6944)));
            if (type == Proxy.Type.HTTP && !TextUtils.isEmpty(str)) {
                String str2 = hz2Var.f6940;
                str.getClass();
                str2.getClass();
                m8895.m8693(new mf(b23.m3629(str, str2, yp.f16916), 5));
                rr1 rr1Var = new rr1(m8895);
                fx fxVar = hqVar;
                if (z2) {
                }
                Proxy proxy = x01.f15983;
                return new p22(rr1Var, rr1Var.f13014, fxVar);
            }
            if (type == Proxy.Type.SOCKS) {
                bcVar = bc.f3120;
                m8895.m8693(bcVar);
                rr1 rr1Var2 = new rr1(m8895);
                fx fxVar2 = hqVar;
                if (z2) {
                    fxVar2 = f9223;
                }
                Proxy proxy2 = x01.f15983;
                return new p22(rr1Var2, rr1Var2.f13014, fxVar2);
            }
        }
        bcVar = bc.f3121;
        m8895.m8693(bcVar);
        rr1 rr1Var22 = new rr1(m8895);
        fx fxVar22 = hqVar;
        if (z2) {
        }
        Proxy proxy22 = x01.f15983;
        return new p22(rr1Var22, rr1Var22.f13014, fxVar22);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static boolean m7052(JSONObject jSONObject, String str) {
        if (!"no-store".equals(str) && m7089(jSONObject, "Range") == null && m7089(jSONObject, "If-Match") == null && m7089(jSONObject, "If-Unmodified-Since") == null && m7089(jSONObject, "If-Range") == null) {
            return "default".equals(str) && m7069(jSONObject);
        }
        return true;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static String m7053(int i2, String str, String str2) {
        return i2 + "|" + str + "|" + str2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m7054(String str, StringBuilder sb) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sb.append(str);
        if (str.charAt(str.length() - 1) != '\n') {
            sb.append('\n');
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m7055(String str, StringBuilder sb) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sb.append("try{\n");
        m7054(str, sb);
        sb.append("}catch(__idmUserscriptComponentError){");
        m7056(sb, "IDM userscript component failed", "__idmUserscriptComponentError");
        sb.append("}\n");
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m7056(StringBuilder sb, String str, String str2) {
        zw1.m10434(sb, "if(window.console&&typeof window.console.error===", "'function')window.console.error('", str, "',");
        sb.append(str2);
        sb.append(");");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m7057(z42 z42Var, String str, JSONObject jSONObject, boolean z) {
        char c;
        String str2;
        String m7089 = m7089(jSONObject, "Cache-Control");
        String m70892 = m7089(jSONObject, "Pragma");
        str.getClass();
        switch (str.hashCode()) {
            case -1564134880:
                if (str.equals("force-cache")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -934641255:
                if (str.equals("reload")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -453002122:
                if (str.equals("no-cache")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -437647915:
                if (str.equals("no-store")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 706834161:
                if (str.equals("only-if-cached")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1544803905:
                if (str.equals("default")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                str2 = "max-age=0";
                if (c != 2) {
                    if (c != 3) {
                        if (c == 4) {
                            str2 = "only-if-cached, max-stale=2147483647";
                        } else {
                            if (c != 5) {
                                jk.m6316("Unsupported fetch cache mode");
                                return;
                            }
                            if (m7089 == null && m7069(jSONObject)) {
                                m7089 = "max-age=0";
                            }
                            str2 = null;
                        }
                    }
                } else if (m7089 == null) {
                    m7089 = "max-age=0";
                }
            }
            if (m7089 == null) {
                m7089 = "no-cache";
            }
            if (m70892 == null) {
                m70892 = "no-cache";
            }
            if ("reload".equals(str)) {
                str2 = "no-cache";
            }
            str2 = null;
        } else {
            str2 = "max-stale=2147483647";
        }
        if (str2 == null || !z) {
            if ("force-cache".equals(str) || "only-if-cached".equals(str)) {
                m7089 = str2;
            }
            if (m7089 != null) {
                z42Var.m10306("Cache-Control", m7089);
            }
            if (m70892 != null) {
                z42Var.m10306("Pragma", m70892);
                return;
            }
            return;
        }
        if (!"no-cache".equals(str2) && ((m7089 != null && m7070(m7089, "no-cache")) || (m70892 != null && m7070(m70892, "no-cache")))) {
            str2 = str2.concat(", no-cache");
        }
        if (m7089 != null && m7070(m7089, "no-store")) {
            str2 = str2.concat(", no-store");
        }
        z42Var.m10306("Cache-Control", str2);
        z42Var.m10306("X-IDM-Relay-Wire-Cache", HomeTabInfo.ALL_FRAG_POS);
        if (m7089 != null) {
            z42Var.m10306("X-IDM-Relay-Wire-Cache-Control", m7089);
        }
        if (m70892 != null) {
            z42Var.m10306("X-IDM-Relay-Wire-Pragma", m70892);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m7058(String str, String str2, String str3, boolean z, String str4, List list, List list2, boolean z2) {
        int i2 = 0;
        int length = (str == null ? d43.m4429(null).length() : z ? (str.length() << 1) + d43.m4429(str3).length() + d43.m4429(str2).length() + Barcode.QR_CODE : 0) + (z2 ? d43.m4429(str4).length() : 0);
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            String str5 = (String) it.next();
            if (str5 != null) {
                i3 += str5.length();
            }
        }
        int i4 = i3 + length;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            String str6 = (String) it2.next();
            if (str6 != null) {
                i2 = str6.length() + i2;
            }
        }
        StringBuilder sb = new StringBuilder(((list2.size() + list.size()) * 180) + i2 + i4 + 512);
        sb.append("try{\n");
        if (str == null) {
            m7054(null, sb);
        } else if (z) {
            zw1.m10434(sb, "try{\nif(window.", str, "!==true){window.", str);
            sb.append("=true;\n");
            m7054(str2, sb);
            m7054(str3, sb);
            sb.append("}\n}catch(__idmCosmeticComponentError){");
            m7056(sb, "IDM cosmetic component failed", "__idmCosmeticComponentError");
            sb.append("}\n");
        }
        if (z2 && !TextUtils.isEmpty(str4)) {
            sb.append("try{\n");
            m7054(str4, sb);
            sb.append("}catch(__idmHideElementComponentError){");
            m7056(sb, "IDM hide-element component failed", "__idmHideElementComponentError");
            sb.append("}\n");
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            m7055((String) it3.next(), sb);
        }
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            m7055((String) it4.next(), sb);
        }
        sb.append("}catch(__idmCombinedDocumentStartError){");
        m7056(sb, "IDM combined document-start orchestration failed", "__idmCombinedDocumentStartError");
        sb.append("}\ntrue;\n");
        return sb.toString();
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static File m7059(Context context) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        return new File(context.getCacheDir(), "hotstar_resource_relay");
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static int m7060(String str) {
        int indexOf;
        if (!TextUtils.isEmpty(str) && (indexOf = str.indexOf(58)) > 0) {
            try {
                return Integer.parseInt(str.substring(0, indexOf));
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static String m7061(String str) {
        int indexOf;
        int i2;
        int indexOf2;
        if (TextUtils.isEmpty(str) || (indexOf = str.indexOf(58)) < 0 || indexOf == str.length() - 1 || (indexOf2 = str.indexOf(58, (i2 = indexOf + 1))) <= i2) {
            return null;
        }
        return str.substring(i2, indexOf2);
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static Set m7062(JSONObject jSONObject) {
        String str;
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (true) {
                str = "";
                if (!keys.hasNext()) {
                    break;
                }
                String next = keys.next();
                if ("Connection".equalsIgnoreCase(next)) {
                    str = jSONObject.optString(next, "");
                    break;
                }
            }
            if (!TextUtils.isEmpty(str)) {
                HashSet hashSet = new HashSet();
                String[] split = str.split(",");
                for (String str2 : split) {
                    String trim = str2.trim();
                    if (!TextUtils.isEmpty(trim)) {
                        hashSet.add(trim.toLowerCase(Locale.ROOT));
                    }
                }
                return hashSet;
            }
        }
        return Collections.EMPTY_SET;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static String m7063(Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject();
            String[] strArr = {"videoLoaded", "videoTotal", "audioLoaded", "audioTotal"};
            for (int i2 = 0; i2 < 4; i2++) {
                String str = strArr[i2];
                if (bundle.containsKey(str)) {
                    jSONObject.put(str, bundle.getLong(str, 0L));
                }
            }
            if (bundle.containsKey("audioUrl")) {
                jSONObject.put("audioUrl", bundle.getString("audioUrl"));
            }
            if (jSONObject.length() > 0) {
                return jSONObject.toString();
            }
        } catch (Throwable unused) {
        }
        return "null";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d8, code lost:
    
        if (r10 != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b8, code lost:
    
        if (r11.equals("strict-origin") == false) goto L47;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00c6. Please report as an issue. */
    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m7064(String str, String str2, String str3) {
        tw0 tw0Var;
        tw0 tw0Var2;
        if (TextUtils.isEmpty(str) || "no-referrer".equals(str3)) {
            return null;
        }
        str.getClass();
        try {
            sw0 sw0Var = new sw0();
            sw0Var.m9195(null, str);
            tw0Var = sw0Var.m9194();
        } catch (IllegalArgumentException unused) {
            tw0Var = null;
        }
        str2.getClass();
        try {
            sw0 sw0Var2 = new sw0();
            sw0Var2.m9195(null, str2);
            tw0Var2 = sw0Var2.m9194();
        } catch (IllegalArgumentException unused2) {
            tw0Var2 = null;
        }
        if (tw0Var == null || tw0Var2 == null) {
            return null;
        }
        boolean m7083 = m7083(str, str2);
        char c = 1;
        boolean z = tw0Var.m9393() && !tw0Var2.m9393();
        sw0 m9397 = tw0Var.m9397();
        m9397.f13643 = e10.m5034("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", R.styleable.AppCompatTheme_windowFixedWidthMinor);
        m9397.f13645 = e10.m5034("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", R.styleable.AppCompatTheme_windowFixedWidthMinor);
        if (!jj2.m6307("/", "/", false)) {
            jk.m6317("unexpected encodedPath: /");
            return null;
        }
        m9397.m9192(0, 1, "/");
        m9397.f13641 = null;
        m9397.f13642 = null;
        String str4 = m9397.m9194().f14281;
        if (str.length() > 4096) {
            str = str4;
        }
        str3.getClass();
        switch (str3.hashCode()) {
            case -1809649121:
                if (str3.equals("origin-when-cross-origin")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1708443990:
                break;
            case -1612432787:
                if (str3.equals("same-origin")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1349312349:
                if (str3.equals("strict-origin-when-cross-origin")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1008619738:
                if (str3.equals("origin")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1127171332:
                if (str3.equals("no-referrer-when-downgrade")) {
                    c = 5;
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
                break;
            case 1:
                if (z) {
                    return null;
                }
                return str4;
            case 2:
                if (!m7083) {
                    return null;
                }
                return str;
            case 3:
                if (!m7083) {
                    if (z) {
                        return null;
                    }
                    return str4;
                }
                return str;
            case 4:
                return str4;
            case 5:
                if (z) {
                    return null;
                }
                return str;
            default:
                return str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
    
        r2 = r8.toByteArray();
        r3 = new android.graphics.BitmapFactory.Options();
        r3.inJustDecodeBounds = true;
        android.graphics.BitmapFactory.decodeByteArray(r2, 0, r2.length, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c2, code lost:
    
        if (r13.isCanceled() != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c4, code lost:
    
        r6 = r3.outWidth;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c6, code lost:
    
        if (r6 <= 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c8, code lost:
    
        r8 = r3.outHeight;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ca, code lost:
    
        if (r8 <= 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d4, code lost:
    
        if ((r6 * r8) > 67108864) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d6, code lost:
    
        r6 = new android.graphics.BitmapFactory.Options();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e6, code lost:
    
        if ((java.lang.Math.max(r3.outWidth, r3.outHeight) / r7) <= 1024) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e8, code lost:
    
        r7 = r7 << 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00eb, code lost:
    
        r6.inSampleSize = r7;
        r2 = android.graphics.BitmapFactory.decodeByteArray(r2, 0, r2.length, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f6, code lost:
    
        if (r13.isCanceled() != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0106, code lost:
    
        if (android.os.SystemClock.elapsedRealtime() >= java.lang.Math.min(r14.f3500, r14.f3501)) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0108, code lost:
    
        r0.cancel(false);
        r14.m3872();
        i.d43.m4387(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0113, code lost:
    
        if (r2 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0115, code lost:
    
        r2.recycle();
     */
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m7065(String str, bz2 bz2Var) {
        InputStream mo8306;
        long j = 0;
        w52 w52Var = null;
        if (Math.min(bz2Var.f3500, bz2Var.f3501) - SystemClock.elapsedRealtime() <= 0) {
            return null;
        }
        URL url = new URL(str);
        z42 z42Var = new z42();
        z42Var.f17139 = url;
        String valueOf = String.valueOf(15000L);
        z42Var.m10306("CONNECT_TIMEOUT", valueOf);
        z42Var.m10306("READ_TIMEOUT", valueOf);
        d43.m4308(url, z42Var, d43.m4525(d43.f4112));
        xm mo8060 = d43.m4589(d43.m4567(d43.f4112).m7973()).mo8060(z42Var.m10313());
        synchronized (bz2Var) {
            if (bz2Var.f3504) {
                mo8060.cancel();
                return null;
            }
            bz2Var.f3503 = mo8060;
            int i2 = 1;
            ScheduledFuture<?> schedule = f9218.schedule(new oh2(mo8060, 1), Math.max(0L, Math.min(bz2Var.f3500, bz2Var.f3501) - SystemClock.elapsedRealtime()), TimeUnit.MILLISECONDS);
            try {
                w52 execute = mo8060.execute();
                try {
                    if (execute.mo8329() && (mo8306 = execute.mo8306()) != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int read = mo8306.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            j += read;
                            if (mo8060.isCanceled() || j > 5242880) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                    schedule.cancel(false);
                    bz2Var.m3872();
                    d43.m4387(execute);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    w52Var = execute;
                    schedule.cancel(false);
                    bz2Var.m3872();
                    d43.m4387(w52Var);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static String m7066(Map map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                for (String str : (List) entry.getValue()) {
                    if (sb.length() > 0) {
                        sb.append("\r\n");
                    }
                    vs1.m9756(sb, (String) entry.getKey(), ": ", str);
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static void m7067(JSONObject jSONObject, String str) {
        CookieManager cookieManager = CookieManager.getInstance();
        String string = jSONObject.getString("name");
        int m7050 = m7050(cookieManager.getCookie(str), string);
        if (m7050 != 0) {
            str.getClass();
            sw0 sw0Var = new sw0();
            sw0Var.m9195(null, str);
            tw0 m9194 = sw0Var.m9194();
            TreeSet treeSet = new TreeSet(new t42(6));
            if (jSONObject.has("path")) {
                treeSet.add(jSONObject.getString("path"));
            } else {
                String m9399 = m9194.m9399();
                treeSet.add(m9399);
                for (int i2 = 0; i2 < m9399.length(); i2++) {
                    if (m9399.charAt(i2) == '/') {
                        if (i2 > 0) {
                            treeSet.add(m9399.substring(0, i2));
                        }
                        treeSet.add(m9399.substring(0, i2 + 1));
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            if (!jSONObject.has("domain")) {
                arrayList.add(null);
                String str2 = m9194.f14279;
                arrayList.add(str2);
                while (str2.indexOf(46) > 0) {
                    str2 = str2.substring(str2.indexOf(46) + 1);
                    if (str2.indexOf(46) < 0) {
                        break;
                    } else {
                        arrayList.add(str2);
                    }
                }
            } else {
                arrayList.add(jSONObject.getString("domain"));
            }
            Iterator it = treeSet.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str4 = (String) it2.next();
                    StringBuilder m9758 = vs1.m9758(string, "=; Max-Age=0; Path=", str3);
                    if (str4 != null) {
                        m9758.append("; Domain=");
                        m9758.append(str4);
                    }
                    if (m9194.m9393()) {
                        m9758.append("; Secure");
                    }
                    m9758.append("; HttpOnly");
                    cookieManager.setCookie(str, m9758.toString());
                    if (m7050(cookieManager.getCookie(str), string) < m7050) {
                        cookieManager.flush();
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static boolean m7068(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return "if-match".equals(lowerCase) || "if-modified-since".equals(lowerCase) || "if-none-match".equals(lowerCase) || "if-range".equals(lowerCase) || "if-unmodified-since".equals(lowerCase);
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static boolean m7069(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (m7068(next) && !jSONObject.optString(next).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static boolean m7070(String str, String str2) {
        for (String str3 : str.split(",")) {
            if (str2.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static String m7071(String str, String str2) {
        return "if(window.__idmUserScriptFrameSessionId===" + JSONObject.quote(str) + "){\n" + str2 + "\n}";
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static String m7072(w52 w52Var) {
        int i2;
        String message = w52Var.message();
        int mo8313 = w52Var.mo8313();
        if (!TextUtils.isEmpty(message)) {
            while (i2 < message.length()) {
                char charAt = message.charAt(i2);
                i2 = (charAt >= ' ' && charAt <= '~') ? i2 + 1 : 0;
            }
            return message;
        }
        return f30.m5276(mo8313, "HTTP ");
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static String m7073(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(";")) {
                String trim = str2.trim();
                int indexOf = trim.indexOf(61);
                if (indexOf > 0 && "charset".equalsIgnoreCase(trim.substring(0, indexOf).trim())) {
                    String trim2 = trim.substring(indexOf + 1).trim();
                    if (trim2.length() >= 2 && trim2.startsWith("\"") && trim2.endsWith("\"")) {
                        trim2 = f30.m5277(1, 1, trim2);
                    }
                    if (!TextUtils.isEmpty(trim2)) {
                        return trim2;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static String m7074(String str, String str2) {
        String path;
        if (!TextUtils.isEmpty(str2)) {
            int indexOf = str2.indexOf(59);
            if (indexOf >= 0) {
                str2 = str2.substring(0, indexOf);
            }
            String trim = str2.trim();
            if (!TextUtils.isEmpty(trim)) {
                return trim.toLowerCase(Locale.ROOT);
            }
        }
        String lowerCase = (TextUtils.isEmpty(str) || (path = Uri.parse(str).getPath()) == null) ? "" : path.toLowerCase(Locale.ROOT);
        return lowerCase.endsWith(".css") ? "text/css" : (lowerCase.endsWith(".js") || lowerCase.endsWith(".mjs")) ? "application/javascript" : lowerCase.endsWith(".svg") ? "image/svg+xml" : lowerCase.endsWith(".png") ? "image/png" : (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg")) ? "image/jpeg" : lowerCase.endsWith(".webp") ? "image/webp" : lowerCase.endsWith(".gif") ? "image/gif" : lowerCase.endsWith(".ico") ? "image/x-icon" : lowerCase.endsWith(".avif") ? "image/avif" : lowerCase.endsWith(".heic") ? "image/heic" : lowerCase.endsWith(".heif") ? "image/heif" : lowerCase.endsWith(".jxl") ? "image/jxl" : lowerCase.endsWith(".bmp") ? "image/bmp" : lowerCase.endsWith(".woff2") ? "font/woff2" : lowerCase.endsWith(".woff") ? "font/woff" : lowerCase.endsWith(".ttf") ? "font/ttf" : lowerCase.endsWith(".otf") ? "font/otf" : lowerCase.endsWith(".eot") ? "application/vnd.ms-fontobject" : "application/octet-stream";
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static String m7075(tw0 tw0Var) {
        String str = tw0Var.f14279;
        try {
            str.getClass();
            x21 x21Var = new x21(str);
            if (x21Var.m9871() > 0) {
                if (x21Var.m9871() != 1) {
                    boolean z = x21Var.m9871() > 0;
                    String str2 = x21Var.f16035;
                    if (!z) {
                        throw new IllegalStateException(lt2.m6878("Not under a public suffix: %s", str2));
                    }
                    x21Var = x21Var.m9872(x21Var.m9871() - 1);
                }
                str = x21Var.f16035;
            }
        } catch (IllegalArgumentException unused) {
        }
        return zw1.m10438(new StringBuilder(), tw0Var.f14283, "://", str);
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static TreeMap m7076(w52 w52Var) {
        List list;
        Map mo8326 = w52Var.mo8326();
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : mo8326.entrySet()) {
            if (entry != null && "Connection".equalsIgnoreCase((String) entry.getKey()) && entry.getValue() != null) {
                for (String str : (List) entry.getValue()) {
                    if (str != null) {
                        for (String str2 : str.split(",")) {
                            String trim = str2.trim();
                            if (!TextUtils.isEmpty(trim)) {
                                hashSet.add(trim.toLowerCase(Locale.ROOT));
                            }
                        }
                    }
                }
            }
        }
        for (Map.Entry entry2 : mo8326.entrySet()) {
            if (entry2 != null) {
                String str3 = (String) entry2.getKey();
                if (!TextUtils.isEmpty(str3)) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = str3.toLowerCase(locale);
                    if (!"content-encoding".equals(lowerCase) && !"content-length".equals(lowerCase) && !"connection".equals(lowerCase) && !"keep-alive".equals(lowerCase) && !"proxy-authenticate".equals(lowerCase) && !"proxy-authorization".equals(lowerCase) && !"proxy-connection".equals(lowerCase) && !"set-cookie".equals(lowerCase) && !"te".equals(lowerCase) && !"trailer".equals(lowerCase) && !"transfer-encoding".equals(lowerCase) && !"upgrade".equals(lowerCase) && !hashSet.contains(str3.toLowerCase(locale)) && (list = (List) entry2.getValue()) != null && !list.isEmpty()) {
                        treeMap.put(str3, TextUtils.join(", ", list));
                    }
                }
            }
        }
        return treeMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sr1 m7077(Context context, boolean z, boolean z2, boolean z3) {
        hz2 hz2Var;
        int i2;
        hz2 hz2Var2 = null;
        if (z3) {
            j01 m4596 = d43.m4596();
            if (m4596 != null) {
                String str = m4596.f7483;
                Proxy.Type type = m4596.f7484;
                if (type != null && ((type == Proxy.Type.HTTP || type == Proxy.Type.SOCKS) && !TextUtils.isEmpty(str) && (i2 = m4596.f7485) > 0 && i2 <= 65535)) {
                    String trim = str.trim();
                    if (!TextUtils.isEmpty(trim)) {
                        Proxy.Type type2 = m4596.f7484;
                        int i3 = m4596.f7485;
                        String str2 = m4596.f7480;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = m4596.f7481;
                        hz2Var = new hz2(type2, trim, i3, str2, str3 != null ? str3 : "");
                        if (hz2Var != null) {
                            return null;
                        }
                        hz2Var2 = hz2Var;
                    }
                }
            }
            hz2Var = null;
            if (hz2Var != null) {
            }
        }
        return m7078(context, z, z2, hz2Var2);
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static sr1 m7078(Context context, boolean z, boolean z2, hz2 hz2Var) {
        sr1 sr1Var;
        synchronized (f9221) {
            if (f9220 == null) {
                qr1 qr1Var = new qr1();
                qr1Var.f12466 = true;
                qr1Var.f12467 = true;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                timeUnit.getClass();
                qr1Var.f12482 = ve3.m9670("timeout", 30L, timeUnit);
                qr1Var.f12479 = ve3.m9670("timeout", 30L, timeUnit);
                qr1Var.f12459 = fx.f5793;
                qr1Var.f12465.add(new Object());
                f9220 = new rr1(qr1Var);
            }
            fz2 fz2Var = new fz2(hz2Var, z, z2);
            LruCache lruCache = f9222;
            sr1Var = (sr1) lruCache.get(fz2Var);
            if (sr1Var == null) {
                sr1Var = m7051(context, z, z2, hz2Var);
                lruCache.put(fz2Var, sr1Var);
            }
        }
        return sr1Var;
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public static ArrayList m7079(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(";")) {
                int indexOf = str2.indexOf(61);
                arrayList.add(indexOf < 0 ? new JSONObject().put("name", "").put("value", str2.trim()) : new JSONObject().put("name", str2.substring(0, indexOf).trim()).put("value", str2.substring(indexOf + 1).trim()));
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public static byte[] m7080(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        int i2 = 0;
        while (i2 < str.length()) {
            if (str.charAt(i2) == '%') {
                int i3 = i2 + 2;
                if (i3 < str.length()) {
                    int digit = Character.digit(str.charAt(i2 + 1), 16);
                    int digit2 = Character.digit(str.charAt(i3), 16);
                    if (digit >= 0 && digit2 >= 0) {
                        byteArrayOutputStream.write((digit << 4) + digit2);
                        i2 += 3;
                    }
                }
                mw.m7326("Malformed data URL escape");
                return null;
            }
            int codePointAt = str.codePointAt(i2);
            byte[] bytes = new String(Character.toChars(codePointAt)).getBytes(StandardCharsets.UTF_8);
            byteArrayOutputStream.write(bytes, 0, bytes.length);
            i2 = Character.charCount(codePointAt) + i2;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public static boolean m7081(JSONObject jSONObject, JSONObject jSONObject2) {
        if ((!jSONObject2.has("name") || Objects.equals(jSONObject2.optString("name"), jSONObject.optString("name"))) && (!jSONObject2.has("path") || Objects.equals(jSONObject2.optString("path"), jSONObject.optString("path")))) {
            String optString = jSONObject2.optString("domain", "");
            Locale locale = Locale.ROOT;
            String lowerCase = optString.toLowerCase(locale);
            if (lowerCase.startsWith(".")) {
                lowerCase = lowerCase.substring(1);
            }
            String lowerCase2 = jSONObject.optString("domain").toLowerCase(locale);
            if (lowerCase2.startsWith(".")) {
                lowerCase2 = lowerCase2.substring(1);
            }
            if (lowerCase.isEmpty() || lowerCase2.equals(lowerCase) || lowerCase2.endsWith(".".concat(lowerCase))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public static boolean m7082(Uri uri, String str) {
        int i2;
        tw0 tw0Var = null;
        if (str != null) {
            try {
                sw0 sw0Var = new sw0();
                sw0Var.m9195(null, str);
                tw0Var = sw0Var.m9194();
            } catch (IllegalArgumentException unused) {
            }
        }
        if (tw0Var == null || uri == null) {
            return true;
        }
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (TextUtils.isEmpty(scheme) || TextUtils.isEmpty(host)) {
            return true;
        }
        if (host.startsWith("[") && host.endsWith("]")) {
            host = f30.m5277(1, 1, host);
        }
        if (uri.getPort() >= 0) {
            i2 = uri.getPort();
        } else {
            String lowerCase = scheme.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            i2 = lowerCase.equals("http") ? 80 : lowerCase.equals("https") ? 443 : -1;
        }
        return tw0Var.f14283.equalsIgnoreCase(scheme) && tw0Var.f14279.equalsIgnoreCase(host) && tw0Var.f14277 == i2;
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static boolean m7083(String str, String str2) {
        tw0 tw0Var;
        if (str != null && str2 != null) {
            tw0 tw0Var2 = null;
            try {
                sw0 sw0Var = new sw0();
                sw0Var.m9195(null, str);
                tw0Var = sw0Var.m9194();
            } catch (IllegalArgumentException unused) {
                tw0Var = null;
            }
            try {
                sw0 sw0Var2 = new sw0();
                sw0Var2.m9195(null, str2);
                tw0Var2 = sw0Var2.m9194();
            } catch (IllegalArgumentException unused2) {
            }
            if (tw0Var == null || tw0Var2 == null) {
                return str.equals(str2);
            }
            if (tw0Var.f14283.equals(tw0Var2.f14283) && tw0Var.f14279.equals(tw0Var2.f14279) && tw0Var.f14277 == tw0Var2.f14277) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public static boolean m7084(String str) {
        return (!m7085(str) || m7068(str) || "x-requested-with".equalsIgnoreCase(str)) ? false : true;
    }

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public static boolean m7085(String str) {
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        return str.toLowerCase(locale).startsWith("x-idm-relay-wire") || "x-requested-with".equals(lowerCase) || "accept-encoding".equals(lowerCase) || "cookie".equals(lowerCase) || "host".equals(lowerCase) || "content-length".equals(lowerCase) || "connection".equals(lowerCase) || "keep-alive".equals(lowerCase) || "proxy-authenticate".equals(lowerCase) || "proxy-authorization".equals(lowerCase) || "proxy-connection".equals(lowerCase) || "te".equals(lowerCase) || "trailer".equals(lowerCase) || "transfer-encoding".equals(lowerCase) || "upgrade".equals(lowerCase) || "if-match".equals(lowerCase) || "if-modified-since".equals(lowerCase) || "if-none-match".equals(lowerCase) || "if-range".equals(lowerCase) || "if-unmodified-since".equals(lowerCase);
    }

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public static boolean m7086(boolean z) {
        return z && CookieManager.getInstance().acceptCookie();
    }

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public static void m7087(Context context) {
        synchronized (f9221) {
            nm nmVar = f9225;
            if (nmVar == null) {
                File m7059 = m7059(context);
                if (m7059.exists()) {
                    nmVar = new nm(m7059);
                }
            }
            f9222.evictAll();
            f9220 = null;
            f9225 = null;
            if (nmVar != null) {
                n70 n70Var = nmVar.f10300;
                n70Var.close();
                te3.m9323(n70Var.f10031, n70Var.f10030);
            }
        }
    }

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public static ArrayList m7088(String str) {
        String trim;
        if (!rz0.m9014("GET_COOKIE_INFO")) {
            return m7079(CookieManager.getInstance().getCookie(str));
        }
        ArrayList arrayList = new ArrayList();
        CookieManager cookieManager = CookieManager.getInstance();
        if (!ga3.f6055.mo5105()) {
            throw ga3.m5497();
        }
        for (String str2 : ((WebViewCookieManagerBoundaryInterface) ji.m6273(WebViewCookieManagerBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) ha3.f6544.f16662).convertCookieManager(cookieManager))).getCookieInfo(str)) {
            str.getClass();
            sw0 sw0Var = new sw0();
            sw0Var.m9195(null, str);
            tw0 m9194 = sw0Var.m9194();
            Pattern pattern = dx.f4703;
            dx m8580 = qk0.m8580(m9194, str2);
            if (m8580 == null) {
                jk.m6316("Invalid WebView cookie attributes");
                return null;
            }
            boolean z = m8580.f4713;
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            String[] split = str2.split(";");
            for (int i2 = 1; i2 < split.length; i2++) {
                String trim2 = split[i2].trim();
                int indexOf = trim2.indexOf(61);
                if (indexOf < 0) {
                    trim = "";
                } else {
                    String trim3 = trim2.substring(0, indexOf).trim();
                    trim = trim2.substring(indexOf + 1).trim();
                    trim2 = trim3;
                }
                treeMap.put(trim2, trim);
            }
            String str3 = treeMap.containsKey("domain") ? (String) treeMap.get("domain") : m8580.f4709;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", m8580.f4715);
            jSONObject.put("value", m8580.f4714);
            jSONObject.put("domain", str3);
            jSONObject.put("path", m8580.f4707);
            jSONObject.put("hostOnly", !str3.startsWith("."));
            jSONObject.put("secure", m8580.f4708);
            jSONObject.put("httpOnly", m8580.f4712);
            jSONObject.put("session", !z);
            if (z) {
                jSONObject.put("expirationDate", m8580.f4716 / 1000.0d);
            }
            String str4 = (String) treeMap.get("samesite");
            jSONObject.put("sameSite", str4 == null ? "unspecified" : "none".equalsIgnoreCase(str4) ? "no_restriction" : str4.toLowerCase(Locale.ROOT));
            arrayList.add(jSONObject);
        }
        return arrayList;
    }

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public static String m7089(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String optString = jSONObject.optString(next);
                if (str.equalsIgnoreCase(next) && !optString.isEmpty()) {
                    return optString;
                }
            }
        }
        return null;
    }

    @JavascriptInterface
    public void abortDownload(String str, String str2) {
        Context context = this.f9252;
        String m7131 = m7131(str, "GM_download", "GM_downloadAndMerge");
        if (this.f9257.remove(m7131 + "_" + str2) != null) {
            kr2 kr2Var = DownloadService.f17625;
            try {
                if (rz0.m9012(context)) {
                    Intent intent = new Intent(context, (Class<?>) DownloadService.class);
                    intent.setAction("com.turbr00t.idm:action_userscript_download_cancel");
                    intent.putExtra("extra_script_id", m7131);
                    intent.putExtra("extra_download_id", str2);
                    rz0.m9082(context, intent);
                } else {
                    p7.m8078().m8121(new u80(m7131, str2, context));
                }
            } catch (Throwable unused) {
            }
            Intent intent2 = new Intent("com.turbr00t.idm:action_userscript_download_cancel");
            intent2.putExtra("extra_script_id", m7131);
            intent2.putExtra("extra_download_id", str2);
            context.sendBroadcast(intent2);
        }
    }

    @JavascriptInterface
    public int beginUserscriptFrame(String str, String str2, boolean z, String str3) {
        int i2 = -1;
        if (!m7127(str, str2)) {
            return -1;
        }
        if (!z) {
            int i3 = this.f9260.get();
            if (m7105(str2, i3, str3, false)) {
                return i3;
            }
            return -1;
        }
        synchronized (this.f9238) {
            if (m7127(str, str2)) {
                if (this.f9270 == 2 && Objects.equals(this.f9264, str3)) {
                    this.f9270 = 0;
                    this.f9264 = null;
                } else {
                    m7098(str3);
                    this.f9270 = 1;
                    this.f9264 = str3;
                }
                int i4 = this.f9260.get();
                if (m7105(str2, i4, str3, true)) {
                    i2 = i4;
                }
            }
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (java.security.MessageDigest.isEqual(r0.getBytes(r2), r1.f9251.getBytes(r2)) == false) goto L7;
     */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void cancelHttpRequest(String str, String str2) {
        cz2 m7136;
        lz2 lz2Var = this;
        String str3 = str;
        if (!lz2Var.f9250 && str3 != null) {
            Charset charset = StandardCharsets.UTF_8;
        }
        str3 = lz2Var.m7131(str3, "GM_xmlhttpRequest");
        String str4 = str3;
        try {
            String str5 = str4 + "_" + str2;
            synchronized (lz2Var.f9249) {
                lz2Var.f9266.add(str5);
                m7136 = lz2Var.m7136(str5);
            }
            Set set = lz2Var.f9258;
            if (m7136 != null) {
                set.remove(str5);
                lz2Var.f9266.remove(str5);
                lz2Var.m7133(str4, str2, "readystatechange", 0, "Request aborted", "", "", 4, 0, false, 0L, 0L, null, m7136.f3951, null);
                try {
                    m7133(str4, str2, "abort", 0, "Request aborted", "", "", 4, 1, false, 0L, 0L, null, m7136.f3951, null);
                    m7133(str4, str2, "loadend", 0, "Request aborted", "", "", 4, 0, false, 0L, 0L, null, m7136.f3951, null);
                    return;
                } catch (Throwable th) {
                    th = th;
                    lz2Var = this;
                    lz2Var.m7122(str4, "GM_xmlhttpRequest.abort", th.getMessage());
                    return;
                }
            }
            if (!set.contains(str5)) {
                lz2Var.f9266.remove(str5);
            }
            iz2 iz2Var = (iz2) lz2Var.f9256.get(str5);
            if (iz2Var != null) {
                iz2Var.m6175();
            }
            xm xmVar = (xm) lz2Var.f9265.remove(str5);
            if (xmVar != null) {
                xmVar.cancel();
                String str6 = (String) lz2Var.O.remove(str5);
                if (str6 == null) {
                    str6 = "text";
                }
                String str7 = str6;
                lz2Var.m7133(str4, str2, "readystatechange", 0, "Request aborted", "", "", 4, 0, false, 0L, 0L, null, str7, null);
                m7133(str4, str2, "abort", 0, "Request aborted", "", "", 4, 1, false, 0L, 0L, null, str7, null);
                m7133(str4, str2, "loadend", 0, "Request aborted", "", "", 4, 0, false, 0L, 0L, null, str7, null);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @JavascriptInterface
    public boolean checkPermission(String str, String str2) {
        UserScript m7112;
        return (TextUtils.isEmpty(str2) || (m7112 = m7112(str)) == null || (!m7112.getGrantedPermissions().contains(str2) && !m7112.getGrantedPermissions().contains("*"))) ? false : true;
    }

    @JavascriptInterface
    public void closeTab(String str, int i2) {
        String m7131 = m7131(str, i2 < 0 ? "window.close" : "GM_openInTab");
        if (i2 < 0) {
            i2 = this.f9254.getId();
        }
        try {
            p7.m8078().m8117(new gy2(this, m7131, i2));
        } catch (Throwable th) {
            m7122(m7131, "window.close", th.getMessage());
        }
    }

    @JavascriptInterface
    public String deleteCookie(String str, String str2, String str3) {
        String m7131 = m7131(str, "GM_cookie");
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String m7101 = m7101(jSONObject, str3);
            if (!jSONObject.has("name")) {
                return "Cookie name is required";
            }
            if (rz0.m9014("GET_COOKIE_INFO")) {
                Iterator it = m7088(m7101).iterator();
                JSONObject jSONObject2 = null;
                while (it.hasNext()) {
                    JSONObject jSONObject3 = (JSONObject) it.next();
                    if (m7081(jSONObject3, jSONObject) && (jSONObject2 == null || jSONObject3.getString("path").length() > jSONObject2.getString("path").length())) {
                        jSONObject2 = jSONObject3;
                    }
                }
                if (jSONObject2 != null) {
                    StringBuilder sb = new StringBuilder(jSONObject2.getString("name"));
                    sb.append("=; Max-Age=0; Path=");
                    sb.append(jSONObject2.getString("path"));
                    if (!jSONObject2.getBoolean("hostOnly")) {
                        sb.append("; Domain=");
                        sb.append(jSONObject2.getString("domain"));
                    }
                    if (jSONObject2.getBoolean("secure")) {
                        sb.append("; Secure");
                    }
                    if (jSONObject2.getBoolean("httpOnly")) {
                        sb.append("; HttpOnly");
                    }
                    CookieManager cookieManager = CookieManager.getInstance();
                    cookieManager.setCookie(m7101, sb.toString());
                    cookieManager.flush();
                }
            } else {
                m7067(jSONObject, m7101);
            }
            return null;
        } catch (Exception e) {
            String str4 = "Error deleting cookie: " + e.getMessage();
            m7122(m7131, "GM_cookie.delete", str4);
            return str4;
        }
    }

    @JavascriptInterface
    public void deleteValue(String str, String str2, String str3) {
        lz2 lz2Var;
        Throwable th;
        JSONObject jSONObject;
        SharedPreferences sharedPreferences = this.f9253;
        String m7131 = m7131(str, "GM_deleteValue");
        if (str2 == null) {
            return;
        }
        try {
            String str4 = m7131 + "~" + str2;
            String.valueOf(this.f9254.getId());
            String string = sharedPreferences.getString(str4, null);
            if (TextUtils.isEmpty(string)) {
                try {
                    jSONObject = new JSONObject();
                } catch (Throwable th2) {
                    th = th2;
                    lz2Var = this;
                    lz2Var.m7122(m7131, "GM_deleteValue", th.getMessage());
                }
            } else {
                jSONObject = new JSONObject(string);
            }
            String string2 = jSONObject.has(Constants.ScionAnalytics.MessageType.DATA_MESSAGE) ? jSONObject.getString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE) : null;
            SharedPreferences.Editor editor = this.f9271;
            if (editor == null) {
                editor = sharedPreferences.edit();
                this.f9271 = editor;
            }
            editor.remove(str4);
            m7132();
            lz2Var = this;
            try {
                lz2Var.m7121(m7131, str2, string2, null, str3);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                lz2Var.m7122(m7131, "GM_deleteValue", th.getMessage());
            }
        } catch (Throwable th4) {
            th = th4;
            lz2Var = this;
        }
    }

    @JavascriptInterface
    public void deleteValues(String str, String str2, String str3) {
        lz2 lz2Var;
        Throwable th;
        JSONObject jSONObject;
        String str4;
        SharedPreferences sharedPreferences = this.f9253;
        String m7131 = m7131(str, "GM_deleteValues");
        try {
            JSONArray jSONArray = new JSONArray(str2);
            if (jSONArray.length() > 0) {
                m7132();
                this.f9271 = sharedPreferences.edit();
                String.valueOf(this.f9254.getId());
                int i2 = 0;
                while (i2 < jSONArray.length()) {
                    String string = jSONArray.getString(i2);
                    if (string == null) {
                        lz2Var = this;
                        str4 = str3;
                    } else {
                        String str5 = m7131 + "~" + string;
                        String string2 = sharedPreferences.getString(str5, null);
                        if (TextUtils.isEmpty(string2)) {
                            try {
                                jSONObject = new JSONObject();
                            } catch (Throwable th2) {
                                th = th2;
                                lz2Var = this;
                                lz2Var.m7122(m7131, "GM_deleteValues", th.getMessage());
                                return;
                            }
                        } else {
                            jSONObject = new JSONObject(string2);
                        }
                        String string3 = jSONObject.has(Constants.ScionAnalytics.MessageType.DATA_MESSAGE) ? jSONObject.getString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE) : null;
                        this.f9271.remove(str5);
                        lz2Var = this;
                        str4 = str3;
                        try {
                            lz2Var.m7121(m7131, string, string3, null, str4);
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            lz2Var.m7122(m7131, "GM_deleteValues", th.getMessage());
                            return;
                        }
                    }
                    i2++;
                    this = lz2Var;
                    str3 = str4;
                }
                lz2Var = this;
                lz2Var.m7132();
            }
        } catch (Throwable th4) {
            th = th4;
            lz2Var = this;
        }
    }

    @JavascriptInterface
    public void download(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3) {
        m7129(m7131(str, "GM_download"), "GM_download", str2, str3, null, str4, str5, str6, str7, z, z2, z3);
    }

    @JavascriptInterface
    public void downloadAndMerge(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, boolean z3) {
        m7129(m7131(str, "GM_downloadAndMerge"), "GM_downloadAndMerge", str2, str3, d43.m4429(str4), str5, str6, str7, str8, z, z2, z3);
    }

    @JavascriptInterface
    public void endSetValues(String str) {
        m7131(str, "GM_setValue", "GM_setValues");
        m7132();
    }

    @JavascriptInterface
    public void focusTab(String str) {
        String m7131 = m7131(str, "window.focus");
        try {
            p7.m8078().m8117(new bt1(20, this, m7131));
        } catch (Throwable th) {
            m7122(m7131, "window.focus", th.getMessage());
        }
    }

    @JavascriptInterface
    public String getAllTabData(String str) {
        String m7131 = m7131(str, "GM_getTabs");
        try {
            JSONObject jSONObject = new JSONObject();
            String str2 = m7131 + "_";
            for (Map.Entry entry : f9213.entrySet()) {
                if (((String) entry.getKey()).startsWith(str2)) {
                    jSONObject.put(((String) entry.getKey()).substring(str2.length()), entry.getValue());
                }
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            this.m7122(m7131, "GM_getTabs", th.getMessage());
            return "{}";
        }
    }

    @JavascriptInterface
    public int getCurrentTabId(String str) {
        m7131(str, new String[0]);
        return this.f9254.getId();
    }

    @JavascriptInterface
    public int getDocumentGeneration() {
        return this.f9260.get();
    }

    @JavascriptInterface
    public String getResourceData(String str, String str2) {
        byte[] m6447;
        String m7131 = m7131(str, "GM_getResourceURL");
        k13 m6389 = k13.m6389(this.f9252);
        Resource m6436 = m6389.m6436(m7131, str2);
        if (m6436 == null || m6436.isHashMismatch()) {
            return "";
        }
        boolean isTextContent = m6436.isTextContent();
        if (isTextContent) {
            String content = m6436.getContent();
            m6447 = content == null ? null : content.getBytes(StandardCharsets.UTF_8);
        } else {
            m6447 = m6389.m6447(m6436);
        }
        if (m6447 == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            String contentType = m6436.getContentType();
            String lowerCase = contentType == null ? "" : contentType.trim().toLowerCase(Locale.ROOT);
            int indexOf = lowerCase.indexOf(59);
            if (indexOf >= 0) {
                lowerCase = lowerCase.substring(0, indexOf).trim();
            }
            if (!lowerCase.matches("[a-z0-9!#$&^_.+-]+/[a-z0-9!#$&^_.+-]+")) {
                lowerCase = isTextContent ? "text/plain" : "application/octet-stream";
            }
            if (isTextContent) {
                lowerCase = lowerCase.concat(";charset=utf-8");
            }
            return jSONObject.put("type", lowerCase).put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, Base64.encodeToString(m6447, 2)).toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    @JavascriptInterface
    public String getResourceText(String str, String str2) {
        Resource m6436 = k13.m6389(this.f9252).m6436(m7131(str, "GM_getResourceText"), str2);
        return (m6436 == null || m6436.isHashMismatch()) ? "" : d43.m4429(m6436.getContent(), "");
    }

    @JavascriptInterface
    public String getScriptInfo(String str) {
        String m7131 = m7131(str, new String[0]);
        try {
            UserScript m6441 = k13.m6389(this.f9252).m6441(m7131);
            if (m6441 != null) {
                return m6441.getInfo(this.f9254.isIncognito());
            }
            throw new Exception(m7131 + " not found");
        } catch (Throwable th) {
            m7122(m7131, "GM_info", "Error creating script info: " + th.getMessage());
            return "{}";
        }
    }

    @JavascriptInterface
    public String getTabData(String str, boolean z) {
        ConcurrentHashMap concurrentHashMap;
        Object obj;
        String m7131 = m7131(str, "GM_getTab");
        try {
            String str2 = m7131 + "_" + String.valueOf(this.f9254.getId());
            concurrentHashMap = f9213;
            obj = concurrentHashMap.get(str2);
        } catch (Throwable th) {
            m7122(m7131, "GM_getTab", th.getMessage());
        }
        if (!z) {
            if (obj != null) {
                return obj.toString();
            }
            return "{}";
        }
        JSONObject jSONObject = new JSONObject();
        String str3 = m7131 + "_";
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (((String) entry.getKey()).startsWith(str3)) {
                jSONObject.put(((String) entry.getKey()).substring(str3.length()), entry.getValue());
            }
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String getValue(String str, String str2) {
        String m7131 = m7131(str, "GM_getValue", "GM_getValues");
        if (str2 == null) {
            return null;
        }
        try {
            String string = this.f9253.getString(m7131 + "~" + str2, null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new JSONObject(string).getString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        } catch (Throwable th) {
            m7122(m7131, "GM_getValue", th.getMessage());
            return null;
        }
    }

    @JavascriptInterface
    public boolean isIncognito(String str) {
        m7131(str, new String[0]);
        return this.f9254.isIncognito();
    }

    @JavascriptInterface
    public String listCookies(String str, String str2, String str3) {
        String m7131 = m7131(str, "GM_cookie");
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String m7101 = m7101(jSONObject, str3);
            JSONArray jSONArray = new JSONArray();
            Iterator it = m7088(m7101).iterator();
            while (it.hasNext()) {
                JSONObject jSONObject2 = (JSONObject) it.next();
                if (jSONObject2.has("path")) {
                    if (!m7081(jSONObject2, jSONObject)) {
                    }
                    jSONArray.put(jSONObject2);
                } else if (!jSONObject.has("name") || Objects.equals(jSONObject.optString("name"), jSONObject2.optString("name"))) {
                    String lowerCase = jSONObject.optString("domain", "").toLowerCase(Locale.ROOT);
                    if (lowerCase.startsWith(".")) {
                        lowerCase = lowerCase.substring(1);
                    }
                    m7101.getClass();
                    sw0 sw0Var = new sw0();
                    sw0Var.m9195(null, m7101);
                    String str4 = sw0Var.m9194().f14279;
                    if (!lowerCase.isEmpty() && !str4.equals(lowerCase)) {
                        if (!str4.endsWith("." + lowerCase)) {
                        }
                    }
                    jSONArray.put(jSONObject2);
                }
            }
            return jSONArray.toString();
        } catch (Exception e) {
            this.m7122(m7131, "GM_cookie.list", "Error listing cookies: " + e.getMessage());
            return "{\"error\":" + JSONObject.quote(e.getMessage()) + "}";
        }
    }

    @JavascriptInterface
    public String listValues(String str) {
        String m7131 = m7131(str, "GM_listValues");
        try {
            String str2 = m7131 + "~";
            int length = str2.length();
            Set<String> keySet = this.f9253.getAll().keySet();
            JSONArray jSONArray = new JSONArray();
            for (String str3 : keySet) {
                if (str3.startsWith(str2)) {
                    jSONArray.put(str3.substring(length));
                }
            }
            return jSONArray.toString();
        } catch (Throwable th) {
            this.m7122(m7131, "GM_listValues", th.getMessage());
            return "[]";
        }
    }

    @JavascriptInterface
    public void log(String str, String str2, String str3) {
        m7134(m7131(str, "GM_log"), UserScriptLog.LEVEL_INFO, str2, str3, false);
    }

    @JavascriptInterface
    public void logError(String str, String str2, String str3) {
        Long l;
        String m7131 = m7131(str, new String[0]);
        m7122(m7131, str2, str3);
        if (!UserScript.RUN_AT_CONTEXT_MENU.equals(str2) || (l = (Long) this.f9272.remove(m7131)) == null || SystemClock.uptimeMillis() > l.longValue()) {
            return;
        }
        m7130(m7131, str3);
    }

    @JavascriptInterface
    public void logPermissionDenied(String str, String str2, String str3) {
        String m7131 = m7131(str, new String[0]);
        zw1.m10437("[Script:", m7131, "] [Method:", str2, "]").append(str3);
        m7134(m7131, UserScriptLog.LEVEL_ERROR, str2, str3, true);
    }

    @JavascriptInterface
    public boolean multiDownload(String str, String str2) {
        String str3;
        String m7131 = m7131(str, "GM_multiDownload");
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONArray optJSONArray = jSONObject.optJSONArray("urls");
            if (optJSONArray == null) {
                str3 = "No URL list provided";
            } else {
                JSONArray optJSONArray2 = jSONObject.optJSONArray("filenames");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i2 = 0;
                boolean z = false;
                while (true) {
                    if (i2 >= optJSONArray.length()) {
                        break;
                    }
                    String optString = optJSONArray.optString(i2, "");
                    if (!TextUtils.isEmpty(optString)) {
                        arrayList.add(optString);
                        String optString2 = optJSONArray2 != null ? optJSONArray2.optString(i2, "") : "";
                        arrayList3.add(optString2);
                        if (!TextUtils.isEmpty(optString2)) {
                            z = true;
                        }
                    }
                    i2++;
                }
                if (arrayList.isEmpty()) {
                    str3 = "No valid URL provided";
                } else {
                    if (z) {
                        arrayList2.addAll(arrayList3);
                    }
                    HashMap hashMap = new HashMap();
                    JSONObject optJSONObject = jSONObject.optJSONObject("headers");
                    if (optJSONObject != null) {
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            Object opt = optJSONObject.opt(next);
                            hashMap.put(next, (opt == null || opt == JSONObject.NULL) ? "" : String.valueOf(opt));
                        }
                    }
                    String optString3 = jSONObject.optString("referer", "");
                    if (TextUtils.isEmpty(optString3)) {
                        optString3 = jSONObject.optString("referrer", "");
                    }
                    String str4 = optString3;
                    String optString4 = jSONObject.optString("cookies", "");
                    if (TextUtils.isEmpty(optString4)) {
                        optString4 = jSONObject.optString("cookie", "");
                    }
                    String str5 = optString4;
                    String optString5 = jSONObject.optString("userAgent", "");
                    if (TextUtils.isEmpty(optString5)) {
                        optString5 = jSONObject.optString("user-agent", "");
                    }
                    if (TextUtils.isEmpty(optString5)) {
                        optString5 = jSONObject.optString("useragent", "");
                    }
                    String str6 = optString5;
                    Activity appActivity = this.f9254.getAppActivity();
                    if (appActivity != null) {
                        return rz0.m9027(appActivity, arrayList, arrayList2, hashMap, str4, str5, str6, jSONObject.optBoolean("useProxy", false), jSONObject.optBoolean("secureUri", false), m7131);
                    }
                    str3 = "Activity is not available";
                }
            }
            m7122(m7131, "GM_multiDownload", str3);
            return false;
        } catch (Throwable th) {
            m7122(m7131, "GM_multiDownload", "Error initiating multi download: " + d43.m4429(th.getMessage(), "Some error occurred"));
            return false;
        }
    }

    @JavascriptInterface
    public int openInTab(final String str, String str2, final String str3, final boolean z, final int i2, final boolean z2) {
        final String m7131 = m7131(str2, "GM_openInTab", "GM_notification");
        try {
            return ((Integer) p7.m8078().m8115(new f62() { // from class: i.fy2
                @Override // i.f62
                public final Object run() {
                    String str4 = str;
                    String str5 = m7131;
                    String str6 = str3;
                    boolean z3 = z;
                    int i3 = i2;
                    boolean z4 = z2;
                    lz2 lz2Var = lz2.this;
                    LightningView lightningView = lz2Var.f9254;
                    try {
                        return Integer.valueOf(lightningView.getUserscriptUIMethods().openTabForUserscript(lightningView.getId(), str4, str5, str6, z3, i3, z4));
                    } catch (Exception e) {
                        lz2Var.m7122(str5, "GM_openInTab", e.getMessage());
                        return -1;
                    }
                }
            }, -1L, -1)).intValue();
        } catch (Throwable th) {
            m7122(m7131, "GM_openInTab", th.getMessage());
            return -1;
        }
    }

    @JavascriptInterface
    public boolean registerMenuItem(String str, String str2, String str3, String str4, String str5, boolean z) {
        String m7131 = m7131(str, "GM_registerMenuCommand");
        try {
        } catch (Throwable th) {
            m7122(m7131, "GM_registerMenuCommand", th.getMessage());
        }
        if (this.f9254.isUserscriptInjectedMenuSupported()) {
            this.f9254.registerUserscriptMenuItem(m7131, str3, str2, str5, str4, z, this);
            return true;
        }
        m7122(m7131, "GM_registerMenuCommand", "Menu injection by Userscripts is not enabled in Browser toolbar or Shortcut menu strip");
        return false;
    }

    @JavascriptInterface
    public String registerValueChangeListener(String str, String str2, String str3) {
        String m7131 = m7131(str2, "GM_addValueChangeListener");
        try {
            Map map = (Map) ((Map) f9211.computeIfAbsent(m7131 + "_" + str3, new si1(25))).computeIfAbsent(String.valueOf(this.f9254.getId()), new si1(24));
            String valueOf = String.valueOf(f9232.incrementAndGet());
            map.put(valueOf, new kz2(this, str));
            return valueOf;
        } catch (Throwable th) {
            m7122(m7131, "GM_registerValueChangeListener", th.getMessage());
            return "-1";
        }
    }

    @JavascriptInterface
    public String resolveScriptToken(String str) {
        UserScript m7112 = m7112(str);
        if (m7112 == null) {
            return null;
        }
        return m7112.getScriptId();
    }

    @JavascriptInterface
    public void saveTabData(String str, String str2) {
        String m7131 = m7131(str, "GM_saveTab");
        try {
            String valueOf = String.valueOf(this.f9254.getId());
            String str3 = m7131 + "_" + valueOf;
            Object nextValue = new JSONTokener(str2).nextValue();
            if (nextValue instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) nextValue;
                if (!jSONObject.has("tabId")) {
                    jSONObject.put("tabId", valueOf);
                }
            } else if (!(nextValue instanceof JSONArray)) {
                throw new JSONException("GM_saveTab needs an object or an array");
            }
            f9213.put(str3, nextValue);
        } catch (Throwable th) {
            m7122(m7131, "GM_saveTab", th.getMessage());
        }
    }

    @JavascriptInterface
    public void scriptExecuted(String str) {
        try {
            k13.m6389(this.f9252).m6455(m7131(str, new String[0]));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (java.security.MessageDigest.isEqual(r10.getBytes(r0), r9.f9251.getBytes(r0)) == false) goto L7;
     */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void sendHttpRequest(String str, String str2, String str3) {
        if (!this.f9250 && str != null) {
            Charset charset = StandardCharsets.UTF_8;
        }
        str = m7131(str, "GM_xmlhttpRequest");
        String str4 = str;
        String m5296 = f30.m5296(str4, "_", str2);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f9258.add(m5296);
        f9224.execute(new ty2(this, str3, str2, str4, m5296, true, elapsedRealtime));
    }

    @JavascriptInterface
    public void setClipboard(String str, String str2, boolean z) {
        String m7131 = m7131(str, "GM_setClipboard");
        try {
            if (d43.m4371(this.f9252, str2, z)) {
            } else {
                throw new Exception("Failed to copy data to clipboard");
            }
        } catch (Throwable th) {
            m7122(m7131, "GM_setClipboard", th.getMessage());
        }
    }

    @JavascriptInterface
    public String setCookie(String str, String str2, String str3) {
        String m7131 = m7131(str, "GM_cookie");
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String m7101 = m7101(jSONObject, str3);
            String optString = jSONObject.optString("name", null);
            String optString2 = jSONObject.optString("value", "");
            String lowerCase = d43.m4429(jSONObject.optString("domain", null)).toLowerCase(Locale.ROOT);
            String optString3 = jSONObject.optString("path", "/");
            boolean optBoolean = jSONObject.optBoolean("secure", false);
            boolean optBoolean2 = jSONObject.optBoolean("httpOnly", false);
            long optLong = jSONObject.optLong("expirationDate", 0L);
            if (optString == null || optString.isEmpty()) {
                return "Cookie name is required";
            }
            if (m7101 == null || m7101.isEmpty()) {
                return "No URL available to set cookie";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(optString);
            sb.append("=");
            sb.append(optString2);
            if (lowerCase != null && !lowerCase.isEmpty()) {
                sb.append("; domain=");
                sb.append(lowerCase);
            }
            sb.append("; path=");
            sb.append(optString3);
            if (optBoolean) {
                sb.append("; Secure");
            }
            if (optBoolean2) {
                sb.append("; HttpOnly");
            }
            if (optLong > 0) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
                sb.append("; expires=");
                sb.append(simpleDateFormat.format(new Date(optLong * 1000)));
            }
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setCookie(m7101, sb.toString());
            cookieManager.flush();
            return null;
        } catch (Throwable th) {
            String str4 = "Error setting cookie: " + th.getMessage();
            m7122(m7131, "GM_cookie.set", str4);
            return str4;
        }
    }

    @JavascriptInterface
    public void setValue(String str, String str2, String str3, String str4) {
        lz2 lz2Var;
        Throwable th;
        String string;
        String m7131 = m7131(str, "GM_setValue", "GM_setValues");
        if (str2 != null) {
            try {
                SharedPreferences.Editor editor = this.f9271;
                SharedPreferences sharedPreferences = this.f9253;
                if (editor == null) {
                    try {
                        this.f9271 = sharedPreferences.edit();
                    } catch (Throwable th2) {
                        th = th2;
                        lz2Var = this;
                        lz2Var.m7122(m7131, "GM_setValue", th.getMessage());
                    }
                }
                String str5 = m7131 + "~" + str2;
                String valueOf = String.valueOf(this.f9254.getId());
                String string2 = sharedPreferences.getString(str5, null);
                JSONObject jSONObject = TextUtils.isEmpty(string2) ? new JSONObject() : new JSONObject(string2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("updater", valueOf);
                jSONObject2.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, str3);
                this.f9271.putString(str5, jSONObject2.toString());
                string = jSONObject.has(Constants.ScionAnalytics.MessageType.DATA_MESSAGE) ? jSONObject.getString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE) : null;
                lz2Var = this;
            } catch (Throwable th3) {
                th = th3;
                lz2Var = this;
            }
            try {
                lz2Var.m7121(m7131, str2, string, str3, str4);
            } catch (Throwable th4) {
                th = th4;
                th = th;
                lz2Var.m7122(m7131, "GM_setValue", th.getMessage());
            }
        }
    }

    @JavascriptInterface
    public boolean shouldRelayWebResource(String str) {
        return d43.m4307(m7110(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0217  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void showNotification(String str, String str2, final String str3, String str4, final String str5, final boolean z, boolean z2, boolean z3, int i2, String str6) {
        final String str7;
        final bz2 bz2Var;
        String str8;
        final String m7131 = m7131(str, "GM_notification");
        String m5296 = f30.m5296(m7131, "~", str2);
        bz2 bz2Var2 = null;
        try {
            final n22 m7457 = n22.m7457(str2);
            if (z2) {
                try {
                    p7.m8078().m8117(new gy2(this, this.f9254.getId(), m7131));
                } catch (Throwable th) {
                    m7122(m7131, "GM_notification", th.getMessage());
                }
            }
            if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4) && TextUtils.isEmpty(str5)) {
                if (z) {
                    String str9 = m7457.f9970;
                    int i3 = this.f9260.get();
                    Locale locale = Locale.ROOT;
                    m7106(i3, str9, "window.notificationDoneCallback(" + JSONObject.quote(m7131) + ", " + JSONObject.quote(m7457.f9969) + ")");
                    return;
                }
                return;
            }
            String valueOf = String.valueOf(this.f9254.getId());
            try {
                bz2 m7090 = m7090(z, i2, m7131, m5296, str6);
                str7 = m5296;
                m7131 = m7131;
                try {
                    Intent action = new Intent(this.f9252, (Class<?>) UserscriptNotificationActivity.class).setAction(Long.toString(System.currentTimeMillis()));
                    action.putExtra("extra_notification_id", str2);
                    action.putExtra("extra_script_id", m7131);
                    action.putExtra("tabId", valueOf);
                    action.putExtra("notificationRevision", m7090.f3506);
                    action.putExtra("replyAction", "idmp.userscript.notification.CLICK");
                    Context context = this.f9252;
                    AtomicInteger atomicInteger = f9228;
                    int incrementAndGet = atomicInteger.incrementAndGet();
                    HashMap hashMap = d43.O;
                    PendingIntent activity = PendingIntent.getActivity(context, incrementAndGet, action, 201326592);
                    Intent intent = new Intent("idmp.userscript.notification.DISMISS").setPackage(this.f9252.getPackageName());
                    intent.putExtra("extra_notification_id", str2);
                    intent.putExtra("extra_script_id", m7131);
                    intent.putExtra("tabId", valueOf);
                    intent.putExtra("notificationRevision", m7090.f3506);
                    PendingIntent broadcast = PendingIntent.getBroadcast(this.f9252, atomicInteger.incrementAndGet(), intent, 201326592);
                    Context context2 = this.f9252;
                    if (z3) {
                        try {
                            rz0.m9022(context2);
                            str8 = "idm_plus_userscript_silent_notification";
                        } catch (Throwable th2) {
                            th = th2;
                            bz2Var2 = m7090;
                            if (bz2Var2 != null) {
                            }
                            m7122(m7131, "GM_notification", th.getMessage());
                        }
                    } else {
                        rz0.m9022(context2);
                        str8 = "idm_plus_userscript_notification";
                    }
                    final String str10 = m7131;
                    try {
                        final kq1 kq1Var = new kq1(this.f9252, str8);
                        kq1Var.f8519 = kq1.m6569(str4 != null ? str4 : "");
                        kq1Var.f8520 = kq1.m6569(str3 != null ? str3 : "");
                        kq1Var.f8530.icon = android.R.drawable.ic_dialog_info;
                        kq1Var.m6574(16, true);
                        kq1Var.f8524 = activity;
                        kq1Var.f8530.deleteIntent = broadcast;
                        kq1Var.m6574(8, true);
                        if (z3) {
                            try {
                                kq1Var.f8523 = -1;
                                Notification notification = kq1Var.f8530;
                                notification.sound = null;
                                notification.audioStreamType = -1;
                                notification.audioAttributes = jq1.m6347(jq1.m6345(jq1.m6348(jq1.m6346(), 4), 5));
                            } catch (Throwable th3) {
                                th = th3;
                                bz2Var2 = m7090;
                                m7131 = str10;
                                if (bz2Var2 != null) {
                                    O(bz2Var2);
                                }
                                m7122(m7131, "GM_notification", th.getMessage());
                            }
                        } else {
                            kq1Var.f8523 = 0;
                        }
                        if (i2 > 0) {
                            kq1Var.f8534 = i2;
                        }
                        final int i4 = m7090.f3507;
                        try {
                            m7139(str10, str7, m7090, kq1Var, false);
                            m7131 = str10;
                            str7 = str7;
                            bz2Var = m7090;
                            if (str5 != null) {
                                try {
                                    if (str5.startsWith("http://") || str5.startsWith("https://")) {
                                        str10 = m7131;
                                        try {
                                            Callable callable = new Callable() { // from class: i.qy2
                                                /* JADX WARN: Multi-variable type inference failed */
                                                /* JADX WARN: Type inference failed for: r1v1, types: [i.mq1, i.hq1] */
                                                @Override // java.util.concurrent.Callable
                                                public final Object call() {
                                                    Bitmap m7065;
                                                    lz2 lz2Var = lz2.this;
                                                    String str11 = str7;
                                                    bz2 bz2Var3 = bz2Var;
                                                    String str12 = str5;
                                                    kq1 kq1Var2 = kq1Var;
                                                    String str13 = str3;
                                                    String str14 = str10;
                                                    try {
                                                        if (!lz2Var.f9250 && lz2Var.f9261.get(str11) == bz2Var3 && (m7065 = lz2.m7065(str12, bz2Var3)) != null) {
                                                            kq1Var2.m6575(m7065);
                                                            ?? mq1Var = new mq1();
                                                            IconCompat iconCompat = new IconCompat(1);
                                                            iconCompat.f1036 = m7065;
                                                            mq1Var.f6808 = iconCompat;
                                                            mq1Var.f9749 = kq1.m6569(str13);
                                                            mq1Var.f9746 = true;
                                                            kq1Var2.m6573(mq1Var);
                                                            if (!lz2Var.m7139(str14, str11, bz2Var3, kq1Var2, true)) {
                                                                m7065.recycle();
                                                            }
                                                        }
                                                    } catch (Exception unused) {
                                                    } catch (Throwable th4) {
                                                        bz2Var3.m3874();
                                                        throw th4;
                                                    }
                                                    bz2Var3.m3874();
                                                    return null;
                                                }
                                            };
                                            m7131 = str10;
                                            FutureTask futureTask = new FutureTask(callable);
                                            synchronized (bz2Var) {
                                                try {
                                                    synchronized (bz2Var) {
                                                        try {
                                                            if (!bz2Var.f3504) {
                                                                bz2Var.f3505 = futureTask;
                                                                try {
                                                                    f9216.execute(futureTask);
                                                                } catch (RejectedExecutionException unused) {
                                                                    bz2Var.m3874();
                                                                    futureTask.cancel(false);
                                                                }
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    throw th4;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            m7131 = str10;
                                            bz2Var2 = bz2Var;
                                            if (bz2Var2 != null) {
                                            }
                                            m7122(m7131, "GM_notification", th.getMessage());
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    bz2Var2 = bz2Var;
                                    if (bz2Var2 != null && this.f9261.remove(str7, bz2Var2)) {
                                        O(bz2Var2);
                                    }
                                    m7122(m7131, "GM_notification", th.getMessage());
                                }
                            }
                            if (i2 > 0) {
                                Runnable runnable = new Runnable() { // from class: i.ry2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        lz2 lz2Var = lz2.this;
                                        String str11 = str7;
                                        bz2 bz2Var3 = bz2Var;
                                        int i5 = i4;
                                        String str12 = m7131;
                                        boolean z4 = z;
                                        n22 n22Var = m7457;
                                        synchronized (lz2.f9210) {
                                            if (lz2Var.f9261.remove(str11, bz2Var3)) {
                                                lz2.O(bz2Var3);
                                                try {
                                                    lz2Var.f9255.cancel(i5);
                                                } catch (RuntimeException e) {
                                                    lz2Var.m7122(str12, "GM_notification", e.getMessage());
                                                }
                                                if (z4) {
                                                    try {
                                                        String str13 = n22Var.f9970;
                                                        int i6 = lz2Var.f9260.get();
                                                        Locale locale2 = Locale.ROOT;
                                                        lz2Var.m7106(i6, str13, "window.notificationDoneCallback(" + JSONObject.quote(str12) + ", " + JSONObject.quote(n22Var.f9969) + ")");
                                                    } catch (RuntimeException e2) {
                                                        lz2Var.m7122(str12, "GM_notification", e2.getMessage());
                                                    }
                                                }
                                            }
                                        }
                                    }
                                };
                                long j = i2;
                                synchronized (bz2Var) {
                                    if (!bz2Var.f3504) {
                                        f9214.postAtTime(runnable, bz2Var, SystemClock.uptimeMillis() + j);
                                    }
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            m7131 = str10;
                            str7 = str7;
                            bz2Var = m7090;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        bz2Var = m7090;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    bz2Var = m7090;
                }
            } catch (Throwable th10) {
                th = th10;
                str7 = m5296;
                m7131 = m7131;
            }
        } catch (Throwable th11) {
            th = th11;
            str7 = m5296;
            if (bz2Var2 != null) {
            }
            m7122(m7131, "GM_notification", th.getMessage());
        }
    }

    @JavascriptInterface
    public void startSetValues(String str) {
        m7131(str, "GM_setValue", "GM_setValues");
        m7132();
        this.f9271 = this.f9253.edit();
    }

    @JavascriptInterface
    public void unregisterMenuCommand(String str, String str2) {
        String m7131 = m7131(str, "GM_unregisterMenuCommand");
        try {
            this.f9254.unregisterUserscriptMenuItem(m7131, str2);
        } catch (Throwable th) {
            m7122(m7131, "GM_unregisterMenuCommand", th.getMessage());
        }
    }

    @JavascriptInterface
    public void unregisterValueChangeListener(String str, String str2, String str3) {
        Map map;
        String m7131 = m7131(str, "GM_removeValueChangeListener");
        try {
            String valueOf = String.valueOf(this.f9254.getId());
            Map map2 = (Map) f9211.get(m7131 + "_" + str2);
            if (map2 == null || (map = (Map) map2.get(valueOf)) == null) {
                return;
            }
            map.remove(str3);
            if (map.isEmpty()) {
                map2.remove(valueOf);
            }
        } catch (Throwable th) {
            m7122(m7131, "GM_unregisterValueChangeListener", th.getMessage());
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final bz2 m7090(boolean z, int i2, String str, String str2, String str3) {
        String str4;
        bz2 bz2Var;
        jz2 jz2Var;
        bz2 bz2Var2;
        lz2 lz2Var;
        if (TextUtils.isEmpty(str3)) {
            str4 = null;
        } else {
            str4 = str + (char) 0 + str3;
        }
        ci0 ci0Var = f9210;
        synchronized (ci0Var) {
            bz2Var = (bz2) this.f9261.get(str2);
            jz2Var = str4 != null ? (jz2) ci0Var.get(str4) : null;
            bz2Var2 = new bz2(jz2Var != null ? jz2Var.f8070 : bz2Var != null ? bz2Var.f3507 : f9229.incrementAndGet(), str4, z, i2);
            this.f9261.put(str2, bz2Var2);
            if (str4 != null) {
                ci0Var.put(str4, new jz2(bz2Var2.f3507, this, str2, bz2Var2));
            }
            if (jz2Var != null && (lz2Var = (lz2) jz2Var.f8069.get()) != null) {
                lz2Var.f9261.remove(jz2Var.f8071, jz2Var.f8068);
            }
        }
        O(bz2Var);
        if (jz2Var != null) {
            O(jz2Var.f8068);
        }
        if (this.f9250 && this.f9261.remove(str2, bz2Var2)) {
            O(bz2Var2);
        }
        return bz2Var2;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m7091() {
        synchronized (this.f9249) {
            this.f9249.clear();
            this.f9246.clear();
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            mi1 mi1Var = this.f9239;
            this.f9247 = null;
            this.f9239 = null;
            if (mi1Var != null) {
                try {
                    f9226.getClass();
                    mi1Var.dismiss();
                } catch (RuntimeException unused) {
                }
            }
        } else {
            p7.m8078().m8117(new ky2(this, 0));
        }
        Iterator it = this.f9256.values().iterator();
        while (it.hasNext()) {
            ((iz2) it.next()).m6175();
        }
        this.f9256.clear();
        Iterator it2 = this.f9265.entrySet().iterator();
        while (it2.hasNext()) {
            xm xmVar = (xm) this.f9265.remove(((Map.Entry) it2.next()).getKey());
            if (xmVar != null) {
                xmVar.cancel();
            }
        }
        this.f9265.clear();
        this.O.clear();
        this.f9266.clear();
        this.f9258.clear();
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m7092(String str) {
        xm xmVar;
        String m5288 = f30.m5288(":", str, ":");
        for (String str2 : this.f9265.keySet()) {
            if (str2.contains(m5288) && (xmVar = (xm) this.f9265.remove(str2)) != null) {
                this.O.remove(str2);
                xmVar.cancel();
            }
        }
        for (Map.Entry entry : this.f9256.entrySet()) {
            if (((String) entry.getKey()).contains(m5288)) {
                ((iz2) entry.getValue()).m6175();
            }
        }
        synchronized (this.f9249) {
            Iterator it = this.f9249.values().iterator();
            while (it.hasNext()) {
                yy2 yy2Var = (yy2) it.next();
                yy2Var.f17032.keySet().removeIf(new yg0(2, this, m5288));
                if (yy2Var.f17032.isEmpty() && yy2Var != this.f9247) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m7093() {
        k13 m6389 = k13.m6389(this.f9252);
        for (az2 az2Var : this.f9237.values()) {
            m6389.m6418(az2Var);
            if (az2Var.f2931) {
                rz0.m8947(az2Var);
            }
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final String m7094(g13 g13Var) {
        String str = g13Var.f5878;
        m7140();
        String str2 = m7100(str) == null ? null : (String) this.f9243.get(str);
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        return "(function(__idmScriptToken){\n" + g13Var.f5879 + "\n})(" + JSONObject.quote(str2) + ");\n";
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final List m7095(List list) {
        if (list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String m7094 = m7094((g13) it.next());
            if (!m7094.isEmpty()) {
                arrayList.add(m7094);
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m7096(dz2 dz2Var) {
        boolean z;
        synchronized (this.f9238) {
            if (!this.f9250 && this.f9267 == dz2Var && dz2Var.f4748) {
                synchronized (dz2Var) {
                    try {
                        z = dz2Var.f4753;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z && this.f9268 != this.f9260.get()) {
                    p7.m8078().m8117(new bt1(19, this, dz2Var));
                }
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7097(String str, long j, int i2, int i3, String str2) {
        long j2;
        int i4;
        int i5;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (i2 <= 0) {
            j2 = 60000;
        } else {
            long max = i2 - Math.max(0L, elapsedRealtime - j);
            if (max <= 0) {
                throw new SocketTimeoutException("Request timeout");
            }
            j2 = max;
        }
        iz2 iz2Var = new iz2();
        if (this.f9256.putIfAbsent(str, iz2Var) != null) {
            vk0.m9708("A SOCKS proxy request with this id is already waiting");
            return;
        }
        try {
            if (this.f9250 || this.f9266.contains(str) || !m7125(str2) || i3 != (i4 = this.f9260.get()) || m7060(str2) != i4) {
                throw new InterruptedException("Request aborted");
            }
            ReentrantLock reentrantLock = f9215;
            if (!reentrantLock.tryLock(j2, TimeUnit.MILLISECONDS)) {
                if (i2 <= 0) {
                    throw new IOException("SOCKS proxy authentication is busy with another request");
                }
                throw new SocketTimeoutException("Request timeout");
            }
            if (this.f9250 || this.f9266.contains(str) || !m7125(str2) || i3 != (i5 = this.f9260.get()) || m7060(str2) != i5) {
                reentrantLock.unlock();
                throw new InterruptedException("Request aborted");
            }
            this.f9256.remove(str, iz2Var);
            synchronized (iz2Var) {
                iz2Var.f7470 = false;
                Thread.interrupted();
            }
        } catch (Throwable th) {
            this.f9256.remove(str, iz2Var);
            synchronized (iz2Var) {
                iz2Var.f7470 = false;
                Thread.interrupted();
                throw th;
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7098(String str) {
        rz0.m8947(this);
        dz2 dz2Var = this.f9263;
        if (dz2Var == null || !Objects.equals(dz2Var.f4759, str)) {
            k13.m6389(this.f9252).m6418(this);
        }
        this.f9260.incrementAndGet();
        this.f9268 = -1;
        this.f9262 = str;
        m7093();
        this.f9237.clear();
        m7091();
        if (TextUtils.isEmpty(str)) {
            this.f9267 = null;
            this.f9263 = null;
            return;
        }
        dz2 dz2Var2 = this.f9263;
        if (dz2Var2 == null || !Objects.equals(dz2Var2.f4759, str)) {
            dz2Var2 = m7107(str);
        }
        this.f9267 = dz2Var2;
        this.f9263 = null;
        m7138(dz2Var2);
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final String m7099(int i2) {
        String str;
        if (!this.f9236) {
            synchronized (this.f9238) {
                dz2 dz2Var = this.f9267;
                str = dz2Var != null ? dz2Var.f4745 : null;
            }
            return str;
        }
        for (az2 az2Var : this.f9237.values()) {
            if (az2Var.f2931 && az2Var.f2929 == i2) {
                return az2Var.f2930;
            }
        }
        return null;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final UserScript m7100(String str) {
        UserScript m6441;
        if (this.f9250 || TextUtils.isEmpty(str) || (m6441 = k13.m6389(this.f9252).m6441(str)) == null || m6441.getId() <= 0 || !m6441.shouldSelect(null, true, this.f9254.isIncognito())) {
            return null;
        }
        return m6441;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014c  */
    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m7101(JSONObject jSONObject, String str) {
        String str2;
        tw0 m9194;
        tw0 m91942;
        tw0 m91943;
        WebsiteSettingsInfo m4679;
        boolean z;
        if (!m7086(m7118())) {
            throw new SecurityException("Cookies are off for this tab");
        }
        if (!this.f9236) {
            throw new SecurityException("GM_cookie needs an updated Android System WebView");
        }
        tw0 tw0Var = null;
        az2 az2Var = str == null ? null : (az2) this.f9237.get(str);
        if (az2Var == null || az2Var.f2929 != this.f9260.get()) {
            str2 = null;
        } else {
            if (az2Var.f2928) {
                throw new SecurityException("GM_cookie doesn't work in sandboxed frames");
            }
            if (!az2Var.f2931) {
                String str3 = az2Var.f2927;
                String m7110 = m7110();
                if (str3 != null) {
                    try {
                        sw0 sw0Var = new sw0();
                        sw0Var.m9195(null, str3);
                        m91942 = sw0Var.m9194();
                    } catch (IllegalArgumentException unused) {
                    }
                    if (m7110 != null) {
                        try {
                            sw0 sw0Var2 = new sw0();
                            sw0Var2.m9195(null, m7110);
                            m91943 = sw0Var2.m9194();
                        } catch (IllegalArgumentException unused2) {
                        }
                        if (m91942 != null || m91943 == null || !m7075(m91942).equals(m7075(m91943))) {
                            ox0 m4567 = d43.m4567(this.f9252);
                            m4567.getClass();
                            m4679 = d43.m4679(m7110, true);
                            if (m4679 != null) {
                                if (m4679.getBlockThirdPartyCookiesEnabled() == 1) {
                                    z = true;
                                } else if (m4679.getBlockThirdPartyCookiesEnabled() == 0) {
                                    z = false;
                                }
                                if (z) {
                                    throw new SecurityException("GM_cookie doesn't work in third-party frames while third-party cookies are blocked");
                                }
                            }
                            z = m4567.f11223;
                            if (z) {
                            }
                        }
                    }
                    m91943 = null;
                    if (m91942 != null) {
                    }
                    ox0 m45672 = d43.m4567(this.f9252);
                    m45672.getClass();
                    m4679 = d43.m4679(m7110, true);
                    if (m4679 != null) {
                    }
                    z = m45672.f11223;
                    if (z) {
                    }
                }
                m91942 = null;
                if (m7110 != null) {
                }
                m91943 = null;
                if (m91942 != null) {
                }
                ox0 m456722 = d43.m4567(this.f9252);
                m456722.getClass();
                m4679 = d43.m4679(m7110, true);
                if (m4679 != null) {
                }
                z = m456722.f11223;
                if (z) {
                }
            }
            str2 = az2Var.f2927;
        }
        if (str2 != null) {
            try {
                sw0 sw0Var3 = new sw0();
                sw0Var3.m9195(null, str2);
                m9194 = sw0Var3.m9194();
            } catch (IllegalArgumentException unused3) {
            }
            if (m9194 != null) {
                throw new SecurityException("GM_cookie works only on http(s) pages");
            }
            String str4 = m9194.f14283 + "://" + m9194.f14279;
            String optString = jSONObject.optString("url", "");
            if (optString.isEmpty()) {
                tw0Var = m9194;
            } else {
                try {
                    sw0 sw0Var4 = new sw0();
                    sw0Var4.m9195(null, optString);
                    tw0Var = sw0Var4.m9194();
                } catch (IllegalArgumentException unused4) {
                }
            }
            if (tw0Var == null || !tw0Var.f14283.equals(m9194.f14283) || !tw0Var.f14279.equals(m9194.f14279)) {
                throw new SecurityException("GM_cookie can only use the cookies of ".concat(str4));
            }
            String lowerCase = jSONObject.optString("domain", "").toLowerCase(Locale.ROOT);
            while (lowerCase.startsWith(".")) {
                lowerCase = lowerCase.substring(1);
            }
            if (lowerCase.isEmpty() || m9194.f14279.equals(lowerCase) || m9194.f14279.endsWith(".".concat(lowerCase))) {
                return !optString.isEmpty() ? optString : str2;
            }
            throw new SecurityException("GM_cookie can only use the cookies of ".concat(str4));
        }
        m9194 = null;
        if (m9194 != null) {
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void m7102() {
        m7132();
        this.f9250 = true;
        synchronized (this.f9243) {
            this.f9243.clear();
            this.f9244.clear();
        }
        this.f9260.incrementAndGet();
        m7144();
        f9233.remove(this);
        m7091();
        Iterator it = f9211.entrySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) ((Map.Entry) it.next()).getValue();
            if (map != null) {
                for (Map map2 : map.values()) {
                    if (map2 != null) {
                        map2.values().removeIf(new re0(this, 2));
                    }
                }
                map.values().removeIf(new y3(3));
            }
        }
        String str = "_" + this.f9254.getId();
        for (String str2 : f9213.keySet()) {
            if (str2.endsWith(str)) {
                f9213.remove(str2);
            }
        }
        Iterator it2 = this.f9261.values().iterator();
        while (it2.hasNext()) {
            ((bz2) it2.next()).m3873();
        }
        this.f9261.clear();
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m7103(dz2 dz2Var) {
        String str;
        k13 m6389 = k13.m6389(this.f9252);
        synchronized (this.f9238) {
            if (!m7126(dz2Var) || (str = dz2Var.f4745) == null) {
                return;
            }
            dz2.m4982(dz2Var, m6389);
            int i2 = dz2Var.f4755;
            dz2Var.f4755 = 0;
            List list = (i2 & 1) != 0 ? dz2Var.f4749 : Collections.EMPTY_LIST;
            List list2 = (i2 & 2) != 0 ? dz2Var.f4743 : Collections.EMPTY_LIST;
            m6389.m6432(this.f9254, list, str);
            m6389.m6432(this.f9254, list2, str);
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final void m7104(int i2, String str) {
        EWebView eWebView;
        if (this.f9250 || this.f9260.get() != i2 || (eWebView = this.f9245) == null) {
            return;
        }
        p7.m8078().m8117(new ee(this, i2, eWebView, str, 6));
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final boolean m7105(String str, int i2, String str2, boolean z) {
        ConcurrentHashMap concurrentHashMap = this.f9237;
        az2 az2Var = (az2) concurrentHashMap.get(str);
        if (az2Var == null) {
            az2Var = new az2(str, i2, str2, z);
            az2 az2Var2 = (az2) concurrentHashMap.putIfAbsent(str, az2Var);
            if (az2Var2 != null) {
                az2Var = az2Var2;
            }
        }
        return az2Var.f2929 == i2 && az2Var.f2931 == z && Objects.equals(az2Var.f2927, str2);
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void m7106(int i2, String str, String str2) {
        if (TextUtils.isEmpty(str) || i2 != this.f9260.get()) {
            return;
        }
        if (!this.f9236) {
            m7104(i2, m7071(str, str2));
            return;
        }
        az2 az2Var = (az2) this.f9237.get(str);
        if (az2Var == null || az2Var.f2929 != i2) {
            return;
        }
        p7.m8078().m8117(new z81(this, (Object) az2Var, str2, 13));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dz2 m7107(String str) {
        List list;
        List list2;
        StringPair peekCosmeticFiltersInfo = this.f9254.getLightningWebClient() == null ? null : this.f9254.getLightningWebClient().peekCosmeticFiltersInfo(str);
        boolean z = true;
        boolean z2 = !rz0.f13226;
        String m8971 = rz0.m8971(d43.m4508(str));
        k13 m6389 = k13.m6389(this.f9252);
        boolean isIncognito = this.f9254.isIncognito();
        boolean z3 = m6389.f8119.get();
        boolean z4 = !z3;
        ox0 m4567 = d43.m4567(this.f9252);
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            int skipAdblockerScriptletsInCloudflareFrames = m4679.getSkipAdblockerScriptletsInCloudflareFrames();
            if (skipAdblockerScriptletsInCloudflareFrames != 1) {
                if (skipAdblockerScriptletsInCloudflareFrames == 0) {
                    z = false;
                }
            }
            if (z3) {
                list = Collections.EMPTY_LIST;
                list2 = list;
            } else {
                list = m6389.m6439(f9217, str, isIncognito).f6417;
                list2 = m6389.m6439(f9212, str, isIncognito).f6417;
            }
            dz2 dz2Var = new dz2(str, peekCosmeticFiltersInfo, m8971, z, list, list2);
            dz2Var.f4756 = z2;
            dz2Var.f4757 = z4;
            dz2Var.f4754 = isIncognito;
            return dz2Var;
        }
        z = m4567.f10930;
        if (z3) {
        }
        dz2 dz2Var2 = new dz2(str, peekCosmeticFiltersInfo, m8971, z, list, list2);
        dz2Var2.f4756 = z2;
        dz2Var2.f4757 = z4;
        dz2Var2.f4754 = isIncognito;
        return dz2Var2;
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public final boolean m7108(int i2, String str) {
        dz2 dz2Var;
        return !this.f9250 && i2 >= 0 && this.f9260.get() == i2 && this.f9268 == i2 && Objects.equals(this.f9262, str) && (dz2Var = this.f9267) != null && Objects.equals(dz2Var.f4759, str);
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public final void m7109(dz2 dz2Var, boolean z) {
        synchronized (this.f9238) {
            if (m7126(dz2Var)) {
                int i2 = 1;
                dz2Var.f4755 = (1 << (z ? 1 : 0)) | dz2Var.f4755;
                k13 m6389 = k13.m6389(this.f9252);
                if (!dz2Var.f4757 || m6389.f8119.get()) {
                    m6389.m6418(this);
                    m7103(dz2Var);
                } else {
                    p7.m8078().m8117(new z81(m6389, this, new iy2(this, dz2Var, i2), 15));
                }
            }
        }
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final String m7110() {
        String str;
        synchronized (this.f9238) {
            str = this.f9262;
        }
        return str;
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final String m7111(String str) {
        az2 az2Var;
        String m7061 = m7061(str);
        if (m7061 != null && (az2Var = (az2) this.f9237.get(m7061)) != null && az2Var.f2929 == this.f9260.get()) {
            return az2Var.f2927;
        }
        if (this.f9236) {
            return null;
        }
        return m7110();
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final UserScript m7112(String str) {
        m7140();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m7100((String) this.f9244.get(str));
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final void m7113(String str, String str2, String str3, String str4, String str5, boolean z) {
        int i2;
        boolean z2;
        long j;
        long j2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        int indexOf = str4.indexOf(44);
        if (indexOf < 0) {
            mw.m7326("Malformed data URL");
            return;
        }
        String substring = str4.substring(5, indexOf);
        String substring2 = str4.substring(indexOf + 1);
        String[] split = substring.split(";", -1);
        ArrayList arrayList = new ArrayList();
        boolean z3 = false;
        String str11 = "";
        for (int i3 = 0; i3 < split.length; i3++) {
            String str12 = split[i3];
            if ("base64".equalsIgnoreCase(str12)) {
                z3 = true;
            } else if (i3 == 0) {
                str11 = str12;
            } else if (!str12.isEmpty()) {
                arrayList.add(str12);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (str11.isEmpty()) {
            sb.append("text/plain");
            if (arrayList.isEmpty()) {
                arrayList.add("charset=US-ASCII");
            }
        } else {
            sb.append(str11);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str13 = (String) it.next();
            sb.append(';');
            sb.append(str13);
        }
        byte[] decode = z3 ? Base64.decode(new String(m7080(substring2), StandardCharsets.US_ASCII), 0) : m7080(substring2);
        String sb2 = sb.toString();
        String concat = "Content-Type: ".concat(sb2);
        int length = decode.length;
        long j3 = length;
        Set set = this.f9266;
        if (!set.remove(str3)) {
            byte[] bArr = decode;
            int i4 = length;
            m7133(str, str2, "loadstart", 0, "", str4, "", 0, 0, false, 0L, 0L, null, str5, null);
            if (z) {
                str9 = concat;
                str10 = sb2;
            } else {
                m7133(str, str2, "readystatechange", 0, "", str4, "", 1, 0, false, 0L, 0L, null, str5, null);
                str9 = concat;
                str10 = sb2;
                m7133(str, str2, "readystatechange", m31.DEFAULT_DRAG_ANIMATION_DURATION, "OK", str4, str9, 2, 0, false, 0L, 0L, null, str5, str10);
                m7133(str, str2, "readystatechange", m31.DEFAULT_DRAG_ANIMATION_DURATION, "OK", str4, str9, 3, 0, false, 0L, 0L, null, str5, str10);
            }
            Set set2 = set;
            if (!set2.remove(str3)) {
                String str14 = z ? "_data" : "progress";
                long j4 = 0;
                int i5 = 0;
                while (true) {
                    z2 = true;
                    int i6 = i4;
                    if (i5 >= i6) {
                        i2 = m31.DEFAULT_DRAG_ANIMATION_DURATION;
                        str8 = str9;
                        str6 = str10;
                        j = j3;
                        m7133(str, str2, "readystatechange", m31.DEFAULT_DRAG_ANIMATION_DURATION, "OK", str4, str8, 4, 0, true, j, j3, null, str5, str6);
                        m7133(str, str2, "load", m31.DEFAULT_DRAG_ANIMATION_DURATION, "OK", str4, str8, 4, 0, true, j, j3, null, str5, str6);
                        str7 = "OK";
                        j2 = j;
                        break;
                    }
                    if (set2.remove(str3)) {
                        break;
                    }
                    int min = Math.min(262144, i6 - i5);
                    byte[] bArr2 = new byte[min];
                    System.arraycopy(bArr, i5, bArr2, 0, min);
                    long j5 = j4 + min;
                    i4 = i6;
                    m7133(str, str2, str14, m31.DEFAULT_DRAG_ANIMATION_DURATION, "OK", str4, str9, 3, 0, true, j5, j3, bArr2, str5, str10);
                    i5 += 262144;
                    j4 = j5;
                    set2 = set2;
                }
                m7133(str, str2, "loadend", i2, str7, str4, str8, 4, 0, z2, j, j2, null, str5, str6);
            }
        }
        i2 = 0;
        z2 = false;
        j = 0;
        j2 = 0;
        str6 = null;
        m7133(str, str2, "readystatechange", 0, "Request aborted", str4, "", 4, 0, false, 0L, 0L, null, str5, null);
        m7133(str, str2, "abort", 0, "Request aborted", str4, "", 4, 1, false, 0L, 0L, null, str5, null);
        str7 = "Request aborted";
        str8 = "";
        m7133(str, str2, "loadend", i2, str7, str4, str8, 4, 0, z2, j, j2, null, str5, str6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context] */
    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final String m7114(int i2, Object... objArr) {
        try {
            Activity appActivity = this.f9254.getAppActivity();
            ?? r2 = this.f9252;
            HashMap hashMap = d43.O;
            if (appActivity == null) {
                appActivity = r2;
            }
            return appActivity.getString(i2, objArr);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public final void m7115(az2 az2Var, r41 r41Var, String str) {
        if (!"true".equals(str)) {
            "Combined document-start source did not compile for ".concat(az2Var.f2931 ? "main frame" : "child frame");
        } else if (this.f9237.get(az2Var.f2930) == az2Var) {
            synchronized (az2Var) {
                if (az2Var.f2925 == r41Var && !az2Var.f2926) {
                    az2Var.f2926 = true;
                }
            }
        }
    }

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public final void m7116(az2 az2Var, dz2 dz2Var, boolean z) {
        synchronized (this.f9238) {
            if (!this.f9250) {
                int i2 = this.f9260.get();
                int i3 = az2Var.f2929;
                if (i2 == i3 && this.f9267 == dz2Var) {
                    dz2Var.f4748 = true;
                    if (z) {
                        this.f9268 = i3;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(dz2Var.f4758) || !TextUtils.isEmpty(dz2Var.f4760)) {
            this.f9254.addCosmeticResourceIfNotAdded(dz2Var.f4759, dz2Var.f4758, dz2Var.f4760);
        }
        if (z) {
            return;
        }
        m7096(dz2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ca, code lost:
    
        if (r0.f17032.size() < 32) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.LinkedHashMap] */
    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7117(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2) {
        String str8;
        UserScript m7100 = m7100(str);
        tw0 tw0Var = null;
        try {
            sw0 sw0Var = new sw0();
            sw0Var.m9195(null, str5);
            tw0Var = sw0Var.m9194();
        } catch (IllegalArgumentException unused) {
        }
        if (m7100 == null || tw0Var == null || this.f9266.contains(str3)) {
            return false;
        }
        String str9 = tw0Var.f14279;
        int i3 = 1;
        if (lt2.m6895(m7100.getConnectUrls(), m7100.getAllowedHosts(), m7100.getDeniedHosts(), str9, str7) != 1) {
            return false;
        }
        Set<String> deniedHosts = m7100.getDeniedHosts();
        List<String> blockedHosts = m7100.getBlockedHosts();
        if (lt2.m6876(deniedHosts, str9, str7) || lt2.m6876(blockedHosts, str9, str7)) {
            return false;
        }
        String m7053 = m7053(i2, str, str9);
        l1 l1Var = new l1(this, str, str2, str3, str4);
        ?? r1 = this.f9249;
        synchronized (r1) {
            try {
                try {
                    if (this.f9246.containsKey(m7053)) {
                        return false;
                    }
                    if (!m7125(str2) || this.f9266.contains(str3)) {
                        return false;
                    }
                    yy2 yy2Var = (yy2) this.f9249.get(m7053);
                    boolean z = yy2Var == null;
                    if (z) {
                        if (this.f9249.size() >= 8) {
                            str8 = str9;
                            throw new SecurityException("Userscript @connect question for " + str8 + " has too many requests waiting");
                        }
                        CharSequence[] charSequenceArr = {m7100.getName(), str};
                        m7100 = r1;
                        yy2Var = new yy2(i2, m7053, str, d43.m4429(charSequenceArr), str9);
                        this.f9249.put(m7053, yy2Var);
                        yy2Var.f17032.put(str3, new cz2(str6, l1Var));
                        if (z) {
                            p7.m8078().m8117(new ky2(this, i3));
                        }
                        return true;
                    }
                    m7100 = r1;
                    str8 = str9;
                    try {
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    m7100 = r1;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final boolean m7118() {
        ox0 m4567 = d43.m4567(this.f9252);
        return this.f9254.isIncognito() ? m4567.f11210 : m4567.f11213;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:35)
        */
    /* JADX WARN: Not initialized variable reg: 44, insn: 0x0254: MOVE (r53 I:??[OBJECT, ARRAY]) = (r44 I:??[OBJECT, ARRAY]), block:B:1223:0x0250 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 10 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 7 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 8 */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 8 */
    /* JADX WARN: Unreachable blocks removed: 4, instructions: 9 */
    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final void m7119(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r112v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public final void m7120(int i2, String str, String str2) {
        int i3 = this.f9260.get();
        Locale locale = Locale.ROOT;
        m7106(i3, str, "window.openInTabCloseCallback(" + JSONObject.quote(str2) + ", " + i2 + ")");
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public final void m7121(String str, String str2, String str3, String str4, String str5) {
        Map map = (Map) f9211.get(f30.m5296(str, "_", str2));
        if (map != null) {
            String quote = str3 != null ? JSONObject.quote(str3) : "null";
            String quote2 = str4 != null ? JSONObject.quote(str4) : "null";
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                        kz2 kz2Var = (kz2) entry2.getValue();
                        if (kz2Var != null && !kz2Var.f8718.f9250) {
                            boolean z = (kz2Var.f8718 == this && Objects.equals(str5, kz2Var.f8717)) ? false : true;
                            String str6 = (String) entry2.getKey();
                            Locale locale = Locale.ROOT;
                            String quote3 = JSONObject.quote(str);
                            String quote4 = JSONObject.quote(str6);
                            String quote5 = JSONObject.quote(str2);
                            StringBuilder m10437 = zw1.m10437("window.valueChangeListenerCallback(", quote3, ", ", quote4, ", ");
                            zw1.m10434(m10437, quote5, ", ", quote, ", ");
                            m10437.append(quote2);
                            m10437.append(", ");
                            m10437.append(z);
                            m10437.append(")");
                            String sb = m10437.toString();
                            lz2 lz2Var = kz2Var.f8718;
                            lz2Var.m7106(lz2Var.f9260.get(), kz2Var.f8717, sb);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public final void m7122(String str, String str2, String str3) {
        zw1.m10437("[Script:", str, "] [Method:", str2, "]").append(str3);
        m7134(str, UserScriptLog.LEVEL_ERROR, str2, str3, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        if (m7083(r5.f2927, r4.f9262) != false) goto L23;
     */
    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m7123(String str) {
        boolean z;
        synchronized (this.f9238) {
            if (!this.f9250 && m7060(str) == this.f9260.get()) {
                z = true;
                if (!this.f9236) {
                    return !TextUtils.isEmpty(this.f9262);
                }
                String m7061 = m7061(str);
                az2 az2Var = m7061 == null ? null : (az2) this.f9237.get(m7061);
                if (az2Var != null) {
                    if (az2Var.f2929 == this.f9260.get()) {
                    }
                }
            }
            z = false;
            return z;
        }
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final boolean m7124(String str, String str2, String str3) {
        JSInterface jsInterface = this.f9254.getJsInterface();
        if (jsInterface == null || TextUtils.isEmpty(str) || jsInterface.isDDOSCheckQueryParam(str, str2)) {
            return true;
        }
        return jsInterface.isAjaxConnectionAllowed(d43.m4429(m7110(), str), str, str2, str3);
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final boolean m7125(String str) {
        String m7061;
        return !this.f9236 || ((m7061 = m7061(str)) != null && this.f9237.containsKey(m7061));
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public final boolean m7126(dz2 dz2Var) {
        dz2 dz2Var2;
        return (this.f9250 || this.f9245 == null || dz2Var == null || ((dz2Var2 = this.f9263) == null ? this.f9267 != dz2Var : dz2Var2 != dz2Var)) ? false : true;
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final boolean m7127(String str, String str2) {
        return this.f9236 && !this.f9250 && !TextUtils.isEmpty(str2) && Objects.equals(this.f9234, str);
    }

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public final void m7128() {
        mi1 mi1Var;
        while (this.f9247 == null) {
            synchronized (this.f9249) {
                if (this.f9249.isEmpty()) {
                    return;
                }
                yy2 yy2Var = (yy2) this.f9249.values().iterator().next();
                if (this.f9250 || yy2Var.f17031 != this.f9260.get()) {
                    m7141(yy2Var);
                } else {
                    Activity appActivity = this.f9254.getAppActivity();
                    if (this.f9254.isCurrentTab() && appActivity != null && !appActivity.isFinishing()) {
                        this.f9247 = yy2Var;
                        try {
                            fc2 fc2Var = f9226;
                            String str = yy2Var.f17036;
                            String str2 = yy2Var.f17033;
                            x12 x12Var = new x12(9, this, yy2Var);
                            fc2Var.getClass();
                            mi1Var = fc2.m5349(appActivity, str, str2, x12Var);
                        } catch (RuntimeException unused) {
                            mi1Var = null;
                        }
                        if (this.f9247 != yy2Var) {
                            return;
                        }
                        if (mi1Var != null) {
                            this.f9239 = mi1Var;
                            return;
                        }
                        this.f9247 = null;
                    }
                    Iterator it = m7141(yy2Var).iterator();
                    while (it.hasNext()) {
                        ((cz2) it.next()).f3950.run();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7129(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, boolean z2, boolean z3) {
        ConcurrentHashMap concurrentHashMap;
        char c;
        zy2 zy2Var;
        String str10;
        zy2 zy2Var2;
        String str11 = str;
        String str12 = str3;
        zy2 zy2Var3 = new zy2(str12, z2, z3);
        HashMap hashMap = new HashMap();
        try {
            Map map = (Map) d43.f4186.m10087(Map.class, str7);
            if (map != null) {
                hashMap.putAll(map);
            }
        } catch (Throwable th) {
            m7122(str11, str2, "Error parsing headers: " + th.getMessage());
        }
        if (!TextUtils.isEmpty(str8)) {
            hashMap.put(HttpConnection.CONTENT_TYPE, str8);
        }
        ConcurrentHashMap concurrentHashMap2 = this.f9257;
        concurrentHashMap2.put(str11 + "_" + str12, zy2Var3);
        UserScript m6441 = k13.m6389(this.f9252).m6441(str11);
        if (str5 != null) {
            try {
                if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
                    throw new IllegalArgumentException("videoUrl and audioUrl are required");
                }
            } catch (Exception e) {
                e = e;
                concurrentHashMap = concurrentHashMap2;
                c = 1;
                zy2Var = zy2Var3;
                str10 = "_";
                StringBuilder sb = new StringBuilder("Error initiating download: ");
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[0] = e.getMessage();
                charSequenceArr[c] = "Some error occurred";
                sb.append(d43.m4429(charSequenceArr));
                String sb2 = sb.toString();
                m7122(str11, str2, sb2);
                concurrentHashMap.remove(str11 + str10 + str12);
                zy2Var2 = zy2Var;
                if (zy2Var2.f17520) {
                }
            }
        }
        LightningView lightningView = this.f9254;
        if (m6441 != null) {
            try {
                if (m6441.isAllowDownloadWithoutConfirmation() && !z) {
                    DownloadService.m10558(this.f9252, str4, str5, str6, hashMap, str11, str12, str9);
                    if (m6441.isShowToastWhenDownloading()) {
                        d43.m4244(lightningView.getAppActivity(), m7114(com.turbr00t.idm.R.string.downloading_file, d43.m4429(str6)), 1);
                        return;
                    }
                    return;
                }
            } catch (Exception e2) {
                e = e2;
                str11 = str;
                str12 = str3;
                concurrentHashMap = concurrentHashMap2;
                c = 1;
                zy2Var = zy2Var3;
                str10 = "_";
                StringBuilder sb3 = new StringBuilder("Error initiating download: ");
                CharSequence[] charSequenceArr2 = new CharSequence[2];
                charSequenceArr2[0] = e.getMessage();
                charSequenceArr2[c] = "Some error occurred";
                sb3.append(d43.m4429(charSequenceArr2));
                String sb22 = sb3.toString();
                m7122(str11, str2, sb22);
                concurrentHashMap.remove(str11 + str10 + str12);
                zy2Var2 = zy2Var;
                if (zy2Var2.f17520) {
                    Locale locale = Locale.ROOT;
                    String quote = JSONObject.quote(str11);
                    n22 n22Var = zy2Var2.f17521;
                    String quote2 = JSONObject.quote(n22Var.f9969);
                    String quote3 = JSONObject.quote("onerror");
                    String quote4 = JSONObject.quote("not_succeeded");
                    String quote5 = JSONObject.quote(sb22);
                    Boolean bool = Boolean.FALSE;
                    StringBuilder m10437 = zw1.m10437("window.__userscript_download_callback(", quote, ", ", quote2, ", ");
                    zw1.m10434(m10437, quote3, ", null, ", quote4, ", ");
                    m10437.append(quote5);
                    m10437.append(", 0, 0, ");
                    m10437.append(bool);
                    m10437.append(")");
                    m7106(this.f9260.get(), n22Var.f9970, m10437.toString());
                    return;
                }
                return;
            }
        }
        concurrentHashMap = concurrentHashMap2;
        c = 1;
        zy2Var = zy2Var3;
        str10 = "_";
        try {
            rz0.m9029(lightningView.getAppActivity(), str4, null, null, false, false, str6, false, hashMap, str, str3, str5);
        } catch (Exception e3) {
            e = e3;
            str11 = str;
            str12 = str3;
            StringBuilder sb32 = new StringBuilder("Error initiating download: ");
            CharSequence[] charSequenceArr22 = new CharSequence[2];
            charSequenceArr22[0] = e.getMessage();
            charSequenceArr22[c] = "Some error occurred";
            sb32.append(d43.m4429(charSequenceArr22));
            String sb222 = sb32.toString();
            m7122(str11, str2, sb222);
            concurrentHashMap.remove(str11 + str10 + str12);
            zy2Var2 = zy2Var;
            if (zy2Var2.f17520) {
            }
        }
    }

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public final void m7130(String str, String str2) {
        Context context = this.f9252;
        UserScript m6441 = k13.m6389(context).m6441(str);
        d43.m4315(context, m7114(com.turbr00t.idm.R.string.userscript_run_failed, d43.m4429(m6441 != null ? m6441.getName() : null, str), d43.m4429(str2, m7114(com.turbr00t.idm.R.string.some_error_occurred, new Object[0]))), 1);
    }

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public final String m7131(String str, String... strArr) {
        int i2;
        UserScript m7112 = m7112(str);
        if (m7112 == null) {
            throw new SecurityException("Invalid or inactive userscript token");
        }
        int length = strArr.length;
        if (length != 0) {
            while (i2 < length) {
                i2 = (m7112.getGrantedPermissions().contains(strArr[i2]) || m7112.getGrantedPermissions().contains("*")) ? 0 : i2 + 1;
            }
            throw new SecurityException("Userscript permission denied: " + TextUtils.join(" or ", strArr));
        }
        return m7112.getScriptId();
    }

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public final void m7132() {
        try {
            SharedPreferences.Editor editor = this.f9271;
            if (editor != null) {
                editor.apply();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public final void m7133(String str, String str2, String str3, int i2, String str4, String str5, String str6, int i3, int i4, boolean z, long j, long j2, byte[] bArr, String str7, String str8) {
        try {
            int m7060 = m7060(str2);
            if (m7060 < 0 || m7060 != this.f9260.get() || this.f9250) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str3);
            jSONObject.put("status", i2);
            jSONObject.put("statusText", str4);
            jSONObject.put("responseURL", str5);
            jSONObject.put("finalUrl", str5);
            if (this.f9259.contains(str + "_" + str2)) {
                jSONObject.put("redirected", true);
            }
            jSONObject.put("responseHeaders", str6);
            jSONObject.put("readyState", i3);
            jSONObject.put("responseType", str7);
            jSONObject.put("lengthComputable", z);
            jSONObject.put("loaded", j);
            jSONObject.put("total", j2);
            if (str8 != null && !str8.isEmpty()) {
                jSONObject.put("contentType", str8);
            }
            if (i4 != 0 || Constants.IPC_BUNDLE_KEY_SEND_ERROR.equals(str3) || "timeout".equals(str3) || "abort".equals(str3)) {
                jSONObject.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str4 != null ? str4 : "Unknown error");
            }
            if (bArr != null && bArr.length > 0) {
                jSONObject.put("responseBase64", Base64.encodeToString(bArr, 2));
            }
            String jSONObject2 = jSONObject.toString();
            Locale locale = Locale.ROOT;
            m7106(m7060, m7061(str2), "(function(g){if(window.__idmUserScriptDocumentGeneration!==g)return;if(typeof window.xmlhttpRequestCallback==='function'){" + ("window.xmlhttpRequestCallback(" + JSONObject.quote(str) + ", " + JSONObject.quote(str2) + ", " + JSONObject.quote(jSONObject2) + ")") + ";}})(" + m7060 + ")");
        } catch (Throwable th) {
            m7122(str, "GM_xmlhttpRequest", "Error creating XHR callback: " + th.getMessage());
        }
    }

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public final void m7134(String str, String str2, String str3, String str4, boolean z) {
        try {
            UserScript m6441 = k13.m6389(this.f9252).m6441(str);
            if (m6441 != null) {
                k13.m6389(this.f9252).m6435(new UserScriptLog(str, m6441.getName(), str2, str3, str4, (this.f9245 == null || this.f9254.isIncognito()) ? "" : this.f9245.getCurrentUrl()).setPermissionDenied(z));
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public final void m7135(int i2) {
        synchronized (this.f9238) {
            if (this.f9268 == i2) {
                this.f9268 = -1;
                dz2 dz2Var = this.f9267;
                if (dz2Var != null) {
                    dz2Var.f4746 = null;
                }
            }
        }
    }

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public final cz2 m7136(String str) {
        synchronized (this.f9249) {
            Iterator it = this.f9249.values().iterator();
            while (it.hasNext()) {
                cz2 cz2Var = (cz2) ((yy2) it.next()).f17032.remove(str);
                if (cz2Var != null) {
                    return cz2Var;
                }
            }
            return null;
        }
    }

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public final boolean m7137(dz2 dz2Var, int i2, String str) {
        String str2;
        synchronized (this.f9238) {
            if (this.f9250 || dz2Var == null || this.f9267 != dz2Var || this.f9260.get() != i2 || ((str2 = dz2Var.f4745) != null && !str2.equals(str))) {
                return false;
            }
            dz2Var.f4745 = str;
            g91 g91Var = dz2Var.f4746;
            dz2Var.f4746 = null;
            if (g91Var != null) {
                g91Var.mo1159(str);
            }
            return true;
        }
    }

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public final void m7138(dz2 dz2Var) {
        LightningWebClient lightningWebClient = this.f9254.getLightningWebClient();
        if (lightningWebClient != null) {
            synchronized (dz2Var) {
                if (dz2Var.f4753 || dz2Var.f4751) {
                    return;
                }
                dz2Var.f4751 = true;
                lightningWebClient.resolveCosmeticFiltersInfoAsync(dz2Var.f4759, new iy2(this, dz2Var, 0));
            }
        }
    }

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public final boolean m7139(String str, String str2, bz2 bz2Var, kq1 kq1Var, boolean z) {
        synchronized (f9210) {
            if (!this.f9250 && this.f9261.get(str2) == bz2Var) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = bz2Var.f3501;
                long j2 = j - elapsedRealtime;
                if (j2 > 0 && (!z || elapsedRealtime < bz2Var.f3500)) {
                    if (j != Long.MAX_VALUE) {
                        kq1Var.f8534 = j2;
                    }
                    try {
                        this.f9255.notify(bz2Var.f3507, kq1Var.m6578());
                        return true;
                    } catch (RuntimeException e) {
                        if (this.f9261.remove(str2, bz2Var)) {
                            O(bz2Var);
                        }
                        m7122(str, "GM_notification", e.getMessage());
                    }
                }
            }
            return false;
        }
    }

    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    public final void m7140() {
        k13 m6389 = k13.m6389(this.f9252);
        if (this.f9250 || this.f9240.get() == m6389.f8130.get()) {
            return;
        }
        synchronized (this.f9243) {
            long j = m6389.f8130.get();
            if (!this.f9250 && this.f9240.get() != j) {
                HashSet hashSet = new HashSet();
                for (UserScript userScript : m6389.f8110.values()) {
                    if (userScript.getId() > 0 && !TextUtils.isEmpty(userScript.getScriptId())) {
                        hashSet.add(userScript.getScriptId());
                    }
                }
                for (String str : this.f9243.keySet()) {
                    if (!hashSet.contains(str)) {
                        this.f9244.remove((String) this.f9243.remove(str));
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (!this.f9243.containsKey(str2)) {
                        String uuid = UUID.randomUUID().toString();
                        this.f9244.put(uuid, str2);
                        this.f9243.put(str2, uuid);
                    }
                }
                this.f9240.set(j);
            }
        }
    }

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public final List m7141(yy2 yy2Var) {
        List arrayList;
        synchronized (this.f9249) {
            if (this.f9249.get(yy2Var.f17035) != yy2Var) {
                arrayList = Collections.EMPTY_LIST;
            } else {
                this.f9249.remove(yy2Var.f17035);
                arrayList = new ArrayList(yy2Var.f17032.values());
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public final void m7142(az2 az2Var, r41 r41Var, Uri uri) {
        boolean z;
        int port;
        boolean z2 = this.f9269;
        if (az2Var.f2931 || z2) {
            synchronized (this.f9238) {
                if (!this.f9250 && this.f9236 && az2Var.f2929 == this.f9260.get() && this.f9237.get(az2Var.f2930) == az2Var && az2.m3572(az2Var, r41Var) && !TextUtils.isEmpty(this.f9262)) {
                    dz2 dz2Var = this.f9267;
                    if (dz2Var == null || !Objects.equals(dz2Var.f4759, this.f9262)) {
                        dz2Var = m7107(this.f9262);
                        this.f9267 = dz2Var;
                    }
                    k13 m6389 = k13.m6389(this.f9252);
                    dz2.m4982(dz2Var, m6389);
                    boolean z3 = false;
                    int i2 = 1;
                    boolean z4 = !az2Var.f2931 && m6389.f8119.get();
                    boolean z5 = az2Var.f2931;
                    if (dz2Var.f4750 && !z5 && uri != null && !uri.isOpaque() && "https".equalsIgnoreCase(uri.getScheme()) && "challenges.cloudflare.com".equalsIgnoreCase(uri.getHost()) && ((port = uri.getPort()) == -1 || port == 443)) {
                        z3 = true;
                    }
                    boolean z6 = z4;
                    String m4983 = dz2.m4983(dz2Var, this, az2Var.f2931, z3, this.f9254.getCosmeticFilterRunnerFlag(), z6 ? m7095(m6389.m6439(f9217, az2Var.f2927, this.f9254.isIncognito()).f6416) : Collections.EMPTY_LIST, z6 ? m7095(m6389.m6439(f9212, az2Var.f2927, this.f9254.isIncognito()).f6416) : Collections.EMPTY_LIST);
                    synchronized (dz2Var) {
                        try {
                            z = dz2Var.f4753;
                        } finally {
                        }
                    }
                    try {
                        if (z2) {
                            WebKitFlavorCompat.executeJavaScript(r41Var, m4983, new uy2(this, az2Var, r41Var));
                        } else {
                            EWebView eWebView = this.f9245;
                            if (eWebView == null || az2Var.f2929 != this.f9260.get() || this.f9237.get(az2Var.f2930) != az2Var) {
                                return;
                            } else {
                                eWebView.evaluateJavascript(m7071(az2Var.f2930, m4983), new lj(this, az2Var, r41Var, i2));
                            }
                        }
                        if (az2Var.f2931) {
                            m7116(az2Var, dz2Var, z);
                        }
                    } catch (IllegalStateException | UnsupportedOperationException unused) {
                    }
                }
            }
        }
    }

    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public final void m7143(az2 az2Var, r41 r41Var, Uri uri) {
        synchronized (this.f9238) {
            if (!this.f9250 && this.f9236 && az2Var.f2929 == this.f9260.get() && this.f9237.get(az2Var.f2930) == az2Var && az2.m3572(az2Var, r41Var)) {
                k13 m6389 = k13.m6389(this.f9252);
                if (m6389.f8119.get()) {
                    m7142(az2Var, r41Var, uri);
                } else {
                    p7.m8078().m8117(new z81(m6389, az2Var, new oy2(this, az2Var, r41Var, uri, 1), 15));
                }
            }
        }
    }

    /* renamed from: ۦۛ۫, reason: contains not printable characters */
    public final void m7144() {
        rz0.m8947(this);
        k13.m6389(this.f9252).m6418(this);
        this.f9236 = false;
        this.f9269 = false;
        m7093();
        this.f9237.clear();
        synchronized (this.f9238) {
            this.f9270 = 0;
            this.f9264 = null;
            this.f9262 = null;
            this.f9263 = null;
            this.f9267 = null;
        }
        ed1 ed1Var = this.f9242;
        ed1 ed1Var2 = this.f9241;
        String str = this.f9235;
        EWebView eWebView = this.f9245;
        this.f9242 = null;
        this.f9241 = null;
        this.f9235 = null;
        this.f9234 = null;
        if (ed1Var2 != null) {
            try {
                ((ScriptHandlerBoundaryInterface) ed1Var2.f4996).remove();
            } catch (RuntimeException unused) {
            }
        }
        if (ed1Var != null) {
            try {
                ((ScriptHandlerBoundaryInterface) ed1Var.f4996).remove();
            } catch (RuntimeException unused2) {
            }
        }
        if (eWebView == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            da3.m4803(eWebView, str);
        } catch (RuntimeException unused3) {
        }
    }
}
