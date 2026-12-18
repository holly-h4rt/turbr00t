package i;

import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.internal.LineMap;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.NodeInternals;
import org.jsoup.parser.CharacterReader;
import org.jsoup.parser.ParseError;
import org.jsoup.parser.ParseErrorList;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;
import org.jsoup.parser.TagSet;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class rt2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f13063;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public LineMap f13064;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public qn2 f13065;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f13067;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String f13069;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Document f13070;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public TagSet f13071;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public oi2 f13072;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public u0 f13073;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public ParseSettings f13074;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public CharacterReader f13075;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Parser f13076;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public un2 f13077;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ArrayList f13068 = new ArrayList();

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final pn2 f13066 = new pn2(this);

    public String defaultNamespace() {
        return Parser.NamespaceHtml;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public abstract boolean mo8899(u0 u0Var);

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean m8900(String str) {
        u0 u0Var = this.f13073;
        pn2 pn2Var = this.f13066;
        if (u0Var == pn2Var) {
            pn2 pn2Var2 = new pn2(this);
            pn2Var2.m8845(str);
            return mo8899(pn2Var2);
        }
        pn2Var.mo6777();
        pn2Var.m8845(str);
        return mo8899(pn2Var);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m8901(String str) {
        qn2 qn2Var = this.f13065;
        if (this.f13073 == qn2Var) {
            qn2Var = new qn2(this);
        } else {
            qn2Var.mo6777();
        }
        qn2Var.m8845(str);
        mo8899(qn2Var);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m8902(Node node) {
        m8918(node, false);
        oi2 oi2Var = this.f13072;
        if (oi2Var != null) {
            oi2Var.tail(node, this.f13068.size());
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m8903(Node node) {
        m8918(node, true);
        oi2 oi2Var = this.f13072;
        if (oi2Var != null) {
            oi2Var.head(node, this.f13068.size());
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public abstract void mo8904(Element element);

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public abstract rt2 mo8905();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Element mo8906() {
        Element element = (Element) this.f13068.remove(r0.size() - 1);
        m8902(element);
        return element;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final List m8907(Reader reader, Element element, String str, Parser parser) {
        mo8912(reader, str, parser);
        mo8904(element);
        do {
        } while (m8919());
        m8916();
        return mo8915();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m8908(String str, String str2) {
        if (m8911()) {
            Element m8910 = m8910();
            if (m8910.normalName().equals(str) && m8910.tag().namespace().equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public abstract ParseSettings mo8909();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Element m8910() {
        return (Element) vs1.m9742(1, this.f13068);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m8911() {
        return !this.f13068.isEmpty();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public void mo8912(Reader reader, String str, Parser parser) {
        Validate.notNullParam(reader, "input");
        Validate.notNullParam(str, "baseUri");
        Validate.notNull(parser);
        Document document = new Document(parser.defaultNamespace(), str);
        this.f13070 = document;
        document.parser(parser);
        this.f13076 = parser;
        this.f13074 = parser.settings();
        this.f13075 = new CharacterReader(reader);
        this.f13063 = parser.isTrackPosition();
        this.f13075.trackNewlines(parser.isTrackErrors() || this.f13063);
        this.f13064 = this.f13063 ? this.f13075.f18581 : null;
        if (parser.isTrackErrors()) {
            parser.getErrors().clear();
        }
        this.f13077 = new un2(this);
        ArrayList arrayList = this.f13068;
        arrayList.clear();
        arrayList.ensureCapacity(32);
        this.f13067 = false;
        this.f13071 = parser.tagSet();
        qn2 qn2Var = new qn2(this);
        this.f13065 = qn2Var;
        this.f13073 = qn2Var;
        this.f13069 = str;
        m8903(this.f13070);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public TagSet mo8913() {
        return TagSet.Html();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m8914(String str, Object... objArr) {
        ParseErrorList errors = this.f13076.getErrors();
        if (errors.m11164()) {
            errors.add(new ParseError(this.f13075, str, objArr));
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public abstract List mo8915();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8916() {
        if (this.f13075 != null) {
            LineMap lineMap = this.f13064;
            if (lineMap != null) {
                lineMap.complete();
            }
            this.f13075.close();
            this.f13075 = null;
            this.f13064 = null;
            this.f13077 = null;
            ArrayList arrayList = this.f13068;
            arrayList.clear();
            arrayList.trimToSize();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Element m8917() {
        return m8911() ? m8910() : this.f13070;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m8918(Node node, boolean z) {
        if (this.f13063) {
            if (z) {
                if (node.sourceRange().isTracked()) {
                    return;
                }
            } else if ((node instanceof Element) && ((Element) node).endSourceRange().isTracked()) {
                return;
            }
            u0 u0Var = this.f13073;
            int i2 = u0Var.f14320;
            int i3 = u0Var.f14321;
            boolean z2 = node instanceof Element;
            if (z2) {
                Element element = (Element) node;
                if (u0Var.m9416()) {
                    i2 = this.f13075.pos();
                } else if (!z) {
                }
                i3 = i2;
            }
            if (z) {
                NodeInternals.sourceRange(node, this.f13064, i2, i3);
            } else if (z2) {
                NodeInternals.endSourceRange((Element) node, this.f13064, i2, i3);
            }
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final boolean m8919() {
        if (this.f13067) {
            return false;
        }
        if (((Token$TokenType) this.f13073.f14322) != Token$TokenType.EOF) {
            un2 un2Var = this.f13077;
            ln2 ln2Var = un2Var.f14763;
            while (!un2Var.f14767) {
                un2Var.f14768.mo3541(un2Var, un2Var.f14774);
            }
            boolean m5369 = ln2Var.f9061.m5369();
            u0 u0Var = ln2Var;
            if (!m5369) {
                un2Var.f14767 = false;
                u0Var = un2Var.f14766;
            }
            this.f13073 = u0Var;
            mo8899(u0Var);
            u0Var.mo6777();
        } else if (this.f13068.isEmpty()) {
            m8902(this.f13070);
            this.f13067 = true;
        } else {
            mo8906();
        }
        return true;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Tag m8920(qn2 qn2Var) {
        return this.f13071.m11173(qn2Var.f12975.m5364(), qn2Var.f12972, defaultNamespace(), this.f13074.preserveTagCase());
    }
}
