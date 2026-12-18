package org.jsoup.select;

import com.google.firebase.messaging.Constants;
import i.kj2;
import i.mj2;
import i.qj2;
import i.si1;
import i.up1;
import i.vp1;
import i.wp1;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.helper.Regex;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.LeafNode;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.parser.TokenQueue;
import org.jsoup.select.CombiningEvaluator;
import org.jsoup.select.Evaluator;
import org.jsoup.select.Selector;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class QueryParser implements AutoCloseable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final TokenQueue f18674;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f18675;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f18676;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final char[] f18672 = {'>', '+', '~'};

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String[] f18669 = {"=", "!=", "^=", "$=", "*=", "~="};

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final char[] f18670 = {',', ')'};

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final Pattern f18671 = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final Pattern f18673 = Pattern.compile("([+-])?(\\d+)");

    public QueryParser(String str) {
        Validate.notEmpty(str);
        String trim = str.trim();
        this.f18675 = trim;
        this.f18674 = new TokenQueue(trim);
    }

    public static Evaluator parse(String str) {
        try {
            QueryParser queryParser = new QueryParser(str);
            try {
                Evaluator m11193 = queryParser.m11193();
                TokenQueue tokenQueue = queryParser.f18674;
                tokenQueue.consumeWhitespace();
                if (!tokenQueue.isEmpty()) {
                    throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", queryParser.f18675, tokenQueue.remainder());
                }
                queryParser.close();
                return m11193;
            } finally {
            }
        } catch (IllegalArgumentException e) {
            throw new Selector.SelectorParseException(e.getMessage());
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static Evaluator m11184(Evaluator evaluator, Evaluator evaluator2) {
        if (evaluator == null) {
            return evaluator2;
        }
        if (!(evaluator instanceof CombiningEvaluator.And)) {
            return new CombiningEvaluator.And(Arrays.asList(evaluator, evaluator2));
        }
        ((CombiningEvaluator.And) evaluator).add(evaluator2);
        return evaluator;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f18674.close();
    }

    public String toString() {
        return this.f18675;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Evaluator m11185(boolean z) {
        String str = z ? ":containsWholeOwnText" : ":containsWholeText";
        String unescape = TokenQueue.unescape(m11186());
        Validate.notEmpty(unescape, str.concat("(text) query must not be empty"));
        return z ? new Evaluator.ContainsWholeOwnText(unescape) : new Evaluator.ContainsWholeText(unescape);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final String m11186() {
        return this.f18674.chompBalanced('(', ')');
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Evaluator m11187(boolean z) {
        String str = z ? ":containsOwn" : ":contains";
        String unescape = TokenQueue.unescape(m11186());
        Validate.notEmpty(unescape, str.concat("(text) query must not be empty"));
        return this.f18676 ? new up1(unescape) : z ? new Evaluator.ContainsOwnText(unescape) : new Evaluator.ContainsText(unescape);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int m11188() {
        String trim = m11186().trim();
        Validate.isTrue(StringUtil.isNumeric(trim), "Index must be numeric");
        return Integer.parseInt(trim);
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final Evaluator m11189(boolean z) {
        String str = z ? ":matchesWholeOwnText" : ":matchesWholeText";
        String m11186 = m11186();
        Validate.notEmpty(m11186, str.concat("(regex) query must not be empty"));
        Regex compile = Regex.compile(m11186);
        return z ? new Evaluator.MatchesWholeOwnText(compile) : new Evaluator.MatchesWholeText(compile);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final Evaluator.CssNthEvaluator m11190(boolean z, boolean z2) {
        String normalize = Normalizer.normalize(m11186());
        int i2 = 2;
        if (!"odd".equals(normalize)) {
            if (!"even".equals(normalize)) {
                Matcher matcher = f18671.matcher(normalize);
                if (matcher.matches()) {
                    if (matcher.group(3) != null) {
                        i2 = Integer.parseInt(matcher.group(1).replaceFirst("^\\+", ""));
                    } else {
                        i2 = "-".equals(matcher.group(2)) ? -1 : 1;
                    }
                    if (matcher.group(4) != null) {
                        r1 = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                    }
                } else {
                    Matcher matcher2 = f18673.matcher(normalize);
                    if (!matcher2.matches()) {
                        throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", normalize);
                    }
                    r1 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                    i2 = 0;
                }
            }
            r1 = 0;
        }
        return z2 ? z ? new Evaluator.IsNthLastOfType(i2, r1) : new Evaluator.IsNthOfType(i2, r1) : z ? new Evaluator.IsNthLastChild(i2, r1) : new Evaluator.IsNthChild(i2, r1);
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final Evaluator m11191(boolean z) {
        String str = z ? ":matchesOwn" : ":matches";
        String m11186 = m11186();
        Validate.notEmpty(m11186, str.concat("(regex) query must not be empty"));
        Regex compile = Regex.compile(m11186);
        return this.f18676 ? new wp1(compile) : z ? new Evaluator.MatchesOwn(compile) : new Evaluator.Matches(compile);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final Evaluator m11192(TokenQueue tokenQueue) {
        String normalize = Normalizer.normalize(tokenQueue.consumeToAny(f18669));
        Validate.notEmpty(normalize);
        Validate.isFalse(normalize.equals("abs:"), "Absolute attribute key must have a name");
        tokenQueue.consumeWhitespace();
        if (tokenQueue.isEmpty()) {
            return normalize.startsWith("^") ? new Evaluator.AttributeStarting(normalize.substring(1)) : normalize.equals("*") ? new Evaluator.AttributeStarting("") : new Evaluator.Attribute(normalize);
        }
        if (tokenQueue.matchChomp('=')) {
            return new Evaluator.AttributeWithValue(normalize, tokenQueue.remainder());
        }
        if (tokenQueue.matchChomp("!=")) {
            return new Evaluator.AttributeWithValueNot(normalize, tokenQueue.remainder());
        }
        if (tokenQueue.matchChomp("^=")) {
            return new Evaluator.AttributeWithValueStarting(normalize, tokenQueue.remainder());
        }
        if (tokenQueue.matchChomp("$=")) {
            return new Evaluator.AttributeWithValueEnding(normalize, tokenQueue.remainder());
        }
        if (tokenQueue.matchChomp("*=")) {
            return new Evaluator.AttributeWithValueContaining(normalize, tokenQueue.remainder());
        }
        if (tokenQueue.matchChomp("~=")) {
            return new Evaluator.AttributeWithValueMatching(normalize, Regex.compile(tokenQueue.remainder()));
        }
        throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", this.f18675, tokenQueue.remainder());
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final Evaluator m11193() {
        Evaluator m11194 = m11194();
        while (this.f18674.matchChomp(',')) {
            Evaluator m111942 = m11194();
            if (m11194 instanceof CombiningEvaluator.Or) {
                ((CombiningEvaluator.Or) m11194).add(m111942);
            } else {
                m11194 = new CombiningEvaluator.Or(m11194, m111942);
            }
        }
        return m11194;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [org.jsoup.select.Evaluator] */
    /* JADX WARN: Type inference failed for: r2v4, types: [org.jsoup.select.Evaluator] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [i.qj2, i.mj2] */
    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final Evaluator m11194() {
        Evaluator kj2Var;
        TokenQueue tokenQueue = this.f18674;
        tokenQueue.consumeWhitespace();
        char[] cArr = f18672;
        ?? obj = tokenQueue.matchesAny(cArr) ? new Object() : m11196();
        while (true) {
            char c = tokenQueue.consumeWhitespace() ? ' ' : (char) 0;
            if (!tokenQueue.matchesAny(cArr)) {
                if (tokenQueue.matchesAny(f18670)) {
                    break;
                }
            } else {
                c = tokenQueue.consume();
            }
            if (c == 0) {
                break;
            }
            Evaluator m11196 = m11196();
            if (c == ' ') {
                kj2Var = new kj2(obj, 0);
            } else if (c == '+') {
                kj2Var = new qj2(obj);
            } else if (c == '>') {
                obj = obj instanceof mj2 ? (mj2) obj : new mj2(obj);
                obj.f9668.add(m11196);
                obj.f9667 = m11196.mo6556() + obj.f9667;
                obj.f12342 |= m11196.mo8550();
            } else {
                if (c != '~') {
                    throw new Selector.SelectorParseException("Unknown combinator '%s'", Character.valueOf(c));
                }
                kj2Var = new qj2(obj);
            }
            obj = m11184(kj2Var, m11196);
        }
        return obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a5, code lost:
    
        if (r0.equals("node") == false) goto L44;
     */
    /* JADX WARN: Type inference failed for: r0v24, types: [org.jsoup.select.Evaluator, java.lang.Object] */
    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Evaluator m11195() {
        vp1 vp1Var;
        TokenQueue tokenQueue = this.f18674;
        if (tokenQueue.matchChomp('#')) {
            String consumeCssIdentifier = tokenQueue.consumeCssIdentifier();
            Validate.notEmpty(consumeCssIdentifier);
            return new Evaluator.Id(consumeCssIdentifier);
        }
        if (tokenQueue.matchChomp('.')) {
            String consumeCssIdentifier2 = tokenQueue.consumeCssIdentifier();
            Validate.notEmpty(consumeCssIdentifier2);
            return new Evaluator.Class(consumeCssIdentifier2.trim());
        }
        if (tokenQueue.matches('[')) {
            TokenQueue tokenQueue2 = new TokenQueue(tokenQueue.chompBalanced('[', ']'));
            try {
                Evaluator m11192 = m11192(tokenQueue2);
                tokenQueue2.close();
                return m11192;
            } catch (Throwable th) {
                try {
                    tokenQueue2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        boolean matchChomp = tokenQueue.matchChomp("::");
        String str = this.f18675;
        boolean z = true;
        char c = 65535;
        if (!matchChomp) {
            if (!tokenQueue.matchChomp(':')) {
                return null;
            }
            String consumeCssIdentifier3 = tokenQueue.consumeCssIdentifier();
            consumeCssIdentifier3.getClass();
            switch (consumeCssIdentifier3.hashCode()) {
                case -2141736343:
                    if (consumeCssIdentifier3.equals("containsData")) {
                        c = 0;
                        break;
                    }
                    break;
                case -2136991809:
                    if (consumeCssIdentifier3.equals("first-child")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1939921007:
                    if (consumeCssIdentifier3.equals("matchesWholeText")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1754914063:
                    if (consumeCssIdentifier3.equals("nth-child")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1629748624:
                    if (consumeCssIdentifier3.equals("nth-last-child")) {
                        c = 4;
                        break;
                    }
                    break;
                case -947996741:
                    if (consumeCssIdentifier3.equals("only-child")) {
                        c = 5;
                        break;
                    }
                    break;
                case -897532411:
                    if (consumeCssIdentifier3.equals("nth-of-type")) {
                        c = 6;
                        break;
                    }
                    break;
                case -872629820:
                    if (consumeCssIdentifier3.equals("nth-last-of-type")) {
                        c = 7;
                        break;
                    }
                    break;
                case -567445985:
                    if (consumeCssIdentifier3.equals("contains")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -55413797:
                    if (consumeCssIdentifier3.equals("containsWholeOwnText")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 3244:
                    if (consumeCssIdentifier3.equals("eq")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 3309:
                    if (consumeCssIdentifier3.equals("gt")) {
                        c = 11;
                        break;
                    }
                    break;
                case 3370:
                    if (consumeCssIdentifier3.equals("is")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 3464:
                    if (consumeCssIdentifier3.equals("lt")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 103066:
                    if (consumeCssIdentifier3.equals("has")) {
                        c = 14;
                        break;
                    }
                    break;
                case 109267:
                    if (consumeCssIdentifier3.equals("not")) {
                        c = 15;
                        break;
                    }
                    break;
                case 3506402:
                    if (consumeCssIdentifier3.equals("root")) {
                        c = 16;
                        break;
                    }
                    break;
                case 93819220:
                    if (consumeCssIdentifier3.equals("blank")) {
                        c = 17;
                        break;
                    }
                    break;
                case 96634189:
                    if (consumeCssIdentifier3.equals("empty")) {
                        c = 18;
                        break;
                    }
                    break;
                case 208017639:
                    if (consumeCssIdentifier3.equals("containsOwn")) {
                        c = 19;
                        break;
                    }
                    break;
                case 614017170:
                    if (consumeCssIdentifier3.equals("matchText")) {
                        c = 20;
                        break;
                    }
                    break;
                case 835834661:
                    if (consumeCssIdentifier3.equals("last-child")) {
                        c = 21;
                        break;
                    }
                    break;
                case 840862003:
                    if (consumeCssIdentifier3.equals("matches")) {
                        c = 22;
                        break;
                    }
                    break;
                case 1255901423:
                    if (consumeCssIdentifier3.equals("matchesWholeOwnText")) {
                        c = 23;
                        break;
                    }
                    break;
                case 1292941139:
                    if (consumeCssIdentifier3.equals("first-of-type")) {
                        c = 24;
                        break;
                    }
                    break;
                case 1455900751:
                    if (consumeCssIdentifier3.equals("only-of-type")) {
                        c = 25;
                        break;
                    }
                    break;
                case 1870740819:
                    if (consumeCssIdentifier3.equals("matchesOwn")) {
                        c = 26;
                        break;
                    }
                    break;
                case 2014184485:
                    if (consumeCssIdentifier3.equals("containsWholeText")) {
                        c = 27;
                        break;
                    }
                    break;
                case 2025926969:
                    if (consumeCssIdentifier3.equals("last-of-type")) {
                        c = 28;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    String unescape = TokenQueue.unescape(m11186());
                    Validate.notEmpty(unescape, ":containsData(text) query must not be empty");
                    return new Evaluator.ContainsData(unescape);
                case 1:
                    return new Evaluator.IsFirstChild();
                case 2:
                    return m11189(false);
                case 3:
                    return m11190(false, false);
                case 4:
                    return m11190(true, false);
                case 5:
                    return new Evaluator.IsOnlyChild();
                case 6:
                    return m11190(false, true);
                case 7:
                    return m11190(true, true);
                case '\b':
                    return m11187(false);
                case '\t':
                    return m11185(true);
                case '\n':
                    return new Evaluator.IndexEquals(m11188());
                case 11:
                    return new Evaluator.IndexGreaterThan(m11188());
                case '\f':
                    Validate.isTrue(tokenQueue.matchChomp('('), ":is() must have a selector");
                    Evaluator m11193 = m11193();
                    Validate.isTrue(tokenQueue.matchChomp(')'), ":is() must have a selector");
                    return new kj2(m11193, 1);
                case '\r':
                    return new Evaluator.IndexLessThan(m11188());
                case 14:
                    si1 si1Var = new si1(13);
                    Validate.isTrue(tokenQueue.matchChomp('('), ":has() must have a selector");
                    Evaluator m111932 = m11193();
                    Validate.isTrue(tokenQueue.matchChomp(')'), ":has() must have a selector");
                    return (Evaluator) si1Var.apply(m111932);
                case 15:
                    String m11186 = m11186();
                    Validate.notEmpty(m11186, ":not(selector) subselect must not be empty");
                    return new kj2(parse(m11186), 2);
                case 16:
                    return new Evaluator.IsRoot();
                case 17:
                    return new Object();
                case 18:
                    return new Evaluator.IsEmpty();
                case 19:
                    return m11187(true);
                case 20:
                    return new Evaluator.MatchText();
                case 21:
                    return new Evaluator.IsLastChild();
                case 22:
                    return m11191(false);
                case 23:
                    return m11189(true);
                case 24:
                    return new Evaluator.IsFirstOfType();
                case 25:
                    return new Evaluator.IsOnlyOfType();
                case 26:
                    return m11191(true);
                case 27:
                    return m11185(false);
                case 28:
                    return new Evaluator.IsLastOfType();
                default:
                    throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", str, tokenQueue.remainder());
            }
        }
        String consumeCssIdentifier4 = tokenQueue.consumeCssIdentifier();
        this.f18676 = true;
        consumeCssIdentifier4.getClass();
        switch (consumeCssIdentifier4.hashCode()) {
            case 3076010:
                if (consumeCssIdentifier4.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                    z = false;
                    break;
                }
                z = -1;
                break;
            case 3386882:
                break;
            case 3556653:
                if (consumeCssIdentifier4.equals("text")) {
                    z = 2;
                    break;
                }
                z = -1;
                break;
            case 94504589:
                if (consumeCssIdentifier4.equals("cdata")) {
                    z = 3;
                    break;
                }
                z = -1;
                break;
            case 950398559:
                if (consumeCssIdentifier4.equals("comment")) {
                    z = 4;
                    break;
                }
                z = -1;
                break;
            case 1563127392:
                if (consumeCssIdentifier4.equals("leafnode")) {
                    z = 5;
                    break;
                }
                z = -1;
                break;
            default:
                z = -1;
                break;
        }
        switch (z) {
            case false:
                vp1Var = new vp1(DataNode.class, consumeCssIdentifier4);
                break;
            case true:
                vp1Var = new vp1(Node.class, consumeCssIdentifier4);
                break;
            case true:
                vp1Var = new vp1(TextNode.class, consumeCssIdentifier4);
                break;
            case true:
                vp1Var = new vp1(CDataNode.class, consumeCssIdentifier4);
                break;
            case true:
                vp1Var = new vp1(Comment.class, consumeCssIdentifier4);
                break;
            case true:
                vp1Var = new vp1(LeafNode.class, consumeCssIdentifier4);
                break;
            default:
                throw new Selector.SelectorParseException("Could not parse query '%s': unknown node type '::%s'", str, consumeCssIdentifier4);
        }
        Evaluator evaluator = vp1Var;
        while (true) {
            Evaluator m11195 = m11195();
            if (m11195 == null) {
                this.f18676 = false;
                return evaluator;
            }
            evaluator = m11184(evaluator, m11195);
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final Evaluator m11196() {
        Evaluator tag;
        Evaluator evaluator;
        TokenQueue tokenQueue = this.f18674;
        tokenQueue.consumeWhitespace();
        if (tokenQueue.matchesWord() || tokenQueue.matches("*|")) {
            String normalize = Normalizer.normalize(tokenQueue.consumeElementSelector());
            Validate.notEmpty(normalize);
            if (normalize.startsWith("*|")) {
                String substring = normalize.substring(2);
                tag = new CombiningEvaluator.Or(new Evaluator.Tag(substring), new Evaluator.TagEndsWith(":".concat(substring)));
            } else if (normalize.endsWith("|*")) {
                tag = new Evaluator.TagStartsWith(normalize.substring(0, normalize.length() - 2).concat(":"));
            } else {
                if (normalize.contains("|")) {
                    normalize = normalize.replace("|", ":");
                }
                tag = new Evaluator.Tag(normalize);
            }
            evaluator = tag;
        } else {
            evaluator = tokenQueue.matchChomp('*') ? new Evaluator.AllElements() : null;
        }
        while (true) {
            Evaluator m11195 = m11195();
            if (m11195 == null) {
                break;
            }
            evaluator = m11184(evaluator, m11195);
        }
        if (evaluator != null) {
            return evaluator;
        }
        throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f18675, tokenQueue.remainder());
    }
}
