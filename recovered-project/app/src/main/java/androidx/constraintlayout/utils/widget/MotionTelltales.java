package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import i.e73;
import i.jm1;
import i.km1;
import i.kn;
import i.m02;
import i.o83;
import i.tm1;
import i.w8;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MotionTelltales extends MockView {
    public int O;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public float f859;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final Paint f860;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final Matrix f861;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f862;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public MotionLayout f863;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final float[] f864;

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f860 = new Paint();
        this.f864 = new float[2];
        this.f861 = new Matrix();
        this.O = 0;
        this.f862 = -65281;
        this.f859 = 0.25f;
        m2189(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f860 = new Paint();
        this.f864 = new float[2];
        this.f861 = new Matrix();
        this.O = 0;
        this.f862 = -65281;
        this.f859 = 0.25f;
        m2189(context, attributeSet);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    /* JADX WARN: Type inference failed for: r13v7, types: [i.kn, java.lang.Object] */
    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i2;
        Matrix matrix;
        int i3;
        float f;
        float[] fArr;
        int i4;
        int i5;
        int i6;
        char c;
        jm1 jm1Var;
        float[] fArr2;
        e73 e73Var;
        e73 e73Var2;
        e73 e73Var3;
        kn knVar;
        double[] dArr;
        float f2;
        float f3;
        int i7;
        int i8;
        kn knVar2;
        MotionTelltales motionTelltales = this;
        super.onDraw(canvas);
        Matrix matrix2 = motionTelltales.getMatrix();
        Matrix matrix3 = motionTelltales.f861;
        matrix2.invert(matrix3);
        if (motionTelltales.f863 == null) {
            ViewParent parent = motionTelltales.getParent();
            if (parent instanceof MotionLayout) {
                motionTelltales.f863 = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = motionTelltales.getWidth();
        int height = motionTelltales.getHeight();
        int i9 = 5;
        float[] fArr3 = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        int i10 = 0;
        while (i10 < i9) {
            float f4 = fArr3[i10];
            int i11 = 0;
            while (i11 < i9) {
                float f5 = fArr3[i11];
                MotionLayout motionLayout = motionTelltales.f863;
                int i12 = motionTelltales.O;
                float f6 = motionLayout.f710;
                float f7 = motionLayout.f724;
                if (motionLayout.f709 != null) {
                    float signum = Math.signum(motionLayout.f725 - f7);
                    float interpolation = motionLayout.f709.getInterpolation(motionLayout.f724 + 1.0E-5f);
                    float interpolation2 = motionLayout.f709.getInterpolation(motionLayout.f724);
                    f6 = (((interpolation - interpolation2) / 1.0E-5f) * signum) / motionLayout.f726;
                    f7 = interpolation2;
                }
                km1 km1Var = motionLayout.f709;
                if (km1Var != null) {
                    f6 = km1Var.mo5837();
                }
                float f8 = f6;
                jm1 jm1Var2 = (jm1) motionLayout.f721.get(motionTelltales);
                int i13 = i12 & 1;
                float[] fArr4 = motionTelltales.f864;
                if (i13 == 0) {
                    int width2 = motionTelltales.getWidth();
                    int height2 = motionTelltales.getHeight();
                    float[] fArr5 = jm1Var2.f7912;
                    c = 0;
                    tm1 tm1Var = jm1Var2.f7896;
                    float m6340 = jm1Var2.m6340(f7, fArr5);
                    f = f8;
                    HashMap hashMap = jm1Var2.f7915;
                    fArr = fArr3;
                    o83 o83Var = hashMap == null ? null : (o83) hashMap.get("translationX");
                    i4 = i10;
                    HashMap hashMap2 = jm1Var2.f7915;
                    o83 o83Var2 = hashMap2 == null ? null : (o83) hashMap2.get("translationY");
                    float f9 = f4;
                    HashMap hashMap3 = jm1Var2.f7915;
                    o83 o83Var3 = hashMap3 == null ? null : (o83) hashMap3.get("rotation");
                    i5 = i11;
                    HashMap hashMap4 = jm1Var2.f7915;
                    i3 = height;
                    o83 o83Var4 = hashMap4 == null ? null : (o83) hashMap4.get("scaleX");
                    i2 = width;
                    HashMap hashMap5 = jm1Var2.f7915;
                    matrix = matrix3;
                    o83 o83Var5 = hashMap5 == null ? null : (o83) hashMap5.get("scaleY");
                    HashMap hashMap6 = jm1Var2.f7916;
                    e73 e73Var4 = hashMap6 == null ? null : (e73) hashMap6.get("translationX");
                    HashMap hashMap7 = jm1Var2.f7916;
                    e73 e73Var5 = hashMap7 == null ? null : (e73) hashMap7.get("translationY");
                    HashMap hashMap8 = jm1Var2.f7916;
                    e73 e73Var6 = hashMap8 == null ? null : (e73) hashMap8.get("rotation");
                    HashMap hashMap9 = jm1Var2.f7916;
                    e73 e73Var7 = hashMap9 == null ? null : (e73) hashMap9.get("scaleX");
                    HashMap hashMap10 = jm1Var2.f7916;
                    e73 e73Var8 = hashMap10 != null ? (e73) hashMap10.get("scaleY") : null;
                    ?? obj = new Object();
                    i6 = i12;
                    obj.f8475 = 0.0f;
                    obj.f8477 = 0.0f;
                    obj.f8480 = 0.0f;
                    obj.f8478 = 0.0f;
                    obj.f8479 = 0.0f;
                    if (o83Var3 != null) {
                        jm1Var = jm1Var2;
                        fArr2 = fArr5;
                        obj.f8475 = (float) o83Var3.f10612.mo3804(m6340);
                        obj.f8476 = o83Var3.m7635(m6340);
                    } else {
                        jm1Var = jm1Var2;
                        fArr2 = fArr5;
                    }
                    if (o83Var != null) {
                        e73Var = e73Var8;
                        e73Var2 = e73Var7;
                        obj.f8480 = (float) o83Var.f10612.mo3804(m6340);
                    } else {
                        e73Var = e73Var8;
                        e73Var2 = e73Var7;
                    }
                    if (o83Var2 != null) {
                        e73Var3 = e73Var2;
                        obj.f8477 = (float) o83Var2.f10612.mo3804(m6340);
                    } else {
                        e73Var3 = e73Var2;
                    }
                    if (o83Var4 != null) {
                        obj.f8479 = (float) o83Var4.f10612.mo3804(m6340);
                    }
                    if (o83Var5 != null) {
                        obj.f8478 = (float) o83Var5.f10612.mo3804(m6340);
                    }
                    if (e73Var6 != null) {
                        obj.f8475 = e73Var6.m5088(m6340);
                    }
                    if (e73Var4 != null) {
                        obj.f8480 = e73Var4.m5088(m6340);
                    }
                    if (e73Var5 != null) {
                        obj.f8477 = e73Var5.m5088(m6340);
                    }
                    if (e73Var3 != null) {
                        obj.f8479 = e73Var3.m5088(m6340);
                    }
                    if (e73Var != null) {
                        obj.f8478 = e73Var.m5088(m6340);
                    }
                    jm1 jm1Var3 = jm1Var;
                    w8 w8Var = jm1Var3.f7891;
                    if (w8Var != null) {
                        double[] dArr2 = jm1Var3.f7893;
                        if (dArr2.length > 0) {
                            double d = m6340;
                            w8Var.mo3806(d, dArr2);
                            jm1Var3.f7891.mo3801(d, jm1Var3.f7886);
                            int[] iArr = jm1Var3.f7894;
                            double[] dArr3 = jm1Var3.f7886;
                            double[] dArr4 = jm1Var3.f7893;
                            tm1Var.getClass();
                            knVar = obj;
                            tm1.m9353(f5, f9, fArr4, iArr, dArr3, dArr4);
                        } else {
                            knVar = obj;
                        }
                    } else {
                        knVar = obj;
                        if (jm1Var3.f7899 != null) {
                            float[] fArr6 = fArr2;
                            double m63402 = jm1Var3.m6340(m6340, fArr6);
                            jm1Var3.f7899[0].mo3801(m63402, jm1Var3.f7886);
                            jm1Var3.f7899[0].mo3806(m63402, jm1Var3.f7893);
                            float f10 = fArr6[0];
                            int i14 = 0;
                            while (true) {
                                dArr = jm1Var3.f7886;
                                if (i14 >= dArr.length) {
                                    break;
                                }
                                dArr[i14] = dArr[i14] * f10;
                                i14++;
                            }
                            int[] iArr2 = jm1Var3.f7894;
                            double[] dArr5 = jm1Var3.f7893;
                            tm1Var.getClass();
                            tm1.m9353(f5, f9, fArr4, iArr2, dArr, dArr5);
                            fArr4 = fArr4;
                            f2 = f9;
                            f3 = f5;
                            i7 = width2;
                            i8 = height2;
                            knVar2 = knVar;
                            knVar2.m6565(f3, f2, i7, i8, fArr4);
                            f5 = f3;
                            f4 = f2;
                        } else {
                            tm1 tm1Var2 = jm1Var3.f7900;
                            float f11 = tm1Var2.f14179 - tm1Var.f14179;
                            float f12 = tm1Var2.f14180 - tm1Var.f14180;
                            float f13 = tm1Var2.f14181 - tm1Var.f14181;
                            float f14 = (tm1Var2.f14193 - tm1Var.f14193) + f12;
                            fArr4[0] = ((f11 + f13) * f5) + ((1.0f - f5) * f11);
                            fArr4[1] = (f14 * f9) + ((1.0f - f9) * f12);
                            knVar.f8475 = 0.0f;
                            knVar.f8477 = 0.0f;
                            knVar.f8480 = 0.0f;
                            knVar.f8478 = 0.0f;
                            knVar.f8479 = 0.0f;
                            if (o83Var3 != null) {
                                knVar.f8475 = (float) o83Var3.f10612.mo3804(m6340);
                                knVar.f8476 = o83Var3.m7635(m6340);
                            }
                            if (o83Var != null) {
                                knVar.f8480 = (float) o83Var.f10612.mo3804(m6340);
                            }
                            if (o83Var2 != null) {
                                knVar.f8477 = (float) o83Var2.f10612.mo3804(m6340);
                            }
                            if (o83Var4 != null) {
                                knVar.f8479 = (float) o83Var4.f10612.mo3804(m6340);
                            }
                            if (o83Var5 != null) {
                                knVar.f8478 = (float) o83Var5.f10612.mo3804(m6340);
                            }
                            if (e73Var6 != null) {
                                knVar.f8475 = e73Var6.m5088(m6340);
                            }
                            if (e73Var4 != null) {
                                knVar.f8480 = e73Var4.m5088(m6340);
                            }
                            if (e73Var5 != null) {
                                knVar.f8477 = e73Var5.m5088(m6340);
                            }
                            if (e73Var3 != null) {
                                knVar.f8479 = e73Var3.m5088(m6340);
                            }
                            if (e73Var != null) {
                                knVar.f8478 = e73Var.m5088(m6340);
                            }
                        }
                    }
                    f3 = f5;
                    f2 = f9;
                    fArr4 = fArr4;
                    knVar2 = knVar;
                    i7 = width2;
                    i8 = height2;
                    knVar2.m6565(f3, f2, i7, i8, fArr4);
                    f5 = f3;
                    f4 = f2;
                } else {
                    i2 = width;
                    matrix = matrix3;
                    i3 = height;
                    f = f8;
                    fArr = fArr3;
                    i4 = i10;
                    i5 = i11;
                    i6 = i12;
                    c = 0;
                    jm1Var2.m6337(f7, f5, f4, fArr4);
                }
                if (i6 < 2) {
                    fArr4[c] = fArr4[c] * f;
                    fArr4[1] = fArr4[1] * f;
                }
                motionTelltales = this;
                float[] fArr7 = motionTelltales.f864;
                matrix3 = matrix;
                matrix3.mapVectors(fArr7);
                int i15 = i2;
                float f15 = i15 * f5;
                int i16 = i3;
                float f16 = i16 * f4;
                float f17 = fArr7[c];
                float f18 = motionTelltales.f859;
                float f19 = f16 - (fArr7[1] * f18);
                matrix3.mapVectors(fArr7);
                canvas.drawLine(f15, f16, f15 - (f17 * f18), f19, motionTelltales.f860);
                i11 = i5 + 1;
                width = i15;
                height = i16;
                fArr3 = fArr;
                i10 = i4;
                i9 = 5;
            }
            i10++;
            height = height;
            i9 = 5;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f799 = charSequence.toString();
        requestLayout();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2189(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9308);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 0) {
                    this.f862 = obtainStyledAttributes.getColor(index, this.f862);
                } else if (index == 2) {
                    this.O = obtainStyledAttributes.getInt(index, this.O);
                } else if (index == 1) {
                    this.f859 = obtainStyledAttributes.getFloat(index, this.f859);
                }
            }
            obtainStyledAttributes.recycle();
        }
        int i3 = this.f862;
        Paint paint = this.f860;
        paint.setColor(i3);
        paint.setStrokeWidth(5.0f);
    }
}
