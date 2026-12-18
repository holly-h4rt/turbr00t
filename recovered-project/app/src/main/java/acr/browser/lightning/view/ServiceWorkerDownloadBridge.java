package acr.browser.lightning.view;

import acr.browser.lightning.view.ServiceWorkerDownloadBridge;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Base64;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ServiceWorkerController;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.firebase.messaging.Constants;
import i.bc2;
import i.bd3;
import i.da3;
import i.ed1;
import i.fd1;
import i.ga3;
import i.jk;
import i.jq0;
import i.m31;
import i.pd2;
import i.qd2;
import i.r41;
import i.rd2;
import i.rz0;
import i.vk0;
import i.vs1;
import i.x12;
import i.x93;
import i.zw1;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;
import java.util.function.IntConsumer;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ServiceWorkerDownloadBridge {
    static final int CHUNK_BYTES = 32768;
    private static final int MAX_CHUNK_HEADER = 512;
    static final int MAX_ENCODED_CHUNK = 43692;
    private static final int MAX_OPEN_DOWNLOADS = 4;
    static final long PREPARE_TIMEOUT_MS = 8000;
    private final String commandName;
    private DirectContext contextOwner;
    private final ArrayList<DirectContext> contexts;
    private boolean controlled;
    private boolean destroyed;
    private String document;
    private final Map<String, Prepared> downloads;
    private final String objectName;
    private String origin;
    private bc2 script;
    private final WebView webView;
    static final String PROBE_HEADER = "X-IDM-SW-" + UUID.randomUUID().toString().replace("-", "");
    private static final String CONTEXT_PATH = "/__idm_worker_context_" + UUID.randomUUID() + "/";
    private static final Map<String, byte[]> CONTEXT_PAGES = new ConcurrentHashMap();
    private static final pd2 NETWORK_GATE = new pd2() { // from class: acr.browser.lightning.view.ServiceWorkerDownloadBridge.1
        @Override // i.pd2
        public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
            return ServiceWorkerDownloadBridge.interceptProbe(webResourceRequest);
        }
    };
    private final boolean binaryMessages = bd3.m3759("WEB_MESSAGE_ARRAY_BUFFER");
    private final Handler main = new Handler(Looper.getMainLooper());

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.ServiceWorkerDownloadBridge$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends pd2 {
        @Override // i.pd2
        public WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
            return ServiceWorkerDownloadBridge.interceptProbe(webResourceRequest);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface Callback {
        void onResult(Prepared prepared);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Chunk {
        final byte[] bytes;
        final String data;
        final boolean end;
        final int offset;

        public Chunk(String str, boolean z) {
            this.data = str;
            this.end = z;
            this.bytes = null;
            this.offset = 0;
        }

        public Chunk(byte[] bArr, int i2) {
            this.bytes = bArr;
            this.offset = i2;
            this.data = null;
            this.end = false;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class DirectContext {
        String bootstrapUrl;
        ServiceWorkerDownloadBridge bridge;
        Callback callback;
        boolean closed;
        final long deadline;
        final String disposition;
        final long length;
        String lookupDocument;
        final String mime;
        boolean movedToScope;
        boolean preparing;
        final String url;
        WebView view;
        final String id = UUID.randomUUID().toString();
        final Runnable timeout = new f(this, 5);

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.view.ServiceWorkerDownloadBridge$DirectContext$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 extends WebViewClient {
            public AnonymousClass1() {
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                DirectContext directContext = DirectContext.this;
                if (directContext.closed || directContext.preparing || !str.equals(directContext.bootstrapUrl) || DirectContext.this.bridge.document == null || DirectContext.this.bridge.document.equals(DirectContext.this.lookupDocument)) {
                    return;
                }
                DirectContext directContext2 = DirectContext.this;
                directContext2.lookupDocument = directContext2.bridge.document;
                try {
                    JSONObject put = new JSONObject().put("operation", "scope").put("id", DirectContext.this.id).put("document", DirectContext.this.lookupDocument).put("url", DirectContext.this.url);
                    DirectContext.this.view.evaluateJavascript("window[" + JSONObject.quote(DirectContext.this.bridge.commandName) + "]&&window[" + JSONObject.quote(DirectContext.this.bridge.commandName) + "](" + put + ")", null);
                } catch (RuntimeException | JSONException unused) {
                    DirectContext.this.close();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str, String str2) {
                DirectContext.this.close();
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                DirectContext.this.close();
                return true;
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                WebResourceResponse interceptProbe = ServiceWorkerDownloadBridge.interceptProbe(webResourceRequest);
                return interceptProbe == null ? ServiceWorkerDownloadBridge.m2064() : interceptProbe;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return !str.equals(DirectContext.this.bootstrapUrl);
            }
        }

        public DirectContext(String str, String str2, String str3, long j, long j2, Callback callback) {
            this.url = str;
            this.mime = str2;
            this.disposition = str3;
            this.length = j;
            this.deadline = j2;
            this.callback = callback;
        }

        public /* synthetic */ void lambda$onScope$1(Prepared prepared) {
            if (this.closed) {
                if (prepared != null) {
                    prepared.close();
                }
            } else {
                ServiceWorkerDownloadBridge.this.main.removeCallbacks(this.timeout);
                Callback callback = this.callback;
                this.callback = null;
                if (prepared == null) {
                    close();
                }
                callback.onResult(prepared);
            }
        }

        public /* synthetic */ void lambda$start$0(String str, String str2, String str3, String str4, long j) {
            close();
        }

        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            ServiceWorkerDownloadBridge.this.main.removeCallbacks(this.timeout);
            ServiceWorkerDownloadBridge.this.contexts.remove(this);
            if (this.bootstrapUrl != null) {
                ServiceWorkerDownloadBridge.CONTEXT_PAGES.remove(this.bootstrapUrl);
            }
            ServiceWorkerDownloadBridge serviceWorkerDownloadBridge = this.bridge;
            if (serviceWorkerDownloadBridge != null) {
                serviceWorkerDownloadBridge.contextOwner = null;
                this.bridge.destroy();
            }
            WebView webView = this.view;
            if (webView != null) {
                webView.stopLoading();
                this.view.destroy();
            }
            Callback callback = this.callback;
            this.callback = null;
            if (callback != null) {
                callback.onResult(null);
            }
        }

        public void loadDocument(String str) {
            if (this.bootstrapUrl != null) {
                ServiceWorkerDownloadBridge.CONTEXT_PAGES.remove(this.bootstrapUrl);
            }
            StringBuilder m10436 = zw1.m10436(str);
            m10436.append(str.endsWith("/") ? ServiceWorkerDownloadBridge.CONTEXT_PATH.substring(1) : ServiceWorkerDownloadBridge.CONTEXT_PATH);
            m10436.append(this.id);
            this.bootstrapUrl = m10436.toString();
            ServiceWorkerDownloadBridge.CONTEXT_PAGES.put(this.bootstrapUrl, vs1.m9757(new StringBuilder("<!doctype html><meta name=\"idm-worker-context\" content=\""), this.id, "\"><title>1DM download</title>").getBytes(StandardCharsets.UTF_8));
            this.lookupDocument = null;
            this.view.loadUrl(this.bootstrapUrl);
        }

        public void onScope(String str) {
            if (this.closed || this.preparing || !this.bridge.document.equals(this.lookupDocument)) {
                return;
            }
            if (!str.isEmpty() && this.url.startsWith(str) && ServiceWorkerDownloadBridge.originOf(Uri.parse(this.url)).equals(ServiceWorkerDownloadBridge.originOf(Uri.parse(str)))) {
                if (this.bootstrapUrl.startsWith(str)) {
                    if (this.bridge.controlled) {
                        this.preparing = true;
                        this.bridge.prepare(this.url, this.mime, this.disposition, this.length, new d(this, 3));
                        return;
                    }
                } else if (!this.movedToScope) {
                    this.movedToScope = true;
                    loadDocument(str);
                    return;
                }
            }
            close();
        }

        public void start() {
            ServiceWorkerDownloadBridge.this.main.postDelayed(this.timeout, Math.max(0L, this.deadline - SystemClock.elapsedRealtime()));
            try {
                WebView webView = new WebView(ServiceWorkerDownloadBridge.this.webView.getContext());
                this.view = webView;
                WebSettings settings = webView.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setUserAgentString(ServiceWorkerDownloadBridge.this.webView.getSettings().getUserAgentString());
                settings.setCacheMode(2);
                settings.setAllowFileAccess(false);
                settings.setAllowContentAccess(false);
                CookieManager.getInstance().setAcceptThirdPartyCookies(this.view, CookieManager.getInstance().acceptThirdPartyCookies(ServiceWorkerDownloadBridge.this.webView));
                ServiceWorkerDownloadBridge install = ServiceWorkerDownloadBridge.install(this.view);
                this.bridge = install;
                if (install == null) {
                    close();
                } else {
                    install.contextOwner = this;
                    this.view.setDownloadListener(new DownloadListener() { // from class: acr.browser.lightning.view.d0
                        @Override // android.webkit.DownloadListener
                        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                            ServiceWorkerDownloadBridge.DirectContext.this.lambda$start$0(str, str2, str3, str4, j);
                        }
                    });
                    this.view.setWebViewClient(new WebViewClient() { // from class: acr.browser.lightning.view.ServiceWorkerDownloadBridge.DirectContext.1
                        public AnonymousClass1() {
                        }

                        @Override // android.webkit.WebViewClient
                        public void onPageFinished(WebView webView2, String str) {
                            DirectContext directContext = DirectContext.this;
                            if (directContext.closed || directContext.preparing || !str.equals(directContext.bootstrapUrl) || DirectContext.this.bridge.document == null || DirectContext.this.bridge.document.equals(DirectContext.this.lookupDocument)) {
                                return;
                            }
                            DirectContext directContext2 = DirectContext.this;
                            directContext2.lookupDocument = directContext2.bridge.document;
                            try {
                                JSONObject put = new JSONObject().put("operation", "scope").put("id", DirectContext.this.id).put("document", DirectContext.this.lookupDocument).put("url", DirectContext.this.url);
                                DirectContext.this.view.evaluateJavascript("window[" + JSONObject.quote(DirectContext.this.bridge.commandName) + "]&&window[" + JSONObject.quote(DirectContext.this.bridge.commandName) + "](" + put + ")", null);
                            } catch (RuntimeException | JSONException unused) {
                                DirectContext.this.close();
                            }
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedError(WebView webView2, int i2, String str, String str2) {
                            DirectContext.this.close();
                        }

                        @Override // android.webkit.WebViewClient
                        public boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                            DirectContext.this.close();
                            return true;
                        }

                        @Override // android.webkit.WebViewClient
                        public WebResourceResponse shouldInterceptRequest(WebView webView2, WebResourceRequest webResourceRequest) {
                            WebResourceResponse interceptProbe = ServiceWorkerDownloadBridge.interceptProbe(webResourceRequest);
                            return interceptProbe == null ? ServiceWorkerDownloadBridge.m2064() : interceptProbe;
                        }

                        @Override // android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                            return !str.equals(DirectContext.this.bootstrapUrl);
                        }
                    });
                    loadDocument(Uri.parse(this.url).buildUpon().encodedPath("/").clearQuery().fragment(null).build().toString());
                }
            } catch (RuntimeException unused) {
                close();
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class Prepared implements Closeable {
        private volatile int awaitingSequence;
        private Callback callback;
        private final ArrayBlockingQueue<Chunk> chunks;
        private final AtomicBoolean closed;
        private final long deadline;
        private final String disposition;
        private final String document;
        private final long expectedLength;
        private final String id;
        private final String mime;
        private long responseLength;
        private final AtomicBoolean started;
        private final Runnable timeout;
        private final String url;
        private final AtomicBoolean waiting;

        private Prepared(String str, String str2, String str3, long j, String str4, long j2, Callback callback) {
            this.id = UUID.randomUUID().toString();
            this.chunks = new ArrayBlockingQueue<>(1);
            this.closed = new AtomicBoolean();
            this.started = new AtomicBoolean();
            this.waiting = new AtomicBoolean();
            this.awaitingSequence = -1;
            this.responseLength = -1L;
            this.timeout = new rd2(this, 2);
            this.url = str;
            this.mime = str2;
            this.disposition = str3;
            this.expectedLength = j;
            this.document = str4;
            this.deadline = j2;
            this.callback = callback;
        }

        public /* synthetic */ Prepared(ServiceWorkerDownloadBridge serviceWorkerDownloadBridge, String str, String str2, String str3, long j, String str4, long j2, Callback callback, int i2) {
            this(str, str2, str3, j, str4, j2, callback);
        }

        public /* synthetic */ void lambda$close$2() {
            ServiceWorkerDownloadBridge.this.main.removeCallbacks(this.timeout);
            ServiceWorkerDownloadBridge.this.downloads.remove(this.id);
            ServiceWorkerDownloadBridge.this.command(this, "release", -1);
            Callback callback = this.callback;
            if (callback != null) {
                this.callback = null;
                callback.onResult(null);
            }
            if (ServiceWorkerDownloadBridge.this.contextOwner != null) {
                ServiceWorkerDownloadBridge.this.contextOwner.close();
            }
        }

        public static /* synthetic */ void lambda$writeTo$0(int i2) {
        }

        public /* synthetic */ void lambda$writeTo$1() {
            if (this.closed.get()) {
                return;
            }
            ServiceWorkerDownloadBridge.this.command(this, "pull", this.awaitingSequence);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed.compareAndSet(false, true)) {
                this.chunks.clear();
                rd2 rd2Var = new rd2(this, 1);
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    rd2Var.run();
                } else {
                    ServiceWorkerDownloadBridge.this.main.post(rd2Var);
                }
            }
        }

        public long getContentLength() {
            return this.responseLength;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.function.IntConsumer, java.lang.Object] */
        public long writeTo(OutputStream outputStream, BooleanSupplier booleanSupplier) {
            return writeTo(outputStream, booleanSupplier, new Object());
        }

        public long writeTo(OutputStream outputStream, BooleanSupplier booleanSupplier, IntConsumer intConsumer) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                jk.m6318("Stream I/O on Main");
                return 0L;
            }
            if (!this.started.compareAndSet(false, true)) {
                vk0.m9708("Browser download already started");
                return 0L;
            }
            int i2 = 0;
            long j = 0;
            while (!this.closed.get() && !booleanSupplier.getAsBoolean()) {
                try {
                    try {
                        int i3 = i2 + 1;
                        this.awaitingSequence = i2;
                        this.waiting.set(true);
                        ServiceWorkerDownloadBridge.this.main.post(new rd2(this, 0));
                        long elapsedRealtime = SystemClock.elapsedRealtime() + 30000;
                        Chunk chunk = null;
                        while (chunk == null && !this.closed.get() && !booleanSupplier.getAsBoolean() && SystemClock.elapsedRealtime() < elapsedRealtime) {
                            chunk = this.chunks.poll(250L, TimeUnit.MILLISECONDS);
                        }
                        if (this.closed.get() || booleanSupplier.getAsBoolean()) {
                            break;
                        }
                        if (chunk == null) {
                            throw new IOException("Browser download timed out");
                        }
                        if (chunk.end) {
                            long j2 = this.responseLength;
                            if (j2 < 0 || j == j2) {
                                long j3 = this.expectedLength;
                                if (j3 <= 0 || j == j3) {
                                    close();
                                    return j;
                                }
                            }
                            throw new IOException("Browser download ended before the complete file arrived");
                        }
                        byte[] bArr = chunk.bytes;
                        if (bArr == null) {
                            try {
                                bArr = Base64.decode(chunk.data, 2);
                            } catch (IllegalArgumentException e) {
                                throw new IOException("Invalid browser download chunk", e);
                            }
                        }
                        int length = bArr.length;
                        int i4 = chunk.offset;
                        int i5 = length - i4;
                        if (i5 != 0 && i5 <= ServiceWorkerDownloadBridge.CHUNK_BYTES) {
                            long j4 = this.responseLength;
                            if (j4 < 0 || i5 <= j4 - j) {
                                long j5 = this.expectedLength;
                                if (j5 <= 0 || i5 <= j5 - j) {
                                    outputStream.write(bArr, i4, i5);
                                    j += i5;
                                    intConsumer.accept(i5);
                                    i2 = i3;
                                }
                            }
                        }
                        throw new IOException("Invalid browser download length");
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException("Browser download was interrupted");
                    }
                } catch (Throwable th) {
                    close();
                    throw th;
                }
            }
            throw new InterruptedIOException("Browser download was cancelled or its page closed");
        }
    }

    private ServiceWorkerDownloadBridge(WebView webView) {
        String str = "__idmWorker_" + UUID.randomUUID().toString().replace("-", "");
        this.objectName = str;
        this.commandName = vs1.m9737(str, "Command");
        this.downloads = new HashMap();
        this.contexts = new ArrayList<>();
        this.webView = webView;
    }

    private static WebResourceResponse blockedProbe() {
        return new WebResourceResponse("text/plain", "UTF-8", 418, "Browser download probe", Collections.singletonMap("Cache-Control", "no-store"), new ByteArrayInputStream(new byte[0]));
    }

    private void cancelDocument() {
        Iterator it = new ArrayList(this.downloads.values()).iterator();
        while (it.hasNext()) {
            ((Prepared) it.next()).close();
        }
        Iterator it2 = new ArrayList(this.contexts).iterator();
        while (it2.hasNext()) {
            ((DirectContext) it2.next()).close();
        }
    }

    public void command(Prepared prepared, String str, int i2) {
        if (this.destroyed) {
            return;
        }
        try {
            JSONObject put = new JSONObject().put("operation", str).put("id", prepared.id).put("document", prepared.document).put("sequence", i2);
            if ("prepare".equals(str)) {
                put.put("url", prepared.url).put("header", PROBE_HEADER).put("binary", this.binaryMessages);
            }
            this.webView.evaluateJavascript("window[" + JSONObject.quote(this.commandName) + "]&&window[" + JSONObject.quote(this.commandName) + "](" + put + ")", null);
        } catch (RuntimeException | JSONException unused) {
            if ("release".equals(str)) {
                return;
            }
            prepared.close();
        }
    }

    public static ServiceWorkerDownloadBridge install(WebView webView) {
        if (!bd3.m3759("SERVICE_WORKER_BASIC_USAGE") || !bd3.m3759("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST") || !bd3.m3759("WEB_MESSAGE_LISTENER") || !bd3.m3759("DOCUMENT_START_SCRIPT")) {
            return null;
        }
        ServiceWorkerDownloadBridge serviceWorkerDownloadBridge = new ServiceWorkerDownloadBridge(webView);
        try {
            try {
                String m8955 = rz0.m8955(webView.getContext(), "service_worker_download.js");
                if (m8955 == null || m8955.isEmpty()) {
                    return null;
                }
                fd1 fd1Var = qd2.f12262;
                pd2 pd2Var = NETWORK_GATE;
                fd1Var.getClass();
                ga3.f6058.getClass();
                ServiceWorkerController serviceWorkerController = (ServiceWorkerController) fd1Var.f5530;
                if (pd2Var == null) {
                    if (serviceWorkerController == null) {
                        fd1Var.f5530 = ServiceWorkerController.getInstance();
                    }
                    ((ServiceWorkerController) fd1Var.f5530).setServiceWorkerClient(null);
                } else {
                    if (serviceWorkerController == null) {
                        fd1Var.f5530 = ServiceWorkerController.getInstance();
                    }
                    ((ServiceWorkerController) fd1Var.f5530).setServiceWorkerClient(new jq0(pd2Var));
                }
                da3.m4804(webView, serviceWorkerDownloadBridge.objectName, Collections.singleton("*"), new x12(5, webView, serviceWorkerDownloadBridge));
                serviceWorkerDownloadBridge.script = da3.m4805(webView, m8955.replace("__IDM_MESSAGE_OBJECT__", JSONObject.quote(serviceWorkerDownloadBridge.objectName)).replace("__IDM_COMMAND_OBJECT__", JSONObject.quote(serviceWorkerDownloadBridge.commandName)), Collections.singleton("*"));
                return serviceWorkerDownloadBridge;
            } catch (RuntimeException unused) {
                return null;
            }
        } catch (RuntimeException unused2) {
            serviceWorkerDownloadBridge.destroy();
            return null;
        }
    }

    public static WebResourceResponse interceptProbe(WebResourceRequest webResourceRequest) {
        String uri = webResourceRequest.getUrl().toString();
        if (!uri.contains(CONTEXT_PATH)) {
            Iterator<String> it = webResourceRequest.getRequestHeaders().keySet().iterator();
            while (it.hasNext()) {
                if (PROBE_HEADER.equalsIgnoreCase(it.next())) {
                }
            }
            return null;
        }
        byte[] bArr = CONTEXT_PAGES.get(uri);
        if (bArr != null) {
            return new WebResourceResponse("text/html", "UTF-8", m31.DEFAULT_DRAG_ANIMATION_DURATION, "OK", Collections.singletonMap("Cache-Control", "no-store"), new ByteArrayInputStream(bArr));
        }
        return blockedProbe();
    }

    public static void lambda$install$0(WebView webView, ServiceWorkerDownloadBridge serviceWorkerDownloadBridge, WebView webView2, x93 x93Var, Uri uri, boolean z, r41 r41Var) {
        if (webView2 == webView && z && !serviceWorkerDownloadBridge.destroyed) {
            int i2 = x93Var.f16155;
            if (i2 == 0) {
                x93Var.m9906(0);
                serviceWorkerDownloadBridge.receive(x93Var.f16154, uri);
            } else if (serviceWorkerDownloadBridge.binaryMessages && i2 == 1) {
                x93Var.m9906(1);
                byte[] bArr = x93Var.f16153;
                Objects.requireNonNull(bArr);
                serviceWorkerDownloadBridge.receive(bArr, uri);
            }
        }
    }

    public static String originOf(Uri uri) {
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (host == null || !(("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && uri.getUserInfo() == null)) {
            return null;
        }
        int port = uri.getPort();
        if (port == -1) {
            port = "https".equalsIgnoreCase(scheme) ? 443 : 80;
        }
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.ROOT;
        sb.append(scheme.toLowerCase(locale));
        sb.append("://");
        sb.append(host.toLowerCase(locale));
        sb.append(":");
        sb.append(port);
        return sb.toString();
    }

    private void prepareInContext(String str, String str2, String str3, long j, long j2, Callback callback) {
        if (!this.destroyed && this.contextOwner == null && SystemClock.elapsedRealtime() < j2) {
            if (this.contexts.size() + this.downloads.size() < 4) {
                DirectContext directContext = new DirectContext(str, str2, str3, j, j2, callback);
                this.contexts.add(directContext);
                directContext.start();
                return;
            }
        }
        callback.onResult(null);
    }

    private void receive(String str, Uri uri) {
        if (str == null || str.length() > 45740) {
            return;
        }
        try {
            receive(new JSONObject(str), uri, null);
        } catch (JSONException unused) {
        }
    }

    private void receive(JSONObject jSONObject, Uri uri, Chunk chunk) {
        DirectContext directContext;
        String originOf = originOf(uri);
        if (originOf != null) {
            String optString = jSONObject.optString("kind");
            String optString2 = jSONObject.optString("document");
            if (optString2.isEmpty() || optString2.length() > 128) {
                return;
            }
            boolean equals = "hello".equals(optString);
            String str = this.document;
            if (equals) {
                if (!optString2.equals(str) || !originOf.equals(this.origin)) {
                    cancelDocument();
                }
                this.document = optString2;
                this.origin = originOf;
                this.controlled = jSONObject.optBoolean("controlled");
                return;
            }
            if (optString2.equals(str) && originOf.equals(this.origin)) {
                if ("scope".equals(optString) && (directContext = this.contextOwner) != null && directContext.id.equals(jSONObject.optString("id"))) {
                    this.contextOwner.onScope(jSONObject.optString("scope"));
                    return;
                }
                if ("gone".equals(optString)) {
                    cancelDocument();
                    this.document = null;
                    this.controlled = false;
                    return;
                }
                Prepared prepared = this.downloads.get(jSONObject.optString("id"));
                if (prepared == null || prepared.closed.get() || !optString2.equals(prepared.document)) {
                    return;
                }
                if (!"ready".equals(optString) || prepared.callback == null) {
                    if ("context".equals(optString) && prepared.callback != null && this.contextOwner == null) {
                        Callback callback = prepared.callback;
                        prepared.callback = null;
                        prepared.close();
                        prepareInContext(prepared.url, prepared.mime, prepared.disposition, prepared.expectedLength, prepared.deadline, callback);
                        return;
                    }
                    if (!"fallback".equals(optString) && !Constants.IPC_BUNDLE_KEY_SEND_ERROR.equals(optString) && !"context".equals(optString)) {
                        if (!"chunk".equals(optString) || prepared.callback != null) {
                            return;
                        }
                        Object opt = jSONObject.opt("sequence");
                        if ((opt instanceof Number) && ((Number) opt).doubleValue() == prepared.awaitingSequence && prepared.waiting.compareAndSet(true, false)) {
                            if (chunk == null) {
                                String optString3 = jSONObject.optString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                                boolean optBoolean = jSONObject.optBoolean("end");
                                if (optString3.length() <= MAX_ENCODED_CHUNK && (!optBoolean || optString3.isEmpty())) {
                                    chunk = new Chunk(optString3, optBoolean);
                                }
                            }
                            if (prepared.chunks.offer(chunk)) {
                                return;
                            }
                        }
                    }
                } else if (prepared.url.equals(jSONObject.optString("url")) && jSONObject.optInt("status") == 200 && !jSONObject.optBoolean("redirected", true) && sameHeader(prepared.mime, jSONObject.optString("mime"), true) && sameHeader(prepared.disposition, jSONObject.optString("disposition"), false) && (prepared.expectedLength <= 0 || prepared.expectedLength == jSONObject.optLong("length", -1L))) {
                    prepared.responseLength = jSONObject.optLong("length", -1L);
                    this.main.removeCallbacks(prepared.timeout);
                    Callback callback2 = prepared.callback;
                    prepared.callback = null;
                    callback2.onResult(prepared);
                    return;
                }
                prepared.close();
            }
        }
    }

    private void receive(byte[] bArr, Uri uri) {
        int length;
        int i2;
        if (bArr == null || (length = bArr.length) < 5 || length > 33284 || (i2 = ByteBuffer.wrap(bArr).getInt()) <= 0 || i2 > 512 || i2 >= length - 4) {
            return;
        }
        int i3 = i2 + 4;
        if (length - i3 <= CHUNK_BYTES) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr, 4, i2, StandardCharsets.UTF_8));
                if (!"chunk".equals(jSONObject.optString("kind")) || jSONObject.optBoolean("end") || jSONObject.has(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                    return;
                }
                receive(jSONObject, uri, new Chunk(bArr, i3));
            } catch (JSONException unused) {
            }
        }
    }

    private static boolean sameHeader(String str, String str2, boolean z) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return z ? str.split(";", 2)[0].trim().equalsIgnoreCase(str2.split(";", 2)[0].trim()) : str.equals(str2);
    }

    /* renamed from: ۦۖۙ */
    public static /* bridge */ /* synthetic */ WebResourceResponse m2064() {
        return blockedProbe();
    }

    public void destroy() {
        if (this.destroyed) {
            return;
        }
        cancelDocument();
        this.destroyed = true;
        this.document = null;
        this.controlled = false;
        bc2 bc2Var = this.script;
        if (bc2Var != null) {
            ((ScriptHandlerBoundaryInterface) ((ed1) bc2Var).f4996).remove();
        }
        da3.m4803(this.webView, this.objectName);
    }

    public void prepare(String str, String str2, String str3, long j, Callback callback) {
        String originOf = originOf(Uri.parse(str));
        if (!this.destroyed && originOf != null) {
            if (this.contexts.size() + this.downloads.size() < 4) {
                long elapsedRealtime = SystemClock.elapsedRealtime() + PREPARE_TIMEOUT_MS;
                if (this.document == null || !originOf.equals(this.origin)) {
                    prepareInContext(str, str2, str3, j, elapsedRealtime, callback);
                    return;
                }
                Prepared prepared = new Prepared(this, str, str2, str3, j, this.document, elapsedRealtime, callback, 0);
                this.downloads.put(prepared.id, prepared);
                this.main.postDelayed(prepared.timeout, PREPARE_TIMEOUT_MS);
                command(prepared, "prepare", -1);
                return;
            }
        }
        callback.onResult(null);
    }
}
