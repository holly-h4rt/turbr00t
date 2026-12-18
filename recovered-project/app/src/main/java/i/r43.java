package i;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import com.google.android.flexbox.FlexItem;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r43 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final Matrix f12716 = new Matrix();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f12717;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Boolean f12718;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public float f12719;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f12720;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final aa f12721;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Paint f12722;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public PathMeasure f12723;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Paint f12724;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f12725;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f12726;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final o43 f12727;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f12728;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Path f12729;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Path f12730;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Matrix f12731;

    /* JADX WARN: Type inference failed for: r0v4, types: [i.df2, i.aa] */
    public r43() {
        this.f12731 = new Matrix();
        this.f12728 = 0.0f;
        this.f12725 = 0.0f;
        this.f12726 = 0.0f;
        this.f12719 = 0.0f;
        this.f12720 = 255;
        this.f12717 = null;
        this.f12718 = null;
        this.f12721 = new df2(0);
        this.f12727 = new o43();
        this.f12730 = new Path();
        this.f12729 = new Path();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [i.df2, i.aa] */
    public r43(r43 r43Var) {
        this.f12731 = new Matrix();
        this.f12728 = 0.0f;
        this.f12725 = 0.0f;
        this.f12726 = 0.0f;
        this.f12719 = 0.0f;
        this.f12720 = 255;
        this.f12717 = null;
        this.f12718 = null;
        ?? df2Var = new df2(0);
        this.f12721 = df2Var;
        this.f12727 = new o43(r43Var.f12727, df2Var);
        this.f12730 = new Path(r43Var.f12730);
        this.f12729 = new Path(r43Var.f12729);
        this.f12728 = r43Var.f12728;
        this.f12725 = r43Var.f12725;
        this.f12726 = r43Var.f12726;
        this.f12719 = r43Var.f12719;
        this.f12720 = r43Var.f12720;
        this.f12717 = r43Var.f12717;
        String str = r43Var.f12717;
        if (str != null) {
            df2Var.put(str, this);
        }
        this.f12718 = r43Var.f12718;
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f12720;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i2) {
        this.f12720 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8761(o43 o43Var, Matrix matrix, Canvas canvas, int i2, int i3) {
        int i4;
        float f;
        int i5;
        float f2;
        Matrix matrix2 = o43Var.f10546;
        ArrayList arrayList = o43Var.f10545;
        matrix2.set(matrix);
        Matrix matrix3 = o43Var.f10546;
        matrix3.preConcat(o43Var.f10542);
        canvas.save();
        char c = 0;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            p43 p43Var = (p43) arrayList.get(i6);
            if (p43Var instanceof o43) {
                m8761((o43) p43Var, matrix3, canvas, i2, i3);
            } else if (p43Var instanceof q43) {
                q43 q43Var = (q43) p43Var;
                float f3 = i2 / this.f12726;
                float f4 = i3 / this.f12719;
                float min = Math.min(f3, f4);
                Matrix matrix4 = this.f12731;
                matrix4.set(matrix3);
                matrix4.postScale(f3, f4);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix3.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[c], fArr[1]);
                boolean z = c;
                i4 = i6;
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f5 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > 0.0f ? Math.abs(f5) / max : 0.0f;
                if (abs != 0.0f) {
                    Path path = this.f12730;
                    path.reset();
                    av1[] av1VarArr = q43Var.f12022;
                    if (av1VarArr != null) {
                        gi.m5591(av1VarArr, path);
                    }
                    Path path2 = this.f12729;
                    path2.reset();
                    if (q43Var instanceof m43) {
                        path2.setFillType(q43Var.f12023 == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix4);
                        canvas.clipPath(path2);
                    } else {
                        n43 n43Var = (n43) q43Var;
                        float f6 = n43Var.f10000;
                        if (f6 != 0.0f || n43Var.f10001 != 1.0f) {
                            float f7 = n43Var.f9995;
                            float f8 = (f6 + f7) % 1.0f;
                            float f9 = (n43Var.f10001 + f7) % 1.0f;
                            PathMeasure pathMeasure = this.f12723;
                            PathMeasure pathMeasure2 = pathMeasure;
                            if (pathMeasure == null) {
                                PathMeasure pathMeasure3 = new PathMeasure();
                                this.f12723 = pathMeasure3;
                                pathMeasure2 = pathMeasure3;
                            }
                            pathMeasure2.setPath(path, z);
                            float length = this.f12723.getLength();
                            float f10 = f8 * length;
                            float f11 = f9 * length;
                            path.reset();
                            PathMeasure pathMeasure4 = this.f12723;
                            if (f10 > f11) {
                                pathMeasure4.getSegment(f10, length, path, true);
                                f = 0.0f;
                                this.f12723.getSegment(0.0f, f11, path, true);
                            } else {
                                f = 0.0f;
                                pathMeasure4.getSegment(f10, f11, path, true);
                            }
                            path.rLineTo(f, f);
                        }
                        path2.addPath(path, matrix4);
                        ct ctVar = n43Var.f9998;
                        if (((Shader) ctVar.f3843) == null && ctVar.f3841 == 0) {
                            f2 = 255.0f;
                            i5 = FlexItem.MAX_SIZE;
                        } else {
                            if (this.f12722 == null) {
                                i5 = FlexItem.MAX_SIZE;
                                Paint paint = new Paint(1);
                                this.f12722 = paint;
                                paint.setStyle(Paint.Style.FILL);
                            } else {
                                i5 = FlexItem.MAX_SIZE;
                            }
                            Paint paint2 = this.f12722;
                            Shader shader = (Shader) ctVar.f3843;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(n43Var.f10003 * 255.0f));
                                f2 = 255.0f;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i7 = ctVar.f3841;
                                float f12 = n43Var.f10003;
                                PorterDuff.Mode mode = u43.f14434;
                                f2 = 255.0f;
                                paint2.setColor((i7 & i5) | (((int) (Color.alpha(i7) * f12)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(n43Var.f12023 == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        }
                        ct ctVar2 = n43Var.f9999;
                        if (((Shader) ctVar2.f3843) != null || ctVar2.f3841 != 0) {
                            if (this.f12724 == null) {
                                Paint paint3 = new Paint(1);
                                this.f12724 = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.f12724;
                            Paint.Join join = n43Var.f9993;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = n43Var.f9996;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(n43Var.f9994);
                            Shader shader2 = (Shader) ctVar2.f3843;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(n43Var.f10002 * f2));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i8 = ctVar2.f3841;
                                float f13 = n43Var.f10002;
                                PorterDuff.Mode mode2 = u43.f14434;
                                paint4.setColor((i8 & i5) | (((int) (Color.alpha(i8) * f13)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(n43Var.f9997 * min * abs);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                i6 = i4 + 1;
                c = 0;
            }
            i4 = i6;
            i6 = i4 + 1;
            c = 0;
        }
        canvas.restore();
    }
}
