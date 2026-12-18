package com.jaredrummler.android.colorpicker;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.Toast;
import com.google.android.flexbox.FlexItem;
import i.f02;
import i.i63;
import i.jk;
import i.lt2;
import i.q5;
import i.u53;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ColorPanelView extends View {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Paint f2227;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Rect f2228;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public Rect f2229;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public q5 f2230;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Paint f2231;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Paint f2232;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Paint f2233;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f2234;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f2235;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final int f2236;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f2237;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public RectF f2238;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final boolean f2239;

    public ColorPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorPanelView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2238 = new RectF();
        this.f2234 = -9539986;
        this.f2235 = -16777216;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f02.f5298);
        this.f2237 = obtainStyledAttributes.getInt(1, 1);
        boolean z = obtainStyledAttributes.getBoolean(2, false);
        this.f2239 = z;
        if (z && this.f2237 != 1) {
            jk.m6318("Color preview is only available in circle mode");
            throw null;
        }
        this.f2234 = obtainStyledAttributes.getColor(0, -9539986);
        obtainStyledAttributes.recycle();
        if (this.f2234 == -9539986) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(new TypedValue().data, new int[]{R.attr.textColorSecondary});
            this.f2234 = obtainStyledAttributes2.getColor(0, this.f2234);
            obtainStyledAttributes2.recycle();
        }
        this.f2236 = lt2.m6860(context, 1.0f);
        Paint paint = new Paint();
        this.f2231 = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f2233 = paint2;
        paint2.setAntiAlias(true);
        if (z) {
            this.f2227 = new Paint();
        }
        if (this.f2237 == 1) {
            Bitmap bitmap = ((BitmapDrawable) context.getResources().getDrawable(com.turbr00t.idm.R.drawable.cpv_alpha)).getBitmap();
            Paint paint3 = new Paint();
            this.f2232 = paint3;
            paint3.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint3.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        }
    }

    public int getBorderColor() {
        return this.f2234;
    }

    public int getColor() {
        return this.f2235;
    }

    public int getShape() {
        return this.f2237;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i2 = this.f2234;
        Paint paint = this.f2231;
        paint.setColor(i2);
        int i3 = this.f2235;
        Paint paint2 = this.f2233;
        paint2.setColor(i3);
        int i4 = this.f2237;
        int i5 = this.f2236;
        if (i4 == 0) {
            if (i5 > 0) {
                canvas.drawRect(this.f2228, paint);
            }
            q5 q5Var = this.f2230;
            if (q5Var != null) {
                q5Var.draw(canvas);
            }
            canvas.drawRect(this.f2229, paint2);
            return;
        }
        if (i4 == 1) {
            int measuredWidth = getMeasuredWidth() / 2;
            if (i5 > 0) {
                canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth, paint);
            }
            if (Color.alpha(this.f2235) < 255) {
                canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth - i5, this.f2232);
            }
            if (!this.f2239) {
                canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth - i5, paint2);
            } else {
                canvas.drawArc(this.f2238, 90.0f, 180.0f, true, this.f2227);
                canvas.drawArc(this.f2238, 270.0f, 180.0f, true, this.f2233);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int measuredWidth;
        int measuredWidth2;
        int i4 = this.f2237;
        if (i4 == 0) {
            measuredWidth = View.MeasureSpec.getSize(i2);
            measuredWidth2 = View.MeasureSpec.getSize(i3);
        } else if (i4 != 1) {
            super.onMeasure(i2, i3);
            return;
        } else {
            super.onMeasure(i2, i2);
            measuredWidth = getMeasuredWidth();
            measuredWidth2 = getMeasuredWidth();
        }
        setMeasuredDimension(measuredWidth, measuredWidth2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f2235 = bundle.getInt("color");
            parcelable = bundle.getParcelable("instanceState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("color", this.f2235);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        int i6 = this.f2237;
        boolean z = this.f2239;
        if (i6 == 0 || z) {
            Rect rect = new Rect();
            this.f2228 = rect;
            rect.left = getPaddingLeft();
            this.f2228.right = i2 - getPaddingRight();
            this.f2228.top = getPaddingTop();
            this.f2228.bottom = i3 - getPaddingBottom();
            Rect rect2 = this.f2228;
            int i7 = this.f2236;
            int i8 = rect2.left + i7;
            int i9 = rect2.top + i7;
            int i10 = rect2.bottom - i7;
            int i11 = rect2.right - i7;
            if (z) {
                this.f2238 = new RectF(i8, i9, i11, i10);
                return;
            }
            this.f2229 = new Rect(i8, i9, i11, i10);
            q5 q5Var = new q5(lt2.m6860(getContext(), 4.0f));
            this.f2230 = q5Var;
            q5Var.setBounds(Math.round(this.f2229.left), Math.round(this.f2229.top), Math.round(this.f2229.right), Math.round(this.f2229.bottom));
        }
    }

    public void setBorderColor(int i2) {
        this.f2234 = i2;
        invalidate();
    }

    public void setColor(int i2) {
        this.f2235 = i2;
        invalidate();
    }

    public void setOriginalColor(int i2) {
        Paint paint = this.f2227;
        if (paint != null) {
            paint.setColor(i2);
        }
    }

    public void setShape(int i2) {
        this.f2237 = i2;
        invalidate();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3228() {
        int[] iArr = new int[2];
        Rect rect = new Rect();
        getLocationOnScreen(iArr);
        getWindowVisibleDisplayFrame(rect);
        Context context = getContext();
        int width = getWidth();
        int height = getHeight();
        int i2 = (height / 2) + iArr[1];
        int i3 = (width / 2) + iArr[0];
        u53 u53Var = i63.f7043;
        if (getLayoutDirection() == 0) {
            i3 = context.getResources().getDisplayMetrics().widthPixels - i3;
        }
        StringBuilder sb = new StringBuilder("#");
        int alpha = Color.alpha(this.f2235);
        int i4 = this.f2235;
        sb.append((alpha != 255 ? Integer.toHexString(i4) : String.format("%06X", Integer.valueOf(i4 & FlexItem.MAX_SIZE))).toUpperCase(Locale.ENGLISH));
        Toast makeText = Toast.makeText(context, sb.toString(), 0);
        if (i2 < rect.height()) {
            makeText.setGravity(8388661, i3, (iArr[1] + height) - rect.top);
        } else {
            makeText.setGravity(81, 0, height);
        }
        makeText.show();
    }
}
