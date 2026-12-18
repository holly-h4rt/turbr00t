package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bi2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f3278 = new ArrayList();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f3279;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f3280;

    public bi2(Context context, XmlResourceParser xmlResourceParser) {
        this.f3280 = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.O);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                this.f3279 = obtainStyledAttributes.getResourceId(index, this.f3279);
            } else if (index == 1) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f3280);
                this.f3280 = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                "layout".equals(resourceTypeName);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
