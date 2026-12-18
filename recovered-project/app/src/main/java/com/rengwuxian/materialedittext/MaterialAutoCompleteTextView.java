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
import android.graphics.drawable.ColorDrawable;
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
import android.widget.AutoCompleteTextView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.google.android.flexbox.FlexItem;
import i.b23;
import i.d43;
import i.g02;
import i.ic1;
import i.jc1;
import i.o9;
import i.oh1;
import i.vs1;
import i.yq1;
import i.yr;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public static final /* synthetic */ int f2312 = 0;
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f2313;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f2314;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f2315;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f2316;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f2317;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f2318;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f2319;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public int f2320;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public int f2321;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public int f2322;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f2323;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public boolean f2324;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f2325;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f2326;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public boolean f2327;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public boolean f2328;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f2329;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f2330;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f2331;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f2332;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f2333;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f2334;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f2335;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f2336;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f2337;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public Bitmap[] f2338;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public Bitmap[] f2339;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public boolean f2340;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public boolean f2341;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public CharSequence f2342;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public boolean f2343;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public Typeface f2344;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public boolean f2345;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public int f2346;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public boolean f2347;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public String f2348;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public String f2349;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public int f2350;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public boolean f2351;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public float f2352;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public float f2353;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public float f2354;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public float f2355;

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public final TextPaint f2356;

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public yq1 f2357;

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public yq1 f2358;

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public StaticLayout f2359;

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public yq1 f2360;

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public boolean f2361;

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public boolean f2362;

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public final o9 f2363;

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public final Paint f2364;

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public ColorStateList f2365;

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public ColorStateList f2366;

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public int f2367;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public boolean f2368;

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public int f2369;

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public int f2370;

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public int f2371;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public Bitmap[] f2372;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public boolean f2373;

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public View.OnFocusChangeListener f2374;

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public int f2375;

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public yr f2376;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.o9] */
    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2350 = -1;
        this.f2363 = new Object();
        this.f2364 = new Paint(1);
        this.f2356 = new TextPaint(1);
        this.f2375 = 1;
        m3259(context, attributeSet);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, i.o9] */
    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2350 = -1;
        this.f2363 = new Object();
        this.f2364 = new Paint(1);
        this.f2356 = new TextPaint(1);
        this.f2375 = 1;
        m3259(context, attributeSet);
    }

    private int getBottomEllipsisWidth() {
        if (!this.f2324) {
            return 0;
        }
        return m3266(4) + (this.f2321 * 5);
    }

    private int getButtonsCount() {
        return this.f2373 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yq1 getLabelAnimator() {
        yq1 yq1Var = this.f2360;
        if (yq1Var == null) {
            yq1Var = yq1.m10175(this, "floatingLabelFraction", 0.0f, 1.0f);
            this.f2360 = yq1Var;
        }
        yq1Var.m10176(this.f2340 ? 300L : 0L);
        return this.f2360;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yq1 getLabelFocusAnimator() {
        yq1 yq1Var = this.f2357;
        if (yq1Var != null) {
            return yq1Var;
        }
        yq1 m10175 = yq1.m10175(this, "focusFraction", 0.0f, 1.0f);
        this.f2357 = m10175;
        return m10175;
    }

    private void setFloatingLabelInternal(int i2) {
        if (i2 == 1) {
            this.f2331 = true;
        } else {
            if (i2 == 2) {
                this.f2331 = true;
                this.f2329 = true;
                return;
            }
            this.f2331 = false;
        }
        this.f2329 = false;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static boolean m3252(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    @Override // android.widget.AutoCompleteTextView
    public boolean enoughToFilter() {
        return getText().length() >= this.f2375;
    }

    public Typeface getAccentTypeface() {
        return this.f2344;
    }

    public int getBottomTextSize() {
        return this.f2315;
    }

    public float getCurrentBottomLines() {
        return this.f2355;
    }

    @Override // android.widget.TextView
    public CharSequence getError() {
        return this.f2348;
    }

    public int getErrorColor() {
        return this.f2325;
    }

    public float getFloatingLabelFraction() {
        return this.f2353;
    }

    public int getFloatingLabelPadding() {
        return this.f2336;
    }

    public CharSequence getFloatingLabelText() {
        return this.f2342;
    }

    public int getFloatingLabelTextColor() {
        return this.f2314;
    }

    public int getFloatingLabelTextSize() {
        return this.f2313;
    }

    public float getFocusFraction() {
        return this.f2352;
    }

    public String getHelperText() {
        return this.f2349;
    }

    public int getHelperTextColor() {
        return this.f2350;
    }

    public int getInnerPaddingBottom() {
        return this.f2335;
    }

    public int getInnerPaddingLeft() {
        return this.f2332;
    }

    public int getInnerPaddingRight() {
        return this.O;
    }

    public int getInnerPaddingTop() {
        return this.f2334;
    }

    public int getMaxCharacters() {
        return this.f2323;
    }

    public int getMinBottomTextLines() {
        return this.f2320;
    }

    public int getMinCharacters() {
        return this.f2326;
    }

    public int getUnderlineColor() {
        return this.f2346;
    }

    public List<jc1> getValidators() {
        return null;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2368) {
            return;
        }
        this.f2368 = true;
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
        int scrollX = getScrollX() + (this.f2338 == null ? 0 : this.f2367 + this.f2371);
        int scrollX2 = getScrollX() + (this.f2339 == null ? getWidth() : (getWidth() - this.f2367) - this.f2371);
        int height = (getHeight() + getScrollY()) - getPaddingBottom();
        Paint paint = this.f2364;
        paint.setAlpha(255);
        Bitmap[] bitmapArr = this.f2338;
        if (bitmapArr != null) {
            Bitmap bitmap = bitmapArr[(this.f2348 == null && this.f2345) ? !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0 : (char) 3];
            int i5 = scrollX - this.f2371;
            int i6 = this.f2367;
            int width = ((i6 - bitmap.getWidth()) / 2) + (i5 - i6);
            int i7 = this.f2337 + height;
            int i8 = this.f2370;
            canvas2.drawBitmap(bitmap, width, ((i8 - bitmap.getHeight()) / 2) + (i7 - i8), paint);
        }
        Bitmap[] bitmapArr2 = this.f2339;
        if (bitmapArr2 != null) {
            Bitmap bitmap2 = bitmapArr2[(this.f2348 == null && this.f2345) ? !isEnabled() ? (char) 2 : hasFocus() ? (char) 1 : (char) 0 : (char) 3];
            int width2 = ((this.f2367 - bitmap2.getWidth()) / 2) + this.f2371 + scrollX2;
            int i9 = this.f2337 + height;
            int i10 = this.f2370;
            canvas2.drawBitmap(bitmap2, width2, ((i10 - bitmap2.getHeight()) / 2) + (i9 - i10), paint);
        }
        if (hasFocus() && this.f2373 && !TextUtils.isEmpty(getText())) {
            paint.setAlpha(255);
            int i11 = m3252(getContext()) ? scrollX : scrollX2 - this.f2367;
            Bitmap bitmap3 = this.f2372[0];
            int width3 = ((this.f2367 - bitmap3.getWidth()) / 2) + i11;
            int i12 = this.f2337 + height;
            int i13 = this.f2370;
            canvas2.drawBitmap(bitmap3, width3, ((i13 - bitmap3.getHeight()) / 2) + (i12 - i13), paint);
        }
        if (!this.f2343) {
            int i14 = height + this.f2337;
            if (this.f2348 != null || !this.f2345) {
                i3 = this.f2325;
            } else if (!isEnabled()) {
                int i15 = this.f2346;
                if (i15 == 0) {
                    i15 = (this.f2330 & FlexItem.MAX_SIZE) | 1140850688;
                }
                paint.setColor(i15);
                float m3266 = m3266(1);
                float f4 = 0.0f;
                while (f4 < getWidth()) {
                    float f5 = scrollX + f4;
                    float f6 = m3266;
                    canvas2.drawRect(f5, i14, f5 + f6, m3266(1) + i14, paint);
                    f4 = (f6 * 3.0f) + f4;
                    canvas2 = canvas;
                    m3266 = f6;
                }
                canvas2 = canvas;
                height = i14;
            } else if (hasFocus()) {
                i3 = this.f2333;
            } else {
                int i16 = this.f2346;
                if (i16 == 0) {
                    i16 = (this.f2330 & FlexItem.MAX_SIZE) | 503316480;
                }
                paint.setColor(i16);
                f3 = scrollX;
                f2 = i14;
                f = scrollX2;
                i4 = m3266(1);
                canvas2 = canvas;
                canvas2.drawRect(f3, f2, f, i4 + i14, paint);
                height = i14;
            }
            paint.setColor(i3);
            f3 = scrollX;
            f2 = i14;
            f = scrollX2;
            i4 = m3266(2);
            canvas2 = canvas;
            canvas2.drawRect(f3, f2, f, i4 + i14, paint);
            height = i14;
        }
        float f7 = this.f2315;
        TextPaint textPaint = this.f2356;
        textPaint.setTextSize(f7);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float f8 = fontMetrics.ascent;
        float f9 = fontMetrics.descent;
        float f10 = (-f8) - f9;
        float f11 = this.f2315 + f8 + f9;
        if ((hasFocus() && (this.f2326 > 0 || this.f2323 > 0)) || !this.f2345) {
            textPaint.setColor(this.f2345 ? (this.f2330 & FlexItem.MAX_SIZE) | 1140850688 : this.f2325);
            String m3265 = m3265(getContext());
            canvas2.drawText(m3265, m3252(getContext()) ? scrollX : scrollX2 - textPaint.measureText(m3265), this.f2337 + height + f10, textPaint);
        }
        if (this.f2359 != null && (this.f2348 != null || ((this.f2328 || hasFocus()) && !TextUtils.isEmpty(this.f2349)))) {
            if (this.f2348 != null) {
                i2 = this.f2325;
            } else {
                i2 = this.f2350;
                if (i2 == -1) {
                    i2 = (this.f2330 & FlexItem.MAX_SIZE) | 1140850688;
                }
            }
            textPaint.setColor(i2);
            canvas2.save();
            if (m3252(getContext())) {
                measureText = scrollX2 - this.f2359.getWidth();
            } else {
                Context context = getContext();
                measureText = (m3252(context) ? (this.f2326 > 0 || this.f2323 > 0) ? (int) textPaint.measureText(m3265(context)) : 0 : getBottomEllipsisWidth()) + scrollX;
            }
            canvas2.translate(measureText, (this.f2337 + height) - f11);
            this.f2359.draw(canvas2);
            canvas2.restore();
        }
        if (this.f2331 && !TextUtils.isEmpty(this.f2342)) {
            textPaint.setTextSize(this.f2313);
            float f12 = this.f2352;
            int i17 = this.f2314;
            if (i17 == -1) {
                i17 = (this.f2330 & FlexItem.MAX_SIZE) | 1140850688;
            }
            textPaint.setColor(((Integer) this.f2363.mo3847(f12, Integer.valueOf(i17), Integer.valueOf(this.f2333))).intValue());
            float measureText2 = textPaint.measureText(this.f2342.toString());
            int width4 = ((getGravity() & 5) == 5 || m3252(getContext())) ? (int) (scrollX2 - measureText2) : (getGravity() & 3) == 3 ? scrollX : ((int) (((((getWidth() - getInnerPaddingLeft()) - getInnerPaddingRight()) - measureText2) / 2.0f) + getInnerPaddingLeft())) + scrollX;
            int scrollY = (int) ((((this.f2334 + this.f2313) + r10) - (this.f2336 * (this.f2327 ? 1.0f : this.f2353))) + getScrollY());
            textPaint.setAlpha((int) (((this.f2352 * 0.74f) + 0.26f) * (this.f2327 ? 1.0f : this.f2353) * 255.0f * (this.f2314 == -1 ? Color.alpha(r11) / 256.0f : 1.0f)));
            canvas2.drawText(this.f2342.toString(), width4, scrollY, textPaint);
        }
        if (hasFocus() && this.f2324 && getScrollX() != 0) {
            paint.setColor((this.f2348 == null && this.f2345) ? this.f2333 : this.f2325);
            float f13 = height + this.f2337;
            if (m3252(getContext())) {
                scrollX = scrollX2;
            }
            int i18 = m3252(getContext()) ? -1 : 1;
            int i19 = this.f2321;
            float f14 = ((i18 * i19) / 2) + scrollX;
            float f15 = i19 / 2;
            canvas2.drawCircle(f14, f13 + f15, f15, paint);
            int i20 = this.f2321;
            float f16 = (((i18 * i20) * 5) / 2) + scrollX;
            float f17 = i20 / 2;
            canvas2.drawCircle(f16, f13 + f17, f17, paint);
            int i21 = this.f2321;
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
            m3269(getContext());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
    
        if (r4.f2361 == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
    
        if (r0 != false) goto L46;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f2324 && getScrollX() > 0 && motionEvent.getAction() == 0 && motionEvent.getX() < m3266(20) && motionEvent.getY() > (getHeight() - this.f2317) - this.f2335 && motionEvent.getY() < getHeight() - this.f2335) {
            setSelection(0);
            return false;
        }
        if (hasFocus() && this.f2373) {
            int action = motionEvent.getAction();
            if (action == 0) {
                if (m3261(motionEvent)) {
                    this.f2361 = true;
                    this.f2362 = true;
                    return true;
                }
                if (this.f2362) {
                    this.f2362 = false;
                }
            } else if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.f2361 = false;
                        this.f2362 = false;
                    }
                }
                if (this.f2362 && !m3261(motionEvent)) {
                    this.f2362 = false;
                }
            } else {
                if (this.f2362) {
                    if (!TextUtils.isEmpty(getText())) {
                        setText((CharSequence) null);
                    }
                    this.f2362 = false;
                }
                boolean z = this.f2361;
                this.f2361 = false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentTypeface(Typeface typeface) {
        this.f2344 = typeface;
        this.f2356.setTypeface(typeface);
        postInvalidate();
    }

    public void setAutoValidate(boolean z) {
        this.f2347 = z;
    }

    public void setBaseColor(int i2) {
        if (this.f2330 != i2) {
            this.f2330 = i2;
        }
        m3258(true);
        postInvalidate();
    }

    public void setBottomTextSize(int i2) {
        this.f2315 = i2;
        m3257(getContext());
    }

    public void setCurrentBottomLines(float f) {
        this.f2355 = f;
        m3257(getContext());
    }

    @Override // android.widget.TextView
    public void setError(CharSequence charSequence) {
        this.f2348 = charSequence == null ? null : charSequence.toString();
        if (m3269(getContext())) {
            postInvalidate();
        }
    }

    public void setErrorColor(int i2) {
        this.f2325 = i2;
        postInvalidate();
    }

    public void setFloatingLabel(int i2) {
        setFloatingLabelInternal(i2);
        m3257(getContext());
    }

    public void setFloatingLabelAlwaysShown(boolean z) {
        this.f2327 = z;
        invalidate();
    }

    public void setFloatingLabelAnimating(boolean z) {
        this.f2340 = z;
    }

    public void setFloatingLabelFraction(float f) {
        this.f2353 = f;
        invalidate();
    }

    public void setFloatingLabelPadding(int i2) {
        this.f2336 = i2;
        postInvalidate();
    }

    public void setFloatingLabelText(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getHint();
        }
        this.f2342 = charSequence;
        postInvalidate();
    }

    public void setFloatingLabelTextColor(int i2) {
        this.f2314 = i2;
        postInvalidate();
    }

    public void setFloatingLabelTextSize(int i2) {
        this.f2313 = i2;
        m3257(getContext());
    }

    public void setFocusFraction(float f) {
        this.f2352 = f;
        invalidate();
    }

    public void setHelperText(CharSequence charSequence) {
        this.f2349 = charSequence == null ? null : charSequence.toString();
        if (m3269(getContext())) {
            postInvalidate();
        }
    }

    public void setHelperTextAlwaysShown(boolean z) {
        this.f2328 = z;
        invalidate();
    }

    public void setHelperTextColor(int i2) {
        this.f2350 = i2;
        postInvalidate();
    }

    public void setHideUnderline(boolean z) {
        this.f2343 = z;
        m3257(getContext());
        postInvalidate();
    }

    public void setIconLeft(int i2) {
        this.f2338 = m3263(getContext(), i2);
        m3257(getContext());
    }

    public void setIconLeft(Bitmap bitmap) {
        this.f2338 = m3267(bitmap);
        m3257(getContext());
    }

    public void setIconLeft(Drawable drawable) {
        this.f2338 = m3268(drawable);
        m3257(getContext());
    }

    public void setIconRight(int i2) {
        this.f2339 = m3263(getContext(), i2);
        m3257(getContext());
    }

    public void setIconRight(Bitmap bitmap) {
        this.f2339 = m3267(bitmap);
        m3257(getContext());
    }

    public void setIconRight(Drawable drawable) {
        this.f2339 = m3268(drawable);
        m3257(getContext());
    }

    public void setLengthChecker(ic1 ic1Var) {
    }

    public void setMaxCharacters(int i2) {
        this.f2323 = i2;
        m3260();
        m3257(getContext());
        postInvalidate();
    }

    public void setMetHintTextColor(int i2) {
        this.f2366 = ColorStateList.valueOf(i2);
        m3255();
    }

    public void setMetHintTextColor(ColorStateList colorStateList) {
        this.f2366 = colorStateList;
        m3255();
    }

    public void setMetTextColor(int i2) {
        this.f2365 = ColorStateList.valueOf(i2);
        m3256(false);
    }

    public void setMetTextColor(ColorStateList colorStateList) {
        this.f2365 = colorStateList;
        m3256(false);
    }

    public void setMinBottomTextLines(int i2) {
        this.f2320 = i2;
        m3260();
        m3257(getContext());
        postInvalidate();
    }

    public void setMinCharacters(int i2) {
        this.f2326 = i2;
        m3260();
        m3257(getContext());
        postInvalidate();
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        if (this.f2376 == null) {
            super.setOnFocusChangeListener(onFocusChangeListener);
        } else {
            this.f2374 = onFocusChangeListener;
        }
    }

    public void setPrimaryColor(int i2) {
        this.f2333 = i2;
        postInvalidate();
    }

    public void setShowClearButton(boolean z) {
        this.f2373 = z;
        m3262(getContext());
    }

    public void setSingleLineEllipsis(boolean z) {
        this.f2324 = z;
        m3260();
        m3257(getContext());
        postInvalidate();
    }

    @Override // android.widget.AutoCompleteTextView
    public void setThreshold(int i2) {
        this.f2375 = i2;
        super.setThreshold(i2);
    }

    public void setUnderlineColor(int i2) {
        if (this.f2346 != i2) {
            this.f2346 = i2;
            postInvalidate();
        }
    }

    public void setValidateOnFocusLost(boolean z) {
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m3255() {
        ColorStateList colorStateList = this.f2366;
        if (colorStateList == null) {
            setHintTextColor((this.f2330 & FlexItem.MAX_SIZE) | 1140850688);
        } else {
            setHintTextColor(colorStateList);
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m3256(boolean z) {
        ColorStateList colorStateList = this.f2365;
        if (colorStateList != null && !z) {
            setTextColor(colorStateList);
            return;
        }
        int[][] iArr = {new int[]{R.attr.state_enabled}, AutoCompleteTextView.EMPTY_STATE_SET};
        int i2 = this.f2330 & FlexItem.MAX_SIZE;
        ColorStateList colorStateList2 = new ColorStateList(iArr, new int[]{(-553648128) | i2, i2 | 1140850688});
        this.f2365 = colorStateList2;
        setTextColor(colorStateList2);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m3257(Context context) {
        this.f2316 = this.f2331 ? this.f2313 + this.f2336 : this.f2336;
        float f = this.f2315;
        TextPaint textPaint = this.f2356;
        textPaint.setTextSize(f);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        int i2 = (int) ((fontMetrics.descent - fontMetrics.ascent) * this.f2355);
        boolean z = this.f2343;
        int i3 = this.f2337;
        if (!z) {
            i3 <<= 1;
        }
        this.f2317 = i2 + i3;
        this.f2319 = this.f2338 == null ? 0 : this.f2367 + this.f2371;
        this.f2318 = this.f2339 != null ? this.f2371 + this.f2367 : 0;
        m3262(context);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m3258(boolean z) {
        if (TextUtils.isEmpty(getText())) {
            m3255();
        } else {
            Editable text = getText();
            setText((CharSequence) null);
            m3255();
            setText(text);
            setSelection(text.length());
            this.f2353 = 1.0f;
            this.f2351 = true;
        }
        m3256(z);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m3259(Context context, AttributeSet attributeSet) {
        int i2;
        this.f2369 = m3266(32);
        this.f2367 = m3266(48);
        this.f2370 = m3266(32);
        this.f2337 = context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.inner_components_spacing);
        this.f2321 = context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.bottom_ellipsis_height);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5862);
        this.f2365 = obtainStyledAttributes.getColorStateList(28);
        this.f2366 = obtainStyledAttributes.getColorStateList(29);
        this.f2330 = obtainStyledAttributes.getColor(2, -16777216);
        Integer m7863 = d43.m4567(context).m7863(null);
        if (m7863 != null) {
            this.f2330 = m7863.intValue();
        }
        TypedValue typedValue = new TypedValue();
        int i3 = 1;
        try {
            try {
                context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
                i2 = typedValue.data;
            } catch (Exception unused) {
                i2 = this.f2330;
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
        this.f2333 = m7855 != null ? m7855.intValue() : m7863 != null ? m7863.intValue() : obtainStyledAttributes.getColor(26, i2);
        Integer m7860 = d43.m4567(context).m7860(null);
        if (m7860 != null) {
            setDropDownBackgroundDrawable(new ColorDrawable((-16777216) | m7860.intValue()));
        }
        int i4 = 0;
        setFloatingLabelInternal(obtainStyledAttributes.getInt(7, 0));
        this.f2325 = obtainStyledAttributes.getColor(6, -1619666);
        this.f2326 = obtainStyledAttributes.getInt(25, 0);
        this.f2323 = obtainStyledAttributes.getInt(23, 0);
        this.f2324 = obtainStyledAttributes.getBoolean(27, false);
        this.f2349 = obtainStyledAttributes.getString(14);
        this.f2350 = obtainStyledAttributes.getColor(16, -1);
        this.f2320 = obtainStyledAttributes.getInt(24, 0);
        String string = obtainStyledAttributes.getString(0);
        if (string != null && !isInEditMode()) {
            Typeface createFromAsset = Typeface.createFromAsset(getContext().getAssets(), string);
            this.f2344 = createFromAsset;
            this.f2356.setTypeface(createFromAsset);
        }
        String string2 = obtainStyledAttributes.getString(30);
        if (string2 != null && !isInEditMode()) {
            setTypeface(Typeface.createFromAsset(getContext().getAssets(), string2));
        }
        String string3 = obtainStyledAttributes.getString(11);
        this.f2342 = string3;
        if (string3 == null) {
            this.f2342 = getHint();
        }
        this.f2336 = obtainStyledAttributes.getDimensionPixelSize(10, this.f2337);
        this.f2313 = obtainStyledAttributes.getDimensionPixelSize(13, context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.floating_label_text_size));
        this.f2314 = obtainStyledAttributes.getColor(12, -1);
        this.f2340 = obtainStyledAttributes.getBoolean(9, true);
        this.f2315 = obtainStyledAttributes.getDimensionPixelSize(3, context.getResources().getDimensionPixelSize(com.turbr00t.idm.R.dimen.bottom_text_size));
        this.f2343 = obtainStyledAttributes.getBoolean(17, false);
        this.f2346 = obtainStyledAttributes.getColor(31, 0);
        this.f2347 = obtainStyledAttributes.getBoolean(1, false);
        this.f2338 = m3263(context, obtainStyledAttributes.getResourceId(19, -1));
        this.f2339 = m3263(context, obtainStyledAttributes.getResourceId(22, -1));
        this.f2373 = obtainStyledAttributes.getBoolean(5, false);
        this.f2372 = m3263(context, com.turbr00t.idm.R.drawable.met_ic_clear);
        this.f2371 = obtainStyledAttributes.getDimensionPixelSize(20, m3266(16));
        this.f2327 = obtainStyledAttributes.getBoolean(8, false);
        this.f2328 = obtainStyledAttributes.getBoolean(15, false);
        obtainStyledAttributes.getBoolean(32, false);
        this.f2341 = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom});
        int dimensionPixelSize = obtainStyledAttributes2.getDimensionPixelSize(0, 0);
        this.f2332 = obtainStyledAttributes2.getDimensionPixelSize(1, dimensionPixelSize);
        this.f2334 = obtainStyledAttributes2.getDimensionPixelSize(2, dimensionPixelSize);
        this.O = obtainStyledAttributes2.getDimensionPixelSize(3, dimensionPixelSize);
        this.f2335 = obtainStyledAttributes2.getDimensionPixelSize(4, dimensionPixelSize);
        obtainStyledAttributes2.recycle();
        setBackground(null);
        if (this.f2324) {
            TransformationMethod transformationMethod = getTransformationMethod();
            setSingleLine();
            setTransformationMethod(transformationMethod);
        }
        m3260();
        m3257(context);
        m3258(false);
        addTextChangedListener(new oh1(this, i3));
        yr yrVar = new yr(this, i3);
        this.f2376 = yrVar;
        super.setOnFocusChangeListener(yrVar);
        addTextChangedListener(new oh1(this, i4));
        m3264();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m3260() {
        int i2 = 1;
        boolean z = this.f2326 > 0 || this.f2323 > 0 || this.f2324 || this.f2348 != null || this.f2349 != null;
        int i3 = this.f2320;
        if (i3 > 0) {
            i2 = i3;
        } else if (!z) {
            i2 = 0;
        }
        this.f2322 = i2;
        this.f2355 = i2;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m3261(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int scrollX = getScrollX() + (this.f2338 == null ? 0 : this.f2367 + this.f2371);
        int scrollX2 = getScrollX() + (this.f2339 == null ? getWidth() : (getWidth() - this.f2367) - this.f2371);
        if (!m3252(getContext())) {
            scrollX = scrollX2 - this.f2367;
        }
        int height = ((getHeight() + getScrollY()) - getPaddingBottom()) + this.f2337;
        int i2 = this.f2370;
        int i3 = height - i2;
        return x >= ((float) scrollX) && x < ((float) (scrollX + this.f2367)) && y >= ((float) i3) && y < ((float) (i3 + i2));
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m3262(Context context) {
        int buttonsCount = this.f2367 * getButtonsCount();
        int i2 = 0;
        if (!m3252(context)) {
            i2 = buttonsCount;
            buttonsCount = 0;
        }
        super.setPadding(this.f2332 + this.f2319 + buttonsCount, this.f2334 + this.f2316, this.O + this.f2318 + i2, this.f2335 + this.f2317);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Bitmap[] m3263(Context context, int i2) {
        if (i2 != -1) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeResource(context.getResources(), i2, options);
                int max = Math.max(options.outWidth, options.outHeight);
                int i3 = this.f2369;
                options.inSampleSize = max > i3 ? max / i3 : 1;
                options.inJustDecodeBounds = false;
                return m3267(BitmapFactory.decodeResource(context.getResources(), i2, options));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0025, code lost:
    
        if (r0 <= r2) goto L19;
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3264() {
        boolean z;
        if ((this.f2368 || this.f2341) && (this.f2326 > 0 || this.f2323 > 0)) {
            Editable text = getText();
            z = false;
            int length = text == null ? 0 : text.length();
            if (length >= this.f2326) {
                int i2 = this.f2323;
                if (i2 > 0) {
                }
            }
            this.f2345 = z;
        }
        z = true;
        this.f2345 = z;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final String m3265(Context context) {
        StringBuilder sb;
        int i2;
        int i3;
        if (this.f2326 > 0) {
            int i4 = this.f2323;
            boolean m3252 = m3252(context);
            if (i4 <= 0) {
                if (!m3252) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(getText().length());
                    sb2.append(" / ");
                    return vs1.m9731(sb2, this.f2326, "+");
                }
                sb = new StringBuilder("+");
            } else if (m3252) {
                sb = new StringBuilder();
                sb.append(this.f2323);
                sb.append("-");
            } else {
                sb = new StringBuilder();
                sb.append(getText().length());
                sb.append(" / ");
                sb.append(this.f2326);
                sb.append("-");
                i3 = this.f2323;
            }
            i2 = this.f2326;
            sb.append(i2);
            sb.append(" / ");
            i3 = getText().length();
        } else if (m3252(context)) {
            sb = new StringBuilder();
            i2 = this.f2323;
            sb.append(i2);
            sb.append(" / ");
            i3 = getText().length();
        } else {
            sb = new StringBuilder();
            sb.append(getText().length());
            sb.append(" / ");
            i3 = this.f2323;
        }
        sb.append(i3);
        return sb.toString();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int m3266(int i2) {
        return Math.round(TypedValue.applyDimension(1, i2, getContext().getResources().getDisplayMetrics()));
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Bitmap[] m3267(Bitmap bitmap) {
        int i2;
        if (bitmap != null) {
            try {
                Bitmap[] bitmapArr = new Bitmap[4];
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int max = Math.max(width, height);
                int i3 = this.f2369;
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
                int i4 = this.f2330;
                int i5 = (b23.m3639(i4) ? -16777216 : -1979711488) | (i4 & FlexItem.MAX_SIZE);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                canvas.drawColor(i5, mode);
                bitmapArr[1] = bitmap.copy(config, true);
                new Canvas(bitmapArr[1]).drawColor(this.f2333, mode);
                bitmapArr[2] = bitmap.copy(config, true);
                Canvas canvas2 = new Canvas(bitmapArr[2]);
                int i6 = this.f2330;
                canvas2.drawColor((b23.m3639(i6) ? 1275068416 : 1107296256) | (16777215 & i6), mode);
                bitmapArr[3] = bitmap.copy(config, true);
                new Canvas(bitmapArr[3]).drawColor(this.f2325, mode);
                return bitmapArr;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Bitmap[] m3268(Drawable drawable) {
        if (drawable != null) {
            try {
                Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                int i2 = this.f2369;
                return m3267(Bitmap.createScaledBitmap(createBitmap, i2, i2, false));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m3269(Context context) {
        int max;
        if (getWidth() == 0) {
            return false;
        }
        float f = this.f2315;
        TextPaint textPaint = this.f2356;
        textPaint.setTextSize(f);
        if (this.f2348 == null && this.f2349 == null) {
            max = this.f2322;
        } else {
            Layout.Alignment alignment = ((getGravity() & 5) == 5 || m3252(context)) ? Layout.Alignment.ALIGN_OPPOSITE : (getGravity() & 3) == 3 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
            String str = this.f2348;
            if (str == null) {
                str = this.f2349;
            }
            StaticLayout staticLayout = new StaticLayout(str, textPaint, (((getWidth() - (m3252(context) ? (this.f2326 > 0 || this.f2323 > 0) ? (int) textPaint.measureText(m3265(context)) : 0 : getBottomEllipsisWidth())) - (m3252(context) ? getBottomEllipsisWidth() : (this.f2326 > 0 || this.f2323 > 0) ? (int) textPaint.measureText(m3265(context)) : 0)) - getPaddingLeft()) - getPaddingRight(), alignment, 1.0f, 0.0f, true);
            this.f2359 = staticLayout;
            max = Math.max(staticLayout.getLineCount(), this.f2320);
        }
        float f2 = max;
        if (this.f2354 != f2) {
            yq1 yq1Var = this.f2358;
            if (yq1Var == null) {
                this.f2358 = yq1.m10175(this, "currentBottomLines", f2);
            } else {
                yq1Var.mo3347();
                this.f2358.mo6466(f2);
            }
            this.f2358.m6477(false);
        }
        this.f2354 = f2;
        return true;
    }
}
