package org.jsoup.nodes;

import org.jsoup.helper.Validate;
import org.jsoup.internal.QuietAppendable;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DocumentType extends LeafNode {
    public static final String PUBLIC_KEY = "PUBLIC";
    public static final String SYSTEM_KEY = "SYSTEM";

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String f18516 = "/doctypeInternalSubset";

    public DocumentType(String str, String str2, String str3) {
        super(str);
        Attributes attributes;
        String str4;
        Validate.notNull(str2);
        Validate.notNull(str3);
        attributes().add("name", str).add("publicId", str2).add("systemId", str3);
        if (m11069("publicId")) {
            attributes = attributes();
            str4 = PUBLIC_KEY;
        } else {
            if (!m11069("systemId")) {
                return;
            }
            attributes = attributes();
            str4 = SYSTEM_KEY;
        }
        attributes.add("pubSysKey", str4);
    }

    public String name() {
        return attr("name");
    }

    @Override // org.jsoup.nodes.Node
    public String nodeName() {
        return "#doctype";
    }

    public String publicId() {
        return attr("publicId");
    }

    public void setInternalSubset(String str) {
        attributes().put(f18516, str);
    }

    public void setPubSysKey(String str) {
        if (str != null) {
            attr("pubSysKey", str);
        }
    }

    public String systemId() {
        return attr("systemId");
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean m11069(String str) {
        return !StringUtil.isBlank(attr(str));
    }

    @Override // org.jsoup.nodes.Node
    /* renamed from: ۦۖۥ */
    public final void mo11065(QuietAppendable quietAppendable, Document.OutputSettings outputSettings) {
        quietAppendable.append((outputSettings.syntax() != Document.OutputSettings.Syntax.html || m11069("publicId") || m11069("systemId")) ? "<!DOCTYPE" : "<!doctype");
        if (m11069("name")) {
            quietAppendable.append(" ").append(attr("name"));
        }
        if (m11069("pubSysKey")) {
            quietAppendable.append(" ").append(attr("pubSysKey"));
        }
        if (m11069("publicId")) {
            quietAppendable.append(" \"").append(attr("publicId")).append('\"');
        }
        if (m11069("systemId")) {
            String attr = attr("systemId");
            char c = attr.indexOf(34) >= 0 ? '\'' : '\"';
            quietAppendable.append(' ').append(c).append(attr).append(c);
        }
        Attributes attributes = attributes();
        String str = f18516;
        if (attributes.hasKey(str)) {
            quietAppendable.append(" [").append(attr(str)).append(']');
        }
        quietAppendable.append('>');
    }
}
