package org.jsoup.select;

import i.f30;
import i.vs1;
import i.yg0;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.jsoup.helper.Regex;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.LeafNode;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.PseudoTextElement;
import org.jsoup.nodes.TextNode;
import org.jsoup.nodes.XmlDeclaration;
import org.jsoup.parser.ParseSettings;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class Evaluator {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class AllElements extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return true;
        }

        public String toString() {
            return "*";
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 10;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Attribute extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18644;

        public Attribute(String str) {
            this.f18644 = str;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return element2.hasAttr(this.f18644);
        }

        public String toString() {
            return f30.m5288("[", this.f18644, "]");
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 2;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static abstract class AttributeKeyPair extends Evaluator {

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public final String f18645;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18646;

        public AttributeKeyPair(String str, String str2) {
            Validate.notEmpty(str);
            Validate.notNull(str2);
            this.f18646 = Normalizer.normalize(str);
            if ((str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""))) {
                Validate.isTrue(str2.length() > 1, "Quoted value must have content");
                str2 = str2.substring(1, str2.length() - 1);
            }
            this.f18645 = Normalizer.lowerCase(str2);
        }

        public AttributeKeyPair(String str, String str2, boolean z) {
            this(str, str2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class AttributeStarting extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18647;

        public AttributeStarting(String str) {
            Validate.notNull(str);
            this.f18647 = Normalizer.lowerCase(str);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            Iterator<org.jsoup.nodes.Attribute> it = element2.attributes().asList().iterator();
            while (it.hasNext()) {
                if (Normalizer.lowerCase(it.next().getKey()).startsWith(this.f18647)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return f30.m5288("[^", this.f18647, "]");
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 6;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class AttributeWithValue extends AttributeKeyPair {
        public AttributeWithValue(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            String str = this.f18646;
            return element2.hasAttr(str) && this.f18645.equalsIgnoreCase(element2.attr(str));
        }

        public String toString() {
            return vs1.m9730("[", this.f18646, "=", this.f18645, "]");
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 3;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class AttributeWithValueContaining extends AttributeKeyPair {
        public AttributeWithValueContaining(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            String str = this.f18646;
            return element2.hasAttr(str) && Normalizer.lowerCase(element2.attr(str)).contains(this.f18645);
        }

        public String toString() {
            return vs1.m9730("[", this.f18646, "*=", this.f18645, "]");
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 6;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class AttributeWithValueEnding extends AttributeKeyPair {
        public AttributeWithValueEnding(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            String str = this.f18646;
            return element2.hasAttr(str) && Normalizer.lowerCase(element2.attr(str)).endsWith(this.f18645);
        }

        public String toString() {
            return vs1.m9730("[", this.f18646, "$=", this.f18645, "]");
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 4;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class AttributeWithValueMatching extends Evaluator {

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public final Regex f18648;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18649;

        public AttributeWithValueMatching(String str, Pattern pattern) {
            this(str, Regex.fromPattern(pattern));
        }

        public AttributeWithValueMatching(String str, Regex regex) {
            this.f18649 = Normalizer.normalize(str);
            this.f18648 = regex;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            String str = this.f18649;
            return element2.hasAttr(str) && this.f18648.matcher(element2.attr(str)).find();
        }

        public String toString() {
            return vs1.m9730("[", this.f18649, "~=", this.f18648.toString(), "]");
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 8;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class AttributeWithValueNot extends AttributeKeyPair {
        public AttributeWithValueNot(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return !this.f18645.equalsIgnoreCase(element2.attr(this.f18646));
        }

        public String toString() {
            return vs1.m9730("[", this.f18646, "!=", this.f18645, "]");
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 3;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class AttributeWithValueStarting extends AttributeKeyPair {
        public AttributeWithValueStarting(String str, String str2) {
            super(str, str2);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            String str = this.f18646;
            return element2.hasAttr(str) && Normalizer.lowerCase(element2.attr(str)).startsWith(this.f18645);
        }

        public String toString() {
            return vs1.m9730("[", this.f18646, "^=", this.f18645, "]");
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 4;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Class extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18650;

        public Class(String str) {
            this.f18650 = str;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return element2.hasClass(this.f18650);
        }

        public String toString() {
            return f30.m5292(".", this.f18650);
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 8;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ContainsData extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18651;

        public ContainsData(String str) {
            this.f18651 = Normalizer.lowerCase(str);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return Normalizer.lowerCase(element2.data()).contains(this.f18651);
        }

        public String toString() {
            return f30.m5288(":containsData(", this.f18651, ")");
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ContainsOwnText extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18652;

        public ContainsOwnText(String str) {
            this.f18652 = Normalizer.lowerCase(StringUtil.normaliseWhitespace(str));
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return Normalizer.lowerCase(element2.ownText()).contains(this.f18652);
        }

        public String toString() {
            return f30.m5288(":containsOwn(", this.f18652, ")");
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ContainsText extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18653;

        public ContainsText(String str) {
            this.f18653 = Normalizer.lowerCase(StringUtil.normaliseWhitespace(str));
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return Normalizer.lowerCase(element2.text()).contains(this.f18653);
        }

        public String toString() {
            return f30.m5288(":contains(", this.f18653, ")");
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 10;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ContainsWholeOwnText extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18654;

        public ContainsWholeOwnText(String str) {
            this.f18654 = str;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return element2.wholeOwnText().contains(this.f18654);
        }

        public String toString() {
            return f30.m5288(":containsWholeOwnText(", this.f18654, ")");
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ContainsWholeText extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18655;

        public ContainsWholeText(String str) {
            this.f18655 = str;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return element2.wholeText().contains(this.f18655);
        }

        public String toString() {
            return f30.m5288(":containsWholeText(", this.f18655, ")");
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 10;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static abstract class CssNthEvaluator extends Evaluator {

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public final int f18656;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final int f18657;

        public CssNthEvaluator(int i2) {
            this(0, i2);
        }

        public CssNthEvaluator(int i2, int i3) {
            this.f18657 = i2;
            this.f18656 = i3;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001f A[RETURN, SYNTHETIC] */
        @Override // org.jsoup.select.Evaluator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean matches(Element element, Element element2) {
            Element parent = element2.parent();
            if (parent != null && !(parent instanceof Document)) {
                int mo11182 = mo11182(element2);
                int i2 = this.f18657;
                int i3 = this.f18656;
                if (i2 != 0) {
                    int i4 = mo11182 - i3;
                    if (i4 * i2 < 0 || i4 % i2 != 0) {
                    }
                } else if (mo11182 == i3) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            int i2 = this.f18656;
            int i3 = this.f18657;
            return String.format(i3 == 0 ? ":%s(%3$d)" : i2 == 0 ? ":%s(%2$dn)" : ":%s(%2$dn%3$+d)", mo11183(), Integer.valueOf(i3), Integer.valueOf(i2));
        }

        /* renamed from: ۦۖ۠, reason: contains not printable characters */
        public abstract int mo11182(Element element);

        /* renamed from: ۦۖۡ, reason: contains not printable characters */
        public abstract String mo11183();
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Id extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18658;

        public Id(String str) {
            this.f18658 = str;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return this.f18658.equals(element2.id());
        }

        public String toString() {
            return f30.m5292("#", this.f18658);
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 2;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IndexEquals extends IndexEvaluator {
        public IndexEquals(int i2) {
            super(i2);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return element2.elementSiblingIndex() == this.f18659;
        }

        public String toString() {
            return String.format(":eq(%d)", Integer.valueOf(this.f18659));
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static abstract class IndexEvaluator extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final int f18659;

        public IndexEvaluator(int i2) {
            this.f18659 = i2;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IndexGreaterThan extends IndexEvaluator {
        public IndexGreaterThan(int i2) {
            super(i2);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return element2.elementSiblingIndex() > this.f18659;
        }

        public String toString() {
            return String.format(":gt(%d)", Integer.valueOf(this.f18659));
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IndexLessThan extends IndexEvaluator {
        public IndexLessThan(int i2) {
            super(i2);
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return element != element2 && element2.elementSiblingIndex() < this.f18659;
        }

        public String toString() {
            return String.format(":lt(%d)", Integer.valueOf(this.f18659));
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IsEmpty extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            for (Node firstChild = element2.firstChild(); firstChild != null; firstChild = firstChild.nextSibling()) {
                if (firstChild instanceof TextNode) {
                    if (!((TextNode) firstChild).isBlank()) {
                        return false;
                    }
                } else if (!(firstChild instanceof Comment) && !(firstChild instanceof XmlDeclaration) && !(firstChild instanceof DocumentType)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IsFirstChild extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            Element parent = element2.parent();
            return (parent == null || (parent instanceof Document) || element2 != parent.firstElementChild()) ? false : true;
        }

        public String toString() {
            return ":first-child";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IsFirstOfType extends IsNthOfType {
        public IsFirstOfType() {
            super(0, 1);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        public String toString() {
            return ":first-of-type";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IsLastChild extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            Element parent = element2.parent();
            return (parent == null || (parent instanceof Document) || element2 != parent.lastElementChild()) ? false : true;
        }

        public String toString() {
            return ":last-child";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IsLastOfType extends IsNthLastOfType {
        public IsLastOfType() {
            super(0, 1);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        public String toString() {
            return ":last-of-type";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IsNthChild extends CssNthEvaluator {
        public IsNthChild(int i2, int i3) {
            super(i2, i3);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* renamed from: ۦۖ۠ */
        public final int mo11182(Element element) {
            return element.elementSiblingIndex() + 1;
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* renamed from: ۦۖۡ */
        public final String mo11183() {
            return "nth-child";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IsNthLastChild extends CssNthEvaluator {
        public IsNthLastChild(int i2, int i3) {
            super(i2, i3);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* renamed from: ۦۖ۠ */
        public final int mo11182(Element element) {
            if (element.parent() == null) {
                return 0;
            }
            return element.parent().childrenSize() - element.elementSiblingIndex();
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* renamed from: ۦۖۡ */
        public final String mo11183() {
            return "nth-last-child";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class IsNthLastOfType extends CssNthEvaluator {
        public IsNthLastOfType(int i2, int i3) {
            super(i2, i3);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* renamed from: ۦۖ۠ */
        public final int mo11182(Element element) {
            int i2 = 0;
            if (element.parent() != null) {
                for (Element element2 = element; element2 != null; element2 = element2.nextElementSibling()) {
                    if (element2.normalName().equals(element.normalName())) {
                        i2++;
                    }
                }
            }
            return i2;
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* renamed from: ۦۖۡ */
        public final String mo11183() {
            return "nth-last-of-type";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class IsNthOfType extends CssNthEvaluator {
        public IsNthOfType(int i2, int i3) {
            super(i2, i3);
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* renamed from: ۦۖ۠ */
        public final int mo11182(Element element) {
            Element parent = element.parent();
            if (parent == null) {
                return 0;
            }
            int childNodeSize = parent.childNodeSize();
            int i2 = 0;
            for (int i3 = 0; i3 < childNodeSize; i3++) {
                Node childNode = parent.childNode(i3);
                if (childNode.normalName().equals(element.normalName())) {
                    i2++;
                }
                if (childNode == element) {
                    break;
                }
            }
            return i2;
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        /* renamed from: ۦۖۡ */
        public final String mo11183() {
            return "nth-of-type";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IsOnlyChild extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            Element parent = element2.parent();
            return (parent == null || (parent instanceof Document) || !element2.siblingElements().isEmpty()) ? false : true;
        }

        public String toString() {
            return ":only-child";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IsOnlyOfType extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            Element parent = element2.parent();
            if (parent == null || (parent instanceof Document)) {
                return false;
            }
            int i2 = 0;
            for (Element firstElementChild = parent.firstElementChild(); firstElementChild != null; firstElementChild = firstElementChild.nextElementSibling()) {
                if (firstElementChild.normalName().equals(element2.normalName())) {
                    i2++;
                }
                if (i2 > 1) {
                    break;
                }
            }
            return i2 == 1;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IsRoot extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            if (element instanceof Document) {
                element = element.firstElementChild();
            }
            return element2 == element;
        }

        public String toString() {
            return ":root";
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 1;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class MatchText extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public static boolean f18660;

        public MatchText() {
            if (f18660) {
                return;
            }
            f18660 = true;
            System.err.println("WARNING: :matchText selector is deprecated and will be removed in jsoup 1.24.1. Use Element#selectNodes(String, Class) with selector ::textnode and class TextNode instead.");
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            if (element2 instanceof PseudoTextElement) {
                return true;
            }
            for (TextNode textNode : element2.textNodes()) {
                PseudoTextElement pseudoTextElement = new PseudoTextElement(org.jsoup.parser.Tag.valueOf(element2.tagName(), element2.tag().namespace(), ParseSettings.preserveCase), element2.baseUri(), element2.attributes());
                textNode.replaceWith(pseudoTextElement);
                pseudoTextElement.appendChild(textNode);
            }
            return false;
        }

        public String toString() {
            return ":matchText";
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return -1;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Matches extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final Regex f18661;

        public Matches(Pattern pattern) {
            this(Regex.fromPattern(pattern));
        }

        public Matches(Regex regex) {
            this.f18661 = regex;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return this.f18661.matcher(element2.text()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", this.f18661);
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 8;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class MatchesOwn extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final Regex f18662;

        public MatchesOwn(Pattern pattern) {
            this(Regex.fromPattern(pattern));
        }

        public MatchesOwn(Regex regex) {
            this.f18662 = regex;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return this.f18662.matcher(element2.ownText()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", this.f18662);
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 7;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class MatchesWholeOwnText extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final Regex f18663;

        public MatchesWholeOwnText(Pattern pattern) {
            this(Regex.fromPattern(pattern));
        }

        public MatchesWholeOwnText(Regex regex) {
            this.f18663 = regex;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return this.f18663.matcher(element2.wholeOwnText()).find();
        }

        public String toString() {
            return String.format(":matchesWholeOwnText(%s)", this.f18663);
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 7;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class MatchesWholeText extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final Regex f18664;

        public MatchesWholeText(Pattern pattern) {
            this.f18664 = Regex.fromPattern(pattern);
        }

        public MatchesWholeText(Regex regex) {
            this.f18664 = regex;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return this.f18664.matcher(element2.wholeText()).find();
        }

        public String toString() {
            return String.format(":matchesWholeText(%s)", this.f18664);
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 8;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Tag extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18665;

        public Tag(String str) {
            this.f18665 = str;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return element2.nameIs(this.f18665);
        }

        public String toString() {
            return String.valueOf(this.f18665);
        }

        @Override // org.jsoup.select.Evaluator
        /* renamed from: ۦۖ۫ */
        public final int mo6556() {
            return 1;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class TagEndsWith extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18666;

        public TagEndsWith(String str) {
            this.f18666 = str;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return element2.normalName().endsWith(this.f18666);
        }

        public String toString() {
            return f30.m5292("*|", this.f18666);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class TagStartsWith extends Evaluator {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final String f18667;

        public TagStartsWith(String str) {
            this.f18667 = str;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            return element2.normalName().startsWith(this.f18667);
        }

        public String toString() {
            return vs1.m9737(this.f18667, "|*");
        }
    }

    public Predicate<Element> asPredicate(Element element) {
        return new yg0(1, this, element);
    }

    public abstract boolean matches(Element element, Element element2);

    public boolean matches(Element element, LeafNode leafNode) {
        return false;
    }

    /* renamed from: ۦۖۢ */
    public boolean mo8550() {
        return false;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m11181(Element element, Node node) {
        if (node instanceof Element) {
            return matches(element, (Element) node);
        }
        if ((node instanceof LeafNode) && mo8550()) {
            return matches(element, (LeafNode) node);
        }
        return false;
    }

    /* renamed from: ۦۖ۫ */
    public int mo6556() {
        return 5;
    }

    /* renamed from: ۦۖ۬ */
    public void mo7296() {
    }
}
