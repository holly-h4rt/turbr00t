package acr.browser.lightning.reading;

import i.m31;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class OutputFormatter {
    private static final int MIN_FIRST_PARAGRAPH_TEXT = 50;
    private static final int MIN_PARAGRAPH_TEXT = 30;
    private static final List<String> NODES_TO_REPLACE = Arrays.asList("strong", "b", "i");
    private final int minFirstParagraphText;
    private final int minParagraphText;
    private String nodesToKeepCssSelector;
    private final List<String> nodesToReplace;
    private Pattern unlikelyPattern;

    public OutputFormatter() {
        this(50, 30, NODES_TO_REPLACE);
    }

    public OutputFormatter(int i2) {
        this(i2, i2, NODES_TO_REPLACE);
    }

    public OutputFormatter(int i2, int i3) {
        this(i2, i3, NODES_TO_REPLACE);
    }

    private OutputFormatter(int i2, int i3, List<String> list) {
        this.unlikelyPattern = Pattern.compile("display:none|visibility:hidden");
        this.nodesToKeepCssSelector = "p, ol";
        this.minFirstParagraphText = i2;
        this.minParagraphText = i3;
        this.nodesToReplace = list;
    }

    private int append(Element element, StringBuilder sb, String str) {
        Iterator<T> it = element.select(str).iterator();
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            Element element2 = (Element) it.next();
            for (Element element3 = element2; element3 != null && !element3.equals(element); element3 = element3.parent()) {
                if (!unlikely(element3)) {
                }
            }
            String node2Text = node2Text(element2);
            if (!node2Text.isEmpty() && node2Text.length() >= getMinParagraph(i3) && node2Text.length() <= (SHelper.countLetters(node2Text) << 1)) {
                if (element2.tagName().equals("p")) {
                    i2++;
                }
                sb.append(node2Text);
                sb.append("~!@#$%^&*%^%$%##$$#@!");
                sb.append("~!@#$%^&*%^%$%##$$#@!");
                i3++;
            }
        }
        return i2;
    }

    private void appendTextSkipHidden(Element element, StringBuilder sb, int i2) {
        for (Node node : element.childNodes()) {
            if (!unlikely(node)) {
                if (node instanceof TextNode) {
                    sb.append(((TextNode) node).text());
                } else if (node instanceof Element) {
                    Element element2 = (Element) node;
                    if (sb.length() > 0 && element2.isBlock() && !lastCharIsWhitespace(sb)) {
                        sb.append(' ');
                    } else if (element2.tagName().equalsIgnoreCase("br")) {
                        sb.append("~!@#$%^&*%^%$%##$$#@!");
                    }
                    appendTextSkipHidden(element2, sb, i2 + 1);
                }
            }
        }
    }

    private int getMinParagraph(int i2) {
        return i2 < 1 ? this.minFirstParagraphText : this.minParagraphText;
    }

    private static int getParagraphIndex(Element element) {
        try {
            return Integer.parseInt(element.attr("paragraphIndex"));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    private static int getScore(Element element) {
        try {
            return Integer.parseInt(element.attr("gravityScore"));
        } catch (Exception unused) {
            return 0;
        }
    }

    private static boolean lastCharIsWhitespace(StringBuilder sb) {
        return sb.length() != 0 && Character.isWhitespace(sb.charAt(sb.length() - 1));
    }

    private String node2Text(Element element) {
        StringBuilder sb = new StringBuilder(m31.DEFAULT_DRAG_ANIMATION_DURATION);
        appendTextSkipHidden(element, sb, 0);
        return sb.toString();
    }

    private void removeNodesWithNegativeScores(Element element) {
        Iterator<T> it = element.select("*[gravityScore]").iterator();
        while (it.hasNext()) {
            Element element2 = (Element) it.next();
            int score = getScore(element2);
            int paragraphIndex = getParagraphIndex(element2);
            if (score < 0 || element2.text().length() < getMinParagraph(paragraphIndex)) {
                element2.remove();
            }
        }
    }

    private static void setParagraphIndex(Element element, String str) {
        Iterator<T> it = element.select(str).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            ((Element) it.next()).attr("paragraphIndex", Integer.toString(i2));
            i2++;
        }
    }

    private OutputFormatter setUnlikelyPattern(String str) {
        this.unlikelyPattern = Pattern.compile(str);
        return this;
    }

    private boolean unlikely(Node node) {
        if (node.attr("class") == null || !node.attr("class").toLowerCase(Locale.ROOT).contains("caption")) {
            return this.unlikelyPattern.matcher(node.attr("style")).find() || this.unlikelyPattern.matcher(node.attr("class")).find();
        }
        return true;
    }

    public OutputFormatter appendUnlikelyPattern(String str) {
        return setUnlikelyPattern(this.unlikelyPattern.toString() + '|' + str);
    }

    public String getFormattedText(Element element) {
        setParagraphIndex(element, this.nodesToKeepCssSelector);
        removeNodesWithNegativeScores(element);
        StringBuilder sb = new StringBuilder();
        int append = append(element, sb, this.nodesToKeepCssSelector);
        String innerTrim = SHelper.innerTrim(sb.toString());
        int length = element.text().length();
        if (length == 0) {
            length = 1;
        }
        double length2 = innerTrim.length() / (length * 1.0d);
        if (innerTrim.length() > 100 && append > 0 && length2 >= 0.25d) {
            return innerTrim;
        }
        if (innerTrim.isEmpty() || ((!element.text().isEmpty() && innerTrim.length() <= element.ownText().length()) || append == 0 || length2 < 0.25d)) {
            innerTrim = element.text();
        }
        return Jsoup.parse(innerTrim).text();
    }

    public void setNodesToKeepCssSelector(String str) {
        this.nodesToKeepCssSelector = str;
    }
}
