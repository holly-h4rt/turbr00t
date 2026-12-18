package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import i.bd3;
import i.f30;
import i.jk;
import i.uv2;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ArcMotion extends PathMotion {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final float f1599 = 0.70020753f;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f1600;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float f1601;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float f1602;

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1601 = 0.0f;
        this.f1600 = 0.0f;
        this.f1602 = f1599;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bd3.f3219);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.f1600 = m2565(!uv2.m9581(xmlPullParser, "minimumVerticalAngle") ? 0.0f : obtainStyledAttributes.getFloat(1, 0.0f));
        this.f1601 = m2565(xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "minimumHorizontalAngle") != null ? obtainStyledAttributes.getFloat(0, 0.0f) : 0.0f);
        this.f1602 = m2565(xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "maximumAngle") != null ? obtainStyledAttributes.getFloat(2, 70.0f) : 70.0f);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static float m2565(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            return (float) Math.tan(Math.toRadians(f / 2.0f));
        }
        jk.m6316("Arc must be between 0 and 90 degrees");
        return 0.0f;
    }

    @Override // androidx.transition.PathMotion
    public final Path getPath(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        Path path = new Path();
        path.moveTo(f, f2);
        float f8 = f3 - f;
        float f9 = f4 - f2;
        float f10 = (f9 * f9) + (f8 * f8);
        float f11 = (f + f3) / 2.0f;
        float f12 = (f2 + f4) / 2.0f;
        float f13 = 0.25f * f10;
        boolean z = f2 > f4;
        if (Math.abs(f8) < Math.abs(f9)) {
            float abs = Math.abs(f10 / (f9 * 2.0f));
            if (z) {
                f6 = abs + f4;
                f5 = f3;
            } else {
                f6 = abs + f2;
                f5 = f;
            }
            f7 = this.f1600;
        } else {
            float f14 = f10 / (f8 * 2.0f);
            if (z) {
                f6 = f2;
                f5 = f14 + f;
            } else {
                f5 = f3 - f14;
                f6 = f4;
            }
            f7 = this.f1601;
        }
        float f15 = f13 * f7 * f7;
        float f16 = f11 - f5;
        float f17 = f12 - f6;
        float f18 = (f17 * f17) + (f16 * f16);
        float f19 = this.f1602;
        float f20 = f13 * f19 * f19;
        if (f18 >= f15) {
            f15 = f18 > f20 ? f20 : 0.0f;
        }
        if (f15 != 0.0f) {
            float sqrt = (float) Math.sqrt(f15 / f18);
            f5 = f30.m5282(f5, f11, sqrt, f11);
            f6 = f30.m5282(f6, f12, sqrt, f12);
        }
        path.cubicTo((f + f5) / 2.0f, (f2 + f6) / 2.0f, (f5 + f3) / 2.0f, (f6 + f4) / 2.0f, f3, f4);
        return path;
    }
}
