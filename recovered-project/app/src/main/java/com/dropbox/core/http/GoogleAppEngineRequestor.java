package com.dropbox.core.http;

import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.util.IOUtil;
import com.google.appengine.api.urlfetch.FetchOptions;
import com.google.appengine.api.urlfetch.HTTPHeader;
import com.google.appengine.api.urlfetch.HTTPMethod;
import com.google.appengine.api.urlfetch.HTTPRequest;
import com.google.appengine.api.urlfetch.HTTPResponse;
import com.google.appengine.api.urlfetch.URLFetchService;
import com.google.appengine.api.urlfetch.URLFetchServiceFactory;
import i.jk;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GoogleAppEngineRequestor extends HttpRequestor {
    private final FetchOptions options;
    private final URLFetchService service;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class FetchServiceUploader extends HttpRequestor.Uploader {
        private final ByteArrayOutputStream body;
        private HTTPRequest request;
        private final URLFetchService service;

        public FetchServiceUploader(URLFetchService uRLFetchService, HTTPRequest hTTPRequest, ByteArrayOutputStream byteArrayOutputStream) {
            this.service = uRLFetchService;
            this.request = hTTPRequest;
            this.body = byteArrayOutputStream;
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public void abort() {
            if (this.request != null) {
                close();
            } else {
                jk.m6318("Uploader already closed.");
            }
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public void close() {
            if (this.request != null) {
                try {
                    this.body.close();
                } catch (IOException unused) {
                }
                this.request = null;
            }
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public HttpRequestor.Response finish() {
            HTTPRequest hTTPRequest = this.request;
            if (hTTPRequest == null) {
                jk.m6318("Uploader already closed.");
                return null;
            }
            hTTPRequest.setPayload(this.body.toByteArray());
            HttpRequestor.Response requestorResponse = GoogleAppEngineRequestor.toRequestorResponse(this.service.fetch(this.request));
            close();
            IOUtil.ProgressListener progressListener = this.progressListener;
            if (progressListener == null) {
                return requestorResponse;
            }
            progressListener.onProgress(this.request.getPayload().length);
            return requestorResponse;
        }

        @Override // com.dropbox.core.http.HttpRequestor.Uploader
        public OutputStream getBody() {
            return this.body;
        }
    }

    public GoogleAppEngineRequestor() {
        this(newDefaultOptions());
    }

    public GoogleAppEngineRequestor(FetchOptions fetchOptions) {
        this(fetchOptions, URLFetchServiceFactory.getURLFetchService());
    }

    public GoogleAppEngineRequestor(FetchOptions fetchOptions, URLFetchService uRLFetchService) {
        if (fetchOptions == null) {
            jk.m6313("options");
            throw null;
        }
        if (uRLFetchService == null) {
            jk.m6313("service");
            throw null;
        }
        this.options = fetchOptions;
        this.service = uRLFetchService;
    }

    public static FetchOptions newDefaultOptions() {
        return FetchOptions.Builder.withDefaults().validateCertificate().doNotFollowRedirects().disallowTruncate().setDeadline(Double.valueOf((HttpRequestor.DEFAULT_CONNECT_TIMEOUT_MILLIS + HttpRequestor.DEFAULT_READ_TIMEOUT_MILLIS) / 1000.0d));
    }

    private HTTPRequest newRequest(String str, HTTPMethod hTTPMethod, Iterable<HttpRequestor.Header> iterable) {
        HTTPRequest hTTPRequest = new HTTPRequest(new URL(str), hTTPMethod, this.options);
        for (HttpRequestor.Header header : iterable) {
            hTTPRequest.addHeader(new HTTPHeader(header.getKey(), header.getValue()));
        }
        return hTTPRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HttpRequestor.Response toRequestorResponse(HTTPResponse hTTPResponse) {
        HashMap hashMap = new HashMap();
        for (HTTPHeader hTTPHeader : hTTPResponse.getHeadersUncombined()) {
            List list = (List) hashMap.get(hTTPHeader.getName());
            if (list == null) {
                list = new ArrayList();
                hashMap.put(hTTPHeader.getName(), list);
            }
            list.add(hTTPHeader.getValue());
        }
        return new HttpRequestor.Response(hTTPResponse.getResponseCode(), new ByteArrayInputStream(hTTPResponse.getContent()), hashMap);
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public HttpRequestor.Response doGet(String str, Iterable<HttpRequestor.Header> iterable) {
        return toRequestorResponse(this.service.fetch(newRequest(str, HTTPMethod.GET, iterable)));
    }

    public FetchOptions getOptions() {
        return this.options;
    }

    public URLFetchService getService() {
        return this.service;
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public HttpRequestor.Uploader startPost(String str, Iterable<HttpRequestor.Header> iterable) {
        return new FetchServiceUploader(this.service, newRequest(str, HTTPMethod.POST, iterable), new ByteArrayOutputStream());
    }

    @Override // com.dropbox.core.http.HttpRequestor
    public HttpRequestor.Uploader startPut(String str, Iterable<HttpRequestor.Header> iterable) {
        return new FetchServiceUploader(this.service, newRequest(str, HTTPMethod.POST, iterable), new ByteArrayOutputStream());
    }
}
