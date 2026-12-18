package i;

import java.io.UncheckedIOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.parser.StreamParser;
import org.jsoup.select.NodeVisitor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class oi2 implements Iterator, NodeVisitor {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Element f10738;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ StreamParser f10739;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final LinkedList f10740 = new LinkedList();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final HashSet f10741 = new HashSet();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Element f10742;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Element f10743;

    public oi2(StreamParser streamParser) {
        this.f10739 = streamParser;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        m7672();
        return this.f10742 != null;
    }

    @Override // org.jsoup.select.NodeVisitor
    public final void head(Node node, int i2) {
        Element previousElementSibling;
        if (!(node instanceof Element) || (previousElementSibling = node.previousElementSibling()) == null) {
            return;
        }
        this.f10741.remove(previousElementSibling);
        this.f10740.add(previousElementSibling);
        if (this.f10738 == previousElementSibling) {
            this.f10738 = null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        m7672();
        Element element = this.f10742;
        if (element == null) {
            jw0.m6360();
            return null;
        }
        this.f10743 = element;
        this.f10742 = null;
        return element;
    }

    @Override // java.util.Iterator
    public final void remove() {
        Element element = this.f10743;
        if (element != null) {
            element.remove();
        } else {
            jw0.m6360();
        }
    }

    @Override // org.jsoup.select.NodeVisitor
    public final void tail(Node node, int i2) {
        if (node instanceof Element) {
            Element element = (Element) node;
            this.f10738 = element;
            Element element2 = this.f10743;
            LinkedList linkedList = this.f10740;
            HashSet hashSet = this.f10741;
            if (element2 != element && this.f10742 != element && !linkedList.contains(element)) {
                hashSet.add(this.f10738);
            }
            Element lastElementChild = this.f10738.lastElementChild();
            if (lastElementChild != null) {
                hashSet.remove(lastElementChild);
                linkedList.add(lastElementChild);
            }
            if (this.f10738 == this.f10739.f18616.f13070) {
                hashSet.clear();
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m7670(Element element) {
        rt2 rt2Var = this.f10739.f18616;
        return !rt2Var.f13067 && (element == rt2Var.f13070 || rt2Var.f13068.contains(element) || this.f10741.contains(element));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m7671(Element element) {
        while (m7670(element) && !this.f10739.f18614 && hasNext()) {
            try {
                if (m7670(element)) {
                    m7672();
                    Element element2 = this.f10742;
                    if (element2 == null) {
                        throw new NoSuchElementException();
                    }
                    this.f10743 = element2;
                    this.f10742 = null;
                }
            } catch (UncheckedIOException e) {
                throw e.getCause();
            }
        }
        return !m7670(element);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (r1.isEmpty() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
    
        r0.close();
        r0 = r3.f10738;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
    
        if (r0 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        r3.f10741.remove(r0);
        r3.f10742 = r3.f10738;
        r3.f10738 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        r3.f10742 = (org.jsoup.nodes.Element) r1.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
    
        if (r1.isEmpty() != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r0.f18616.m8919() == false) goto L18;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7672() {
        StreamParser streamParser = this.f10739;
        if (streamParser.f18614 || this.f10742 != null) {
        } else {
            LinkedList linkedList = this.f10740;
        }
    }
}
