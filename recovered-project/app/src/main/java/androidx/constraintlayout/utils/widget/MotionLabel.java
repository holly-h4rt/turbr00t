package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.turbr00t.idm.R;
import i.lm1;
import i.m02;
import i.qe3;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MotionLabel extends View {
    public boolean O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f814;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f815;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f816;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final TextPaint f817;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Path f818;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f819;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f820;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public float f821;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public int f822;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public boolean f823;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f824;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f825;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f826;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f827;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public String f828;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public int f829;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public float f830;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f831;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public float f832;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public String f833;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final Rect f834;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f835;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float f836;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public ViewOutlineProvider f837;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public RectF f838;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public float f839;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public float f840;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public Paint f841;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public float f842;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public float f843;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public float f844;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public float f845;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public Rect f846;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final Paint f847;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public int f848;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public Bitmap f849;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public Drawable f850;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public Matrix f851;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public Matrix f852;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public float f853;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public BitmapShader f854;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public float f855;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public float f856;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public float f857;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public float f858;

    public MotionLabel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f817 = new TextPaint();
        this.f818 = new Path();
        this.f820 = 65535;
        this.f819 = 65535;
        this.f814 = false;
        this.f815 = 0.0f;
        this.f816 = Float.NaN;
        this.f832 = 48.0f;
        this.f830 = Float.NaN;
        this.f836 = 0.0f;
        this.f833 = "Hello World";
        this.O = true;
        this.f834 = new Rect();
        this.f826 = 1;
        this.f827 = 1;
        this.f824 = 1;
        this.f825 = 1;
        this.f829 = 8388659;
        this.f822 = 0;
        this.f823 = false;
        this.f853 = Float.NaN;
        this.f845 = Float.NaN;
        this.f843 = 0.0f;
        this.f844 = 0.0f;
        this.f847 = new Paint();
        this.f848 = 0;
        this.f839 = Float.NaN;
        this.f840 = Float.NaN;
        this.f857 = Float.NaN;
        this.f858 = Float.NaN;
        m2186(context, attributeSet);
    }

    public MotionLabel(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f817 = new TextPaint();
        this.f818 = new Path();
        this.f820 = 65535;
        this.f819 = 65535;
        this.f814 = false;
        this.f815 = 0.0f;
        this.f816 = Float.NaN;
        this.f832 = 48.0f;
        this.f830 = Float.NaN;
        this.f836 = 0.0f;
        this.f833 = "Hello World";
        this.O = true;
        this.f834 = new Rect();
        this.f826 = 1;
        this.f827 = 1;
        this.f824 = 1;
        this.f825 = 1;
        this.f829 = 8388659;
        this.f822 = 0;
        this.f823 = false;
        this.f853 = Float.NaN;
        this.f845 = Float.NaN;
        this.f843 = 0.0f;
        this.f844 = 0.0f;
        this.f847 = new Paint();
        this.f848 = 0;
        this.f839 = Float.NaN;
        this.f840 = Float.NaN;
        this.f857 = Float.NaN;
        this.f858 = Float.NaN;
        m2186(context, attributeSet);
    }

    private float getHorizontalOffset() {
        float f = Float.isNaN(this.f830) ? 1.0f : this.f832 / this.f830;
        String str = this.f833;
        return ((this.f843 + 1.0f) * ((((Float.isNaN(this.f856) ? getMeasuredWidth() : this.f856) - getPaddingLeft()) - getPaddingRight()) - (this.f817.measureText(str, 0, str.length()) * f))) / 2.0f;
    }

    private float getVerticalOffset() {
        float f = Float.isNaN(this.f830) ? 1.0f : this.f832 / this.f830;
        Paint.FontMetrics fontMetrics = this.f817.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.f855) ? getMeasuredHeight() : this.f855) - getPaddingTop()) - getPaddingBottom();
        float f2 = fontMetrics.descent;
        float f3 = fontMetrics.ascent;
        return (((1.0f - this.f844) * (measuredHeight - ((f2 - f3) * f))) / 2.0f) - (f * f3);
    }

    private void setUpTheme(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
        int i2 = typedValue.data;
        this.f820 = i2;
        this.f817.setColor(i2);
    }

    public float getRound() {
        return this.f816;
    }

    public float getRoundPercent() {
        return this.f815;
    }

    public float getScaleFromTextSize() {
        return this.f830;
    }

    public float getTextBackgroundPanX() {
        return this.f839;
    }

    public float getTextBackgroundPanY() {
        return this.f840;
    }

    public float getTextBackgroundRotate() {
        return this.f858;
    }

    public float getTextBackgroundZoom() {
        return this.f857;
    }

    public int getTextOutlineColor() {
        return this.f819;
    }

    public float getTextPanX() {
        return this.f843;
    }

    public float getTextPanY() {
        return this.f844;
    }

    public float getTextureHeight() {
        return this.f853;
    }

    public float getTextureWidth() {
        return this.f845;
    }

    public Typeface getTypeface() {
        return this.f817.getTypeface();
    }

    @Override // android.view.View
    public final void layout(int i2, int i3, int i4, int i5) {
        super.layout(i2, i3, i4, i5);
        boolean isNaN = Float.isNaN(this.f830);
        float f = isNaN ? 1.0f : this.f832 / this.f830;
        this.f856 = i4 - i2;
        this.f855 = i5 - i3;
        if (this.f823) {
            Rect rect = this.f846;
            TextPaint textPaint = this.f817;
            if (rect == null) {
                this.f841 = new Paint();
                this.f846 = new Rect();
                this.f841.set(textPaint);
                this.f842 = this.f841.getTextSize();
            }
            Paint paint = this.f841;
            String str = this.f833;
            paint.getTextBounds(str, 0, str.length(), this.f846);
            int width = this.f846.width();
            int height = (int) (this.f846.height() * 1.3f);
            float f2 = (this.f856 - this.f827) - this.f826;
            float f3 = (this.f855 - this.f825) - this.f824;
            if (isNaN) {
                float f4 = width;
                float f5 = f4 * f3;
                float f6 = height;
                float f7 = f6 * f2;
                float f8 = this.f842;
                textPaint.setTextSize(f5 > f7 ? (f8 * f2) / f4 : (f8 * f3) / f6);
            } else {
                float f9 = width;
                float f10 = height;
                f = f9 * f3 > f10 * f2 ? f2 / f9 : f3 / f10;
            }
        }
        if (this.f814 || !isNaN) {
            float f11 = i2;
            float f12 = i3;
            float f13 = i4;
            float f14 = i5;
            if (this.f852 != null) {
                this.f856 = f13 - f11;
                this.f855 = f14 - f12;
                m2185();
            }
            m2187(f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = Float.isNaN(this.f830) ? 1.0f : this.f832 / this.f830;
        super.onDraw(canvas);
        boolean z = this.f814;
        TextPaint textPaint = this.f817;
        if (!z && f == 1.0f) {
            canvas.drawText(this.f833, this.f821 + this.f826 + getHorizontalOffset(), this.f824 + getVerticalOffset(), textPaint);
            return;
        }
        if (this.O) {
            m2187(f);
        }
        if (this.f851 == null) {
            this.f851 = new Matrix();
        }
        if (!this.f814) {
            float horizontalOffset = this.f826 + getHorizontalOffset();
            float verticalOffset = this.f824 + getVerticalOffset();
            this.f851.reset();
            this.f851.preTranslate(horizontalOffset, verticalOffset);
            this.f818.transform(this.f851);
            textPaint.setColor(this.f820);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            textPaint.setStrokeWidth(this.f836);
            canvas.drawPath(this.f818, textPaint);
            this.f851.reset();
            this.f851.preTranslate(-horizontalOffset, -verticalOffset);
            this.f818.transform(this.f851);
            return;
        }
        Paint paint = this.f847;
        paint.set(textPaint);
        this.f851.reset();
        float horizontalOffset2 = this.f826 + getHorizontalOffset();
        float verticalOffset2 = this.f824 + getVerticalOffset();
        this.f851.postTranslate(horizontalOffset2, verticalOffset2);
        this.f851.preScale(f, f);
        this.f818.transform(this.f851);
        if (this.f854 != null) {
            textPaint.setFilterBitmap(true);
            textPaint.setShader(this.f854);
        } else {
            textPaint.setColor(this.f820);
        }
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setStrokeWidth(this.f836);
        canvas.drawPath(this.f818, textPaint);
        if (this.f854 != null) {
            textPaint.setShader(null);
        }
        textPaint.setColor(this.f819);
        textPaint.setStyle(Paint.Style.STROKE);
        textPaint.setStrokeWidth(this.f836);
        canvas.drawPath(this.f818, textPaint);
        this.f851.reset();
        this.f851.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.f818.transform(this.f851);
        textPaint.set(paint);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        this.f823 = false;
        this.f826 = getPaddingLeft();
        this.f827 = getPaddingRight();
        this.f824 = getPaddingTop();
        this.f825 = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            String str = this.f833;
            int length = str.length();
            this.f817.getTextBounds(str, 0, length, this.f834);
            if (mode != 1073741824) {
                size = (int) (r7.width() + 0.99999f);
            }
            size += this.f826 + this.f827;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (r6.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.f824 + this.f825 + fontMetricsInt;
            }
        } else if (this.f822 != 0) {
            this.f823 = true;
        }
        setMeasuredDimension(size, size2);
    }

    public void setGravity(int i2) {
        if ((i2 & 8388615) == 0) {
            i2 |= 8388611;
        }
        if ((i2 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
            i2 |= 48;
        }
        if (i2 != this.f829) {
            invalidate();
        }
        this.f829 = i2;
        int i3 = i2 & me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i3 == 48) {
            this.f844 = -1.0f;
        } else if (i3 != 80) {
            this.f844 = 0.0f;
        } else {
            this.f844 = 1.0f;
        }
        int i4 = i2 & 8388615;
        if (i4 != 3) {
            if (i4 != 5) {
                if (i4 != 8388611) {
                    if (i4 != 8388613) {
                        this.f843 = 0.0f;
                        return;
                    }
                }
            }
            this.f843 = 1.0f;
            return;
        }
        this.f843 = -1.0f;
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f816 = f;
            float f2 = this.f815;
            this.f815 = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f816 != f;
        this.f816 = f;
        if (f != 0.0f) {
            if (this.f818 == null) {
                this.f818 = new Path();
            }
            if (this.f838 == null) {
                this.f838 = new RectF();
            }
            if (this.f837 == null) {
                lm1 lm1Var = new lm1(this, 1);
                this.f837 = lm1Var;
                setOutlineProvider(lm1Var);
            }
            setClipToOutline(true);
            this.f838.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f818.reset();
            Path path = this.f818;
            RectF rectF = this.f838;
            float f3 = this.f816;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f815 != f;
        this.f815 = f;
        if (f != 0.0f) {
            if (this.f818 == null) {
                this.f818 = new Path();
            }
            if (this.f838 == null) {
                this.f838 = new RectF();
            }
            if (this.f837 == null) {
                lm1 lm1Var = new lm1(this, 0);
                this.f837 = lm1Var;
                setOutlineProvider(lm1Var);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f815) / 2.0f;
            this.f838.set(0.0f, 0.0f, width, height);
            this.f818.reset();
            this.f818.addRoundRect(this.f838, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f) {
        this.f830 = f;
    }

    public void setText(CharSequence charSequence) {
        this.f833 = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f) {
        this.f839 = f;
        m2185();
        invalidate();
    }

    public void setTextBackgroundPanY(float f) {
        this.f840 = f;
        m2185();
        invalidate();
    }

    public void setTextBackgroundRotate(float f) {
        this.f858 = f;
        m2185();
        invalidate();
    }

    public void setTextBackgroundZoom(float f) {
        this.f857 = f;
        m2185();
        invalidate();
    }

    public void setTextFillColor(int i2) {
        this.f820 = i2;
        invalidate();
    }

    public void setTextOutlineColor(int i2) {
        this.f819 = i2;
        this.f814 = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f) {
        this.f836 = f;
        this.f814 = true;
        if (Float.isNaN(f)) {
            this.f836 = 1.0f;
            this.f814 = false;
        }
        invalidate();
    }

    public void setTextPanX(float f) {
        this.f843 = f;
        invalidate();
    }

    public void setTextPanY(float f) {
        this.f844 = f;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f832 = f;
        if (!Float.isNaN(this.f830)) {
            f = this.f830;
        }
        this.f817.setTextSize(f);
        m2187(Float.isNaN(this.f830) ? 1.0f : this.f832 / this.f830);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f) {
        this.f853 = f;
        m2185();
        invalidate();
    }

    public void setTextureWidth(float f) {
        this.f845 = f;
        m2185();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        TextPaint textPaint = this.f817;
        if (Objects.equals(textPaint.getTypeface(), typeface)) {
            return;
        }
        textPaint.setTypeface(typeface);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2185() {
        float f = Float.isNaN(this.f839) ? 0.0f : this.f839;
        float f2 = Float.isNaN(this.f840) ? 0.0f : this.f840;
        float f3 = Float.isNaN(this.f857) ? 1.0f : this.f857;
        float f4 = Float.isNaN(this.f858) ? 0.0f : this.f858;
        this.f852.reset();
        float width = this.f849.getWidth();
        float height = this.f849.getHeight();
        float f5 = Float.isNaN(this.f845) ? this.f856 : this.f845;
        float f6 = Float.isNaN(this.f853) ? this.f855 : this.f853;
        float f7 = f3 * (width * f6 < height * f5 ? f5 / width : f6 / height);
        this.f852.postScale(f7, f7);
        float f8 = width * f7;
        float f9 = f5 - f8;
        float f10 = f7 * height;
        float f11 = f6 - f10;
        if (!Float.isNaN(this.f853)) {
            f11 = this.f853 / 2.0f;
        }
        if (!Float.isNaN(this.f845)) {
            f9 = this.f845 / 2.0f;
        }
        this.f852.postTranslate((((f * f9) + f5) - f8) * 0.5f, (((f2 * f11) + f6) - f10) * 0.5f);
        this.f852.postRotate(f4, f5 / 2.0f, f6 / 2.0f);
        this.f854.setLocalMatrix(this.f852);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0222, code lost:
    
        if (r10 != null) goto L128;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2186(Context context, AttributeSet attributeSet) {
        Typeface typeface;
        setUpTheme(context);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9315);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 5) {
                    setText(obtainStyledAttributes.getText(index));
                } else if (index == 7) {
                    this.f828 = obtainStyledAttributes.getString(index);
                } else if (index == 11) {
                    this.f830 = obtainStyledAttributes.getDimensionPixelSize(index, (int) this.f830);
                } else if (index == 0) {
                    this.f832 = obtainStyledAttributes.getDimensionPixelSize(index, (int) this.f832);
                } else if (index == 2) {
                    this.f831 = obtainStyledAttributes.getInt(index, this.f831);
                } else if (index == 1) {
                    this.f835 = obtainStyledAttributes.getInt(index, this.f835);
                } else if (index == 3) {
                    this.f820 = obtainStyledAttributes.getColor(index, this.f820);
                } else if (index == 9) {
                    float dimension = obtainStyledAttributes.getDimension(index, this.f816);
                    this.f816 = dimension;
                    setRound(dimension);
                } else if (index == 10) {
                    float f = obtainStyledAttributes.getFloat(index, this.f815);
                    this.f815 = f;
                    setRoundPercent(f);
                } else if (index == 4) {
                    setGravity(obtainStyledAttributes.getInt(index, -1));
                } else if (index == 8) {
                    this.f822 = obtainStyledAttributes.getInt(index, 0);
                } else {
                    if (index == 17) {
                        this.f819 = obtainStyledAttributes.getInt(index, this.f819);
                    } else if (index == 18) {
                        this.f836 = obtainStyledAttributes.getDimension(index, this.f836);
                    } else if (index == 12) {
                        this.f850 = obtainStyledAttributes.getDrawable(index);
                    } else if (index == 13) {
                        this.f839 = obtainStyledAttributes.getFloat(index, this.f839);
                    } else if (index == 14) {
                        this.f840 = obtainStyledAttributes.getFloat(index, this.f840);
                    } else if (index == 19) {
                        this.f843 = obtainStyledAttributes.getFloat(index, this.f843);
                    } else if (index == 20) {
                        this.f844 = obtainStyledAttributes.getFloat(index, this.f844);
                    } else if (index == 15) {
                        this.f858 = obtainStyledAttributes.getFloat(index, this.f858);
                    } else if (index == 16) {
                        this.f857 = obtainStyledAttributes.getFloat(index, this.f857);
                    } else if (index == 23) {
                        this.f853 = obtainStyledAttributes.getDimension(index, this.f853);
                    } else if (index == 24) {
                        this.f845 = obtainStyledAttributes.getDimension(index, this.f845);
                    } else if (index == 22) {
                        this.f848 = obtainStyledAttributes.getInt(index, this.f848);
                    }
                    this.f814 = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f850 != null) {
            this.f852 = new Matrix();
            int intrinsicWidth = this.f850.getIntrinsicWidth();
            int intrinsicHeight = this.f850.getIntrinsicHeight();
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.f845) ? 128 : (int) this.f845;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                intrinsicHeight = Float.isNaN(this.f853) ? 128 : (int) this.f853;
            }
            if (this.f848 != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.f849 = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f849);
            this.f850.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.f850.setFilterBitmap(true);
            this.f850.draw(canvas);
            if (this.f848 != 0) {
                Bitmap bitmap = this.f849;
                int width = bitmap.getWidth() / 2;
                int height = bitmap.getHeight() / 2;
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                for (int i3 = 0; i3 < 4 && width >= 32 && height >= 32; i3++) {
                    width /= 2;
                    height /= 2;
                    createScaledBitmap = Bitmap.createScaledBitmap(createScaledBitmap, width, height, true);
                }
                this.f849 = createScaledBitmap;
            }
            Bitmap bitmap2 = this.f849;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.f854 = new BitmapShader(bitmap2, tileMode, tileMode);
        }
        this.f826 = getPaddingLeft();
        this.f827 = getPaddingRight();
        this.f824 = getPaddingTop();
        this.f825 = getPaddingBottom();
        String str = this.f828;
        int i4 = this.f835;
        int i5 = this.f831;
        TextPaint textPaint = this.f817;
        if (str != null) {
            typeface = Typeface.create(str, i5);
        } else {
            typeface = null;
        }
        if (i4 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i4 == 2) {
            typeface = Typeface.SERIF;
        } else if (i4 == 3) {
            typeface = Typeface.MONOSPACE;
        }
        if (i5 <= 0) {
            textPaint.setFakeBoldText(false);
            textPaint.setTextSkewX(0.0f);
            setTypeface(typeface);
            textPaint.setColor(this.f820);
            textPaint.setStrokeWidth(this.f836);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            textPaint.setFlags(128);
            setTextSize(this.f832);
            textPaint.setAntiAlias(true);
        }
        Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i5) : Typeface.create(typeface, i5);
        setTypeface(defaultFromStyle);
        int i6 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i5;
        textPaint.setFakeBoldText(i6 & 1);
        textPaint.setTextSkewX((i6 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setColor(this.f820);
        textPaint.setStrokeWidth(this.f836);
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setFlags(128);
        setTextSize(this.f832);
        textPaint.setAntiAlias(true);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2187(float f) {
        if (this.f814 || f != 1.0f) {
            this.f818.reset();
            String str = this.f833;
            int length = str.length();
            TextPaint textPaint = this.f817;
            Rect rect = this.f834;
            textPaint.getTextBounds(str, 0, length, rect);
            textPaint.getTextPath(str, 0, length, 0.0f, 0.0f, this.f818);
            if (f != 1.0f) {
                qe3.m8517();
                Matrix matrix = new Matrix();
                matrix.postScale(f, f);
                this.f818.transform(matrix);
            }
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.O = false;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2188(float f, float f2, float f3, float f4) {
        int i2 = (int) (f + 0.5f);
        this.f821 = f - i2;
        int i3 = (int) (f3 + 0.5f);
        int i4 = i3 - i2;
        int i5 = (int) (f4 + 0.5f);
        int i6 = (int) (0.5f + f2);
        int i7 = i5 - i6;
        float f5 = f3 - f;
        this.f856 = f5;
        float f6 = f4 - f2;
        this.f855 = f6;
        if (this.f852 != null) {
            this.f856 = f5;
            this.f855 = f6;
            m2185();
        }
        if (getMeasuredHeight() != i7 || getMeasuredWidth() != i4) {
            measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
        }
        super.layout(i2, i6, i3, i5);
        if (this.f823) {
            Rect rect = this.f846;
            TextPaint textPaint = this.f817;
            if (rect == null) {
                this.f841 = new Paint();
                this.f846 = new Rect();
                this.f841.set(textPaint);
                this.f842 = this.f841.getTextSize();
            }
            this.f856 = f5;
            this.f855 = f6;
            Paint paint = this.f841;
            String str = this.f833;
            paint.getTextBounds(str, 0, str.length(), this.f846);
            float height = this.f846.height() * 1.3f;
            float f7 = (f5 - this.f827) - this.f826;
            float f8 = (f6 - this.f825) - this.f824;
            float width = this.f846.width();
            float f9 = width * f8;
            float f10 = height * f7;
            float f11 = this.f842;
            textPaint.setTextSize(f9 > f10 ? (f11 * f7) / width : (f11 * f8) / height);
            if (this.f814 || !Float.isNaN(this.f830)) {
                m2187(Float.isNaN(this.f830) ? 1.0f : this.f832 / this.f830);
            }
        }
    }
}
