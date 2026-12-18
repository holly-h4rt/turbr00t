package org.jsoup.parser;

import i.rt2;
import i.un2;
import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Parser implements Cloneable {
    public static final String NamespaceHtml = "http://www.w3.org/1999/xhtml";
    public static final String NamespaceMathml = "http://www.w3.org/1998/Math/MathML";
    public static final String NamespaceSvg = "http://www.w3.org/2000/svg";
    public static final String NamespaceXml = "http://www.w3.org/XML/1998/namespace";

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public TagSet f18607;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ReentrantLock f18608;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f18609;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final rt2 f18610;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ParseErrorList f18611;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f18612;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ParseSettings f18613;

    public Parser(rt2 rt2Var) {
        this.f18612 = false;
        this.f18608 = new ReentrantLock();
        this.f18610 = rt2Var;
        this.f18613 = rt2Var.mo8909();
        this.f18611 = ParseErrorList.noTracking();
        this.f18609 = 512;
    }

    public Parser(Parser parser) {
        this.f18612 = false;
        this.f18608 = new ReentrantLock();
        this.f18610 = parser.f18610.mo8905();
        ParseErrorList parseErrorList = parser.f18611;
        this.f18611 = new ParseErrorList(parseErrorList.f18603, parseErrorList.f18604);
        ParseSettings parseSettings = parser.f18613;
        this.f18613 = new ParseSettings(parseSettings.f18606, parseSettings.f18605);
        this.f18612 = parser.f18612;
        this.f18609 = parser.f18609;
        this.f18607 = new TagSet(parser.tagSet());
    }

    public static Parser htmlParser() {
        return new Parser(new HtmlTreeBuilder());
    }

    public static Document parse(String str, String str2) {
        HtmlTreeBuilder htmlTreeBuilder = new HtmlTreeBuilder();
        htmlTreeBuilder.mo8912(new StringReader(str), str2, new Parser(htmlTreeBuilder));
        do {
        } while (htmlTreeBuilder.m8919());
        htmlTreeBuilder.m8916();
        return htmlTreeBuilder.f13070;
    }

    public static Document parseBodyFragment(String str, String str2) {
        Document createShell = Document.createShell(str2);
        Element body = createShell.body();
        body.appendChildren(parseFragment(str, body, str2));
        return createShell;
    }

    public static List<Node> parseFragment(String str, Element element, String str2) {
        HtmlTreeBuilder htmlTreeBuilder = new HtmlTreeBuilder();
        return htmlTreeBuilder.m8907(new StringReader(str), element, str2, new Parser(htmlTreeBuilder));
    }

    public static List<Node> parseFragment(String str, Element element, String str2, ParseErrorList parseErrorList) {
        HtmlTreeBuilder htmlTreeBuilder = new HtmlTreeBuilder();
        Parser parser = new Parser(htmlTreeBuilder);
        parser.f18611 = parseErrorList;
        return htmlTreeBuilder.m8907(new StringReader(str), element, str2, parser);
    }

    public static List<Node> parseXmlFragment(String str, String str2) {
        XmlTreeBuilder xmlTreeBuilder = new XmlTreeBuilder();
        return xmlTreeBuilder.m8907(new StringReader(str), null, str2, new Parser(xmlTreeBuilder));
    }

    public static String unescapeEntities(String str, boolean z) {
        Validate.notNull(str);
        return str.indexOf(38) >= 0 ? htmlParser().unescape(str, z) : str;
    }

    public static Parser xmlParser() {
        return new Parser(new XmlTreeBuilder());
    }

    public Parser clone() {
        return new Parser(this);
    }

    public String defaultNamespace() {
        return getTreeBuilder().defaultNamespace();
    }

    public ParseErrorList getErrors() {
        return this.f18611;
    }

    public int getMaxDepth() {
        return this.f18609;
    }

    public rt2 getTreeBuilder() {
        return this.f18610;
    }

    public boolean isTrackErrors() {
        return this.f18611.f18604 > 0;
    }

    public boolean isTrackPosition() {
        return this.f18612;
    }

    public Parser newInstance() {
        return new Parser(this);
    }

    public List<Node> parseFragmentInput(Reader reader, Element element, String str) {
        ReentrantLock reentrantLock = this.f18608;
        try {
            reentrantLock.lock();
            return this.f18610.m8907(reader, element, str, this);
        } finally {
            reentrantLock.unlock();
        }
    }

    public List<Node> parseFragmentInput(String str, Element element, String str2) {
        return parseFragmentInput(new StringReader(str), element, str2);
    }

    public Document parseInput(Reader reader, String str) {
        ReentrantLock reentrantLock = this.f18608;
        try {
            reentrantLock.lock();
            rt2 rt2Var = this.f18610;
            rt2Var.mo8912(reader, str, this);
            do {
            } while (rt2Var.m8919());
            rt2Var.m8916();
            return rt2Var.f13070;
        } finally {
            reentrantLock.unlock();
        }
    }

    public Document parseInput(String str, String str2) {
        return parseInput(new StringReader(str), str2);
    }

    public Parser setMaxDepth(int i2) {
        Validate.isTrue(i2 >= 1, "maxDepth must be >= 1");
        this.f18609 = i2;
        return this;
    }

    public Parser setTrackErrors(int i2) {
        this.f18611 = i2 > 0 ? ParseErrorList.tracking(i2) : ParseErrorList.noTracking();
        return this;
    }

    public Parser setTrackPosition(boolean z) {
        this.f18612 = z;
        return this;
    }

    public ParseSettings settings() {
        return this.f18613;
    }

    public Parser settings(ParseSettings parseSettings) {
        this.f18613 = parseSettings;
        return this;
    }

    public Parser tagSet(TagSet tagSet) {
        Validate.notNull(tagSet);
        this.f18607 = new TagSet(tagSet);
        return this;
    }

    public TagSet tagSet() {
        TagSet tagSet = this.f18607;
        if (tagSet != null) {
            return tagSet;
        }
        TagSet mo8913 = this.f18610.mo8913();
        this.f18607 = mo8913;
        return mo8913;
    }

    public String unescape(String str, boolean z) {
        int length;
        Validate.notNull(str);
        if (str.indexOf(38) < 0) {
            return str;
        }
        StringReader stringReader = new StringReader(str);
        rt2 rt2Var = this.f18610;
        rt2Var.mo8912(stringReader, "", this);
        un2 un2Var = new un2(rt2Var);
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        while (true) {
            CharacterReader characterReader = un2Var.f14774;
            if (characterReader.isEmpty()) {
                return StringUtil.releaseBuilder(borrowBuilder);
            }
            borrowBuilder.append(characterReader.consumeTo('&'));
            if (characterReader.m11119('&')) {
                characterReader.consume();
                int[] m9513 = un2Var.m9513(null, z);
                if (m9513 == null || (length = m9513.length) == 0) {
                    borrowBuilder.append('&');
                } else {
                    borrowBuilder.appendCodePoint(m9513[0]);
                    if (length == 2) {
                        borrowBuilder.appendCodePoint(m9513[1]);
                    }
                }
            }
        }
    }
}
