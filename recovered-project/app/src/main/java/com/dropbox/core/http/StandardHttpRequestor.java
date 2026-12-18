package com.dropbox.core.http;

import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.util.IOUtil;
import com.dropbox.core.util.ProgressOutputStream;
import i.jk;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class StandardHttpRequestor extends HttpRequestor {
    private final Config config;
    private static final Logger LOGGER = Logger.getLogger(StandardHttpRequestor.class.getCanonicalName());
    public static final StandardHttpRequestor INSTANCE = new StandardHttpRequestor(Config.DEFAULT_INSTANCE);
    private static volatile boolean certPinningWarningLogged = false;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Config {
        public static final Config DEFAULT_INSTANCE = builder().build();
        private final long connectTimeoutMillis;
        private final Proxy proxy;
        private final long readTimeoutMillis;
        private final SSLSocketFactory sslSocketFactory;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static final class Builder {
            private long connectTimeoutMillis;
            private Proxy proxy;
            private long readTimeoutMillis;
            private SSLSocketFactory sslSocketFactory;

            private Builder() {
                this(Proxy.NO_PROXY, HttpRequestor.DEFAULT_CONNECT_TIMEOUT_MILLIS, HttpRequestor.DEFAULT_READ_TIMEOUT_MILLIS, null);
            }

            private Builder(Proxy proxy, long j, long j2, SSLSocketFactory sSLSocketFactory) {
                this.proxy = proxy;
                this.connectTimeoutMillis = j;
                this.readTimeoutMillis = j2;
                this.sslSocketFactory = sSLSocketFactory;
            }

            private static long checkTimeoutMillis(long j, TimeUnit timeUnit) {
                String str;
                if (timeUnit == null) {
                    jk.m6313("unit");
                    return 0L;
                }
                if (j >= 0) {
                    long millis = timeUnit.toMillis(j);
                    if (2147483647L >= millis) {
                        return millis;
                    }
                    str = "timeout too large, must be less than: 2147483647";
                } else {
                    str = "timeout must be non-negative";
                }
                jk.m6316(str);
                return 0L;
            }

            public Config build() {
                return new Config(this.proxy, this.connectTimeoutMillis, this.readTimeoutMillis, this.sslSocketFactory);
            }

            public Builder withConnectTimeout(long j, TimeUnit timeUnit) {
                this.connectTimeoutMillis = checkTimeoutMillis(j, timeUnit);
                return this;
            }

            public Builder withNoConnectTimeout() {
                return withConnectTimeout(0L, TimeUnit.MILLISECONDS);
            }

            public Builder withNoReadTimeout() {
                return withReadTimeout(0L, TimeUnit.MILLISECONDS);
            }

            public Builder withProxy(Proxy proxy) {
                if (proxy != null) {
                    this.proxy = proxy;
                    return this;
                }
                jk.m6313("proxy");
                return null;
            }

            public Builder withReadTimeout(long j, TimeUnit timeUnit) {
                this.readTimeoutMillis = checkTimeoutMillis(j, timeUnit);
                return this;
            }

            public Builder withSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
                this.sslSocketFactory = sSLSocketFactory;
                return this;
            }
        }

        private Config(Proxy proxy, long j, long j2, SSLSocketFactory sSLSocketFactory) {
            this.proxy = proxy;
            this.connectTimeoutMillis = j;
            this.readTimeoutMillis = j2;
            this.sslSocketFactory = sSLSocketFactory;
        }

        public static Builder builder() {
            return new Builder();
        }

        public Builder copy() {
            return new Builder(this.proxy, this.connectTimeoutMillis, this.readTimeoutMillis, this.sslSocketFactory);
        }

        public long getConnectTimeoutMillis() {
            return this.connectTimeoutMillis;
        }

        public Proxy getProxy() {
            return this.proxy;
        }

        public long getReadTimeoutMillis() {
            return this.readTimeoutMillis;
        }

        public SSLSocketFactory getSslSocketFactory() {
            return this.sslSocketFactory;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class Uploader extends HttpRequestor.Uploader {
        private HttpURLConnection conn;
        private final ProgressOutputStream out;

        public Uploader(HttpURLConnection httpURLConnection) {
            this.conn = httpURLConnection;
            this.out = new ProgressOutputStream(StandardHttpRequestor.getOutputStream(httpURLConnection));
            httpURLConnection.connect();
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public void abort() {
            HttpURLConnection httpURLConnection = this.conn;
            if (httpURLConnection == null) {
                jk.m6318("Can't abort().  Uploader already closed.");
            } else {
                httpURLConnection.disconnect();
                this.conn = null;
            }
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public void close() {
            HttpURLConnection httpURLConnection = this.conn;
            if (httpURLConnection != null) {
                if (httpURLConnection.getDoOutput()) {
                    try {
                        IOUtil.closeQuietly(this.conn.getOutputStream());
                    } catch (IOException unused) {
                    }
                }
                this.conn = null;
            }
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public HttpRequestor.Response finish() {
            HttpURLConnection httpURLConnection = this.conn;
            if (httpURLConnection == null) {
                jk.m6318("Can't finish().  Uploader already closed.");
                return null;
            }
            try {
                return StandardHttpRequestor.this.toResponse(httpURLConnection);
            } finally {
                this.conn = null;
            }
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public OutputStream getBody() {
            return this.out;
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public void setProgressListener(IOUtil.ProgressListener progressListener) {
            this.out.setListener(progressListener);
        }
    }

    public StandardHttpRequestor(Config config) {
        this.config = config;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static OutputStream getOutputStream(HttpURLConnection httpURLConnection) {
        httpURLConnection.setDoOutput(true);
        return httpURLConnection.getOutputStream();
    }

    private static void logCertificatePinningWarning() {
        if (certPinningWarningLogged) {
            return;
        }
        certPinningWarningLogged = true;
        LOGGER.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HttpRequestor.Response toResponse(HttpURLConnection httpURLConnection) {
        int responseCode = httpURLConnection.getResponseCode();
        InputStream errorStream = (responseCode >= 400 || responseCode == -1) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
        interceptResponse(httpURLConnection);
        return new HttpRequestor.Response(responseCode, errorStream, httpURLConnection.getHeaderFields());
    }

    public void configure(HttpURLConnection httpURLConnection) {
    }

    public void configureConnection(HttpsURLConnection httpsURLConnection) {
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public HttpRequestor.Response doGet(String str, Iterable<HttpRequestor.Header> iterable) {
        HttpURLConnection prepRequest = prepRequest(str, iterable, false);
        prepRequest.setRequestMethod("GET");
        prepRequest.connect();
        return toResponse(prepRequest);
    }

    public void interceptResponse(HttpURLConnection httpURLConnection) {
    }

    public HttpURLConnection prepRequest(String str, Iterable<HttpRequestor.Header> iterable, boolean z) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection(this.config.getProxy());
        httpURLConnection.setConnectTimeout((int) this.config.getConnectTimeoutMillis());
        httpURLConnection.setReadTimeout((int) this.config.getReadTimeoutMillis());
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setAllowUserInteraction(false);
        if (z) {
            httpURLConnection.setChunkedStreamingMode(IOUtil.DEFAULT_COPY_BUFFER_SIZE);
        }
        boolean z2 = httpURLConnection instanceof HttpsURLConnection;
        Config config = this.config;
        if (z2) {
            if (config.getSslSocketFactory() != null) {
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(this.config.getSslSocketFactory());
            }
            configureConnection((HttpsURLConnection) httpURLConnection);
        } else if (config.getSslSocketFactory() != null) {
            logCertificatePinningWarning();
        }
        configure(httpURLConnection);
        for (HttpRequestor.Header header : iterable) {
            httpURLConnection.addRequestProperty(header.getKey(), header.getValue());
        }
        return httpURLConnection;
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public /* bridge */ /* synthetic */ HttpRequestor.Uploader startPost(String str, Iterable iterable) {
        return startPost(str, (Iterable<HttpRequestor.Header>) iterable);
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public Uploader startPost(String str, Iterable<HttpRequestor.Header> iterable) {
        HttpURLConnection prepRequest = prepRequest(str, iterable, false);
        prepRequest.setRequestMethod("POST");
        return new Uploader(prepRequest);
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public /* bridge */ /* synthetic */ HttpRequestor.Uploader startPostInStreamingMode(String str, Iterable iterable) {
        return startPostInStreamingMode(str, (Iterable<HttpRequestor.Header>) iterable);
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public Uploader startPostInStreamingMode(String str, Iterable<HttpRequestor.Header> iterable) {
        HttpURLConnection prepRequest = prepRequest(str, iterable, true);
        prepRequest.setRequestMethod("POST");
        return new Uploader(prepRequest);
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public /* bridge */ /* synthetic */ HttpRequestor.Uploader startPut(String str, Iterable iterable) {
        return startPut(str, (Iterable<HttpRequestor.Header>) iterable);
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public Uploader startPut(String str, Iterable<HttpRequestor.Header> iterable) {
        HttpURLConnection prepRequest = prepRequest(str, iterable, false);
        prepRequest.setRequestMethod("PUT");
        return new Uploader(prepRequest);
    }
}
