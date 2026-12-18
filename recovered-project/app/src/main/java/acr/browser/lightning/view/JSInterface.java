package acr.browser.lightning.view;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.activity.IncognitoActivity;
import acr.browser.lightning.activity.TextViewerActivity;
import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.constant.StartPageHelper;
import acr.browser.lightning.constant.StartPageNewsFetcher;
import acr.browser.lightning.constant.StartPageNewsStore;
import acr.browser.lightning.constant.StartPageSettingsStore;
import acr.browser.lightning.constant.StartPageShortcutStore;
import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import acr.browser.lightning.search.SuggestionsManager;
import acr.browser.lightning.utils.DataHolder;
import acr.browser.lightning.utils.PageTranslator;
import acr.browser.lightning.view.JSInterface;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.BannerInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.google.firebase.messaging.Constants;
import com.turbr00t.idm.R;
import i.ab2;
import i.ai;
import i.ak0;
import i.ay2;
import i.bb1;
import i.c01;
import i.ce;
import i.ck;
import i.ck1;
import i.d43;
import i.e10;
import i.f90;
import i.fb;
import i.fu;
import i.h20;
import i.he;
import i.ja0;
import i.jw0;
import i.k1;
import i.l1;
import i.lx0;
import i.m1;
import i.m31;
import i.mk;
import i.n9;
import i.ok1;
import i.ou;
import i.ox0;
import i.p7;
import i.p80;
import i.qh2;
import i.qi;
import i.rh2;
import i.rz0;
import i.u02;
import i.v31;
import i.va3;
import i.vb1;
import i.vw0;
import i.w31;
import i.w52;
import i.x31;
import i.xd;
import i.xm;
import i.y92;
import i.yw1;
import i.yy;
import i.z31;
import idm.internet.download.manager.DownloadService;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class JSInterface implements p80 {
    private static final int AJAX_CAPTURE_MODE = 1;
    private static final int AJAX_FETCH_MODE = 2;
    private static final int AJAX_RELAY_MODE = 4;
    private static final int JSON_URL_CAPTURE_HTML_LENGTH_MAX = 22528;
    private static final int JSON_URL_CAPTURE_URL_COUNT_MAX = 4;
    private static final String M3U8_TEXT_VIEW = "</head><body><pre style=\"word-wrap: break-word; white-space: pre-wrap;\">#extm3u";
    private static final int TEXT_SELECTION_FACEBOOK_MODE = 1;
    private static final int TEXT_SELECTION_FULL_MODE = 2;
    private static final int URL_LENGTH_MAX = 4096;
    private static final int VIEWPORT_DESKTOP_MODE = 1;
    private static final int VIEWPORT_FORCE_ZOOM_MODE = 2;
    private Pattern captureExtensionsPattern;
    private boolean globalExecutor;
    private boolean globalM3u8Executor;
    private final ExecutorService mExecutorService;
    private final WeakReference<LightningView> mLightningViewWeakReference;
    private final ExecutorService mM3u8ExecutorService;
    private final WeakReference<WClient> mWClientWeakReference;
    private StartPageNewsFetcher.NewsRequest startPageNewsRequest;
    private static final Pattern cssStyleUrlMatch = Pattern.compile("\\(['\"](.*?)['\"]\\)", 2);
    private static final Pattern JSON_HTTP_URL_PATTERN = Pattern.compile("\"(https?:\\\\?/\\\\?/(?:\\\\.|[^\"\\\\])*)\"", 2);
    private static final AtomicLong blobIdCounter = new AtomicLong(System.currentTimeMillis());
    public static Pattern mVideoExtensions = Pattern.compile("(\\.m3u8|\\.mkv|\\.flv|\\.vob|\\.avi|\\.wmv|\\.mp4|\\.mpg|\\.mp2|\\.mpeg|\\.mpe|\\.mpv|\\.m2v|\\.m4v|\\.3gp|\\.3g2|\\.webm)", 2);
    public static Pattern mVideoExtensionsWithSubtitles = Pattern.compile("(\\.m3u8|\\.mkv|\\.flv|\\.vob|\\.avi|\\.wmv|\\.mp4|\\.mpg|\\.mp2|\\.mpeg|\\.mpe|\\.mpv|\\.m2v|\\.m4v|\\.3gp|\\.3g2|\\.webm|\\.vtt|\\.srt|\\.sub|\\.ttml|\\.sbv)", 2);
    private static final Set<String> captureExtensions = new HashSet(Arrays.asList("mpd", "m3u8", "mkv", "flv", "vob", "avi", "wmv", "mp4", "mpg", "mp2", "mpeg", "mpe", "mpv", "m2v", "m4v", "3gp", "3g2"));
    private static final Map<String, TreeSet<String>> cloudflareParam = new TreeMap(new k1(9));
    private static final AtomicReference<Pattern> ddosCheckTitlePattern = new AtomicReference<>();
    private static final AtomicReference<Pattern> ddosCheckPagePattern = new AtomicReference<>();
    private volatile boolean destroyed = false;
    private final AtomicBoolean translatedContentChangePending = new AtomicBoolean();
    private final AtomicLong popupInfoTokenCounter = new AtomicLong();
    private final AtomicInteger startPageNewsRequestCounter = new AtomicInteger();
    private final Map<Long, OutputStream> blobStreams = new ConcurrentHashMap();
    private final Map<Long, IBlobDownloadListener> mIBlobDownloadListeners = new ConcurrentHashMap();
    private final BlobExecutor blobExecutor = new BlobExecutor(this, 0);
    private final Map<String, WeakReference<ICancelable>> cancelables = new ConcurrentHashMap();
    private final fu cancelables2 = new fu();
    private final Map<String, WeakReference<AtomicReference<xm>>> calls = new ConcurrentHashMap();
    private final Set<String> capturedLinks = new HashSet();

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.JSInterface$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends bb1 {
        final /* synthetic */ boolean val$external;
        final /* synthetic */ String val$htmlRaw;
        final /* synthetic */ String val$title;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c01 c01Var, String str, boolean z, String str2, String str3) {
            super(c01Var);
            r3 = str;
            r4 = z;
            r5 = str2;
            r6 = str3;
        }

        @Override // i.xg0
        public String doInBackground() {
            String intern = r3.intern();
            int indexOf = intern.indexOf("</head>");
            int indexOf2 = intern.indexOf("/* XTART */");
            int lastIndexOf = intern.lastIndexOf("/* XEND */");
            if (indexOf2 != -1 && lastIndexOf != -1 && (indexOf == -1 || lastIndexOf < indexOf)) {
                intern = intern.substring(0, indexOf2).concat(intern.substring(lastIndexOf + 10));
            }
            if (!r4) {
                return intern;
            }
            lx0 lx0Var = new lx0(d43.m4567(JSInterface.this.getLightningView().getAppActivity()).m7897(), ".tmppages");
            lx0Var.m7027();
            lx0 lx0Var2 = new lx0(System.currentTimeMillis() + ".txt", lx0Var);
            byte[] bytes = intern.getBytes();
            if (lx0Var2.m7041(bytes)) {
                int length = bytes.length;
            }
            return lx0Var2.f9191.getAbsolutePath();
        }

        @Override // i.bb1
        public void onSuccess2(String str) {
            if (!r4) {
                DataHolder.getInstance().save("extra_html", str);
                DataHolder.getInstance().save("extra_title", r5);
                DataHolder.getInstance().save("extra_wrap_flag", Boolean.TRUE);
                JSInterface.this.getLightningView().getAppActivity().startActivity(new Intent(JSInterface.this.getLightningView().getAppActivity(), (Class<?>) TextViewerActivity.class).putExtra("extra_url", r6));
                return;
            }
            try {
                rz0.m9082(JSInterface.this.getLightningView().getAppActivity(), new Intent(JSInterface.this.getLightningView().getAppActivity(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_delete_file_broad_cast").putExtra("extra_file_path", str));
                d43.m4304(JSInterface.this.getLightningView().getAppActivity(), str);
            } catch (Throwable th) {
                d43.m4243(JSInterface.this.getLightningView().getAppActivity(), th);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.JSInterface$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends bb1 {
        public AnonymousClass2(c01 c01Var) {
            super(c01Var);
        }

        @Override // i.xg0
        public String doInBackground() {
            lx0 lx0Var = new lx0(d43.m4567(JSInterface.this.getLightningView().getAppActivity()).m7897(), ".tmppages");
            lx0Var.m7027();
            lx0 lx0Var2 = new lx0(System.currentTimeMillis() + ".txt", lx0Var);
            FileOutputStream fileOutputStream = null;
            try {
                fileOutputStream = lx0Var2.m7025(null);
                fileOutputStream.write("<!DOCTYPE html><html><body>".getBytes());
                yy yyVar = d43.f4219;
                new ArrayList(yyVar.m10272());
                Iterator it = yyVar.m10246().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    String intern = ((StringPair) ((Map.Entry) it.next()).getValue()).getVal().intern();
                    int indexOf = intern.indexOf("</head>");
                    int indexOf2 = intern.indexOf(" { display: none !important; }</style>");
                    if (indexOf2 != -1 && (indexOf == -1 || indexOf2 < indexOf)) {
                        int i3 = indexOf2;
                        while (true) {
                            if (i3 < 0) {
                                i3 = -1;
                                break;
                            }
                            if (intern.startsWith("<style>", i3)) {
                                break;
                            }
                            i3--;
                        }
                        if (i3 != -1) {
                            intern = intern.substring(0, i3) + intern.substring(indexOf2 + 38);
                        }
                    }
                    fileOutputStream.write("<div page='".getBytes());
                    i2++;
                    fileOutputStream.write(String.valueOf(i2).getBytes());
                    fileOutputStream.write("'>".getBytes());
                    fileOutputStream.write(intern.getBytes());
                    fileOutputStream.write("</div>".getBytes());
                    fileOutputStream.flush();
                }
                fileOutputStream.write("</body></html>".getBytes());
                d43.m4387(fileOutputStream);
                d43.m4387(fileOutputStream);
                d43.m4392(false, true);
                return lx0Var2.f9191.getAbsolutePath();
            } catch (Throwable th) {
                d43.m4387(fileOutputStream);
                throw th;
            }
        }

        @Override // i.bb1, i.xg0
        public void onCleanup() {
            d43.m4392(false, true);
            super.onCleanup();
        }

        @Override // i.bb1
        public void onSuccess2(String str) {
            try {
                rz0.m9082(JSInterface.this.getLightningView().getAppActivity(), new Intent(JSInterface.this.getLightningView().getAppActivity(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_delete_file_broad_cast").putExtra("extra_file_path", str));
                d43.m4304(JSInterface.this.getLightningView().getAppActivity(), str);
            } catch (Throwable th) {
                d43.m4243(JSInterface.this.getLightningView().getAppActivity(), th);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.JSInterface$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements qh2 {
        public AnonymousClass3() {
        }

        @Override // i.qh2
        public void onFeedback(String str, String str2, String str3, String str4) {
            LightningView lightningView;
            if (!JSInterface.this.applyStartPageNewsFeedback(str, str2, str3, str4) || (lightningView = JSInterface.this.getLightningView()) == null) {
                return;
            }
            JSInterface.this.deliverStartPageNewsFeedback(lightningView, str, str2, str3, str4);
        }

        @Override // i.qh2
        public void onOpen(String str, boolean z) {
            JSInterface.this.openStartPageNews(str, z);
        }

        @Override // i.qh2
        public void onPreview(String str) {
            JSInterface.this.showStartPageNewsPreview(str);
        }

        @Override // i.qh2
        public void onShare(String str, String str2) {
            JSInterface.this.shareStartPageNews(str, str2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class BlobExecutor {
        private final ConcurrentHashMap<Long, BlobQueue> queues;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public final class BlobQueue {
            private final long id;
            private final ConcurrentLinkedQueue<BlobTask> tasks = new ConcurrentLinkedQueue<>();
            private final AtomicBoolean running = new AtomicBoolean(false);
            private final AtomicBoolean closed = new AtomicBoolean(false);
            private final CountDownLatch closeLatch = new CountDownLatch(1);

            public BlobQueue(long j) {
                this.id = j;
            }

            private void closeQueue(boolean z) {
                this.closed.set(true);
                drainPendingTasks();
                JSInterface.this.closeBlobStream(this.id);
                if (z) {
                    JSInterface.this.mIBlobDownloadListeners.remove(Long.valueOf(this.id));
                }
                this.running.set(false);
                BlobExecutor.this.queues.remove(Long.valueOf(this.id), this);
                this.closeLatch.countDown();
            }

            private void drainPendingTasks() {
                do {
                } while (this.tasks.poll() != null);
            }

            private void finish(boolean z) {
                if (z || this.closed.get()) {
                    closeQueue(z);
                } else {
                    scheduleNext();
                }
            }

            public static /* synthetic */ boolean lambda$cancelAndWait$0() {
                return false;
            }

            public /* synthetic */ void lambda$scheduleNext$1(BlobTask blobTask) {
                boolean z;
                try {
                    z = blobTask.operation.run();
                } catch (Throwable unused) {
                    z = true;
                }
                finish(z);
            }

            private void scheduleIfIdle() {
                if (this.running.compareAndSet(false, true)) {
                    scheduleNext();
                }
            }

            private void scheduleNext() {
                BlobTask poll;
                try {
                    do {
                        poll = this.tasks.poll();
                        if (poll != null) {
                            if (this.closed.get()) {
                            }
                            p7.m8078().m8100().execute(new t(2, this, poll));
                        }
                        this.running.set(false);
                        if (this.closed.get()) {
                            closeQueue(false);
                            return;
                        } else {
                            if (this.tasks.isEmpty()) {
                                return;
                            }
                            scheduleIfIdle();
                            return;
                        }
                    } while (!poll.runWhenClosed);
                    p7.m8078().m8100().execute(new t(2, this, poll));
                } catch (Throwable unused) {
                    finish(!poll.runWhenClosed);
                }
            }

            private void waitForClose() {
                boolean z = false;
                while (true) {
                    try {
                        this.closeLatch.await();
                        break;
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }

            public void cancelAndWait() {
                if (this.closed.compareAndSet(false, true)) {
                    drainPendingTasks();
                    this.tasks.add(new BlobTask(new h(6), true));
                    scheduleIfIdle();
                }
                waitForClose();
            }

            public void clear() {
                if (this.closed.compareAndSet(false, true)) {
                    drainPendingTasks();
                }
                if (this.running.get()) {
                    return;
                }
                closeQueue(false);
            }

            public void execute(BlobOperation blobOperation) {
                BlobTask blobTask = new BlobTask(blobOperation, false);
                if (this.closed.get()) {
                    return;
                }
                this.tasks.add(blobTask);
                if (this.closed.get() && this.tasks.remove(blobTask)) {
                    return;
                }
                scheduleIfIdle();
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public final class BlobTask {
            private final BlobOperation operation;
            private final boolean runWhenClosed;

            public BlobTask(BlobOperation blobOperation, boolean z) {
                this.operation = blobOperation;
                this.runWhenClosed = z;
            }
        }

        private BlobExecutor() {
            this.queues = new ConcurrentHashMap<>();
        }

        public /* synthetic */ BlobExecutor(JSInterface jSInterface, int i2) {
            this();
        }

        private BlobQueue getQueue(long j) {
            return this.queues.computeIfAbsent(Long.valueOf(j), new Function() { // from class: acr.browser.lightning.view.r
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    JSInterface.BlobExecutor.BlobQueue lambda$getQueue$0;
                    lambda$getQueue$0 = JSInterface.BlobExecutor.this.lambda$getQueue$0(((Long) obj).longValue());
                    return lambda$getQueue$0;
                }
            });
        }

        public /* synthetic */ BlobQueue lambda$getQueue$0(long j) {
            return new BlobQueue(j);
        }

        public void cancelAndWait(long j) {
            getQueue(j).cancelAndWait();
        }

        public void clear() {
            Iterator<BlobQueue> it = this.queues.values().iterator();
            while (it.hasNext()) {
                it.next().clear();
            }
        }

        public void execute(long j, BlobOperation blobOperation) {
            getQueue(j).execute(blobOperation);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface BlobOperation {
        boolean run();
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class Connect implements ICancelable, ou {
        private Map<String, String> additionalHeaders;
        private boolean ajax;
        private boolean allowImage;
        private final AtomicBoolean cancel;
        private String contentType;
        private String html;
        private boolean m3u8;
        private String pageUrl;
        private String referer;
        private String title;
        private String url;

        public Connect(String str, String str2, String str3, String str4, boolean z, AtomicBoolean atomicBoolean) {
            this.url = str;
            this.referer = str2;
            this.pageUrl = str3;
            this.title = str4;
            this.allowImage = z;
            this.cancel = atomicBoolean;
        }

        public Connect(String str, String str2, String str3, boolean z, AtomicBoolean atomicBoolean) {
            this.url = str;
            this.referer = str2;
            this.pageUrl = str3;
            this.allowImage = z;
            this.cancel = atomicBoolean;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:178:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r20v1 */
        /* JADX WARN: Type inference failed for: r20v2 */
        /* JADX WARN: Type inference failed for: r20v7 */
        /* JADX WARN: Type inference failed for: r4v21 */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void runUsingOkHttp() {
            String str;
            WeakReference weakReference;
            w52 w52Var;
            String str2;
            ?? r20;
            StringBuilder sb;
            AtomicInteger atomicInteger;
            String str3;
            String str4;
            w52 w52Var2;
            w52 w52Var3;
            String str5;
            WeakReference weakReference2;
            ArrayList m4554;
            long j;
            WeakReference weakReference3;
            String str6;
            String str7;
            int i2;
            int i3;
            WClient wClient;
            int i4;
            boolean z;
            String str8;
            String str9;
            boolean z2;
            ArrayList arrayList;
            String str10;
            String str11;
            String str12;
            String str13;
            Connect connect = this;
            String str14 = "";
            AtomicReference atomicReference = new AtomicReference();
            String uuid = UUID.randomUUID().toString();
            WeakReference weakReference4 = new WeakReference(atomicReference);
            try {
                if (connect.cancel.get() || JSInterface.this.getLightningView() == null || d43.m4689(connect.url)) {
                    JSInterface.this.calls.remove(uuid, weakReference4);
                    HashMap hashMap = d43.O;
                    return;
                }
                connect.additionalHeaders = JSInterface.this.getLightningView().getLightningWebClient().getAdditionalHeaders(connect.url, connect.additionalHeaders);
                try {
                    str2 = d43.m4480(connect.url);
                } catch (Throwable unused) {
                    str2 = "";
                }
                if (!d43.m4270(connect.url)) {
                    try {
                        boolean m4725 = d43.m4725(JSInterface.this.getLightningView().getAppActivity());
                        JSInterface jSInterface = JSInterface.this;
                        str14 = m4725 ? d43.m4525(jSInterface.getLightningView().getAppActivity()) : jSInterface.getLightningView().getUserAgentString();
                    } catch (Throwable unused2) {
                    }
                    if (d43.m4749(str14)) {
                        str14 = d43.m4525(JSInterface.this.getLightningView().getAppActivity());
                    }
                }
                String str15 = str14;
                StringBuilder sb2 = new StringBuilder();
                AtomicInteger atomicInteger2 = new AtomicInteger(0);
                JSInterface.this.calls.put(uuid, weakReference4);
                boolean z3 = connect.cancel.get();
                JSInterface jSInterface2 = JSInterface.this;
                if (z3) {
                    jSInterface2.calls.remove(uuid, weakReference4);
                    return;
                }
                try {
                    jSInterface2.getWClient().onAddResource(JSInterface.this.getLightningView().getId(), connect.url);
                } catch (Throwable unused3) {
                }
                try {
                    try {
                        str = uuid;
                    } catch (Throwable unused4) {
                        str = uuid;
                    }
                    try {
                        String str16 = str2;
                        WeakReference weakReference5 = weakReference4;
                        String str17 = str;
                        try {
                            w52 m4590 = d43.m4590(sb2, connect.url, d43.m4567(JSInterface.this.getLightningView().getAppActivity()).f11258, str16, "", "", "", str15, JSInterface.this.getLightningView().getUserAgentString(), connect.referer, 30000, "bytes=0-", d43.f4076, true, null, atomicInteger2, atomicReference, connect.additionalHeaders);
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (m4590 != null) {
                                                            try {
                                                                if (!m4590.mo8312(false)) {
                                                                    r20 = 0;
                                                                    sb = sb2;
                                                                    atomicInteger = atomicInteger2;
                                                                    str3 = str17;
                                                                    str4 = str16;
                                                                    String mo8308 = m4590.mo8308(str15);
                                                                    if (!m4590.mo8329()) {
                                                                        try {
                                                                            if (connect.m3u8 && !TextUtils.isEmpty(connect.html)) {
                                                                                m4590.mo8330(new ByteArrayInputStream(connect.html.getBytes(StandardCharsets.UTF_8)), connect.contentType);
                                                                                m4590.mo8320(m31.DEFAULT_DRAG_ANIMATION_DURATION);
                                                                            }
                                                                        } catch (Throwable unused5) {
                                                                            w52Var3 = m4590;
                                                                            str5 = str3;
                                                                            weakReference2 = weakReference5;
                                                                            connect = this;
                                                                            str = str5;
                                                                            weakReference = weakReference2;
                                                                            w52Var = w52Var3;
                                                                            JSInterface.this.calls.remove(str, weakReference);
                                                                            d43.m4387(w52Var);
                                                                        }
                                                                    }
                                                                    if (m4590.mo8313() != 200 || m4590.mo8313() == 206) {
                                                                        if (!connect.cancel.get()) {
                                                                            try {
                                                                                if (JSInterface.this.getLightningView() != null) {
                                                                                    boolean z4 = m4590.mo8313() == 206 ? true : r20;
                                                                                    long m4484 = d43.m4484(m4590, z4);
                                                                                    String mo8325 = m4590.mo8325();
                                                                                    String mo8315 = m4590.mo8315();
                                                                                    CharSequence[] charSequenceArr = new CharSequence[3];
                                                                                    charSequenceArr[r20] = sb;
                                                                                    charSequenceArr[1] = mo8325;
                                                                                    int i5 = 2;
                                                                                    charSequenceArr[2] = mo8315;
                                                                                    boolean z5 = r20;
                                                                                    String m4471 = d43.m4471(d43.m4429(charSequenceArr), m4590, m4484, z5 ? 1 : 0);
                                                                                    String mo83252 = m4590.mo8325();
                                                                                    String mo83152 = m4590.mo8315();
                                                                                    CharSequence[] charSequenceArr2 = new CharSequence[3];
                                                                                    charSequenceArr2[z5 ? 1 : 0] = sb;
                                                                                    charSequenceArr2[1] = mo83252;
                                                                                    charSequenceArr2[2] = mo83152;
                                                                                    String m4536 = d43.m4536(d43.m4429(charSequenceArr2), m4590.header("Content-Disposition"), m4471, null);
                                                                                    AtomicInteger atomicInteger3 = atomicInteger;
                                                                                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                                                                                    String str18 = str3;
                                                                                    boolean z6 = z4;
                                                                                    try {
                                                                                        m4554 = d43.m4554(true, true, m4590, connect.url, sb.toString(), m4471, m4484, null, null, null, mo8308, null, connect.referer, null, d43.m4567(JSInterface.this.getLightningView().getAppActivity()).f11258, atomicBoolean, connect.cancel, connect, atomicInteger3, atomicReference, null, connect.additionalHeaders, null);
                                                                                        w52Var3 = m4590;
                                                                                        j = m4484;
                                                                                    } catch (Throwable unused6) {
                                                                                        w52Var3 = m4590;
                                                                                    }
                                                                                    try {
                                                                                        if (!connect.cancel.get() && JSInterface.this.getLightningView() != null) {
                                                                                            try {
                                                                                                if (atomicBoolean.get()) {
                                                                                                    if (m4554 != null && m4554.size() != 0) {
                                                                                                        Iterator it = m4554.iterator();
                                                                                                        while (true) {
                                                                                                            if (!it.hasNext()) {
                                                                                                                i5 = z5 ? 1 : 0;
                                                                                                                break;
                                                                                                            } else if (((vb1) it.next()).f15144) {
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        if (JSInterface.this.getWClient() != null) {
                                                                                                            WClient wClient2 = JSInterface.this.getWClient();
                                                                                                            i4 = JSInterface.this.getLightningView().getId();
                                                                                                            String str19 = connect.referer;
                                                                                                            String str20 = connect.url;
                                                                                                            String str21 = connect.title;
                                                                                                            int i6 = atomicInteger3.get();
                                                                                                            z2 = connect.ajax;
                                                                                                            z = z5 ? 1 : 0;
                                                                                                            wClient = wClient2;
                                                                                                            str11 = str19;
                                                                                                            arrayList = m4554;
                                                                                                            str10 = str20;
                                                                                                            str8 = str21;
                                                                                                            i3 = i6;
                                                                                                            i2 = i5;
                                                                                                            str12 = null;
                                                                                                            str9 = null;
                                                                                                            str7 = m4536;
                                                                                                        }
                                                                                                    }
                                                                                                } else if (!m4471.contains("text/html")) {
                                                                                                    AtomicBoolean atomicBoolean2 = new AtomicBoolean(z5);
                                                                                                    str7 = m4536;
                                                                                                    boolean m7949 = d43.m4567(d43.f4112).m7949(connect.pageUrl, str7, m4471, atomicBoolean2);
                                                                                                    if (!atomicBoolean2.get()) {
                                                                                                        boolean m4206 = d43.m4206(str7, m4471, connect.allowImage, !d43.m4567(d43.f4112).m7926(connect.pageUrl), j);
                                                                                                        j = j;
                                                                                                        if (m4206 || m7949) {
                                                                                                            if (!m4471.contains("audio/") && !m4471.contains("video/") && !m4471.contains("image/")) {
                                                                                                                String m4473 = d43.m4473(z5 ? 1 : 0, str7);
                                                                                                                if (!d43.m4749(m4473)) {
                                                                                                                    m4471 = m4473;
                                                                                                                }
                                                                                                            }
                                                                                                            String sb3 = sb.length() > 0 ? sb.toString() : connect.url;
                                                                                                            if (JSInterface.this.getWClient() != null) {
                                                                                                                WClient wClient3 = JSInterface.this.getWClient();
                                                                                                                int id = JSInterface.this.getLightningView().getId();
                                                                                                                String str22 = connect.referer;
                                                                                                                boolean z7 = connect.allowImage;
                                                                                                                String str23 = connect.title;
                                                                                                                String additionalHeaders = w52Var3.getAdditionalHeaders();
                                                                                                                String mo8317 = w52Var3.mo8317();
                                                                                                                boolean z8 = connect.ajax;
                                                                                                                i2 = z5 ? 1 : 0;
                                                                                                                i3 = i2;
                                                                                                                wClient = wClient3;
                                                                                                                i4 = id;
                                                                                                                z = z7;
                                                                                                                str8 = str23;
                                                                                                                str9 = additionalHeaders;
                                                                                                                z2 = z8;
                                                                                                                arrayList = null;
                                                                                                                str10 = sb3;
                                                                                                                str11 = str22;
                                                                                                                str12 = mo8317;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                weakReference3 = weakReference5;
                                                                                                str6 = str18;
                                                                                                try {
                                                                                                    wClient.onResponse(i4, str11, 103, "Connected", str10, null, mo8308, str7, m4471, j, z6, str11, "", arrayList, str4, z, str8, -1, i2, i3, null, false, str9, str12, z2);
                                                                                                } catch (Throwable unused7) {
                                                                                                }
                                                                                            } catch (Throwable unused8) {
                                                                                            }
                                                                                            JSInterface.this.calls.remove(str6, weakReference3);
                                                                                            m4590 = w52Var3;
                                                                                            d43.m4387(m4590);
                                                                                            return;
                                                                                        }
                                                                                        weakReference3 = weakReference5;
                                                                                        str6 = str18;
                                                                                        JSInterface.this.calls.remove(str6, weakReference3);
                                                                                        m4590 = w52Var3;
                                                                                        d43.m4387(m4590);
                                                                                        return;
                                                                                    } catch (Throwable unused9) {
                                                                                        weakReference2 = weakReference5;
                                                                                        str5 = str18;
                                                                                        connect = this;
                                                                                        str = str5;
                                                                                        weakReference = weakReference2;
                                                                                        w52Var = w52Var3;
                                                                                        JSInterface.this.calls.remove(str, weakReference);
                                                                                        d43.m4387(w52Var);
                                                                                    }
                                                                                }
                                                                            } catch (Throwable unused10) {
                                                                                w52Var3 = m4590;
                                                                                connect = this;
                                                                                str = str3;
                                                                                weakReference = weakReference5;
                                                                                w52Var = w52Var3;
                                                                                JSInterface.this.calls.remove(str, weakReference);
                                                                                d43.m4387(w52Var);
                                                                            }
                                                                        }
                                                                    }
                                                                    w52Var3 = m4590;
                                                                    str6 = str3;
                                                                    weakReference3 = weakReference5;
                                                                    JSInterface.this.calls.remove(str6, weakReference3);
                                                                    m4590 = w52Var3;
                                                                    d43.m4387(m4590);
                                                                    return;
                                                                }
                                                            } catch (Throwable unused11) {
                                                                w52Var2 = m4590;
                                                                str = str17;
                                                                weakReference = weakReference5;
                                                                w52Var = w52Var2;
                                                                JSInterface.this.calls.remove(str, weakReference);
                                                                d43.m4387(w52Var);
                                                            }
                                                        }
                                                        String mo83082 = m4590.mo8308(str15);
                                                        if (!m4590.mo8329()) {
                                                        }
                                                        if (m4590.mo8313() != 200) {
                                                        }
                                                        if (!connect.cancel.get()) {
                                                        }
                                                        w52Var3 = m4590;
                                                        str6 = str3;
                                                        weakReference3 = weakReference5;
                                                        JSInterface.this.calls.remove(str6, weakReference3);
                                                        m4590 = w52Var3;
                                                        d43.m4387(m4590);
                                                        return;
                                                    } catch (Throwable unused12) {
                                                        w52Var3 = m4590;
                                                    }
                                                    m4590 = d43.m4590(sb2, connect.url, d43.m4567(JSInterface.this.getLightningView().getAppActivity()).f11258, str16, "", "", "", str15, JSInterface.this.getLightningView().getUserAgentString(), connect.referer, 30000, "bytes=0-", d43.f4076, true, null, atomicInteger, atomicReference, connect.additionalHeaders);
                                                    sb = sb2;
                                                    str4 = str16;
                                                } catch (Throwable unused13) {
                                                    str = str3;
                                                    weakReference = weakReference5;
                                                    w52Var = w52Var2;
                                                    JSInterface.this.calls.remove(str, weakReference);
                                                    d43.m4387(w52Var);
                                                }
                                                r20 = 0;
                                                str3 = str;
                                                weakReference5 = weakReference;
                                                w52Var2 = m4590;
                                            } catch (Throwable unused14) {
                                                w52Var2 = m4590;
                                                w52Var = w52Var2;
                                                JSInterface.this.calls.remove(str, weakReference);
                                                d43.m4387(w52Var);
                                            }
                                        } catch (Throwable unused15) {
                                            w52Var2 = m4590;
                                        }
                                    } catch (Throwable unused16) {
                                        w52Var2 = m4590;
                                    }
                                    atomicInteger = atomicInteger2;
                                    str = str13;
                                } catch (Throwable unused17) {
                                    w52Var2 = m4590;
                                    str = str13;
                                    w52Var = w52Var2;
                                    JSInterface.this.calls.remove(str, weakReference);
                                    d43.m4387(w52Var);
                                }
                                sb2.setLength(0);
                                atomicInteger2.set(0);
                            } catch (Throwable unused18) {
                                w52Var2 = m4590;
                            }
                            int m4595 = d43.m4595(500, 800);
                            int i7 = 0;
                            while (i7 < m4595) {
                                if (connect.cancel.get() || JSInterface.this.getLightningView() == null) {
                                    JSInterface.this.calls.remove(str17, weakReference5);
                                    break;
                                }
                                Thread.sleep(10L);
                                i7++;
                                str17 = str17;
                                weakReference5 = weakReference5;
                            }
                            str13 = str17;
                            weakReference = weakReference5;
                        } catch (Throwable unused19) {
                            str = str17;
                            weakReference = weakReference5;
                            w52Var = null;
                            JSInterface.this.calls.remove(str, weakReference);
                            d43.m4387(w52Var);
                        }
                    } catch (Throwable unused20) {
                        weakReference = weakReference4;
                        w52Var = null;
                        JSInterface.this.calls.remove(str, weakReference);
                        d43.m4387(w52Var);
                    }
                } catch (Throwable unused21) {
                    weakReference = weakReference4;
                    str = uuid;
                }
            } catch (Throwable unused22) {
                str = uuid;
                weakReference = weakReference4;
            }
        }

        @Override // i.ou
        public void fetched(String str, String str2, String str3, vb1 vb1Var, String str4, int i2, int i3, String str5) {
            if (vb1Var == null || JSInterface.this.getLightningView() == null || JSInterface.this.getWClient() == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(vb1Var);
            JSInterface.this.getWClient().onResponse(JSInterface.this.getLightningView().getId(), str3, 103, "Connected", str, vb1Var.f15132, str2, vb1Var.f15133, vb1Var.f15138, vb1Var.f15136, true, str3, "", arrayList, str4, false, null, -1, i2, i3, str5, true, null, null, this.ajax);
        }

        @Override // acr.browser.lightning.view.JSInterface.ICancelable
        public String getUrl() {
            return this.url;
        }

        @Override // acr.browser.lightning.view.JSInterface.ICancelable
        public boolean isCanceled() {
            return this.cancel.get();
        }

        @Override // i.ou
        public void resourcesNotFetched(Set<String> set, boolean z) {
            JSInterface.this.getWClient().onResourcesNotFetched(JSInterface.this.getLightningView().getId(), set, z);
        }

        @Override // i.ou
        public boolean retainFailedM3u8ForSubstitution() {
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                runUsingOkHttp();
            } finally {
                JSInterface.this.removeReference(this);
            }
        }

        public Connect setAdditionalHeaders(Map<String, String> map) {
            this.additionalHeaders = map;
            return this;
        }

        public Connect setAjax(boolean z) {
            this.ajax = z;
            return this;
        }

        @Override // acr.browser.lightning.view.JSInterface.ICancelable
        public void setCancel(boolean z) {
            this.cancel.set(z);
        }

        public Connect setM3u8(String str, String str2) {
            this.m3u8 = true;
            this.html = str;
            this.contentType = str2;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class Extract implements ICancelable {
        private Map<String, String> additionalHeaders;
        private boolean ajax;
        private final AtomicBoolean cancel = new AtomicBoolean(false);
        private String html;
        private boolean mainPage;
        private String pageUrl;
        private String url;

        public Extract(boolean z, boolean z2, String str, String str2, String str3, Map<String, String> map) {
            this.mainPage = z;
            this.ajax = z2;
            this.url = str;
            this.html = str3;
            this.pageUrl = str2;
            this.additionalHeaders = map;
        }

        private String getDMLink(String str, int i2, int i3) {
            char charAt;
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                try {
                    char charAt2 = str.charAt(i4);
                    if (charAt2 == '\"' || charAt2 == '\'') {
                        i2 = i4;
                        break;
                    }
                } catch (Exception unused) {
                    return "";
                }
            }
            while (i3 < str.length() && (charAt = str.charAt(i3)) != '\"' && charAt != '\'') {
                i3++;
            }
            return str.substring(i2 + 1, i3).replaceAll("(?i)\\\\u002F", "/").replaceAll("(?i)\\\\u002F", "/").replace("\\/", "/").replace("\\u0025", "%").replace("&amp;", "&");
        }

        private String getFBLink(String str, int i2) {
            char charAt;
            try {
                int length = str.length();
                int i3 = i2 + 1;
                while (true) {
                    if (i3 >= length) {
                        break;
                    }
                    if (str.substring(i3, i3 + 4).equalsIgnoreCase("http")) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                do {
                    i3++;
                    if (i3 >= str.length() || (charAt = str.charAt(i3)) == '\"') {
                        break;
                    }
                } while (charAt != '\'');
                return e10.m5035(this.url, str.substring(i2, i3).replaceAll("(?i)\\\\u002F", "/").replace("\\/", "/").replace("\\u0025", "%").replace("&amp;", "&"));
            } catch (Exception unused) {
                return "";
            }
        }

        private Set<String> getLinksFromVimeoResponse(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                Set<String> linksFromVimeoResponseInternal = getLinksFromVimeoResponseInternal(((JSONObject) d43.m4556(new JSONObject(str), null, "hls")).toString());
                if (linksFromVimeoResponseInternal != null) {
                    if (linksFromVimeoResponseInternal.size() > 0) {
                        return linksFromVimeoResponseInternal;
                    }
                }
            } catch (Throwable unused) {
            }
            return getLinksFromVimeoResponseInternal(str);
        }

        private Set<String> getLinksFromVimeoResponseInternal(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Matcher matcher = Pattern.compile("\"url\":\"([^\"]*)\"", 2).matcher(str);
            HashSet hashSet = new HashSet();
            while (matcher.find()) {
                String trim = d43.m4519(matcher.group(1).replaceAll("(?i)\\\\u002F", "/").replace("\\/", "/").replace("\\u0025", "%").replace("&amp;", "&"), "/").trim();
                if (trim.length() > 0) {
                    hashSet.add(trim);
                }
            }
            return hashSet;
        }

        private String getMCLink(String str, int i2, int i3) {
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                try {
                    char charAt = str.charAt(i4);
                    if (charAt == '\"' || charAt == '\'') {
                        i2 = i4;
                        break;
                    }
                } catch (Exception unused) {
                }
            }
            for (int i5 = i3; i5 < str.length(); i5++) {
                char charAt2 = str.charAt(i5);
                if (charAt2 == '\"' || charAt2 == '\'') {
                    i3 = i5;
                    break;
                }
            }
            String replace = d43.m4519(str.substring(i2 + 1, i3).replaceAll("(?i)\\\\u002F", "/").replace("\\/", "/"), "/").replace("\\u0025", "%").replace("&amp;", "&");
            int indexOf = replace.indexOf("1/");
            if (indexOf > 0) {
                String[] split = replace.substring(indexOf, replace.length()).split("/");
                return "http://cdn.metacafe.com/videos/" + split[2] + "/" + split[3] + "/" + split[4].replace("%07d", "0000000");
            }
            return "";
        }

        private String getSGLink(String str, int i2, int i3) {
            char charAt;
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                try {
                    char charAt2 = str.charAt(i4);
                    if (charAt2 == '\"' || charAt2 == '\'' || charAt2 == '>' || charAt2 == '\t' || charAt2 == '\r' || charAt2 == '\n') {
                        i2 = i4;
                        break;
                    }
                } catch (Exception unused) {
                }
            }
            while (i3 < str.length() && (charAt = str.charAt(i3)) != '\"' && charAt != '\'' && charAt != '<' && charAt != '\t' && charAt != '\r' && charAt != '\n') {
                i3++;
            }
            String trim = d43.m4251(str.substring(i2 + 1, i3).replaceAll("(?i)\\\\u002F", "/").replace("\\/", "/").replace("\\u0025", "%").replace("&amp;", "&"), "/").trim();
            if (!d43.m4749(trim)) {
                Locale locale = Locale.ROOT;
                if (trim.toLowerCase(locale).startsWith("http://") || trim.toLowerCase(locale).startsWith("https://")) {
                    return trim;
                }
                return "http://" + trim;
            }
            return "";
        }

        private String getVVLink(String str, int i2, int i3) {
            char charAt;
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                char charAt2 = str.charAt(i4);
                if (charAt2 == '\"' || charAt2 == '\'') {
                    i2 = i4;
                    break;
                }
            }
            while (i3 < str.length() && (charAt = str.charAt(i3)) != '\"' && charAt != '\'') {
                i3++;
            }
            return str.substring(i2 + 1, i3).replaceAll("(?i)\\\\u002F", "/").replace("\\/", "/").replace("\\u0025", "%").replace("&amp;", "&");
        }

        private Set<String> getVimeoLinks(String str) {
            HashSet hashSet;
            boolean equalsIgnoreCase;
            int i2;
            JSInterface jSInterface;
            try {
                equalsIgnoreCase = d43.m4508(str).equalsIgnoreCase("player.vimeo.com");
            } catch (Throwable unused) {
            }
            for (String str2 : d43.m4251(Uri.parse(str).getPath(), "/").split("/")) {
                if (d43.m4499(-1, str2) > 0) {
                    String uuid = UUID.randomUUID().toString();
                    try {
                        String str3 = "https://player.vimeo.com/video/" + str2 + "/config";
                        AtomicReference registerCall = JSInterface.this.registerCall(uuid, this.cancel);
                        Set<String> linksFromVimeoResponse = getLinksFromVimeoResponse(d43.m4662(equalsIgnoreCase ? str : str3, null, null, d43.m4567(d43.f4112).f11258, d43.m4525(d43.f4112), registerCall, null));
                        if (linksFromVimeoResponse == null || linksFromVimeoResponse.size() == 0) {
                            linksFromVimeoResponse = getLinksFromVimeoResponse(d43.m4666(equalsIgnoreCase ? str3 : str, null, null, d43.m4567(d43.f4112).f11258, 30000, d43.m4525(d43.f4112), this.pageUrl, null, null, registerCall, false, null));
                        }
                        jSInterface = JSInterface.this;
                        if (linksFromVimeoResponse != null) {
                            jSInterface.calls.remove(uuid);
                            return linksFromVimeoResponse;
                        }
                    } catch (Throwable unused2) {
                        jSInterface = JSInterface.this;
                    }
                    jSInterface.calls.remove(uuid);
                    hashSet = new HashSet(0);
                    return hashSet;
                }
            }
            hashSet = new HashSet(0);
            return hashSet;
        }

        @Override // acr.browser.lightning.view.JSInterface.ICancelable
        public String getUrl() {
            return this.url;
        }

        @Override // acr.browser.lightning.view.JSInterface.ICancelable
        public boolean isCanceled() {
            return this.cancel.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            Iterator it;
            Iterator it2;
            Matcher matcher;
            JSInterface jSInterface;
            Connect connect;
            String str2 = "src";
            try {
                if (!d43.m4749(this.url) && !this.cancel.get() && !d43.m4742(this.pageUrl) && !d43.m4742(this.url) && !d43.m4689(this.url)) {
                    boolean m4745 = d43.m4745(d43.m4508(this.url));
                    String str3 = this.url;
                    if (m4745) {
                        Set<String> vimeoLinks = getVimeoLinks(str3);
                        if (vimeoLinks != null && vimeoLinks.size() > 0) {
                            for (String str4 : vimeoLinks) {
                                if (!d43.m4749(str4) && !JSInterface.this.isUrlCaptured(str4)) {
                                    JSInterface jSInterface2 = JSInterface.this;
                                    String str5 = this.pageUrl;
                                    jSInterface2.executeOnService(new Connect(str4, str5, str5, false, this.cancel), false, true);
                                }
                            }
                        }
                    } else {
                        String lowerCase = str3.toLowerCase(Locale.ROOT);
                        int indexOf = lowerCase.indexOf(63);
                        int i2 = 0;
                        if (indexOf != -1) {
                            lowerCase = lowerCase.substring(0, indexOf);
                        }
                        if (lowerCase.endsWith(".m3u8") || lowerCase.endsWith(".mpd")) {
                            JSInterface jSInterface3 = JSInterface.this;
                            String str6 = this.url;
                            String str7 = this.pageUrl;
                            jSInterface3.executeOnService(new Connect(str6, str7, str7, false, this.cancel), false, true);
                        }
                        if (d43.m4749(this.html)) {
                            String uuid = UUID.randomUUID().toString();
                            this.html = d43.m4666(this.url, null, null, d43.m4567(JSInterface.this.getLightningView().getAppActivity()).m7908(), 30000, d43.m4525(JSInterface.this.getLightningView().getAppActivity()), this.pageUrl, null, null, JSInterface.this.registerCall(uuid, this.cancel), true, null);
                            JSInterface.this.calls.remove(uuid);
                        }
                        if (!d43.m4749(this.html) && !d43.m4710(this.html)) {
                            this.html = this.html.replace("&quot;", "\"");
                            if (this.mainPage && d43.m4698(this.url)) {
                                LinkedHashMap m4650 = d43.m4650(this.html, this.url);
                                if (m4650 != null && m4650.size() > 0) {
                                    for (String str8 : m4650.keySet()) {
                                        if (!d43.m4749(str8) && !JSInterface.this.capturedLinks.contains(str8) && !JSInterface.this.isUrlCaptured(str8)) {
                                            JSInterface.this.capturedLinks.add(str8);
                                            JSInterface jSInterface4 = JSInterface.this;
                                            jSInterface4.executeOnService(new Connect(str8, this.url, this.pageUrl, true, this.cancel), false, true);
                                        }
                                    }
                                }
                            } else if (this.mainPage && d43.m4675(this.url)) {
                                StringBuilder sb = new StringBuilder();
                                LinkedHashMap m4639 = d43.m4639(sb, this.html, this.url);
                                if (m4639 != null && m4639.size() > 0) {
                                    for (String str9 : m4639.keySet()) {
                                        if (!d43.m4749(str9) && !JSInterface.this.capturedLinks.contains(str9) && !JSInterface.this.isUrlCaptured(str9)) {
                                            JSInterface.this.capturedLinks.add(str9);
                                            JSInterface jSInterface5 = JSInterface.this;
                                            jSInterface5.executeOnService(new Connect(str9, this.url, this.pageUrl, sb.toString(), true, this.cancel), false, true);
                                        }
                                    }
                                }
                            } else if (this.mainPage && d43.m4205(this.url)) {
                                String uuid2 = UUID.randomUUID().toString();
                                LinkedHashMap m4648 = d43.m4648(JSInterface.this.registerCall(uuid2, this.cancel), this.url);
                                JSInterface.this.calls.remove(uuid2);
                                if (m4648 != null && m4648.size() > 0) {
                                    for (String str10 : m4648.keySet()) {
                                        if (!d43.m4749(str10) && !JSInterface.this.capturedLinks.contains(str10) && !JSInterface.this.isUrlCaptured(str10)) {
                                            JSInterface.this.capturedLinks.add(str10);
                                            JSInterface jSInterface6 = JSInterface.this;
                                            jSInterface6.executeOnService(new Connect(str10, this.url, this.pageUrl, null, true, this.cancel), false, true);
                                        }
                                    }
                                }
                            } else {
                                if (this.mainPage && d43.m4684(this.url)) {
                                    ak0 m4599 = d43.m4599(this.html, this.url);
                                    if (m4599 == null) {
                                        String uuid3 = UUID.randomUUID().toString();
                                        ak0 m4600 = d43.m4600(JSInterface.this.registerCall(uuid3, this.cancel), this.url);
                                        JSInterface.this.calls.remove(uuid3);
                                        m4599 = m4600;
                                    }
                                    if (m4599 != null && !JSInterface.this.isUrlCaptured(m4599.m3520())) {
                                        JSInterface.this.capturedLinks.add(m4599.m3520());
                                        jSInterface = JSInterface.this;
                                        connect = new Connect(m4599.m3520(), m4599.f2763, this.pageUrl, m4599.f2765, true, this.cancel);
                                    }
                                } else if (this.mainPage && d43.m4753(this.url)) {
                                    ak0 m4528 = d43.m4528(this.html, this.url);
                                    if (m4528 != null && !JSInterface.this.isUrlCaptured(m4528.m3520())) {
                                        JSInterface.this.capturedLinks.add(m4528.m3520());
                                        jSInterface = JSInterface.this;
                                        connect = new Connect(m4528.m3520(), m4528.f2763, this.pageUrl, m4528.f2765, true, this.cancel);
                                    }
                                } else if (this.mainPage && d43.m4279(this.url)) {
                                    ak0 m4652 = d43.m4652(this.html, this.url);
                                    if (m4652 != null && !JSInterface.this.isUrlCaptured(m4652.m3520())) {
                                        JSInterface.this.capturedLinks.add(m4652.m3520());
                                        jSInterface = JSInterface.this;
                                        connect = new Connect(m4652.m3520(), m4652.f2763, this.pageUrl, m4652.f2765, true, this.cancel);
                                    }
                                } else if (this.url.contains("dailymotion.com/video") || this.url.contains("dailymotion.com/player/metadata/")) {
                                    Matcher matcher2 = Pattern.compile("H264-\\d{3,5}x\\d{3,5}").matcher(this.html);
                                    int i3 = 0;
                                    while (matcher2.find(i3)) {
                                        int start = matcher2.start();
                                        int end = matcher2.end();
                                        String dMLink = getDMLink(this.html, start, end);
                                        if (!d43.m4749(dMLink) && !JSInterface.this.isUrlCaptured(dMLink)) {
                                            p7.m8078().m8117(new Response(dMLink, this.pageUrl, this.additionalHeaders));
                                        }
                                        i3 = end + 1;
                                    }
                                } else if (this.url.contains("metacafe.com/watch")) {
                                    Matcher matcher3 = Pattern.compile("get_file").matcher(this.html);
                                    while (matcher3.find(i2)) {
                                        int start2 = matcher3.start();
                                        int end2 = matcher3.end();
                                        String mCLink = getMCLink(this.html, start2, end2);
                                        if (!d43.m4749(mCLink) && !JSInterface.this.isUrlCaptured(mCLink)) {
                                            p7.m8078().m8117(new Response(mCLink, this.pageUrl, this.additionalHeaders));
                                        }
                                        i2 = end2 + 1;
                                    }
                                } else if (this.url.contains("vevo.com/watch")) {
                                    Matcher matcher4 = Pattern.compile("h264-aws").matcher(this.html);
                                    if (matcher4.find()) {
                                        while (matcher4.find(i2)) {
                                            int start3 = matcher4.start();
                                            int end3 = matcher4.end();
                                            String vVLink = getVVLink(this.html, start3, end3);
                                            if (!d43.m4749(vVLink) && !JSInterface.this.isUrlCaptured(vVLink)) {
                                                p7.m8078().m8117(new Response(vVLink, this.pageUrl, this.additionalHeaders));
                                            }
                                            i2 = end3 + 1;
                                        }
                                    }
                                } else {
                                    Matcher matcher5 = Pattern.compile("dailymotion.com/embed/video").matcher(this.html);
                                    int i4 = 0;
                                    while (matcher5.find(i4)) {
                                        int start4 = matcher5.start();
                                        int end4 = matcher5.end();
                                        String sGLink = getSGLink(this.html, start4, end4);
                                        if (!d43.m4749(sGLink)) {
                                            String uuid4 = UUID.randomUUID().toString();
                                            String m4666 = d43.m4666(sGLink, null, null, d43.m4567(JSInterface.this.getLightningView().getAppActivity()).m7908(), 30000, d43.m4525(JSInterface.this.getLightningView().getAppActivity()), this.pageUrl, null, null, JSInterface.this.registerCall(uuid4, this.cancel), false, null);
                                            JSInterface.this.calls.remove(uuid4);
                                            if (!this.cancel.get() && !TextUtils.isEmpty(m4666)) {
                                                Matcher matcher6 = Pattern.compile("H264-\\d{3,5}x\\d{3,5}").matcher(m4666);
                                                int i5 = i2;
                                                while (matcher6.find(i5)) {
                                                    int start5 = matcher6.start();
                                                    int end5 = matcher6.end();
                                                    String dMLink2 = getDMLink(m4666, start5, end5);
                                                    if (d43.m4749(dMLink2) || JSInterface.this.isUrlCaptured(dMLink2)) {
                                                        matcher = matcher5;
                                                    } else {
                                                        matcher = matcher5;
                                                        p7.m8078().m8117(new Response(dMLink2, sGLink, this.additionalHeaders));
                                                    }
                                                    i5 = end5 + 1;
                                                    matcher5 = matcher;
                                                }
                                            }
                                        }
                                        i4 = end4 + 1;
                                        matcher5 = matcher5;
                                        i2 = 0;
                                    }
                                    Matcher matcher7 = JSInterface.this.getExtensions(this.url).matcher(this.html);
                                    int i6 = 0;
                                    while (true) {
                                        if (!matcher7.find(i6)) {
                                            break;
                                        }
                                        int start6 = matcher7.start();
                                        AtomicInteger atomicInteger = new AtomicInteger(matcher7.end());
                                        String genericVideoLink = JSInterface.getGenericVideoLink(this.url, this.html, start6, atomicInteger);
                                        String lowerCase2 = genericVideoLink.toLowerCase(Locale.ROOT);
                                        if (!lowerCase2.contains("facebook.com/sharer.php?") && !lowerCase2.contains("twitter.com/share?") && !lowerCase2.contains("plus.google.com/share?") && !lowerCase2.contains("whatsapp://send?") && !d43.m4204(this.pageUrl, genericVideoLink) && !d43.m4689(lowerCase2) && !d43.m4230(lowerCase2) && !d43.m4490(null, lowerCase2) && !d43.m4213(lowerCase2, null) && !d43.m4749(genericVideoLink) && !JSInterface.this.capturedLinks.contains(genericVideoLink)) {
                                            if (!JSInterface.this.getLightningView().isAd(JSInterface.this.getLightningView().getId(), this.url, genericVideoLink, true, this.additionalHeaders, null, null, this.ajax ? Boolean.TRUE : null) && !JSInterface.this.isUrlCaptured(genericVideoLink)) {
                                                JSInterface.this.capturedLinks.add(genericVideoLink);
                                                JSInterface jSInterface7 = JSInterface.this;
                                                jSInterface7.executeOnService(new Connect(genericVideoLink, this.url, this.pageUrl, false, this.cancel), false, lowerCase2.endsWith(".mp4") || lowerCase2.endsWith(".mkv"));
                                                if (lowerCase2.endsWith("?a=view")) {
                                                    String substring = genericVideoLink.substring(0, genericVideoLink.length() - 7);
                                                    if (!JSInterface.this.capturedLinks.contains(substring)) {
                                                        JSInterface.this.capturedLinks.add(substring);
                                                        JSInterface jSInterface8 = JSInterface.this;
                                                        jSInterface8.executeOnService(new Connect(substring, this.url, this.pageUrl, false, this.cancel), false, lowerCase2.endsWith(".mp4") || lowerCase2.endsWith(".mkv"));
                                                    }
                                                }
                                            }
                                        }
                                        i6 = atomicInteger.get();
                                    }
                                    Document parse = Jsoup.parse(this.html);
                                    parse.setBaseUri(this.url);
                                    try {
                                        Iterator it3 = parse.select("video").iterator();
                                        while (it3.hasNext()) {
                                            Iterator<T> it4 = ((Element) it3.next()).select(Constants.ScionAnalytics.PARAM_SOURCE).iterator();
                                            while (it4.hasNext()) {
                                                String attr = ((Element) it4.next()).attr("src");
                                                if (!d43.m4749(attr)) {
                                                    String m5035 = e10.m5035(this.url, attr);
                                                    if (!JSInterface.this.capturedLinks.contains(m5035) && !JSInterface.this.isUrlCaptured(m5035)) {
                                                        JSInterface.this.capturedLinks.add(m5035);
                                                        JSInterface jSInterface9 = JSInterface.this;
                                                        it2 = it3;
                                                        jSInterface9.executeOnService(new Connect(m5035, this.url, this.pageUrl, false, this.cancel), false, true);
                                                        it3 = it2;
                                                    }
                                                }
                                                it2 = it3;
                                                it3 = it2;
                                            }
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    Elements select = parse.select("iframe");
                                    select.addAll(parse.select("frame"));
                                    Iterator it5 = select.iterator();
                                    while (it5.hasNext()) {
                                        try {
                                            String attr2 = ((Element) it5.next()).attr(str2);
                                            if (!d43.m4749(attr2)) {
                                                String m50352 = e10.m5035(this.url, attr2);
                                                if (!this.cancel.get() && !d43.m4742(m50352) && !d43.m4689(m50352)) {
                                                    String uuid5 = UUID.randomUUID().toString();
                                                    String m46662 = d43.m4666(m50352, null, null, d43.m4567(JSInterface.this.getLightningView().getAppActivity()).m7908(), 30000, d43.m4525(JSInterface.this.getLightningView().getAppActivity()), this.pageUrl, null, null, JSInterface.this.registerCall(uuid5, this.cancel), true, null);
                                                    JSInterface.this.calls.remove(uuid5);
                                                    if (!this.cancel.get() && !TextUtils.isEmpty(m46662) && !d43.m4710(m46662)) {
                                                        String replace = m46662.replace("&quot;", "\"");
                                                        Matcher matcher8 = JSInterface.this.getExtensions(this.url).matcher(replace);
                                                        int i7 = 0;
                                                        while (matcher8.find(i7)) {
                                                            int start7 = matcher8.start();
                                                            AtomicInteger atomicInteger2 = new AtomicInteger(matcher8.end());
                                                            String genericVideoLink2 = JSInterface.getGenericVideoLink(m50352, replace, start7, atomicInteger2);
                                                            String lowerCase3 = genericVideoLink2.toLowerCase(Locale.ROOT);
                                                            if (lowerCase3.contains("facebook.com/sharer.php?") || lowerCase3.contains("twitter.com/share?") || lowerCase3.contains("plus.google.com/share?") || lowerCase3.contains("whatsapp://send?")) {
                                                                str = str2;
                                                            } else {
                                                                str = str2;
                                                                try {
                                                                    if (!d43.m4204(this.pageUrl, genericVideoLink2) && !d43.m4689(lowerCase3) && !d43.m4230(lowerCase3)) {
                                                                        it = it5;
                                                                        try {
                                                                            if (!d43.m4490(null, lowerCase3) && !d43.m4213(lowerCase3, null) && !d43.m4749(genericVideoLink2) && !JSInterface.this.capturedLinks.contains(genericVideoLink2) && !JSInterface.this.getLightningView().isAd(JSInterface.this.getLightningView().getId(), m50352, genericVideoLink2, true, this.additionalHeaders, null, null, null) && !JSInterface.this.isUrlCaptured(m50352)) {
                                                                                JSInterface.this.capturedLinks.add(genericVideoLink2);
                                                                                JSInterface jSInterface10 = JSInterface.this;
                                                                                jSInterface10.executeOnService(new Connect(genericVideoLink2, m50352, this.pageUrl, false, this.cancel));
                                                                                if (lowerCase3.endsWith("?a=view")) {
                                                                                    String substring2 = genericVideoLink2.substring(0, genericVideoLink2.length() - 7);
                                                                                    if (!JSInterface.this.capturedLinks.contains(substring2)) {
                                                                                        JSInterface.this.capturedLinks.add(substring2);
                                                                                        JSInterface jSInterface11 = JSInterface.this;
                                                                                        jSInterface11.executeOnService(new Connect(substring2, this.url, this.pageUrl, false, this.cancel));
                                                                                    }
                                                                                }
                                                                            }
                                                                            i7 = atomicInteger2.get();
                                                                            str2 = str;
                                                                            it5 = it;
                                                                        } catch (Throwable unused2) {
                                                                        }
                                                                    }
                                                                } catch (Throwable unused3) {
                                                                }
                                                            }
                                                            it = it5;
                                                            i7 = atomicInteger2.get();
                                                            str2 = str;
                                                            it5 = it;
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable unused4) {
                                        }
                                        str = str2;
                                        it = it5;
                                        str2 = str;
                                        it5 = it;
                                    }
                                }
                                jSInterface.executeOnService(connect, false, true);
                            }
                        }
                    }
                }
            } catch (Throwable unused5) {
            }
            JSInterface.this.removeReference(this);
        }

        @Override // acr.browser.lightning.view.JSInterface.ICancelable
        public void setCancel(boolean z) {
            this.cancel.set(z);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface IBlobDownloadListener {
        default void onBytesWritten(int i2) {
        }

        void onError(String str);

        void onFinished();

        void onStarted();
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface ICancelable extends Runnable {
        String getUrl();

        boolean isCanceled();

        void setCancel(boolean z);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class Response implements Runnable {
        private Map<String, String> additionalHeaders;
        private int order;
        private String referer;
        private String title;
        private String url;

        public Response(String str, String str2, String str3, int i2, Map<String, String> map) {
            this.url = str;
            this.referer = str2;
            this.title = str3;
            this.order = i2;
            this.additionalHeaders = map;
        }

        public Response(String str, String str2, Map<String, String> map) {
            this.url = str;
            this.referer = str2;
            this.additionalHeaders = map;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0095 A[Catch: all -> 0x00da, TryCatch #1 {all -> 0x00da, blocks: (B:2:0x0000, B:4:0x0008, B:7:0x004d, B:10:0x0057, B:12:0x005f, B:14:0x0069, B:15:0x007a, B:17:0x0095, B:18:0x009b, B:23:0x00a6, B:31:0x0074), top: B:1:0x0000 }] */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String substring;
            Matcher matcher;
            try {
                if (JSInterface.this.getWClient() == null) {
                    return;
                }
                WClient wClient = JSInterface.this.getWClient();
                EWebView webView = JSInterface.this.getLightningView().getWebView();
                int id = JSInterface.this.getLightningView().getId();
                String str = this.referer;
                wClient.onLoadResource(webView, id, str, this.url, str, this.title, this.order, JSInterface.this.getLightningView().getLightningWebClient().getAdditionalHeaders(this.url, this.additionalHeaders));
                int indexOf = this.url.indexOf("?subtitle=http");
                String str2 = this.url;
                if (indexOf == -1) {
                    indexOf = str2.indexOf("&subtitle=http");
                    str2 = this.url;
                    if (indexOf == -1) {
                        int indexOf2 = str2.indexOf("?url=http");
                        if (indexOf2 == -1) {
                            indexOf2 = this.url.indexOf("&url=http");
                        }
                        substring = indexOf2 != -1 ? this.url.substring(indexOf2 + 5) : null;
                        matcher = d43.f4192.matcher(d43.m4429(substring, this.url));
                        if (matcher.find()) {
                            substring = matcher.replaceFirst("(format=m3u8-aapl-v4)");
                        }
                        if (TextUtils.isEmpty(substring)) {
                            try {
                                substring = URLDecoder.decode(substring);
                            } catch (Throwable unused) {
                            }
                            String str3 = substring;
                            WClient wClient2 = JSInterface.this.getWClient();
                            EWebView webView2 = JSInterface.this.getLightningView().getWebView();
                            int id2 = JSInterface.this.getLightningView().getId();
                            String str4 = this.referer;
                            wClient2.onLoadResource(webView2, id2, str4, str3, str4, this.title, this.order, JSInterface.this.getLightningView().getLightningWebClient().getAdditionalHeaders(str3, this.additionalHeaders));
                            return;
                        }
                        return;
                    }
                }
                substring = str2.substring(indexOf + 10);
                matcher = d43.f4192.matcher(d43.m4429(substring, this.url));
                if (matcher.find()) {
                }
                if (TextUtils.isEmpty(substring)) {
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public JSInterface(WClient wClient, LightningView lightningView, ExecutorService executorService, ExecutorService executorService2) {
        this.globalExecutor = false;
        this.globalM3u8Executor = false;
        this.mWClientWeakReference = new WeakReference<>(wClient);
        this.mLightningViewWeakReference = new WeakReference<>(lightningView);
        if (executorService != null) {
            this.globalExecutor = true;
            this.mExecutorService = executorService;
        } else {
            this.mExecutorService = new ThreadPoolExecutor(4, 6, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
        if (executorService2 != null) {
            this.globalM3u8Executor = true;
            this.mM3u8ExecutorService = executorService2;
        } else {
            this.mM3u8ExecutorService = new ThreadPoolExecutor(4, 6, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
    }

    private String appendStartPageNewsRequestKey(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("requestKey", str2);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return str;
        }
    }

    private void captureUrlsFromSmallJsonResponse(String str, String str2, String str3, Map<String, String> map, boolean z, boolean z2, boolean z3) {
        LightningView lightningView;
        Set<String> httpUrlsFromSmallJsonResponse;
        if (z2 || z3 || d43.m4742(str2) || d43.m4742(str) || (lightningView = getLightningView()) == null || (httpUrlsFromSmallJsonResponse = getHttpUrlsFromSmallJsonResponse(str3)) == null || httpUrlsFromSmallJsonResponse.size() == 0) {
            return;
        }
        for (String str4 : httpUrlsFromSmallJsonResponse) {
            String lowerCase = str4.toLowerCase(Locale.ROOT);
            if (!lowerCase.contains("facebook.com/sharer.php?") && !lowerCase.contains("twitter.com/share?") && !lowerCase.contains("plus.google.com/share?") && !lowerCase.contains("whatsapp://send?") && !d43.m4204(str2, str4) && !d43.m4689(lowerCase) && !d43.m4230(lowerCase)) {
                if (!d43.m4490(null, lowerCase) && !d43.m4213(lowerCase, null) && !d43.m4749(str4) && !this.capturedLinks.contains(str4)) {
                    if (!lightningView.isAd(lightningView.getId(), str, str4, true, map, null, null, z ? Boolean.TRUE : null) && !isUrlCaptured(str4)) {
                        this.capturedLinks.add(str4);
                        executeOnService(new Connect(str4, str, str2, false, new AtomicBoolean(false)).setAdditionalHeaders(map).setAjax(z), false, true);
                    }
                }
            }
        }
    }

    public void closeBlobStream(long j) {
        try {
            OutputStream remove = this.blobStreams.remove(Long.valueOf(j));
            if (remove != null) {
                try {
                    remove.flush();
                } catch (Throwable unused) {
                }
                remove.close();
            }
        } catch (Throwable unused2) {
        }
    }

    private static boolean containsIgnoreCase(String str, String str2) {
        char charAt = str2.charAt(0);
        int indexOf = str.indexOf(charAt);
        while (indexOf != -1 && str2.length() + indexOf <= str.length()) {
            String str3 = str;
            String str4 = str2;
            if (str3.regionMatches(true, indexOf, str4, 0, str2.length())) {
                return true;
            }
            indexOf = str3.indexOf(charAt, indexOf + 1);
            str = str3;
            str2 = str4;
        }
        return false;
    }

    private String decodeJsonHttpUrl(String str) {
        try {
            Object nextValue = new JSONTokener("\"" + str + "\"").nextValue();
            if (nextValue instanceof String) {
                return ((String) nextValue).trim().replace("&amp;", "&");
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public void deliverStartPageNewsFeedback(LightningView lightningView, String str, String str2, String str3, String str4) {
        if (lightningView.getWebView() != null) {
            rz0.m8940(lightningView.getWebView(), "(function(){if(typeof startPageNewsFeedback==='function'){startPageNewsFeedback(" + JSONObject.quote(str) + "," + JSONObject.quote(str2) + "," + JSONObject.quote(str3) + "," + JSONObject.quote(str4) + ");}})();", null);
        }
    }

    private void deliverStartPageNewsResult(final int i2, final int i3, String str) {
        final String str2 = "(function(){if(typeof startPageNewsResult==='function'){startPageNewsResult(" + JSONObject.quote(str) + ");}})();";
        p7.m8078().m8117(new Runnable() { // from class: i.a41
            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                String str3 = str2;
                this.lambda$deliverStartPageNewsResult$36(i2, i4, str3);
            }
        });
    }

    private void deliverStartPageTileIconError(LightningView lightningView, String str, String str2) {
        p7.m8078().m8117(new xd(this, lightningView, str, str2, 17));
    }

    private void deliverStartPageTileIconSelected(LightningView lightningView, String str, StartPageShortcutStore.TileIconDraft tileIconDraft) {
        p7.m8078().m8117(new xd(this, lightningView, str, tileIconDraft, 18));
    }

    private void deliverStartPageVoiceResult(LightningView lightningView, String str) {
        rz0.m8940(lightningView.getWebView(), "(function(){if(typeof voiceSearchResult==='function'){voiceSearchResult(" + JSONObject.quote(str) + ");}})();", null);
    }

    public void executeOnService(ICancelable iCancelable) {
        executeOnService(iCancelable, false, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r5 != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000c, code lost:
    
        if (r5 != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002e, code lost:
    
        r2 = r2.mExecutorService;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        r2 = r2.mM3u8ExecutorService;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void executeOnService(ICancelable iCancelable, boolean z, boolean z2) {
        ExecutorService executorService;
        if (z) {
            this.cancelables2.m5447(new WeakReference(iCancelable));
        } else if (this.cancelables.containsKey(iCancelable.getUrl())) {
            return;
        } else {
            this.cancelables.put(iCancelable.getUrl(), new WeakReference<>(iCancelable));
        }
        executorService.execute(iCancelable);
    }

    public static Map<String, String> getAdditionalHeadersMapFromJavascriptJsonHeaders(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray names = jSONObject.names();
            if (names != null && names.length() > 0) {
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (int i2 = 0; i2 < names.length(); i2++) {
                    String string = names.getString(i2);
                    Object obj = jSONObject.get(string);
                    treeMap.put(string, obj instanceof JSONArray ? ((JSONArray) obj).optString(0) : obj.toString());
                }
                return treeMap;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static String getAppLanguageString(int i2, Object... objArr) {
        return IDMContextWrapper.wrapWithAppLanguage(d43.f4112).getString(i2, objArr);
    }

    private static Pattern getDDOSCheckPattern(AtomicReference<Pattern> atomicReference, String str) {
        Pattern pattern = atomicReference.get();
        if (pattern != null && pattern.pattern().equals(str)) {
            return pattern;
        }
        Pattern compile = Pattern.compile(str);
        atomicReference.set(compile);
        return compile;
    }

    public static TreeSet<String> getDDOSCheckQueryParams(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        TreeSet<String> treeSet = cloudflareParam.get(str);
        if (treeSet == null) {
            treeSet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
            for (String str2 : str.split("&")) {
                String trim = str2.trim();
                if (!trim.isEmpty()) {
                    treeSet.add(trim);
                }
            }
            if (treeSet.isEmpty()) {
                return null;
            }
            cloudflareParam.put(str, treeSet);
        }
        return treeSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        if (r3.getAdditionalResourceSniffing() != 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x002f, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x002d, code lost:
    
        if (r0.f11243 != false) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pattern getExtensions(String str) {
        Pattern pattern;
        Pattern pattern2 = this.captureExtensionsPattern;
        if (pattern2 != null) {
            return pattern2;
        }
        ox0 m4567 = d43.m4567(d43.f4112);
        LinkedHashSet<String> linkedHashSet = m4567.f11244;
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            if (m4679.getAdditionalResourceSniffing() == 2) {
                linkedHashSet = m4679.getAdditionalFileExtensionsInSniffer();
            } else if (m4679.getAdditionalResourceSniffing() != 1) {
            }
            if (linkedHashSet == null || linkedHashSet.size() == 0) {
                pattern = !d43.m4567(d43.f4112).m7926(str) ? mVideoExtensionsWithSubtitles : mVideoExtensions;
            } else {
                LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet(linkedHashSet);
                linkedHashSet2.addAll(captureExtensions);
                if (!d43.m4567(d43.f4112).m7926(str)) {
                    linkedHashSet2.addAll(d43.f4062);
                }
                StringBuilder sb = new StringBuilder("(");
                int i2 = 0;
                for (String str2 : linkedHashSet2) {
                    if (!str2.startsWith("!")) {
                        if (i2 > 0) {
                            sb.append("|");
                        }
                        if (!str2.startsWith(".")) {
                            str2 = ".".concat(str2);
                        }
                        sb.append(Pattern.quote(str2));
                        i2++;
                    }
                }
                sb.append(")");
                pattern = Pattern.compile(i2 > 0 ? sb.toString() : "^vicky\\.bonick\\.dummy\\.pattern$", 2);
            }
            Pattern pattern3 = pattern;
            this.captureExtensionsPattern = pattern3;
            return pattern3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0062, code lost:
    
        if ((r1 - r4) > 4096) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0064, code lost:
    
        if (r4 == r2) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0066, code lost:
    
        if (r4 <= 0) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0068, code lost:
    
        r2 = r13.charAt(r4 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0072, code lost:
    
        if (java.lang.Character.isLetterOrDigit(r2) != false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0076, code lost:
    
        if (r2 == '_') goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x007a, code lost:
    
        if (r2 == '$') goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x007c, code lost:
    
        if (r2 == '.') goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0080, code lost:
    
        if (r2 == '/') goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0084, code lost:
    
        if (r2 == '\\') goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0086, code lost:
    
        r2 = r13.charAt(r4);
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008f, code lost:
    
        if (r3 >= r13.length()) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0093, code lost:
    
        if ((r3 - r4) > 4096) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0095, code lost:
    
        r5 = r13.charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0099, code lost:
    
        if (r5 == r2) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x009b, code lost:
    
        if (r5 == '<') goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009d, code lost:
    
        if (r5 == '>') goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x009f, code lost:
    
        if (r5 < ' ') goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a1, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00a8, code lost:
    
        if (r3 == r13.length()) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00ac, code lost:
    
        if ((r3 - r4) > 4096) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00b0, code lost:
    
        r0 = r13.substring(r4 + 1, r3).trim().replace("\\u002F", "/").replace("\\u002f", "/").replace("\\/", "/").replace("\\u0025", "%").replace("&amp;", "&");
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00de, code lost:
    
        if (r0.isEmpty() != false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00ec, code lost:
    
        if ("+=!,;(){}|&".indexOf(r0.charAt(0)) != (-1)) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00ee, code lost:
    
        r0 = r0.replace(" ", "%20");
        r4 = new java.net.URI(r0).getRawPath();
        r9 = r1 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0101, code lost:
    
        if (r4 == null) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0107, code lost:
    
        if (r4.length() < r9) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0116, code lost:
    
        if (r4.regionMatches(true, r4.length() - r9, r13, r14, r9) == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0118, code lost:
    
        r12 = i.e10.m5035(r12, r0);
        r13 = android.net.Uri.parse(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x012a, code lost:
    
        if ("http".equalsIgnoreCase(r13.getScheme()) != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0136, code lost:
    
        if ("https".equalsIgnoreCase(r13.getScheme()) == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0140, code lost:
    
        if (android.text.TextUtils.isEmpty(r13.getHost()) != false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0142, code lost:
    
        r15.set(r3 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:?, code lost:
    
        return r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getGenericVideoLink(String str, String str2, int i2, AtomicInteger atomicInteger) {
        int i3;
        char charAt;
        char charAt2;
        if (str2 != null && atomicInteger != null && i2 >= 0 && i2 < str2.length() && (i3 = atomicInteger.get()) > i2 && i3 < str2.length() && str2.charAt(i2) == '.' && ((charAt = str2.charAt(i3)) == '?' || charAt == '#' || charAt == '\"' || charAt == '\'' || Character.isWhitespace(charAt))) {
            int i4 = i2 - 1;
            int i5 = i4;
            while (i5 >= 0 && i3 - i5 <= 4096 && (charAt2 = str2.charAt(i5)) != '\"' && charAt2 != '\'') {
                if (charAt2 == '<' || charAt2 == '>' || charAt2 < ' ') {
                    break;
                }
                i5--;
            }
        }
        return "";
    }

    private Set<String> getHttpUrlsFromSmallJsonResponse(String str) {
        if (!isSmallStrictJsonResponse(str)) {
            return new LinkedHashSet(0);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Matcher matcher = JSON_HTTP_URL_PATTERN.matcher(str);
        int i2 = 0;
        while (matcher.find()) {
            String decodeJsonHttpUrl = decodeJsonHttpUrl(matcher.group(1));
            if (!d43.m4749(decodeJsonHttpUrl) && decodeJsonHttpUrl.length() <= 4096) {
                i2++;
                if (i2 >= 4) {
                    return new LinkedHashSet(0);
                }
                linkedHashSet.add(decodeJsonHttpUrl);
            }
        }
        return linkedHashSet;
    }

    private String getReverseImageUploadPage(LightningView lightningView) {
        return StartPageHelper.getReverseImageUploadPage(lightningView.getAppActivity(), lightningView.isIncognito());
    }

    public static boolean hasDDOSCheckQueryParam(String str, String str2) {
        return hasDDOSCheckQueryParam(str, getDDOSCheckQueryParams(str2));
    }

    public static boolean hasDDOSCheckQueryParam(String str, String str2, String str3) {
        TreeSet<String> dDOSCheckQueryParams = getDDOSCheckQueryParams(str3);
        return hasDDOSCheckQueryParam(str, dDOSCheckQueryParams) || hasDDOSCheckQueryParam(str2, dDOSCheckQueryParams);
    }

    public static boolean hasDDOSCheckQueryParam(String str, String str2, String str3, String str4) {
        TreeSet<String> dDOSCheckQueryParams = getDDOSCheckQueryParams(str4);
        return hasDDOSCheckQueryParam(str, dDOSCheckQueryParams) || hasDDOSCheckQueryParam(str2, dDOSCheckQueryParams) || hasDDOSCheckQueryParam(str3, dDOSCheckQueryParams);
    }

    public static boolean hasDDOSCheckQueryParam(String str, TreeSet<String> treeSet) {
        if (str == null || str.isEmpty() || treeSet == null || treeSet.isEmpty()) {
            return false;
        }
        Uri parse = Uri.parse(str);
        if (!parse.isHierarchical()) {
            return false;
        }
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        if (queryParameterNames.isEmpty()) {
            return false;
        }
        Iterator<String> it = queryParameterNames.iterator();
        while (it.hasNext()) {
            if (treeSet.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean isSmallStrictJsonResponse(String str) {
        if (!TextUtils.isEmpty(str) && str.length() < JSON_URL_CAPTURE_HTML_LENGTH_MAX) {
            try {
                JSONTokener jSONTokener = new JSONTokener(str);
                jSONTokener.nextValue();
                if (jSONTokener.nextClean() == 0) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private boolean isStartPageImageSearchContext(LightningView lightningView) {
        return lightningView.getWebView() != null && ay2.m3568(lightningView.getWebView().getCurrentUrl());
    }

    public boolean isUrlCaptured(String str) {
        try {
            if (getLightningView() != null && (getLightningView().getAppActivity() instanceof BrowserActivity)) {
                return ((BrowserActivity) getLightningView().getAppActivity()).isUrlCaptured(getLightningView(), str);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public /* synthetic */ void lambda$clearStartPagePastedImage$24() {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getWebView() == null) {
            return;
        }
        lightningView.getWebView().clearStartPagePastedImage();
    }

    public void lambda$deliverStartPageNewsResult$36(int i2, int i3, String str) {
        LightningView lightningView = getLightningView();
        if (this.destroyed || lightningView == null || lightningView.getId() != i2 || i3 != this.startPageNewsRequestCounter.get() || lightningView.getWebView() == null) {
            return;
        }
        rz0.m8940(lightningView.getWebView(), str, null);
    }

    public void lambda$deliverStartPageTileIconError$35(LightningView lightningView, String str, String str2) {
        if (lightningView.getWebView() == null || !isStartPageImageSearchContext(lightningView)) {
            return;
        }
        rz0.m8940(lightningView.getWebView(), "(function(){if(typeof startPageTileIconSelectionFailed==='function'){startPageTileIconSelectionFailed(" + JSONObject.quote(str) + "," + JSONObject.quote(str2) + ");}})();", null);
    }

    public void lambda$deliverStartPageTileIconSelected$34(LightningView lightningView, String str, StartPageShortcutStore.TileIconDraft tileIconDraft) {
        if (lightningView.getWebView() == null || !isStartPageImageSearchContext(lightningView)) {
            return;
        }
        rz0.m8940(lightningView.getWebView(), "(function(){if(typeof startPageTileIconSelected==='function'){startPageTileIconSelected(" + JSONObject.quote(str) + "," + JSONObject.quote(tileIconDraft.getRevision()) + "," + JSONObject.quote(tileIconDraft.getSquareIconUrl()) + "," + JSONObject.quote(tileIconDraft.getCircleIconUrl()) + ");}})();", null);
    }

    public static /* synthetic */ void lambda$destroy$0(WeakReference weakReference) {
        try {
            ICancelable iCancelable = (ICancelable) weakReference.get();
            if (iCancelable != null) {
                iCancelable.setCancel(true);
            }
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ void lambda$destroy$1() {
        try {
            Iterator<WeakReference<ICancelable>> it = this.cancelables.values().iterator();
            while (it.hasNext()) {
                try {
                    ICancelable iCancelable = it.next().get();
                    if (iCancelable != null) {
                        iCancelable.setCancel(true);
                    }
                } catch (Throwable unused) {
                }
            }
            this.cancelables.clear();
        } catch (Throwable unused2) {
        }
        try {
            this.cancelables2.m5445(new jw0(17));
            this.cancelables2.m5446();
        } catch (Throwable unused3) {
        }
        try {
            Iterator<WeakReference<AtomicReference<xm>>> it2 = this.calls.values().iterator();
            while (it2.hasNext()) {
                try {
                    AtomicReference<xm> atomicReference = it2.next().get();
                    if (atomicReference != null) {
                        d43.m4364(atomicReference);
                    }
                } catch (Throwable unused4) {
                }
            }
            this.calls.clear();
        } catch (Throwable unused5) {
        }
        try {
            if (!this.globalM3u8Executor) {
                this.mM3u8ExecutorService.shutdownNow();
            }
        } catch (Throwable unused6) {
        }
        try {
            if (!this.globalExecutor) {
                this.mExecutorService.shutdownNow();
            }
        } catch (Throwable unused7) {
        }
        WeakReference<LightningView> weakReference = this.mLightningViewWeakReference;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.blobExecutor.clear();
        Iterator<IBlobDownloadListener> it3 = this.mIBlobDownloadListeners.values().iterator();
        while (it3.hasNext()) {
            try {
                it3.next().onError(getAppLanguageString(R.string.blob_download_tab_closed, new Object[0]));
            } catch (Throwable unused8) {
            }
        }
        this.mIBlobDownloadListeners.clear();
        for (OutputStream outputStream : this.blobStreams.values()) {
            try {
                outputStream.flush();
            } catch (Throwable unused9) {
            }
            try {
                outputStream.close();
            } catch (Throwable unused10) {
            }
        }
        this.blobStreams.clear();
    }

    public void lambda$grabDownloadLink$12(String str, Map map, String str2, String str3) {
        new MultiPostSocialMediaDownloadDialog(str, va3.NONE, d43.m4567(getLightningView().getAppActivity()).f11258, this).showDialog(getLightningView().getAppActivity(), map, R.string.file_number_x, d43.m4429(str2, str3), getLightningView().getAppActivity().getString(R.string.download_files));
    }

    public /* synthetic */ void lambda$grabFiles$14(Intent intent) {
        getLightningView().getAppActivity().startActivity(intent);
    }

    public /* synthetic */ void lambda$handleBannerClick$17(BannerInfo bannerInfo) {
        rz0.m9026(getLightningView().getAppActivity(), bannerInfo);
    }

    public /* synthetic */ void lambda$notifyMediaPlaying$40(boolean z, boolean z2) {
        try {
            LightningView lightningView = getLightningView();
            if (this.destroyed || lightningView == null || !(lightningView.getAppActivity() instanceof BrowserActivity)) {
                return;
            }
            ((BrowserActivity) lightningView.getAppActivity()).setMediaPlaying(lightningView, z, z2);
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void lambda$onHideElementPickerState$4(LightningView lightningView, String str) {
        try {
            ((BrowserActivity) lightningView.getAppActivity()).onHideElementPickerStateChanged(lightningView, str);
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ void lambda$onMediaProgress$41(int i2, double d, double d2, boolean z, boolean z2, String str, String str2, String str3, Boolean bool, double d3, int i3, int i4, boolean z3, int i5, boolean z4, double d4, double d5, double d6, double d7) {
        LightningView lightningView = getLightningView();
        if (lightningView != null) {
            lightningView.getUIController().onMediaProgressFromJs(i2, d, d2, z, z2, str, str2, str3, bool, d3, i3, i4, z3, i5, z4, d4, d5, d6, d7);
        }
    }

    public /* synthetic */ void lambda$onObjectUrlCreated$39(String str, long j) {
        LightningView lightningView = getLightningView();
        if (lightningView == null || !(lightningView.getAppActivity() instanceof BrowserActivity)) {
            return;
        }
        ((BrowserActivity) lightningView.getAppActivity()).recordObjectUrlCreated(lightningView, str, j);
    }

    public /* synthetic */ void lambda$onTranslatedContentChanged$37() {
        this.translatedContentChangePending.set(false);
        try {
            LightningView lightningView = getLightningView();
            if (this.destroyed || lightningView == null) {
                return;
            }
            PageTranslator.onContentChanged(lightningView);
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ void lambda$openStartPageImageUpload$23() {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getAppActivity() == null || !isStartPageImageSearchContext(lightningView)) {
            return;
        }
        lightningView.loadUrl(getReverseImageUploadPage(lightningView));
    }

    public /* synthetic */ void lambda$openStartPageNews$29(String str, boolean z) {
        openStartPageUrlInternal(str, z, true);
    }

    public /* synthetic */ void lambda$openStartPageTileUrl$30(String str) {
        openStartPageUrlInternal(str, false, false);
    }

    public /* synthetic */ void lambda$pageFinished$3() {
        try {
            LightningView lightningView = getLightningView();
            if (this.destroyed || lightningView == null) {
                return;
            }
            lightningView.getUIController().onPageFinished(lightningView, "SPA");
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void lambda$pageStarted$2(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                AtomicReference atomicReference = (AtomicReference) ((WeakReference) it.next()).get();
                if (atomicReference != null) {
                    d43.m4364(atomicReference);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public /* synthetic */ void lambda$recordAnchorOrImageHit$10(String str, boolean z, ElementHitPoint elementHitPoint, String str2, String str3, String str4, String str5) {
        try {
            LightningView lightningView = getLightningView();
            if (lightningView != null) {
                if (str != null || z || elementHitPoint == null || !elementHitPoint.press || lightningView.isCurrentLoggedHit(elementHitPoint)) {
                    if (str != null && (!lightningView.isCurrentLongPressToken(str) || elementHitPoint == null || !elementHitPoint.isFresh(SystemClock.uptimeMillis()))) {
                        lightningView.onLongPressMetadataCaptured(str, null);
                        return;
                    }
                    lightningView.setHitResult(TextUtils.isEmpty(str2) ? null : e10.m5035(str3, str2), TextUtils.isEmpty(str4) ? null : e10.m5035(str3, str4), str5, z);
                    if (str != null) {
                        lightningView.onLongPressMetadataCaptured(str, elementHitPoint);
                    } else {
                        lightningView.recordLoggedHitPoint(elementHitPoint);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public /* synthetic */ void lambda$requestStartPageNewsInternal$25(String str, int i2, int i3, String str2) {
        deliverStartPageNewsResult(i2, i3, appendStartPageNewsRequestKey(d43.m4429(str2, "{\"error\":true,\"items\":[]}"), str));
    }

    public /* synthetic */ boolean lambda$saveBlobChunk$6(long j, String str) {
        IBlobDownloadListener remove;
        String appLanguageString;
        try {
        } catch (Throwable th) {
            IBlobDownloadListener remove2 = this.mIBlobDownloadListeners.remove(Long.valueOf(j));
            closeBlobStream(j);
            if (remove2 != null) {
                remove2.onError(th.getMessage());
            }
        }
        if (this.destroyed) {
            remove = this.mIBlobDownloadListeners.remove(Long.valueOf(j));
            closeBlobStream(j);
            if (remove != null) {
                appLanguageString = getAppLanguageString(R.string.blob_download_tab_closed, new Object[0]);
            }
            return true;
        }
        OutputStream outputStream = this.blobStreams.get(Long.valueOf(j));
        if (outputStream == null) {
            remove = this.mIBlobDownloadListeners.remove(Long.valueOf(j));
            if (remove != null) {
                appLanguageString = getAppLanguageString(R.string.blob_stream_not_open, new Object[0]);
            }
            return true;
        }
        byte[] decode = Base64.decode(str, 0);
        outputStream.write(decode);
        IBlobDownloadListener iBlobDownloadListener = this.mIBlobDownloadListeners.get(Long.valueOf(j));
        if (iBlobDownloadListener == null) {
            return false;
        }
        iBlobDownloadListener.onBytesWritten(decode.length);
        return false;
        remove.onError(appLanguageString);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [acr.browser.lightning.view.JSInterface$IBlobDownloadListener] */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [acr.browser.lightning.view.JSInterface$IBlobDownloadListener] */
    public /* synthetic */ boolean lambda$saveBlobEnd$7(long j) {
        IBlobDownloadListener iBlobDownloadListener;
        Map<Long, IBlobDownloadListener> map;
        try {
            iBlobDownloadListener = this.destroyed;
            map = this.mIBlobDownloadListeners;
        } catch (Throwable th) {
            th = th;
            iBlobDownloadListener = 0;
        }
        try {
            if (iBlobDownloadListener != 0) {
                IBlobDownloadListener remove = map.remove(Long.valueOf(j));
                closeBlobStream(j);
                if (remove != null) {
                    remove.onError(getAppLanguageString(R.string.blob_download_tab_closed, new Object[0]));
                }
            } else {
                iBlobDownloadListener = map.remove(Long.valueOf(j));
                OutputStream remove2 = this.blobStreams.remove(Long.valueOf(j));
                if (remove2 != null) {
                    try {
                        remove2.flush();
                        remove2.close();
                    } catch (Throwable th2) {
                        remove2.close();
                        throw th2;
                    }
                }
                if (iBlobDownloadListener != 0) {
                    iBlobDownloadListener.onFinished();
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (iBlobDownloadListener != 0) {
                iBlobDownloadListener.onError(th.getMessage());
            }
            return true;
        }
        return true;
    }

    public /* synthetic */ boolean lambda$saveBlobError$8(long j, String str) {
        IBlobDownloadListener remove = this.mIBlobDownloadListeners.remove(Long.valueOf(j));
        closeBlobStream(j);
        if (remove == null) {
            return true;
        }
        if (this.destroyed) {
            str = getAppLanguageString(R.string.blob_download_tab_closed, new Object[0]);
        } else if (str == null) {
            str = getAppLanguageString(R.string.blob_download_failed, new Object[0]);
        }
        remove.onError(str);
        return true;
    }

    public boolean lambda$saveBlobStart$5(long j, String str) {
        IBlobDownloadListener iBlobDownloadListener;
        Throwable th;
        FileOutputStream fileOutputStream;
        String appLanguageString;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            iBlobDownloadListener = this.mIBlobDownloadListeners.get(Long.valueOf(j));
            if (iBlobDownloadListener == null) {
                return true;
            }
            try {
                if (this.destroyed) {
                    this.mIBlobDownloadListeners.remove(Long.valueOf(j));
                    appLanguageString = getAppLanguageString(R.string.blob_download_tab_closed, new Object[0]);
                } else {
                    if (this.blobStreams.containsKey(Long.valueOf(j))) {
                        throw new IOException(getAppLanguageString(R.string.blob_stream_already_open, new Object[0]));
                    }
                    iBlobDownloadListener.onStarted();
                    if (this.destroyed) {
                        this.mIBlobDownloadListeners.remove(Long.valueOf(j));
                        appLanguageString = getAppLanguageString(R.string.blob_download_tab_closed, new Object[0]);
                    } else {
                        lx0 lx0Var = new lx0(str);
                        new lx0(lx0Var.f9191.getParentFile()).m7027();
                        fileOutputStream = lx0Var.m7025(null);
                        try {
                            if (fileOutputStream == null) {
                                throw new IOException(getAppLanguageString(R.string.blob_cannot_open_file, str));
                            }
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream, 131072);
                            try {
                                this.blobStreams.put(Long.valueOf(j), bufferedOutputStream2);
                                return false;
                            } catch (Throwable th2) {
                                bufferedOutputStream = bufferedOutputStream2;
                                th = th2;
                                fileOutputStream = null;
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (Throwable unused) {
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Throwable unused2) {
                                    }
                                }
                                closeBlobStream(j);
                                Map<Long, IBlobDownloadListener> map = this.mIBlobDownloadListeners;
                                Long valueOf = Long.valueOf(j);
                                if (iBlobDownloadListener == null) {
                                    iBlobDownloadListener = map.remove(valueOf);
                                } else {
                                    map.remove(valueOf);
                                }
                                if (iBlobDownloadListener == null) {
                                    return true;
                                }
                                iBlobDownloadListener.onError(th.getMessage());
                                return true;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                }
                iBlobDownloadListener.onError(appLanguageString);
                return true;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        } catch (Throwable th5) {
            iBlobDownloadListener = null;
            th = th5;
            fileOutputStream = null;
        }
    }

    public void lambda$saveStartPageSettings$21(String str) {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getAppActivity() == null) {
            return;
        }
        d43.m4315(lightningView.getAppActivity(), str, 1);
    }

    public /* synthetic */ void lambda$saveStartPageSettings$22(Context context, String str, String str2) {
        try {
            StartPageSettingsStore.saveSettings(context, str);
        } catch (IllegalArgumentException | JSONException unused) {
            p7.m8078().m8117(new w31(this, str2, 0));
        }
    }

    public void lambda$searchAutoSuggestion$38(List list) {
        EWebView webView = getLightningView().getWebView();
        StringBuilder sb = new StringBuilder("(function() { autoSuggestionResult('");
        y92 y92Var = d43.f4186;
        ArrayList arrayList = new ArrayList(0);
        if (list == null) {
            list = arrayList;
        }
        sb.append(y92Var.m10100(list));
        sb.append("'); })();");
        rz0.m8940(webView, sb.toString(), null);
    }

    public /* synthetic */ void lambda$selectStartPageTileIcon$18(Context context, String str, Uri uri, LightningView lightningView, Activity activity) {
        try {
            deliverStartPageTileIconSelected(lightningView, str, StartPageShortcutStore.stageTileIcon(context, str, uri));
        } catch (IOException | RuntimeException unused) {
            deliverStartPageTileIconError(lightningView, str, activity.getString(R.string.some_error_occurred_try_again));
        }
    }

    public /* synthetic */ boolean lambda$selectStartPageTileIcon$19(vw0 vw0Var, Activity activity, String str, LightningView lightningView, int i2, int i3, Intent intent) {
        if (i2 != 147) {
            return false;
        }
        vw0Var.setActivityResultListener(null);
        Uri data = intent != null ? intent.getData() : null;
        if (i3 == -1 && data != null) {
            p7.m8078().m8121(new mk(this, activity.getApplicationContext(), str, data, lightningView, activity, 2));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void lambda$selectStartPageTileIcon$20(String str) {
        String string;
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getAppActivity() == null || !isStartPageImageSearchContext(lightningView)) {
            return;
        }
        Activity appActivity = lightningView.getAppActivity();
        if (!(appActivity instanceof vw0)) {
            d43.m4315(appActivity, appActivity.getString(R.string.some_error_occurred_try_again), 1);
            deliverStartPageTileIconError(lightningView, str, appActivity.getString(R.string.some_error_occurred_try_again));
            return;
        }
        vw0 vw0Var = (vw0) appActivity;
        vw0Var.setActivityResultListener(new ck((p80) this, (Object) vw0Var, (Object) appActivity, (Serializable) str, (Object) lightningView, 6));
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        try {
            appActivity.startActivityForResult(Intent.createChooser(intent, appActivity.getString(R.string.select_image)), 147);
        } catch (ActivityNotFoundException unused) {
            vw0Var.setActivityResultListener(null);
            d43.m4315(appActivity, appActivity.getString(R.string.no_app_found_handle_request), 1);
            string = appActivity.getString(R.string.no_app_found_handle_request);
            deliverStartPageTileIconError(lightningView, str, string);
        } catch (Throwable th) {
            vw0Var.setActivityResultListener(null);
            d43.m4243(appActivity, th);
            string = appActivity.getString(R.string.some_error_occurred_try_again);
            deliverStartPageTileIconError(lightningView, str, string);
        }
    }

    public void lambda$shareStartPageNews$31(String str, String str2) {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getAppActivity() == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Uri parse = Uri.parse(str.trim());
            String scheme = parse.getScheme();
            if (TextUtils.isEmpty(parse.getHost()) || !("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))) {
                d43.m4315(lightningView.getAppActivity(), lightningView.getAppActivity().getString(R.string.err_invalid_url), 1);
            } else {
                d43.m4235(lightningView.getAppActivity(), parse.toString(), str2, false);
            }
        } catch (Throwable th) {
            d43.m4243(lightningView.getAppActivity(), th);
        }
    }

    public /* synthetic */ void lambda$showHtml$11(String str, boolean z, String str2, String str3) {
        JSInterface jSInterface;
        try {
            jSInterface = this;
            try {
                new bb1(getLightningView().getUIController().getLoadingOverlaySubject()) { // from class: acr.browser.lightning.view.JSInterface.1
                    final /* synthetic */ boolean val$external;
                    final /* synthetic */ String val$htmlRaw;
                    final /* synthetic */ String val$title;
                    final /* synthetic */ String val$url;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(c01 c01Var, String str4, boolean z2, String str22, String str32) {
                        super(c01Var);
                        r3 = str4;
                        r4 = z2;
                        r5 = str22;
                        r6 = str32;
                    }

                    @Override // i.xg0
                    public String doInBackground() {
                        String intern = r3.intern();
                        int indexOf = intern.indexOf("</head>");
                        int indexOf2 = intern.indexOf("/* XTART */");
                        int lastIndexOf = intern.lastIndexOf("/* XEND */");
                        if (indexOf2 != -1 && lastIndexOf != -1 && (indexOf == -1 || lastIndexOf < indexOf)) {
                            intern = intern.substring(0, indexOf2).concat(intern.substring(lastIndexOf + 10));
                        }
                        if (!r4) {
                            return intern;
                        }
                        lx0 lx0Var = new lx0(d43.m4567(JSInterface.this.getLightningView().getAppActivity()).m7897(), ".tmppages");
                        lx0Var.m7027();
                        lx0 lx0Var2 = new lx0(System.currentTimeMillis() + ".txt", lx0Var);
                        byte[] bytes = intern.getBytes();
                        if (lx0Var2.m7041(bytes)) {
                            int length = bytes.length;
                        }
                        return lx0Var2.f9191.getAbsolutePath();
                    }

                    @Override // i.bb1
                    public void onSuccess2(String str4) {
                        if (!r4) {
                            DataHolder.getInstance().save("extra_html", str4);
                            DataHolder.getInstance().save("extra_title", r5);
                            DataHolder.getInstance().save("extra_wrap_flag", Boolean.TRUE);
                            JSInterface.this.getLightningView().getAppActivity().startActivity(new Intent(JSInterface.this.getLightningView().getAppActivity(), (Class<?>) TextViewerActivity.class).putExtra("extra_url", r6));
                            return;
                        }
                        try {
                            rz0.m9082(JSInterface.this.getLightningView().getAppActivity(), new Intent(JSInterface.this.getLightningView().getAppActivity(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_delete_file_broad_cast").putExtra("extra_file_path", str4));
                            d43.m4304(JSInterface.this.getLightningView().getAppActivity(), str4);
                        } catch (Throwable th) {
                            d43.m4243(JSInterface.this.getLightningView().getAppActivity(), th);
                        }
                    }
                }.execute();
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                th2.printStackTrace();
                d43.m4243(jSInterface.getLightningView().getAppActivity(), th2);
            }
        } catch (Throwable th3) {
            th = th3;
            jSInterface = this;
        }
    }

    public /* synthetic */ void lambda$showHtmlMulti$13() {
        try {
            new bb1(getLightningView().getUIController().getLoadingOverlaySubject()) { // from class: acr.browser.lightning.view.JSInterface.2
                public AnonymousClass2(c01 c01Var) {
                    super(c01Var);
                }

                @Override // i.xg0
                public String doInBackground() {
                    lx0 lx0Var = new lx0(d43.m4567(JSInterface.this.getLightningView().getAppActivity()).m7897(), ".tmppages");
                    lx0Var.m7027();
                    lx0 lx0Var2 = new lx0(System.currentTimeMillis() + ".txt", lx0Var);
                    FileOutputStream fileOutputStream = null;
                    try {
                        fileOutputStream = lx0Var2.m7025(null);
                        fileOutputStream.write("<!DOCTYPE html><html><body>".getBytes());
                        yy yyVar = d43.f4219;
                        new ArrayList(yyVar.m10272());
                        Iterator it = yyVar.m10246().iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            String intern = ((StringPair) ((Map.Entry) it.next()).getValue()).getVal().intern();
                            int indexOf = intern.indexOf("</head>");
                            int indexOf2 = intern.indexOf(" { display: none !important; }</style>");
                            if (indexOf2 != -1 && (indexOf == -1 || indexOf2 < indexOf)) {
                                int i3 = indexOf2;
                                while (true) {
                                    if (i3 < 0) {
                                        i3 = -1;
                                        break;
                                    }
                                    if (intern.startsWith("<style>", i3)) {
                                        break;
                                    }
                                    i3--;
                                }
                                if (i3 != -1) {
                                    intern = intern.substring(0, i3) + intern.substring(indexOf2 + 38);
                                }
                            }
                            fileOutputStream.write("<div page='".getBytes());
                            i2++;
                            fileOutputStream.write(String.valueOf(i2).getBytes());
                            fileOutputStream.write("'>".getBytes());
                            fileOutputStream.write(intern.getBytes());
                            fileOutputStream.write("</div>".getBytes());
                            fileOutputStream.flush();
                        }
                        fileOutputStream.write("</body></html>".getBytes());
                        d43.m4387(fileOutputStream);
                        d43.m4387(fileOutputStream);
                        d43.m4392(false, true);
                        return lx0Var2.f9191.getAbsolutePath();
                    } catch (Throwable th) {
                        d43.m4387(fileOutputStream);
                        throw th;
                    }
                }

                @Override // i.bb1, i.xg0
                public void onCleanup() {
                    d43.m4392(false, true);
                    super.onCleanup();
                }

                @Override // i.bb1
                public void onSuccess2(String str) {
                    try {
                        rz0.m9082(JSInterface.this.getLightningView().getAppActivity(), new Intent(JSInterface.this.getLightningView().getAppActivity(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_delete_file_broad_cast").putExtra("extra_file_path", str));
                        d43.m4304(JSInterface.this.getLightningView().getAppActivity(), str);
                    } catch (Throwable th) {
                        d43.m4243(JSInterface.this.getLightningView().getAppActivity(), th);
                    }
                }
            }.execute();
        } catch (Throwable th) {
            d43.m4392(false, true);
            th.printStackTrace();
            d43.m4243(getLightningView().getAppActivity(), th);
        }
    }

    public /* synthetic */ void lambda$showPreview$15(String str, Pair pair) {
        getLightningView().openNewTab(d43.m4429(pair != null ? (CharSequence) pair.getValue() : null, str), true);
    }

    public void lambda$showPreview$16(String str, String str2) {
        JSInterface jSInterface;
        try {
            jSInterface = this;
            try {
                PreviewBottomSheet.newInstance(getLightningView().isIncognito(), str, str2, null, getLightningView().getUserAgentString(), null, null, u02.document, false, null, null, new qi(6, jSInterface, str), true, jSInterface.getLightningView().getDownloadListener(), jSInterface.getLightningView().getAdblock(), false, d43.m4567(jSInterface.getLightningView().getAppActivity()).f11258, false).show(jSInterface.getLightningView().getAppActivity());
            } catch (Throwable th) {
                th = th;
                d43.m4243(jSInterface.getLightningView().getAppActivity(), th);
            }
        } catch (Throwable th2) {
            th = th2;
            jSInterface = this;
        }
    }

    public void lambda$showStartPageNewsMenu$28(String str) {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getAppActivity() == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (TextUtils.isEmpty(jSONObject.optString("url"))) {
                return;
            }
            new rh2(jSONObject, new qh2() { // from class: acr.browser.lightning.view.JSInterface.3
                public AnonymousClass3() {
                }

                @Override // i.qh2
                public void onFeedback(String str2, String str22, String str3, String str4) {
                    LightningView lightningView2;
                    if (!JSInterface.this.applyStartPageNewsFeedback(str2, str22, str3, str4) || (lightningView2 = JSInterface.this.getLightningView()) == null) {
                        return;
                    }
                    JSInterface.this.deliverStartPageNewsFeedback(lightningView2, str2, str22, str3, str4);
                }

                @Override // i.qh2
                public void onOpen(String str2, boolean z) {
                    JSInterface.this.openStartPageNews(str2, z);
                }

                @Override // i.qh2
                public void onPreview(String str2) {
                    JSInterface.this.showStartPageNewsPreview(str2);
                }

                @Override // i.qh2
                public void onShare(String str2, String str22) {
                    JSInterface.this.shareStartPageNews(str2, str22);
                }
            }).show(lightningView.getAppActivity());
        } catch (JSONException unused) {
            d43.m4315(lightningView.getAppActivity(), lightningView.getAppActivity().getString(R.string.some_error_occurred_try_again), 1);
        }
    }

    public static /* synthetic */ void lambda$showStartPageNewsPreview$26(LightningView lightningView, String str, Pair pair) {
        lightningView.openNewTab(d43.m4429(pair != null ? (CharSequence) pair.getValue() : null, str), true);
    }

    public void lambda$showStartPageNewsPreview$27(String str) {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getAppActivity() == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            PreviewBottomSheet.newInstance(lightningView.isIncognito(), str, lightningView.getThreadSafeUrl(), null, lightningView.getUserAgentString(), null, null, u02.document, false, null, null, new qi(5, lightningView, str), true, lightningView.getDownloadListener(), lightningView.getAdblock(), false, d43.m4567(lightningView.getAppActivity()).f11258, false).show(lightningView.getAppActivity());
        } catch (Throwable th) {
            d43.m4243(lightningView.getAppActivity(), th);
        }
    }

    public /* synthetic */ boolean lambda$startVoiceSearch$32(vw0 vw0Var, LightningView lightningView, int i2, int i3, Intent intent) {
        if (i2 != 168) {
            return false;
        }
        vw0Var.setActivityResultListener(null);
        if (i3 == -1 && intent != null) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS");
            if (!d43.m4746(stringArrayListExtra) && !TextUtils.isEmpty(stringArrayListExtra.get(0))) {
                deliverStartPageVoiceResult(lightningView, stringArrayListExtra.get(0));
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void lambda$startVoiceSearch$33() {
        int i2;
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getAppActivity() == null) {
            return;
        }
        Activity appActivity = lightningView.getAppActivity();
        if (appActivity instanceof vw0) {
            vw0 vw0Var = (vw0) appActivity;
            vw0Var.setActivityResultListener(new m1(this, vw0Var, lightningView, 27));
            Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
            intent.putExtra("android.speech.extra.MAX_RESULTS", 1);
            intent.putExtra("android.speech.extra.PROMPT", appActivity.getString(R.string.homepage_query_hint));
            try {
                appActivity.startActivityForResult(intent, 168);
                return;
            } catch (ActivityNotFoundException unused) {
                vw0Var.setActivityResultListener(null);
                i2 = R.string.no_app_found_handle_request;
            } catch (Throwable th) {
                vw0Var.setActivityResultListener(null);
                d43.m4243(appActivity, th);
                return;
            }
        } else {
            i2 = R.string.some_error_occurred_try_again;
        }
        d43.m4315(appActivity, appActivity.getString(i2), 1);
    }

    private static boolean matchesDDOSCheckPatterns(ox0 ox0Var, String str, String str2) {
        if (matchesDDOSCheckTitle(ox0Var, str)) {
            if (getDDOSCheckPattern(ddosCheckPagePattern, ox0Var.f10966).matcher(str2 == null ? "" : str2.toLowerCase(Locale.ROOT)).find()) {
                return true;
            }
        }
        return false;
    }

    private static boolean matchesDDOSCheckTitle(ox0 ox0Var, String str) {
        return getDDOSCheckPattern(ddosCheckTitlePattern, ox0Var.f11020).matcher(str == null ? "" : str.toLowerCase(Locale.ROOT)).find();
    }

    private void openStartPageUrlInternal(String str, boolean z, boolean z2) {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getAppActivity() == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String trim = str.trim();
            if (!d43.m4277(trim)) {
                d43.m4315(lightningView.getAppActivity(), lightningView.getAppActivity().getString(R.string.err_invalid_url), 1);
            } else if (!z2) {
                lightningView.loadUrl(d43.m4687(trim, false, false));
            } else if (!z || lightningView.isIncognito()) {
                lightningView.openNewTab(trim, true);
            } else {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(new StringPair(trim));
                lightningView.getAppActivity().startActivity(new Intent(lightningView.getAppActivity(), (Class<?>) IncognitoActivity.class).addFlags(131072).putExtra("extra_called_from_within_app", true).putExtra("extra_url_title_list", arrayList));
            }
        } catch (Throwable th) {
            d43.m4243(lightningView.getAppActivity(), th);
        }
    }

    private void recordAnchorOrImageHit(String str, String str2, String str3, String str4, String str5, boolean z, String str6, ElementHitPoint elementHitPoint) {
        try {
            if ("null".equals(str) || "undefined".equals(str)) {
                str = "";
            }
            if ("null".equals(str2) || "undefined".equals(str2)) {
                str2 = "";
            }
            if ("null".equals(str3) || "undefined".equals(str3)) {
                str3 = "";
            }
            if ("null".equals(str5) || "undefined".equals(str5)) {
                str5 = "";
            }
            if (TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                Matcher matcher = cssStyleUrlMatch.matcher(str4);
                if (matcher.find()) {
                    str3 = matcher.group(1).replaceAll("(?i)\\\\3a\\s*", ":").replaceAll("(?i)\\\\3d\\s*", "=").replaceAll("(?i)\\\\26\\s*", "&").replaceAll("(?i)\\\\25\\s*", "%").replaceAll("(?i)\\\\u002F", "/").replace("\\/", "/").replace("\\u0025", "%").replaceAll("(?i)&(amp;)+", "&");
                }
            }
            String str7 = str;
            p7.m8078().m8117(new he(this, str6, z, elementHitPoint, str2, str7, str3, str5));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public AtomicReference<xm> registerCall(String str, AtomicBoolean atomicBoolean) {
        AtomicReference<xm> atomicReference = new AtomicReference<>();
        this.calls.put(str, new WeakReference<>(atomicReference));
        if (atomicBoolean.get()) {
            d43.m4364(atomicReference);
        }
        return atomicReference;
    }

    private void removeCapturedLinksExcept(Set<String> set, boolean z) {
        try {
            if (getLightningView().getAppActivity() instanceof BrowserActivity) {
                ((BrowserActivity) getLightningView().getAppActivity()).removeCapturedLinksExcept(getLightningView(), set, z);
            }
        } catch (Throwable unused) {
        }
    }

    public void removeReference(ICancelable iCancelable) {
        try {
            WeakReference<ICancelable> weakReference = this.cancelables.get(iCancelable.getUrl());
            if (weakReference == null || weakReference.get() != iCancelable) {
                return;
            }
            this.cancelables.remove(iCancelable.getUrl(), weakReference);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void requestStartPageNewsInternal(boolean z, String str, String str2) {
        int i2;
        StartPageSettingsStore.Settings settings;
        int i3;
        JSONObject jSONObject;
        LightningView lightningView = getLightningView();
        if (this.destroyed || lightningView == null || lightningView.getAppActivity() == null) {
            return;
        }
        Context applicationContext = lightningView.getAppActivity().getApplicationContext();
        final String str3 = "";
        String str4 = "";
        try {
            jSONObject = TextUtils.isEmpty(str2) ? null : new JSONObject(str2);
            settings = TextUtils.isEmpty(str2) ? StartPageSettingsStore.getSettings(applicationContext) : StartPageSettingsStore.getSettings(applicationContext, str2);
        } catch (IllegalArgumentException | JSONException unused) {
            i2 = 1;
        }
        if (jSONObject != null) {
            str3 = jSONObject.optString("requestKey", "");
            i2 = Math.max(1, jSONObject.optInt("newsPage", 1));
            try {
                str4 = jSONObject.optString("newsPageUrl", "");
            } catch (IllegalArgumentException | JSONException unused2) {
                settings = StartPageSettingsStore.getSettings(applicationContext);
                i3 = i2;
                String str5 = str4;
                if (TextUtils.isEmpty(str)) {
                }
                String resolveNewsLanguage = StartPageSettingsStore.resolveNewsLanguage(applicationContext, settings, r5);
                String resolveNewsCountry = StartPageSettingsStore.resolveNewsCountry(applicationContext, settings, r5);
                long newsCacheMaxAgeMs = StartPageSettingsStore.getNewsCacheMaxAgeMs(settings);
                String m4429 = d43.m4429(lightningView.getUserAgentString(), d43.m4573(applicationContext));
                boolean z2 = d43.m4567(applicationContext).f11258;
                final int id = lightningView.getId();
                synchronized (this.startPageNewsRequestCounter) {
                }
            }
            i3 = i2;
            String str52 = str4;
            String newsProvider = TextUtils.isEmpty(str) ? settings.getNewsProvider() : StartPageSettingsStore.normalizeNewsProvider(str);
            String resolveNewsLanguage2 = StartPageSettingsStore.resolveNewsLanguage(applicationContext, settings, newsProvider);
            String resolveNewsCountry2 = StartPageSettingsStore.resolveNewsCountry(applicationContext, settings, newsProvider);
            long newsCacheMaxAgeMs2 = StartPageSettingsStore.getNewsCacheMaxAgeMs(settings);
            String m44292 = d43.m4429(lightningView.getUserAgentString(), d43.m4573(applicationContext));
            boolean z22 = d43.m4567(applicationContext).f11258;
            final int id2 = lightningView.getId();
            synchronized (this.startPageNewsRequestCounter) {
                if (!this.destroyed) {
                    final int incrementAndGet = this.startPageNewsRequestCounter.incrementAndGet();
                    StartPageNewsFetcher.NewsRequest newsRequest = this.startPageNewsRequest;
                    if (newsRequest != null) {
                        newsRequest.cancel();
                    }
                    this.startPageNewsRequest = StartPageNewsFetcher.getNewsFeed(applicationContext, newsProvider, resolveNewsLanguage2, resolveNewsCountry2, m44292, z22, z, newsCacheMaxAgeMs2, i3, str52, new n9() { // from class: i.b41
                        @Override // i.n9
                        /* renamed from: ۦۖ۫ */
                        public final void mo1159(Object obj) {
                            this.lambda$requestStartPageNewsInternal$25(str3, id2, incrementAndGet, (String) obj);
                        }
                    });
                }
            }
            return;
        }
        i3 = 1;
        String str522 = str4;
        if (TextUtils.isEmpty(str)) {
        }
        String resolveNewsLanguage22 = StartPageSettingsStore.resolveNewsLanguage(applicationContext, settings, newsProvider);
        String resolveNewsCountry22 = StartPageSettingsStore.resolveNewsCountry(applicationContext, settings, newsProvider);
        long newsCacheMaxAgeMs22 = StartPageSettingsStore.getNewsCacheMaxAgeMs(settings);
        String m442922 = d43.m4429(lightningView.getUserAgentString(), d43.m4573(applicationContext));
        boolean z222 = d43.m4567(applicationContext).f11258;
        final int id22 = lightningView.getId();
        synchronized (this.startPageNewsRequestCounter) {
        }
    }

    /* renamed from: resolveMegaFrame */
    public void lambda$captureMegaFrame$9(LightningView lightningView, String str, String str2, String str3) {
        String str4;
        WeakReference<AtomicReference<xm>> weakReference;
        String str5;
        WeakReference<AtomicReference<xm>> weakReference2;
        ck1 m4579;
        ok1 m7673 = ok1.m7673(str2);
        if (m7673 == null || m7673.f10768 || !m7673.m7676() || this.destroyed) {
            return;
        }
        ox0 m4567 = d43.m4567(d43.f4112);
        if (!m4567.m7845(str, true, null) || d43.m4213(str, null) || d43.m4490(null, str, str2) || d43.m4230(str2)) {
            return;
        }
        String m7675 = m7673.m7675();
        String m = ab2.AnonymousClass0.m("mega:", str, ":", m7675);
        AtomicReference atomicReference = new AtomicReference();
        WeakReference<AtomicReference<xm>> weakReference3 = new WeakReference<>(atomicReference);
        if (this.calls.putIfAbsent(m, weakReference3) == null) {
            try {
            } catch (Exception unused) {
            } catch (Throwable th) {
                th = th;
                str4 = m;
                weakReference = weakReference3;
            }
            if (!this.destroyed && (m4579 = d43.m4579(d43.f4112, m7675, m4567.f11258, atomicReference)) != null) {
                String m4473 = d43.m4473(m4579.f3758, m4579.f3762);
                WClient wClient = getWClient();
                if (wClient != null && !this.destroyed && lightningView.getWebView() != null) {
                    try {
                        try {
                            str4 = m;
                            weakReference = weakReference3;
                            try {
                                wClient.onResponse(lightningView.getId(), str, 103, "Connected", m7675, null, lightningView.getUserAgentString(), m4579.f3762, m4473, m4579.m4010(true), true, m7675, str, null, null, false, str3, -1, 0, 0, null, false, null, null);
                            } catch (Exception unused2) {
                            } catch (Throwable th2) {
                                th = th2;
                                this.calls.remove(str4, weakReference);
                                throw th;
                            }
                        } catch (Exception unused3) {
                            str4 = m;
                            weakReference = weakReference3;
                        } catch (Throwable th3) {
                            th = th3;
                            str4 = m;
                            weakReference = weakReference3;
                        }
                    } catch (Exception unused4) {
                        str4 = m;
                        weakReference = weakReference3;
                    } catch (Throwable th4) {
                        th = th4;
                        str4 = m;
                        weakReference = weakReference3;
                    }
                }
                str5 = m;
                weakReference2 = weakReference3;
                this.calls.remove(str5, weakReference2);
            }
            str4 = m;
            weakReference = weakReference3;
            str5 = str4;
            weakReference2 = weakReference;
            this.calls.remove(str5, weakReference2);
        }
    }

    private static void setCancel(WeakReference<ICancelable> weakReference) {
        try {
            ICancelable iCancelable = weakReference.get();
            if (iCancelable != null) {
                iCancelable.setCancel(true);
            }
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public boolean applyStartPageNewsFeedback(String str, String str2, String str3, String str4) {
        LightningView lightningView = getLightningView();
        if (this.destroyed || lightningView == null || lightningView.getAppActivity() == null || TextUtils.isEmpty(str)) {
            return false;
        }
        Context applicationContext = lightningView.getAppActivity().getApplicationContext();
        EWebView webView = lightningView.getWebView();
        String currentUrl = webView == null ? null : webView.getCurrentUrl();
        if (TextUtils.isEmpty(currentUrl)) {
            return false;
        }
        Uri parse = Uri.parse(currentUrl);
        if (!"file".equals(parse.getScheme()) || !TextUtils.isEmpty(parse.getAuthority()) || !StartPageHelper.getStartPageFile(applicationContext, lightningView.isIncognito()).getPath().equals(parse.getPath())) {
            return false;
        }
        if ("hide".equals(str)) {
            StartPageNewsStore.hideArticle(applicationContext, str2);
        } else if ("topic".equals(str)) {
            StartPageNewsStore.blockTopic(applicationContext, str4);
        } else {
            if (!Constants.ScionAnalytics.PARAM_SOURCE.equals(str)) {
                return false;
            }
            StartPageNewsStore.blockSource(applicationContext, str3);
        }
        return true;
    }

    @JavascriptInterface
    public void cacheHtml(String str, String str2) {
        try {
            DataHolder.getInstance().save(str, str2);
        } catch (Throwable unused) {
        }
    }

    public void cancelBlob(long j) {
        this.mIBlobDownloadListeners.remove(Long.valueOf(j));
        this.blobExecutor.cancelAndWait(j);
    }

    @JavascriptInterface
    public void captureMegaFrame(String str, String str2) {
        LightningView lightningView = getLightningView();
        if (this.destroyed || lightningView == null || TextUtils.isEmpty(str) || str.length() > 4096) {
            return;
        }
        String threadSafeUrl = lightningView.getThreadSafeUrl();
        if (TextUtils.isEmpty(threadSafeUrl)) {
            return;
        }
        p7.m8078().m8121(new l1(this, lightningView, threadSafeUrl, str, str2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
    
        if (matchesDDOSCheckPatterns(r2, r4, r6) == false) goto L57;
     */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean checkDDOSPage(String str, String str2, boolean z, String str3) {
        try {
            LightningView lightningView = getLightningView();
            if (!this.destroyed && lightningView != null && !d43.m4749(str) && !d43.m4318(str) && !d43.m4742(str)) {
                ox0 m4567 = d43.m4567(d43.f4112);
                if (!hasDDOSCheckQueryParam(str, m4567.f11326)) {
                    if (str3 == null) {
                        if (z) {
                            return true;
                        }
                        if (matchesDDOSCheckTitle(m4567, str2)) {
                            return true;
                        }
                    } else if (!d43.m4710(str3)) {
                    }
                }
                lightningView.getLightningWebClient().setTempDisableCaptureMediaForNonGetRequests(true);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @JavascriptInterface
    public String claimHideElementLongPress(String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, boolean z2) {
        LightningView lightningView = getLightningView();
        if (lightningView == null) {
            return null;
        }
        ElementHitPoint fromJson = ElementHitPoint.fromJson(str8, SystemClock.uptimeMillis(), System.currentTimeMillis());
        String claimHideElementLongPress = lightningView.claimHideElementLongPress(str, str2, z, (!z2 && TextUtils.isEmpty(str4) && TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6)) ? false : true, fromJson);
        if (!TextUtils.isEmpty(claimHideElementLongPress)) {
            recordAnchorOrImageHit(str3, str4, str5, str6, str7, false, claimHideElementLongPress, fromJson);
        }
        return claimHideElementLongPress;
    }

    @JavascriptInterface
    public void clearStartPagePastedImage() {
        p7.m8078().m8117(new v31(this, 4));
    }

    @JavascriptInterface
    public void clearWindowOpen(String str) {
        try {
            LightningView lightningView = getLightningView();
            EWebView webView = lightningView == null ? null : lightningView.getWebView();
            if (webView != null) {
                webView.clearPopupInfo(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void destroy() {
        synchronized (this.startPageNewsRequestCounter) {
            this.destroyed = true;
            this.startPageNewsRequestCounter.incrementAndGet();
            StartPageNewsFetcher.NewsRequest newsRequest = this.startPageNewsRequest;
            if (newsRequest != null) {
                newsRequest.cancel();
                this.startPageNewsRequest = null;
            }
        }
        try {
            this.capturedLinks.clear();
        } catch (Throwable unused) {
        }
        v31 v31Var = new v31(this, 6);
        if (this.globalExecutor) {
            this.mExecutorService.execute(v31Var);
        } else {
            v31Var.run();
        }
    }

    @JavascriptInterface
    public boolean discardStartPageTileIconDraft(String str, String str2) {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getAppActivity() == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !isStartPageImageSearchContext(lightningView)) {
            return false;
        }
        return StartPageShortcutStore.discardTileIconDraft(lightningView.getAppActivity().getApplicationContext(), str, str2);
    }

    @JavascriptInterface
    public int getAjaxOverrideMode(String str) {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getWebView() == null) {
            return 0;
        }
        try {
            ox0 m4567 = d43.m4567(lightningView.getAppActivity());
            int i2 = 1;
            if (!m4567.m7845(str, true, null) || ay2.m3571(str) || d43.m4490(null, str) || hasDDOSCheckQueryParam(str, m4567.f11326)) {
                i2 = 0;
            } else if (m4567.f10933) {
                i2 = 3;
            }
            return d43.m4307(str, str) ? i2 | 4 : i2;
        } catch (Exception unused) {
            return 0;
        }
    }

    public LightningView getLightningView() {
        WeakReference<LightningView> weakReference = this.mLightningViewWeakReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @JavascriptInterface
    public String getOverlayPlayerSelectors(String str) {
        try {
            return d43.m4567(d43.f4112).f11176;
        } catch (Throwable unused) {
            return null;
        }
    }

    @JavascriptInterface
    public int getPopupOverrideMode(String str) {
        LightningView lightningView = getLightningView();
        if (lightningView != null && lightningView.getWebView() != null) {
            try {
                return d43.m4567(lightningView.getAppActivity()).m7915(str);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @JavascriptInterface
    public String getRequestedWithHeader(String str, String str2) {
        try {
            LightningView lightningView = getLightningView();
            if (lightningView != null && lightningView.getAppActivity() != null) {
                String m5035 = e10.m5035(str, str2);
                LinkedHashMap linkedHashMap = new LinkedHashMap(lightningView.getRequestHeaders());
                RequestedWithHeaderPolicy.applyForNavigation(linkedHashMap, m5035, d43.m4567(lightningView.getAppActivity()));
                if (linkedHashMap.containsKey(RequestedWithHeaderPolicy.HEADER_REQUESTED_WITH)) {
                    return (String) linkedHashMap.get(RequestedWithHeaderPolicy.HEADER_REQUESTED_WITH);
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @JavascriptInterface
    public String getStartPageSettings() {
        LightningView lightningView = getLightningView();
        Activity appActivity = lightningView != null ? lightningView.getAppActivity() : null;
        if (this.destroyed || appActivity == null) {
            return null;
        }
        return StartPageSettingsStore.getSettingsJsonForScript(appActivity.getApplicationContext());
    }

    @JavascriptInterface
    public String getStartPageTileDisplayTitle(String str) {
        return StartPageShortcutStore.getDisplayTitleFromUrl(str);
    }

    @JavascriptInterface
    public String getStartPageTiles() {
        LightningView lightningView = getLightningView();
        return (lightningView == null || lightningView.getAppActivity() == null) ? "[]" : StartPageShortcutStore.getTilesJsonForScript(lightningView.getAppActivity().getApplicationContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getTextSelectionMode(String str) {
        boolean z;
        LightningView lightningView = getLightningView();
        int i2 = 0;
        if (lightningView != null && lightningView.getWebView() != null) {
            try {
                ox0 m4567 = d43.m4567(lightningView.getAppActivity());
                m4567.getClass();
                WebsiteSettingsInfo m4679 = d43.m4679(str, true);
                if (m4679 != null) {
                    if (m4679.getForceEnableText() == 1) {
                        z = true;
                    } else if (m4679.getForceEnableText() == 0) {
                        z = false;
                    }
                    if (z) {
                        try {
                            String m4508 = d43.m4508(str);
                            if (!TextUtils.isEmpty(m4508)) {
                                if (m4508.equals("facebook.com") || m4508.endsWith(".facebook.com")) {
                                    return 1;
                                }
                                if (m4508.equals("fb.watch")) {
                                    return 1;
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        i2 = 2;
                    }
                }
                z = m4567.f11189;
                if (z) {
                }
            } catch (Exception unused2) {
            }
        }
        return i2;
    }

    @JavascriptInterface
    public String getTopDocumentUrl(String str, boolean z) {
        if (z && !TextUtils.isEmpty(str)) {
            return str;
        }
        LightningView lightningView = getLightningView();
        return lightningView == null ? "" : d43.m4429(lightningView.getThreadSafeUrl(), str);
    }

    @JavascriptInterface
    public void getVideos(String str, String str2, String str3, String str4) {
        try {
            if (d43.m4749(str) || d43.m4318(str2) || d43.m4742(str2) || d43.m4742(str)) {
                getLightningView().getLightningWebClient().setTempDisableCaptureMediaForNonGetRequests(false);
                return;
            }
            ox0 m4567 = d43.m4567(d43.f4112);
            if (hasDDOSCheckQueryParam(str, str2, m4567.f11326) || d43.m4710(str4) || matchesDDOSCheckPatterns(m4567, str3, str4)) {
                getLightningView().getLightningWebClient().setTempDisableCaptureMediaForNonGetRequests(true);
                return;
            }
            getLightningView().getLightningWebClient().setTempDisableCaptureMediaForNonGetRequests(false);
            String str5 = (d43.m4749(str2) || d43.m4273(str2, "about:blank") || ay2.m3569(str2)) ? null : str2;
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            int indexOf = lowerCase.indexOf(63);
            if (indexOf != -1) {
                lowerCase = lowerCase.substring(0, indexOf);
            }
            String str6 = lowerCase;
            if (str6.endsWith(".m3u8") || str6.endsWith(".mpd") || (!TextUtils.isEmpty(str4) && (d43.m4238("<?xml ", str4) || d43.m4238("#extm3u", str4) || containsIgnoreCase(str4, M3U8_TEXT_VIEW) || (str4.length() < 10240 && !str4.toLowerCase(locale).contains("ddos protection by "))))) {
                executeOnService(new Connect(str, str5, str5, false, new AtomicBoolean(false)), true, str6.endsWith(".m3u8") || str6.endsWith(".mpd"));
            }
            executeOnService(new Extract(true, false, str, str5, str4, null));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void getVideosFromUrl(String str, String str2) {
        if (d43.m4742(str2) || d43.m4742(str)) {
            return;
        }
        if (d43.m4749(str2) || d43.m4273(str2, "about:blank") || ay2.m3569(str2)) {
            str2 = null;
        }
        executeOnService(new Extract(true, false, str, str2, null, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getViewportMode(String str) {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getWebView() == null || ay2.m3571(str)) {
            return 0;
        }
        boolean z = true;
        try {
            if (lightningView.isDesktopMode(str, true)) {
                return 1;
            }
            ox0 m4567 = d43.m4567(lightningView.getAppActivity());
            m4567.getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(str, true);
            if (m4679 != null) {
                if (m4679.getForceZoom() != 1) {
                    if (m4679.getForceZoom() == 0) {
                        z = false;
                    }
                }
                return !z ? 2 : 0;
            }
            z = m4567.f11187;
            if (!z) {
            }
        } catch (Exception unused) {
            return 0;
        }
    }

    public WClient getWClient() {
        WeakReference<WClient> weakReference = this.mWClientWeakReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @JavascriptInterface
    public void grabDownloadLink(String[] strArr, int[] iArr, String str, String str2, String str3) {
        int length;
        if (strArr == null || (length = strArr.length) <= 0) {
            return;
        }
        if (length == 1) {
            String str4 = strArr[0];
            if (TextUtils.isEmpty(str4)) {
                return;
            }
            rz0.m9024(getLightningView().getAppActivity(), str4, str, getLightningView().getUserAgentString(), d43.m4567(getLightningView().getAppActivity()).f11258, d43.m4429(str2, str3), false);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(length);
        if (iArr == null || length != iArr.length) {
            for (String str5 : strArr) {
                linkedHashMap.put(str5, 0);
            }
        } else {
            for (int i2 = 0; i2 < length; i2++) {
                linkedHashMap.put(strArr[i2], Integer.valueOf(iArr[i2]));
            }
        }
        p7.m8078().m8117(new l1(this, str, linkedHashMap, str2, str3));
    }

    @JavascriptInterface
    public void grabDownloadLinkSM(int i2, String str, String str2, String str3, String str4) {
        rz0.m9024(getLightningView().getAppActivity(), str, str2, getLightningView().getUserAgentString(), d43.m4567(getLightningView().getAppActivity()).f11258, d43.m4429(str3, str4), false);
    }

    @JavascriptInterface
    public void grabFiles(String str, String str2, String str3) {
        try {
            if (d43.m4539(str, str2, d43.m4429(str3), true) && d43.m4720(true)) {
                try {
                    yy yyVar = d43.f4177;
                    ArrayList arrayList = new ArrayList(yyVar.m10272());
                    Iterator it = yyVar.m10246().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        arrayList.add(new StringPair(((StringPair) entry.getValue()).getKey(), ((StringPair) entry.getValue()).getVal()));
                    }
                    p7.m8078().m8117(new ja0(18, this, new Intent(getLightningView().getAppActivity(), (Class<?>) GrabberActivity.class).putExtra("extra_download_info_uuid", DataHolder.getInstance().save(UUID.randomUUID().toString(), arrayList)).putExtra("ua", getLightningView().getUserAgent()).putExtra("proxy", d43.m4567(getLightningView().getAppActivity()).f11258)));
                } finally {
                    try {
                        d43.m4392(true, false);
                    } catch (Throwable th) {
                    }
                }
                d43.m4392(true, false);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @JavascriptInterface
    public void handleBannerClick(String str) {
        BannerInfo bannerInfo;
        long m4247 = d43.m4247(str, -1L);
        try {
            rz0.m9037();
            bannerInfo = (BannerInfo) rz0.f13237.get(Long.valueOf(m4247));
        } catch (Throwable unused) {
            bannerInfo = null;
        }
        if (bannerInfo != null) {
            p7.m8078().m8117(new ja0(16, this, bannerInfo));
        }
    }

    @JavascriptInterface
    public void handleM3u8Url(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        String str12;
        String str13;
        boolean z;
        String str14;
        Map<String, String> map;
        boolean z2;
        String str15;
        String str16;
        JSInterface jSInterface;
        String str17;
        Connect connect;
        JSInterface jSInterface2;
        long j;
        try {
            ox0 m4567 = d43.m4567(getLightningView().getAppActivity());
            if (TextUtils.isEmpty(str3) || !m4567.m7845(str2, true, null) || hasDDOSCheckQueryParam(str2, str3, str9, m4567.f11326)) {
                return;
            }
            if (!getLightningView().getLightningWebClient().isTempDisableCaptureMediaForNonGetRequests() || TextUtils.isEmpty(str)) {
                str12 = str;
            } else {
                str12 = str;
                if (!"GET".equalsIgnoreCase(str12)) {
                    return;
                }
            }
            String m4464 = d43.m4464(str5);
            if (((m4464.contains("text/html") || m4464.contains("text/plain") || m4464.contains("application/json")) && d43.m4742(str9)) || PageTranslator.isTranslateApiHost(d43.m4508(str3))) {
                return;
            }
            String m5035 = e10.m5035(str2, str3);
            String lowerCase = m5035.toLowerCase(Locale.ROOT);
            int indexOf = lowerCase.indexOf(63);
            if (indexOf != -1) {
                lowerCase = lowerCase.substring(0, indexOf);
            }
            String trim = str4 != null ? str4.trim() : str4;
            String str18 = (d43.m4273(str9, "about:blank") || ay2.m3569(str9)) ? null : str9;
            String str19 = lowerCase;
            String str20 = trim;
            boolean m4213 = d43.m4213(str18, null);
            boolean m4318 = d43.m4318(str18);
            if (d43.m4273(str11, RequestedWithHeaderPolicy.HEADER_REQUESTED_WITH_XMLHTTPREQUEST) || d43.m4273(str11, "fetch")) {
                str13 = str18;
                z = true;
            } else {
                str13 = str18;
                z = false;
            }
            Map<String, String> additionalHeadersMapFromJavascriptJsonHeaders = getAdditionalHeadersMapFromJavascriptJsonHeaders(str10);
            captureUrlsFromSmallJsonResponse(d43.m4429(str13, m5035, str2), str13, str20, additionalHeadersMapFromJavascriptJsonHeaders, z, m4213, m4318);
            if (str20 == null || m4213 || str20.length() <= 10 || str19.endsWith(".m3u8") || str19.endsWith(".mpd") || d43.m4266(m4464) || d43.m4202(m4464) || str20.substring(0, 7).equalsIgnoreCase("#EXTM3U") || m4318) {
                str14 = ".m3u8";
                map = additionalHeadersMapFromJavascriptJsonHeaders;
                z2 = z;
                str15 = m5035;
                str16 = ".mpd";
                jSInterface = this;
            } else {
                boolean z3 = z;
                String str21 = str13;
                map = additionalHeadersMapFromJavascriptJsonHeaders;
                str15 = m5035;
                str16 = ".mpd";
                z2 = z3;
                str14 = ".m3u8";
                Extract extract = new Extract(false, false, str15, str21, str20, map);
                jSInterface = this;
                str13 = str21;
                str20 = str20;
                jSInterface.executeOnService(extract);
            }
            if ((!TextUtils.isEmpty(str12) && !"GET".equalsIgnoreCase(str12.trim())) || !d43.m4277(str15) || m4213 || d43.m4689(str15) || d43.m4230(str15)) {
                return;
            }
            if (d43.m4266(m4464) || d43.m4202(m4464)) {
                str17 = m4464;
                connect = new Connect(str15, str13, str13, false, new AtomicBoolean(false));
                jSInterface2 = this;
            } else {
                String m4536 = d43.m4536(str15, str6, m4464, null);
                if (!str19.endsWith(str14) && !str19.endsWith(str16)) {
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    boolean m7949 = d43.m4567(d43.f4112).m7949(str13, m4536, m4464, atomicBoolean);
                    if (atomicBoolean.get() || m4536.endsWith(".ts") || m4536.endsWith(".m4s")) {
                        return;
                    }
                    boolean z4 = !d43.m4567(d43.f4112).m7926(str13);
                    try {
                        j = d43.m4247(str7, 0L);
                        if (j <= 0) {
                            try {
                                if (!d43.m4749(str8) && str8.contains("/")) {
                                    j = d43.m4247(str8.substring(str8.lastIndexOf(47) + 1), 0L);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                        j = 0;
                    }
                    if (d43.m4206(m4536, m4464, false, z4, j > 0 ? j : 0L) || m7949) {
                        jSInterface.executeOnService(new Connect(str15, str13, str13, false, new AtomicBoolean(false)).setAdditionalHeaders(map).setAjax(z2), true, false);
                        return;
                    }
                    return;
                }
                str17 = m4464;
                connect = new Connect(str15, str13, str13, false, new AtomicBoolean(false));
                jSInterface2 = this;
            }
            jSInterface2.executeOnService(connect.setAdditionalHeaders(map).setAjax(z2).setM3u8(str20, str17), true, true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @JavascriptInterface
    public boolean isAjaxConnectionAllowed(String str, String str2, String str3, String str4) {
        ai ajaxResponse;
        try {
            LightningView lightningView = getLightningView();
            if (lightningView != null && (ajaxResponse = lightningView.getAjaxResponse(str2, e10.m5035(str2, str3), str4, lightningView.getAdblock().isBlockAd(str))) != null) {
                lightningView.addResource(ajaxResponse);
                if (ajaxResponse.f2738) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    @JavascriptInterface
    public boolean isDDOSCheckQueryParam(String str, String str2) {
        return hasDDOSCheckQueryParam(str, str2, d43.m4567(d43.f4112).f11326);
    }

    public boolean isDestroyed() {
        return this.destroyed;
    }

    @JavascriptInterface
    public boolean isInPictureInPictureMode() {
        try {
            LightningView lightningView = getLightningView();
            if (lightningView != null && (lightningView.getAppActivity() instanceof BrowserActivity)) {
                if (((BrowserActivity) lightningView.getAppActivity()).isInPictureInPictureMode()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @JavascriptInterface
    public boolean isOverlayRotationRequested() {
        try {
            LightningView lightningView = getLightningView();
            if (lightningView != null && (lightningView.getAppActivity() instanceof BrowserActivity)) {
                return ((BrowserActivity) lightningView.getAppActivity()).isOverlayRotationRequested();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @JavascriptInterface
    public boolean isPossibleUrl(String str) {
        return d43.m4277(str);
    }

    @JavascriptInterface
    public boolean isResourceTypeHintsEnabled(String str) {
        LightningView lightningView = getLightningView();
        return (this.destroyed || lightningView == null || TextUtils.isEmpty(str) || lightningView.getUserScriptAPI() == null || lightningView.getUserScriptAPI().f9250 || lightningView.getAdblock() == null || !lightningView.getAdblock().isBlockAd(str)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001a, code lost:
    
        if (r3.getBlockWebRTCLeak() != 0) goto L25;
     */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isWebRtcLeakProtectionEnabled(String str) {
        try {
            ox0 m4567 = d43.m4567(d43.f4112);
            m4567.getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(str, true);
            if (m4679 != null) {
                if (m4679.getBlockWebRTCLeak() == 1) {
                    return true;
                }
            }
            return m4567.f11260;
        } catch (Throwable unused) {
        }
        return false;
    }

    @JavascriptInterface
    public boolean isWebSocketConnectionAllowed(String str, String str2, String str3) {
        ai webSocketResponse;
        try {
            LightningView lightningView = getLightningView();
            if (lightningView != null && lightningView.getAdblock().isWebSocketFilter() && (webSocketResponse = lightningView.getWebSocketResponse(str2, e10.m5035(str2, str3), lightningView.getAdblock().isBlockAd(str))) != null) {
                lightningView.addResource(webSocketResponse);
                if (webSocketResponse.f2738) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    @JavascriptInterface
    public boolean isWebSocketOverrideEnabled(String str) {
        LightningView lightningView = getLightningView();
        if (lightningView != null && lightningView.getWebView() != null) {
            try {
                if (lightningView.getAdblock().isWebSocketFilter()) {
                    if (lightningView.getAdblock().isBlockAd(str)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @JavascriptInterface
    public void logAnchorOrImageHit(String str, String str2, String str3, String str4, String str5, boolean z) {
        recordAnchorOrImageHit(str, str2, str3, str4, str5, z, null, null);
    }

    @JavascriptInterface
    public void logAnchorOrImageHit(String str, String str2, String str3, String str4, String str5, boolean z, String str6) {
        recordAnchorOrImageHit(str, str2, str3, str4, str5, z, null, ElementHitPoint.fromJson(str6, SystemClock.uptimeMillis(), System.currentTimeMillis()));
    }

    @JavascriptInterface
    public void logXHR(String str, String str2, String str3) {
        try {
            getLightningView().addXHR2Cache(e10.m5035(str, str2), str3);
        } catch (Throwable unused) {
        }
    }

    public long nextBlobId() {
        return blobIdCounter.incrementAndGet();
    }

    @JavascriptInterface
    public void notifyMediaPlaying(boolean z, boolean z2) {
        try {
            p7.m8078().m8117(new f90(this, z, z2, 2));
        } catch (Throwable unused) {
        }
    }

    @Override // i.p80
    public void onCancel() {
    }

    @Override // i.p80
    public void onDismiss() {
    }

    @Override // i.p80
    public void onFinish(boolean z) {
    }

    @JavascriptInterface
    public void onHideElementPickerState(String str) {
        try {
            LightningView lightningView = getLightningView();
            if (lightningView == null || lightningView.getAppActivity() == null || !(lightningView.getAppActivity() instanceof BrowserActivity)) {
                return;
            }
            p7.m8078().m8117(new ja0(17, lightningView, str));
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public void onMediaProgress(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            final int optInt = jSONObject.optInt("t", -1);
            final double optDouble = jSONObject.optDouble("c", 0.0d);
            final double optDouble2 = jSONObject.optDouble("d", 0.0d);
            final boolean optBoolean = jSONObject.optBoolean("p", false);
            final boolean optBoolean2 = jSONObject.optBoolean("e", false);
            final String optString = jSONObject.optString("u", "");
            final String optString2 = jSONObject.optString("n", "");
            final String optString3 = jSONObject.optString("m", "");
            final Boolean valueOf = (!jSONObject.has("l") || jSONObject.isNull("l")) ? null : Boolean.valueOf(jSONObject.optBoolean("l"));
            final double optDouble3 = jSONObject.optDouble("r", Double.NaN);
            final int optInt2 = jSONObject.optInt("w", 0);
            final int optInt3 = jSONObject.optInt("h", 0);
            final boolean optBoolean3 = jSONObject.optBoolean("b", false);
            final int optInt4 = jSONObject.optInt("ec", 0);
            final boolean optBoolean4 = jSONObject.optBoolean("live", false);
            final double optDouble4 = jSONObject.optDouble("ss", 0.0d);
            final double optDouble5 = jSONObject.optDouble("se", 0.0d);
            final double optDouble6 = jSONObject.optDouble("be", optDouble);
            final double optDouble7 = jSONObject.optDouble("fps", 0.0d);
            p7.m8078().m8117(new Runnable() { // from class: i.y31
                @Override // java.lang.Runnable
                public final void run() {
                    JSInterface.this.lambda$onMediaProgress$41(optInt, optDouble, optDouble2, optBoolean, optBoolean2, optString, optString2, optString3, valueOf, optDouble3, optInt2, optInt3, optBoolean3, optInt4, optBoolean4, optDouble4, optDouble5, optDouble6, optDouble7);
                }
            });
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public void onObjectUrlCreated(String str, long j) {
        try {
            p7.m8078().m8121(new fb(this, str, j, 4));
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public void onPullRefreshScrollState(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("u", "");
            boolean optBoolean = jSONObject.optBoolean("d", false);
            LightningView lightningView = getLightningView();
            if (lightningView != null) {
                lightningView.updatePullRefreshScrollState(optString, optBoolean);
            }
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public void onTranslatedContentChanged() {
        if (this.translatedContentChangePending.compareAndSet(false, true)) {
            p7.m8078().m8117(new v31(this, 1));
        }
    }

    @JavascriptInterface
    public void openStartPageImageUpload() {
        p7.m8078().m8117(new v31(this, 3));
    }

    @JavascriptInterface
    public void openStartPageNews(String str, boolean z) {
        p7.m8078().m8117(new i.j(this, str, z, 6));
    }

    @JavascriptInterface
    public void openStartPageTileUrl(String str) {
        p7.m8078().m8117(new w31(this, str, 3));
    }

    @JavascriptInterface
    public void pageFinished() {
        try {
            p7.m8078().m8117(new v31(this, 0));
        } catch (Throwable unused) {
        }
    }

    public void pageStarted() {
        try {
            this.capturedLinks.clear();
        } catch (Throwable unused) {
        }
        Iterator it = new ArrayList(this.cancelables.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (this.cancelables.remove(entry.getKey(), entry.getValue())) {
                setCancel((WeakReference) entry.getValue());
            }
        }
        fu fuVar = this.cancelables2;
        ArrayList arrayList = fuVar.f5776;
        Lock writeLock = fuVar.f5775.writeLock();
        try {
            writeLock.lock();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            writeLock.unlock();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                setCancel((WeakReference) it2.next());
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = new ArrayList(this.calls.entrySet()).iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                if (this.calls.remove(entry2.getKey(), entry2.getValue())) {
                    arrayList3.add((WeakReference) entry2.getValue());
                }
            }
            this.mExecutorService.execute(new h20(1, arrayList3));
        } catch (Throwable th) {
            writeLock.unlock();
            throw th;
        }
    }

    @JavascriptInterface
    public String prepareWindowOpen(String str, String str2, String str3, boolean z) {
        EWebView webView;
        try {
            LightningView lightningView = getLightningView();
            if (lightningView != null) {
                String topDocumentUrl = getTopDocumentUrl(str, z);
                if (d43.m4567(lightningView.getAppActivity()).m7915(topDocumentUrl) > 0 && (webView = lightningView.getWebView()) != null) {
                    String l = Long.toString(this.popupInfoTokenCounter.incrementAndGet());
                    webView.setPopupInfo(new yw1(l, topDocumentUrl, e10.m5035(str, str2)));
                    return l;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "";
    }

    @JavascriptInterface
    public void refreshStartPageNews() {
        requestStartPageNewsInternal(true, null, null);
    }

    @JavascriptInterface
    public void refreshStartPageNewsForProvider(String str) {
        requestStartPageNewsInternal(true, str, null);
    }

    @JavascriptInterface
    public void refreshStartPageNewsForSettings(String str) {
        requestStartPageNewsInternal(true, null, str);
    }

    @JavascriptInterface
    public boolean reportResourceUrls(String str, int i2, String[] strArr, boolean z) {
        LightningView lightningView = getLightningView();
        return lightningView != null && isResourceTypeHintsEnabled(str) && lightningView.addResourceTypeHints(i2, strArr, z);
    }

    @JavascriptInterface
    public void requestStartPageNews() {
        requestStartPageNewsInternal(false, null, null);
    }

    @JavascriptInterface
    public void requestStartPageNewsForProvider(String str) {
        requestStartPageNewsInternal(false, str, null);
    }

    @JavascriptInterface
    public void requestStartPageNewsForSettings(String str) {
        requestStartPageNewsInternal(false, null, str);
    }

    @JavascriptInterface
    public void requestStartPageNewsPageForSettings(String str) {
        requestStartPageNewsInternal(false, null, str);
    }

    @JavascriptInterface
    public void saveBlobChunk(long j, String str) {
        this.blobExecutor.execute(j, new p(this, j, str, 1));
    }

    @JavascriptInterface
    public void saveBlobEnd(final long j) {
        this.blobExecutor.execute(j, new BlobOperation() { // from class: acr.browser.lightning.view.q
            @Override // acr.browser.lightning.view.JSInterface.BlobOperation
            public final boolean run() {
                boolean lambda$saveBlobEnd$7;
                lambda$saveBlobEnd$7 = JSInterface.this.lambda$saveBlobEnd$7(j);
                return lambda$saveBlobEnd$7;
            }
        });
    }

    @JavascriptInterface
    public void saveBlobError(long j, String str) {
        this.blobExecutor.execute(j, new p(this, j, str, 0));
    }

    @JavascriptInterface
    public void saveBlobStart(long j, String str) {
        this.blobExecutor.execute(j, new p(this, j, str, 2));
    }

    @JavascriptInterface
    public boolean saveStartPageSettings(String str) {
        LightningView lightningView = getLightningView();
        if (lightningView == null || lightningView.getAppActivity() == null) {
            return false;
        }
        p7.m8078().m8122(new xd(this, lightningView.getAppActivity().getApplicationContext(), str, lightningView.getAppActivity().getString(R.string.some_error_occurred_try_again), 19));
        return true;
    }

    @JavascriptInterface
    public String saveStartPageTileEdit(String str, String str2, String str3, boolean z, boolean z2) {
        Activity appActivity;
        Activity appActivity2;
        int i2;
        LightningView lightningView = getLightningView();
        if (lightningView != null && lightningView.getAppActivity() != null) {
            Context applicationContext = lightningView.getAppActivity().getApplicationContext();
            try {
                StartPageShortcutStore.saveTileEdit(applicationContext, str, str2, str3, z, z2);
                return StartPageShortcutStore.getTilesJsonForScript(applicationContext);
            } catch (IllegalArgumentException | JSONException unused) {
                appActivity = lightningView.getAppActivity();
                appActivity2 = lightningView.getAppActivity();
                i2 = R.string.err_invalid_url;
                d43.m4315(appActivity, appActivity2.getString(i2), 1);
                return "";
            } catch (Exception unused2) {
                appActivity = lightningView.getAppActivity();
                appActivity2 = lightningView.getAppActivity();
                i2 = R.string.some_error_occurred_try_again;
                d43.m4315(appActivity, appActivity2.getString(i2), 1);
                return "";
            }
        }
        return "";
    }

    @JavascriptInterface
    public boolean saveStartPageTiles(String str) {
        LightningView lightningView = getLightningView();
        if (lightningView != null && lightningView.getAppActivity() != null) {
            try {
                StartPageShortcutStore.saveTiles(lightningView.getAppActivity().getApplicationContext(), str);
                return true;
            } catch (IllegalArgumentException | JSONException unused) {
                d43.m4315(lightningView.getAppActivity(), lightningView.getAppActivity().getString(R.string.err_invalid_url), 1);
            }
        }
        return false;
    }

    @JavascriptInterface
    public void searchAutoSuggestion(String str) {
        SuggestionsManager.Source source;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Context context = d43.f4112;
            boolean isIncognito = getLightningView().isIncognito();
            ce ceVar = new ce(this, 6);
            if (d43.m4567(context).m7909(isIncognito) == 1) {
                source = SuggestionsManager.Source.GOOGLE;
            } else if (d43.m4567(context).m7909(isIncognito) == 2) {
                source = SuggestionsManager.Source.DUCK;
            } else if (d43.m4567(context).m7909(isIncognito) == 3) {
                source = SuggestionsManager.Source.BAIDU;
            } else if (d43.m4567(context).m7909(isIncognito) == 4) {
                source = SuggestionsManager.Source.YAHOO;
            } else if (d43.m4567(context).m7909(isIncognito) == 5) {
                source = SuggestionsManager.Source.YAHOO_JAPAN;
            } else if (d43.m4567(context).m7909(isIncognito) == 6) {
                source = SuggestionsManager.Source.AOL;
            } else if (d43.m4567(context).m7909(isIncognito) != 7) {
                return;
            } else {
                source = SuggestionsManager.Source.BRAVE;
            }
            SuggestionsManager.getNetworkSuggestionsTextOnly(str, context, source, d43.m4567(context).f11258, ceVar);
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public boolean selectStartPageTileIcon(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        p7.m8078().m8117(new w31(this, str, 2));
        return true;
    }

    public void setBlobDownloadListener(long j, IBlobDownloadListener iBlobDownloadListener) {
        Map<Long, IBlobDownloadListener> map = this.mIBlobDownloadListeners;
        Long valueOf = Long.valueOf(j);
        if (iBlobDownloadListener == null) {
            map.remove(valueOf);
        } else {
            map.put(valueOf, iBlobDownloadListener);
        }
    }

    @JavascriptInterface
    public void setBooleanData(String str, boolean z) {
        try {
            getLightningView().getLightningWebClient().setJavascriptBooleanData(str, z);
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public void setPageAcceptLanguage(String str) {
        LightningView lightningView;
        if (this.destroyed || (lightningView = getLightningView()) == null || lightningView.getLightningWebClient() == null) {
            return;
        }
        lightningView.getLightningWebClient().setPageAcceptLanguage(str);
    }

    @JavascriptInterface
    public void shareStartPageNews(String str, String str2) {
        p7.m8078().m8117(new z31(this, str, str2, 0));
    }

    @Override // i.p80
    public void showAddDialog(DownloadInfo downloadInfo, List<ThreadInfo> list, String str, boolean z) {
        rz0.m9024(getLightningView().getAppActivity(), downloadInfo.getUri(), downloadInfo.getReferer(), getLightningView().getUserAgentString(), d43.m4567(getLightningView().getAppActivity()).f11258, str, false);
    }

    @JavascriptInterface
    public void showHtml(String str, String str2, String str3, boolean z) {
        JSInterface jSInterface;
        try {
            try {
                if (d43.m4749(str3) || str3.equalsIgnoreCase("null")) {
                    jSInterface = this;
                    if (jSInterface.getLightningView() != null) {
                        d43.m4315(jSInterface.getLightningView().getAppActivity(), jSInterface.getLightningView().getAppActivity().getString(R.string.err_no_page_source), 1);
                    }
                } else {
                    jSInterface = this;
                    p7.m8078().m8117(new x31(jSInterface, str3, z, str2, str));
                }
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                th2.printStackTrace();
                d43.m4243(jSInterface.getLightningView().getAppActivity(), th2);
            }
        } catch (Throwable th3) {
            th = th3;
            jSInterface = this;
        }
    }

    @JavascriptInterface
    public void showHtmlMulti(String str, String str2, String str3, String str4) {
        try {
            if (d43.m4539(str, str2, d43.m4429(str4), false) && d43.m4720(false)) {
                p7.m8078().m8117(new v31(this, 5));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void showPreview(String str, String str2, String str3) {
        boolean z;
        ox0 m4567 = d43.m4567(d43.f4112);
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            if (m4679.getPreviewOpenAllowed() == 1) {
                z = true;
            } else if (m4679.getPreviewOpenAllowed() == 0) {
                z = false;
            }
            if (z) {
                return;
            }
            p7.m8078().m8117(new z31(this, str2, str3, 1));
            return;
        }
        z = m4567.f11284;
        if (z) {
        }
    }

    @JavascriptInterface
    public void showStartPageNewsMenu(String str) {
        p7.m8078().m8117(new w31(this, str, 4));
    }

    @JavascriptInterface
    public void showStartPageNewsPreview(String str) {
        p7.m8078().m8117(new w31(this, str, 1));
    }

    @JavascriptInterface
    public void startVoiceSearch() {
        p7.m8078().m8117(new v31(this, 2));
    }
}
