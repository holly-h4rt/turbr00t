package com.dropbox.core.http;

import com.dropbox.core.util.IOUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class HttpRequestor {
    public static final long DEFAULT_CONNECT_TIMEOUT_MILLIS = 20000;
    public static final long DEFAULT_READ_TIMEOUT_MILLIS = 120000;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Header {
        private final String key;
        private final String value;

        public Header(String str, String str2) {
            this.key = str;
            this.value = str2;
        }

        public String getKey() {
            return this.key;
        }

        public String getValue() {
            return this.value;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Response {
        private final InputStream body;
        private final Map<String, List<String>> headers;
        private final int statusCode;

        public Response(int i2, InputStream inputStream, Map<String, ? extends List<String>> map) {
            this.statusCode = i2;
            this.body = inputStream;
            this.headers = asUnmodifiableCaseInsensitiveMap(map);
        }

        private static final Map<String, List<String>> asUnmodifiableCaseInsensitiveMap(Map<String, ? extends List<String>> map) {
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getKey().trim().length() != 0) {
                    treeMap.put(entry.getKey(), Collections.unmodifiableList(entry.getValue()));
                }
            }
            return Collections.unmodifiableMap(treeMap);
        }

        public InputStream getBody() {
            return this.body;
        }

        public Map<String, List<String>> getHeaders() {
            return this.headers;
        }

        public int getStatusCode() {
            return this.statusCode;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static abstract class Uploader {
        protected IOUtil.ProgressListener progressListener;

        public abstract void abort();

        public abstract void close();

        public abstract Response finish();

        public abstract OutputStream getBody();

        public void setProgressListener(IOUtil.ProgressListener progressListener) {
            this.progressListener = progressListener;
        }

        public void upload(File file) {
            try {
                upload(new FileInputStream(file));
            } catch (IOUtil.ReadException | IOUtil.WriteException e) {
                throw e.getCause();
            }
        }

        public void upload(InputStream inputStream) {
            OutputStream body = getBody();
            try {
                IOUtil.copyStreamToStream(inputStream, body);
            } finally {
                body.close();
            }
        }

        public void upload(InputStream inputStream, long j) {
            upload(IOUtil.limit(inputStream, j));
        }

        public void upload(byte[] bArr) {
            OutputStream body = getBody();
            try {
                body.write(bArr);
            } finally {
                body.close();
            }
        }
    }

    public abstract Response doGet(String str, Iterable<Header> iterable);

    public abstract Uploader startPost(String str, Iterable<Header> iterable);

    public Uploader startPostInStreamingMode(String str, Iterable<Header> iterable) {
        return startPost(str, iterable);
    }

    public abstract Uploader startPut(String str, Iterable<Header> iterable);
}
