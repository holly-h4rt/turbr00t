package org.jsoup.helper;

import i.jk;
import i.ob;
import i.si1;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Authenticator;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import org.jsoup.Connection;
import org.jsoup.helper.HttpConnection;
import org.jsoup.internal.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i extends h {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public HttpURLConnection f18457;

    /* JADX WARN: Type inference failed for: r4v14, types: [java.net.Authenticator, java.lang.Object, org.jsoup.helper.a] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static HttpURLConnection m11046(HttpConnection.Request request) {
        HashSet hashSet;
        HashSet hashSet2;
        SSLSocketFactory sslSocketFactory;
        Proxy proxy = request.proxy();
        HttpURLConnection httpURLConnection = (HttpURLConnection) (proxy == null ? request.url().openConnection() : request.url().openConnection(proxy));
        httpURLConnection.setRequestMethod(request.method().name());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setConnectTimeout(request.timeout());
        httpURLConnection.setReadTimeout(request.timeout() / 2);
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            SSLContext sSLContext = request.f18396;
            if (sSLContext != null) {
                sslSocketFactory = sSLContext.getSocketFactory();
            } else if (request.sslSocketFactory() != null) {
                sslSocketFactory = request.sslSocketFactory();
            }
            httpsURLConnection.setSSLSocketFactory(sslSocketFactory);
        }
        RequestAuthenticator requestAuthenticator = request.f18411;
        if (requestAuthenticator != null) {
            a.f18441.getClass();
            ThreadLocal threadLocal = ob.f10645;
            ?? authenticator = new Authenticator();
            authenticator.f18442 = 0;
            authenticator.f18443 = requestAuthenticator;
            threadLocal.set(authenticator);
        }
        if (request.method().hasBody()) {
            httpURLConnection.setDoOutput(true);
        }
        Map map = b.f18444;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<String, String> entry : request.cookies().entrySet()) {
            linkedHashSet.add(entry.getKey() + "=" + entry.getValue());
        }
        try {
            HashSet hashSet3 = null;
            for (Map.Entry<String, List<String>> entry2 : request.f18410.get(request.f18448.toURI(), b.f18444).entrySet()) {
                List<String> value = entry2.getValue();
                if (value != null && value.size() != 0) {
                    String key = entry2.getKey();
                    if ("Cookie".equals(key)) {
                        hashSet = hashSet3;
                        hashSet2 = linkedHashSet;
                    } else if ("Cookie2".equals(key)) {
                        hashSet2 = new HashSet();
                        hashSet = hashSet2;
                    }
                    hashSet2.addAll(value);
                    hashSet3 = hashSet;
                }
            }
            if (linkedHashSet.size() > 0) {
                httpURLConnection.addRequestProperty("Cookie", StringUtil.join(linkedHashSet, "; "));
            }
            if (hashSet3 != null && hashSet3.size() > 0) {
                httpURLConnection.addRequestProperty("Cookie2", StringUtil.join(hashSet3, "; "));
            }
            for (Map.Entry entry3 : request.multiHeaders().entrySet()) {
                Iterator it = ((List) entry3.getValue()).iterator();
                while (it.hasNext()) {
                    httpURLConnection.addRequestProperty((String) entry3.getKey(), (String) it.next());
                }
            }
            return httpURLConnection;
        } catch (URISyntaxException e) {
            MalformedURLException malformedURLException = new MalformedURLException(e.getMessage());
            malformedURLException.initCause(e);
            throw malformedURLException;
        }
    }

    @Override // org.jsoup.helper.h
    /* renamed from: ۦۖۨ */
    public final InputStream mo11044() {
        HttpURLConnection httpURLConnection = this.f18457;
        if (httpURLConnection == null) {
            jk.m6318("Not yet executed");
            return null;
        }
        InputStream errorStream = httpURLConnection.getErrorStream();
        HttpURLConnection httpURLConnection2 = this.f18457;
        return errorStream != null ? httpURLConnection2.getErrorStream() : httpURLConnection2.getInputStream();
    }

    @Override // org.jsoup.helper.h
    /* renamed from: ۦۖ۫ */
    public final HttpConnection.Response mo11045() {
        HttpConnection.Request request = this.f18456;
        try {
            HttpURLConnection m11046 = m11046(request);
            this.f18457 = m11046;
            m11046.connect();
            if (this.f18457.getDoOutput()) {
                try {
                    OutputStream outputStream = this.f18457.getOutputStream();
                    try {
                        HttpConnection.Response.m11031(request, outputStream);
                        if (outputStream != null) {
                            outputStream.close();
                        }
                    } finally {
                    }
                } catch (IOException e) {
                    this.f18457.disconnect();
                    throw e;
                }
            }
            HttpConnection.Response response = new HttpConnection.Response(request);
            response.f18423 = this;
            response.f18447 = Connection.Method.valueOf(this.f18457.getRequestMethod());
            response.f18448 = this.f18457.getURL();
            response.f18421 = this.f18457.getResponseCode();
            String responseMessage = this.f18457.getResponseMessage();
            response.f18424 = responseMessage;
            if (responseMessage == null) {
                response.f18424 = "";
            }
            response.f18418 = this.f18457.getContentType();
            response.f18415 = this.f18457.getContentLength();
            HttpURLConnection httpURLConnection = this.f18457;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i2 = 0;
            while (true) {
                String headerFieldKey = httpURLConnection.getHeaderFieldKey(i2);
                String headerField = httpURLConnection.getHeaderField(i2);
                if (headerFieldKey == null && headerField == null) {
                    response.m11034(linkedHashMap, this.f18455);
                    return response;
                }
                i2++;
                if (headerFieldKey != null && headerField != null) {
                    ((List) linkedHashMap.computeIfAbsent(headerFieldKey, new si1(23))).add(headerField);
                }
            }
        } catch (IOException e2) {
            HttpURLConnection httpURLConnection2 = this.f18457;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
                this.f18457 = null;
            }
            throw e2;
        }
    }
}
