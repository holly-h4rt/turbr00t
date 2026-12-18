package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hv {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f6857;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final androidx.constraintlayout.widget.e f6858;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final float f6859;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f6860;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float f6861;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float f6862;

    public hv(Context context, XmlResourceParser xmlResourceParser) {
        this.f6861 = Float.NaN;
        this.f6860 = Float.NaN;
        this.f6862 = Float.NaN;
        this.f6859 = Float.NaN;
        this.f6857 = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.f9302);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f6857);
                this.f6857 = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
                    this.f6858 = eVar;
                    eVar.m2219((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f6859 = obtainStyledAttributes.getDimension(index, this.f6859);
            } else if (index == 2) {
                this.f6860 = obtainStyledAttributes.getDimension(index, this.f6860);
            } else if (index == 3) {
                this.f6862 = obtainStyledAttributes.getDimension(index, this.f6862);
            } else if (index == 4) {
                this.f6861 = obtainStyledAttributes.getDimension(index, this.f6861);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m5934(float f, float f2) {
        float f3 = this.f6861;
        if (!Float.isNaN(f3) && f < f3) {
            return false;
        }
        float f4 = this.f6860;
        if (!Float.isNaN(f4) && f2 < f4) {
            return false;
        }
        float f5 = this.f6862;
        if (!Float.isNaN(f5) && f > f5) {
            return false;
        }
        float f6 = this.f6859;
        return Float.isNaN(f6) || f2 <= f6;
    }
}
