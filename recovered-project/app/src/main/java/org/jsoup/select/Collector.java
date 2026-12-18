package org.jsoup.select;

import i.up;
import i.yg0;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Collector {
    public static Elements collect(Evaluator evaluator, Element element) {
        Elements elements = (Elements) (evaluator.mo8550() ? streamNodes(evaluator, element, Element.class) : stream(evaluator, element)).collect(Collectors.toCollection(new up(3)));
        evaluator.mo7296();
        return elements;
    }

    public static <T extends Node> Nodes<T> collectNodes(Evaluator evaluator, Element element, Class<T> cls) {
        return (Nodes) streamNodes(evaluator, element, cls).collect(Collectors.toCollection(new up(2)));
    }

    public static Element findFirst(Evaluator evaluator, Element element) {
        Element orElse = stream(evaluator, element).findFirst().orElse(null);
        evaluator.mo7296();
        return orElse;
    }

    public static <T extends Node> T findFirstNode(Evaluator evaluator, Element element, Class<T> cls) {
        T t = (T) streamNodes(evaluator, element, cls).findFirst().orElse(null);
        evaluator.mo7296();
        return t;
    }

    public static Stream<Element> stream(Evaluator evaluator, Element element) {
        evaluator.mo7296();
        return element.stream().filter(evaluator.asPredicate(element));
    }

    public static <T extends Node> Stream<T> streamNodes(Evaluator evaluator, Element element, Class<T> cls) {
        evaluator.mo7296();
        return element.nodeStream(cls).filter(new yg0(0, evaluator, element));
    }
}
