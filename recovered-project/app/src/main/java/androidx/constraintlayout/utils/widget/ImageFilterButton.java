package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageButton;
import i.b11;
import i.d11;
import i.m02;
import i.qe3;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {
    public float O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Path f768;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public ViewOutlineProvider f769;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public RectF f770;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final d11 f771;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f772;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f773;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public float f774;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public Drawable f775;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public Drawable f776;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f777;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public float f778;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public float f779;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float f780;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Drawable[] f781;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public LayerDrawable f782;

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f771 = new d11();
        this.f772 = 0.0f;
        this.f774 = 0.0f;
        this.f773 = Float.NaN;
        this.f781 = new Drawable[2];
        this.f777 = true;
        this.f775 = null;
        this.f776 = null;
        this.f779 = Float.NaN;
        this.f780 = Float.NaN;
        this.f778 = Float.NaN;
        this.O = Float.NaN;
        m2178(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f771 = new d11();
        this.f772 = 0.0f;
        this.f774 = 0.0f;
        this.f773 = Float.NaN;
        this.f781 = new Drawable[2];
        this.f777 = true;
        this.f775 = null;
        this.f776 = null;
        this.f779 = Float.NaN;
        this.f780 = Float.NaN;
        this.f778 = Float.NaN;
        this.O = Float.NaN;
        m2178(context, attributeSet);
    }

    private void setOverlay(boolean z) {
        this.f777 = z;
    }

    public float getContrast() {
        return this.f771.f3965;
    }

    public float getCrossfade() {
        return this.f772;
    }

    public float getImagePanX() {
        return this.f779;
    }

    public float getImagePanY() {
        return this.f780;
    }

    public float getImageRotate() {
        return this.O;
    }

    public float getImageZoom() {
        return this.f778;
    }

    public float getRound() {
        return this.f773;
    }

    public float getRoundPercent() {
        return this.f774;
    }

    public float getSaturation() {
        return this.f771.f3964;
    }

    public float getWarmth() {
        return this.f771.f3967;
    }

    @Override // android.view.View
    public final void layout(int i2, int i3, int i4, int i5) {
        super.layout(i2, i3, i4, i5);
        m2177();
    }

    public void setAltImageResource(int i2) {
        Drawable mutate = qe3.m8512(getContext(), i2).mutate();
        this.f775 = mutate;
        Drawable drawable = this.f776;
        Drawable[] drawableArr = this.f781;
        drawableArr[0] = drawable;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f782 = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f772);
    }

    public void setBrightness(float f) {
        d11 d11Var = this.f771;
        d11Var.f3966 = f;
        d11Var.m4170(this);
    }

    public void setContrast(float f) {
        d11 d11Var = this.f771;
        d11Var.f3965 = f;
        d11Var.m4170(this);
    }

    public void setCrossfade(float f) {
        this.f772 = f;
        if (this.f781 != null) {
            if (!this.f777) {
                this.f782.getDrawable(0).setAlpha((int) ((1.0f - this.f772) * 255.0f));
            }
            this.f782.getDrawable(1).setAlpha((int) (this.f772 * 255.0f));
            super.setImageDrawable(this.f782);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f775 == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable mutate = drawable.mutate();
        this.f776 = mutate;
        Drawable[] drawableArr = this.f781;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f775;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f782 = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f772);
    }

    public void setImagePanX(float f) {
        this.f779 = f;
        m2179();
    }

    public void setImagePanY(float f) {
        this.f780 = f;
        m2179();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i2) {
        if (this.f775 == null) {
            super.setImageResource(i2);
            return;
        }
        Drawable mutate = qe3.m8512(getContext(), i2).mutate();
        this.f776 = mutate;
        Drawable[] drawableArr = this.f781;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f775;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f782 = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f772);
    }

    public void setImageRotate(float f) {
        this.O = f;
        m2179();
    }

    public void setImageZoom(float f) {
        this.f778 = f;
        m2179();
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f773 = f;
            float f2 = this.f774;
            this.f774 = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f773 != f;
        this.f773 = f;
        if (f != 0.0f) {
            if (this.f768 == null) {
                this.f768 = new Path();
            }
            if (this.f770 == null) {
                this.f770 = new RectF();
            }
            if (this.f769 == null) {
                b11 b11Var = new b11(this, 1);
                this.f769 = b11Var;
                setOutlineProvider(b11Var);
            }
            setClipToOutline(true);
            this.f770.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f768.reset();
            Path path = this.f768;
            RectF rectF = this.f770;
            float f3 = this.f773;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f774 != f;
        this.f774 = f;
        if (f != 0.0f) {
            if (this.f768 == null) {
                this.f768 = new Path();
            }
            if (this.f770 == null) {
                this.f770 = new RectF();
            }
            if (this.f769 == null) {
                b11 b11Var = new b11(this, 0);
                this.f769 = b11Var;
                setOutlineProvider(b11Var);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f774) / 2.0f;
            this.f770.set(0.0f, 0.0f, width, height);
            this.f768.reset();
            this.f768.addRoundRect(this.f770, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        d11 d11Var = this.f771;
        d11Var.f3964 = f;
        d11Var.m4170(this);
    }

    public void setWarmth(float f) {
        d11 d11Var = this.f771;
        d11Var.f3967 = f;
        d11Var.m4170(this);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2177() {
        if (Float.isNaN(this.f779) && Float.isNaN(this.f780) && Float.isNaN(this.f778) && Float.isNaN(this.O)) {
            return;
        }
        float f = Float.isNaN(this.f779) ? 0.0f : this.f779;
        float f2 = Float.isNaN(this.f780) ? 0.0f : this.f780;
        float f3 = Float.isNaN(this.f778) ? 1.0f : this.f778;
        float f4 = Float.isNaN(this.O) ? 0.0f : this.O;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f5 = f3 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f5, f5);
        float f6 = intrinsicWidth * f5;
        float f7 = f5 * intrinsicHeight;
        matrix.postTranslate(((((width - f6) * f) + width) - f6) * 0.5f, ((((height - f7) * f2) + height) - f7) * 0.5f);
        matrix.postRotate(f4, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2178(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9296);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.f775 = obtainStyledAttributes.getDrawable(0);
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 4) {
                    this.f772 = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 13) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 12) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 3) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 10) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 11) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 9) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f777));
                } else if (index == 5) {
                    setImagePanX(obtainStyledAttributes.getFloat(index, this.f779));
                } else if (index == 6) {
                    setImagePanY(obtainStyledAttributes.getFloat(index, this.f780));
                } else if (index == 7) {
                    setImageRotate(obtainStyledAttributes.getFloat(index, this.O));
                } else if (index == 8) {
                    setImageZoom(obtainStyledAttributes.getFloat(index, this.f778));
                }
            }
            obtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f776 = drawable;
            Drawable drawable2 = this.f775;
            Drawable[] drawableArr = this.f781;
            if (drawable2 == null || drawable == null) {
                Drawable drawable3 = getDrawable();
                this.f776 = drawable3;
                if (drawable3 != null) {
                    Drawable mutate = drawable3.mutate();
                    this.f776 = mutate;
                    drawableArr[0] = mutate;
                    return;
                }
                return;
            }
            Drawable mutate2 = getDrawable().mutate();
            this.f776 = mutate2;
            drawableArr[0] = mutate2;
            drawableArr[1] = this.f775.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            this.f782 = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f772 * 255.0f));
            if (!this.f777) {
                this.f782.getDrawable(0).setAlpha((int) ((1.0f - this.f772) * 255.0f));
            }
            super.setImageDrawable(this.f782);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2179() {
        if (Float.isNaN(this.f779) && Float.isNaN(this.f780) && Float.isNaN(this.f778) && Float.isNaN(this.O)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m2177();
        }
    }
}
