package i;

import android.database.Cursor;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.NodeInternals;
import org.jsoup.nodes.Range;
import org.jsoup.nodes.TextNode;
import org.jsoup.safety.Cleaner;
import org.jsoup.safety.Safelist;
import org.jsoup.select.NodeVisitor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wq implements NodeVisitor {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f15861;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f15862;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Object f15863;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f15864;

    public wq(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("mime_type");
        this.f15862 = (columnIndex < 0 || cursor.isNull(columnIndex)) ? null : cursor.getString(columnIndex);
        this.f15864 = m9825(cursor, "_size");
        this.f15863 = m9825(cursor, "last_modified");
        Long m9825 = m9825(cursor, "flags");
        this.f15861 = m9825 == null ? 0 : m9825.intValue();
    }

    public wq(Cleaner cleaner, Element element, Element element2) {
        this.f15863 = cleaner;
        this.f15861 = 0;
        this.f15862 = element;
        this.f15864 = element2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static Long m9825(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0 || cursor.isNull(columnIndex)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(columnIndex));
    }

    @Override // org.jsoup.select.NodeVisitor
    public void head(Node node, int i2) {
        Node dataNode;
        Safelist safelist = ((Cleaner) this.f15863).f18632;
        if (!(node instanceof Element)) {
            if (node instanceof TextNode) {
                dataNode = new TextNode(((TextNode) node).getWholeText());
            } else if ((node instanceof DataNode) && safelist.isSafeTag(node.parent().normalName())) {
                dataNode = new DataNode(((DataNode) node).getWholeData());
            }
            ((Element) this.f15864).appendChild(dataNode);
            return;
        }
        Element element = (Element) node;
        if (safelist.isSafeTag(element.normalName())) {
            Element shallowClone = element.shallowClone();
            String tagName = element.tagName();
            Attributes attributes = shallowClone.attributes();
            shallowClone.clearAttributes();
            Attributes attributes2 = element.attributes();
            Iterator<Attribute> it = attributes2.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Attribute next = it.next();
                if (safelist.isSafeAttribute(tagName, element, next)) {
                    String key = next.getKey();
                    String value = next.getValue();
                    if (safelist.f18634 ? false : safelist.m11176(wa2.m9786(tagName), ta2.m9290(key))) {
                        value = element.absUrl(key);
                        if (value.isEmpty()) {
                            value = next.getValue();
                        }
                    }
                    Range.AttributeRange sourceRange = attributes2.sourceRange(key);
                    attributes.put(key, value);
                    NodeInternals.attributeRange(attributes, key, sourceRange);
                } else {
                    i3++;
                }
            }
            Attributes enforcedAttributes = safelist.getEnforcedAttributes(tagName);
            if (element.nameIs("a") && enforcedAttributes.get("rel").equals("nofollow")) {
                String absUrl = element.absUrl("href");
                if (!absUrl.isEmpty()) {
                    try {
                        URL url = new URL(element.baseUri());
                        URL url2 = new URL(absUrl);
                        String host = url.getHost();
                        if (!host.isEmpty() && host.equalsIgnoreCase(url2.getHost())) {
                            enforcedAttributes.remove("rel");
                        }
                    } catch (MalformedURLException unused) {
                    }
                }
            }
            Iterator<Attribute> it2 = enforcedAttributes.iterator();
            while (it2.hasNext()) {
                Attribute next2 = it2.next();
                attributes.removeIgnoreCase(next2.getKey());
                attributes.put(next2.getKey(), next2.getValue());
            }
            shallowClone.attributes().addAll(attributes);
            ((Element) this.f15864).appendChild(shallowClone);
            this.f15861 += i3;
            this.f15864 = shallowClone;
            return;
        }
        if (node == ((Element) this.f15862)) {
            return;
        }
        this.f15861++;
    }

    @Override // org.jsoup.select.NodeVisitor
    public void tail(Node node, int i2) {
        if ((node instanceof Element) && ((Cleaner) this.f15863).f18632.isSafeTag(node.normalName())) {
            this.f15864 = ((Element) this.f15864).parent();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean m9826() {
        return "vnd.android.document/directory".equals((String) this.f15862);
    }
}
