package acr.browser.lightning.constant;

import acr.browser.lightning.app.IDMContextWrapper;
import acr.browser.lightning.view.LightningView;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.bk1;
import i.d43;
import i.i52;
import i.vk0;
import i.vs1;
import i.w52;
import i.z42;
import i.zw1;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class StartPageReverseImageUploader {
    private static final long MAX_START_PAGE_REVERSE_IMAGE_UPLOAD_BYTES = 12582912;
    private static final String SOGOU_INDEX_URL = "https://pic.sogou.com/";
    private static final long SOGOU_MAX_IMAGE_UPLOAD_BYTES = 10485760;
    private static final String SOGOU_RESULT_URL_PREFIX = "https://ris.sogou.com/ris?flag=1&&from=pic_result_list&query=";
    private static final String SOGOU_UPLOAD_URL_PREFIX = "https://pic.sogou.com/pic/upload_pic.jsp?uuid=";
    private static final Pattern SOGOU_UUID_PATTERN = Pattern.compile("\"uuid\"\\s*:\\s*\"([^\"]+)\"");
    private static final int START_PAGE_REVERSE_IMAGE_TIMEOUT_MS = 60000;
    private static final int STREAM_BUFFER_SIZE = 32768;
    private static final String TINEYE_REFERER = "https://tineye.com/";
    private static final String TINEYE_RESULT_URL_PREFIX = "https://tineye.com/search/";
    private static final String TINEYE_UPLOAD_URL = "https://tineye.com/api/v1/result_json/";
    private static final String YANDEX_REFERER = "https://yandex.com/images/search?rpt=imageview";
    private static final String YANDEX_RESULT_URL_PREFIX = "https://yandex.com/images/search?rpt=imageview&url=";
    private static final String YANDEX_UPLOAD_REQUEST_JSON = "{\"blocks\":[{\"block\":\"b-page_type_search-by-image__link\"}]}";
    private static final String YANDEX_UPLOAD_URL = "https://yandex.com/images/search?rpt=imageview&format=json&request=";

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ImageUploadInfo {
        final String fileName;
        final String mimeType;
        final long size;
        final Uri uri;

        public ImageUploadInfo(Uri uri, String str, String str2, long j) {
            this.uri = uri;
            this.fileName = str;
            this.mimeType = str2;
            this.size = j;
        }

        public static ImageUploadInfo from(Context context, Uri uri, long j) {
            String localizedString;
            long resolveSize = resolveSize(context, uri);
            if (resolveSize <= j) {
                String resolveDisplayName = resolveDisplayName(context, uri);
                String m4572 = d43.m4572(context, uri, resolveDisplayName, 0);
                if (TextUtils.isEmpty(m4572)) {
                    m4572 = "image/jpeg";
                }
                String str = m4572;
                if (str.toLowerCase(Locale.ROOT).startsWith("image/")) {
                    if (TextUtils.isEmpty(resolveDisplayName)) {
                        resolveDisplayName = StartPageReverseImageUploader.resolveFallbackFileName(uri, str);
                    }
                    return new ImageUploadInfo(uri, StartPageReverseImageUploader.sanitizeContentDispositionFilename(resolveDisplayName), str, resolveSize);
                }
                localizedString = StartPageReverseImageUploader.localizedString(context, R.string.start_page_reverse_image_not_image, new Object[0]);
            } else {
                localizedString = StartPageReverseImageUploader.localizedString(context, R.string.start_page_reverse_image_too_large, new Object[0]);
            }
            vk0.m9708(localizedString);
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0064, code lost:
        
            if (android.text.TextUtils.isEmpty(r7) != false) goto L32;
         */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0057  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static String resolveDisplayName(Context context, Uri uri) {
            Uri uri2;
            int columnIndex;
            String path;
            String str;
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                try {
                    uri2 = uri;
                    try {
                        Cursor query = context.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                        if (query != null) {
                            try {
                                if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_display_name")) >= 0) {
                                    String string = query.getString(columnIndex);
                                    if (!TextUtils.isEmpty(string)) {
                                        query.close();
                                        return string;
                                    }
                                }
                            } finally {
                            }
                        }
                        if (query != null) {
                            query.close();
                        }
                    } catch (SecurityException unused) {
                    }
                } catch (SecurityException unused2) {
                }
                path = uri2.getPath();
                if (!TextUtils.isEmpty(path)) {
                    str = new File(path).getName();
                }
                str = null;
                return str;
            }
            uri2 = uri;
            path = uri2.getPath();
            if (!TextUtils.isEmpty(path)) {
            }
            str = null;
            return str;
        }

        private static long resolveSize(Context context, Uri uri) {
            int columnIndex;
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                String path = uri.getPath();
                if (!TextUtils.isEmpty(path)) {
                    File file = new File(path);
                    if (file.isFile()) {
                        return file.length();
                    }
                }
            }
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                try {
                    Cursor query = context.getContentResolver().query(uri, new String[]{"_size"}, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_size")) >= 0 && !query.isNull(columnIndex)) {
                                long j = query.getLong(columnIndex);
                                query.close();
                                return j;
                            }
                        } finally {
                        }
                    }
                    if (query != null) {
                        query.close();
                    }
                } catch (SecurityException unused) {
                }
            }
            return -1L;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class MultipartImageRequestBody implements i52 {
        private final Context context;
        private final ImageUploadInfo image;
        private final long maxBytes;
        private final bk1 mediaType;
        private final byte[] prefix;
        private final UploadProgressListener progressListener;
        private final byte[] suffix;

        public MultipartImageRequestBody(Context context, ImageUploadInfo imageUploadInfo, String str, String str2, long j, UploadProgressListener uploadProgressListener) {
            this.context = context.getApplicationContext();
            this.image = imageUploadInfo;
            this.maxBytes = j;
            this.progressListener = uploadProgressListener;
            this.mediaType = bk1.parse("multipart/form-data; boundary=" + str);
            StringBuilder m10437 = zw1.m10437("--", str, "\r\nContent-Disposition: form-data; name=\"", str2, "\"; filename=\"");
            m10437.append(imageUploadInfo.fileName);
            m10437.append("\"\r\nContent-Type: ");
            String m9757 = vs1.m9757(m10437, imageUploadInfo.mimeType, "\r\n\r\n");
            Charset charset = StandardCharsets.UTF_8;
            this.prefix = m9757.getBytes(charset);
            this.suffix = ("\r\n--" + str + "--\r\n").getBytes(charset);
        }

        private void notifyProgress(int i2) {
            UploadProgressListener uploadProgressListener = this.progressListener;
            if (uploadProgressListener != null) {
                uploadProgressListener.onUploadProgress(Math.max(1, Math.min(96, i2)));
            }
        }

        @Override // i.i52
        public long contentLength() {
            long j = this.image.size;
            if (j >= 0) {
                return this.prefix.length + j + this.suffix.length;
            }
            return -1L;
        }

        @Override // i.i52
        public List<byte[]> getAdditionalContent() {
            return null;
        }

        @Override // i.i52
        public byte[] getContent() {
            return null;
        }

        @Override // i.i52
        public bk1 getContentType() {
            return this.mediaType;
        }

        public i52 setAdditionalContent(List<byte[]> list) {
            return this;
        }

        @Override // i.i52
        public void writeTo(OutputStream outputStream) {
            outputStream.write(this.prefix);
            notifyProgress(1);
            byte[] bArr = new byte[StartPageReverseImageUploader.STREAM_BUFFER_SIZE];
            InputStream openInputStream = this.context.getContentResolver().openInputStream(this.image.uri);
            try {
                if (openInputStream == null) {
                    throw new IOException(StartPageReverseImageUploader.localizedString(this.context, R.string.start_page_reverse_image_open_failed, new Object[0]));
                }
                long j = 0;
                while (true) {
                    int read = openInputStream.read(bArr);
                    if (read == -1) {
                        openInputStream.close();
                        outputStream.write(this.suffix);
                        notifyProgress(96);
                        return;
                    } else {
                        j += read;
                        if (j > this.maxBytes) {
                            throw new IOException(StartPageReverseImageUploader.localizedString(this.context, R.string.start_page_reverse_image_too_large, new Object[0]));
                        }
                        outputStream.write(bArr, 0, read);
                        long j2 = this.image.size;
                        if (j2 > 0) {
                            notifyProgress((int) Math.min(95L, Math.max(1L, (j * 95) / j2)));
                        }
                    }
                }
            } catch (Throwable th) {
                if (openInputStream != null) {
                    try {
                        openInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface UploadProgressListener {
        void onUploadProgress(int i2);
    }

    private StartPageReverseImageUploader() {
    }

    private static boolean isHttpUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.startsWith("http://") || lowerCase.startsWith("https://");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String localizedString(Context context, int i2, Object... objArr) {
        return IDMContextWrapper.wrapWithAppLanguage(context).getString(i2, objArr);
    }

    private static String parseSogouUuid(Context context, String str) {
        String localizedString;
        Matcher matcher = SOGOU_UUID_PATTERN.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            if (!TextUtils.isEmpty(group)) {
                return group;
            }
            localizedString = localizedString(context, R.string.start_page_reverse_image_invalid_response, "Sogou");
        } else {
            localizedString = localizedString(context, R.string.start_page_reverse_image_invalid_response, "Sogou");
        }
        vk0.m9708(localizedString);
        return null;
    }

    private static String parseTinEyeQueryHash(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("query_hash", "");
        if (TextUtils.isEmpty(optString)) {
            optString = jSONObject.optString("queryHash", "");
        }
        return optString != null ? optString.trim() : "";
    }

    private static String parseYandexResultUrl(Context context, String str) {
        String localizedString;
        JSONObject optJSONObject;
        JSONArray optJSONArray = new JSONObject(str).optJSONArray("blocks");
        if (optJSONArray != null) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i2);
                if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("params")) != null) {
                    String trim = optJSONObject.optString("originalImageUrl", "").trim();
                    String trim2 = optJSONObject.optString("cbirId", "").trim();
                    if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                        return YANDEX_RESULT_URL_PREFIX + Uri.encode(trim) + "&cbir_id=" + Uri.encode(trim2);
                    }
                }
            }
            localizedString = localizedString(context, R.string.start_page_reverse_image_invalid_response, "Yandex");
        } else {
            localizedString = localizedString(context, R.string.start_page_reverse_image_invalid_response, "Yandex");
        }
        vk0.m9708(localizedString);
        return null;
    }

    private static String readResponseBody(Context context, w52 w52Var, String str) {
        if (w52Var.mo8329()) {
            return new String(w52Var.mo8332(), StandardCharsets.UTF_8);
        }
        vk0.m9708(localizedString(context, R.string.start_page_reverse_image_upload_failed_http, str, Integer.valueOf(w52Var.mo8313())));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String resolveFallbackFileName(Uri uri, String str) {
        String path = uri.getPath();
        if (!TextUtils.isEmpty(path)) {
            String name = new File(path).getName();
            if (!TextUtils.isEmpty(name)) {
                return name;
            }
        }
        return "image/png".equalsIgnoreCase(str) ? "image.png" : "image/webp".equalsIgnoreCase(str) ? "image.webp" : "image/gif".equalsIgnoreCase(str) ? "image.gif" : "image.jpg";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String sanitizeContentDispositionFilename(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\"' || charAt == '\\' || charAt == '\r' || charAt == '\n' || Character.isISOControl(charAt)) {
                charAt = '_';
            }
            sb.append(charAt);
        }
        String trim = sb.toString().trim();
        return TextUtils.isEmpty(trim) ? "image" : trim;
    }

    public static String uploadImage(Context context, int i2, Uri uri, String str, boolean z) {
        return uploadImage(context, i2, uri, str, z, null);
    }

    public static String uploadImage(Context context, int i2, Uri uri, String str, boolean z, UploadProgressListener uploadProgressListener) {
        if (i2 == 2) {
            return uploadYandexImage(context, uri, str, z, uploadProgressListener);
        }
        if (i2 == 4) {
            return uploadSogouImage(context, uri, str, z, uploadProgressListener);
        }
        if (i2 == 5) {
            return uploadTinEyeImage(context, uri, str, z, uploadProgressListener);
        }
        vk0.m9708(localizedString(context, R.string.start_page_reverse_image_unsupported_provider, new Object[0]));
        return null;
    }

    private static String uploadSogouImage(Context context, Uri uri, String str, boolean z, UploadProgressListener uploadProgressListener) {
        w52 w52Var;
        w52 w52Var2;
        Context applicationContext = context.getApplicationContext();
        String m4429 = d43.m4429(str, d43.m4573(applicationContext));
        ImageUploadInfo from = ImageUploadInfo.from(applicationContext, uri, SOGOU_MAX_IMAGE_UPLOAD_BYTES);
        try {
            z42 z42Var = new z42();
            TreeMap treeMap = z42Var.f17140;
            z42Var.m10301(SOGOU_INDEX_URL);
            treeMap.put("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
            treeMap.put(LightningView.HEADER_REFERER, SOGOU_INDEX_URL);
            treeMap.put("User-Agent", m4429);
            z42Var.f17136 = START_PAGE_REVERSE_IMAGE_TIMEOUT_MS;
            z42Var.m10310("GET", null);
            w52 execute = d43.m4589(z).mo8060(z42Var.m10313()).execute();
            try {
                if (execute == null) {
                    throw new IOException(localizedString(applicationContext, R.string.start_page_reverse_image_empty_response, "Sogou"));
                }
                String readResponseBody = readResponseBody(applicationContext, execute, "Sogou");
                String mo8314 = execute.mo8314(d43.m4480(SOGOU_INDEX_URL));
                String parseSogouUuid = parseSogouUuid(applicationContext, readResponseBody);
                execute.close();
                String str2 = "----1DMStartPageSogou" + UUID.randomUUID().toString().replace("-", "");
                try {
                    z42 z42Var2 = new z42();
                    TreeMap treeMap2 = z42Var2.f17140;
                    z42Var2.m10301(SOGOU_UPLOAD_URL_PREFIX + Uri.encode(parseSogouUuid));
                    treeMap2.put("Accept", "text/plain, */*; q=0.01");
                    treeMap2.put("Origin", "https://pic.sogou.com");
                    treeMap2.put(LightningView.HEADER_REFERER, SOGOU_INDEX_URL);
                    treeMap2.put("User-Agent", m4429);
                    z42Var2.f17136 = START_PAGE_REVERSE_IMAGE_TIMEOUT_MS;
                    z42Var2.m10310("POST", new MultipartImageRequestBody(applicationContext, from, str2, "pic_path", SOGOU_MAX_IMAGE_UPLOAD_BYTES, uploadProgressListener));
                    if (!TextUtils.isEmpty(mo8314)) {
                        z42Var2.m10306("Cookie", mo8314);
                    }
                    w52Var2 = d43.m4589(z).mo8060(z42Var2.m10313()).execute();
                    try {
                        if (w52Var2 == null) {
                            throw new IOException(localizedString(applicationContext, R.string.start_page_reverse_image_empty_response, "Sogou"));
                        }
                        String trim = readResponseBody(applicationContext, w52Var2, "Sogou").trim();
                        if (!isHttpUrl(trim)) {
                            throw new IOException(localizedString(applicationContext, R.string.start_page_reverse_image_invalid_response, "Sogou"));
                        }
                        String str3 = SOGOU_RESULT_URL_PREFIX + Uri.encode(trim);
                        w52Var2.close();
                        return str3;
                    } catch (Throwable th) {
                        th = th;
                        if (w52Var2 != null) {
                            w52Var2.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    w52Var2 = null;
                }
            } catch (Throwable th3) {
                th = th3;
                w52Var = execute;
                if (w52Var != null) {
                    w52Var.close();
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            w52Var = null;
        }
    }

    public static String uploadTinEyeImage(Context context, Uri uri, String str, boolean z) {
        return uploadTinEyeImage(context, uri, str, z, null);
    }

    private static String uploadTinEyeImage(Context context, Uri uri, String str, boolean z, UploadProgressListener uploadProgressListener) {
        Context applicationContext = context.getApplicationContext();
        ImageUploadInfo from = ImageUploadInfo.from(applicationContext, uri, MAX_START_PAGE_REVERSE_IMAGE_UPLOAD_BYTES);
        String str2 = "----1DMStartPageTinEye" + UUID.randomUUID().toString().replace("-", "");
        try {
            z42 z42Var = new z42();
            TreeMap treeMap = z42Var.f17140;
            z42Var.m10301(TINEYE_UPLOAD_URL);
            treeMap.put("Accept", "application/json, text/plain, */*");
            treeMap.put("Origin", "https://tineye.com");
            treeMap.put(LightningView.HEADER_REFERER, TINEYE_REFERER);
            treeMap.put("User-Agent", d43.m4429(str, d43.m4573(applicationContext)));
            treeMap.put("X-Is-API-Search", "false");
            z42Var.f17136 = START_PAGE_REVERSE_IMAGE_TIMEOUT_MS;
            z42Var.m10310("POST", new MultipartImageRequestBody(applicationContext, from, str2, "image", MAX_START_PAGE_REVERSE_IMAGE_UPLOAD_BYTES, uploadProgressListener));
            w52 execute = d43.m4589(z).mo8060(z42Var.m10313()).execute();
            if (execute == null) {
                throw new IOException(localizedString(applicationContext, R.string.start_page_reverse_image_empty_response, "TinEye"));
            }
            String parseTinEyeQueryHash = parseTinEyeQueryHash(new String(execute.mo8332(), StandardCharsets.UTF_8));
            if (TextUtils.isEmpty(parseTinEyeQueryHash)) {
                if (execute.mo8329()) {
                    throw new IOException(localizedString(applicationContext, R.string.start_page_reverse_image_invalid_response, "TinEye"));
                }
                throw new IOException(localizedString(applicationContext, R.string.start_page_reverse_image_upload_failed_http, "TinEye", Integer.valueOf(execute.mo8313())));
            }
            String str3 = TINEYE_RESULT_URL_PREFIX + Uri.encode(parseTinEyeQueryHash);
            execute.close();
            return str3;
        } finally {
        }
    }

    private static String uploadYandexImage(Context context, Uri uri, String str, boolean z, UploadProgressListener uploadProgressListener) {
        Context applicationContext = context.getApplicationContext();
        ImageUploadInfo from = ImageUploadInfo.from(applicationContext, uri, MAX_START_PAGE_REVERSE_IMAGE_UPLOAD_BYTES);
        String str2 = "----1DMStartPageYandex" + UUID.randomUUID().toString().replace("-", "");
        try {
            z42 z42Var = new z42();
            TreeMap treeMap = z42Var.f17140;
            z42Var.m10301("https://yandex.com/images/search?rpt=imageview&format=json&request=%7B%22blocks%22%3A%5B%7B%22block%22%3A%22b-page_type_search-by-image__link%22%7D%5D%7D");
            treeMap.put("Accept", "application/json, text/plain, */*");
            treeMap.put("Origin", "https://yandex.com");
            treeMap.put(LightningView.HEADER_REFERER, YANDEX_REFERER);
            treeMap.put("User-Agent", d43.m4429(str, d43.m4573(applicationContext)));
            z42Var.f17136 = START_PAGE_REVERSE_IMAGE_TIMEOUT_MS;
            z42Var.m10310("POST", new MultipartImageRequestBody(applicationContext, from, str2, "upfile", MAX_START_PAGE_REVERSE_IMAGE_UPLOAD_BYTES, uploadProgressListener));
            w52 execute = d43.m4589(z).mo8060(z42Var.m10313()).execute();
            if (execute == null) {
                throw new IOException(localizedString(applicationContext, R.string.start_page_reverse_image_empty_response, "Yandex"));
            }
            String parseYandexResultUrl = parseYandexResultUrl(applicationContext, readResponseBody(applicationContext, execute, "Yandex"));
            execute.close();
            return parseYandexResultUrl;
        } finally {
        }
    }
}
