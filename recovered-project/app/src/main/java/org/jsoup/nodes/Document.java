package org.jsoup.nodes;

import acr.browser.lightning.view.BookmarksWriter;
import i.jw0;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.helper.DataUtil;
import org.jsoup.helper.Validate;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;
import org.jsoup.select.Evaluator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Document extends Element {

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final Evaluator.Tag f18501 = new Evaluator.Tag(BookmarksWriter.TITLE);

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public OutputSettings f18502;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public Parser f18503;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public Connection f18504;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public QuirksMode f18505;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final String f18506;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class OutputSettings implements Cloneable {

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public Entities.EscapeMode f18510 = Entities.EscapeMode.base;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public Charset f18511 = DataUtil.UTF_8;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public boolean f18513 = true;

        /* renamed from: ۦۖۜ, reason: contains not printable characters */
        public boolean f18512 = false;

        /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
        public int f18507 = 1;

        /* renamed from: ۦۖۖ, reason: contains not printable characters */
        public int f18508 = 30;

        /* renamed from: ۦۖۗ, reason: contains not printable characters */
        public Syntax f18509 = Syntax.html;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Syntax {
            public static final Syntax html;
            public static final Syntax xml;

            /* renamed from: ۦۖۘ, reason: contains not printable characters */
            public static final /* synthetic */ Syntax[] f18514;

            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, org.jsoup.nodes.Document$OutputSettings$Syntax] */
            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, org.jsoup.nodes.Document$OutputSettings$Syntax] */
            static {
                ?? r0 = new Enum("html", 0);
                html = r0;
                ?? r1 = new Enum("xml", 1);
                xml = r1;
                f18514 = new Syntax[]{r0, r1};
            }

            public static Syntax valueOf(String str) {
                return (Syntax) Enum.valueOf(Syntax.class, str);
            }

            public static Syntax[] values() {
                return (Syntax[]) f18514.clone();
            }
        }

        public Charset charset() {
            return this.f18511;
        }

        public OutputSettings charset(String str) {
            charset(Charset.forName(str));
            return this;
        }

        public OutputSettings charset(Charset charset) {
            this.f18511 = charset;
            return this;
        }

        public OutputSettings clone() {
            try {
                OutputSettings outputSettings = (OutputSettings) super.clone();
                outputSettings.charset(this.f18511.name());
                outputSettings.f18510 = Entities.EscapeMode.valueOf(this.f18510.name());
                return outputSettings;
            } catch (CloneNotSupportedException e) {
                jw0.m6359(e);
                return null;
            }
        }

        public OutputSettings escapeMode(Entities.EscapeMode escapeMode) {
            this.f18510 = escapeMode;
            return this;
        }

        public Entities.EscapeMode escapeMode() {
            return this.f18510;
        }

        public int indentAmount() {
            return this.f18507;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [int, boolean] */
        public OutputSettings indentAmount(int i2) {
            Validate.isTrue((~i2) >>> 31);
            this.f18507 = i2;
            return this;
        }

        public int maxPaddingWidth() {
            return this.f18508;
        }

        public OutputSettings maxPaddingWidth(int i2) {
            Validate.isTrue(i2 >= -1);
            this.f18508 = i2;
            return this;
        }

        public OutputSettings outline(boolean z) {
            this.f18512 = z;
            return this;
        }

        public boolean outline() {
            return this.f18512;
        }

        public OutputSettings prettyPrint(boolean z) {
            this.f18513 = z;
            return this;
        }

        public boolean prettyPrint() {
            return this.f18513;
        }

        public Syntax syntax() {
            return this.f18509;
        }

        public OutputSettings syntax(Syntax syntax) {
            this.f18509 = syntax;
            if (syntax == Syntax.xml) {
                escapeMode(Entities.EscapeMode.xhtml);
            }
            return this;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class QuirksMode {
        public static final QuirksMode limitedQuirks;
        public static final QuirksMode noQuirks;
        public static final QuirksMode quirks;

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public static final /* synthetic */ QuirksMode[] f18515;

        /* JADX WARN: Type inference failed for: r0v0, types: [org.jsoup.nodes.Document$QuirksMode, java.lang.Enum] */
        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.nodes.Document$QuirksMode, java.lang.Enum] */
        /* JADX WARN: Type inference failed for: r2v2, types: [org.jsoup.nodes.Document$QuirksMode, java.lang.Enum] */
        static {
            ?? r0 = new Enum("noQuirks", 0);
            noQuirks = r0;
            ?? r1 = new Enum("quirks", 1);
            quirks = r1;
            ?? r2 = new Enum("limitedQuirks", 2);
            limitedQuirks = r2;
            f18515 = new QuirksMode[]{r0, r1, r2};
        }

        public static QuirksMode valueOf(String str) {
            return (QuirksMode) Enum.valueOf(QuirksMode.class, str);
        }

        public static QuirksMode[] values() {
            return (QuirksMode[]) f18515.clone();
        }
    }

    public Document(String str) {
        this(Parser.NamespaceHtml, str);
    }

    public Document(String str, String str2) {
        this(str, str2, Parser.htmlParser());
    }

    public Document(String str, String str2, Parser parser) {
        super(new Tag("#root", str), str2);
        this.f18502 = new OutputSettings();
        this.f18505 = QuirksMode.noQuirks;
        this.f18506 = str2;
        this.f18503 = parser;
    }

    public static Document createShell(String str) {
        Validate.notNull(str);
        Document document = new Document(str);
        Element appendElement = document.appendElement("html");
        appendElement.appendElement("head");
        appendElement.appendElement("body");
        return document;
    }

    public Element body() {
        Element firstElementChild = firstElementChild();
        while (true) {
            if (firstElementChild == null) {
                firstElementChild = appendElement("html");
                break;
            }
            if (firstElementChild.nameIs("html")) {
                break;
            }
            firstElementChild = firstElementChild.nextElementSibling();
        }
        Element firstElementChild2 = firstElementChild.firstElementChild();
        while (firstElementChild2 != null) {
            if (firstElementChild2.nameIs("body") || firstElementChild2.nameIs("frameset")) {
                return firstElementChild2;
            }
            firstElementChild2 = firstElementChild2.nextElementSibling();
        }
        return firstElementChild.appendElement("body");
    }

    public Charset charset() {
        return this.f18502.charset();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (r3.name().equals("xml") == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void charset(Charset charset) {
        XmlDeclaration xmlDeclaration;
        this.f18502.charset(charset);
        OutputSettings.Syntax syntax = outputSettings().syntax();
        if (syntax == OutputSettings.Syntax.html) {
            Element selectFirst = selectFirst("meta[charset]");
            if (selectFirst == null) {
                selectFirst = head().appendElement("meta");
            }
            selectFirst.attr("charset", charset().displayName());
            select("meta[name=charset]").remove2();
            return;
        }
        if (syntax == OutputSettings.Syntax.xml) {
            Node firstChild = firstChild();
            if (firstChild instanceof XmlDeclaration) {
                xmlDeclaration = (XmlDeclaration) firstChild;
            }
            xmlDeclaration = new XmlDeclaration("xml", false);
            prependChild(xmlDeclaration);
            xmlDeclaration.attr("version", "1.0");
            xmlDeclaration.attr("encoding", charset().displayName());
        }
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    /* renamed from: clone */
    public Document mo11066clone() {
        Document document = (Document) super.mo11066clone();
        Attributes attributes = this.f18521;
        if (attributes != null) {
            document.f18521 = attributes.clone();
        }
        document.f18502 = this.f18502.clone();
        return document;
    }

    public Connection connection() {
        Connection connection = this.f18504;
        return connection == null ? Jsoup.newSession() : connection;
    }

    public Document connection(Connection connection) {
        Validate.notNull(connection);
        this.f18504 = connection;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.jsoup.nodes.Element] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public Element createElement(String str) {
        String str2;
        Tag valueOf = this.f18503.tagSet().valueOf(str, this.f18503.defaultNamespace(), ParseSettings.preserveCase);
        ?? r4 = this;
        while (true) {
            if (r4 == 0) {
                str2 = null;
                break;
            }
            Attributes attributes = r4.f18521;
            if (attributes != null) {
                String str3 = Element.f18519;
                if (attributes.hasKey(str3)) {
                    str2 = r4.f18521.get(str3);
                    break;
                }
            }
            r4 = r4.parent();
        }
        return new Element(valueOf, str2);
    }

    public DocumentType documentType() {
        Iterator<E> it = this.f18520.iterator();
        while (it.hasNext()) {
            Node node = (Node) it.next();
            if (!(node instanceof DocumentType)) {
                if (!(node instanceof LeafNode)) {
                    break;
                }
            } else {
                return (DocumentType) node;
            }
        }
        return null;
    }

    public FormElement expectForm(String str) {
        Iterator<T> it = select(str).iterator();
        while (it.hasNext()) {
            Element element = (Element) it.next();
            if (element instanceof FormElement) {
                return (FormElement) element;
            }
        }
        Validate.fail("No form elements matched the query '%s' in the document.", str);
        return null;
    }

    public List<FormElement> forms() {
        return select("form").forms();
    }

    public Element head() {
        Element firstElementChild = firstElementChild();
        while (true) {
            if (firstElementChild == null) {
                firstElementChild = appendElement("html");
                break;
            }
            if (firstElementChild.nameIs("html")) {
                break;
            }
            firstElementChild = firstElementChild.nextElementSibling();
        }
        for (Element firstElementChild2 = firstElementChild.firstElementChild(); firstElementChild2 != null; firstElementChild2 = firstElementChild2.nextElementSibling()) {
            if (firstElementChild2.nameIs("head")) {
                return firstElementChild2;
            }
        }
        return firstElementChild.prependElement("head");
    }

    public String location() {
        return this.f18506;
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    public String nodeName() {
        return "#document";
    }

    public OutputSettings outputSettings() {
        return this.f18502;
    }

    public Document outputSettings(OutputSettings outputSettings) {
        Validate.notNull(outputSettings);
        this.f18502 = outputSettings;
        return this;
    }

    public Document parser(Parser parser) {
        this.f18503 = parser;
        return this;
    }

    public Parser parser() {
        return this.f18503;
    }

    public QuirksMode quirksMode() {
        return this.f18505;
    }

    public Document quirksMode(QuirksMode quirksMode) {
        this.f18505 = quirksMode;
        return this;
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    public Document shallowClone() {
        Document document = new Document(tag().namespace(), baseUri(), this.f18503);
        Attributes attributes = this.f18521;
        if (attributes != null) {
            document.f18521 = attributes.clone();
        }
        document.f18502 = this.f18502.clone();
        return document;
    }

    @Override // org.jsoup.nodes.Element
    public Element text(String str) {
        body().text(str);
        return this;
    }

    public String title() {
        Element selectFirst = head().selectFirst(f18501);
        return selectFirst != null ? StringUtil.normaliseWhitespace(selectFirst.text()).trim() : "";
    }

    public void title(String str) {
        Validate.notNull(str);
        Element selectFirst = head().selectFirst(f18501);
        if (selectFirst == null) {
            selectFirst = head().appendElement(BookmarksWriter.TITLE);
        }
        selectFirst.text(str);
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void mo11067(QuietAppendable quietAppendable) {
        Node firstChild = firstChild();
        if (firstChild != null) {
            d m11109 = d.m11109(firstChild, quietAppendable);
            while (firstChild != null) {
                m11109.traverse(firstChild);
                firstChild = firstChild.nextSibling();
            }
        }
    }
}
