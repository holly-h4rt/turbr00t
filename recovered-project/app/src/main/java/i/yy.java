package i;

import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.view.BookmarksWriter;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.backup.CustomRestServerConfig;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.chromium.support_lib_boundary.ExecuteJavaScriptCallbackBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yy implements cr, i2, o72, p80, ae0, lf0, zf2, ExecuteJavaScriptCallbackBoundaryInterface {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static String f17014;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static volatile yy f17015;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final Object f17016 = new Object();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Object f17017;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f17018;

    public yy(int i2) {
        Object sparseIntArray;
        if (i2 == 23) {
            this.f17017 = new SparseIntArray();
            sparseIntArray = new SparseIntArray();
        } else if (i2 != 28) {
            this.f17017 = Choreographer.getInstance();
            sparseIntArray = Looper.myLooper();
        } else {
            this.f17017 = new LinkedHashMap();
            sparseIntArray = new ReentrantReadWriteLock();
        }
        this.f17018 = sparseIntArray;
    }

    public yy(Animator animator) {
        this.f17017 = null;
        this.f17018 = animator;
    }

    public yy(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f17017 = applicationContext;
        this.f17018 = new HistoryDatabase(applicationContext);
        t80 m9252 = t80.m9252();
        m9252.getClass();
        m9252.f13863 = mz.m7342(applicationContext);
    }

    public yy(Animation animation) {
        this.f17017 = animation;
        this.f17018 = null;
    }

    public yy(x62 x62Var, o72 o72Var) {
        o72Var.getClass();
        this.f17018 = x62Var;
        this.f17017 = o72Var;
    }

    public yy(ym ymVar) {
        this.f17017 = new na0();
        this.f17018 = ymVar;
    }

    public yy(CustomRestServerConfig customRestServerConfig) {
        this.f17018 = new Object();
        this.f17017 = customRestServerConfig;
    }

    public /* synthetic */ yy(Object obj, Object obj2) {
        this.f17018 = obj;
        this.f17017 = obj2;
    }

    public /* synthetic */ yy(Object obj, Object obj2, boolean z) {
        this.f17017 = obj;
        this.f17018 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yy(String str, int i2) {
        Object concat;
        if (i2 != 19) {
            this.f17018 = new Object();
            if (!TextUtils.isEmpty(str)) {
                concat = (CustomRestServerConfig) d43.f4186.m10087(CustomRestServerConfig.class, str);
                if (concat == null) {
                    concat = new CustomRestServerConfig();
                }
            }
            concat = null;
            if (concat == null) {
            }
        } else {
            concat = str.concat(".lck");
        }
        this.f17017 = concat;
    }

    public yy(boolean z) {
        this.f17017 = z ? ValueAnimator.ofFloat(1.0f, 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static yy m10227(Context context) {
        yy yyVar;
        synchronized (f17016) {
            String str = d43.m4567(context).f11175;
            if (f17015 == null || !TextUtils.equals(f17014, str)) {
                f17015 = new yy(str, 0);
                f17014 = str;
            }
            yyVar = f17015;
        }
        return yyVar;
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static InputStream m10228(HttpURLConnection httpURLConnection) {
        InputStream inflaterInputStream;
        InputStream inputStream = httpURLConnection.getInputStream();
        String contentEncoding = httpURLConnection.getContentEncoding();
        if ("gzip".equalsIgnoreCase(contentEncoding)) {
            inflaterInputStream = new GZIPInputStream(inputStream);
        } else {
            if (!"deflate".equalsIgnoreCase(contentEncoding)) {
                return inputStream;
            }
            inflaterInputStream = new InflaterInputStream(inputStream, new Inflater(true));
        }
        return inflaterInputStream;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static void m10229(lx0 lx0Var) {
        try {
            if (lx0Var.m7014()) {
                lx0Var.m7000();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static void m10230(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static void m10231(aj0 aj0Var) {
        if (aj0Var.isCancelled()) {
            throw new CancellationException("Request cancelled");
        }
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static String m10232(HttpURLConnection httpURLConnection, aj0 aj0Var) {
        InputStream inflaterInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int read;
        String byteArrayOutputStream2;
        InputStream inputStream = null;
        try {
            inputStream = m10236(httpURLConnection, aj0Var) >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
            m10231(aj0Var);
            if (inputStream == null) {
                byteArrayOutputStream2 = "";
            } else {
                String contentEncoding = httpURLConnection.getContentEncoding();
                if ("gzip".equalsIgnoreCase(contentEncoding)) {
                    inflaterInputStream = new GZIPInputStream(inputStream);
                } else {
                    if ("deflate".equalsIgnoreCase(contentEncoding)) {
                        inflaterInputStream = new InflaterInputStream(inputStream, new Inflater(true));
                    }
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    bArr = new byte[8192];
                    int i2 = 0;
                    while (true) {
                        m10231(aj0Var);
                        read = inputStream.read(bArr);
                        m10231(aj0Var);
                        if (read < 0 || (i2 = i2 + read) > 10485760) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                    byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                }
                inputStream = inflaterInputStream;
                byteArrayOutputStream = new ByteArrayOutputStream();
                bArr = new byte[8192];
                int i22 = 0;
                while (true) {
                    m10231(aj0Var);
                    read = inputStream.read(bArr);
                    m10231(aj0Var);
                    if (read < 0) {
                        break;
                    }
                    break;
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            return byteArrayOutputStream2;
        } finally {
            d43.m4387(inputStream);
        }
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static HttpURLConnection m10233(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(120000);
        httpURLConnection.setRequestProperty("User-Agent", "1DM-Backup/1.0");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        return httpURLConnection;
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static void m10234(CustomRestServerConfig customRestServerConfig, aj0 aj0Var) {
        try {
            try {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("username", customRestServerConfig.getUsername());
                    jSONObject.put("password", customRestServerConfig.getPassword());
                    byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
                    m10231(aj0Var);
                    HttpURLConnection m10233 = m10233(customRestServerConfig.buildUrl("/auth"));
                    m10233.setRequestMethod("POST");
                    m10233.setRequestProperty(HttpConnection.CONTENT_TYPE, "application/json; charset=utf-8");
                    m10233.setDoOutput(true);
                    m10237(m10233, bytes, aj0Var);
                    int m10236 = m10236(m10233, aj0Var);
                    if (m10236 < 200 || m10236 >= 300) {
                        throw m10238(m10233, m10236, "Auth", aj0Var);
                    }
                    JSONObject jSONObject2 = new JSONObject(m10232(m10233, aj0Var));
                    customRestServerConfig.setCachedToken(jSONObject2.getString("token"));
                    customRestServerConfig.setTokenExpiresAt(jSONObject2.optLong("expiresAt", 0L));
                    m10230(m10233);
                } catch (IOException | CancellationException e) {
                    throw e;
                }
            } catch (Exception e2) {
                throw new IOException("Auth error: " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            m10230(null);
            throw th;
        }
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static int m10235(int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            i4++;
            if (i4 == i3) {
                i5++;
                i4 = 0;
            } else if (i4 > i3) {
                i5++;
                i4 = 1;
            }
        }
        return i4 + 1 > i3 ? i5 + 1 : i5;
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static int m10236(HttpURLConnection httpURLConnection, aj0 aj0Var) {
        m10231(aj0Var);
        int responseCode = httpURLConnection.getResponseCode();
        m10231(aj0Var);
        return responseCode;
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public static void m10237(HttpURLConnection httpURLConnection, byte[] bArr, aj0 aj0Var) {
        m10231(aj0Var);
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        try {
            m10231(aj0Var);
            outputStream.write(bArr);
            m10231(aj0Var);
            outputStream.flush();
            outputStream.close();
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:13:0x006d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static java.io.IOException m10238(java.net.HttpURLConnection r5, int r6, java.lang.String r7, i.aj0 r8) {
        /*
            java.lang.String r0 = "error"
            java.lang.String r1 = "message"
            java.lang.String r2 = " failed ("
            java.lang.String r5 = m10232(r5, r8)     // Catch: java.lang.Exception -> L68 java.util.concurrent.CancellationException -> L9c
            boolean r8 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L68 java.util.concurrent.CancellationException -> L9c
            if (r8 != 0) goto L6d
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6d
            r8.<init>(r5)     // Catch: java.lang.Exception -> L6d
            boolean r3 = r8.has(r1)     // Catch: java.lang.Exception -> L6d
            java.lang.String r4 = "): "
            if (r3 == 0) goto L3f
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Exception -> L6d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6d
            r3.<init>()     // Catch: java.lang.Exception -> L6d
            r3.append(r7)     // Catch: java.lang.Exception -> L6d
            r3.append(r2)     // Catch: java.lang.Exception -> L6d
            r3.append(r6)     // Catch: java.lang.Exception -> L6d
            r3.append(r4)     // Catch: java.lang.Exception -> L6d
            java.lang.String r8 = r8.getString(r1)     // Catch: java.lang.Exception -> L6d
            r3.append(r8)     // Catch: java.lang.Exception -> L6d
            java.lang.String r8 = r3.toString()     // Catch: java.lang.Exception -> L6d
            r0.<init>(r8)     // Catch: java.lang.Exception -> L6d
            goto L9b
        L3f:
            boolean r1 = r8.has(r0)     // Catch: java.lang.Exception -> L6d
            if (r1 == 0) goto L6d
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Exception -> L6d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6d
            r3.<init>()     // Catch: java.lang.Exception -> L6d
            r3.append(r7)     // Catch: java.lang.Exception -> L6d
            r3.append(r2)     // Catch: java.lang.Exception -> L6d
            r3.append(r6)     // Catch: java.lang.Exception -> L6d
            r3.append(r4)     // Catch: java.lang.Exception -> L6d
            java.lang.String r8 = r8.getString(r0)     // Catch: java.lang.Exception -> L6d
            r3.append(r8)     // Catch: java.lang.Exception -> L6d
            java.lang.String r8 = r3.toString()     // Catch: java.lang.Exception -> L6d
            r1.<init>(r8)     // Catch: java.lang.Exception -> L6d
            r0 = r1
            goto L9b
        L68:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()
        L6d:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            r8.append(r2)
            r8.append(r6)
            java.lang.String r6 = ")"
            r8.append(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L8b
            java.lang.String r5 = ""
            goto L91
        L8b:
            java.lang.String r6 = ": "
            java.lang.String r5 = i.f30.m5292(r6, r5)
        L91:
            r8.append(r5)
            java.lang.String r5 = r8.toString()
            r0.<init>(r5)
        L9b:
            return r0
        L9c:
            r5 = move-exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: i.yy.m10238(java.net.HttpURLConnection, int, java.lang.String, i.aj0):java.io.IOException");
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static void m10239(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "Remote path is empty";
        } else if (str.contains("..")) {
            str2 = "Invalid remote path: path traversal (..) not allowed";
        } else if (str.startsWith("/")) {
            str2 = "Invalid remote path: must not start with /";
        } else if (str.contains("//")) {
            str2 = "Invalid remote path: must not contain //";
        } else {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            if (!lowerCase.contains("%2e%2e") && !lowerCase.contains("%2e.") && !lowerCase.contains(".%2e")) {
                return;
            } else {
                str2 = "Invalid remote path: encoded traversal not allowed";
            }
        }
        vk0.m9708(str2);
    }

    public void O(aj0 aj0Var) {
        m10231(aj0Var);
        CustomRestServerConfig m10275 = m10275();
        if (m10275.requiresAuth()) {
            synchronized (this.f17018) {
                m10231(aj0Var);
                if (!m10275.isTokenValid()) {
                    m10234(m10275, aj0Var);
                }
            }
        }
    }

    @Override // i.zf2
    public fg2 getSource() {
        return (jh0) this.f17018;
    }

    @Override // i.p80
    public void onCancel() {
    }

    @Override // i.p80
    public void onDismiss() {
        ((ib0) this.f17018).f7190.finish();
    }

    @Override // i.ae0
    public void onDismiss(ce0 ce0Var) {
    }

    @Override // org.chromium.support_lib_boundary.ExecuteJavaScriptCallbackBoundaryInterface
    public void onFailure(int i2, String str) {
        ja3 ja3Var = (ja3) this.f17017;
        ((s41) this.f17018).getClass();
        ja3Var.onError(new q41(i2 != 1 ? 0 : 1, str));
    }

    @Override // i.p80
    public void onFinish(boolean z) {
    }

    @Override // i.ae0
    public void onIconClick(ce0 ce0Var, int i2, CharSequence charSequence) {
        p7.m8078().m8122(new cb(1, charSequence));
        ce0Var.m3954(i2);
    }

    @Override // i.ae0
    public void onItemClick(ce0 ce0Var, int i2, CharSequence charSequence) {
        ((Downloader) this.f17018).f17713.set(true);
        MaterialEditText materialEditText = (MaterialEditText) this.f17017;
        materialEditText.setEnabled(true);
        materialEditText.setTextProgrammatically(charSequence);
        try {
            ce0Var.dismiss();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // org.chromium.support_lib_boundary.ExecuteJavaScriptCallbackBoundaryInterface
    public void onSuccess(String str) {
        ((ja3) this.f17017).onResult(str);
    }

    @Override // i.p80
    public void showAddDialog(DownloadInfo downloadInfo, List list, String str, boolean z) {
        ((ib0) this.f17018).f7190.m10705(downloadInfo, list, new AtomicBoolean(false), str, true, (AtomicBoolean) this.f17017, z);
    }

    @Override // i.i2
    /* renamed from: ۥۡ۬ۗ */
    public boolean mo5973(j2 j2Var, Menu menu) {
        return ((i2) this.f17017).mo5973(j2Var, menu);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean m10240() {
        synchronized (this) {
            if (((AtomicBoolean) this.f17018).get()) {
                return false;
            }
            ((AtomicInteger) this.f17017).incrementAndGet();
            return true;
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ValueAnimator m10241() {
        ValueAnimator valueAnimator = (ValueAnimator) this.f17017;
        if (((wl2) this.f17018) != null) {
            valueAnimator.addListener(new r6(this, 1));
        }
        return valueAnimator;
    }

    @Override // i.cr
    /* renamed from: ۦۖۘ */
    public void mo4052(ArrayList arrayList, aj0 aj0Var) {
        int i2 = 0;
        while (i2 < arrayList.size()) {
            try {
                aj0Var.m3507();
                int i3 = i2 + 999;
                int min = Math.min(i3, arrayList.size());
                m10250(arrayList.subList(i2, min), aj0Var);
                aj0Var.m3507();
                if (min < arrayList.size()) {
                    SystemClock.sleep(500L);
                }
                i2 = i3;
            } catch (CancellationException unused) {
                aj0Var.m3503();
                return;
            } catch (Exception e) {
                aj0Var.m3504(e.getMessage());
                return;
            }
        }
        aj0Var.m3506(null);
    }

    @Override // i.cr
    /* renamed from: ۦۖۙ */
    public String mo4053() {
        return IDMContextWrapper.wrapWithAppLanguage(d43.f4112).getString(R.string.custom_rest_server);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0 A[Catch: all -> 0x00ca, TRY_ENTER, TryCatch #4 {all -> 0x00ca, blocks: (B:62:0x00b0, B:63:0x00b1, B:64:0x00c9), top: B:60:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1 A[Catch: all -> 0x00ca, TryCatch #4 {all -> 0x00ca, blocks: (B:62:0x00b0, B:63:0x00b1, B:64:0x00c9), top: B:60:0x00ae }] */
    @Override // i.o72
    /* renamed from: ۦۖۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n72 mo5108(String str) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        str.getClass();
        x62 x62Var = (x62) this.f17018;
        if (!str.equals(":memory:")) {
            str = x62Var.f16115.f15981.getDatabasePath(str).getAbsolutePath();
            str.getClass();
        }
        boolean z = true;
        qh0 qh0Var = new qh0(str, (x62Var.f16114 || x62Var.f16113 || str.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = qh0Var.f12322;
        reentrantLock.lock();
        yy yyVar = qh0Var.f12321;
        if (yyVar != null) {
            try {
                yyVar.m10263();
            } catch (Throwable th) {
                th = th;
                z = false;
                try {
                    if (!z) {
                        throw th;
                    }
                    throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
        try {
            try {
                if (x62Var.f16113) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                n72 mo5108 = ((o72) this.f17017).mo5108(str);
                if (x62Var.f16114) {
                    uv2.m9558(mo5108, x62Var.f16115.f15978 == z62.f17165 ? "PRAGMA synchronous = NORMAL" : "PRAGMA synchronous = FULL");
                    x62.m9888(mo5108);
                    x62Var.f16111.mo9302(mo5108);
                } else {
                    try {
                        x62Var.f16113 = true;
                        x62.m9889(x62Var, mo5108);
                        x62Var.f16113 = false;
                    } catch (Throwable th2) {
                        x62Var.f16113 = false;
                        throw th2;
                    }
                }
                if (yyVar != null && (fileChannel2 = (FileChannel) yyVar.f17018) != null) {
                    try {
                        fileChannel2.close();
                        yyVar.f17018 = null;
                    } finally {
                    }
                }
                return mo5108;
            } catch (Throwable th3) {
                if (yyVar != null && (fileChannel = (FileChannel) yyVar.f17018) != null) {
                    try {
                        fileChannel.close();
                        yyVar.f17018 = null;
                    } finally {
                    }
                }
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            if (!z) {
            }
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۛ */
    public int mo4054() {
        return 3;
    }

    @Override // i.zf2
    /* renamed from: ۦۖۜ */
    public nf2 mo8085() {
        return (ih0) this.f17017;
    }

    @Override // i.i2
    /* renamed from: ۦۖ۟ */
    public boolean mo5974(j2 j2Var, Menu menu) {
        ViewGroup viewGroup = ((n8) this.f17018).f10081;
        u53 u53Var = i63.f7043;
        x53.m9886(viewGroup);
        return ((i2) this.f17017).mo5974(j2Var, menu);
    }

    @Override // i.cr
    /* renamed from: ۦۖ۠ */
    public void mo4055(aj0 aj0Var) {
        try {
            ArrayList arrayList = new ArrayList();
            String str = null;
            do {
                aj0Var.m3507();
                mj0 m10252 = m10252(str, aj0Var);
                aj0Var.m3507();
                arrayList.addAll(m10252.f9666);
                str = m10252.f9665;
                if (!TextUtils.isEmpty(str)) {
                    SystemClock.sleep(500L);
                }
            } while (!TextUtils.isEmpty(str));
            aj0Var.m3506(new mj0(arrayList, null));
        } catch (CancellationException unused) {
            aj0Var.m3503();
        } catch (Exception e) {
            aj0Var.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۡ */
    public void mo4056(aj0 aj0Var) {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    aj0Var.m3507();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m10275().buildUrl("/storage"));
                    sb.append("?folder=");
                    String str = "1DMP_Settings_Backups";
                    HashMap hashMap = d43.O;
                    try {
                        str = URLEncoder.encode("1DMP_Settings_Backups");
                    } catch (Throwable unused) {
                    }
                    sb.append(str);
                    httpURLConnection = m10247(sb.toString(), "GET", null, aj0Var);
                    JSONObject jSONObject = new JSONObject(m10232(httpURLConnection, aj0Var));
                    aj0Var.m3507();
                    ki2 ki2Var = new ki2(jSONObject.optLong("usedBytes", -1L), jSONObject.optLong("totalBytes", -1L), jSONObject.optLong("fileCount", -1L));
                    ki2Var.f8441 = jSONObject.has("totalBytes") && !jSONObject.isNull("totalBytes") && jSONObject.getLong("totalBytes") == -1;
                    aj0Var.m3506(ki2Var);
                } finally {
                    m10230(httpURLConnection);
                }
            } catch (CancellationException unused2) {
                aj0Var.m3503();
            }
        } catch (Exception e) {
            aj0Var.m3504(e.getMessage());
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۢ */
    public boolean mo4057() {
        CustomRestServerConfig customRestServerConfig = (CustomRestServerConfig) this.f17017;
        return customRestServerConfig != null && customRestServerConfig.isValid();
    }

    @Override // i.lf0
    /* renamed from: ۦۖۤ */
    public boolean mo6762(CharSequence charSequence, int i2, int i3, fw2 fw2Var) {
        if ((fw2Var.f5792 & 4) <= 0) {
            if (((ex2) this.f17017) == null) {
                this.f17017 = new ex2(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            ((hq) this.f17018).getClass();
            ((ex2) this.f17017).setSpan(new gw2(fw2Var), i2, i3, 33);
        }
        return true;
    }

    @Override // i.lf0
    /* renamed from: ۦۖۥ */
    public Object mo6763() {
        return (ex2) this.f17017;
    }

    @Override // i.cr
    /* renamed from: ۦۖۦ */
    public void mo4058(String str, lx0 lx0Var, long j, je jeVar, ue ueVar) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        String str2;
        FileOutputStream fileOutputStream = null;
        HttpURLConnection httpURLConnection3 = null;
        HttpURLConnection httpURLConnection4 = null;
        HttpURLConnection httpURLConnection5 = null;
        fileOutputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        try {
            try {
                ueVar.m3507();
                m10239(str);
                m10253(ueVar);
                ueVar.m3507();
                FileOutputStream m7025 = lx0Var.m7025(null);
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(((CustomRestServerConfig) this.f17017).buildUrl("/download"));
                    sb.append("?path=");
                    HashMap hashMap = d43.O;
                    try {
                        str2 = URLEncoder.encode(str);
                    } catch (Throwable unused) {
                        str2 = str;
                    }
                    sb.append(str2);
                    httpURLConnection2 = m10247(sb.toString(), "GET", null, ueVar);
                    try {
                        long contentLength = httpURLConnection2.getContentLength();
                        InputStream m10228 = m10228(httpURLConnection2);
                        try {
                            byte[] bArr = new byte[8192];
                            long j2 = 0;
                            while (true) {
                                ueVar.m3507();
                                int read = m10228.read(bArr);
                                ueVar.m3507();
                                if (read < 0) {
                                    break;
                                }
                                m7025.write(bArr, 0, read);
                                j2 += read;
                                jeVar.m6244(j2, contentLength > 0 ? contentLength : j);
                            }
                            m10228.close();
                            ueVar.m3507();
                            m7025.flush();
                            ueVar.m3506(null);
                            d43.m4387(m7025);
                        } finally {
                        }
                    } catch (CancellationException unused2) {
                        httpURLConnection3 = httpURLConnection2;
                        httpURLConnection = httpURLConnection3;
                        fileOutputStream = m7025;
                        ueVar.m3503();
                        httpURLConnection2 = httpURLConnection;
                        d43.m4387(fileOutputStream);
                        m10230(httpURLConnection2);
                    } catch (Exception e) {
                        e = e;
                        httpURLConnection4 = httpURLConnection2;
                        httpURLConnection = httpURLConnection4;
                        fileOutputStream = m7025;
                        ueVar.m3504(e.getMessage());
                        httpURLConnection2 = httpURLConnection;
                        d43.m4387(fileOutputStream);
                        m10230(httpURLConnection2);
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection5 = httpURLConnection2;
                        httpURLConnection = httpURLConnection5;
                        fileOutputStream = m7025;
                        d43.m4387(fileOutputStream);
                        m10230(httpURLConnection);
                        throw th;
                    }
                } catch (CancellationException unused3) {
                } catch (Exception e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (CancellationException unused4) {
            httpURLConnection = null;
        } catch (Exception e3) {
            e = e3;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
        m10230(httpURLConnection2);
    }

    @Override // i.cr
    /* renamed from: ۦۖۧ */
    public void mo4059(String str, lx0 lx0Var, long j, je jeVar, td tdVar) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Exception exc;
        HttpURLConnection httpURLConnection2;
        FileInputStream fileInputStream = null;
        try {
            tdVar.m3507();
            m10239(str);
            m10253(tdVar);
            tdVar.m3507();
            FileInputStream m7012 = lx0Var.m7012();
            try {
                try {
                    String str2 = "----1DMBoundary" + UUID.randomUUID().toString().replace("-", "");
                    tdVar.m3507();
                    HttpURLConnection m10262 = m10262(m10275().buildUrl("/upload"));
                    m10262.setRequestMethod("POST");
                    m10262.setRequestProperty(HttpConnection.CONTENT_TYPE, "multipart/form-data; boundary=".concat(str2));
                    m10262.setDoOutput(true);
                    m10262.setChunkedStreamingMode(0);
                    DataOutputStream dataOutputStream = new DataOutputStream(m10262.getOutputStream());
                    try {
                        tdVar.m3507();
                        dataOutputStream.writeBytes("--" + str2 + "\r\n");
                        dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"folder\"\r\n\r\n");
                        dataOutputStream.writeBytes("1DMP_Settings_Backups\r\n");
                        String replaceAll = str.isEmpty() ? "backup" : str.replaceAll("[\\\\/:*?\"<>|\\r\\n]", "_");
                        dataOutputStream.writeBytes("--" + str2 + "\r\n");
                        dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"file\"; filename=\"" + replaceAll + "\"\r\n");
                        dataOutputStream.writeBytes("Content-Type: application/vnd.1dm.backup\r\n\r\n");
                        byte[] bArr = new byte[8192];
                        long j2 = 0;
                        while (true) {
                            tdVar.m3507();
                            int read = m7012.read(bArr);
                            tdVar.m3507();
                            if (read < 0) {
                                break;
                            }
                            dataOutputStream.write(bArr, 0, read);
                            j2 += read;
                            if (jeVar != null) {
                                jeVar.m6244(j2, j);
                            }
                        }
                        tdVar.m3507();
                        dataOutputStream.writeBytes("\r\n--" + str2 + "--\r\n");
                        dataOutputStream.flush();
                        dataOutputStream.close();
                        int m10236 = m10236(m10262, tdVar);
                        if (m10236 < 200 || m10236 >= 300) {
                            throw m10238(m10262, m10236, "Upload", tdVar);
                        }
                        String m10232 = m10232(m10262, tdVar);
                        if (!TextUtils.isEmpty(m10232)) {
                            try {
                                JSONObject jSONObject = new JSONObject(m10232);
                                if (jSONObject.has("path")) {
                                    str = jSONObject.getString("path");
                                }
                            } catch (Exception unused) {
                            }
                        }
                        tdVar.m3506(str);
                        d43.m4387(m7012);
                        m10230(m10262);
                    } finally {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = null;
                    fileInputStream = m7012;
                    d43.m4387(fileInputStream);
                    m10230(httpURLConnection);
                    throw th;
                }
            } catch (CancellationException unused2) {
                httpURLConnection2 = null;
                fileInputStream = m7012;
                try {
                    tdVar.m3503();
                    d43.m4387(fileInputStream);
                    m10230(httpURLConnection2);
                } catch (Throwable th3) {
                    httpURLConnection = httpURLConnection2;
                    th = th3;
                    d43.m4387(fileInputStream);
                    m10230(httpURLConnection);
                    throw th;
                }
            } catch (Exception e) {
                exc = e;
                httpURLConnection = null;
                fileInputStream = m7012;
                try {
                    tdVar.m3504(exc.getMessage());
                    d43.m4387(fileInputStream);
                    m10230(httpURLConnection);
                } catch (Throwable th4) {
                    th = th4;
                    d43.m4387(fileInputStream);
                    m10230(httpURLConnection);
                    throw th;
                }
            }
        } catch (CancellationException unused3) {
            httpURLConnection2 = null;
        } catch (Exception e2) {
            exc = e2;
            httpURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
    }

    @Override // i.cr
    /* renamed from: ۦۖۨ */
    public void mo4060() {
        CustomRestServerConfig customRestServerConfig = (CustomRestServerConfig) this.f17017;
        HttpURLConnection httpURLConnection = null;
        if (customRestServerConfig != null) {
            try {
                if (customRestServerConfig.isTokenValid()) {
                    httpURLConnection = m10262(customRestServerConfig.buildUrl("/logout"));
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.getResponseCode();
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                m10230(httpURLConnection);
                throw th;
            }
        }
        m10230(httpURLConnection);
        if (customRestServerConfig != null) {
            customRestServerConfig.clearToken();
        }
    }

    @Override // i.i2
    /* renamed from: ۦۖ۫ */
    public boolean mo5975(j2 j2Var, MenuItem menuItem) {
        return ((i2) this.f17017).mo5975(j2Var, menuItem);
    }

    @Override // i.i2
    /* renamed from: ۦۖ۬ */
    public void mo5976(j2 j2Var) {
        ((i2) this.f17017).mo5976(j2Var);
        n8 n8Var = (n8) this.f17018;
        if (n8Var.f10056 != null) {
            n8Var.f10058.getDecorView().removeCallbacks(n8Var.f10049);
        }
        if (n8Var.f10055 != null) {
            x73 x73Var = n8Var.f10050;
            if (x73Var != null) {
                x73Var.m9900();
            }
            x73 m6039 = i63.m6039(n8Var.f10055);
            m6039.m9901(0.0f);
            n8Var.f10050 = m6039;
            m6039.m9895(new f8(this, 2));
        }
        x7 x7Var = n8Var.f10063;
        if (x7Var != null) {
            x7Var.onSupportActionModeFinished(n8Var.f10052);
        }
        n8Var.f10052 = null;
        ViewGroup viewGroup = n8Var.f10081;
        u53 u53Var = i63.f7043;
        x53.m9886(viewGroup);
        n8Var.m7499();
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public String m10242(int i2) {
        int i3;
        Context context = (Context) this.f17017;
        int m9748 = vs1.m9748(i2);
        if (m9748 == 1) {
            i3 = R.string.provider_not_configured;
        } else {
            if (m9748 != 2) {
                return "";
            }
            i3 = R.string.provider_not_authenticated;
        }
        return context.getString(i3);
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public int m10243(int i2, cr crVar) {
        if (crVar == null || !m10265(i2)) {
            return 2;
        }
        return crVar.mo4057() ? 1 : 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d4  */
    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10244(cr crVar, Integer[] numArr, String str, je jeVar, aj0 aj0Var) {
        aj0 aj0Var2;
        Throwable th;
        String absolutePath;
        String str2;
        Context context;
        Context context2 = (Context) this.f17017;
        lx0 lx0Var = null;
        try {
            try {
                aj0Var.m3507();
                try {
                    if (crVar instanceof db1) {
                        absolutePath = ((db1) crVar).f4320;
                    } else {
                        File file = new File(context2.getCacheDir(), "restore_backup");
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        absolutePath = file.getAbsolutePath();
                    }
                    str2 = absolutePath;
                    context = (Context) this.f17017;
                } catch (Throwable th2) {
                    th = th2;
                    aj0Var2 = aj0Var;
                }
            } catch (Throwable th3) {
                th = th3;
                aj0Var2 = aj0Var;
            }
            try {
                lx0 m6749 = lc.m6749(context, (HistoryDatabase) this.f17018, str2, rz0.m8997(context, -1), Arrays.asList(numArr), aj0Var, str);
                aj0Var2 = aj0Var;
                try {
                    try {
                        aj0Var2.m3507();
                        if (!(crVar instanceof db1)) {
                            long m7021 = m6749.m7021(false);
                            if (jeVar != null) {
                                try {
                                    jeVar.m6244(0L, m7021);
                                } catch (Exception e) {
                                    m10229(m6749);
                                    throw e;
                                }
                            }
                            crVar.mo4059(m6749.f9191.getName(), m6749, m7021, jeVar, new td(this, aj0Var2, m6749, crVar));
                            return;
                        }
                        try {
                            ox0 m4567 = d43.m4567(context2);
                            long currentTimeMillis = System.currentTimeMillis();
                            m4567.f11173 = currentTimeMillis;
                            d43.m4566(d43.f4112).m7590("last_backup_timestamp", String.valueOf(currentTimeMillis));
                            ox0 m45672 = d43.m4567(context2);
                            String mo4053 = ((db1) crVar).mo4053();
                            m45672.f11170 = mo4053;
                            nx0 m4566 = d43.m4566(d43.f4112);
                            if (mo4053 == null) {
                                mo4053 = "";
                            }
                            m4566.m7590("last_backup_provider", mo4053);
                            d43.m4567(context2).m7965(null);
                        } catch (Exception unused) {
                        }
                        aj0Var2.m3506(m6749.f9191.getAbsolutePath());
                    } catch (CancellationException unused2) {
                        lx0Var = m6749;
                        if (lx0Var != null) {
                            m10229(lx0Var);
                        }
                        aj0Var2.m3503();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    lx0Var = m6749;
                    if (lx0Var != null) {
                        m10229(lx0Var);
                    }
                    if (!aj0Var2.isCancelled()) {
                        d43.m4567(context2).m7965(th.getMessage());
                    }
                    aj0Var2.m3504(th.getMessage());
                }
            } catch (CancellationException unused3) {
                aj0Var2 = aj0Var;
            } catch (Throwable th5) {
                th = th5;
                aj0Var2 = aj0Var;
                th = th;
                if (lx0Var != null) {
                }
                if (!aj0Var2.isCancelled()) {
                }
                aj0Var2.m3504(th.getMessage());
            }
        } catch (CancellationException unused4) {
            aj0Var2 = aj0Var;
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public void m10245(aj0 aj0Var) {
        m10231(aj0Var);
        CustomRestServerConfig customRestServerConfig = (CustomRestServerConfig) this.f17017;
        if (customRestServerConfig.requiresAuth()) {
            synchronized (this.f17018) {
                m10231(aj0Var);
                m10234(customRestServerConfig, aj0Var);
            }
        }
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public ArrayList m10246() {
        Lock readLock = ((ReentrantReadWriteLock) this.f17018).readLock();
        try {
            readLock.lock();
            return new ArrayList(((LinkedHashMap) this.f17017).entrySet());
        } finally {
            readLock.unlock();
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0072: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:43:0x0072 */
    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public HttpURLConnection m10247(String str, String str2, byte[] bArr, aj0 aj0Var) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        HttpURLConnection httpURLConnection3 = null;
        try {
            try {
                try {
                    httpURLConnection = m10271(str, str2, bArr, aj0Var);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection3 = httpURLConnection2;
                    m10230(httpURLConnection3);
                    throw th;
                }
            } catch (ConnectException | SocketTimeoutException unused) {
                httpURLConnection = null;
            }
            try {
                int m10236 = m10236(httpURLConnection, aj0Var);
                if (m10236 == 401) {
                    m10230(httpURLConnection);
                    m10245(aj0Var);
                    httpURLConnection = m10271(str, str2, bArr, aj0Var);
                    m10236 = m10236(httpURLConnection, aj0Var);
                }
                if (m10236 >= 500) {
                    m10230(httpURLConnection);
                    try {
                        Thread.sleep(300L);
                    } catch (InterruptedException unused2) {
                        Thread.currentThread().interrupt();
                    }
                    httpURLConnection = m10271(str, str2, bArr, aj0Var);
                    m10236 = m10236(httpURLConnection, aj0Var);
                }
                if (m10236 >= 200 && m10236 < 300) {
                    return httpURLConnection;
                }
                m10230(httpURLConnection);
                throw m10238(httpURLConnection, m10236, str2, aj0Var);
            } catch (ConnectException | SocketTimeoutException unused3) {
                m10230(httpURLConnection);
                m10231(aj0Var);
                try {
                    Thread.sleep(300L);
                } catch (InterruptedException unused4) {
                    Thread.currentThread().interrupt();
                }
                httpURLConnection3 = m10271(str, str2, bArr, aj0Var);
                int m102362 = m10236(httpURLConnection3, aj0Var);
                if (m102362 >= 200 && m102362 < 300) {
                    return httpURLConnection3;
                }
                m10230(httpURLConnection3);
                throw m10238(httpURLConnection3, m102362, str2, aj0Var);
            }
        } catch (Throwable th2) {
            th = th2;
            m10230(httpURLConnection3);
            throw th;
        }
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public Object m10248(Serializable serializable) {
        Lock readLock = ((ReentrantReadWriteLock) this.f17018).readLock();
        try {
            readLock.lock();
            return ((LinkedHashMap) this.f17017).get(serializable);
        } finally {
            readLock.unlock();
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public cr m10249(int i2) {
        Context context = (Context) this.f17017;
        if (i2 == 0) {
            return new db1(d43.m4567(context).f10951);
        }
        if (i2 == 1) {
            return yr0.m10202(context);
        }
        if (i2 == 2) {
            return fd0.m5354(context);
        }
        if (i2 != 3) {
            return null;
        }
        return m10227(context);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public void m10250(List list, aj0 aj0Var) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        jSONObject.put("paths", jSONArray);
        jSONObject.put(BookmarksWriter.FOLDER, "1DMP_Settings_Backups");
        m10230(m10247(m10275().buildUrl("/delete"), "POST", jSONObject.toString().getBytes(StandardCharsets.UTF_8), aj0Var));
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean m10251(Object obj) {
        Lock readLock = ((ReentrantReadWriteLock) this.f17018).readLock();
        try {
            readLock.lock();
            return ((LinkedHashMap) this.f17017).containsKey(obj);
        } finally {
            readLock.unlock();
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public mj0 m10252(String str, aj0 aj0Var) {
        String str2;
        StringBuilder sb = new StringBuilder(m10275().buildUrl("/list"));
        sb.append("?folder=");
        String str3 = "1DMP_Settings_Backups";
        HashMap hashMap = d43.O;
        try {
            str3 = URLEncoder.encode("1DMP_Settings_Backups");
        } catch (Throwable unused) {
        }
        sb.append(str3);
        if (!TextUtils.isEmpty(str)) {
            sb.append("&page=");
            try {
                str2 = URLEncoder.encode(str);
            } catch (Throwable unused2) {
                str2 = str;
            }
            sb.append(str2);
        }
        sb.append("&pageSize=200");
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection m10247 = m10247(sb.toString(), "GET", null, aj0Var);
            try {
                JSONObject jSONObject = new JSONObject(m10232(m10247, aj0Var));
                ArrayList arrayList = new ArrayList();
                JSONArray optJSONArray = jSONObject.optJSONArray("files");
                if (optJSONArray != null) {
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        m10231(aj0Var);
                        JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                        arrayList.add(new mc(jSONObject2.optString("name", ""), jSONObject2.optString("path", ""), jSONObject2.optLong("size", 0L), jSONObject2.optString("mimeType", "application/vnd.1dm.backup"), jSONObject2.optLong("lastModified", 0L) * 1000));
                    }
                }
                mj0 mj0Var = new mj0(arrayList, jSONObject.isNull("nextPageToken") ? null : jSONObject.optString("nextPageToken", null));
                m10230(m10247);
                return mj0Var;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = m10247;
                m10230(httpURLConnection);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public void m10253(aj0 aj0Var) {
        m10231(aj0Var);
        CustomRestServerConfig m10275 = m10275();
        if (m10275.requiresAuth()) {
            synchronized (this.f17018) {
                m10231(aj0Var);
                if (!m10275.isTokenValidFor(300L)) {
                    m10234(m10275, aj0Var);
                }
            }
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public void m10254() {
        Lock writeLock = ((ReentrantReadWriteLock) this.f17018).writeLock();
        try {
            writeLock.lock();
            ((LinkedHashMap) this.f17017).clear();
        } finally {
            writeLock.unlock();
        }
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public Object m10255(Serializable serializable) {
        Lock writeLock = ((ReentrantReadWriteLock) this.f17018).writeLock();
        try {
            writeLock.lock();
            return ((LinkedHashMap) this.f17017).remove(serializable);
        } finally {
            writeLock.unlock();
        }
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public void m10256() {
        synchronized (((ym) this.f17018)) {
            int i2 = ((na0) this.f17017).f10153;
            if (i2 == 131) {
                ((ym) this.f17018).onCreateFile(((na0) this.f17017).f10146, ((na0) this.f17017).f10142);
            } else if (i2 == 139) {
                ((ym) this.f17018).onConnectTorrent(((na0) this.f17017).f10152);
            } else if (i2 != 143) {
                if (i2 != 144) {
                    if (i2 == 158) {
                        ((ym) this.f17018).mo5752(((na0) this.f17017).f10154);
                    } else if (i2 != 159) {
                        switch (i2) {
                            case 101:
                                ((ym) this.f17018).onStarted();
                                break;
                            case 102:
                                ((ym) this.f17018).onConnecting();
                                break;
                            case 103:
                                ym ymVar = (ym) this.f17018;
                                na0 na0Var = (na0) this.f17017;
                                String str = na0Var.f10151;
                                String audioUri = na0Var.f10155.getAudioUri();
                                long j = ((na0) this.f17017).f10146;
                                boolean z = ((na0) this.f17017).f10150;
                                na0 na0Var2 = (na0) this.f17017;
                                String str2 = na0Var2.f10140;
                                String str3 = na0Var2.f10141;
                                int i3 = na0Var2.f10138;
                                na0 na0Var3 = (na0) this.f17017;
                                String str4 = na0Var3.f10139;
                                String str5 = na0Var3.f10143;
                                int i4 = na0Var3.f10135;
                                int i5 = ((na0) this.f17017).f10136;
                                na0 na0Var4 = (na0) this.f17017;
                                ymVar.mo5757(str, audioUri, j, z, str2, str3, i3, str4, str5, i4, i5, na0Var4.f10157, na0Var4.f10137, na0Var4.f10155);
                                break;
                            case 104:
                                ym ymVar2 = (ym) this.f17018;
                                long j2 = ((na0) this.f17017).f10144.get();
                                long j3 = ((na0) this.f17017).f10146;
                                na0 na0Var5 = (na0) this.f17017;
                                ymVar2.mo5743(j2, j3, na0Var5.f10148, na0Var5.f10158, ((na0) this.f17017).f10156, ((na0) this.f17017).f10155.getM3u8PartsStatus(), ((na0) this.f17017).f10155.getActiveTimeRaw(), ((na0) this.f17017).f10155.getM3u8Eta());
                                break;
                            case 105:
                                ((ym) this.f17018).mo5744(((na0) this.f17017).f10144.get(), ((na0) this.f17017).f10149, ((na0) this.f17017).f10145);
                                break;
                            case 106:
                                ((ym) this.f17018).mo5751();
                                break;
                            case 107:
                                ((ym) this.f17018).mo5758();
                                break;
                            default:
                                switch (i2) {
                                    case 149:
                                        break;
                                    case 150:
                                    case 151:
                                    case 152:
                                    case 153:
                                        ((ym) this.f17018).mo5749(((na0) this.f17017).f10154, ((na0) this.f17017).f10153);
                                        break;
                                    default:
                                        if (d43.m4741(((na0) this.f17017).f10153)) {
                                            ym ymVar3 = (ym) this.f17018;
                                            na0 na0Var6 = (na0) this.f17017;
                                            q80 q80Var = na0Var6.f10147;
                                            int i6 = na0Var6.f10153;
                                            long j4 = ((na0) this.f17017).f10146;
                                            ymVar3.mo5761(q80Var, i6, 0);
                                            break;
                                        }
                                        break;
                                }
                        }
                    } else {
                        ((ym) this.f17018).mo5750(((na0) this.f17017).f10147);
                    }
                }
                float f = ((na0) this.f17017).f10154;
                ym ymVar4 = (ym) this.f17018;
                na0 na0Var7 = (na0) this.f17017;
                if (f < 0.0f) {
                    ymVar4.mo5763(na0Var7.f10153, ((na0) this.f17017).f10146, ((na0) this.f17017).f10144.get(), ((na0) this.f17017).f10145);
                } else {
                    ymVar4.mo5749(((na0) this.f17017).f10154, na0Var7.f10153);
                }
            } else {
                ((ym) this.f17018).mo5754(((na0) this.f17017).f10135, ((na0) this.f17017).f10150);
            }
        }
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public void m10257(Serializable serializable, Object obj) {
        Lock writeLock = ((ReentrantReadWriteLock) this.f17018).writeLock();
        try {
            writeLock.lock();
            ((LinkedHashMap) this.f17017).put(serializable, obj);
        } finally {
            writeLock.unlock();
        }
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public void m10258(int i2, String str, String str2) {
        na0 na0Var = (na0) this.f17017;
        na0Var.f10140 = str;
        na0Var.f10141 = str2;
        na0Var.f10138 = i2;
        ((ym) this.f17018).mo5742(i2, str, str2);
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public void m10259(q80 q80Var) {
        na0 na0Var = (na0) this.f17017;
        na0Var.f10147 = q80Var;
        na0Var.f10153 = 159;
        m10256();
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public void m10260(long j, long j2, TreeMap treeMap, long j3, long j4) {
        ((na0) this.f17017).f10144.set(j);
        ((na0) this.f17017).f10146 = j2;
        na0 na0Var = (na0) this.f17017;
        na0Var.f10148 = treeMap;
        na0Var.f10153 = 104;
        ((na0) this.f17017).f10155.setActiveTime(j3);
        ((na0) this.f17017).f10155.setM3u8Eta(j4);
        ((ym) this.f17018).mo5743(j, j2, treeMap, ((na0) this.f17017).f10158, ((na0) this.f17017).f10156, ((na0) this.f17017).f10155.getM3u8PartsStatus(), j3, j4);
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public void m10261(rn0 rn0Var) {
        mh mhVar = (mh) this.f17018;
        ed1 ed1Var = (ed1) this.f17017;
        int i2 = rn0Var.f12970;
        if (i2 != 0) {
            mhVar.execute(new jn(i2, 0, ed1Var));
        } else {
            mhVar.execute(new xq0(4, ed1Var, rn0Var.f12971));
        }
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public HttpURLConnection m10262(String str) {
        HttpURLConnection m10233 = m10233(str);
        String cachedToken = ((CustomRestServerConfig) this.f17017).getCachedToken();
        if (!TextUtils.isEmpty(cachedToken)) {
            m10233.setRequestProperty("Authorization", "Bearer " + cachedToken);
        }
        return m10233;
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public void m10263() {
        String str = (String) this.f17017;
        if (((FileChannel) this.f17018) == null) {
            try {
                File file = new File(str);
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                this.f17018 = channel;
                if (channel != null) {
                    channel.lock();
                }
            } catch (Throwable th) {
                FileChannel fileChannel = (FileChannel) this.f17018;
                if (fileChannel != null) {
                    fileChannel.close();
                }
                this.f17018 = null;
                ab2.m3400(f30.m5288("Unable to lock file: '", str, "'."), th);
            }
        }
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public void m10264() {
        ((SparseIntArray) this.f17017).clear();
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public boolean m10265(int i2) {
        String str;
        Context context = (Context) this.f17017;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    str = d43.m4567(context).f11174;
                } else if (i2 == 3) {
                    String str2 = d43.m4567(context).f11175;
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            CustomRestServerConfig customRestServerConfig = (CustomRestServerConfig) d43.f4186.m10087(CustomRestServerConfig.class, str2);
                            if (customRestServerConfig != null) {
                                if (customRestServerConfig.isValid()) {
                                    return true;
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            } else if (d43.m4567(context).m7901() != null) {
                return true;
            }
            return false;
        }
        str = d43.m4567(context).f10951;
        return true ^ TextUtils.isEmpty(str);
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public void m10266(q80 q80Var, int i2, int i3) {
        na0 na0Var = (na0) this.f17017;
        na0Var.f10147 = q80Var;
        na0Var.f10153 = i2;
        ym ymVar = (ym) this.f17018;
        long j = ((na0) this.f17017).f10146;
        ymVar.mo5761(q80Var, i2, i3);
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public void m10267(boolean z, boolean z2, boolean z3) {
        ((na0) this.f17017).f10155.setfFmpegConcatRequired(z).setfFmpegConcatRequiredForAudio(z2).setfFmpegConcatRequiredForVideo(z3);
        ((ym) this.f17018).mo5753(z, z2, z3);
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public void m10268(v91 v91Var) {
        Lock readLock = ((ReentrantReadWriteLock) this.f17018).readLock();
        try {
            readLock.lock();
            for (Object obj : ((LinkedHashMap) this.f17017).values()) {
                if (v91Var.mo8828()) {
                    break;
                } else {
                    v91Var.mo8827(obj);
                }
            }
        } finally {
            readLock.unlock();
        }
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public ArrayList m10269() {
        Lock readLock = ((ReentrantReadWriteLock) this.f17018).readLock();
        try {
            readLock.lock();
            return new ArrayList(((LinkedHashMap) this.f17017).values());
        } finally {
            readLock.unlock();
        }
    }

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public void m10270(byte[] bArr) {
        if (bArr != null) {
            synchronized (this.f17018) {
                ((FileOutputStream) this.f17017).write(bArr);
                ((FileOutputStream) this.f17017).flush();
            }
        }
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public HttpURLConnection m10271(String str, String str2, byte[] bArr, aj0 aj0Var) {
        O(aj0Var);
        m10231(aj0Var);
        HttpURLConnection m10262 = m10262(str);
        try {
            m10262.setRequestMethod(str2);
            if (bArr != null) {
                m10262.setRequestProperty(HttpConnection.CONTENT_TYPE, "application/json; charset=utf-8");
                m10262.setDoOutput(true);
                m10237(m10262, bArr, aj0Var);
            }
            return m10262;
        } catch (IOException | RuntimeException e) {
            m10230(m10262);
            throw e;
        }
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public int m10272() {
        Lock readLock = ((ReentrantReadWriteLock) this.f17018).readLock();
        try {
            readLock.lock();
            return ((LinkedHashMap) this.f17017).size();
        } finally {
            readLock.unlock();
        }
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public void m10273() {
        synchronized (this) {
            ((AtomicInteger) this.f17017).decrementAndGet();
            if (((AtomicInteger) this.f17017).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public Map.Entry m10274() {
        Lock writeLock = ((ReentrantReadWriteLock) this.f17018).writeLock();
        try {
            writeLock.lock();
            Iterator it = ((LinkedHashMap) this.f17017).entrySet().iterator();
            if (!it.hasNext()) {
                writeLock.unlock();
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            it.remove();
            return entry;
        } finally {
            writeLock.unlock();
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public CustomRestServerConfig m10275() {
        CustomRestServerConfig customRestServerConfig = (CustomRestServerConfig) this.f17017;
        if (customRestServerConfig != null && customRestServerConfig.isValid()) {
            return customRestServerConfig;
        }
        vk0.m9708("Custom server not configured");
        return null;
    }
}
