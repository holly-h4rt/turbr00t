package org.jsoup.nodes;

import org.jsoup.helper.Validate;
import org.jsoup.internal.LineMap;
import org.jsoup.nodes.Range;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class NodeInternals {
    public static void attributeRange(Attributes attributes, String str, LineMap lineMap, int i2, int i3, int i4, int i5) {
        Validate.notNull(attributes);
        Validate.notNull(str);
        int m11053 = attributes.m11053(str);
        if (m11053 != -1) {
            attributes.m11058().m11112(m11053, lineMap, i2, i3, i4, i5);
        }
    }

    public static void attributeRange(Attributes attributes, String str, Range.AttributeRange attributeRange) {
        Validate.notNull(attributes);
        Validate.notNull(str);
        Validate.notNull(attributeRange);
        int m11053 = attributes.m11053(str);
        if (m11053 == -1 || !attributeRange.isTracked()) {
            return;
        }
        attributes.m11058().m11112(m11053, attributeRange.f18556, attributeRange.f18555, attributeRange.f18557, attributeRange.f18554, attributeRange.f18553);
    }

    public static void clearEndSourceRange(Element element) {
        Validate.notNull(element);
        e mo11088 = element.mo11088();
        if (mo11088 != null) {
            mo11088.f18568 = -1;
            mo11088.f18566 = -1;
        }
    }

    public static void endSourceRange(Element element, LineMap lineMap, int i2, int i3) {
        Validate.notNull(element);
        e mo11091 = element.mo11091();
        mo11091.m11113(lineMap);
        mo11091.f18568 = i2;
        mo11091.f18566 = i3;
    }

    public static void sourceRange(Node node, LineMap lineMap, int i2, int i3) {
        Validate.notNull(node);
        e mo11091 = node.mo11091();
        mo11091.m11113(lineMap);
        mo11091.f18569 = i2;
        mo11091.f18571 = i3;
    }
}
