package org.jsoup.parser;

import i.oi2;
import i.rt2;
import java.io.Closeable;
import java.io.Reader;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.util.Iterator;
import java.util.List;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Evaluator;
import org.jsoup.select.Selector;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class StreamParser implements Closeable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f18614;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Parser f18615;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final rt2 f18616;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Document f18617;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final oi2 f18618;

    public StreamParser(Parser parser) {
        oi2 oi2Var = new oi2(this);
        this.f18618 = oi2Var;
        this.f18614 = false;
        this.f18615 = parser;
        rt2 treeBuilder = parser.getTreeBuilder();
        this.f18616 = treeBuilder;
        treeBuilder.f13072 = oi2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        oi2 oi2Var = this.f18618;
        oi2Var.f10741.addAll(oi2Var.f10739.f18616.f13068);
        this.f18614 = true;
        this.f18616.m8916();
    }

    public Document complete() {
        rt2 rt2Var;
        Document document = document();
        do {
            rt2Var = this.f18616;
        } while (rt2Var.m8919());
        rt2Var.m8916();
        return document;
    }

    public List<Node> completeFragment() {
        rt2 rt2Var;
        do {
            rt2Var = this.f18616;
        } while (rt2Var.m8919());
        rt2Var.m8916();
        return rt2Var.mo8915();
    }

    public Document document() {
        Document document = this.f18616.f13070;
        this.f18617 = document;
        Validate.notNull(document, "Must run parse() before calling.");
        return this.f18617;
    }

    public Element expectFirst(String str) {
        return (Element) Validate.expectNotNull(selectFirst(str), "No elements matched the query '%s' in the document.", str);
    }

    public Element expectNext(String str) {
        return (Element) Validate.expectNotNull(selectNext(str), "No elements matched the query '%s' in the document.", str);
    }

    public Iterator<Element> iterator() {
        return this.f18618;
    }

    public StreamParser parse(Reader reader, String str) {
        close();
        oi2 oi2Var = this.f18618;
        oi2Var.f10740.clear();
        oi2Var.f10741.clear();
        oi2Var.f10738 = null;
        oi2Var.f10742 = null;
        oi2Var.f10743 = null;
        oi2Var.f10739.f18614 = false;
        Parser parser = this.f18615;
        rt2 rt2Var = this.f18616;
        rt2Var.mo8912(reader, str, parser);
        this.f18617 = rt2Var.f13070;
        return this;
    }

    public StreamParser parse(String str, String str2) {
        return parse(new StringReader(str), str2);
    }

    public StreamParser parseFragment(Reader reader, Element element, String str) {
        parse(reader, str);
        this.f18616.mo8904(element);
        return this;
    }

    public StreamParser parseFragment(String str, Element element, String str2) {
        return parseFragment(new StringReader(str), element, str2);
    }

    public Element selectFirst(String str) {
        return selectFirst(Selector.evaluatorOf(str));
    }

    public Element selectFirst(Evaluator evaluator) {
        Element selectFirst;
        Document document = document();
        Element selectFirst2 = document.selectFirst(evaluator);
        oi2 oi2Var = this.f18618;
        if (selectFirst2 != null && oi2Var.m7670(selectFirst2)) {
            if (oi2Var.m7671(selectFirst2)) {
                selectFirst2 = document.selectFirst(evaluator);
            }
            return null;
        }
        if (selectFirst2 != null && !oi2Var.m7670(selectFirst2)) {
            return selectFirst2;
        }
        Element selectNext = selectNext(evaluator);
        if (selectNext == null) {
            if (this.f18616.f13067) {
                return document.selectFirst(evaluator);
            }
            return null;
        }
        do {
            selectFirst = document.selectFirst(evaluator);
            if (selectFirst == null) {
                return selectNext;
            }
            if (!oi2Var.m7670(selectFirst)) {
                return selectFirst;
            }
        } while (oi2Var.m7671(selectFirst));
        return null;
    }

    public Element selectNext(String str) {
        return selectNext(Selector.evaluatorOf(str));
    }

    public Element selectNext(Evaluator evaluator) {
        try {
            return stream().filter(evaluator.asPredicate(document())).findFirst().orElse(null);
        } catch (UncheckedIOException e) {
            throw e.getCause();
        }
    }

    public StreamParser stop() {
        this.f18614 = true;
        return this;
    }

    public Stream<Element> stream() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(this.f18618, 273), false);
    }
}
