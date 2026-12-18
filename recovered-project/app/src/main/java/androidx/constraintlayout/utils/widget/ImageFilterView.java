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
import androidx.appcompat.widget.AppCompatImageView;
import i.c11;
import i.d11;
import i.m02;
import i.qe3;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {
    public float O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f783;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f784;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f785;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final d11 f786;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f787;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Drawable f788;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Drawable f789;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Drawable[] f790;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public LayerDrawable f791;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public RectF f792;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public float f793;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public float f794;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float f795;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public Path f796;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public ViewOutlineProvider f797;

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f786 = new d11();
        this.f787 = true;
        this.f789 = null;
        this.f788 = null;
        this.f783 = 0.0f;
        this.f784 = 0.0f;
        this.f785 = Float.NaN;
        this.f790 = new Drawable[2];
        this.f794 = Float.NaN;
        this.f795 = Float.NaN;
        this.f793 = Float.NaN;
        this.O = Float.NaN;
        m2181(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f786 = new d11();
        this.f787 = true;
        this.f789 = null;
        this.f788 = null;
        this.f783 = 0.0f;
        this.f784 = 0.0f;
        this.f785 = Float.NaN;
        this.f790 = new Drawable[2];
        this.f794 = Float.NaN;
        this.f795 = Float.NaN;
        this.f793 = Float.NaN;
        this.O = Float.NaN;
        m2181(context, attributeSet);
    }

    private void setOverlay(boolean z) {
        this.f787 = z;
    }

    public float getBrightness() {
        return this.f786.f3966;
    }

    public float getContrast() {
        return this.f786.f3965;
    }

    public float getCrossfade() {
        return this.f783;
    }

    public float getImagePanX() {
        return this.f794;
    }

    public float getImagePanY() {
        return this.f795;
    }

    public float getImageRotate() {
        return this.O;
    }

    public float getImageZoom() {
        return this.f793;
    }

    public float getRound() {
        return this.f785;
    }

    public float getRoundPercent() {
        return this.f784;
    }

    public float getSaturation() {
        return this.f786.f3964;
    }

    public float getWarmth() {
        return this.f786.f3967;
    }

    @Override // android.view.View
    public final void layout(int i2, int i3, int i4, int i5) {
        super.layout(i2, i3, i4, i5);
        m2180();
    }

    public void setAltImageDrawable(Drawable drawable) {
        Drawable mutate = drawable.mutate();
        this.f789 = mutate;
        Drawable drawable2 = this.f788;
        Drawable[] drawableArr = this.f790;
        drawableArr[0] = drawable2;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f791 = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f783);
    }

    public void setAltImageResource(int i2) {
        Drawable m8512 = qe3.m8512(getContext(), i2);
        this.f789 = m8512;
        setAltImageDrawable(m8512);
    }

    public void setBrightness(float f) {
        d11 d11Var = this.f786;
        d11Var.f3966 = f;
        d11Var.m4170(this);
    }

    public void setContrast(float f) {
        d11 d11Var = this.f786;
        d11Var.f3965 = f;
        d11Var.m4170(this);
    }

    public void setCrossfade(float f) {
        this.f783 = f;
        if (this.f790 != null) {
            if (!this.f787) {
                this.f791.getDrawable(0).setAlpha((int) ((1.0f - this.f783) * 255.0f));
            }
            this.f791.getDrawable(1).setAlpha((int) (this.f783 * 255.0f));
            super.setImageDrawable(this.f791);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f789 == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable mutate = drawable.mutate();
        this.f788 = mutate;
        Drawable[] drawableArr = this.f790;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f789;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f791 = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f783);
    }

    public void setImagePanX(float f) {
        this.f794 = f;
        m2182();
    }

    public void setImagePanY(float f) {
        this.f795 = f;
        m2182();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i2) {
        if (this.f789 == null) {
            super.setImageResource(i2);
            return;
        }
        Drawable mutate = qe3.m8512(getContext(), i2).mutate();
        this.f788 = mutate;
        Drawable[] drawableArr = this.f790;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f789;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f791 = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f783);
    }

    public void setImageRotate(float f) {
        this.O = f;
        m2182();
    }

    public void setImageZoom(float f) {
        this.f793 = f;
        m2182();
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f785 = f;
            float f2 = this.f784;
            this.f784 = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f785 != f;
        this.f785 = f;
        if (f != 0.0f) {
            if (this.f796 == null) {
                this.f796 = new Path();
            }
            if (this.f792 == null) {
                this.f792 = new RectF();
            }
            if (this.f797 == null) {
                c11 c11Var = new c11(this, 1);
                this.f797 = c11Var;
                setOutlineProvider(c11Var);
            }
            setClipToOutline(true);
            this.f792.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f796.reset();
            Path path = this.f796;
            RectF rectF = this.f792;
            float f3 = this.f785;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f784 != f;
        this.f784 = f;
        if (f != 0.0f) {
            if (this.f796 == null) {
                this.f796 = new Path();
            }
            if (this.f792 == null) {
                this.f792 = new RectF();
            }
            if (this.f797 == null) {
                c11 c11Var = new c11(this, 0);
                this.f797 = c11Var;
                setOutlineProvider(c11Var);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f784) / 2.0f;
            this.f792.set(0.0f, 0.0f, width, height);
            this.f796.reset();
            this.f796.addRoundRect(this.f792, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        d11 d11Var = this.f786;
        d11Var.f3964 = f;
        d11Var.m4170(this);
    }

    public void setWarmth(float f) {
        d11 d11Var = this.f786;
        d11Var.f3967 = f;
        d11Var.m4170(this);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2180() {
        if (Float.isNaN(this.f794) && Float.isNaN(this.f795) && Float.isNaN(this.f793) && Float.isNaN(this.O)) {
            return;
        }
        float f = Float.isNaN(this.f794) ? 0.0f : this.f794;
        float f2 = Float.isNaN(this.f795) ? 0.0f : this.f795;
        float f3 = Float.isNaN(this.f793) ? 1.0f : this.f793;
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
    public final void m2181(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9296);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.f789 = obtainStyledAttributes.getDrawable(0);
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 4) {
                    this.f783 = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 13) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 12) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 3) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 2) {
                    setBrightness(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 10) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 11) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 9) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f787));
                } else if (index == 5) {
                    setImagePanX(obtainStyledAttributes.getFloat(index, this.f794));
                } else if (index == 6) {
                    setImagePanY(obtainStyledAttributes.getFloat(index, this.f795));
                } else if (index == 7) {
                    setImageRotate(obtainStyledAttributes.getFloat(index, this.O));
                } else if (index == 8) {
                    setImageZoom(obtainStyledAttributes.getFloat(index, this.f793));
                }
            }
            obtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f788 = drawable;
            Drawable drawable2 = this.f789;
            Drawable[] drawableArr = this.f790;
            if (drawable2 == null || drawable == null) {
                Drawable drawable3 = getDrawable();
                this.f788 = drawable3;
                if (drawable3 != null) {
                    Drawable mutate = drawable3.mutate();
                    this.f788 = mutate;
                    drawableArr[0] = mutate;
                    return;
                }
                return;
            }
            Drawable mutate2 = getDrawable().mutate();
            this.f788 = mutate2;
            drawableArr[0] = mutate2;
            drawableArr[1] = this.f789.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            this.f791 = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f783 * 255.0f));
            if (!this.f787) {
                this.f791.getDrawable(0).setAlpha((int) ((1.0f - this.f783) * 255.0f));
            }
            super.setImageDrawable(this.f791);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2182() {
        if (Float.isNaN(this.f794) && Float.isNaN(this.f795) && Float.isNaN(this.f793) && Float.isNaN(this.O)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m2180();
        }
    }
}
