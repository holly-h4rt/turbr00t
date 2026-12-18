package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import i.bd3;
import i.gi;
import i.jk;
import i.uv2;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class PatternPathMotion extends PathMotion {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Path f1628 = new Path();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Matrix f1627 = new Matrix();

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bd3.f3214);
        try {
            String string = !uv2.m9581((XmlPullParser) attributeSet, "patternPathData") ? null : obtainStyledAttributes.getString(0);
            if (string == null) {
                throw new RuntimeException("pathData must be supplied for patternPathMotion");
            }
            m2575(gi.m5579(string));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        m2575(path);
    }

    @Override // androidx.transition.PathMotion
    public final Path getPath(float f, float f2, float f3, float f4) {
        float f5 = f4 - f2;
        float sqrt = (float) Math.sqrt((f5 * f5) + (r6 * r6));
        double atan2 = Math.atan2(f5, f3 - f);
        Matrix matrix = this.f1627;
        matrix.setScale(sqrt, sqrt);
        matrix.postRotate((float) Math.toDegrees(atan2));
        matrix.postTranslate(f, f2);
        Path path = new Path();
        this.f1628.transform(matrix, path);
        return path;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2575(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f = fArr[0];
        float f2 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f3 = fArr[0];
        float f4 = fArr[1];
        if (f3 == f && f4 == f2) {
            jk.m6316("pattern must not end at the starting point");
            return;
        }
        Matrix matrix = this.f1627;
        matrix.setTranslate(-f3, -f4);
        float f5 = f2 - f4;
        float sqrt = 1.0f / ((float) Math.sqrt((f5 * f5) + (r2 * r2)));
        matrix.postScale(sqrt, sqrt);
        matrix.postRotate((float) Math.toDegrees(-Math.atan2(f5, f - f3)));
        path.transform(matrix, this.f1628);
    }
}
