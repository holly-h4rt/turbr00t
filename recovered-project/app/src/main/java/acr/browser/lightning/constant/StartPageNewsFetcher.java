package acr.browser.lightning.constant;

import acr.browser.lightning.constant.StartPageNewsFetcher;
import acr.browser.lightning.view.BookmarksWriter;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.dropbox.core.oauth.DbxCredential;
import com.google.firebase.messaging.Constants;
import i.d43;
import i.n9;
import i.oh2;
import i.p7;
import i.rz0;
import i.vs1;
import i.w52;
import i.xm;
import i.xw0;
import i.z01;
import i.z42;
import i.zw1;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.jsoup.safety.Safelist;
import org.jsoup.select.Elements;
import org.jsoup.select.Selector;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class StartPageNewsFetcher {
    private static final int ARTICLE_IMAGE_TIMEOUT_MS = 3500;
    private static final int FIRST_NEWS_PAGE = 1;
    private static final int MAX_ARTICLE_IMAGE_RESOLVES = 3;
    private static final int MAX_SUMMARY_HTML_LENGTH = 1400;
    private static final int MIN_LARGE_IMAGE_AREA = 115200;
    private static final int MIN_LARGE_IMAGE_HEIGHT = 200;
    private static final int MIN_LARGE_IMAGE_WIDTH = 360;
    private static final int MIN_USABLE_IMAGE_SIDE = 64;
    private static final ExecutorService START_PAGE_NEWS_EXECUTOR = Executors.newSingleThreadExecutor();
    private static final Pattern URL_WIDTH_PATTERN = Pattern.compile("(?i)(?:[?&](?:w|width)=|[-=]w)(\\d{2,4})");
    private static final Pattern URL_HEIGHT_PATTERN = Pattern.compile("(?i)(?:[?&](?:h|height)=|-h)(\\d{2,4})");
    private static final Safelist START_PAGE_NEWS_HTML_SAFELIST = createStartPageNewsHtmlSafelist();

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ImageCandidate {
        private int height;
        private final String url;
        private int width;

        private ImageCandidate(String str) {
            this.url = str;
        }

        public /* synthetic */ ImageCandidate(String str, int i2) {
            this(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isLarge() {
            int i2;
            int i3 = this.width;
            return i3 >= StartPageNewsFetcher.MIN_LARGE_IMAGE_WIDTH || (i2 = this.height) >= 200 || (i3 > 0 && i2 > 0 && i3 * i2 >= StartPageNewsFetcher.MIN_LARGE_IMAGE_AREA);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isUsable() {
            int i2 = this.width;
            return (i2 <= 0 && this.height <= 0) || i2 >= 64 || this.height >= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int score() {
            int i2;
            int i3 = this.width;
            return (i3 <= 0 || (i2 = this.height) <= 0) ? Math.max(i3, this.height) : i3 * i2;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class NewsParseResult {
        private final JSONArray items;
        private String nextPageUrl;

        private NewsParseResult() {
            this.items = new JSONArray();
            this.nextPageUrl = "";
        }

        public /* synthetic */ NewsParseResult(int i2) {
            this();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class NewsRequest implements xw0 {
        private volatile xm call;
        private volatile boolean cancelled;
        private volatile Future<?> task;

        /* JADX INFO: Access modifiers changed from: private */
        public void checkCancelled() {
            if (isCancelled()) {
                throw new CancellationException();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public w52 execute(xm xmVar) {
            this.call = xmVar;
            if (!this.cancelled) {
                return xmVar.execute();
            }
            xmVar.cancel();
            throw new CancellationException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTask(Future<?> future) {
            this.task = future;
            if (isCancelled()) {
                future.cancel(true);
            }
        }

        public void cancel() {
            this.cancelled = true;
            Future<?> future = this.task;
            if (future != null) {
                future.cancel(true);
            }
            xm xmVar = this.call;
            if (xmVar != null) {
                p7.m8078().m8121(new oh2(xmVar, 0));
            }
        }

        @Override // i.xw0
        public boolean isCancelled() {
            return this.cancelled;
        }
    }

    private StartPageNewsFetcher() {
    }

    private static void addImageCandidate(List<ImageCandidate> list, String str, Element element, String str2) {
        ImageCandidate createImageCandidate = createImageCandidate(str, element.attr(str2), readImageDimension(element, "width"), readImageDimension(element, "height"));
        if (createImageCandidate != null) {
            list.add(createImageCandidate);
        }
    }

    private static void addImageCandidatesFromHtml(List<ImageCandidate> list, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator<T> it = Jsoup.parseBodyFragment(Parser.unescapeEntities(str, true), str2).select("img").iterator();
        while (it.hasNext()) {
            Element element = (Element) it.next();
            addImageCandidate(list, str2, element, "data-src-hq");
            addImageCandidate(list, str2, element, "data-src");
            addImageCandidate(list, str2, element, "src");
        }
    }

    private static void addImageCandidatesFromSelector(List<ImageCandidate> list, Element element, String str, String str2, String str3) {
        Iterator<T> it = selectQuietly(element, str2).iterator();
        while (it.hasNext()) {
            addImageCandidate(list, str, (Element) it.next(), str3);
        }
    }

    private static void addMetaImageCandidate(List<ImageCandidate> list, Document document, String str, String str2, String str3, String str4, String str5) {
        ImageCandidate createImageCandidate;
        Element selectFirstQuietly = selectFirstQuietly(document, str2);
        if (selectFirstQuietly == null || (createImageCandidate = createImageCandidate(str, selectFirstQuietly.attr(str3), 0, 0)) == null) {
            return;
        }
        int readMetaInt = readMetaInt(document, str4);
        int readMetaInt2 = readMetaInt(document, str5);
        if (readMetaInt > 0) {
            createImageCandidate.width = readMetaInt;
        }
        if (readMetaInt2 > 0) {
            createImageCandidate.height = readMetaInt2;
        }
        list.add(createImageCandidate);
    }

    private static String buildStartPageNewsError(String str, String str2, String str3) {
        return buildStartPageNewsError(str, str2, str3, 1);
    }

    private static String buildStartPageNewsError(String str, String str2, String str3, int i2) {
        StringBuilder sb = new StringBuilder("{\"provider\":");
        sb.append(JSONObject.quote(str));
        sb.append(",\"language\":");
        sb.append(JSONObject.quote(str2));
        sb.append(",\"country\":");
        sb.append(JSONObject.quote(str3));
        sb.append(",\"page\":");
        sb.append(Math.max(1, i2));
        sb.append(",\"append\":");
        sb.append(i2 > 1);
        sb.append(",\"error\":true,\"items\":[]}");
        return sb.toString();
    }

    private static ImageCandidate createImageCandidate(String str, String str2, int i2, int i3) {
        String normalizeStartPageNewsImageUrl = normalizeStartPageNewsImageUrl(str, str2);
        if (!TextUtils.isEmpty(normalizeStartPageNewsImageUrl)) {
            ImageCandidate imageCandidate = new ImageCandidate(normalizeStartPageNewsImageUrl, 0);
            if (i2 <= 0) {
                i2 = extractImageDimension(normalizeStartPageNewsImageUrl, URL_WIDTH_PATTERN);
            }
            imageCandidate.width = i2;
            if (i3 <= 0) {
                i3 = extractImageDimension(normalizeStartPageNewsImageUrl, URL_HEIGHT_PATTERN);
            }
            imageCandidate.height = i3;
            if (imageCandidate.isUsable()) {
                return imageCandidate;
            }
        }
        return null;
    }

    private static Safelist createStartPageNewsHtmlSafelist() {
        return new Safelist().addTags("p", "br", "b", "strong", "i", "em", "u", "ol", "ul", "li", "a", "span").addAttributes("a", "href").addProtocols("a", "href", "http", "https").addEnforcedAttribute("a", "rel", "noopener noreferrer").addEnforcedAttribute("a", "target", "_blank");
    }

    private static String deriveStartPageNewsSource(String str) {
        int i2;
        int lastIndexOf = str.lastIndexOf(" - ");
        return (lastIndexOf < 0 || (i2 = lastIndexOf + 3) >= str.length()) ? "" : str.substring(i2).trim();
    }

    private static String escapeStartPageNewsHtml(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\"') {
                str2 = "&quot;";
            } else if (charAt == '<') {
                str2 = "&lt;";
            } else if (charAt == '>') {
                str2 = "&gt;";
            } else if (charAt == '&') {
                str2 = "&amp;";
            } else if (charAt != '\'') {
                sb.append(charAt);
            } else {
                str2 = "&#39;";
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    private static int extractImageDimension(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return parsePositiveInt(matcher.group(1));
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String fetchNewsFeed(Context context, String str, String str2, String str3, String str4, boolean z, boolean z2, long j, int i2, String str5, NewsRequest newsRequest) {
        String str6;
        String str7;
        int i3;
        String str8;
        int i4;
        w52 w52Var;
        String str9;
        String startPageNewsFeedUrl;
        String str10;
        newsRequest.checkCancelled();
        if (z2 && i2 == 1) {
            StartPageNewsStore.clearFeedCache(context, str, str2, str3);
            str6 = str2;
            str7 = str3;
            i3 = i2;
        } else {
            String cachedFeed = StartPageNewsStore.getCachedFeed(context, str, str2, str3, i2, j);
            str6 = str2;
            str7 = str3;
            i3 = i2;
            if (!TextUtils.isEmpty(cachedFeed)) {
                return cachedFeed;
            }
        }
        JSONObject jSONObject = new JSONObject();
        w52 w52Var2 = null;
        try {
            try {
                startPageNewsFeedUrl = getStartPageNewsFeedUrl(str, str6, str7, i3, str5);
            } catch (Throwable th) {
                th = th;
                w52Var = null;
            }
        } catch (IOException | IllegalArgumentException | JSONException unused) {
            str8 = str7;
            i4 = i3;
        }
        if (!TextUtils.isEmpty(startPageNewsFeedUrl)) {
            z42 z42Var = new z42();
            z42Var.m10301(startPageNewsFeedUrl);
            z42Var.f17140.put("User-Agent", str4);
            z42Var.f17136 = 15000;
            z01 m10313 = z42Var.m10313();
            newsRequest.checkCancelled();
            w52Var = newsRequest.execute(d43.m4589(z).mo8060(m10313));
            if (w52Var != null) {
                try {
                    try {
                    } catch (IOException | IllegalArgumentException | JSONException unused2) {
                        str8 = str7;
                        i4 = i3;
                    }
                    if (w52Var.mo8329()) {
                        String str11 = new String(w52Var.mo8332(), StandardCharsets.UTF_8);
                        newsRequest.checkCancelled();
                        NewsParseResult parseStartPageNewsItems = parseStartPageNewsItems(context, str, startPageNewsFeedUrl, "Top stories", str11, str4, z, newsRequest);
                        jSONObject.put("provider", str);
                        jSONObject.put("language", str6);
                        jSONObject.put("country", str7);
                        jSONObject.put("page", i3);
                        jSONObject.put("append", i3 > 1);
                        jSONObject.put("items", parseStartPageNewsItems.items);
                        if (TextUtils.isEmpty(parseStartPageNewsItems.nextPageUrl)) {
                            jSONObject.put("hasMore", false);
                        } else {
                            jSONObject.put("hasMore", true);
                            jSONObject.put("nextPage", i3 + 1);
                            jSONObject.put("nextPageUrl", parseStartPageNewsItems.nextPageUrl);
                        }
                        if (parseStartPageNewsItems.items.length() > 0 || !TextUtils.isEmpty(parseStartPageNewsItems.nextPageUrl)) {
                            newsRequest.checkCancelled();
                            String str12 = str6;
                            str8 = str7;
                            i4 = i3;
                            try {
                                StartPageNewsStore.saveFeedCache(context, str, str12, str8, i4, jSONObject.toString());
                            } catch (IOException | IllegalArgumentException | JSONException unused3) {
                                str6 = str12;
                                w52Var2 = w52Var;
                                str9 = buildStartPageNewsError(str, str6, str8, i4);
                                if (w52Var2 != null) {
                                }
                                return str9;
                            }
                        }
                        try {
                            w52Var.close();
                        } catch (IOException unused4) {
                        }
                        str9 = jSONObject.toString();
                        return str9;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (w52Var != null) {
                        try {
                            w52Var.close();
                        } catch (IOException unused5) {
                        }
                    }
                    throw th;
                }
            }
            str8 = str7;
            i4 = i3;
            try {
                if (w52Var == null) {
                    str10 = "Empty news response";
                } else {
                    str10 = w52Var.mo8313() + " " + w52Var.message();
                }
                throw new IOException(str10);
            } catch (IOException | IllegalArgumentException | JSONException unused6) {
                w52Var2 = w52Var;
                str9 = buildStartPageNewsError(str, str6, str8, i4);
                if (w52Var2 != null) {
                }
                return str9;
            }
        }
        str8 = str7;
        i4 = i3;
        try {
            throw new IOException("Missing news page URL");
        } catch (IOException | IllegalArgumentException | JSONException unused7) {
        }
        str9 = buildStartPageNewsError(str, str6, str8, i4);
        if (w52Var2 != null) {
            try {
                w52Var2.close();
            } catch (IOException unused8) {
            }
        }
        return str9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
    
        if (r10 == null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ImageCandidate fetchStartPageArticleImage(String str, String str2, boolean z, NewsRequest newsRequest) {
        Throwable th;
        w52 w52Var;
        ImageCandidate imageCandidate = null;
        imageCandidate = null;
        imageCandidate = null;
        imageCandidate = null;
        imageCandidate = null;
        w52 w52Var2 = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                z42 z42Var = new z42();
                z42Var.m10301(str);
                z42Var.f17140.put("User-Agent", str2);
                z42Var.f17136 = ARTICLE_IMAGE_TIMEOUT_MS;
                z01 m10313 = z42Var.m10313();
                newsRequest.checkCancelled();
                w52Var = newsRequest.execute(d43.m4589(z).mo8060(m10313));
            } catch (IOException | IllegalArgumentException unused) {
                w52Var = null;
            } catch (Throwable th2) {
                th = th2;
            }
            if (w52Var != null) {
                try {
                    if (w52Var.mo8329()) {
                        String str3 = new String(w52Var.mo8332(), StandardCharsets.UTF_8);
                        newsRequest.checkCancelled();
                        Document parse = Jsoup.parse(str3, str);
                        ArrayList arrayList = new ArrayList();
                        addMetaImageCandidate(arrayList, parse, str, "meta[property=\"og:image\"]", "content", "meta[property=\"og:image:width\"]", "meta[property=\"og:image:height\"]");
                        addMetaImageCandidate(arrayList, parse, str, "meta[itemprop=\"image\"]", "content", null, null);
                        addMetaImageCandidate(arrayList, parse, str, "meta[name=\"twitter:image\"]", "content", "meta[name=\"twitter:image:width\"]", "meta[name=\"twitter:image:height\"]");
                        imageCandidate = selectBestStartPageNewsImage(arrayList);
                    }
                } catch (IOException | IllegalArgumentException unused2) {
                } catch (Throwable th3) {
                    th = th3;
                    w52Var2 = w52Var;
                    if (w52Var2 == null) {
                        throw th;
                    }
                    try {
                        w52Var2.close();
                        throw th;
                    } catch (IOException unused3) {
                        throw th;
                    }
                }
                try {
                    w52Var.close();
                } catch (IOException unused4) {
                }
            }
        }
        return imageCandidate;
    }

    private static ImageCandidate findBestStartPageNewsImageInHtml(Element element, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = element.select("img").iterator();
        while (it.hasNext()) {
            Element element2 = (Element) it.next();
            addImageCandidate(arrayList, str, element2, "data-src-hq");
            addImageCandidate(arrayList, str, element2, "data-src");
            addImageCandidate(arrayList, str, element2, "src");
        }
        return selectBestStartPageNewsImage(arrayList);
    }

    private static String findStartPageNewsNextPageUrl(Document document, String str) {
        Element elementById = document.getElementById("infinite-scroll-config");
        if (elementById == null) {
            return "";
        }
        String attr = elementById.attr("isfinished");
        return (HomeTabInfo.ALL_FRAG_POS.equals(attr) || "true".equalsIgnoreCase(attr)) ? "" : normalizeStartPageBingNewsPageUrl(str, d43.m4429(elementById.attr("url"), elementById.attr("data-url")));
    }

    public static NewsRequest getNewsFeed(Context context, final String str, final String str2, final String str3, final String str4, final boolean z, final boolean z2, final long j, final int i2, final String str5, final n9 n9Var) {
        final Context applicationContext = context.getApplicationContext();
        final NewsRequest newsRequest = new NewsRequest();
        newsRequest.setTask(START_PAGE_NEWS_EXECUTOR.submit(new Runnable() { // from class: i.nh2
            @Override // java.lang.Runnable
            public final void run() {
                StartPageNewsFetcher.lambda$getNewsFeed$0(StartPageNewsFetcher.NewsRequest.this, str, str2, str3, str4, applicationContext, j, i2, str5, n9Var, z, z2);
            }
        }));
        return newsRequest;
    }

    public static NewsRequest getNewsFeed(Context context, String str, String str2, String str3, String str4, boolean z, boolean z2, long j, n9 n9Var) {
        return getNewsFeed(context, str, str2, str3, str4, z, z2, j, 1, "", n9Var);
    }

    public static NewsRequest getNewsFeed(Context context, String str, String str2, String str3, String str4, boolean z, boolean z2, n9 n9Var) {
        return getNewsFeed(context, str, str2, str3, str4, z, z2, DbxCredential.EXPIRE_MARGIN, n9Var);
    }

    private static String getStartPageNewsFeedUrl(String str, String str2, String str3, int i2, String str4) {
        String normalizeNewsLanguage = StartPageSettingsStore.normalizeNewsLanguage(str2);
        String normalizeNewsCountry = StartPageSettingsStore.normalizeNewsCountry(str3);
        if (TextUtils.isEmpty(normalizeNewsLanguage)) {
            normalizeNewsLanguage = "en";
        }
        if (TextUtils.isEmpty(normalizeNewsCountry)) {
            normalizeNewsCountry = "US";
        }
        if (!StartPageSettingsStore.NEWS_PROVIDER_BING.equals(str)) {
            String googleNewsCountry = StartPageSettingsStore.getGoogleNewsCountry(normalizeNewsLanguage, normalizeNewsCountry);
            String googleNewsLanguageTag = StartPageSettingsStore.getGoogleNewsLanguageTag(normalizeNewsLanguage, normalizeNewsCountry);
            return zw1.m10438(zw1.m10437("https://news.google.com/rss?hl=", googleNewsLanguageTag, "&gl=", googleNewsCountry, "&ceid="), googleNewsCountry, ":", StartPageSettingsStore.getGoogleNewsEditionLanguage(normalizeNewsLanguage, normalizeNewsCountry));
        }
        if (i2 > 1) {
            return normalizeStartPageBingNewsPageUrl(getStartPageNewsFeedUrl(str, str2, str3, 1, ""), str4);
        }
        Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").authority("www.bing.com").path("news/search").appendQueryParameter("q", "top stories").appendQueryParameter("format", "rss");
        String bingNewsMarket = StartPageSettingsStore.getBingNewsMarket(normalizeNewsLanguage, normalizeNewsCountry);
        if (TextUtils.isEmpty(bingNewsMarket)) {
            if (StartPageSettingsStore.isBingNewsCountrySupported(normalizeNewsCountry)) {
                appendQueryParameter.appendQueryParameter("cc", normalizeNewsCountry);
                appendQueryParameter.appendQueryParameter("setLang", StartPageSettingsStore.getBingSetLanguage(normalizeNewsLanguage, normalizeNewsCountry));
                return appendQueryParameter.toString();
            }
            bingNewsMarket = "en-US";
        }
        appendQueryParameter.appendQueryParameter("mkt", bingNewsMarket);
        appendQueryParameter.appendQueryParameter("setLang", StartPageSettingsStore.getBingSetLanguage(normalizeNewsLanguage, normalizeNewsCountry));
        return appendQueryParameter.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getNewsFeed$0(NewsRequest newsRequest, String str, String str2, String str3, String str4, Context context, long j, int i2, String str5, n9 n9Var, boolean z, boolean z2) {
        String buildStartPageNewsError;
        try {
            newsRequest.checkCancelled();
            String normalizeNewsProvider = StartPageSettingsStore.normalizeNewsProvider(str);
            String m4429 = d43.m4429(StartPageSettingsStore.normalizeNewsLanguage(str2), "en");
            String m44292 = d43.m4429(StartPageSettingsStore.normalizeNewsCountry(str3), "US");
            String m4573 = TextUtils.isEmpty(str4) ? d43.m4573(context) : str4;
            long max = Math.max(0L, j);
            int max2 = Math.max(1, i2);
            String trim = str5 == null ? "" : str5.trim();
            try {
                rz0.m9035(context);
                newsRequest.checkCancelled();
                String fetchNewsFeed = fetchNewsFeed(context, normalizeNewsProvider, m4429, m44292, m4573, z, z2, max, max2, trim, newsRequest);
                newsRequest.checkCancelled();
                buildStartPageNewsError = StartPageNewsStore.filterFeed(context, fetchNewsFeed);
                newsRequest.checkCancelled();
            } catch (SQLiteException unused) {
                newsRequest.checkCancelled();
                buildStartPageNewsError = buildStartPageNewsError(normalizeNewsProvider, m4429, m44292, max2);
            }
            n9Var.mo1159(buildStartPageNewsError);
        } catch (CancellationException unused2) {
        } catch (Throwable th) {
            newsRequest.call = null;
            throw th;
        }
        newsRequest.call = null;
    }

    private static boolean looksLikeHtmlNewsBody(String str) {
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        return lowerCase.startsWith("<!doctype html") || lowerCase.startsWith("<html") || lowerCase.contains("<html");
    }

    private static String normalizeStartPageBingNewsPageUrl(String str, String str2) {
        String normalizeStartPageHttpUrl = normalizeStartPageHttpUrl(str, str2);
        if (!TextUtils.isEmpty(normalizeStartPageHttpUrl)) {
            Uri parse = Uri.parse(normalizeStartPageHttpUrl);
            String host = parse.getHost();
            String path = parse.getPath();
            if (("www.bing.com".equalsIgnoreCase(host) || "bing.com".equalsIgnoreCase(host)) && "/news/feed/infinitescrollajax".equals(path)) {
                return normalizeStartPageHttpUrl;
            }
        }
        return "";
    }

    private static String normalizeStartPageHttpUrl(String str, String str2) {
        String normalizeStartPageNewsLink = normalizeStartPageNewsLink(str, str2);
        if (!TextUtils.isEmpty(normalizeStartPageNewsLink)) {
            String scheme = Uri.parse(normalizeStartPageNewsLink).getScheme();
            if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                return normalizeStartPageNewsLink;
            }
        }
        return "";
    }

    private static String normalizeStartPageNewsImageUrl(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        String replace = str2.trim().replace("&amp;", "&");
        return !replace.startsWith("data:") ? normalizeStartPageHttpUrl(str, replace) : "";
    }

    private static String normalizeStartPageNewsLink(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            return new URL(new URL(str), str2.trim()).toString();
        } catch (MalformedURLException unused) {
            return str2.trim();
        }
    }

    private static int parsePositiveInt(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                int parseInt = Integer.parseInt(str.trim());
                if (parseInt > 0) {
                    return parseInt;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    private static JSONObject parseStartPageNewsHtmlItem(Element element, String str, String str2) {
        String normalizeStartPageHttpUrl = normalizeStartPageHttpUrl(str, d43.m4429(element.attr("data-url"), element.attr("url"), readChildAttr(element, "a[href]", "href")));
        String trimStartPageNewsText = trimStartPageNewsText(d43.m4429(element.attr("data-title"), readChildText(element, ".title"), readChildText(element, ".news_title"), readChildText(element, ".itemlink"), readChildAttr(element, "img[title]", BookmarksWriter.TITLE)), 160);
        if (!TextUtils.isEmpty(trimStartPageNewsText) && !TextUtils.isEmpty(normalizeStartPageHttpUrl)) {
            String trimStartPageNewsText2 = trimStartPageNewsText(d43.m4429(element.attr("data-author"), readChildText(element, ".source"), readChildText(element, ".na_pub_source"), readChildText(element, ".b_attribution")), 80);
            String replace = d43.m4367(normalizeStartPageHttpUrl, normalizeStartPageHttpUrl).replace("+", "-").replace("/", "_").replace("=", "");
            if (!rz0.m9010(replace, trimStartPageNewsText2, str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", replace);
                jSONObject.put(BookmarksWriter.TITLE, trimStartPageNewsText);
                jSONObject.put("url", normalizeStartPageHttpUrl);
                jSONObject.put(Constants.ScionAnalytics.PARAM_SOURCE, trimStartPageNewsText2);
                jSONObject.put("topic", str2);
                jSONObject.put("published", trimStartPageNewsText(d43.m4429(readChildText(element, ".timestamp"), readChildText(element, ".na_pub_time")), 80));
                String sanitizeStartPageNewsHtml = sanitizeStartPageNewsHtml(d43.m4429(readChildHtml(element, ".news_snpt"), readChildAttr(element, ".news_snpt", BookmarksWriter.TITLE), readChildText(element, ".news_snpt")), normalizeStartPageHttpUrl);
                jSONObject.put("summary", trimStartPageNewsText(Jsoup.parseBodyFragment(sanitizeStartPageNewsHtml).text(), 180));
                if (!TextUtils.isEmpty(sanitizeStartPageNewsHtml)) {
                    jSONObject.put("summaryHtml", sanitizeStartPageNewsHtml);
                }
                putStartPageNewsImage(jSONObject, findBestStartPageNewsImageInHtml(element, str));
                return jSONObject;
            }
        }
        return null;
    }

    private static void parseStartPageNewsHtmlItems(Document document, String str, String str2, JSONArray jSONArray, Set<String> set, NewsRequest newsRequest) {
        Iterator<T> it = document.select(".news_card[data-url],.newscard[data-url],.news-card[data-url]").iterator();
        while (it.hasNext()) {
            Element element = (Element) it.next();
            newsRequest.checkCancelled();
            try {
                JSONObject parseStartPageNewsHtmlItem = parseStartPageNewsHtmlItem(element, str, str2);
                if (parseStartPageNewsHtmlItem != null && set.add(parseStartPageNewsHtmlItem.optString("url"))) {
                    jSONArray.put(parseStartPageNewsHtmlItem);
                }
            } catch (JSONException unused) {
            }
        }
    }

    private static JSONObject parseStartPageNewsItem(Context context, Element element, String str, String str2, String str3, boolean z, boolean z2, boolean z3, NewsRequest newsRequest) {
        String trimStartPageNewsText = trimStartPageNewsText(readChildText(element, BookmarksWriter.TITLE), 160);
        String normalizeStartPageHttpUrl = normalizeStartPageHttpUrl(str, d43.m4429(readChildText(element, "link"), readChildAttr(element, "link[href]", "href")));
        if (!TextUtils.isEmpty(trimStartPageNewsText) && !TextUtils.isEmpty(normalizeStartPageHttpUrl)) {
            String trimStartPageNewsText2 = trimStartPageNewsText(d43.m4429(readChildText(element, Constants.ScionAnalytics.PARAM_SOURCE), deriveStartPageNewsSource(trimStartPageNewsText)), 80);
            if (!TextUtils.isEmpty(trimStartPageNewsText2)) {
                if (trimStartPageNewsText.endsWith(" - " + trimStartPageNewsText2)) {
                    trimStartPageNewsText = trimStartPageNewsText.substring(0, (trimStartPageNewsText.length() - trimStartPageNewsText2.length()) - 3).trim();
                }
            }
            String m4429 = d43.m4429(readChildHtml(element, "description"), readChildHtml(element, "summary"), readChildHtml(element, "content"), readChildHtml(element, "content\\:encoded"));
            String sanitizeStartPageNewsHtml = sanitizeStartPageNewsHtml(m4429, normalizeStartPageHttpUrl);
            String replace = d43.m4367(normalizeStartPageHttpUrl, normalizeStartPageHttpUrl).replace("+", "-").replace("/", "_").replace("=", "");
            if (!rz0.m9010(replace, trimStartPageNewsText2, str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", replace);
                jSONObject.put(BookmarksWriter.TITLE, trimStartPageNewsText);
                jSONObject.put("url", normalizeStartPageHttpUrl);
                jSONObject.put(Constants.ScionAnalytics.PARAM_SOURCE, trimStartPageNewsText2);
                jSONObject.put("topic", str2);
                jSONObject.put("published", trimStartPageNewsText(d43.m4429(readChildText(element, "pubDate"), readChildText(element, "published"), readChildText(element, "updated")), 80));
                jSONObject.put("summary", trimStartPageNewsText(Jsoup.parseBodyFragment(sanitizeStartPageNewsHtml).text(), 180));
                if (!TextUtils.isEmpty(sanitizeStartPageNewsHtml)) {
                    jSONObject.put("summaryHtml", sanitizeStartPageNewsHtml);
                }
                if (!z2) {
                    return jSONObject;
                }
                putStartPageNewsImage(jSONObject, resolveStartPageNewsImage(context, element, m4429, normalizeStartPageHttpUrl, str, str3, z, z3, newsRequest));
                return jSONObject;
            }
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:15|(4:33|34|35|(7:37|18|19|20|21|(2:25|26)|27))|17|18|19|20|21|(1:29)(3:23|25|26)|27|13) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static NewsParseResult parseStartPageNewsItems(Context context, String str, String str2, String str3, String str4, String str5, boolean z, NewsRequest newsRequest) {
        Document parse;
        boolean z2;
        JSONObject parseStartPageNewsItem;
        String str6 = str2;
        NewsParseResult newsParseResult = new NewsParseResult(0);
        JSONArray jSONArray = newsParseResult.items;
        HashSet hashSet = new HashSet();
        if (!StartPageSettingsStore.NEWS_PROVIDER_BING.equals(str) || !looksLikeHtmlNewsBody(str4)) {
            Document parse2 = Jsoup.parse(str4, str6, Parser.xmlParser());
            Elements select = parse2.select("item");
            if (select.isEmpty()) {
                select = parse2.select("entry");
            }
            boolean equals = StartPageSettingsStore.NEWS_PROVIDER_GOOGLE.equals(str);
            boolean z3 = !equals;
            Iterator<T> it = select.iterator();
            while (it.hasNext()) {
                Element element = (Element) it.next();
                newsRequest.checkCancelled();
                if (!equals) {
                    if (jSONArray.length() < 3) {
                        z2 = true;
                        String str7 = str6;
                        parseStartPageNewsItem = parseStartPageNewsItem(context, element, str7, str3, str5, z, z3, z2, newsRequest);
                        str6 = str7;
                        if (parseStartPageNewsItem != null && hashSet.add(parseStartPageNewsItem.optString("url"))) {
                            jSONArray.put(parseStartPageNewsItem);
                        }
                    }
                }
                z2 = false;
                String str72 = str6;
                parseStartPageNewsItem = parseStartPageNewsItem(context, element, str72, str3, str5, z, z3, z2, newsRequest);
                str6 = str72;
                if (parseStartPageNewsItem != null) {
                    jSONArray.put(parseStartPageNewsItem);
                }
            }
            if (jSONArray.length() == 0 && StartPageSettingsStore.NEWS_PROVIDER_BING.equals(str)) {
                parse = Jsoup.parse(str4, str6);
                newsRequest.checkCancelled();
            }
            return newsParseResult;
        }
        parse = Jsoup.parse(str4, str6);
        parseStartPageNewsHtmlItems(parse, str6, str3, jSONArray, hashSet, newsRequest);
        newsParseResult.nextPageUrl = findStartPageNewsNextPageUrl(parse, str6);
        return newsParseResult;
    }

    private static void putStartPageNewsImage(JSONObject jSONObject, ImageCandidate imageCandidate) {
        if (imageCandidate == null || TextUtils.isEmpty(imageCandidate.url)) {
            return;
        }
        jSONObject.put("imageUrl", imageCandidate.url);
        jSONObject.put("imageLarge", imageCandidate.isLarge());
        if (imageCandidate.width > 0) {
            jSONObject.put("imageWidth", imageCandidate.width);
        }
        if (imageCandidate.height > 0) {
            jSONObject.put("imageHeight", imageCandidate.height);
        }
    }

    private static String readChildAttr(Element element, String str, String str2) {
        Element selectFirstQuietly = selectFirstQuietly(element, str);
        return selectFirstQuietly == null ? "" : selectFirstQuietly.attr(str2).trim();
    }

    private static String readChildHtml(Element element, String str) {
        Element selectFirstQuietly = selectFirstQuietly(element, str);
        return selectFirstQuietly == null ? "" : selectFirstQuietly.html().trim();
    }

    private static String readChildText(Element element, String str) {
        Element selectFirstQuietly = selectFirstQuietly(element, str);
        return selectFirstQuietly == null ? "" : selectFirstQuietly.text().trim();
    }

    private static int readImageDimension(Element element, String str) {
        return parsePositiveInt(element.attr(str));
    }

    private static int readMetaInt(Document document, String str) {
        Element selectFirstQuietly;
        if (TextUtils.isEmpty(str) || (selectFirstQuietly = selectFirstQuietly(document, str)) == null) {
            return 0;
        }
        return parsePositiveInt(selectFirstQuietly.attr("content"));
    }

    private static ImageCandidate resolveStartPageNewsImage(Context context, Element element, String str, String str2, String str3, String str4, boolean z, boolean z2, NewsRequest newsRequest) {
        ArrayList arrayList = new ArrayList();
        addImageCandidatesFromSelector(arrayList, element, str3, "media\\:content", "url");
        addImageCandidatesFromSelector(arrayList, element, str3, "media|content", "url");
        addImageCandidatesFromSelector(arrayList, element, str3, "media\\:thumbnail", "url");
        addImageCandidatesFromSelector(arrayList, element, str3, "media|thumbnail", "url");
        addImageCandidatesFromSelector(arrayList, element, str3, "enclosure[type^=image]", "url");
        addImageCandidatesFromSelector(arrayList, element, str3, "image url", "href");
        addImageCandidatesFromHtml(arrayList, str, str3);
        ImageCandidate selectBestStartPageNewsImage = selectBestStartPageNewsImage(arrayList);
        return (selectBestStartPageNewsImage == null && z2) ? fetchStartPageArticleImage(str2, str4, z, newsRequest) : selectBestStartPageNewsImage;
    }

    private static String sanitizeStartPageNewsHtml(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String trim = Jsoup.clean(Parser.unescapeEntities(str, true), str2, START_PAGE_NEWS_HTML_SAFELIST, new Document.OutputSettings().prettyPrint(false)).trim();
        return trim.length() > MAX_SUMMARY_HTML_LENGTH ? escapeStartPageNewsHtml(trimStartPageNewsText(Jsoup.parseBodyFragment(trim).text(), 420)) : trim;
    }

    private static ImageCandidate selectBestStartPageNewsImage(List<ImageCandidate> list) {
        ImageCandidate imageCandidate = null;
        for (ImageCandidate imageCandidate2 : list) {
            if (imageCandidate2 != null && imageCandidate2.isUsable() && (imageCandidate == null || imageCandidate2.score() > imageCandidate.score())) {
                imageCandidate = imageCandidate2;
            }
        }
        return imageCandidate;
    }

    private static Element selectFirstQuietly(Element element, String str) {
        try {
            return element.selectFirst(str);
        } catch (Selector.SelectorParseException unused) {
            return null;
        }
    }

    private static Elements selectQuietly(Element element, String str) {
        try {
            return element.select(str);
        } catch (Selector.SelectorParseException unused) {
            return new Elements();
        }
    }

    private static String trimStartPageNewsText(String str, int i2) {
        if (str == null) {
            return "";
        }
        String replaceAll = str.trim().replaceAll("\\s+", " ");
        return replaceAll.length() > i2 ? vs1.m9757(new StringBuilder(), replaceAll.substring(0, Math.max(0, i2 - 3)).trim(), "...") : replaceAll;
    }
}
