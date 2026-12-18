package org.jsoup.nodes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.helper.HttpConnection;
import org.jsoup.helper.Validate;
import org.jsoup.internal.SharedConstants;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.Tag;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;
import org.jsoup.select.Selector;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class FormElement extends Element {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final Evaluator f18533 = Selector.evaluatorOf(StringUtil.join(SharedConstants.FormSubmitTags, ", "));

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final Elements f18534;

    public FormElement(Tag tag, String str, Attributes attributes) {
        super(tag, str, attributes);
        this.f18534 = new Elements();
    }

    public FormElement addElement(Element element) {
        this.f18534.add(element);
        return this;
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    /* renamed from: clone */
    public FormElement mo11066clone() {
        return (FormElement) super.mo11066clone();
    }

    public Elements elements() {
        Elements select = select(f18533);
        Iterator<T> it = this.f18534.iterator();
        while (it.hasNext()) {
            Element element = (Element) it.next();
            if (element.ownerDocument() != null && !select.contains(element)) {
                select.add(element);
            }
        }
        return select;
    }

    public List<Connection.KeyVal> formData() {
        String val;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = elements().iterator();
        while (it.hasNext()) {
            Element element = (Element) it.next();
            if (element.tag().isFormSubmittable() && !element.hasAttr("disabled")) {
                String attr = element.attr("name");
                if (attr.length() != 0) {
                    String attr2 = element.attr("type");
                    if (!attr2.equalsIgnoreCase("button") && !attr2.equalsIgnoreCase("image")) {
                        if (element.nameIs("select")) {
                            Iterator<T> it2 = element.select("option[selected]").iterator();
                            boolean z = false;
                            while (it2.hasNext()) {
                                arrayList.add(HttpConnection.KeyVal.create(attr, ((Element) it2.next()).val()));
                                z = true;
                            }
                            val = (z || (element = element.selectFirst("option")) == null) ? "on" : element.val();
                        } else {
                            if ("checkbox".equalsIgnoreCase(attr2) || "radio".equalsIgnoreCase(attr2)) {
                                if (element.hasAttr("checked")) {
                                    if (element.val().length() <= 0) {
                                    }
                                }
                            }
                        }
                        arrayList.add(HttpConnection.KeyVal.create(attr, val));
                    }
                }
            }
        }
        return arrayList;
    }

    public Connection submit() {
        String absUrl = hasAttr("action") ? absUrl("action") : baseUri();
        Validate.notEmpty(absUrl, "Could not determine a form action URL for submit. Ensure you set a base URI when parsing.");
        Connection.Method method = attr("method").equalsIgnoreCase("POST") ? Connection.Method.POST : Connection.Method.GET;
        Document ownerDocument = ownerDocument();
        return (ownerDocument != null ? ownerDocument.connection().newRequest() : Jsoup.newSession()).url(absUrl).data(formData()).method(method);
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void mo11086(Node node) {
        super.mo11086(node);
        this.f18534.remove(node);
    }
}
