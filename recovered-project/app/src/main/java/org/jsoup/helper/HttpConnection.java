package org.jsoup.helper;

import acr.browser.lightning.view.LightningView;
import com.google.firebase.messaging.Constants;
import i.f30;
import i.hb1;
import i.jk;
import i.ob;
import i.t80;
import i.tx2;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UncheckedIOException;
import java.lang.reflect.Constructor;
import java.net.CookieManager;
import java.net.CookieStore;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import org.jsoup.Connection;
import org.jsoup.HttpStatusException;
import org.jsoup.Progress;
import org.jsoup.UnsupportedMimeTypeException;
import org.jsoup.internal.ControllableInputStream;
import org.jsoup.internal.SharedConstants;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.parser.CharacterReader;
import org.jsoup.parser.Parser;
import org.jsoup.parser.StreamParser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class HttpConnection implements Connection {
    public static final String CONTENT_ENCODING = "Content-Encoding";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String DEFAULT_UA = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Safari/537.36";
    public static final String FORM_URL_ENCODED = "application/x-www-form-urlencoded";
    public static final String MULTIPART_FORM_DATA = "multipart/form-data";

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Charset f18387 = Charset.forName("ISO-8859-1");

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Connection.Response f18388;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Request f18389;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class KeyVal implements Connection.KeyVal {

        /* renamed from: ۦۖۢ, reason: contains not printable characters */
        public String f18390;

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public String f18391;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public String f18392;

        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        public InputStream f18393;

        public KeyVal(String str, String str2) {
            Validate.notEmptyParam(str, "key");
            Validate.notNullParam(str2, "value");
            this.f18392 = str;
            this.f18391 = str2;
        }

        public static KeyVal create(String str, String str2) {
            return new KeyVal(str, str2);
        }

        public static KeyVal create(String str, String str2, InputStream inputStream) {
            return new KeyVal(str, str2).inputStream(inputStream);
        }

        @Override // org.jsoup.Connection.KeyVal
        public String contentType() {
            return this.f18390;
        }

        @Override // org.jsoup.Connection.KeyVal
        public Connection.KeyVal contentType(String str) {
            HttpConnection.m11029(str);
            this.f18390 = str;
            return this;
        }

        @Override // org.jsoup.Connection.KeyVal
        public boolean hasInputStream() {
            return this.f18393 != null;
        }

        @Override // org.jsoup.Connection.KeyVal
        public InputStream inputStream() {
            return this.f18393;
        }

        @Override // org.jsoup.Connection.KeyVal
        public KeyVal inputStream(InputStream inputStream) {
            Validate.notNullParam(inputStream, "inputStream");
            this.f18393 = inputStream;
            return this;
        }

        @Override // org.jsoup.Connection.KeyVal
        public String key() {
            return this.f18392;
        }

        @Override // org.jsoup.Connection.KeyVal
        public KeyVal key(String str) {
            Validate.notEmptyParam(str, "key");
            this.f18392 = str;
            return this;
        }

        public String toString() {
            return this.f18392 + "=" + this.f18391;
        }

        @Override // org.jsoup.Connection.KeyVal
        public String value() {
            return this.f18391;
        }

        @Override // org.jsoup.Connection.KeyVal
        public KeyVal value(String str) {
            Validate.notNullParam(str, "value");
            this.f18391 = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class Request extends c implements Connection.Request {

        /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
        public String f18394;

        /* renamed from: ۦۖۖ, reason: contains not printable characters */
        public SSLSocketFactory f18395;

        /* renamed from: ۦۖۗ, reason: contains not printable characters */
        public SSLContext f18396;

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public boolean f18397;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public boolean f18398;

        /* renamed from: ۦۖۚ, reason: contains not printable characters */
        public Object f18399;

        /* renamed from: ۦۖۛ, reason: contains not printable characters */
        public String f18400;

        /* renamed from: ۦۖۜ, reason: contains not printable characters */
        public boolean f18401;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public Parser f18402;

        /* renamed from: ۦۖۡ, reason: contains not printable characters */
        public Proxy f18403;

        /* renamed from: ۦۖۤ, reason: contains not printable characters */
        public boolean f18404;

        /* renamed from: ۦۖۥ, reason: contains not printable characters */
        public final ArrayList f18405;

        /* renamed from: ۦۖۦ, reason: contains not printable characters */
        public int f18406;

        /* renamed from: ۦۖۧ, reason: contains not printable characters */
        public int f18407;

        /* renamed from: ۦۗۡ, reason: contains not printable characters */
        public final ReentrantLock f18408;

        /* renamed from: ۦۗۤ, reason: contains not printable characters */
        public Progress f18409;

        /* renamed from: ۦۗ۫, reason: contains not printable characters */
        public CookieManager f18410;

        /* renamed from: ۦۗ۬, reason: contains not printable characters */
        public RequestAuthenticator f18411;

        static {
            System.setProperty("sun.net.http.allowRestrictedHeaders", "true");
        }

        public Request() {
            this.f18399 = null;
            this.f18397 = false;
            this.f18398 = false;
            this.f18401 = false;
            this.f18394 = DataUtil.f18384;
            this.f18408 = new ReentrantLock();
            this.f18406 = 30000;
            this.f18407 = 2097152;
            this.f18404 = true;
            this.f18405 = new ArrayList();
            this.f18447 = Connection.Method.GET;
            addHeader("Accept-Encoding", "gzip");
            addHeader("User-Agent", HttpConnection.DEFAULT_UA);
            this.f18402 = Parser.htmlParser();
            this.f18410 = new CookieManager();
        }

        public Request(Request request) {
            this.f18448 = c.f18445;
            this.f18447 = Connection.Method.GET;
            this.f18448 = request.f18448;
            this.f18447 = request.f18447;
            this.f18449 = new LinkedHashMap();
            for (Map.Entry entry : request.f18449.entrySet()) {
                this.f18449.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f18446 = linkedHashMap;
            linkedHashMap.putAll(request.f18446);
            this.f18399 = null;
            this.f18397 = false;
            this.f18398 = false;
            this.f18401 = false;
            this.f18394 = DataUtil.f18384;
            this.f18408 = new ReentrantLock();
            this.f18403 = request.f18403;
            this.f18394 = request.f18394;
            this.f18406 = request.f18406;
            this.f18407 = request.f18407;
            this.f18404 = request.f18404;
            this.f18405 = new ArrayList();
            this.f18397 = request.f18397;
            this.f18398 = request.f18398;
            this.f18402 = request.f18402.newInstance();
            this.f18401 = request.f18401;
            this.f18395 = request.f18395;
            this.f18396 = request.f18396;
            this.f18410 = request.f18410;
            this.f18411 = request.f18411;
            this.f18409 = request.f18409;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Request addHeader(String str, String str2) {
            super.addHeader(str, str2);
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public Connection.Request auth(RequestAuthenticator requestAuthenticator) {
            this.f18411 = requestAuthenticator;
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public RequestAuthenticator auth() {
            return this.f18411;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ String cookie(String str) {
            return super.cookie(str);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Request cookie(String str, String str2) {
            super.cookie(str, str2);
            return this;
        }

        @Override // org.jsoup.Connection.Base
        public Map cookies() {
            return this.f18446;
        }

        @Override // org.jsoup.Connection.Request
        public Collection<Connection.KeyVal> data() {
            return this.f18405;
        }

        @Override // org.jsoup.Connection.Request
        public Request data(Connection.KeyVal keyVal) {
            Validate.notNullParam(keyVal, "keyval");
            this.f18405.add(keyVal);
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public Connection.Request followRedirects(boolean z) {
            this.f18404 = z;
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public boolean followRedirects() {
            return this.f18404;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ boolean hasCookie(String str) {
            return super.hasCookie(str);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ boolean hasHeader(String str) {
            return super.hasHeader(str);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ boolean hasHeaderWithValue(String str, String str2) {
            return super.hasHeaderWithValue(str, str2);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ String header(String str) {
            return super.header(str);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Request header(String str, String str2) {
            super.header(str, str2);
            return this;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ List headers(String str) {
            return super.headers(str);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Map headers() {
            return super.headers();
        }

        @Override // org.jsoup.Connection.Request
        public Connection.Request ignoreContentType(boolean z) {
            this.f18398 = z;
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public boolean ignoreContentType() {
            return this.f18398;
        }

        @Override // org.jsoup.Connection.Request
        public Connection.Request ignoreHttpErrors(boolean z) {
            this.f18397 = z;
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public boolean ignoreHttpErrors() {
            return this.f18397;
        }

        @Override // org.jsoup.Connection.Request
        public int maxBodySize() {
            return this.f18407;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [int, boolean] */
        @Override // org.jsoup.Connection.Request
        public Connection.Request maxBodySize(int i2) {
            Validate.isTrue((~i2) >>> 31, "maxSize must be 0 (unlimited) or larger");
            this.f18407 = i2;
            return this;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Request method(Connection.Method method) {
            super.method(method);
            return this;
        }

        @Override // org.jsoup.Connection.Base
        public Connection.Method method() {
            return this.f18447;
        }

        @Override // org.jsoup.Connection.Base
        public Map multiHeaders() {
            return this.f18449;
        }

        @Override // org.jsoup.Connection.Request
        public Request parser(Parser parser) {
            this.f18402 = parser;
            this.f18401 = true;
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public Parser parser() {
            return this.f18402;
        }

        @Override // org.jsoup.Connection.Request
        public String postDataCharset() {
            return this.f18394;
        }

        @Override // org.jsoup.Connection.Request
        public Connection.Request postDataCharset(String str) {
            Validate.notNullParam(str, "charset");
            if (!Charset.isSupported(str)) {
                throw new IllegalCharsetNameException(str);
            }
            this.f18394 = str;
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public Proxy proxy() {
            return this.f18403;
        }

        @Override // org.jsoup.Connection.Request
        public Request proxy(String str, int i2) {
            this.f18403 = new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(str, i2));
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public Request proxy(Proxy proxy) {
            this.f18403 = proxy;
            return this;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Request removeCookie(String str) {
            super.removeCookie(str);
            return this;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Request removeHeader(String str) {
            super.removeHeader(str);
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public String requestBody() {
            Object obj = this.f18399;
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        @Override // org.jsoup.Connection.Request
        public Connection.Request requestBody(String str) {
            this.f18399 = str;
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public Connection.Request requestBodyStream(InputStream inputStream) {
            this.f18399 = inputStream;
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public SSLContext sslContext() {
            return this.f18396;
        }

        @Override // org.jsoup.Connection.Request
        public Connection.Request sslContext(SSLContext sSLContext) {
            this.f18396 = sSLContext;
            return this;
        }

        @Override // org.jsoup.Connection.Request
        public SSLSocketFactory sslSocketFactory() {
            return this.f18395;
        }

        @Override // org.jsoup.Connection.Request
        public void sslSocketFactory(SSLSocketFactory sSLSocketFactory) {
            this.f18395 = sSLSocketFactory;
        }

        @Override // org.jsoup.Connection.Request
        public int timeout() {
            return this.f18406;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [int, boolean] */
        @Override // org.jsoup.Connection.Request
        public Request timeout(int i2) {
            Validate.isTrue((~i2) >>> 31, "Timeout milliseconds must be 0 (infinite) or greater");
            this.f18406 = i2;
            return this;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ URL url() {
            return super.url();
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Request url(URL url) {
            super.url(url);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class Response extends c implements Connection.Response {

        /* renamed from: ۦۖۖ, reason: contains not printable characters */
        public static final String[] f18412 = {HttpConnection.CONTENT_ENCODING, "Content-Language", "Content-Location", HttpConnection.CONTENT_TYPE, "Content-Length", "Digest", "Last-Modified"};

        /* renamed from: ۦۖۗ, reason: contains not printable characters */
        public static final Pattern f18413 = Pattern.compile("^[^/;]+/(?:xml(?:-[^/;]+)?|[^/;]+\\+xml)(?:\\s*;.*)?$", 2);

        /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
        public final Request f18414;

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f18415;

        /* renamed from: ۦۖۚ, reason: contains not printable characters */
        public String f18417;

        /* renamed from: ۦۖۛ, reason: contains not printable characters */
        public String f18418;

        /* renamed from: ۦۖۡ, reason: contains not printable characters */
        public int f18421;

        /* renamed from: ۦۖۤ, reason: contains not printable characters */
        public ControllableInputStream f18422;

        /* renamed from: ۦۖۥ, reason: contains not printable characters */
        public i f18423;

        /* renamed from: ۦۖۧ, reason: contains not printable characters */
        public ByteBuffer f18425;

        /* renamed from: ۦۖۦ, reason: contains not printable characters */
        public String f18424 = "";

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public boolean f18416 = false;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public boolean f18420 = false;

        /* renamed from: ۦۖۜ, reason: contains not printable characters */
        public int f18419 = 0;

        public Response(Request request) {
            this.f18414 = request;
        }

        /* renamed from: ۦۖۦ, reason: contains not printable characters */
        public static boolean m11030(URL url, URL url2) {
            return url.getProtocol().equalsIgnoreCase(url2.getProtocol()) && url.getHost().equalsIgnoreCase(url2.getHost()) && (url.getPort() != -1 ? url.getPort() : url.getDefaultPort()) == (url2.getPort() != -1 ? url2.getPort() : url2.getDefaultPort());
        }

        /* renamed from: ۦۖۧ, reason: contains not printable characters */
        public static void m11031(Request request, OutputStream outputStream) {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, request.postDataCharset());
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
                try {
                    m11033(request, bufferedWriter, outputStream);
                    bufferedWriter.close();
                    outputStreamWriter.close();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    outputStreamWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:57:0x01b5, code lost:
        
            if (r10 == org.jsoup.Connection.Method.POST) goto L79;
         */
        /* JADX WARN: Removed duplicated region for block: B:127:0x0311 A[Catch: IOException -> 0x0343, all -> 0x034d, TryCatch #2 {IOException -> 0x0343, blocks: (B:46:0x019a, B:50:0x01a8, B:52:0x01ad, B:55:0x01b7, B:56:0x01b3, B:59:0x01bb, B:61:0x01c1, B:63:0x01c7, B:65:0x01cd, B:67:0x01d3, B:68:0x01dd, B:70:0x01e3, B:75:0x01f0, B:76:0x01f7, B:77:0x01f8, B:79:0x01fe, B:82:0x0210, B:84:0x0218, B:86:0x0231, B:87:0x0247, B:93:0x0260, B:97:0x0270, B:99:0x0276, B:103:0x0287, B:107:0x0298, B:111:0x02a2, B:112:0x02b1, B:114:0x02b4, B:116:0x02b8, B:117:0x02bf, B:119:0x02cb, B:121:0x02d3, B:123:0x02df, B:125:0x02f8, B:127:0x0311, B:132:0x02e5, B:134:0x02ed, B:135:0x0317, B:138:0x026a, B:140:0x0331, B:141:0x0342), top: B:45:0x019a }] */
        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Response m11032(Request request, Response response) {
            StringBuilder sb;
            String m11028;
            h hVar;
            Response mo11045;
            InputStream inflaterInputStream;
            Progress progress;
            Constructor constructor;
            ReentrantLock reentrantLock = request.f18408;
            Validate.isTrue(reentrantLock.tryLock(), "Multiple threads were detected trying to execute the same request concurrently. Make sure to use Connection#newRequest() and do not share an executing request between threads.");
            Validate.notNullParam(request, "req");
            URL url = request.url();
            Validate.notNull(url, "URL must be specified to connect");
            String protocol = url.getProtocol();
            if (!protocol.equals("http") && !protocol.equals("https")) {
                throw new MalformedURLException("Only http & https protocols supported");
            }
            boolean hasBody = request.method().hasBody();
            boolean z = request.f18399 != null;
            if (!hasBody) {
                Validate.isFalse(z, "Cannot set a request body for HTTP method " + request.method());
            }
            Response response2 = null;
            if (!request.data().isEmpty() && (!hasBody || z)) {
                tx2 tx2Var = new tx2(request.url());
                for (Connection.KeyVal keyVal : request.data()) {
                    Validate.isFalse(keyVal.hasInputStream(), "InputStream data not supported in URL query string.");
                    StringBuilder sb2 = tx2Var.f14288;
                    if (sb2 == null) {
                        tx2Var.f14288 = StringUtil.borrowBuilder();
                    } else {
                        sb2.append('&');
                    }
                    StringBuilder sb3 = tx2Var.f14288;
                    String key = keyVal.key();
                    Charset charset = DataUtil.UTF_8;
                    sb3.append(URLEncoder.encode(key, charset.name()));
                    sb3.append('=');
                    sb3.append(URLEncoder.encode(keyVal.value(), charset.name()));
                }
                request.url(tx2Var.m9408());
                request.data().clear();
            } else if (hasBody) {
                String header = request.header(HttpConnection.CONTENT_TYPE);
                String str = (header == null || !header.contains(HttpConnection.MULTIPART_FORM_DATA)) ? null : request.f18400;
                if (header != null) {
                    if (header.contains(HttpConnection.MULTIPART_FORM_DATA) && !header.contains("boundary")) {
                        m11028 = DataUtil.m11028();
                        sb = new StringBuilder("multipart/form-data; boundary=");
                    }
                    request.f18400 = str;
                } else {
                    String str2 = HttpConnection.CONTENT_ENCODING;
                    Iterator<Connection.KeyVal> it = request.data().iterator();
                    while (it.hasNext()) {
                        if (it.next().hasInputStream()) {
                            m11028 = DataUtil.m11028();
                            sb = new StringBuilder("multipart/form-data; boundary=");
                        }
                    }
                    sb = new StringBuilder("application/x-www-form-urlencoded; charset=");
                    sb.append(request.postDataCharset());
                    request.header(HttpConnection.CONTENT_TYPE, sb.toString());
                    request.f18400 = str;
                }
                str = m11028;
                sb.append(str);
                request.header(HttpConnection.CONTENT_TYPE, sb.toString());
                request.f18400 = str;
            }
            long nanoTime = System.nanoTime();
            Constructor constructor2 = g.f18454;
            boolean parseBoolean = Boolean.parseBoolean(System.getProperty(SharedConstants.UseHttpClient, "true"));
            if (request.sslSocketFactory() != null) {
                parseBoolean = false;
            }
            Proxy proxy = request.proxy();
            if (proxy != null && proxy.type() == Proxy.Type.SOCKS) {
                parseBoolean = false;
            }
            if (!parseBoolean || (constructor = g.f18454) == null) {
                hVar = new h(request, response);
            } else {
                try {
                    hVar = (h) constructor.newInstance(request, response);
                } catch (Exception unused) {
                    hVar = new h(request, response);
                }
            }
            try {
                try {
                    mo11045 = hVar.mo11045();
                } catch (IOException e) {
                    e = e;
                }
                try {
                    int i2 = mo11045.f18421;
                    Connection.Method method = request.method();
                    if (i2 != 307 && i2 != 308) {
                        switch (i2) {
                            case 301:
                            case 302:
                                break;
                            case 303:
                                Connection.Method method2 = Connection.Method.HEAD;
                                if (method == method2) {
                                    method = method2;
                                    break;
                                }
                                method = Connection.Method.GET;
                                break;
                            default:
                                method = null;
                                break;
                        }
                    }
                    if (method != null && mo11045.hasHeader("Location") && request.followRedirects()) {
                        if (method == request.method()) {
                            if (!(request.f18399 instanceof InputStream)) {
                                String str3 = HttpConnection.CONTENT_ENCODING;
                                Iterator<Connection.KeyVal> it2 = request.data().iterator();
                                while (it2.hasNext()) {
                                    if (!it2.next().hasInputStream()) {
                                    }
                                }
                            }
                            throw new IOException("Cannot follow redirect with a streamed request body; disable followRedirects and resend with a fresh stream");
                        }
                        if (method != request.method()) {
                            request.method(method);
                            request.data().clear();
                            request.requestBody(null);
                            String[] strArr = f18412;
                            for (int i3 = 0; i3 < 7; i3++) {
                                request.removeHeader(strArr[i3]);
                            }
                        }
                        String header2 = mo11045.header("Location");
                        Validate.notNull(header2);
                        URL resolve = StringUtil.resolve(request.url(), header2);
                        if (!m11030(request.url(), resolve)) {
                            request.removeHeader("Authorization");
                            request.removeHeader("Cookie");
                            request.removeHeader("Cookie2");
                            request.cookies().clear();
                        }
                        request.url(resolve);
                        mo11045 = m11032(request, mo11045);
                        reentrantLock.unlock();
                        if (request.f18411 != null) {
                            a.f18441.getClass();
                            ob.f10645.remove();
                            return mo11045;
                        }
                    } else {
                        int i4 = mo11045.f18421;
                        if ((i4 < 200 || i4 >= 400) && !request.ignoreHttpErrors()) {
                            throw new HttpStatusException("HTTP error fetching URL", mo11045.f18421, request.url().toString());
                        }
                        String contentType = mo11045.contentType();
                        boolean z2 = contentType != null && contentType.regionMatches(true, 0, "text/", 0, 5);
                        boolean z3 = contentType != null && f18413.matcher(contentType).matches();
                        if (contentType != null && !request.ignoreContentType() && !z2 && !z3) {
                            throw new UnsupportedMimeTypeException("Unhandled content type. Must be a text or XML media type", contentType, request.url().toString());
                        }
                        if (z3 && !request.f18401) {
                            request.parser(Parser.xmlParser());
                        }
                        mo11045.f18417 = DataUtil.m11026(mo11045.f18418);
                        if (mo11045.f18415 == 0 || request.method() == Connection.Method.HEAD) {
                            mo11045.f18425 = ByteBuffer.allocate(0);
                        } else {
                            InputStream mo11044 = hVar.mo11044();
                            if (mo11045.hasHeaderWithValue(HttpConnection.CONTENT_ENCODING, "gzip")) {
                                inflaterInputStream = new GZIPInputStream(mo11044);
                            } else {
                                if (mo11045.hasHeaderWithValue(HttpConnection.CONTENT_ENCODING, "deflate")) {
                                    inflaterInputStream = new InflaterInputStream(mo11044, new Inflater(true));
                                }
                                ControllableInputStream timeout = ControllableInputStream.wrap(mo11044, 8192, request.maxBodySize()).timeout(nanoTime, request.timeout());
                                mo11045.f18422 = timeout;
                                progress = request.f18409;
                                if (progress != null) {
                                    timeout.onProgress(mo11045.f18415, progress, mo11045);
                                }
                            }
                            mo11044 = inflaterInputStream;
                            ControllableInputStream timeout2 = ControllableInputStream.wrap(mo11044, 8192, request.maxBodySize()).timeout(nanoTime, request.timeout());
                            mo11045.f18422 = timeout2;
                            progress = request.f18409;
                            if (progress != null) {
                            }
                        }
                        reentrantLock.unlock();
                        if (request.f18411 != null) {
                            a.f18441.getClass();
                            ob.f10645.remove();
                        }
                        mo11045.f18416 = true;
                    }
                    return mo11045;
                } catch (IOException e2) {
                    e = e2;
                    response2 = mo11045;
                    if (response2 != null) {
                        response2.m11035();
                    }
                    throw e;
                }
            } finally {
            }
        }

        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        public static void m11033(Request request, BufferedWriter bufferedWriter, OutputStream outputStream) {
            Collection<Connection.KeyVal> data = request.data();
            String str = request.f18400;
            if (str != null) {
                for (Connection.KeyVal keyVal : data) {
                    bufferedWriter.write("--");
                    bufferedWriter.write(str);
                    bufferedWriter.write("\r\n");
                    bufferedWriter.write("Content-Disposition: form-data; name=\"");
                    String key = keyVal.key();
                    String str2 = HttpConnection.CONTENT_ENCODING;
                    bufferedWriter.write(key.replace("\"", "%22").replace("\r", "%0D").replace("\n", "%0A"));
                    bufferedWriter.write("\"");
                    InputStream inputStream = keyVal.inputStream();
                    if (inputStream != null) {
                        bufferedWriter.write("; filename=\"");
                        bufferedWriter.write(keyVal.value().replace("\"", "%22").replace("\r", "%0D").replace("\n", "%0A"));
                        bufferedWriter.write("\"\r\nContent-Type: ");
                        String contentType = keyVal.contentType();
                        if (contentType != null) {
                            HttpConnection.m11029(contentType);
                        } else {
                            contentType = "application/octet-stream";
                        }
                        bufferedWriter.write(contentType);
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.flush();
                        Charset charset = DataUtil.UTF_8;
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read == -1) {
                                break;
                            } else {
                                outputStream.write(bArr, 0, read);
                            }
                        }
                        outputStream.flush();
                    } else {
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.write(keyVal.value());
                    }
                    bufferedWriter.write("\r\n");
                }
                bufferedWriter.write("--");
                bufferedWriter.write(str);
                bufferedWriter.write("--");
                return;
            }
            Object obj = request.f18399;
            if (obj == null) {
                boolean z = true;
                for (Connection.KeyVal keyVal2 : data) {
                    if (z) {
                        z = false;
                    } else {
                        bufferedWriter.append('&');
                    }
                    bufferedWriter.write(URLEncoder.encode(keyVal2.key(), request.postDataCharset()));
                    bufferedWriter.write(61);
                    bufferedWriter.write(URLEncoder.encode(keyVal2.value(), request.postDataCharset()));
                }
                return;
            }
            if (obj instanceof String) {
                bufferedWriter.write((String) obj);
                return;
            }
            if (!(obj instanceof InputStream)) {
                throw new IllegalStateException();
            }
            InputStream inputStream2 = (InputStream) obj;
            Charset charset2 = DataUtil.UTF_8;
            byte[] bArr2 = new byte[8192];
            while (true) {
                int read2 = inputStream2.read(bArr2);
                if (read2 == -1) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr2, 0, read2);
            }
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Response addHeader(String str, String str2) {
            super.addHeader(str, str2);
            return this;
        }

        @Override // org.jsoup.Connection.Response
        public String body() {
            try {
                readFully();
                Validate.notNull(this.f18425);
                String str = this.f18417;
                String charBuffer = (str == null ? DataUtil.UTF_8 : Charset.forName(str)).decode(this.f18425).toString();
                this.f18425.rewind();
                return charBuffer;
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }

        @Override // org.jsoup.Connection.Response
        public byte[] bodyAsBytes() {
            try {
                readFully();
                Validate.notNull(this.f18425);
                Validate.isTrue(this.f18425.hasArray());
                byte[] array = this.f18425.array();
                int arrayOffset = this.f18425.arrayOffset();
                int limit = this.f18425.limit();
                if (arrayOffset == 0 && limit == array.length) {
                    return array;
                }
                byte[] bArr = new byte[limit];
                System.arraycopy(array, arrayOffset, bArr, 0, limit);
                return bArr;
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }

        @Override // org.jsoup.Connection.Response
        public BufferedInputStream bodyStream() {
            Validate.isTrue(this.f18416, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            if (this.f18425 != null) {
                return new BufferedInputStream(new ByteArrayInputStream(this.f18425.array(), 0, this.f18425.limit()), 8192);
            }
            Validate.isFalse(this.f18420, "Request has already been read");
            Validate.notNull(this.f18422);
            this.f18420 = true;
            return this.f18422.inputStream();
        }

        @Override // org.jsoup.Connection.Response
        public Connection.Response bufferUp() {
            try {
                readFully();
                return this;
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }

        @Override // org.jsoup.Connection.Response
        public String charset() {
            return this.f18417;
        }

        @Override // org.jsoup.Connection.Response
        public Response charset(String str) {
            this.f18417 = str;
            return this;
        }

        @Override // org.jsoup.Connection.Response
        public String contentType() {
            return this.f18418;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ String cookie(String str) {
            return super.cookie(str);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Response cookie(String str, String str2) {
            super.cookie(str, str2);
            return this;
        }

        @Override // org.jsoup.Connection.Base
        public Map cookies() {
            return this.f18446;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ boolean hasCookie(String str) {
            return super.hasCookie(str);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ boolean hasHeader(String str) {
            return super.hasHeader(str);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ boolean hasHeaderWithValue(String str, String str2) {
            return super.hasHeaderWithValue(str, str2);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ String header(String str) {
            return super.header(str);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Response header(String str, String str2) {
            super.header(str, str2);
            return this;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ List headers(String str) {
            return super.headers(str);
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Map headers() {
            return super.headers();
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Response method(Connection.Method method) {
            super.method(method);
            return this;
        }

        @Override // org.jsoup.Connection.Base
        public Connection.Method method() {
            return this.f18447;
        }

        @Override // org.jsoup.Connection.Base
        public Map multiHeaders() {
            return this.f18449;
        }

        @Override // org.jsoup.Connection.Response
        public Document parse() {
            ControllableInputStream m11036 = m11036();
            String str = this.f18417;
            String externalForm = this.f18448.toExternalForm();
            Request request = this.f18414;
            Document m11023 = DataUtil.m11023(m11036, str, externalForm, request.parser());
            m11023.connection(new HttpConnection(request, this));
            this.f18417 = m11023.outputSettings().charset().name();
            m11035();
            return m11023;
        }

        @Override // org.jsoup.Connection.Response
        public String readBody() {
            readFully();
            return body();
        }

        @Override // org.jsoup.Connection.Response
        public Connection.Response readFully() {
            Validate.isTrue(this.f18416, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            if (this.f18422 != null && this.f18425 == null) {
                Validate.isFalse(this.f18420, "Request has already been read (with .parse())");
                try {
                    this.f18425 = DataUtil.readToByteBuffer(this.f18422, this.f18414.maxBodySize());
                } finally {
                    this.f18420 = true;
                    m11035();
                }
            }
            return this;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Response removeCookie(String str) {
            super.removeCookie(str);
            return this;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Response removeHeader(String str) {
            super.removeHeader(str);
            return this;
        }

        @Override // org.jsoup.Connection.Response
        public int statusCode() {
            return this.f18421;
        }

        @Override // org.jsoup.Connection.Response
        public String statusMessage() {
            return this.f18424;
        }

        @Override // org.jsoup.Connection.Response
        public StreamParser streamParser() {
            ControllableInputStream m11036 = m11036();
            String externalForm = this.f18448.toExternalForm();
            String str = this.f18417;
            Request request = this.f18414;
            t80 m11027 = DataUtil.m11027(m11036, str, externalForm, request.parser(), false);
            StreamParser streamParser = new StreamParser(request.parser());
            ControllableInputStream controllableInputStream = (ControllableInputStream) m11027.f13865;
            Charset charset = (Charset) m11027.f13863;
            streamParser.parse(new BufferedReader(new InputStreamReader(controllableInputStream, charset)), externalForm);
            streamParser.document().connection(new HttpConnection(request, this));
            this.f18417 = charset.name();
            return streamParser;
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ URL url() {
            return super.url();
        }

        @Override // org.jsoup.helper.c, org.jsoup.Connection.Base
        public /* bridge */ /* synthetic */ Connection.Response url(URL url) {
            super.url(url);
            return this;
        }

        /* renamed from: ۦۖ۠, reason: contains not printable characters */
        public final void m11034(LinkedHashMap linkedHashMap, Response response) {
            int i2;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    for (String str2 : (List) entry.getValue()) {
                        if (str2 != null && StandardCharsets.ISO_8859_1.newEncoder().canEncode(str2)) {
                            byte[] bytes = str2.getBytes(HttpConnection.f18387);
                            int length = bytes.length;
                            boolean z = false;
                            int i3 = (length >= 3 && (bytes[0] & 255) == 239 && (bytes[1] & 255) == 187 && (bytes[2] & 255) == 191) ? 3 : 0;
                            boolean z2 = false;
                            while (true) {
                                if (i3 >= length) {
                                    z = z2;
                                    break;
                                }
                                byte b = bytes[i3];
                                if ((b & 128) != 0) {
                                    if ((b & 224) == 192) {
                                        i2 = i3 + 1;
                                    } else if ((b & 240) == 224) {
                                        i2 = i3 + 2;
                                    } else if ((b & 248) != 240) {
                                        break;
                                    } else {
                                        i2 = i3 + 3;
                                    }
                                    if (i2 >= length) {
                                        break;
                                    }
                                    while (i3 < i2) {
                                        i3++;
                                        if ((bytes[i3] & 192) != 128) {
                                            break;
                                        }
                                    }
                                    z2 = true;
                                }
                                i3++;
                            }
                            if (z) {
                                str2 = new String(bytes, DataUtil.UTF_8);
                            }
                        }
                        addHeader(str, str2);
                    }
                }
            }
            URL url = this.f18448;
            Map map = b.f18444;
            try {
                this.f18414.f18410.put(url.toURI(), linkedHashMap);
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    String str3 = (String) entry2.getKey();
                    List<String> list = (List) entry2.getValue();
                    if (str3.equalsIgnoreCase("Set-Cookie")) {
                        for (String str4 : list) {
                            if (str4 != null) {
                                CharacterReader characterReader = new CharacterReader(str4);
                                String trim = characterReader.consumeTo('=').trim();
                                characterReader.advance();
                                String trim2 = characterReader.consumeTo(';').trim();
                                if (!trim.isEmpty()) {
                                    cookie(trim, trim2);
                                }
                                characterReader.close();
                            }
                        }
                    }
                }
                if (response != null) {
                    for (Map.Entry entry3 : response.cookies().entrySet()) {
                        if (!hasCookie((String) entry3.getKey())) {
                            cookie((String) entry3.getKey(), (String) entry3.getValue());
                        }
                    }
                    response.m11035();
                    int i4 = response.f18419 + 1;
                    this.f18419 = i4;
                    if (i4 >= 20) {
                        hb1.m5790(response.url(), "Too many redirects occurred trying to load URL ");
                    }
                }
            } catch (URISyntaxException e) {
                MalformedURLException malformedURLException = new MalformedURLException(e.getMessage());
                malformedURLException.initCause(e);
                throw malformedURLException;
            }
        }

        /* renamed from: ۦۖۡ, reason: contains not printable characters */
        public final void m11035() {
            HttpURLConnection httpURLConnection;
            ControllableInputStream controllableInputStream = this.f18422;
            if (controllableInputStream != null) {
                try {
                    controllableInputStream.close();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.f18422 = null;
                    throw th;
                }
                this.f18422 = null;
            }
            i iVar = this.f18423;
            if (iVar == null || (httpURLConnection = iVar.f18457) == null) {
                return;
            }
            httpURLConnection.disconnect();
            iVar.f18457 = null;
        }

        /* renamed from: ۦۖۢ, reason: contains not printable characters */
        public final ControllableInputStream m11036() {
            Validate.isTrue(this.f18416, "Request must be executed (with .execute(), .get(), or .post() before parsing response");
            ControllableInputStream controllableInputStream = this.f18422;
            if (this.f18425 != null) {
                controllableInputStream = ControllableInputStream.wrap(new ByteArrayInputStream(this.f18425.array(), 0, this.f18425.limit()), 0);
                this.f18420 = false;
            }
            Validate.isFalse(this.f18420, "Input stream already read and parsed, cannot re-read.");
            Validate.notNull(controllableInputStream);
            this.f18420 = true;
            return controllableInputStream;
        }
    }

    public HttpConnection() {
        this.f18389 = new Request();
    }

    public HttpConnection(Request request, Response response) {
        this.f18389 = request;
        this.f18388 = response;
    }

    public static Connection connect(String str) {
        HttpConnection httpConnection = new HttpConnection();
        httpConnection.url(str);
        return httpConnection;
    }

    public static Connection connect(URL url) {
        HttpConnection httpConnection = new HttpConnection();
        httpConnection.url(url);
        return httpConnection;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m11029(String str) {
        Validate.notEmptyParam(str, "contentType");
        Validate.isFalse((str.indexOf(13) == -1 && str.indexOf(10) == -1) ? false : true, "The 'contentType' parameter must not contain CR or LF.");
    }

    @Override // org.jsoup.Connection
    public Connection auth(RequestAuthenticator requestAuthenticator) {
        this.f18389.auth(requestAuthenticator);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection cookie(String str, String str2) {
        this.f18389.cookie(str, str2);
        return this;
    }

    @Override // org.jsoup.Connection
    public CookieStore cookieStore() {
        return this.f18389.f18410.getCookieStore();
    }

    @Override // org.jsoup.Connection
    public Connection cookieStore(CookieStore cookieStore) {
        this.f18389.f18410 = new CookieManager(cookieStore, null);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection cookies(Map<String, String> map) {
        Validate.notNullParam(map, "cookies");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f18389.cookie(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection.KeyVal data(String str) {
        Validate.notEmptyParam(str, "key");
        for (Connection.KeyVal keyVal : request().data()) {
            if (keyVal.key().equals(str)) {
                return keyVal;
            }
        }
        return null;
    }

    @Override // org.jsoup.Connection
    public Connection data(String str, String str2) {
        this.f18389.data((Connection.KeyVal) KeyVal.create(str, str2));
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection data(String str, String str2, InputStream inputStream) {
        this.f18389.data((Connection.KeyVal) KeyVal.create(str, str2, inputStream));
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection data(String str, String str2, InputStream inputStream, String str3) {
        this.f18389.data(KeyVal.create(str, str2, inputStream).contentType(str3));
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection data(Collection<Connection.KeyVal> collection) {
        Validate.notNullParam(collection, Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        Iterator<Connection.KeyVal> it = collection.iterator();
        while (it.hasNext()) {
            this.f18389.data(it.next());
        }
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection data(Map<String, String> map) {
        Validate.notNullParam(map, Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f18389.data((Connection.KeyVal) KeyVal.create(entry.getKey(), entry.getValue()));
        }
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection data(String... strArr) {
        Validate.notNullParam(strArr, "keyvals");
        int length = strArr.length;
        Validate.isTrue(length % 2 == 0, "Must supply an even number of key value pairs");
        for (int i2 = 0; i2 < length; i2 += 2) {
            String str = strArr[i2];
            String str2 = strArr[i2 + 1];
            Validate.notEmpty(str, "Data key must not be empty");
            Validate.notNull(str2, "Data value must not be null");
            this.f18389.data((Connection.KeyVal) KeyVal.create(str, str2));
        }
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection.Response execute() {
        Response m11032 = Response.m11032(this.f18389, null);
        this.f18388 = m11032;
        return m11032;
    }

    @Override // org.jsoup.Connection
    public Connection followRedirects(boolean z) {
        this.f18389.followRedirects(z);
        return this;
    }

    @Override // org.jsoup.Connection
    public Document get() {
        this.f18389.method(Connection.Method.GET);
        execute();
        Validate.notNull(this.f18388);
        return this.f18388.parse();
    }

    @Override // org.jsoup.Connection
    public Connection header(String str, String str2) {
        this.f18389.header(str, str2);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection headers(Map<String, String> map) {
        Validate.notNullParam(map, "headers");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f18389.header(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection ignoreContentType(boolean z) {
        this.f18389.ignoreContentType(z);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection ignoreHttpErrors(boolean z) {
        this.f18389.ignoreHttpErrors(z);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection maxBodySize(int i2) {
        this.f18389.maxBodySize(i2);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection method(Connection.Method method) {
        this.f18389.method(method);
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [org.jsoup.Connection, org.jsoup.helper.HttpConnection, java.lang.Object] */
    @Override // org.jsoup.Connection
    public Connection newRequest() {
        Request request = this.f18389;
        ?? obj = new Object();
        obj.f18389 = new Request(request);
        return obj;
    }

    @Override // org.jsoup.Connection
    public Connection onResponseProgress(Progress<Connection.Response> progress) {
        this.f18389.f18409 = progress;
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection parser(Parser parser) {
        this.f18389.parser(parser);
        return this;
    }

    @Override // org.jsoup.Connection
    public Document post() {
        this.f18389.method(Connection.Method.POST);
        execute();
        Validate.notNull(this.f18388);
        return this.f18388.parse();
    }

    @Override // org.jsoup.Connection
    public Connection postDataCharset(String str) {
        this.f18389.postDataCharset(str);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection proxy(String str, int i2) {
        this.f18389.proxy(str, i2);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection proxy(Proxy proxy) {
        this.f18389.proxy(proxy);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection referrer(String str) {
        Validate.notNullParam(str, "referrer");
        this.f18389.header(LightningView.HEADER_REFERER, str);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection.Request request() {
        return this.f18389;
    }

    @Override // org.jsoup.Connection
    public Connection request(Connection.Request request) {
        this.f18389 = (Request) request;
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection requestBody(String str) {
        this.f18389.requestBody(str);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection requestBodyStream(InputStream inputStream) {
        this.f18389.requestBodyStream(inputStream);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection.Response response() {
        Connection.Response response = this.f18388;
        if (response != null) {
            return response;
        }
        jk.m6316("You must execute the request before getting a response.");
        return null;
    }

    @Override // org.jsoup.Connection
    public Connection response(Connection.Response response) {
        this.f18388 = response;
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection sslContext(SSLContext sSLContext) {
        this.f18389.sslContext(sSLContext);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection sslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.f18389.sslSocketFactory(sSLSocketFactory);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection timeout(int i2) {
        this.f18389.timeout(i2);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection url(String str) {
        Validate.notEmptyParam(str, "url");
        try {
            this.f18389.url(new URL(str));
            return this;
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(f30.m5288("The supplied URL, '", str, "', is malformed. Make sure it is an absolute URL, and starts with 'http://' or 'https://'. See https://jsoup.org/cookbook/extracting-data/working-with-urls"), e);
        }
    }

    @Override // org.jsoup.Connection
    public Connection url(URL url) {
        this.f18389.url(url);
        return this;
    }

    @Override // org.jsoup.Connection
    public Connection userAgent(String str) {
        Validate.notNullParam(str, "userAgent");
        this.f18389.header("User-Agent", str);
        return this;
    }
}
