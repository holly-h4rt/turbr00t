package com.rengwuxian.materialedittext;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.MultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import com.google.android.flexbox.FlexItem;
import i.b23;
import i.d43;
import i.g02;
import i.ic1;
import i.jc1;
import i.o9;
import i.vi1;
import i.vs1;
import i.yq1;
import i.yr;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MaterialMultiAutoCompleteTextView extends AppCompatMultiAutoCompleteTextView {

    /* renamed from: ۦۚۧ */
    public static final /* synthetic */ int f2377 = 0;
    public int O;

    /* renamed from: ۥۡ۬ۗ */
    public int f2378;

    /* renamed from: ۦۖۖ */
    public int f2379;

    /* renamed from: ۦۖۗ */
    public int f2380;

    /* renamed from: ۦۖۘ */
    public int f2381;

    /* renamed from: ۦۖۙ */
    public int f2382;

    /* renamed from: ۦۖۜ */
    public int f2383;

    /* renamed from: ۦۖ۟ */
    public int f2384;

    /* renamed from: ۦۗۖ */
    public int f2385;

    /* renamed from: ۦۗۗ */
    public int f2386;

    /* renamed from: ۦۗۘ */
    public int f2387;

    /* renamed from: ۦۗۙ */
    public int f2388;

    /* renamed from: ۦۗۚ */
    public boolean f2389;

    /* renamed from: ۦۗۛ */
    public int f2390;

    /* renamed from: ۦۗۜ */
    public int f2391;

    /* renamed from: ۦۗ۟ */
    public boolean f2392;

    /* renamed from: ۦۗ۠ */
    public boolean f2393;

    /* renamed from: ۦۗۡ */
    public boolean f2394;

    /* renamed from: ۦۗۢ */
    public int f2395;

    /* renamed from: ۦۗۤ */
    public boolean f2396;

    /* renamed from: ۦۗۥ */
    public int f2397;

    /* renamed from: ۦۗۦ */
    public int f2398;

    /* renamed from: ۦۗۧ */
    public int f2399;

    /* renamed from: ۦۗۨ */
    public int f2400;

    /* renamed from: ۦۗ۫ */
    public int f2401;

    /* renamed from: ۦۗ۬ */
    public int f2402;

    /* renamed from: ۦۘۖ */
    public Bitmap[] f2403;

    /* renamed from: ۦۘۗ */
    public Bitmap[] f2404;

    /* renamed from: ۦۘۘ */
    public boolean f2405;

    /* renamed from: ۦۘۙ */
    public boolean f2406;

    /* renamed from: ۦۘۚ */
    public CharSequence f2407;

    /* renamed from: ۦۘۛ */
    public boolean f2408;

    /* renamed from: ۦۘۜ */
    public Typeface f2409;

    /* renamed from: ۦۘ۟ */
    public boolean f2410;

    /* renamed from: ۦۘ۠ */
    public int f2411;

    /* renamed from: ۦۘۡ */
    public boolean f2412;

    /* renamed from: ۦۘۢ */
    public String f2413;

    /* renamed from: ۦۘۤ */
    public String f2414;

    /* renamed from: ۦۘۥ */
    public int f2415;

    /* renamed from: ۦۘۦ */
    public boolean f2416;

    /* renamed from: ۦۘۧ */
    public float f2417;

    /* renamed from: ۦۘۨ */
    public float f2418;

    /* renamed from: ۦۘ۫ */
    public float f2419;

    /* renamed from: ۦۘ۬ */
    public float f2420;

    /* renamed from: ۦۙۖ */
    public final TextPaint f2421;

    /* renamed from: ۦۙۗ */
    public yq1 f2422;

    /* renamed from: ۦۙۘ */
    public yq1 f2423;

    /* renamed from: ۦۙۙ */
    public StaticLayout f2424;

    /* renamed from: ۦۙۚ */
    public yq1 f2425;

    /* renamed from: ۦۙۛ */
    public boolean f2426;

    /* renamed from: ۦۙۜ */
    public boolean f2427;

    /* renamed from: ۦۙ۟ */
    public final o9 f2428;

    /* renamed from: ۦۙ۠ */
    public final Paint f2429;

    /* renamed from: ۦۙۡ */
    public ColorStateList f2430;

    /* renamed from: ۦۙۢ */
    public ColorStateList f2431;

    /* renamed from: ۦۙۤ */
    public int f2432;

    /* renamed from: ۦۙۥ */
    public boolean f2433;

    /* renamed from: ۦۙۦ */
    public int f2434;

    /* renamed from: ۦۙۧ */
    public int f2435;

    /* renamed from: ۦۙۨ */
    public int f2436;

    /* renamed from: ۦۙ۫ */
    public Bitmap[] f2437;

    /* renamed from: ۦۙ۬ */
    public boolean f2438;

    /* renamed from: ۦۚۦ */
    public View.OnFocusChangeListener f2439;

    /* renamed from: ۦۚ۬ */
    public yr f2440;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.o9] */
    public MaterialMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2415 = -1;
        this.f2428 = new Object();
        this.f2429 = new Paint(1);
        this.f2421 = new TextPaint(1);
        m3294(context, attributeSet);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, i.o9] */
    public MaterialMultiAutoCompleteTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2415 = -1;
        this.f2428 = new Object();
        this.f2429 = new Paint(1);
        this.f2421 = new TextPaint(1);
        m3294(context, attributeSet);
    }

    private int getBottomEllipsisWidth() {
        if (!this.f2389) {
            return 0;
        }
        return m3301(4) + (this.f2386 * 5);
    }

    private int getButtonsCount() {
        return this.f2438 ? 1 : 0;
    }

    public yq1 getLabelAnimator() {
        yq1 yq1Var = this.f2425;
        if (yq1Var == null) {
            yq1Var = yq1.m10175(this, "floatingLabelFraction", 0.0f, 1.0f);
            this.f2425 = yq1Var;
        }
        yq1Var.m10176(this.f2405 ? 300L : 0L);
        return this.f2425;
    }

    public yq1 getLabelFocusAnimator() {
        yq1 yq1Var = this.f2422;
        if (yq1Var != null) {
            return yq1Var;
        }
        yq1 m10175 = yq1.m10175(this, "focusFraction", 0.0f, 1.0f);
        this.f2422 = m10175;
        return m10175;
    }

    private void setFloatingLabelInternal(int i2) {
        if (i2 == 1) {
            this.f2396 = true;
        } else {
            if (i2 == 2) {
                this.f2396 = true;
                this.f2394 = true;
                return;
            }
            this.f2396 = false;
        }
        this.f2394 = false;
    }

    /* renamed from: ۦۖۜ */
    public static boolean m3287(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public Typeface getAccentTypeface() {
        return this.f2409;
    }

    public int getBottomTextSize() {
        return this.f2380;
    }

    public float getCurrentBottomLines() {
        return this.f2420;
    }

    @Override // android.widget.TextView
    public CharSequence getError() {
        return this.f2413;
    }

    public int getErrorColor() {
        return this.f2390;
    }

    public float getFloatingLabelFraction() {
        return this.f2418;
    }

    public int getFloatingLabelPadding() {
        return this.f2401;
    }

    public CharSequence getFloatingLabelText() {
        return this.f2407;
    }

    public int getFloatingLabelTextColor() {
        return this.f2379;
    }

    public int getFloatingLabelTextSize() {
        return this.f2378;
    }

    public float getFocusFraction() {
        return this.f2417;
    }

    public String getHelperText() {
        return this.f2414;
    }

    public int getHelperTextColor() {
        return this.f2415;
    }

    public int getInnerPaddingBottom() {
        return this.f2400;
    }

    public int getInnerPaddingLeft() {
        return this.f2397;
    }

    public int getInnerPaddingRight() {
        return this.O;
    }

    public int getInnerPaddingTop() {
        return this.f2399;
    }

    public int getMaxCharacters() {
        return this.f2388;
    }

    public int getMinBottomTextLines() {
        return this.f2385;
    }

    public int getMinCharacters() {
        return this.f2391;
    }

    public int getUnderlineColor() {
        return this.f2411;
    }

    public List<jc1> getValidators() {
        return null;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2433) {
            return;
        }
        this.f2433 = true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i2;
        float measureText;
        int i3;
        int i4;
        float f;
        float f2;
        float f3;
        Canvas canvas2 = canvas;
        int scrollX = getScrollX() + (this.f2403 == null ? 0 : this.f2432 + this.f2436);
        int scrollX2 = getScrollX() + (this.f2404 == null ? getWidth() : (getWidth() - this.f2432) - this.f2436);
        int height = (getHeight() + getScrollY()) - getPaddingBottom();
        Paint paint = this.f2429;
        paint.setAlpha(255);
        Bitmap[] bitmapArr = this.f2403;
        if (bitmapArr != null) {
            Bitmap bitmap = bitmapArr[(this.f2413 == null && this.f2410) ? !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0 : (char) 3];
            int i5 = scrollX - this.f2436;
            int i6 = this.f2432;
            int width = ((i6 - bitmap.getWidth()) / 2) + (i5 - i6);
            int i7 = this.f2402 + height;
            int i8 = this.f2435;
            canvas2.drawBitmap(bitmap, width, ((i8 - bitmap.getHeight()) / 2) + (i7 - i8), paint);
        }
        Bitmap[] bitmapArr2 = this.f2404;
        if (bitmapArr2 != null) {
            Bitmap bitmap2 = bitmapArr2[(this.f2413 == null && this.f2410) ? !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0 : (char) 3];
            int width2 = ((this.f2432 - bitmap2.getWidth()) / 2) + this.f2436 + scrollX2;
            int i9 = this.f2402 + height;
            int i10 = this.f2435;
            canvas2.drawBitmap(bitmap2, width2, ((i10 - bitmap2.getHeight()) / 2) + (i9 - i10), paint);
        }
        if (hasFocus() && this.f2438 && !TextUtils.isEmpty(getText())) {
            paint.setAlpha(255);
            int i11 = m3287(getContext()) ? scrollX : scrollX2 - this.f2432;
            Bitmap bitmap3 = this.f2437[0];
            int width3 = ((this.f2432 - bitmap3.getWidth()) / 2) + i11;
            int i12 = this.f2402 + height;
            int i13 = this.f2435;
            canvas2.drawBitmap(bitmap3, width3, ((i13 - bitmap3.getHeight()) / 2) + (i12 - i13), paint);
        }
        if (!this.f2408) {
            int i14 = height + this.f2402;
            if (this.f2413 != null || !this.f2410) {
                i3 = this.f2390;
            } else if (!isEnabled()) {
                int i15 = this.f2411;
                if (i15 == 0) {
                    i15 = (this.f2395 & FlexItem.MAX_SIZE) | 1140850688;
                }
                paint.setColor(i15);
                float m3301 = m3301(1);
                float f4 = 0.0f;
                while (f4 < getWidth()) {
                    float f5 = scrollX + f4;
                    float f6 = m3301;
                    canvas2.drawRect(f5, i14, f5 + f6, m3301(1) + i14, paint);
                    f4 = (f6 * 3.0f) + f4;
                    canvas2 = canvas;
                    m3301 = f6;
                }
                canvas2 = canvas;
                height = i14;
            } else if (hasFocus()) {
                i3 = this.f2398;
            } else {
                int i16 = this.f2411;
                if (i16 == 0) {
                    i16 = (this.f2395 & FlexItem.MAX_SIZE) | 503316480;
                }
                paint.setColor(i16);
                f3 = scrollX;
                f2 = i14;
                f = scrollX2;
                i4 = m3301(1);
                canvas2 = canvas;
                canvas2.drawRect(f3, f2, f, i4 + i14, paint);
                height = i14;
            }
            paint.setColor(i3);
            f3 = scrollX;
            f2 = i14;
            f = scrollX2;
            i4 = m3301(2);
            canvas2 = canvas;
            canvas2.drawRect(f3, f2, f, i4 + i14, paint);
            height = i14;
        }
        float f7 = this.f2380;
        TextPaint textPaint = this.f2421;
        textPaint.setTextSize(f7);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float f8 = fontMetrics.ascent;
        float f9 = fontMetrics.descent;
        float f10 = (-f8) - f9;
        float f11 = this.f2380 + f8 + f9;
        if ((hasFocus() && (this.f2391 > 0 || this.f2388 > 0)) || !this.f2410) {
            textPaint.setColor(this.f2410 ? (this.f2395 & FlexItem.MAX_SIZE) | 1140850688 : this.f2390);
            String m3300 = m3300(getContext());
            canvas2.drawText(m3300, m3287(getContext()) ? scrollX : scrollX2 - textPaint.measureText(m3300), this.f2402 + height + f10, textPaint);
        }
        if (this.f2424 != null && (this.f2413 != null || ((this.f2393 || hasFocus()) && !TextUtils.isEmpty(this.f2414)))) {
            if (this.f2413 != null) {
                i2 = this.f2390;
            } else {
                i2 = this.f2415;
                if (i2 == -1) {
                    i2 = (this.f2395 & FlexItem.MAX_SIZE) | 1140850688;
                }
            }
            textPaint.setColor(i2);
            canvas2.save();
            if (m3287(getContext())) {
                measureText = scrollX2 - this.f2424.getWidth();
            } else {
                Context context = getContext();
                measureText = (m3287(context) ? (this.f2391 > 0 || this.f2388 > 0) ? (int) textPaint.measureText(m3300(context)) : 0 : getBottomEllipsisWidth()) + scrollX;
            }
            canvas2.translate(measureText, (this.f2402 + height) - f11);
            this.f2424.draw(canvas2);
            canvas2.restore();
        }
        if (this.f2396 && !TextUtils.isEmpty(this.f2407)) {
            textPaint.setTextSize(this.f2378);
            float f12 = this.f2417;
            int i17 = this.f2379;
            if (i17 == -1) {
                i17 = (this.f2395 & FlexItem.MAX_SIZE) | 1140850688;
            }
            textPaint.setColor(((Integer) this.f2428.mo3847(f12, Integer.valueOf(i17), Integer.valueOf(this.f2398))).intValue());
            float measureText2 = textPaint.measureText(this.f2407.toString());
            int width4 = ((getGravity() & 5) == 5 || m3287(getContext())) ? (int) (scrollX2 - measureText2) : (getGravity() & 3) == 3 ? scrollX : ((int) (((((getWidth() - getInnerPaddingLeft()) - getInnerPaddingRight()) - measureText2) / 2.0f) + getInnerPaddingLeft())) + scrollX;
            int scrollY = (int) ((((this.f2399 + this.f2378) + r10) - (this.f2401 * (this.f2392 ? 1.0f : this.f2418))) + getScrollY());
            textPaint.setAlpha((int) (((this.f2417 * 0.74f) + 0.26f) * (this.f2392 ? 1.0f : this.f2418) * 255.0f * (this.f2379 == -1 ? Color.alpha(r11) / 256.0f : 1.0f)));
            canvas2.drawText(this.f2407.toString(), width4, scrollY, textPaint);
        }
        if (hasFocus() && this.f2389 && getScrollX() != 0) {
            paint.setColor((this.f2413 == null && this.f2410) ? this.f2398 : this.f2390);
            float f13 = height + this.f2402;
            if (m3287(getContext())) {
                scrollX = scrollX2;
            }
            int i18 = m3287(getContext()) ? -1 : 1;
            int i19 = this.f2386;
            float f14 = ((i18 * i19) / 2) + scrollX;
            float f15 = i19 / 2;
            canvas2.drawCircle(f14, f13 + f15, f15, paint);
            int i20 = this.f2386;
            float f16 = (((i18 * i20) * 5) / 2) + scrollX;
            float f17 = i20 / 2;
            canvas2.drawCircle(f16, f13 + f17, f17, paint);
            int i21 = this.f2386;
            float f18 = (((i18 * i21) * 9) / 2) + scrollX;
            float f19 = i21 / 2;
            canvas2.drawCircle(f18, f13 + f19, f19, paint);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            m3304(getContext());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
    
        if (r4.f2426 == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
    
        if (r0 != false) goto L97;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f2389 && getScrollX() > 0 && motionEvent.getAction() == 0 && motionEvent.getX() < m3301(20) && motionEvent.getY() > (getHeight() - this.f2382) - this.f2400 && motionEvent.getY() < getHeight() - this.f2400) {
            setSelection(0);
            return false;
        }
        if (hasFocus() && this.f2438) {
            int action = motionEvent.getAction();
            if (action == 0) {
                if (m3296(motionEvent)) {
                    this.f2426 = true;
                    this.f2427 = true;
                    return true;
                }
                if (this.f2427) {
                    this.f2427 = false;
                }
            } else if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.f2426 = false;
                        this.f2427 = false;
                    }
                }
                if (this.f2427 && !m3296(motionEvent)) {
                    this.f2427 = false;
                }
            } else {
                if (this.f2427) {
                    if (!TextUtils.isEmpty(getText())) {
                        setText((CharSequence) null);
                    }
                    this.f2427 = false;
                }
                boolean z = this.f2426;
                this.f2426 = false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentTypeface(Typeface typeface) {
        this.f2409 = typeface;
        this.f2421.setTypeface(typeface);
        postInvalidate();
    }

    public void setAutoValidate(boolean z) {
        this.f2412 = z;
    }

    public void setBaseColor(int i2) {
        if (this.f2395 != i2) {
            this.f2395 = i2;
        }
        m3293(true);
        postInvalidate();
    }

    public void setBottomTextSize(int i2) {
        this.f2380 = i2;
        m3292(getContext());
    }

    public void setCurrentBottomLines(float f) {
        this.f2420 = f;
        m3292(getContext());
    }

    @Override // android.widget.TextView
    public void setError(CharSequence charSequence) {
        this.f2413 = charSequence == null ? null : charSequence.toString();
        if (m3304(getContext())) {
            postInvalidate();
        }
    }

    public void setErrorColor(int i2) {
        this.f2390 = i2;
        postInvalidate();
    }

    public void setFloatingLabel(int i2) {
        setFloatingLabelInternal(i2);
        m3292(getContext());
    }

    public void setFloatingLabelAlwaysShown(boolean z) {
        this.f2392 = z;
        invalidate();
    }

    public void setFloatingLabelAnimating(boolean z) {
        this.f2405 = z;
    }

    public void setFloatingLabelFraction(float f) {
        this.f2418 = f;
        invalidate();
    }

    public void setFloatingLabelPadding(int i2) {
        this.f2401 = i2;
        postInvalidate();
    }

    public void setFloatingLabelText(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getHint();
        }
        this.f2407 = charSequence;
        postInvalidate();
    }

    public void setFloatingLabelTextColor(int i2) {
        this.f2379 = i2;
        postInvalidate();
    }

    public void setFloatingLabelTextSize(int i2) {
        this.f2378 = i2;
        m3292(getContext());
    }

    public void setFocusFraction(float f) {
        this.f2417 = f;
        invalidate();
    }

    public void setHelperText(CharSequence charSequence) {
        this.f2414 = charSequence == null ? null : charSequence.toString();
        if (m3304(getContext())) {
            postInvalidate();
        }
    }

    public void setHelperTextAlwaysShown(boolean z) {
        this.f2393 = z;
        invalidate();
    }

    public void setHelperTextColor(int i2) {
        this.f2415 = i2;
        postInvalidate();
    }

    public void setHideUnderline(boolean z) {
        this.f2408 = z;
        m3292(getContext());
        postInvalidate();
    }

    public void setIconLeft(int i2) {
        this.f2403 = m3298(getContext(), i2);
        m3292(getContext());
    }

    public void setIconLeft(Bitmap bitmap) {
        this.f2403 = m3302(bitmap);
        m3292(getContext());
    }

    public void setIconLeft(Drawable drawable) {
        this.f2403 = m3303(drawable);
        m3292(getContext());
    }

    public void setIconRight(int i2) {
        this.f2404 = m3298(getContext(), i2);
        m3292(getContext());
    }

    public void setIconRight(Bitmap bitmap) {
        this.f2404 = m3302(bitmap);
        m3292(getContext());
    }

    public void setIconRight(Drawable drawable) {
        this.f2404 = m3303(drawable);
        m3292(getContext());
    }

    public void setLengthChecker(ic1 ic1Var) {
    }

    public void setMaxCharacters(int i2) {
        this.f2388 = i2;
        m3295();
        m3292(getContext());
        postInvalidate();
    }

    public void setMetHintTextColor(int i2) {
        this.f2431 = ColorStateList.valueOf(i2);
        m3290();
    }

    public void setMetHintTextColor(ColorStateList colorStateList) {
        this.f2431 = colorStateList;
        m3290();
    }

    public void setMetTextColor(int i2) {
        this.f2430 = ColorStateList.valueOf(i2);
        m3291(false);
    }

    public void setMetTextColor(ColorStateList colorStateList) {
        this.f2430 = colorStateList;
        m3291(false);
    }

    public void setMinBottomTextLines(int i2) {
        this.f2385 = i2;
        m3295();
        m3292(getContext());
        postInvalidate();
    }

    public void setMinCharacters(int i2) {
        this.f2391 = i2;
        m3295();
        m3292(getContext());
        postInvalidate();
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        if (this.f2440 == null) {
            super.setOnFocusChangeListener(onFocusChangeListener);
        } else {
            this.f2439 = onFocusChangeListener;
        }
    }

    public void setPrimaryColor(int i2) {
        this.f2398 = i2;
        postInvalidate();
    }

    public void setShowClearButton(boolean z) {
        this.f2438 = z;
        m3297(getContext());
    }

    public void setSingleLineEllipsis(boolean z) {
        this.f2389 = z;
        m3295();
        m3292(getContext());
        postInvalidate();
    }

    public void setUnderlineColor(int i2) {
        if (this.f2411 != i2) {
            this.f2411 = i2;
            postInvalidate();
        }
    }

    public void setValidateOnFocusLost(boolean z) {
    }

    /* renamed from: ۥۡ۬ۗ */
    public final void m3290() {
        ColorStateList colorStateList = this.f2431;
        if (colorStateList == null) {
            setHintTextColor((this.f2395 & FlexItem.MAX_SIZE) | 1140850688);
        } else {
            setHintTextColor(colorStateList);
        }
    }

    /* renamed from: ۦۖۖ */
    public final void m3291(boolean z) {
        ColorStateList colorStateList = this.f2430;
        if (colorStateList != null && !z) {
            setTextColor(colorStateList);
            return;
        }
        int[][] iArr = {new int[]{R.attr.state_enabled}, MultiAutoCompleteTextView.EMPTY_STATE_SET};
        int i2 = this.f2395 & FlexItem.MAX_SIZE;
        ColorStateList colorStateList2 = new ColorStateList(iArr, new int[]{(-553648128) | i2, i2 | 1140850688});
        this.f2430 = colorStateList2;
        setTextColor(colorStateList2);
    }

    /* renamed from: ۦۖۘ */
    public final void m3292(Context context) {
        this.f2381 = this.f2396 ? this.f2378 + this.f2401 : this.f2401;
        float f = this.f2380;
        TextPaint textPaint = this.f2421;
        textPaint.setTextSize(f);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        int i2 = (int) ((fontMetrics.descent - fontMetrics.ascent) * this.f2420);
        boolean z = this.f2408;
        int i3 = this.f2402;
        if (!z) {
            i3 <<= 1;
        }
        this.f2382 = i2 + i3;
        this.f2384 = this.f2403 == null ? 0 : this.f2432 + this.f2436;
        this.f2383 = this.f2404 != null ? this.f2436 + this.f2432 : 0;
        m3297(context);
    }

    /* renamed from: ۦۖۙ */
    public final void m3293(boolean z) {
        if (TextUtils.isEmpty(getText())) {
            m3290();
        } else {
            Editable text = getText();
            setText((CharSequence) null);
            m3290();
            setText(text);
            setSelection(text.length());
            this.f2418 = 1.0f;
            this.f2416 = true;
        }
        m3291(z);
    }

    /* renamed from: ۦۖۚ */
    public final void m3294(Context context, AttributeSet attributeSet) {
        int i2;
        this.f2434 = m3301(32);
        this.f2432 = m3301(48);
        this.f2435 = m3301(32);
        this.f2402 = context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.inner_components_spacing);
        this.f2386 = context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.bottom_ellipsis_height);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5862);
        this.f2430 = obtainStyledAttributes.getColorStateList(28);
        this.f2431 = obtainStyledAttributes.getColorStateList(29);
        this.f2395 = obtainStyledAttributes.getColor(2, -16777216);
        Integer m7863 = d43.m4567(context).m7863(null);
        if (m7863 != null) {
            this.f2395 = m7863.intValue();
        }
        TypedValue typedValue = new TypedValue();
        try {
            try {
                context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
                i2 = typedValue.data;
            } catch (Exception unused) {
                i2 = this.f2395;
            }
        } catch (Exception unused2) {
            int identifier = context.getResources().getIdentifier("colorPrimary", "attr", getContext().getPackageName());
            if (identifier == 0) {
                throw new RuntimeException("colorPrimary not found");
            }
            context.getTheme().resolveAttribute(identifier, typedValue, true);
            i2 = typedValue.data;
        }
        Integer m7855 = d43.m4567(context).m7855(null);
        this.f2398 = m7855 != null ? m7855.intValue() : m7863 != null ? m7863.intValue() : obtainStyledAttributes.getColor(26, i2);
        setFloatingLabelInternal(obtainStyledAttributes.getInt(7, 0));
        this.f2390 = obtainStyledAttributes.getColor(6, -1619666);
        this.f2391 = obtainStyledAttributes.getInt(25, 0);
        this.f2388 = obtainStyledAttributes.getInt(23, 0);
        this.f2389 = obtainStyledAttributes.getBoolean(27, false);
        this.f2414 = obtainStyledAttributes.getString(14);
        this.f2415 = obtainStyledAttributes.getColor(16, -1);
        this.f2385 = obtainStyledAttributes.getInt(24, 0);
        String string = obtainStyledAttributes.getString(0);
        if (string != null && !isInEditMode()) {
            Typeface createFromAsset = Typeface.createFromAsset(getContext().getAssets(), string);
            this.f2409 = createFromAsset;
            this.f2421.setTypeface(createFromAsset);
        }
        String string2 = obtainStyledAttributes.getString(30);
        if (string2 != null && !isInEditMode()) {
            setTypeface(Typeface.createFromAsset(getContext().getAssets(), string2));
        }
        String string3 = obtainStyledAttributes.getString(11);
        this.f2407 = string3;
        if (string3 == null) {
            this.f2407 = getHint();
        }
        this.f2401 = obtainStyledAttributes.getDimensionPixelSize(10, this.f2402);
        this.f2378 = obtainStyledAttributes.getDimensionPixelSize(13, context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.floating_label_text_size));
        this.f2379 = obtainStyledAttributes.getColor(12, -1);
        this.f2405 = obtainStyledAttributes.getBoolean(9, true);
        this.f2380 = obtainStyledAttributes.getDimensionPixelSize(3, context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.bottom_text_size));
        this.f2408 = obtainStyledAttributes.getBoolean(17, false);
        this.f2411 = obtainStyledAttributes.getColor(31, 0);
        this.f2412 = obtainStyledAttributes.getBoolean(1, false);
        this.f2403 = m3298(context, obtainStyledAttributes.getResourceId(19, -1));
        this.f2404 = m3298(context, obtainStyledAttributes.getResourceId(22, -1));
        this.f2438 = obtainStyledAttributes.getBoolean(5, false);
        this.f2437 = m3298(context, com.turbr00t.idm.R.drawable.met_ic_clear);
        this.f2436 = obtainStyledAttributes.getDimensionPixelSize(20, m3301(16));
        this.f2392 = obtainStyledAttributes.getBoolean(8, false);
        this.f2393 = obtainStyledAttributes.getBoolean(15, false);
        obtainStyledAttributes.getBoolean(32, false);
        this.f2406 = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom});
        int dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(0, 0);
        this.f2397 = obtainStyledAttributes2.getDimensionPixelSize(1, dimensionPixelSize);
        this.f2399 = obtainStyledAttributes2.getDimensionPixelSize(2, dimensionPixelSize);
        this.O = obtainStyledAttributes2.getDimensionPixelSize(3, dimensionPixelSize);
        this.f2400 = obtainStyledAttributes2.getDimensionPixelSize(4, dimensionPixelSize);
        obtainStyledAttributes2.recycle();
        setBackground(null);
        if (this.f2389) {
            TransformationMethod transformationMethod = getTransformationMethod();
            setSingleLine();
            setTransformationMethod(transformationMethod);
        }
        m3295();
        m3292(context);
        m3293(false);
        addTextChangedListener(new vi1(this, 1));
        yr yrVar = new yr(this, 2);
        this.f2440 = yrVar;
        super.setOnFocusChangeListener(yrVar);
        addTextChangedListener(new vi1(this, 0));
        m3299();
    }

    /* renamed from: ۦۖۛ */
    public final void m3295() {
        int i2 = 1;
        boolean z = this.f2391 > 0 || this.f2388 > 0 || this.f2389 || this.f2413 != null || this.f2414 != null;
        int i3 = this.f2385;
        if (i3 > 0) {
            i2 = i3;
        } else if (!z) {
            i2 = 0;
        }
        this.f2387 = i2;
        this.f2420 = i2;
    }

    /* renamed from: ۦۖ۟ */
    public final boolean m3296(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int scrollX = getScrollX() + (this.f2403 == null ? 0 : this.f2432 + this.f2436);
        int scrollX2 = getScrollX() + (this.f2404 == null ? getWidth() : (getWidth() - this.f2432) - this.f2436);
        if (!m3287(getContext())) {
            scrollX = scrollX2 - this.f2432;
        }
        int height = ((getHeight() + getScrollY()) - getPaddingBottom()) + this.f2402;
        int i2 = this.f2435;
        int i3 = height - i2;
        return x >= ((float) scrollX) && x < ((float) (scrollX + this.f2432)) && y >= ((float) i3) && y < ((float) (i3 + i2));
    }

    /* renamed from: ۦۖ۠ */
    public final void m3297(Context context) {
        int buttonsCount = this.f2432 * getButtonsCount();
        int i2 = 0;
        if (!m3287(context)) {
            i2 = buttonsCount;
            buttonsCount = 0;
        }
        super.setPadding(this.f2397 + this.f2384 + buttonsCount, this.f2399 + this.f2381, this.O + this.f2383 + i2, this.f2400 + this.f2382);
    }

    /* renamed from: ۦۖۡ */
    public final Bitmap[] m3298(Context context, int i2) {
        if (i2 != -1) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeResource(context.getResources(), i2, options);
                int max = Math.max(options.outWidth, options.outHeight);
                int i3 = this.f2434;
                options.inSampleSize = max > i3 ? max / i3 : 1;
                options.inJustDecodeBounds = false;
                return m3302(BitmapFactory.decodeResource(context.getResources(), i2, options));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0025, code lost:
    
        if (r0 <= r2) goto L41;
     */
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3299() {
        boolean z;
        if ((this.f2433 || this.f2406) && (this.f2391 > 0 || this.f2388 > 0)) {
            Editable text = getText();
            z = false;
            int length = text == null ? 0 : text.length();
            if (length >= this.f2391) {
                int i2 = this.f2388;
                if (i2 > 0) {
                }
            }
            this.f2410 = z;
        }
        z = true;
        this.f2410 = z;
    }

    /* renamed from: ۦۖۤ */
    public final String m3300(Context context) {
        StringBuilder sb;
        int i2;
        int i3;
        if (this.f2391 > 0) {
            int i4 = this.f2388;
            boolean m3287 = m3287(context);
            if (i4 <= 0) {
                if (!m3287) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(getText().length());
                    sb2.append(" / ");
                    return vs1.m9731(sb2, this.f2391, "+");
                }
                sb = new StringBuilder("+");
            } else if (m3287) {
                sb = new StringBuilder();
                sb.append(this.f2388);
                sb.append("-");
            } else {
                sb = new StringBuilder();
                sb.append(getText().length());
                sb.append(" / ");
                sb.append(this.f2391);
                sb.append("-");
                i3 = this.f2388;
            }
            i2 = this.f2391;
            sb.append(i2);
            sb.append(" / ");
            i3 = getText().length();
        } else if (m3287(context)) {
            sb = new StringBuilder();
            i2 = this.f2388;
            sb.append(i2);
            sb.append(" / ");
            i3 = getText().length();
        } else {
            sb = new StringBuilder();
            sb.append(getText().length());
            sb.append(" / ");
            i3 = this.f2388;
        }
        sb.append(i3);
        return sb.toString();
    }

    /* renamed from: ۦۖۥ */
    public final int m3301(int i2) {
        return Math.round(TypedValue.applyDimension(1, i2, getContext().getResources().getDisplayMetrics()));
    }

    /* renamed from: ۦۖۦ */
    public final Bitmap[] m3302(Bitmap bitmap) {
        int i2;
        if (bitmap != null) {
            try {
                Bitmap[] bitmapArr = new Bitmap[4];
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int max = Math.max(width, height);
                int i3 = this.f2434;
                if (max != i3 && max > i3) {
                    float f = i3;
                    if (width > i3) {
                        i2 = (int) ((height / width) * f);
                    } else {
                        i3 = (int) ((width / height) * f);
                        i2 = i3;
                    }
                    bitmap = Bitmap.createScaledBitmap(bitmap, i3, i2, false);
                }
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                bitmapArr[0] = bitmap.copy(config, true);
                Canvas canvas = new Canvas(bitmapArr[0]);
                int i4 = this.f2395;
                int i5 = (b23.m3639(i4) ? -16777216 : -1979711488) | (i4 & FlexItem.MAX_SIZE);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                canvas.drawColor(i5, mode);
                bitmapArr[1] = bitmap.copy(config, true);
                new Canvas(bitmapArr[1]).drawColor(this.f2398, mode);
                bitmapArr[2] = bitmap.copy(config, true);
                Canvas canvas2 = new Canvas(bitmapArr[2]);
                int i6 = this.f2395;
                canvas2.drawColor((b23.m3639(i6) ? 1275068416 : 1107296256) | (16777215 & i6), mode);
                bitmapArr[3] = bitmap.copy(config, true);
                new Canvas(bitmapArr[3]).drawColor(this.f2390, mode);
                return bitmapArr;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۧ */
    public final Bitmap[] m3303(Drawable drawable) {
        if (drawable != null) {
            try {
                Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                int i2 = this.f2434;
                return m3302(Bitmap.createScaledBitmap(createBitmap, i2, i2, false));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖ۬ */
    public final boolean m3304(Context context) {
        int max;
        if (getWidth() == 0) {
            return false;
        }
        float f = this.f2380;
        TextPaint textPaint = this.f2421;
        textPaint.setTextSize(f);
        if (this.f2413 == null && this.f2414 == null) {
            max = this.f2387;
        } else {
            Layout.Alignment alignment = ((getGravity() & 5) == 5 || m3287(context)) ? Layout.Alignment.ALIGN_OPPOSITE : (getGravity() & 3) == 3 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
            String str = this.f2413;
            if (str == null) {
                str = this.f2414;
            }
            StaticLayout staticLayout = new StaticLayout(str, textPaint, (((getWidth() - (m3287(context) ? (this.f2391 > 0 || this.f2388 > 0) ? (int) textPaint.measureText(m3300(context)) : 0 : getBottomEllipsisWidth())) - (m3287(context) ? getBottomEllipsisWidth() : (this.f2391 > 0 || this.f2388 > 0) ? (int) textPaint.measureText(m3300(context)) : 0)) - getPaddingLeft()) - getPaddingRight(), alignment, 1.0f, 0.0f, true);
            this.f2424 = staticLayout;
            max = Math.max(staticLayout.getLineCount(), this.f2385);
        }
        float f2 = max;
        if (this.f2419 != f2) {
            yq1 yq1Var = this.f2423;
            if (yq1Var == null) {
                this.f2423 = yq1.m10175(this, "currentBottomLines", f2);
            } else {
                yq1Var.mo3347();
                this.f2423.mo6466(f2);
            }
            this.f2423.m6477(false);
        }
        this.f2419 = f2;
        return true;
    }
}
