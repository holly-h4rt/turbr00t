package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ci2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f3735;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final float f3736;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f3737;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float f3738;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float f3739;

    public ci2(Context context, XmlResourceParser xmlResourceParser) {
        this.f3738 = Float.NaN;
        this.f3737 = Float.NaN;
        this.f3739 = Float.NaN;
        this.f3736 = Float.NaN;
        this.f3735 = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.f9302);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f3735);
                this.f3735 = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                "layout".equals(resourceTypeName);
            } else if (index == 1) {
                this.f3736 = obtainStyledAttributes.getDimension(index, this.f3736);
            } else if (index == 2) {
                this.f3737 = obtainStyledAttributes.getDimension(index, this.f3737);
            } else if (index == 3) {
                this.f3739 = obtainStyledAttributes.getDimension(index, this.f3739);
            } else if (index == 4) {
                this.f3738 = obtainStyledAttributes.getDimension(index, this.f3738);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m3979(float f, float f2) {
        float f3 = this.f3738;
        if (!Float.isNaN(f3) && f < f3) {
            return false;
        }
        float f4 = this.f3737;
        if (!Float.isNaN(f4) && f2 < f4) {
            return false;
        }
        float f5 = this.f3739;
        if (!Float.isNaN(f5) && f > f5) {
            return false;
        }
        float f6 = this.f3736;
        return Float.isNaN(f6) || f2 <= f6;
    }
}
