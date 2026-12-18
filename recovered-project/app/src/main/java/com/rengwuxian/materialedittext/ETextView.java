package com.rengwuxian.materialedittext;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import i.d43;
import i.g02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ETextView extends AppCompatTextView {
    private boolean backgroundInit;
    private Drawable mBackground;
    private Integer mColor;
    private Drawable mForeground;
    private float mHeightPercent;
    private Integer mIconColor;
    private float mWidthPercent;

    public ETextView(Context context) {
        super(context);
        this.mHeightPercent = 0.0f;
        this.mWidthPercent = 0.0f;
        m3247(context, null, R.attr.textViewStyle);
    }

    public ETextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mHeightPercent = 0.0f;
        this.mWidthPercent = 0.0f;
        m3247(context, attributeSet, R.attr.textViewStyle);
    }

    public ETextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mHeightPercent = 0.0f;
        this.mWidthPercent = 0.0f;
        m3247(context, attributeSet, i2);
    }

    private Drawable[] getDrawables() {
        return getCompoundDrawablesRelative();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.mForeground;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mForeground;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.mForeground.setState(getDrawableState());
    }

    public Integer getCustomIconColor(Context context) {
        return d43.m4567(context).m7856(null);
    }

    public Integer getCustomTextColor(Context context) {
        return d43.m4567(context).m7879(null);
    }

    public Integer getInitialColor() {
        return this.mColor;
    }

    @Override // android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.mForeground;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        Drawable drawable = this.mForeground;
        if (drawable != null) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            invalidate();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i2, int i3) {
        boolean z;
        int size;
        int size2;
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        boolean z2 = true;
        if (measuredHeight <= 0 || this.mHeightPercent <= 0.0f || measuredHeight <= (size2 = (int) (View.MeasureSpec.getSize(i3) * this.mHeightPercent))) {
            z = false;
        } else {
            i3 = View.MeasureSpec.makeMeasureSpec(size2, View.MeasureSpec.getMode(i3));
            z = true;
        }
        if (measuredWidth <= 0 || this.mWidthPercent <= 0.0f || measuredWidth <= (size = (int) (View.MeasureSpec.getSize(i2) * this.mWidthPercent))) {
            z2 = z;
        } else {
            i2 = View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2));
        }
        if (z2) {
            super.onMeasure(i2, i3);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        Drawable drawable = this.mForeground;
        if (drawable != null) {
            drawable.setBounds(0, 0, i2, i3);
            invalidate();
        }
    }

    public void select(boolean z, Drawable drawable) {
        if (!this.backgroundInit) {
            this.backgroundInit = true;
            this.mBackground = getBackground();
        }
        if (!z) {
            drawable = this.mBackground;
        }
        setBackgroundDrawable(drawable);
    }

    public void setCompoundDrawables(int i2, int i3, int i4, int i5) {
        setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
    }

    public void setDrawableTint(int i2) {
        PorterDuffColorFilter porterDuffColorFilter;
        try {
            for (Drawable drawable : getDrawables()) {
                if (drawable != null) {
                    if (i2 != 0) {
                        porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
                    } else if (this.mIconColor != null) {
                        porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
                    }
                    drawable.setColorFilter(porterDuffColorFilter);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:9:0x0014
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    public void setEnabled(boolean r2, int r3) {
        /*
            r1 = this;
            super.setEnabled(r2)
            if (r2 != 0) goto L9
            r1.setTextColor(r3)     // Catch: java.lang.Exception -> L14
            goto L14
        L9:
            java.lang.Integer r0 = r1.mColor     // Catch: java.lang.Exception -> L14
            if (r0 == 0) goto L14
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L14
            r1.setTextColor(r0)     // Catch: java.lang.Exception -> L14
        L14:
            if (r2 != 0) goto L1a
            r1.setDrawableTint(r3)     // Catch: java.lang.Exception -> L27
            goto L27
        L1a:
            java.lang.Integer r2 = r1.mIconColor     // Catch: java.lang.Exception -> L27
            if (r2 == 0) goto L23
            int r2 = r2.intValue()     // Catch: java.lang.Exception -> L27
            goto L24
        L23:
            r2 = 0
        L24:
            r1.setDrawableTint(r2)     // Catch: java.lang.Exception -> L27
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.rengwuxian.materialedittext.ETextView.setEnabled(boolean, int):void");
    }

    public void setEndDrawable(int i2) {
        setCompoundDrawables(0, 0, i2, 0);
        if (this.mIconColor != null) {
            m3248();
            setDrawableTint(this.mIconColor.intValue());
        }
    }

    public void setEndDrawable(Drawable drawable) {
        setCompoundDrawables((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        if (this.mIconColor != null) {
            m3248();
            setDrawableTint(this.mIconColor.intValue());
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.mForeground;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.mForeground);
            }
            this.mForeground = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
            }
            requestLayout();
            invalidate();
        }
    }

    public void setForegroundResource(int i2) {
        setForeground(getContext().getResources().getDrawable(i2));
    }

    public void setStartDrawable(int i2) {
        setCompoundDrawables(i2, 0, 0, 0);
        if (this.mIconColor != null) {
            m3248();
            setDrawableTint(this.mIconColor.intValue());
        }
    }

    public void setStartDrawable(Drawable drawable) {
        setCompoundDrawables(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        if (this.mIconColor != null) {
            m3248();
            setDrawableTint(this.mIconColor.intValue());
        }
    }

    public void setTextIfChanged(CharSequence charSequence) {
        if (d43.m4681(charSequence, getText())) {
            return;
        }
        setText(charSequence);
    }

    public void setTextWithVisibility(CharSequence charSequence) {
        setTextIfChanged(charSequence);
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        if (getVisibility() != i2) {
            setVisibility(i2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mForeground;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3247(Context context, AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5860, i2, 0);
        try {
            this.backgroundInit = false;
            try {
                Integer customTextColor = getCustomTextColor(context);
                this.mColor = customTextColor;
                if (customTextColor != null) {
                    setTextColor(customTextColor.intValue());
                } else {
                    this.mColor = Integer.valueOf(getTextColors().getDefaultColor());
                }
            } catch (Throwable unused) {
            }
            try {
                Integer customIconColor = getCustomIconColor(context);
                this.mIconColor = customIconColor;
                if (customIconColor != null) {
                    m3248();
                    setDrawableTint(this.mIconColor.intValue());
                }
            } catch (Throwable unused2) {
            }
            this.mHeightPercent = obtainStyledAttributes.getFloat(1, this.mHeightPercent);
            this.mWidthPercent = obtainStyledAttributes.getFloat(2, this.mWidthPercent);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            if (drawable != null) {
                setForeground(drawable);
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m3248() {
        try {
            for (Drawable drawable : getDrawables()) {
                if (drawable != null) {
                    drawable.mutate();
                }
            }
        } catch (Throwable unused) {
        }
    }
}
