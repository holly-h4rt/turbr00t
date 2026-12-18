package org.jsoup.parser;

import i.jw0;
import i.mq2;
import i.uv2;
import java.util.Objects;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Tag implements Cloneable {
    public static int Block = 4;
    public static int Data = 256;
    public static int FormSubmittable = 512;
    public static int InlineContainer = 8;
    public static int Known = 1;
    public static int PreserveWhitespace = 64;
    public static int RcData = 128;
    public static int SeenSelfClose = 32;
    public static int SelfClose = 16;
    public static int TextBoundary = 1024;
    public static int Void = 2;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f18619;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f18620;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f18621;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f18622;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public String f18623;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Tag(String str) {
        this(str, Normalizer.normalize(str), Parser.NamespaceHtml);
        ParseSettings parseSettings = ParseSettings.htmlDefault;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Tag(String str, String str2) {
        this(str, Normalizer.normalize(str), str2);
        ParseSettings parseSettings = ParseSettings.htmlDefault;
    }

    public Tag(String str, String str2, String str3) {
        this.f18622 = 0;
        this.f18619 = 0;
        this.f18621 = str;
        this.f18623 = str2;
        this.f18620 = str3;
        m11170();
    }

    public static boolean isKnownTag(String str) {
        return TagSet.f18624.get(str, Parser.NamespaceHtml) != null;
    }

    public static Tag valueOf(String str) {
        return valueOf(str, Parser.NamespaceHtml, ParseSettings.preserveCase);
    }

    public static Tag valueOf(String str, String str2, ParseSettings parseSettings) {
        return TagSet.Html().m11173(str, null, str2, parseSettings.preserveTagCase());
    }

    public static Tag valueOf(String str, ParseSettings parseSettings) {
        return valueOf(str, Parser.NamespaceHtml, parseSettings);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m11166(String str) {
        boolean z = !str.isEmpty() && StringUtil.isAsciiLetter(str.charAt(0));
        for (int i2 = 0; z && i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            z = (charAt == '<' || charAt == '>' || charAt == '/' || charAt == 0 || charAt == 65533 || StringUtil.isWhitespace(charAt)) ? false : true;
        }
        Validate.isTrue(z, "Data and RcData tag names must start with an ASCII letter and contain no whitespace, '<', '>', '/', null, or replacement characters");
    }

    public Tag clear(int i2) {
        int i3 = this.f18622 & (~i2);
        this.f18622 = i3;
        int i4 = Known;
        if (i2 != i4) {
            this.f18622 = i3 | i4;
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Tag) {
            Tag tag = (Tag) obj;
            if (Objects.equals(this.f18621, tag.f18621) && Objects.equals(this.f18620, tag.f18620) && Objects.equals(this.f18623, tag.f18623) && this.f18622 == tag.f18622) {
                return true;
            }
        }
        return false;
    }

    public boolean formatAsBlock() {
        return (this.f18622 & InlineContainer) != 0;
    }

    public String getName() {
        return this.f18621;
    }

    public int hashCode() {
        return Objects.hash(this.f18621, this.f18620);
    }

    public boolean is(int i2) {
        return (this.f18622 & i2) != 0;
    }

    public boolean isBlock() {
        return (this.f18622 & Block) != 0;
    }

    public boolean isEmpty() {
        return (this.f18622 & Void) != 0;
    }

    public boolean isFormSubmittable() {
        return (this.f18622 & FormSubmittable) != 0;
    }

    public boolean isInline() {
        return (this.f18622 & Block) == 0;
    }

    public boolean isKnownTag() {
        return (this.f18622 & Known) != 0;
    }

    public boolean isSelfClosing() {
        int i2 = this.f18622;
        return ((SelfClose & i2) == 0 && (i2 & Void) == 0) ? false : true;
    }

    public String localName() {
        int indexOf = this.f18621.indexOf(58);
        String str = this.f18621;
        return indexOf != -1 ? str.substring(indexOf + 1) : str;
    }

    public String name() {
        return this.f18621;
    }

    public Tag name(String str) {
        if (is(RcData) || is(Data)) {
            m11166(str);
        }
        this.f18621 = str;
        ParseSettings parseSettings = ParseSettings.htmlDefault;
        this.f18623 = Normalizer.normalize(str);
        m11170();
        return this;
    }

    public String namespace() {
        return this.f18620;
    }

    public Tag namespace(String str) {
        this.f18620 = str;
        m11170();
        return this;
    }

    public String normalName() {
        return this.f18623;
    }

    public String prefix() {
        int indexOf = this.f18621.indexOf(58);
        return indexOf == -1 ? "" : this.f18621.substring(0, indexOf);
    }

    public boolean preserveWhitespace() {
        return (this.f18622 & PreserveWhitespace) != 0;
    }

    public Tag set(int i2) {
        if (((RcData | Data) & i2) != 0) {
            m11166(this.f18621);
        }
        this.f18622 = i2 | this.f18622 | Known;
        return this;
    }

    public String toString() {
        return this.f18621;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final mq2 m11167() {
        if (is(RcData)) {
            return mq2.f9756;
        }
        if (is(Data)) {
            return mq2.f9750;
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m11168(int i2) {
        return (this.f18619 & i2) != 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Tag clone() {
        try {
            return (Tag) super.clone();
        } catch (CloneNotSupportedException e) {
            jw0.m6359(e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        r6 = 129;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m11170() {
        char c;
        String str = this.f18623;
        String str2 = this.f18620;
        str2.getClass();
        int hashCode = str2.hashCode();
        if (hashCode == -2078206768) {
            if (str2.equals(Parser.NamespaceHtml)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != -296110905) {
            if (hashCode == 1725132794 && str2.equals(Parser.NamespaceMathml)) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str2.equals(Parser.NamespaceSvg)) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            r6 = StringUtil.inSorted(str, uv2.f14899) ? 32 : 0;
            if (StringUtil.inSorted(str, uv2.f14900)) {
                r6 |= 64;
            }
            if (StringUtil.inSorted(str, uv2.f14902)) {
                r6 |= 16;
            }
            if (StringUtil.inSorted(str, uv2.f14903)) {
                r6 |= 1;
            }
            if (StringUtil.inSorted(str, uv2.f14896)) {
                r6 |= 2;
            }
            if (StringUtil.inSorted(str, uv2.f14897)) {
                r6 |= 4;
            }
            if (StringUtil.inSorted(str, uv2.f14901)) {
                r6 |= 8;
            }
            if (StringUtil.inSorted(str, uv2.f14892)) {
                r6 |= 128;
            }
        } else if (c != 1) {
        }
        this.f18619 = r6;
    }
}
