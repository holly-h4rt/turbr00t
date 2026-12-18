package com.jaredrummler.android.colorpicker;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import i.bs;
import i.ds;
import i.es;
import i.f02;
import i.lt2;
import i.q5;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ColorPickerView extends View {
    public ds O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f2240;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final int f2241;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Paint f2242;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f2243;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f2244;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f2245;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f2246;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public Rect f2247;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public int f2248;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final int f2249;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public float f2250;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public boolean f2251;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public float f2252;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public float f2253;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public String f2254;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public int f2255;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Paint f2256;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final Paint f2257;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final Paint f2258;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public ds f2259;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f2260;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public LinearGradient f2261;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public LinearGradient f2262;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Paint f2263;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Paint f2264;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public q5 f2265;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public Rect f2266;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public Point f2267;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public es f2268;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public Rect f2269;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public Rect f2270;

    public ColorPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorPickerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2260 = 255;
        this.f2252 = 360.0f;
        this.f2253 = 0.0f;
        this.f2250 = 0.0f;
        this.f2251 = false;
        this.f2254 = null;
        this.f2255 = -4342339;
        this.f2248 = -9539986;
        this.f2267 = null;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f02.f5297);
        this.f2251 = obtainStyledAttributes.getBoolean(1, false);
        this.f2254 = obtainStyledAttributes.getString(0);
        this.f2255 = obtainStyledAttributes.getColor(3, -4342339);
        this.f2248 = obtainStyledAttributes.getColor(2, -9539986);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(new TypedValue().data, new int[]{R.attr.textColorSecondary});
        if (this.f2248 == -9539986) {
            this.f2248 = obtainStyledAttributes2.getColor(0, -9539986);
        }
        if (this.f2255 == -4342339) {
            this.f2255 = obtainStyledAttributes2.getColor(0, -4342339);
        }
        obtainStyledAttributes2.recycle();
        this.f2243 = lt2.m6860(getContext(), 30.0f);
        this.f2244 = lt2.m6860(getContext(), 20.0f);
        this.f2246 = lt2.m6860(getContext(), 10.0f);
        this.f2245 = lt2.m6860(getContext(), 5.0f);
        this.f2241 = lt2.m6860(getContext(), 4.0f);
        this.f2240 = lt2.m6860(getContext(), 2.0f);
        this.f2249 = context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.cpv_required_padding);
        this.f2242 = new Paint();
        Paint paint = new Paint();
        this.f2263 = paint;
        Paint paint2 = new Paint();
        this.f2256 = paint2;
        this.f2264 = new Paint();
        Paint paint3 = new Paint();
        this.f2258 = paint3;
        this.f2257 = new Paint();
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(lt2.m6860(getContext(), 2.0f));
        paint.setAntiAlias(true);
        paint2.setColor(this.f2255);
        paint2.setStyle(style);
        paint2.setStrokeWidth(lt2.m6860(getContext(), 2.0f));
        paint2.setAntiAlias(true);
        paint3.setColor(-14935012);
        paint3.setTextSize(lt2.m6860(getContext(), 14.0f));
        paint3.setAntiAlias(true);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setFakeBoldText(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    private int getPreferredHeight() {
        int m6860 = lt2.m6860(getContext(), 200.0f);
        return this.f2251 ? m6860 + this.f2246 + this.f2244 : m6860;
    }

    private int getPreferredWidth() {
        return lt2.m6860(getContext(), 200.0f) + this.f2243 + this.f2246;
    }

    public String getAlphaSliderText() {
        return this.f2254;
    }

    public int getBorderColor() {
        return this.f2248;
    }

    public int getColor() {
        return Color.HSVToColor(this.f2260, new float[]{this.f2252, this.f2253, this.f2250});
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return Math.max(super.getPaddingBottom(), this.f2249);
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return Math.max(super.getPaddingLeft(), this.f2249);
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return Math.max(super.getPaddingRight(), this.f2249);
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return Math.max(super.getPaddingTop(), this.f2249);
    }

    public int getSliderTrackerColor() {
        return this.f2255;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005c, code lost:
    
        if (r3 != r24.f2252) goto L15;
     */
    /* JADX WARN: Type inference failed for: r2v4, types: [i.ds, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v69, types: [i.ds, java.lang.Object] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        ds dsVar;
        ds dsVar2;
        Rect rect;
        if (this.f2247.width() <= 0 || this.f2247.height() <= 0) {
            return;
        }
        Rect rect2 = this.f2270;
        int i2 = this.f2248;
        Paint paint = this.f2257;
        paint.setColor(i2);
        Rect rect3 = this.f2247;
        canvas.drawRect(rect3.left, rect3.top, rect2.right + 1, rect2.bottom + 1, this.f2257);
        if (this.f2261 == null) {
            float f = rect2.left;
            this.f2261 = new LinearGradient(f, rect2.top, f, rect2.bottom, -1, -16777216, Shader.TileMode.CLAMP);
        }
        ds dsVar3 = this.f2259;
        if (dsVar3 != null) {
            float f2 = dsVar3.f4585;
            dsVar2 = dsVar3;
            dsVar = dsVar3;
        } else {
            ?? obj = new Object();
            this.f2259 = obj;
            dsVar = obj;
        }
        if (dsVar.f4583 == null) {
            dsVar.f4583 = Bitmap.createBitmap(rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
        }
        ds dsVar4 = this.f2259;
        if (dsVar4.f4584 == null) {
            dsVar4.f4584 = new Canvas(this.f2259.f4583);
        }
        int HSVToColor = Color.HSVToColor(new float[]{this.f2252, 1.0f, 1.0f});
        float f3 = rect2.left;
        float f4 = rect2.top;
        this.f2262 = new LinearGradient(f3, f4, rect2.right, f4, -1, HSVToColor, Shader.TileMode.CLAMP);
        this.f2242.setShader(new ComposeShader(this.f2261, this.f2262, PorterDuff.Mode.MULTIPLY));
        this.f2259.f4584.drawRect(0.0f, 0.0f, r2.f4583.getWidth(), this.f2259.f4583.getHeight(), this.f2242);
        ds dsVar5 = this.f2259;
        dsVar5.f4585 = this.f2252;
        dsVar2 = dsVar5;
        canvas.drawBitmap(dsVar2.f4583, (Rect) null, rect2, (Paint) null);
        float f5 = this.f2253;
        float f6 = this.f2250;
        Rect rect4 = this.f2270;
        float height = rect4.height();
        float width = rect4.width();
        Point point = new Point();
        point.x = (int) ((f5 * width) + rect4.left);
        point.y = (int) (((1.0f - f6) * height) + rect4.top);
        Paint paint2 = this.f2263;
        paint2.setColor(-16777216);
        float f7 = point.x;
        float f8 = point.y;
        int m6860 = lt2.m6860(getContext(), 1.0f);
        int i3 = this.f2245;
        canvas.drawCircle(f7, f8, i3 - m6860, paint2);
        paint2.setColor(-2236963);
        canvas.drawCircle(point.x, point.y, i3, paint2);
        Rect rect5 = this.f2269;
        paint.setColor(this.f2248);
        canvas.drawRect(rect5.left - 1, rect5.top - 1, rect5.right + 1, rect5.bottom + 1, this.f2257);
        float f9 = 360.0f;
        if (this.O == null) {
            ?? obj2 = new Object();
            this.O = obj2;
            obj2.f4583 = Bitmap.createBitmap(rect5.width(), rect5.height(), Bitmap.Config.ARGB_8888);
            this.O.f4584 = new Canvas(this.O.f4583);
            int height2 = (int) (rect5.height() + 0.5f);
            int[] iArr = new int[height2];
            float f10 = 360.0f;
            for (int i4 = 0; i4 < height2; i4++) {
                iArr[i4] = Color.HSVToColor(new float[]{f10, 1.0f, 1.0f});
                f10 -= 360.0f / height2;
            }
            Paint paint3 = new Paint();
            paint3.setStrokeWidth(0.0f);
            int i5 = 0;
            while (i5 < height2) {
                paint3.setColor(iArr[i5]);
                float f11 = f9;
                float f12 = i5;
                this.O.f4584.drawLine(0.0f, f12, r13.f4583.getWidth(), f12, paint3);
                i5++;
                f9 = f11;
            }
        }
        float f13 = f9;
        canvas.drawBitmap(this.O.f4583, (Rect) null, rect5, (Paint) null);
        float f14 = this.f2252;
        Rect rect6 = this.f2269;
        float height3 = rect6.height();
        Point point2 = new Point();
        point2.y = (int) ((height3 - ((f14 * height3) / f13)) + rect6.top);
        point2.x = rect6.left;
        RectF rectF = new RectF();
        int i6 = rect5.left;
        int i7 = this.f2240;
        rectF.left = i6 - i7;
        rectF.right = rect5.right + i7;
        int i8 = point2.y;
        int i9 = this.f2241 / 2;
        rectF.top = i8 - i9;
        rectF.bottom = i8 + i9;
        Paint paint4 = this.f2256;
        canvas.drawRoundRect(rectF, 2.0f, 2.0f, paint4);
        if (!this.f2251 || (rect = this.f2266) == null || this.f2265 == null) {
            return;
        }
        paint.setColor(this.f2248);
        canvas.drawRect(rect.left - 1, rect.top - 1, rect.right + 1, rect.bottom + 1, this.f2257);
        this.f2265.draw(canvas);
        float[] fArr = {this.f2252, this.f2253, this.f2250};
        int HSVToColor2 = Color.HSVToColor(fArr);
        int HSVToColor3 = Color.HSVToColor(0, fArr);
        float f15 = rect.left;
        float f16 = rect.top;
        LinearGradient linearGradient = new LinearGradient(f15, f16, rect.right, f16, HSVToColor2, HSVToColor3, Shader.TileMode.CLAMP);
        Paint paint5 = this.f2264;
        paint5.setShader(linearGradient);
        canvas.drawRect(rect, paint5);
        String str = this.f2254;
        if (str != null && !str.equals("")) {
            canvas.drawText(this.f2254, rect.centerX(), lt2.m6860(getContext(), 4.0f) + rect.centerY(), this.f2258);
        }
        int i10 = this.f2260;
        Rect rect7 = this.f2266;
        float width2 = rect7.width();
        Point point3 = new Point();
        point3.x = (int) ((width2 - ((i10 * width2) / 255.0f)) + rect7.left);
        point3.y = rect7.top;
        RectF rectF2 = new RectF();
        int i11 = point3.x;
        rectF2.left = i11 - i9;
        rectF2.right = i9 + i11;
        rectF2.top = rect.top - i7;
        rectF2.bottom = rect.bottom + i7;
        canvas.drawRoundRect(rectF2, 2.0f, 2.0f, paint4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r0 != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        if (r1 <= r6) goto L26;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i2, int i3) {
        int i4;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = (View.MeasureSpec.getSize(i2) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i3) - getPaddingBottom()) - getPaddingTop();
        if (mode != 1073741824) {
            int i5 = this.f2246;
            if (mode2 != 1073741824) {
                int i6 = this.f2243;
                i4 = size2 + i5 + i6;
                int i7 = (size - i5) - i6;
                if (this.f2251) {
                    int i8 = i5 + this.f2244;
                    i4 -= i8;
                    i7 += i8;
                }
                boolean z = i4 <= size;
                boolean z2 = i7 <= size2;
                if (!z || !z2) {
                    if (z2 || !z) {
                        if (!z) {
                        }
                    }
                    size = i4;
                }
                size2 = i7;
            } else {
                i4 = size2 + i5 + this.f2243;
                if (this.f2251) {
                    i4 -= i5 + this.f2244;
                }
            }
        } else if (mode2 != 1073741824) {
            int i9 = this.f2246;
            int i10 = (size - i9) - this.f2243;
            if (this.f2251) {
                i10 += i9 + this.f2244;
            }
            if (i10 <= size2) {
                size2 = i10;
            }
        }
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + size, getPaddingBottom() + getPaddingTop() + size2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f2260 = bundle.getInt("alpha");
            this.f2252 = bundle.getFloat("hue");
            this.f2253 = bundle.getFloat("sat");
            this.f2250 = bundle.getFloat("val");
            this.f2251 = bundle.getBoolean("show_alpha");
            this.f2254 = bundle.getString("alpha_text");
            parcelable = bundle.getParcelable("instanceState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("alpha", this.f2260);
        bundle.putFloat("hue", this.f2252);
        bundle.putFloat("sat", this.f2253);
        bundle.putFloat("val", this.f2250);
        bundle.putBoolean("show_alpha", this.f2251);
        bundle.putString("alpha_text", this.f2254);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        Rect rect = new Rect();
        this.f2247 = rect;
        rect.left = getPaddingLeft();
        this.f2247.right = i2 - getPaddingRight();
        this.f2247.top = getPaddingTop();
        this.f2247.bottom = i3 - getPaddingBottom();
        this.f2261 = null;
        this.f2262 = null;
        this.f2259 = null;
        this.O = null;
        Rect rect2 = this.f2247;
        int i6 = rect2.left + 1;
        int i7 = rect2.top + 1;
        int i8 = rect2.bottom - 1;
        int i9 = rect2.right - 1;
        int i10 = this.f2246;
        int i11 = this.f2243;
        int i12 = (i9 - i10) - i11;
        boolean z = this.f2251;
        int i13 = this.f2244;
        if (z) {
            i8 -= i13 + i10;
        }
        this.f2270 = new Rect(i6, i7, i12, i8);
        Rect rect3 = this.f2247;
        int i14 = rect3.right;
        this.f2269 = new Rect((i14 - i11) + 1, rect3.top + 1, i14 - 1, (rect3.bottom - 1) - (this.f2251 ? i10 + i13 : 0));
        if (this.f2251) {
            Rect rect4 = this.f2247;
            int i15 = rect4.left + 1;
            int i16 = rect4.bottom;
            this.f2266 = new Rect(i15, (i16 - i13) + 1, rect4.right - 1, i16 - 1);
            q5 q5Var = new q5(lt2.m6860(getContext(), 4.0f));
            this.f2265 = q5Var;
            q5Var.setBounds(Math.round(this.f2266.left), Math.round(this.f2266.top), Math.round(this.f2266.right), Math.round(this.f2266.bottom));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Point point;
        boolean m3230;
        int action = motionEvent.getAction();
        if (action == 0) {
            point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
        } else if (action != 1) {
            if (action != 2) {
                m3230 = false;
                if (!m3230) {
                    return super.onTouchEvent(motionEvent);
                }
                es esVar = this.f2268;
                if (esVar != null) {
                    ((bs) esVar).m3824(Color.HSVToColor(this.f2260, new float[]{this.f2252, this.f2253, this.f2250}));
                }
                invalidate();
                return true;
            }
            m3230 = m3230(motionEvent);
            if (!m3230) {
            }
        } else {
            point = null;
        }
        this.f2267 = point;
        m3230 = m3230(motionEvent);
        if (!m3230) {
        }
    }

    public void setAlphaSliderText(int i2) {
        setAlphaSliderText(getContext().getString(i2));
    }

    public void setAlphaSliderText(String str) {
        this.f2254 = str;
        invalidate();
    }

    public void setAlphaSliderVisible(boolean z) {
        if (this.f2251 != z) {
            this.f2251 = z;
            this.f2261 = null;
            this.f2262 = null;
            this.O = null;
            this.f2259 = null;
            requestLayout();
        }
    }

    public void setBorderColor(int i2) {
        this.f2248 = i2;
        invalidate();
    }

    public void setColor(int i2) {
        m3229(i2, false);
    }

    public void setOnColorChangedListener(es esVar) {
        this.f2268 = esVar;
    }

    public void setSliderTrackerColor(int i2) {
        this.f2255 = i2;
        this.f2256.setColor(i2);
        invalidate();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3229(int i2, boolean z) {
        es esVar;
        int alpha = Color.alpha(i2);
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i2), Color.green(i2), Color.blue(i2), fArr);
        this.f2260 = alpha;
        float f = fArr[0];
        this.f2252 = f;
        float f2 = fArr[1];
        this.f2253 = f2;
        float f3 = fArr[2];
        this.f2250 = f3;
        if (z && (esVar = this.f2268) != null) {
            ((bs) esVar).m3824(Color.HSVToColor(alpha, new float[]{f, f2, f3}));
        }
        invalidate();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m3230(MotionEvent motionEvent) {
        Point point = this.f2267;
        if (point == null) {
            return false;
        }
        int i2 = point.x;
        int i3 = point.y;
        if (this.f2269.contains(i2, i3)) {
            float y = motionEvent.getY();
            Rect rect = this.f2269;
            float height = rect.height();
            float f = rect.top;
            this.f2252 = 360.0f - (((y >= f ? y > ((float) rect.bottom) ? height : y - f : 0.0f) * 360.0f) / height);
        } else if (this.f2270.contains(i2, i3)) {
            float x = motionEvent.getX();
            float y2 = motionEvent.getY();
            Rect rect2 = this.f2270;
            float width = rect2.width();
            float height2 = rect2.height();
            float f2 = rect2.left;
            float f3 = x < f2 ? 0.0f : x > ((float) rect2.right) ? width : x - f2;
            float f4 = rect2.top;
            float[] fArr = {(1.0f / width) * f3, 1.0f - ((1.0f / height2) * (y2 >= f4 ? y2 > ((float) rect2.bottom) ? height2 : y2 - f4 : 0.0f))};
            this.f2253 = fArr[0];
            this.f2250 = fArr[1];
        } else {
            Rect rect3 = this.f2266;
            if (rect3 == null || !rect3.contains(i2, i3)) {
                return false;
            }
            int x2 = (int) motionEvent.getX();
            Rect rect4 = this.f2266;
            int width2 = rect4.width();
            int i4 = rect4.left;
            this.f2260 = 255 - (((x2 >= i4 ? x2 > rect4.right ? width2 : x2 - i4 : 0) * 255) / width2);
        }
        return true;
    }
}
