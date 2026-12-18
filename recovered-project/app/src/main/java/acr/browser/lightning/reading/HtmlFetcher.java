package acr.browser.lightning.reading;

import acr.browser.lightning.utils.Utils;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import i.d43;
import i.j01;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.FileReader;
import java.io.FileWriter;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class HtmlFetcher {
    private static final Pattern SPACE = Pattern.compile(" ");
    private SCache cache;
    private String cacheControl = "max-age=0";
    private String language = "en-us";
    private String accept = "application/xml,application/xhtml+xml,text/html;q=0.9,text/plain;q=0.8,image/png,*/*;q=0.5";
    private String charset = "UTF-8";
    private final AtomicInteger cacheCounter = new AtomicInteger(0);
    private int maxTextLength = -1;
    private ArticleTextExtractor extractor = new ArticleTextExtractor();
    private Set<String> furtherResolveNecessary = new LinkedHashSet<String>() { // from class: acr.browser.lightning.reading.HtmlFetcher.1
        {
            add("bit.ly");
            add("cli.gs");
            add("deck.ly");
            add("fb.me");
            add("feedproxy.google.com");
            add("flic.kr");
            add("fur.ly");
            add("goo.gl");
            add("is.gd");
            add("ink.co");
            add("j.mp");
            add("lnkd.in");
            add("on.fb.me");
            add("ow.ly");
            add("plurl.us");
            add("sns.mx");
            add("snurl.com");
            add("su.pr");
            add("t.co");
            add("tcrn.ch");
            add("tl.gd");
            add("tiny.cc");
            add("tinyurl.com");
            add("tmi.me");
            add("tr.im");
            add("twurl.nl");
        }
    };

    private static Converter createConverter(String str) {
        return new Converter(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private HttpURLConnection createUrlConnection(String str, int i2, boolean z, boolean z2) {
        j01 m4596;
        Proxy proxy;
        String m4573;
        URL url = new URL(str);
        if (z2) {
            try {
                m4596 = d43.m4596();
            } catch (Throwable unused) {
            }
            if (m4596 != null && m4596.m6181()) {
                proxy = new Proxy(m4596.f7484, InetSocketAddress.createUnresolved(m4596.f7483, m4596.f7485));
                HttpURLConnection httpURLConnection = (HttpURLConnection) (proxy != null ? url.openConnection() : url.openConnection(proxy));
                m4573 = d43.m4573(d43.f4112);
                if (!d43.m4323(m4573)) {
                    String lowerCase = httpURLConnection.getURL().getHost().toLowerCase(Locale.ROOT);
                    if (!lowerCase.equals("linksnappy.com") && !lowerCase.endsWith(".linksnappy.com")) {
                        httpURLConnection.setRequestProperty("User-agent", m4573);
                    }
                }
                httpURLConnection.setRequestProperty("Accept", this.accept);
                if (z) {
                    httpURLConnection.setRequestProperty("Accept-Language", this.language);
                    httpURLConnection.setRequestProperty("content-charset", this.charset);
                    httpURLConnection.setRequestProperty("Cache-Control", this.cacheControl);
                }
                httpURLConnection.setRequestProperty("Accept-Encoding", "gzip, deflate");
                httpURLConnection.setConnectTimeout(i2);
                httpURLConnection.setReadTimeout(i2);
                return httpURLConnection;
            }
        }
        proxy = null;
        HttpURLConnection httpURLConnection2 = (HttpURLConnection) (proxy != null ? url.openConnection() : url.openConnection(proxy));
        m4573 = d43.m4573(d43.f4112);
        if (!d43.m4323(m4573)) {
        }
        httpURLConnection2.setRequestProperty("Accept", this.accept);
        if (z) {
        }
        httpURLConnection2.setRequestProperty("Accept-Encoding", "gzip, deflate");
        httpURLConnection2.setConnectTimeout(i2);
        httpURLConnection2.setReadTimeout(i2);
        return httpURLConnection2;
    }

    private static String encodeUriFromHeader(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (char c : str.toCharArray()) {
            if (c < 128) {
                sb.append(c);
            } else {
                sb.append(String.format("%%%02X", Integer.valueOf(c)));
            }
        }
        return sb.toString();
    }

    private JResult fetchAndExtract(String str, int i2, boolean z, int i3, boolean z2, boolean z3) {
        String uRLtoBreakCache;
        String removeHashbang = SHelper.removeHashbang(str);
        String urlFromUglyGoogleRedirect = SHelper.getUrlFromUglyGoogleRedirect(removeHashbang);
        if (urlFromUglyGoogleRedirect != null || (urlFromUglyGoogleRedirect = SHelper.getUrlFromUglyFacebookRedirect(removeHashbang)) != null) {
            removeHashbang = urlFromUglyGoogleRedirect;
        }
        if (z) {
            JResult fromCache = getFromCache(removeHashbang, str);
            if (fromCache != null) {
                return fromCache;
            }
            String resolvedUrl = getResolvedUrl(removeHashbang, i2, 0, z3);
            if (resolvedUrl.isEmpty()) {
                JResult jResult = new JResult();
                SCache sCache = this.cache;
                if (sCache != null) {
                    sCache.put(removeHashbang, jResult);
                }
                return jResult.setUrl(removeHashbang);
            }
            if (!resolvedUrl.equals(removeHashbang)) {
                removeHashbang = SHelper.useDomainOfFirstArg4Second(removeHashbang, resolvedUrl);
            }
        }
        JResult fromCache2 = getFromCache(removeHashbang, str);
        if (fromCache2 != null) {
            return fromCache2;
        }
        JResult jResult2 = new JResult();
        jResult2.setUrl(removeHashbang);
        jResult2.setOriginalUrl(str);
        SCache sCache2 = this.cache;
        if (sCache2 != null) {
            sCache2.put(str, jResult2);
            this.cache.put(removeHashbang, jResult2);
        }
        String lowerCase = removeHashbang.toLowerCase(Locale.ROOT);
        if (!SHelper.isDoc(lowerCase) && !SHelper.isApp(lowerCase) && !SHelper.isPackage(lowerCase)) {
            if (SHelper.isVideo(lowerCase) || SHelper.isAudio(lowerCase)) {
                jResult2.setVideoUrl(removeHashbang);
            } else if (SHelper.isImage(lowerCase)) {
                jResult2.setImageUrl(removeHashbang);
            } else {
                if (z2) {
                    try {
                        uRLtoBreakCache = getURLtoBreakCache(removeHashbang);
                    } catch (Throwable unused) {
                    }
                } else {
                    uRLtoBreakCache = removeHashbang;
                }
                this.extractor.extractContent(jResult2, fetchAsString(uRLtoBreakCache, i2, z3), i3);
                if (jResult2.getFaviconUrl().isEmpty()) {
                    jResult2.setFaviconUrl(SHelper.getDefaultFavicon(removeHashbang));
                }
                if (!jResult2.getFaviconUrl().isEmpty()) {
                    jResult2.setFaviconUrl(fixUrl(removeHashbang, jResult2.getFaviconUrl()));
                }
                if (!jResult2.getImageUrl().isEmpty()) {
                    jResult2.setImageUrl(fixUrl(removeHashbang, jResult2.getImageUrl()));
                }
                if (!jResult2.getVideoUrl().isEmpty()) {
                    jResult2.setVideoUrl(fixUrl(removeHashbang, jResult2.getVideoUrl()));
                }
                if (!jResult2.getRssUrl().isEmpty()) {
                    jResult2.setRssUrl(fixUrl(removeHashbang, jResult2.getRssUrl()));
                }
            }
        }
        jResult2.setText(lessText(jResult2.getText()));
        synchronized (jResult2) {
            jResult2.notifyAll();
        }
        return jResult2;
    }

    private String fetchAsString(String str, int i2, boolean z) {
        return fetchAsString(str, i2, true, z);
    }

    private String fetchAsString(String str, int i2, boolean z, boolean z2) {
        HttpURLConnection createUrlConnection = createUrlConnection(str, i2, z, z2);
        createUrlConnection.setInstanceFollowRedirects(true);
        String contentEncoding = createUrlConnection.getContentEncoding();
        return createConverter(str).streamToString("gzip".equalsIgnoreCase(contentEncoding) ? new GZIPInputStream(createUrlConnection.getInputStream()) : "deflate".equalsIgnoreCase(contentEncoding) ? new InflaterInputStream(createUrlConnection.getInputStream(), new Inflater(true)) : createUrlConnection.getInputStream(), Converter.extractEncoding(createUrlConnection.getContentType()));
    }

    private static String fixUrl(String str, String str2) {
        return SHelper.useDomainOfFirstArg4Second(str, str2);
    }

    private JResult getFromCache(String str, String str2) {
        JResult jResult;
        SCache sCache = this.cache;
        if (sCache == null || (jResult = sCache.get(str)) == null) {
            return null;
        }
        jResult.setUrl(str);
        jResult.setOriginalUrl(str2);
        this.cacheCounter.addAndGet(1);
        return jResult;
    }

    private String getResolvedUrl(String str, int i2, int i3, boolean z) {
        try {
            HttpURLConnection createUrlConnection = createUrlConnection(str, i2, true, z);
            createUrlConnection.setInstanceFollowRedirects(false);
            createUrlConnection.setRequestMethod("HEAD");
            createUrlConnection.connect();
            int responseCode = createUrlConnection.getResponseCode();
            createUrlConnection.getInputStream().close();
            if (responseCode == 200) {
                return str;
            }
            String headerField = createUrlConnection.getHeaderField("Location");
            if (responseCode / 100 != 3 || headerField == null || i3 >= 5) {
                return str;
            }
            String replaceAll = SPACE.matcher(headerField).replaceAll("+");
            if (str.contains("://bit.ly") || str.contains("://is.gd")) {
                replaceAll = encodeUriFromHeader(replaceAll);
            }
            return getResolvedUrl(SHelper.useDomainOfFirstArg4Second(str, replaceAll), i2, i3 + 1, z);
        } catch (Exception unused) {
            return "";
        }
    }

    private static String getURLtoBreakCache(String str) {
        StringBuilder sb;
        String str2;
        try {
            URL url = new URL(str);
            if (url.getQuery() == null || !url.getQuery().isEmpty()) {
                sb = new StringBuilder();
                sb.append(str);
                str2 = "&1";
            } else {
                sb = new StringBuilder();
                sb.append(str);
                str2 = "?1";
            }
            sb.append(str2);
            return sb.toString();
        } catch (MalformedURLException unused) {
            return str;
        }
    }

    private String lessText(String str) {
        if (str == null) {
            return "";
        }
        if (this.maxTextLength < 0) {
            return str;
        }
        int length = str.length();
        int i2 = this.maxTextLength;
        return length > i2 ? str.substring(0, i2) : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.io.BufferedWriter, java.io.Writer] */
    public static void main(String[] strArr) {
        Closeable closeable;
        ?? r4;
        Throwable th;
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader("urls.txt"));
            try {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (true) {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        Utils.close(bufferedReader2);
                        Utils.close(bufferedReader);
                        return;
                    }
                    int indexOf = readLine.indexOf(34) + 1;
                    String substring = readLine.substring(indexOf, readLine.indexOf(34, indexOf));
                    String extractDomain = SHelper.extractDomain(substring, true);
                    String str = "";
                    if (linkedHashSet.contains(extractDomain)) {
                        str = HomeTabInfo.DOWNLOADING_FRAG_POS;
                    } else {
                        linkedHashSet.add(extractDomain);
                    }
                    String fetchAsString = new HtmlFetcher().fetchAsString(substring, 2000, false);
                    r4 = new BufferedWriter(new FileWriter(extractDomain + str + ".html"));
                    try {
                        r4.write(fetchAsString);
                        bufferedReader = r4;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        bufferedReader = bufferedReader2;
                        closeable = r4;
                        Utils.close(bufferedReader);
                        Utils.close(closeable);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                r4 = bufferedReader;
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            closeable = null;
        }
    }

    public HtmlFetcher clearCacheCounter() {
        this.cacheCounter.set(0);
        return this;
    }

    public JResult extract(String str) {
        JResult jResult = new JResult();
        this.extractor.extractContent(jResult, str, 0);
        return jResult;
    }

    public JResult fetchAndExtract(String str, int i2, boolean z, boolean z2) {
        return fetchAndExtract(str, i2, z, 0, false, z2);
    }

    public String getAccept() {
        return this.accept;
    }

    public SCache getCache() {
        return this.cache;
    }

    public String getCacheControl() {
        return this.cacheControl;
    }

    public int getCacheCounter() {
        return this.cacheCounter.get();
    }

    public String getCharset() {
        return this.charset;
    }

    public ArticleTextExtractor getExtractor() {
        return this.extractor;
    }

    public String getLanguage() {
        return this.language;
    }

    public int getMaxTextLength() {
        return this.maxTextLength;
    }

    public void setAccept(String str) {
        this.accept = str;
    }

    public HtmlFetcher setCache(SCache sCache) {
        this.cache = sCache;
        return this;
    }

    public void setCacheControl(String str) {
        this.cacheControl = str;
    }

    public void setCharset(String str) {
        this.charset = str;
    }

    public void setExtractor(ArticleTextExtractor articleTextExtractor) {
        this.extractor = articleTextExtractor;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public HtmlFetcher setMaxTextLength(int i2) {
        this.maxTextLength = i2;
        return this;
    }
}
