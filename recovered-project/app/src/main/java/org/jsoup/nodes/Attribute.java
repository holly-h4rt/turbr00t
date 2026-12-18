package org.jsoup.nodes;

import i.jw0;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.SharedConstants;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Range;
import org.jsoup.parser.Parser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Attribute implements Map.Entry<String, String>, Cloneable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f18495;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f18496;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Attributes f18497;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final String[] f18494 = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final Pattern f18492 = Pattern.compile("[^-a-zA-Z0-9_:.]+");

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final Pattern f18493 = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]+");

    public Attribute(String str, String str2) {
        this(str, str2, null);
    }

    public Attribute(String str, String str2, Attributes attributes) {
        Validate.notNull(str);
        String trim = str.trim();
        Validate.notEmpty(trim);
        this.f18495 = trim;
        this.f18496 = str2;
        this.f18497 = attributes;
    }

    public static Attribute createFromEncoded(String str, String str2) {
        ThreadLocal threadLocal = Entities.f18523;
        return new Attribute(str, Parser.unescapeEntities(str2, true), null);
    }

    public static String getValidKey(String str, Document.OutputSettings.Syntax syntax) {
        int i2;
        if (str.isEmpty()) {
            return "_";
        }
        if (syntax == Document.OutputSettings.Syntax.xml) {
            int length = str.length();
            if (length != 0 && m11048(str.charAt(0))) {
                for (int i3 = 1; i3 < length; i3++) {
                    char charAt = str.charAt(i3);
                    if ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || ((charAt >= '0' && charAt <= '9') || charAt == '-' || charAt == '_' || charAt == ':' || charAt == '.'))) {
                    }
                }
            }
            String replaceAll = f18492.matcher(str).replaceAll("_");
            return !m11048(replaceAll.charAt(0)) ? StringUtil.concat('_', replaceAll) : replaceAll;
        }
        if (syntax != Document.OutputSettings.Syntax.html) {
            return str;
        }
        int length2 = str.length();
        if (length2 != 0) {
            while (i2 < length2) {
                char charAt2 = str.charAt(i2);
                i2 = (charAt2 > 31 && !((charAt2 >= 127 && charAt2 <= 159) || charAt2 == ' ' || charAt2 == '\"' || charAt2 == '\'' || charAt2 == '/' || charAt2 == '=')) ? i2 + 1 : 0;
            }
            return str;
        }
        return f18493.matcher(str).replaceAll("_");
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [int, boolean] */
    public static boolean isBooleanAttribute(String str) {
        return (~Arrays.binarySearch(f18494, Normalizer.lowerCase(str))) >>> 31;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m11048(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_' || c == ':';
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m11049(String str, String str2, QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        quietAppendable.append(str);
        if (outputSettings.syntax() == Document.OutputSettings.Syntax.html) {
            if (str2 == null) {
                return;
            }
            if ((str2.isEmpty() || str2.equalsIgnoreCase(str)) && isBooleanAttribute(str)) {
                return;
            }
        }
        quietAppendable.append("=\"");
        String m11052 = Attributes.m11052(str2);
        ThreadLocal threadLocal = Entities.f18523;
        Entities.m11084(m11052, quietAppendable, outputSettings.escapeMode(), outputSettings.charset(), 2);
        quietAppendable.append('\"');
    }

    public Attribute clone() {
        try {
            return (Attribute) super.clone();
        } catch (CloneNotSupportedException e) {
            jw0.m6359(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Attribute attribute = (Attribute) obj;
            if (Objects.equals(this.f18495, attribute.f18495) && Objects.equals(this.f18496, attribute.f18496)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public String getKey() {
        return this.f18495;
    }

    @Override // java.util.Map.Entry
    public String getValue() {
        return Attributes.m11052(this.f18496);
    }

    public boolean hasDeclaredValue() {
        return this.f18496 != null;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return Objects.hash(this.f18495, this.f18496);
    }

    public String html() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        QuietAppendable wrap = QuietAppendable.wrap(borrowBuilder);
        Document.OutputSettings outputSettings = new Document.OutputSettings();
        String str = this.f18495;
        m11049(getValidKey(str, outputSettings.syntax()), this.f18496, wrap, outputSettings);
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    public String localName() {
        int indexOf = this.f18495.indexOf(58);
        String str = this.f18495;
        return indexOf != -1 ? str.substring(indexOf + 1) : str;
    }

    public String namespace() {
        Attributes attributes = this.f18497;
        if (attributes != null) {
            String str = (String) attributes.userData(SharedConstants.XmlnsAttr + prefix());
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public String prefix() {
        int indexOf = this.f18495.indexOf(58);
        return indexOf == -1 ? "" : this.f18495.substring(0, indexOf);
    }

    public void setKey(String str) {
        int m11057;
        Validate.notNull(str);
        String trim = str.trim();
        Validate.notEmpty(trim);
        Attributes attributes = this.f18497;
        if (attributes != null && (m11057 = attributes.m11057(this.f18495)) != -1) {
            this.f18497.f18499[m11057] = trim;
        }
        this.f18495 = trim;
    }

    @Override // java.util.Map.Entry
    public String setValue(String str) {
        int m11057;
        String str2 = this.f18496;
        Attributes attributes = this.f18497;
        if (attributes != null && (m11057 = attributes.m11057(this.f18495)) != -1) {
            str2 = this.f18497.get(this.f18495);
            this.f18497.f18500[m11057] = str;
        }
        this.f18496 = str;
        return Attributes.m11052(str2);
    }

    public Range.AttributeRange sourceRange() {
        Attributes attributes = this.f18497;
        return attributes == null ? Range.AttributeRange.f18552 : attributes.sourceRange(this.f18495);
    }

    public String toString() {
        return html();
    }
}
