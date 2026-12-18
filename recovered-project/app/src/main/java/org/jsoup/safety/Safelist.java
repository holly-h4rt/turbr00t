package org.jsoup.safety;

import acr.browser.lightning.view.BookmarksWriter;
import i.si1;
import i.ta2;
import i.ua2;
import i.va2;
import i.wa2;
import i.xa2;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Element;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Safelist {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final wa2 f18633 = wa2.m9786(":all");

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f18634;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final HashMap f18635;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final HashMap f18636;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HashSet f18637;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final HashMap f18638;

    public Safelist() {
        this.f18637 = new HashSet();
        this.f18636 = new HashMap();
        this.f18638 = new HashMap();
        this.f18635 = new HashMap();
        this.f18634 = false;
    }

    public Safelist(Safelist safelist) {
        this();
        this.f18637.addAll(safelist.f18637);
        for (Map.Entry entry : safelist.f18636.entrySet()) {
            this.f18636.put((wa2) entry.getKey(), new HashSet((Collection) entry.getValue()));
        }
        for (Map.Entry entry2 : safelist.f18638.entrySet()) {
            this.f18638.put((wa2) entry2.getKey(), new HashMap((Map) entry2.getValue()));
        }
        for (Map.Entry entry3 : safelist.f18635.entrySet()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry entry4 : ((Map) entry3.getValue()).entrySet()) {
                hashMap.put((ta2) entry4.getKey(), new HashSet((Collection) entry4.getValue()));
            }
            this.f18635.put((wa2) entry3.getKey(), hashMap);
        }
        this.f18634 = safelist.f18634;
    }

    public static Safelist basic() {
        return new Safelist().addTags("a", "b", "blockquote", "br", "cite", "code", "dd", "dl", "dt", "em", "i", "li", "ol", "p", "pre", "q", "small", "span", "strike", "strong", "sub", "sup", "u", "ul").addAttributes("a", "href").addAttributes("blockquote", "cite").addAttributes("q", "cite").addProtocols("a", "href", "ftp", "http", "https", "mailto").addProtocols("blockquote", "cite", "http", "https").addProtocols("cite", "cite", "http", "https").addEnforcedAttribute("a", "rel", "nofollow");
    }

    public static Safelist basicWithImages() {
        return basic().addTags("img").addAttributes("img", "align", "alt", "height", "src", BookmarksWriter.TITLE, "width").addProtocols("img", "src", "http", "https");
    }

    public static Safelist none() {
        return new Safelist();
    }

    public static Safelist relaxed() {
        return new Safelist().addTags("a", "b", "blockquote", "br", "caption", "cite", "code", "col", "colgroup", "dd", "div", "dl", "dt", "em", "h1", "h2", "h3", "h4", "h5", "h6", "i", "img", "li", "ol", "p", "pre", "q", "small", "span", "strike", "strong", "sub", "sup", "table", "tbody", "td", "tfoot", "th", "thead", "tr", "u", "ul").addAttributes("a", "href", BookmarksWriter.TITLE).addAttributes("blockquote", "cite").addAttributes("col", "span", "width").addAttributes("colgroup", "span", "width").addAttributes("img", "align", "alt", "height", "src", BookmarksWriter.TITLE, "width").addAttributes("ol", "start", "type").addAttributes("q", "cite").addAttributes("table", "summary", "width").addAttributes("td", "abbr", "axis", "colspan", "rowspan", "width").addAttributes("th", "abbr", "axis", "colspan", "rowspan", "scope", "width").addAttributes("ul", "type").addProtocols("a", "href", "ftp", "http", "https", "mailto").addProtocols("blockquote", "cite", "http", "https").addProtocols("cite", "cite", "http", "https").addProtocols("img", "src", "http", "https").addProtocols("q", "cite", "http", "https");
    }

    public static Safelist simpleText() {
        return new Safelist().addTags("b", "em", "i", "strong", "u");
    }

    public Safelist addAttributes(String str, String... strArr) {
        Validate.notEmpty(str);
        Validate.notNull(strArr);
        Validate.isTrue(strArr.length > 0, "No attribute names supplied.");
        addTags(str);
        wa2 m9786 = wa2.m9786(str);
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            Validate.notEmpty(str2);
            hashSet.add(ta2.m9290(str2));
        }
        ((Set) this.f18636.computeIfAbsent(m9786, new si1(14))).addAll(hashSet);
        return this;
    }

    public Safelist addEnforcedAttribute(String str, String str2, String str3) {
        Validate.notEmpty(str);
        Validate.notEmpty(str2);
        Validate.notEmpty(str3);
        wa2 m9786 = wa2.m9786(str);
        this.f18637.add(m9786);
        ((Map) this.f18638.computeIfAbsent(m9786, new si1(17))).put(ta2.m9290(str2), new xa2(str3));
        return this;
    }

    public Safelist addProtocols(String str, String str2, String... strArr) {
        Validate.notEmpty(str);
        Validate.notEmpty(str2);
        Validate.notNull(strArr);
        Set set = (Set) ((Map) this.f18635.computeIfAbsent(wa2.m9786(str), new si1(15))).computeIfAbsent(ta2.m9290(str2), new si1(16));
        for (String str3 : strArr) {
            Validate.notEmpty(str3);
            set.add(new xa2(str3));
        }
        return this;
    }

    public Safelist addTags(String... strArr) {
        Validate.notNull(strArr);
        for (String str : strArr) {
            Validate.notEmpty(str);
            Validate.isFalse(str.equalsIgnoreCase("noscript"), "noscript is unsupported in Safelists, due to incompatibilities between parsers with and without script-mode enabled");
            this.f18637.add(wa2.m9786(str));
        }
        return this;
    }

    public Attributes getEnforcedAttributes(String str) {
        Attributes attributes = new Attributes();
        wa2 m9786 = wa2.m9786(str);
        HashMap hashMap = this.f18638;
        if (hashMap.containsKey(m9786)) {
            for (Map.Entry entry : ((Map) hashMap.get(m9786)).entrySet()) {
                attributes.put(((ta2) entry.getKey()).f16161, ((ua2) entry.getValue()).f16161);
            }
        }
        return attributes;
    }

    public boolean isSafeAttribute(String str, Element element, Attribute attribute) {
        wa2 m9786 = wa2.m9786(str);
        ta2 m9290 = ta2.m9290(attribute.getKey());
        Set set = (Set) this.f18636.get(m9786);
        if (set == null || !set.contains(m9290)) {
            Map map = (Map) this.f18638.get(m9786);
            return (map == null || !map.containsKey(m9290)) ? !str.equals(":all") && isSafeAttribute(":all", element, attribute) : ((ua2) map.get(m9290)).equals(new xa2(attribute.getValue()));
        }
        HashMap hashMap = this.f18635;
        if (hashMap.containsKey(m9786)) {
            Map map2 = (Map) hashMap.get(m9786);
            if (map2.containsKey(m9290)) {
                String absUrl = element.absUrl(attribute.getKey());
                if (absUrl.isEmpty() && !StringUtil.hasHttpScheme(attribute.getValue())) {
                    absUrl = attribute.getValue();
                }
                Iterator it = ((Set) map2.get(m9290)).iterator();
                while (it.hasNext()) {
                    String str2 = ((va2) it.next()).f16161;
                    if (!str2.equals("#")) {
                        String lowerCase = Normalizer.lowerCase(absUrl);
                        if (lowerCase.startsWith(str2) && lowerCase.length() > str2.length() && lowerCase.charAt(str2.length()) == ':') {
                        }
                    } else if (absUrl.startsWith("#") && !absUrl.matches(".*\\s.*")) {
                    }
                }
            }
        }
    }

    public boolean isSafeTag(String str) {
        return this.f18637.contains(wa2.m9786(str));
    }

    public Safelist preserveRelativeLinks(boolean z) {
        this.f18634 = z;
        return this;
    }

    public boolean preserveRelativeLinks() {
        return this.f18634;
    }

    public Safelist removeAttributes(String str, String... strArr) {
        Validate.notEmpty(str);
        Validate.notNull(strArr);
        Validate.isTrue(strArr.length > 0, "No attribute names supplied.");
        wa2 m9786 = wa2.m9786(str);
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            Validate.notEmpty(str2);
            hashSet.add(ta2.m9290(str2));
        }
        boolean contains = this.f18637.contains(m9786);
        HashMap hashMap = this.f18636;
        if (contains && hashMap.containsKey(m9786)) {
            Set set = (Set) hashMap.get(m9786);
            set.removeAll(hashSet);
            if (set.isEmpty()) {
                hashMap.remove(m9786);
            }
        }
        if (str.equals(":all")) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Set set2 = (Set) ((Map.Entry) it.next()).getValue();
                set2.removeAll(hashSet);
                if (set2.isEmpty()) {
                    it.remove();
                }
            }
        }
        return this;
    }

    public Safelist removeEnforcedAttribute(String str, String str2) {
        Validate.notEmpty(str);
        Validate.notEmpty(str2);
        wa2 m9786 = wa2.m9786(str);
        if (this.f18637.contains(m9786)) {
            HashMap hashMap = this.f18638;
            if (hashMap.containsKey(m9786)) {
                ta2 m9290 = ta2.m9290(str2);
                Map map = (Map) hashMap.get(m9786);
                map.remove(m9290);
                if (map.isEmpty()) {
                    hashMap.remove(m9786);
                }
            }
        }
        return this;
    }

    public Safelist removeProtocols(String str, String str2, String... strArr) {
        Validate.notEmpty(str);
        Validate.notEmpty(str2);
        Validate.notNull(strArr);
        wa2 m9786 = wa2.m9786(str);
        ta2 m9290 = ta2.m9290(str2);
        HashMap hashMap = this.f18635;
        Validate.isTrue(hashMap.containsKey(m9786), "Cannot remove a protocol that is not set.");
        Map map = (Map) hashMap.get(m9786);
        Validate.isTrue(map.containsKey(m9290), "Cannot remove a protocol that is not set.");
        Set set = (Set) map.get(m9290);
        for (String str3 : strArr) {
            Validate.notEmpty(str3);
            set.remove(new xa2(str3));
        }
        if (set.isEmpty()) {
            map.remove(m9290);
            if (map.isEmpty()) {
                hashMap.remove(m9786);
            }
        }
        return this;
    }

    public Safelist removeTags(String... strArr) {
        Validate.notNull(strArr);
        for (String str : strArr) {
            Validate.notEmpty(str);
            wa2 m9786 = wa2.m9786(str);
            if (this.f18637.remove(m9786)) {
                this.f18636.remove(m9786);
                this.f18638.remove(m9786);
                this.f18635.remove(m9786);
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m11176(wa2 wa2Var, ta2 ta2Var) {
        Set set = (Set) this.f18636.get(wa2Var);
        if (set == null || !set.contains(ta2Var)) {
            Map map = (Map) this.f18638.get(wa2Var);
            if (map == null || !map.containsKey(ta2Var)) {
                wa2 wa2Var2 = f18633;
                if (!wa2Var.equals(wa2Var2) && m11176(wa2Var2, ta2Var)) {
                    return true;
                }
            }
            return false;
        }
        Map map2 = (Map) this.f18635.get(wa2Var);
        if (map2 == null || !map2.containsKey(ta2Var)) {
            return false;
        }
    }
}
