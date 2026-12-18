package com.dropbox.core.http;

import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.http.OkHttpUtil;
import com.dropbox.core.util.IOUtil;
import i.a22;
import i.ak1;
import i.b52;
import i.c22;
import i.cn;
import i.co0;
import i.f22;
import i.g52;
import i.h52;
import i.it0;
import i.jk;
import i.jl;
import i.lv1;
import i.ma;
import i.nf2;
import i.p7;
import i.qr1;
import i.rr1;
import i.v52;
import i.ve3;
import i.wm;
import i.y42;
import i.zk;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class OkHttp3Requestor extends HttpRequestor {
    private final rr1 client;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class AsyncCallback implements cn {
        private PipedRequestBody body;
        private IOException error;
        private v52 response;

        private AsyncCallback(PipedRequestBody pipedRequestBody) {
            this.body = pipedRequestBody;
            this.error = null;
            this.response = null;
        }

        public synchronized v52 getResponse() {
            v52 v52Var;
            while (true) {
                IOException iOException = this.error;
                if (iOException != null) {
                    throw iOException;
                }
                v52Var = this.response;
                if (v52Var == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
            }
            return v52Var;
        }

        @Override // i.cn
        public synchronized void onFailure(wm wmVar, IOException iOException) {
            this.error = iOException;
            this.body.close();
            notifyAll();
        }

        @Override // i.cn
        public synchronized void onResponse(wm wmVar, v52 v52Var) {
            this.response = v52Var;
            notifyAll();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class BufferedUploader extends HttpRequestor.Uploader {
        private final String method;
        private final y42 request;
        private h52 body = null;
        private wm call = null;
        private AsyncCallback callback = null;
        private boolean closed = false;
        private boolean cancelled = false;

        public BufferedUploader(String str, y42 y42Var) {
            this.method = str;
            this.request = y42Var;
        }

        private void assertNoBody() {
            if (this.body != null) {
                jk.m6318("Request body already set.");
            }
        }

        private void setBody(h52 h52Var) {
            assertNoBody();
            this.body = h52Var;
            this.request.m10031(this.method, h52Var);
            OkHttp3Requestor.this.configureRequest(this.request);
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public void abort() {
            wm wmVar = this.call;
            if (wmVar != null) {
                ((f22) wmVar).m5268();
            }
            this.cancelled = true;
            close();
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public void close() {
            Object obj = this.body;
            if (obj != null && (obj instanceof Closeable)) {
                try {
                    ((Closeable) obj).close();
                } catch (IOException unused) {
                }
            }
            this.closed = true;
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public HttpRequestor.Response finish() {
            v52 response;
            if (this.cancelled) {
                jk.m6318("Already aborted");
                return null;
            }
            if (this.body == null) {
                upload(new byte[0]);
            }
            if (this.callback != null) {
                try {
                    getBody().close();
                } catch (IOException unused) {
                }
                response = this.callback.getResponse();
            } else {
                rr1 rr1Var = OkHttp3Requestor.this.client;
                y42 y42Var = this.request;
                y42Var.getClass();
                ma maVar = new ma(y42Var);
                rr1Var.getClass();
                f22 f22Var = new f22(rr1Var, maVar);
                this.call = f22Var;
                response = f22Var.m5262();
            }
            v52 interceptResponse = OkHttp3Requestor.this.interceptResponse(response);
            return new HttpRequestor.Response(interceptResponse.f15012, interceptResponse.f15009.mo5454().inputStream(), OkHttp3Requestor.fromOkHttpHeaders(interceptResponse.f15008));
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public OutputStream getBody() {
            PipedRequestBody pipedRequestBody;
            h52 h52Var = this.body;
            if (h52Var instanceof PipedRequestBody) {
                pipedRequestBody = (PipedRequestBody) h52Var;
            } else {
                pipedRequestBody = new PipedRequestBody();
                IOUtil.ProgressListener progressListener = this.progressListener;
                if (progressListener != null) {
                    pipedRequestBody.setListener(progressListener);
                }
                setBody(pipedRequestBody);
                this.callback = new AsyncCallback(pipedRequestBody);
                rr1 rr1Var = OkHttp3Requestor.this.client;
                y42 y42Var = this.request;
                y42Var.getClass();
                ma maVar = new ma(y42Var);
                rr1Var.getClass();
                f22 f22Var = new f22(rr1Var, maVar);
                this.call = f22Var;
                AsyncCallback asyncCallback = this.callback;
                asyncCallback.getClass();
                if (!f22Var.f5331.compareAndSet(false, true)) {
                    jk.m6318("Already Executed");
                    return null;
                }
                Logger logger = lv1.f9168;
                f22Var.f5332 = lv1.f9169.mo6918();
                p7 p7Var = rr1Var.f13028;
                c22 c22Var = new c22(f22Var, asyncCallback);
                p7Var.getClass();
                p7.m8077(p7Var, c22Var, null, null, 6);
            }
            return pipedRequestBody.getOutputStream();
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public void upload(File file) {
            h52.Companion.getClass();
            file.getClass();
            setBody(new b52(null, file));
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public void upload(byte[] bArr) {
            h52.Companion.getClass();
            bArr.getClass();
            setBody(g52.m5482(null, bArr, 0, 6));
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class PipedRequestBody extends h52 implements Closeable {
        private IOUtil.ProgressListener listener;
        private final OkHttpUtil.PipedStream stream = new OkHttpUtil.PipedStream();

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public final class CountingSink extends co0 {
            private long bytesWritten;

            public CountingSink(nf2 nf2Var) {
                super(nf2Var);
                this.bytesWritten = 0L;
            }

            @Override // i.co0, i.nf2
            public void write(zk zkVar, long j) {
                super.write(zkVar, j);
                this.bytesWritten += j;
                if (PipedRequestBody.this.listener != null) {
                    PipedRequestBody.this.listener.onProgress(this.bytesWritten);
                }
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.stream.close();
        }

        @Override // i.h52
        public long contentLength() {
            return -1L;
        }

        @Override // i.h52
        public ak1 contentType() {
            return null;
        }

        public OutputStream getOutputStream() {
            return this.stream.getOutputStream();
        }

        @Override // i.h52
        public boolean isOneShot() {
            return true;
        }

        public void setListener(IOUtil.ProgressListener progressListener) {
            this.listener = progressListener;
        }

        @Override // i.h52
        public void writeTo(jl jlVar) {
            a22 a22Var = new a22(new CountingSink(jlVar));
            this.stream.writeTo(a22Var);
            a22Var.flush();
            close();
        }
    }

    public OkHttp3Requestor(rr1 rr1Var) {
        if (rr1Var == null) {
            jk.m6313("client");
            throw null;
        }
        OkHttpUtil.assertNotSameThreadExecutor(rr1Var.f13028.m8081());
        this.client = rr1Var;
    }

    public static rr1 defaultOkHttpClient() {
        qr1 defaultOkHttpClientBuilder = defaultOkHttpClientBuilder();
        defaultOkHttpClientBuilder.getClass();
        return new rr1(defaultOkHttpClientBuilder);
    }

    public static qr1 defaultOkHttpClientBuilder() {
        qr1 qr1Var = new qr1();
        long j = HttpRequestor.DEFAULT_CONNECT_TIMEOUT_MILLIS;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        qr1Var.f12482 = ve3.m9670("timeout", j, timeUnit);
        long j2 = HttpRequestor.DEFAULT_READ_TIMEOUT_MILLIS;
        qr1Var.f12479 = ve3.m9670("timeout", j2, timeUnit);
        qr1Var.O = ve3.m9670("timeout", j2, timeUnit);
        return qr1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, List<String>> fromOkHttpHeaders(it0 it0Var) {
        HashMap hashMap = new HashMap(it0Var.size());
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeSet treeSet = new TreeSet(comparator);
        int size = it0Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            treeSet.add(it0Var.m6155(i2));
        }
        Set<String> unmodifiableSet = Collections.unmodifiableSet(treeSet);
        unmodifiableSet.getClass();
        for (String str : unmodifiableSet) {
            hashMap.put(str, it0Var.m6153(str));
        }
        return hashMap;
    }

    private BufferedUploader startUpload(String str, Iterable<HttpRequestor.Header> iterable, String str2) {
        y42 y42Var = new y42();
        y42Var.m10033(str);
        toOkHttpHeaders(iterable, y42Var);
        return new BufferedUploader(str2, y42Var);
    }

    private static void toOkHttpHeaders(Iterable<HttpRequestor.Header> iterable, y42 y42Var) {
        for (HttpRequestor.Header header : iterable) {
            String key = header.getKey();
            String value = header.getValue();
            y42Var.getClass();
            key.getClass();
            value.getClass();
            y42Var.f16557.m5168(key, value);
        }
    }

    public void configureRequest(y42 y42Var) {
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public HttpRequestor.Response doGet(String str, Iterable<HttpRequestor.Header> iterable) {
        y42 y42Var = new y42();
        y42Var.m10031("GET", null);
        y42Var.m10033(str);
        toOkHttpHeaders(iterable, y42Var);
        configureRequest(y42Var);
        rr1 rr1Var = this.client;
        ma maVar = new ma(y42Var);
        rr1Var.getClass();
        v52 interceptResponse = interceptResponse(new f22(rr1Var, maVar).m5262());
        return new HttpRequestor.Response(interceptResponse.f15012, interceptResponse.f15009.mo5454().inputStream(), fromOkHttpHeaders(interceptResponse.f15008));
    }

    public rr1 getClient() {
        return this.client;
    }

    public v52 interceptResponse(v52 v52Var) {
        return v52Var;
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public HttpRequestor.Uploader startPost(String str, Iterable<HttpRequestor.Header> iterable) {
        return startUpload(str, iterable, "POST");
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public HttpRequestor.Uploader startPut(String str, Iterable<HttpRequestor.Header> iterable) {
        return startUpload(str, iterable, "PUT");
    }
}
