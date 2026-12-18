package com.dropbox.core;

import com.dropbox.core.ApiErrorResponse;
import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.util.IOUtil;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.util.StringUtil;
import com.dropbox.core.v2.auth.AccessError;
import com.dropbox.core.v2.auth.AuthError;
import com.dropbox.core.v2.callbacks.DbxGlobalCallbackFactory;
import com.dropbox.core.v2.common.PathRoot;
import com.dropbox.core.v2.common.PathRootError;
import i.d61;
import i.f30;
import i.h61;
import i.jk;
import i.vs1;
import i.zw1;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.CharacterCodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DbxRequestUtil {
    private static final Random RAND = new Random();
    public static DbxGlobalCallbackFactory sharedCallbackFactory;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static abstract class RequestMaker<T, E extends Throwable> {
        public abstract T run();
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static abstract class ResponseHandler<T> {
        public abstract T handle(HttpRequestor.Response response);
    }

    public static List<HttpRequestor.Header> addAuthHeader(List<HttpRequestor.Header> list, String str) {
        if (str == null) {
            jk.m6313("accessToken");
            return null;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(new HttpRequestor.Header("Authorization", "Bearer ".concat(str)));
        return list;
    }

    public static List<HttpRequestor.Header> addBasicAuthHeader(List<HttpRequestor.Header> list, String str, String str2) {
        String str3;
        if (str == null) {
            str3 = "username";
        } else {
            if (str2 != null) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(new HttpRequestor.Header("Authorization", f30.m5292("Basic ", StringUtil.base64Encode(StringUtil.stringToUtf8(str + ":" + str2)))));
                return list;
            }
            str3 = "password";
        }
        jk.m6313(str3);
        return null;
    }

    public static List<HttpRequestor.Header> addPathRootHeader(List<HttpRequestor.Header> list, PathRoot pathRoot) {
        if (pathRoot != null) {
            if (list == null) {
                list = new ArrayList<>();
            }
            list.add(new HttpRequestor.Header("Dropbox-API-Path-Root", pathRoot.toString()));
        }
        return list;
    }

    public static List<HttpRequestor.Header> addSelectAdminHeader(List<HttpRequestor.Header> list, String str) {
        if (str == null) {
            jk.m6313("adminId");
            return null;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(new HttpRequestor.Header("Dropbox-API-Select-Admin", str));
        return list;
    }

    public static List<HttpRequestor.Header> addSelectUserHeader(List<HttpRequestor.Header> list, String str) {
        if (str == null) {
            jk.m6313("memberId");
            return null;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(new HttpRequestor.Header("Dropbox-API-Select-User", str));
        return list;
    }

    public static List<HttpRequestor.Header> addUserAgentHeader(List<HttpRequestor.Header> list, DbxRequestConfig dbxRequestConfig, String str) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(buildUserAgentHeader(dbxRequestConfig, str));
        return list;
    }

    public static List<HttpRequestor.Header> addUserLocaleHeader(List<HttpRequestor.Header> list, DbxRequestConfig dbxRequestConfig) {
        if (dbxRequestConfig.getUserLocale() != null) {
            if (list == null) {
                list = new ArrayList<>();
            }
            list.add(new HttpRequestor.Header("Dropbox-API-User-Locale", dbxRequestConfig.getUserLocale()));
        }
        return list;
    }

    public static String buildUri(String str, String str2) {
        try {
            return new URI("https", str, "/" + str2, null).toASCIIString();
        } catch (URISyntaxException e) {
            throw LangUtil.mkAssert("URI creation failed, host=" + StringUtil.jq(str) + ", path=" + StringUtil.jq(str2), e);
        }
    }

    public static String buildUrlWithParams(String str, String str2, String str3, String[] strArr) {
        return buildUri(str2, str3) + "?" + encodeUrlParams(str, strArr);
    }

    public static HttpRequestor.Header buildUserAgentHeader(DbxRequestConfig dbxRequestConfig, String str) {
        return new HttpRequestor.Header("User-Agent", dbxRequestConfig.getClientIdentifier() + " " + str + "/7.0.0");
    }

    private static List<HttpRequestor.Header> copyHeaders(List<HttpRequestor.Header> list) {
        return list == null ? new ArrayList() : new ArrayList(list);
    }

    public static <T> T doGet(final DbxRequestConfig dbxRequestConfig, final String str, final String str2, final String str3, final String str4, final String[] strArr, final List<HttpRequestor.Header> list, final ResponseHandler<T> responseHandler) {
        return (T) runAndRetry(dbxRequestConfig.getMaxRetries(), new RequestMaker<T, DbxException>() { // from class: com.dropbox.core.DbxRequestUtil.1
            @Override // com.dropbox.core.DbxRequestUtil.RequestMaker
            public T run() {
                HttpRequestor.Response startGet = DbxRequestUtil.startGet(DbxRequestConfig.this, str, str2, str3, str4, strArr, list);
                try {
                    T t = (T) responseHandler.handle(startGet);
                    try {
                        startGet.getBody().close();
                        return t;
                    } catch (IOException e) {
                        throw new NetworkIOException(e);
                    }
                } catch (Throwable th) {
                    try {
                        startGet.getBody().close();
                        throw th;
                    } catch (IOException e2) {
                        throw new NetworkIOException(e2);
                    }
                }
            }
        });
    }

    public static <T> T doPost(DbxRequestConfig dbxRequestConfig, String str, String str2, String str3, String str4, String[] strArr, List<HttpRequestor.Header> list, ResponseHandler<T> responseHandler) {
        return (T) doPostNoAuth(dbxRequestConfig, str2, str3, str4, strArr, addAuthHeader(copyHeaders(list), str), responseHandler);
    }

    public static <T> T doPostNoAuth(final DbxRequestConfig dbxRequestConfig, final String str, final String str2, final String str3, final String[] strArr, final List<HttpRequestor.Header> list, final ResponseHandler<T> responseHandler) {
        return (T) runAndRetry(dbxRequestConfig.getMaxRetries(), new RequestMaker<T, DbxException>() { // from class: com.dropbox.core.DbxRequestUtil.2
            @Override // com.dropbox.core.DbxRequestUtil.RequestMaker
            public T run() {
                return (T) DbxRequestUtil.finishResponse(DbxRequestUtil.startPostNoAuth(DbxRequestConfig.this, str, str2, str3, strArr, list), responseHandler);
            }
        });
    }

    public static String encodeUrlParam(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw LangUtil.mkAssert("UTF-8 should always be supported", e);
        }
    }

    private static String encodeUrlParams(String str, String[] strArr) {
        String str2;
        String m9731;
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append("locale=");
            sb.append(encodeUrlParam(str));
            str2 = "&";
        } else {
            str2 = "";
        }
        if (strArr != null) {
            int length = strArr.length;
            if (length % 2 == 0) {
                for (int i2 = 0; i2 < length; i2 += 2) {
                    String str3 = strArr[i2];
                    String str4 = strArr[i2 + 1];
                    if (str3 != null) {
                        if (str4 != null) {
                            sb.append(str2);
                            sb.append(encodeUrlParam(str3));
                            sb.append("=");
                            sb.append(encodeUrlParam(str4));
                            str2 = "&";
                        }
                    } else {
                        m9731 = f30.m5269(i2, "params[", "] is null");
                    }
                }
            } else {
                m9731 = vs1.m9731(new StringBuilder("'params.length' is "), length, "; expecting a multiple of two");
            }
            jk.m6316(m9731);
            return null;
        }
        return sb.toString();
    }

    public static <T> T finishResponse(HttpRequestor.Response response, ResponseHandler<T> responseHandler) {
        try {
            return responseHandler.handle(response);
        } finally {
            if (response != null) {
                IOUtil.closeInput(response.getBody());
            }
        }
    }

    public static String getContentType(HttpRequestor.Response response) {
        return getFirstHeaderMaybe(response, HttpConnection.CONTENT_TYPE);
    }

    public static String getFirstHeader(HttpRequestor.Response response, String str) {
        List<String> list = response.getHeaders().get(str);
        if (list == null || list.isEmpty()) {
            throw new BadResponseException(getRequestId(response), f30.m5288("missing HTTP header \"", str, "\""));
        }
        return list.get(0);
    }

    public static String getFirstHeaderMaybe(HttpRequestor.Response response, String str) {
        List<String> list = response.getHeaders().get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static String getRequestId(HttpRequestor.Response response) {
        return getFirstHeaderMaybe(response, "X-Dropbox-Request-Id");
    }

    public static byte[] loadErrorBody(HttpRequestor.Response response) {
        if (response.getBody() == null) {
            return new byte[0];
        }
        try {
            return IOUtil.slurp(response.getBody(), 4096);
        } catch (IOException e) {
            throw new NetworkIOException(e);
        }
    }

    private static String messageFromResponse(HttpRequestor.Response response, String str) {
        return parseErrorBody(str, response.getStatusCode(), loadErrorBody(response));
    }

    public static String parseErrorBody(String str, int i2, byte[] bArr) {
        try {
            return StringUtil.utf8ToString(bArr);
        } catch (CharacterCodingException e) {
            StringBuilder m10439 = zw1.m10439(i2, "Got non-UTF8 response body: ", ": ");
            m10439.append(e.getMessage());
            throw new BadResponseException(str, m10439.toString());
        }
    }

    public static <T> T readJsonFromErrorMessage(StoneSerializer<T> stoneSerializer, String str, String str2) {
        return new ApiErrorResponse.Serializer(stoneSerializer).deserialize(str).getError();
    }

    public static <T> T readJsonFromResponse(JsonReader<T> jsonReader, HttpRequestor.Response response) {
        try {
            return jsonReader.readFully(response.getBody());
        } catch (JsonReadException e) {
            throw new BadResponseException(getRequestId(response), "error in response JSON: " + e.getMessage(), e);
        } catch (IOException e2) {
            throw new NetworkIOException(e2);
        }
    }

    public static List<HttpRequestor.Header> removeAuthHeader(List<HttpRequestor.Header> list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (HttpRequestor.Header header : list) {
            if ("Authorization".equals(header.getKey())) {
                arrayList.add(header);
            }
        }
        list.removeAll(arrayList);
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T, E extends Throwable> T runAndRetry(int i2, RequestMaker<T, E> requestMaker) {
        long j;
        ServerException serverException;
        int i3 = 0;
        while (true) {
            try {
                return requestMaker.run();
            } catch (RetryException e) {
                j = e.getBackoffMillis();
                serverException = e;
                if (i3 < i2) {
                    throw serverException;
                }
                long nextInt = j + RAND.nextInt(1000);
                if (nextInt > 0) {
                    try {
                        Thread.sleep(nextInt);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                i3++;
            } catch (ServerException e2) {
                j = 0;
                serverException = e2;
                if (i3 < i2) {
                }
            }
            i3++;
        }
    }

    public static HttpRequestor.Response startGet(DbxRequestConfig dbxRequestConfig, String str, String str2, String str3, String str4, String[] strArr, List<HttpRequestor.Header> list) {
        List<HttpRequestor.Header> addAuthHeader = addAuthHeader(addUserAgentHeader(copyHeaders(list), dbxRequestConfig, str2), str);
        try {
            return dbxRequestConfig.getHttpRequestor().doGet(buildUrlWithParams(dbxRequestConfig.getUserLocale(), str3, str4, strArr), addAuthHeader);
        } catch (IOException e) {
            throw new NetworkIOException(e);
        }
    }

    public static HttpRequestor.Response startPostNoAuth(DbxRequestConfig dbxRequestConfig, String str, String str2, String str3, String[] strArr, List<HttpRequestor.Header> list) {
        byte[] stringToUtf8 = StringUtil.stringToUtf8(encodeUrlParams(dbxRequestConfig.getUserLocale(), strArr));
        List<HttpRequestor.Header> copyHeaders = copyHeaders(list);
        copyHeaders.add(new HttpRequestor.Header(HttpConnection.CONTENT_TYPE, "application/x-www-form-urlencoded; charset=utf-8"));
        return startPostRaw(dbxRequestConfig, str, str2, str3, stringToUtf8, copyHeaders);
    }

    public static HttpRequestor.Response startPostRaw(DbxRequestConfig dbxRequestConfig, String str, String str2, String str3, byte[] bArr, List<HttpRequestor.Header> list) {
        String buildUri = buildUri(str2, str3);
        List<HttpRequestor.Header> addUserAgentHeader = addUserAgentHeader(copyHeaders(list), dbxRequestConfig, str);
        addUserAgentHeader.add(new HttpRequestor.Header("Content-Length", Integer.toString(bArr.length)));
        try {
            HttpRequestor.Uploader startPost = dbxRequestConfig.getHttpRequestor().startPost(buildUri, addUserAgentHeader);
            try {
                startPost.upload(bArr);
                return startPost.finish();
            } finally {
                startPost.close();
            }
        } catch (IOException e) {
            throw new NetworkIOException(e);
        }
    }

    public static HttpRequestor.Uploader startPut(DbxRequestConfig dbxRequestConfig, String str, String str2, String str3, String str4, String[] strArr, List<HttpRequestor.Header> list) {
        List<HttpRequestor.Header> addAuthHeader = addAuthHeader(addUserAgentHeader(copyHeaders(list), dbxRequestConfig, str2), str);
        try {
            return dbxRequestConfig.getHttpRequestor().startPut(buildUrlWithParams(dbxRequestConfig.getUserLocale(), str3, str4, strArr), addAuthHeader);
        } catch (IOException e) {
            throw new NetworkIOException(e);
        }
    }

    public static String[] toParamsArray(Map<String, String> map) {
        String[] strArr = new String[map.size() << 1];
        int i2 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            strArr[i2] = entry.getKey();
            strArr[i2 + 1] = entry.getValue();
            i2 += 2;
        }
        return strArr;
    }

    public static DbxException unexpectedStatus(HttpRequestor.Response response) {
        return unexpectedStatus(response, null);
    }

    public static DbxException unexpectedStatus(HttpRequestor.Response response, String str) {
        DbxException badRequestException;
        String requestId = getRequestId(response);
        int statusCode = response.getStatusCode();
        if (statusCode == 400) {
            badRequestException = new BadRequestException(requestId, messageFromResponse(response, requestId));
        } else if (statusCode != 401) {
            if (statusCode == 403) {
                try {
                    ApiErrorResponse deserialize = new ApiErrorResponse.Serializer(AccessError.Serializer.INSTANCE).deserialize(response.getBody());
                    badRequestException = new AccessErrorException(requestId, deserialize.getUserMessage() != null ? deserialize.getUserMessage().toString() : null, (AccessError) deserialize.getError());
                } catch (h61 e) {
                    throw new BadResponseException(requestId, "Bad JSON: ".concat(e.getMessage()), e);
                } catch (IOException e2) {
                    throw new NetworkIOException(e2);
                }
            } else if (statusCode == 422) {
                try {
                    ApiErrorResponse deserialize2 = new ApiErrorResponse.Serializer(PathRootError.Serializer.INSTANCE).deserialize(response.getBody());
                    badRequestException = new PathRootErrorException(requestId, deserialize2.getUserMessage() != null ? deserialize2.getUserMessage().toString() : null, (PathRootError) deserialize2.getError());
                } catch (h61 e3) {
                    throw new BadResponseException(requestId, "Bad JSON: ".concat(e3.getMessage()), e3);
                } catch (IOException e4) {
                    throw new NetworkIOException(e4);
                }
            } else if (statusCode == 429) {
                try {
                    badRequestException = new RateLimitException(requestId, null, Integer.parseInt(getFirstHeader(response, "Retry-After")), TimeUnit.SECONDS);
                } catch (NumberFormatException unused) {
                    badRequestException = new BadResponseException(requestId, "Invalid value for HTTP header: \"Retry-After\"");
                }
            } else if (statusCode == 500) {
                badRequestException = new ServerException(requestId, null);
            } else if (statusCode != 503) {
                badRequestException = new BadResponseCodeException(requestId, "unexpected HTTP status code: " + response.getStatusCode() + ": null", response.getStatusCode());
            } else {
                String firstHeaderMaybe = getFirstHeaderMaybe(response, "Retry-After");
                if (firstHeaderMaybe != null) {
                    try {
                        if (!firstHeaderMaybe.trim().isEmpty()) {
                            badRequestException = new RetryException(requestId, null, Integer.parseInt(firstHeaderMaybe), TimeUnit.SECONDS);
                        }
                    } catch (NumberFormatException unused2) {
                        badRequestException = new BadResponseException(requestId, "Invalid value for HTTP header: \"Retry-After\"");
                    }
                }
                badRequestException = new RetryException(requestId, null);
            }
        } else {
            String messageFromResponse = messageFromResponse(response, requestId);
            if (messageFromResponse.isEmpty()) {
                badRequestException = new InvalidAccessTokenException(requestId, messageFromResponse, AuthError.INVALID_ACCESS_TOKEN);
            } else {
                try {
                    badRequestException = new InvalidAccessTokenException(requestId, messageFromResponse, (AuthError) new ApiErrorResponse.Serializer(AuthError.Serializer.INSTANCE).deserialize(messageFromResponse).getError());
                } catch (d61 e5) {
                    throw new BadResponseException(requestId, "Bad JSON: ".concat(e5.getMessage()), e5);
                }
            }
        }
        DbxGlobalCallbackFactory dbxGlobalCallbackFactory = sharedCallbackFactory;
        if (dbxGlobalCallbackFactory != null) {
            dbxGlobalCallbackFactory.createNetworkErrorCallback(str).onNetworkError(badRequestException);
        }
        return badRequestException;
    }
}
