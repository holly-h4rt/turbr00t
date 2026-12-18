package acr.browser.lightning.reading;

import acr.browser.lightning.view.BookmarksWriter;
import i.d43;
import i.f30;
import i.jk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.jsoup.select.Selector;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ArticleTextExtractor {
    private static final boolean DEBUG_WEIGHTS = false;
    private static final int MAX_AUTHOR_DESC_LENGHT = 1000;
    private static final int MAX_AUTHOR_NAME_LENGHT = 255;
    private static final int MAX_IMAGE_LENGHT = 255;
    private static final int MAX_LOG_LENGTH = 200;
    private static final int MIN_AUTHOR_NAME_LENGTH = 4;
    private Pattern NEGATIVE;
    private Pattern POSITIVE;
    private Pattern UNLIKELY;
    private OutputFormatter formatter = DEFAULT_FORMATTER;
    private String negativeStr;
    private String positiveStr;
    private String unlikelyStr;
    private static final Pattern NODES = Pattern.compile("p|div|td|h1|h2|article|section");
    private static final Pattern NEGATIVE_STYLE = Pattern.compile("hidden|display: ?none|font-size: ?small");
    private static final Pattern IGNORE_AUTHOR_PARTS = Pattern.compile("by|name|author|posted|twitter|handle|news", 2);
    private static final Set<String> IGNORED_TITLE_PARTS = new LinkedHashSet<String>() { // from class: acr.browser.lightning.reading.ArticleTextExtractor.1
        {
            add("hacker news");
            add("facebook");
            add("home");
            add("articles");
        }
    };
    private static final OutputFormatter DEFAULT_FORMATTER = new OutputFormatter();
    private static final List<Pattern> CLEAN_AUTHOR_PATTERNS = Collections.singletonList(Pattern.compile("By\\S*(.*)[\\.,].*"));

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class ImageComparator implements Comparator<ImageResult> {
        private ImageComparator() {
        }

        public /* synthetic */ ImageComparator(int i2) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(ImageResult imageResult, ImageResult imageResult2) {
            return imageResult2.weight.compareTo(imageResult.weight);
        }
    }

    public ArticleTextExtractor() {
        setUnlikely("com(bx|ment|munity)|dis(qus|cuss)|e(xtra|[-]?mail)|foot|header|menu|re(mark|ply)|rss|sh(are|outbox)|sponsora(d|ll|gegate|rchive|ttachment)|(pag(er|ination))|popup|print|login|si(debar|gn|ngle)");
        setPositive("(^(body|content|h?entry|main|page|post|text|blog|story|haupt))|arti(cle|kel)|instapaper_body");
        setNegative("nav($|igation)|user|com(ment|bx)|(^com-)|contact|foot|masthead|(me(dia|ta))|outbrain|promo|related|scroll|(sho(utbox|pping))|sidebar|sponsor|tags|tool|widget|player|disclaimer|toc|infobox|vcard");
    }

    private static void addScore(Element element, int i2) {
        setScore(element, i2 + getScore(element));
    }

    private int calcWeight(Element element) {
        int i2 = this.POSITIVE.matcher(element.className()).find() ? 35 : 0;
        if (this.POSITIVE.matcher(element.id()).find()) {
            i2 += 45;
        }
        if (this.UNLIKELY.matcher(element.className()).find()) {
            i2 -= 20;
        }
        if (this.UNLIKELY.matcher(element.id()).find()) {
            i2 -= 20;
        }
        if (this.NEGATIVE.matcher(element.className()).find()) {
            i2 -= 50;
        }
        if (this.NEGATIVE.matcher(element.id()).find()) {
            i2 -= 50;
        }
        String attr = element.attr("style");
        if (attr != null && !attr.isEmpty() && NEGATIVE_STYLE.matcher(attr).find()) {
            i2 -= 50;
        }
        String attr2 = element.attr("itemprop");
        if (attr2 != null && !attr2.isEmpty() && this.POSITIVE.matcher(attr2).find()) {
            i2 += 100;
        }
        String lowerCase = element.html().toLowerCase(Locale.ROOT);
        return (lowerCase.contains(" id=\"article-body\"") || lowerCase.contains(" class=\"article-body\"") || lowerCase.contains(" id=\"article_body\"") || lowerCase.contains(" class=\"article_body\"")) ? i2 + 150 : i2;
    }

    private static int calcWeightForChild(Element element, String str) {
        int round = ((SHelper.count(str, "&quot;") + SHelper.count(str, "&lt;")) + SHelper.count(str, "&gt;")) + SHelper.count(str, "px") > 5 ? -30 : (int) Math.round(str.length() / 35.0d);
        addScore(element, round);
        return round;
    }

    private static String cleanTitle(String str) {
        String[] split = str.split("\\|");
        int length = split.length;
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        for (String str2 : split) {
            if (!IGNORED_TITLE_PARTS.contains(str2.toLowerCase(Locale.ROOT).trim()) && (i2 != length - 1 || sb.length() <= str2.length())) {
                if (i2 > 0) {
                    sb.append('|');
                }
                sb.append(str2);
                i2++;
            }
        }
        return SHelper.innerTrim(sb.toString());
    }

    private static Element determineImageSource(Element element, List<ImageResult> list) {
        int i2;
        int i3;
        int i4;
        boolean z;
        String attr;
        Elements select = element.select("img");
        if (select.isEmpty()) {
            select = element.parent().select("img");
        }
        Iterator<T> it = select.iterator();
        int i5 = 0;
        Element element2 = null;
        double d = 1.0d;
        int i6 = 0;
        while (it.hasNext()) {
            Element element3 = (Element) it.next();
            String attr2 = element3.attr("src");
            if (!attr2.isEmpty() && !isAdImage(attr2)) {
                try {
                    int parseInt = Integer.parseInt(element3.attr("height"));
                    i2 = parseInt >= 50 ? 20 : -20;
                    i3 = parseInt;
                } catch (Exception unused) {
                    i2 = 0;
                    i3 = 0;
                }
                try {
                    int parseInt2 = Integer.parseInt(element3.attr("width"));
                    i2 = parseInt2 >= 50 ? i2 + 20 : i2 - 20;
                    i4 = parseInt2;
                } catch (Exception unused2) {
                    i4 = 0;
                }
                String attr3 = element3.attr("alt");
                if (attr3.length() > 35) {
                    i2 += 20;
                }
                String attr4 = element3.attr(BookmarksWriter.TITLE);
                if (attr4.length() > 35) {
                    i2 += 20;
                }
                if (element3.parent() == null || (attr = element3.parent().attr("rel")) == null || !attr.contains("nofollow")) {
                    z = false;
                } else {
                    i2 -= 40;
                    z = attr.contains("nofollow");
                }
                int i7 = (int) (i2 * d);
                if (i7 > i6) {
                    d /= 2.0d;
                    element2 = element3;
                    i6 = i7;
                }
                list.add(new ImageResult(attr2, Integer.valueOf(i7), attr4, i3, i4, attr3, z));
            }
        }
        Collections.sort(list, new ImageComparator(i5));
        return element2;
    }

    private static String doTitleSplits(String str, String str2) {
        String str3 = "";
        int i2 = 0;
        for (String str4 : str.split(str2)) {
            if (str4.length() > i2) {
                i2 = str4.length();
                str3 = str4;
            }
        }
        return str3.replace("&raquo;", " ").replace("»", " ").trim();
    }

    private String extractAuthorDescription(Document document, String str) {
        if (!str.isEmpty()) {
            Elements select = document.select(".byline > .bio");
            if ((select != null && !select.isEmpty()) || ((select = document.select(".byline span[class*=teaser]")) != null && !select.isEmpty())) {
                return select.first().text();
            }
            try {
                Element bestMatchElement = getBestMatchElement(document.select(":containsOwn(" + str + ')'));
                if (bestMatchElement != null) {
                    return bestMatchElement.text();
                }
            } catch (Selector.SelectorParseException unused) {
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String extractAuthorName(Document document) {
        Iterator<Pattern> it;
        Exception e;
        Element bestMatchElement;
        String innerTrim;
        Element first = document.select("body [rel*=author]").first();
        String innerTrim2 = first != null ? SHelper.innerTrim(first.ownText()) : "";
        if (innerTrim2.isEmpty()) {
            Element first2 = document.select("head meta[name=author]").first();
            if (first2 != null) {
                innerTrim2 = SHelper.innerTrim(first2.attr("content"));
            }
            if (innerTrim2.isEmpty()) {
                innerTrim2 = SHelper.innerTrim(document.select("head meta[property=article:author]").attr("content"));
            }
            if (innerTrim2.isEmpty()) {
                innerTrim2 = SHelper.innerTrim(document.select("head meta[property=twitter:creator]").attr("content"));
            }
            if (innerTrim2.isEmpty()) {
                innerTrim2 = SHelper.innerTrim(document.select("meta[itemprop=author], span[itemprop=author]").attr("content"));
            }
            if (innerTrim2.isEmpty()) {
                try {
                    Elements select = document.select("a[rel=author],.byline-name,.byLineTag,.byline,.author,.by,.writer,.address");
                    if (select == null || select.isEmpty()) {
                        select = document.select("body [class*=author]");
                    }
                    if (select == null || select.isEmpty()) {
                        select = document.select("body [title*=author]");
                    }
                    if (select == null || select.isEmpty()) {
                        select = document.select(".staff_info dl a[href]");
                    }
                    if (select == null || select.isEmpty()) {
                        select = document.select("cite[class*=source]");
                    }
                    if (select != null && (bestMatchElement = getBestMatchElement(select)) != null) {
                        String text = bestMatchElement.text();
                        try {
                            if (text.length() < 4) {
                                text = bestMatchElement.text();
                            }
                            innerTrim = SHelper.innerTrim(IGNORE_AUTHOR_PARTS.matcher(text).replaceAll(""));
                        } catch (Exception e2) {
                            e = e2;
                            innerTrim2 = text;
                            e = e;
                            System.out.println(e.toString());
                            it = CLEAN_AUTHOR_PATTERNS.iterator();
                            while (it.hasNext()) {
                            }
                            return innerTrim2;
                        }
                        try {
                            if (innerTrim.contains(",")) {
                                innerTrim = innerTrim.split(",")[0];
                            }
                            innerTrim2 = innerTrim;
                        } catch (Exception e3) {
                            e = e3;
                            innerTrim2 = innerTrim;
                            System.out.println(e.toString());
                            it = CLEAN_AUTHOR_PATTERNS.iterator();
                            while (it.hasNext()) {
                            }
                            return innerTrim2;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            }
        }
        it = CLEAN_AUTHOR_PATTERNS.iterator();
        while (it.hasNext()) {
            Matcher matcher = it.next().matcher(innerTrim2);
            if (matcher.matches()) {
                return SHelper.innerTrim(matcher.group(1));
            }
        }
        return innerTrim2;
    }

    private static String extractCanonicalUrl(Document document) {
        String replaceSpaces = SHelper.replaceSpaces(document.select("head link[rel=canonical]").attr("href"));
        if (!replaceSpaces.isEmpty()) {
            return replaceSpaces;
        }
        String replaceSpaces2 = SHelper.replaceSpaces(document.select("head meta[property=og:url]").attr("content"));
        return replaceSpaces2.isEmpty() ? SHelper.replaceSpaces(document.select("head meta[name=twitter:url]").attr("content")) : replaceSpaces2;
    }

    private JResult extractContent(JResult jResult, String str, OutputFormatter outputFormatter, Boolean bool, int i2) {
        if (str.isEmpty()) {
            jk.m6316("html string is empty!?");
        } else {
            try {
                return extractContent(jResult, Jsoup.parse(str), str, outputFormatter, bool, i2);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private JResult extractContent(JResult jResult, Document document, String str, OutputFormatter outputFormatter, Boolean bool, int i2) {
        Document mo11066clone = document.mo11066clone();
        JResult extractContent = extractContent(jResult, document, str, outputFormatter, bool, i2, true);
        if (extractContent == null) {
            return null;
        }
        return extractContent.getText().isEmpty() ? extractContent(jResult, mo11066clone, str, outputFormatter, bool, i2, false) : extractContent;
    }

    private JResult extractContent(JResult jResult, Document document, String str, OutputFormatter outputFormatter, Boolean bool, int i2, boolean z) {
        ArrayList arrayList;
        Element determineImageSource;
        if (document == null) {
            return null;
        }
        jResult.setTitle(extractTitle(document));
        jResult.setDescription(extractDescription(document));
        jResult.setCanonicalUrl(extractCanonicalUrl(document));
        jResult.setType(extractType(document));
        jResult.setSitename(extractSitename(document));
        jResult.setLanguage(extractLanguage(document));
        jResult.setAuthorName(extractAuthorName(document));
        jResult.setAuthorDescription(extractAuthorDescription(document, jResult.getAuthorName()));
        Date extractDate = extractDate(document);
        if (extractDate == null) {
            extractDate = parseDate(SHelper.estimateDate(jResult.getUrl()));
        }
        jResult.setDate(extractDate);
        if (z) {
            prepareDocument(document);
        }
        Element bestMatchElement = getBestMatchElement(getNodes(document, str));
        if (bestMatchElement != null) {
            if (bool.booleanValue() && (determineImageSource = determineImageSource(bestMatchElement, (arrayList = new ArrayList()))) != null) {
                jResult.setImageUrl(SHelper.replaceSpaces(determineImageSource.attr("src")));
                jResult.setImages(arrayList);
            }
            String removeTitleFromText = removeTitleFromText(outputFormatter.getFormattedText(bestMatchElement).replace("~!@#$%^&*%^%$%##$$#@!", "\n").replaceAll("\n\n\n+", "\n\n"), jResult.getTitle());
            if (removeTitleFromText.length() > jResult.getTitle().length()) {
                if (i2 > 0 && removeTitleFromText.length() > i2) {
                    removeTitleFromText = utf8truncate(removeTitleFromText, i2);
                }
                jResult.setText(removeTitleFromText);
                if (jResult.getTitle().isEmpty()) {
                    jResult.setTitle(d43.m4536(jResult.getUrl(), "", "", ""));
                }
            }
            String node = bestMatchElement.toString();
            Integer num = 0;
            Iterator<T> it = bestMatchElement.select("a[href]").iterator();
            while (it.hasNext()) {
                Element element = (Element) it.next();
                num = Integer.valueOf(node.indexOf(element.toString(), num.intValue()));
                jResult.addLink(element.attr("abs:href"), element.text(), num);
            }
        }
        if (bool.booleanValue() && jResult.getImageUrl().isEmpty()) {
            jResult.setImageUrl(extractImageUrl(document));
        }
        jResult.setRssUrl(extractRssUrl(document));
        jResult.setVideoUrl(extractVideoUrl(document));
        jResult.setFaviconUrl(extractFaviconUrl(document));
        jResult.setKeywords(extractKeywords(document));
        if (jResult.getAuthorName().length() > 255) {
            jResult.setAuthorName(utf8truncate(jResult.getAuthorName(), 255));
        }
        String snippet = getSnippet(jResult.getAuthorDescription());
        if (getSnippet(jResult.getText()).equals(snippet) || getSnippet(jResult.getDescription()).equals(snippet)) {
            jResult.setAuthorDescription("");
        } else if (jResult.getAuthorDescription().length() > MAX_AUTHOR_DESC_LENGHT) {
            jResult.setAuthorDescription(utf8truncate(jResult.getAuthorDescription(), MAX_AUTHOR_DESC_LENGHT));
        }
        if (jResult.getImageUrl().length() > 255) {
            jResult.setImageUrl("");
        }
        return jResult;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cf, code lost:
    
        if (r5.hasAttr("content") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0112, code lost:
    
        if (r0.hasAttr("content") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0144, code lost:
    
        r5 = r0.attr("content");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012a, code lost:
    
        if (r0.hasAttr("content") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0142, code lost:
    
        if (r0.hasAttr("content") != false) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Date extractDate(Document document) {
        Element element;
        Element element2;
        String attr;
        Element first = document.select("meta[name=ptime]").first();
        String innerTrim = first != null ? SHelper.innerTrim(first.attr("content")) : "";
        if (innerTrim.isEmpty()) {
            innerTrim = SHelper.innerTrim(document.select("meta[name=utime]").attr("content"));
        }
        if (innerTrim.isEmpty()) {
            innerTrim = SHelper.innerTrim(document.select("meta[name=pdate]").attr("content"));
        }
        if (innerTrim.isEmpty()) {
            innerTrim = SHelper.innerTrim(document.select("meta[property=article:published]").attr("content"));
        }
        if (innerTrim.isEmpty()) {
            return parseDate(innerTrim);
        }
        Elements select = document.select("meta[property=article:published_time]");
        if (!select.isEmpty()) {
            Element element3 = (Element) select.get(0);
            if (element3.hasAttr("content")) {
                attr = element3.attr("content");
                try {
                    attr = attr.endsWith("Z") ? attr.substring(0, attr.length() - 1).concat("GMT-00:00") : String.format(attr.substring(0, attr.length() - 6), attr.substring(attr.length() - 6, attr.length()));
                } catch (StringIndexOutOfBoundsException unused) {
                }
                return parseDate(attr);
            }
        }
        Elements select2 = document.select("meta[property=dateCreated], span[property=dateCreated]");
        if (select2.isEmpty()) {
            Elements select3 = document.select("meta[itemprop=datePublished], span[itemprop=datePublished]");
            if (!select3.isEmpty()) {
                element = (Element) select3.get(0);
                if (!element.hasAttr("content")) {
                    if (element.hasAttr("value")) {
                        attr = element.attr("value");
                        return parseDate(attr);
                    }
                }
                attr = element.attr("content");
                return parseDate(attr);
            }
            Elements select4 = document.select("meta[name=OriginalPublicationDate]");
            if (!select4.isEmpty()) {
                element2 = (Element) select4.get(0);
            }
            Elements select5 = document.select("meta[name=DisplayDate]");
            if (!select5.isEmpty()) {
                element2 = (Element) select5.get(0);
            }
            Elements select6 = document.select("meta[name*=date]");
            if (!select6.isEmpty()) {
                element2 = (Element) select6.get(0);
            }
            Elements select7 = document.select(".date-header");
            if (select7.isEmpty()) {
                return null;
            }
            element = (Element) select7.get(0);
            attr = element.text();
            return parseDate(attr);
        }
        element = (Element) select2.get(0);
    }

    private static String extractDescription(Document document) {
        String innerTrim = SHelper.innerTrim(document.select("head meta[name=description]").attr("content"));
        if (!innerTrim.isEmpty()) {
            return innerTrim;
        }
        String innerTrim2 = SHelper.innerTrim(document.select("head meta[property=og:description]").attr("content"));
        return innerTrim2.isEmpty() ? SHelper.innerTrim(document.select("head meta[name=twitter:description]").attr("content")) : innerTrim2;
    }

    private static String extractFaviconUrl(Document document) {
        String replaceSpaces = SHelper.replaceSpaces(document.select("head link[rel=icon]").attr("href"));
        return replaceSpaces.isEmpty() ? SHelper.replaceSpaces(document.select("head link[rel^=shortcut],link[rel$=icon]").attr("href")) : replaceSpaces;
    }

    private static String extractImageUrl(Document document) {
        String replaceSpaces = SHelper.replaceSpaces(document.select("head meta[property=og:image]").attr("content"));
        if (!replaceSpaces.isEmpty()) {
            return replaceSpaces;
        }
        String replaceSpaces2 = SHelper.replaceSpaces(document.select("head meta[name=twitter:image]").attr("content"));
        if (!replaceSpaces2.isEmpty()) {
            return replaceSpaces2;
        }
        String replaceSpaces3 = SHelper.replaceSpaces(document.select("link[rel=image_src]").attr("href"));
        return replaceSpaces3.isEmpty() ? SHelper.replaceSpaces(document.select("head meta[name=thumbnail]").attr("content")) : replaceSpaces3;
    }

    private static Collection<String> extractKeywords(Document document) {
        String str;
        String innerTrim = SHelper.innerTrim(document.select("head meta[name=keywords]").attr("content"));
        if (innerTrim.startsWith("[") && innerTrim.endsWith("]")) {
            innerTrim = f30.m5277(1, 1, innerTrim);
        }
        String[] split = innerTrim.split("\\s*,\\s*");
        int length = split.length;
        return (length > 1 || !(length <= 0 || (str = split[0]) == null || str.isEmpty())) ? Arrays.asList(split) : Collections.EMPTY_LIST;
    }

    private static String extractLanguage(Document document) {
        String innerTrim = SHelper.innerTrim(document.select("head meta[property=language]").attr("content"));
        if (innerTrim.isEmpty()) {
            innerTrim = SHelper.innerTrim(document.select("html").attr("lang"));
            if (innerTrim.isEmpty()) {
                innerTrim = SHelper.innerTrim(document.select("head meta[property=og:locale]").attr("content"));
            }
        }
        return (innerTrim.isEmpty() || innerTrim.length() <= 2) ? innerTrim : innerTrim.substring(0, 2);
    }

    private static String extractRssUrl(Document document) {
        return SHelper.replaceSpaces(document.select("link[rel=alternate]").select("link[type=application/rss+xml]").attr("href"));
    }

    private static String extractSitename(Document document) {
        String innerTrim = SHelper.innerTrim(document.select("head meta[property=og:site_name]").attr("content"));
        if (innerTrim.isEmpty()) {
            innerTrim = SHelper.innerTrim(document.select("head meta[name=twitter:site]").attr("content"));
        }
        return innerTrim.isEmpty() ? SHelper.innerTrim(document.select("head meta[property=og:site_name]").attr("content")) : innerTrim;
    }

    private static String extractTitle(Document document) {
        String cleanTitle = cleanTitle(document.title());
        if (!cleanTitle.isEmpty()) {
            return cleanTitle;
        }
        String innerTrim = SHelper.innerTrim(document.select("head title").text());
        if (!innerTrim.isEmpty()) {
            return innerTrim;
        }
        String innerTrim2 = SHelper.innerTrim(document.select("head meta[name=title]").attr("content"));
        if (!innerTrim2.isEmpty()) {
            return innerTrim2;
        }
        String innerTrim3 = SHelper.innerTrim(document.select("head meta[property=og:title]").attr("content"));
        if (!innerTrim3.isEmpty()) {
            return innerTrim3;
        }
        String innerTrim4 = SHelper.innerTrim(document.select("head meta[name=twitter:title]").attr("content"));
        return innerTrim4.isEmpty() ? SHelper.innerTrim(document.select("h1:first-of-type").text()) : innerTrim4;
    }

    private static String extractType(Document document) {
        return SHelper.innerTrim(document.select("head meta[property=og:type]").attr("content"));
    }

    private static String extractVideoUrl(Document document) {
        return SHelper.replaceSpaces(document.select("head meta[property=og:video]").attr("content"));
    }

    private Element getBestMatchElement(Collection<Element> collection) {
        int i2 = -200;
        Element element = null;
        for (Element element2 : collection) {
            int weight = getWeight(element2, false);
            if (weight > i2) {
                element = element2;
                i2 = weight;
            }
        }
        return element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Collection<Element> getNodes(Document document, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(64);
        Iterator<T> it = document.select("body").select("*").iterator();
        int i2 = 100;
        while (it.hasNext()) {
            Element element = (Element) it.next();
            if (NODES.matcher(element.tagName()).matches()) {
                linkedHashMap.put(element, null);
                setScore(element, i2);
                i2 /= 2;
            }
        }
        if (linkedHashMap.size() == 0) {
            try {
                Elements select = Jsoup.parse(str.replace("\r\n", "~!@#$%^&*%^%$%##$$#@!").replace("\r", "~!@#$%^&*%^%$%##$$#@!").replace("\n", "~!@#$%^&*%^%$%##$$#@!")).select("body");
                if (select != null && select.size() > 0) {
                    Element element2 = (Element) select.get(0);
                    linkedHashMap.put(element2, null);
                    setScore(element2, i2);
                }
            } catch (Throwable unused) {
            }
        }
        return linkedHashMap.keySet();
    }

    private static int getScore(Element element) {
        try {
            return Integer.parseInt(element.attr("gravityScore"));
        } catch (Exception unused) {
            return 0;
        }
    }

    private static String getSnippet(String str) {
        return str.length() >= 50 ? str.substring(0, 50) : str;
    }

    private int getWeight(Element element, boolean z) {
        Element first;
        int calcWeight = calcWeight(element) + ((int) Math.round((element.ownText().length() / 100.0d) * 10.0d)) + weightChildNodes(element);
        return (!z || (first = element.select("[extragravityscore]").first()) == null) ? calcWeight : calcWeight + Integer.parseInt(first.attr("extragravityscore"));
    }

    private static boolean isAdImage(String str) {
        return SHelper.count(str, "ad") >= 2;
    }

    private static Date parseDate(String str) {
        return new Date(0L);
    }

    private static void prepareDocument(Document document) {
        removeScriptsAndStyles(document);
    }

    private static Document removeScriptsAndStyles(Document document) {
        Iterator<T> it = document.getElementsByTag("script").iterator();
        while (it.hasNext()) {
            ((Element) it.next()).remove();
        }
        Iterator<T> it2 = document.getElementsByTag("noscript").iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).remove();
        }
        Iterator<T> it3 = document.getElementsByTag("style").iterator();
        while (it3.hasNext()) {
            ((Element) it3.next()).remove();
        }
        return document;
    }

    private static String removeTitleFromText(String str, String str2) {
        return str;
    }

    private ArticleTextExtractor setNegative(String str) {
        this.negativeStr = str;
        this.NEGATIVE = Pattern.compile(str);
        return this;
    }

    private ArticleTextExtractor setPositive(String str) {
        this.positiveStr = str;
        this.POSITIVE = Pattern.compile(str);
        return this;
    }

    private static void setScore(Element element, int i2) {
        element.attr("gravityScore", Integer.toString(i2));
    }

    private ArticleTextExtractor setUnlikely(String str) {
        this.unlikelyStr = str;
        this.UNLIKELY = Pattern.compile(str);
        return this;
    }

    private static String utf8truncate(String str, int i2) {
        int i3;
        StringBuilder sb = new StringBuilder(i2);
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char charAt = str.charAt(i5);
            if (charAt <= 127) {
                i3 = 1;
            } else if (charAt <= 2047) {
                i3 = 2;
            } else {
                if (charAt > 55295) {
                    if (charAt <= 56319) {
                        i3 = 4;
                    } else if (charAt <= 57343) {
                        i3 = 0;
                    }
                }
                i3 = 3;
            }
            i4 += i3;
            if (i4 > i2) {
                break;
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    private int weightChildNodes(Element element) {
        int i2;
        ArrayList arrayList = new ArrayList(5);
        Iterator<T> it = element.children().iterator();
        Element element2 = null;
        int i3 = 0;
        while (true) {
            i2 = 20;
            if (!it.hasNext()) {
                break;
            }
            Element element3 = (Element) it.next();
            String ownText = element3.ownText();
            int length = ownText.length();
            if (length >= 20) {
                if (length > 200) {
                    i3 += Math.max(50, length / 10);
                }
                if (element3.tagName().equals("h1") || element3.tagName().equals("h2")) {
                    i3 += 30;
                } else if (element3.tagName().equals("div") || element3.tagName().equals("p")) {
                    i3 += calcWeightForChild(element3, ownText);
                    if (element3.tagName().equals("p") && length > 50) {
                        arrayList.add(element3);
                    }
                    if (element3.className().toLowerCase(Locale.ROOT).equals("caption")) {
                        element2 = element3;
                    }
                }
            }
        }
        Iterator<T> it2 = element.children().iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            Element element4 = (Element) it2.next();
            if (this.NEGATIVE.matcher(element4.id()).find() || this.NEGATIVE.matcher(element4.className()).find()) {
                i4 -= 30;
            } else {
                Iterator<T> it3 = element4.children().iterator();
                while (it3.hasNext()) {
                    Element element5 = (Element) it3.next();
                    String ownText2 = element5.ownText();
                    int length2 = ownText2.length();
                    if (length2 >= i2) {
                        int max = length2 > 200 ? Math.max(50, length2 / 10) : 0;
                        if (element5.tagName().equals("h1") || element5.tagName().equals("h2")) {
                            max += 30;
                        } else if (element5.tagName().equals("div") || element5.tagName().equals("p")) {
                            max += calcWeightForChild(element5, ownText2);
                        }
                        i4 += max;
                    }
                    i2 = 20;
                }
            }
            i2 = 20;
        }
        int i5 = (i4 / 3) + i3;
        if (element2 != null) {
            i5 += 30;
        }
        if (arrayList.size() >= 2) {
            Iterator<T> it4 = element.children().iterator();
            while (it4.hasNext()) {
                Element element6 = (Element) it4.next();
                if ("h1;h2;h3;h4;h5;h6".contains(element6.tagName())) {
                    i5 += 20;
                } else if ("table;li;td;th".contains(element6.tagName())) {
                    addScore(element6, -30);
                }
                if ("p".contains(element6.tagName())) {
                    addScore(element6, 30);
                }
            }
        }
        return i5;
    }

    public ArticleTextExtractor addNegative(String str) {
        setNegative(this.negativeStr + '|' + str);
        return this;
    }

    public ArticleTextExtractor addPositive(String str) {
        return setPositive(this.positiveStr + '|' + str);
    }

    public ArticleTextExtractor addUnlikely(String str) {
        return setUnlikely(this.unlikelyStr + '|' + str);
    }

    public JResult extractContent(JResult jResult, String str) {
        return extractContent(jResult, str, this.formatter, Boolean.TRUE, 0);
    }

    public JResult extractContent(JResult jResult, String str, int i2) {
        return extractContent(jResult, str, this.formatter, Boolean.TRUE, i2);
    }

    public JResult extractContent(String str) {
        return extractContent(new JResult(), str, 0);
    }

    public JResult extractContent(String str, int i2) {
        return extractContent(new JResult(), str, i2);
    }

    public void setOutputFormatter(OutputFormatter outputFormatter) {
        this.formatter = outputFormatter;
    }

    public void stripUnlikelyCandidates(Document document) {
        Iterator<T> it = document.select("body").select("*").iterator();
        while (it.hasNext()) {
            Element element = (Element) it.next();
            String className = element.className();
            Locale locale = Locale.ROOT;
            String lowerCase = className.toLowerCase(locale);
            String lowerCase2 = element.id().toLowerCase(locale);
            if (this.NEGATIVE.matcher(lowerCase).find() || this.NEGATIVE.matcher(lowerCase2).find()) {
                element.remove();
            }
        }
    }
}
