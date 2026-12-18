package toan.android.floatingactionmenu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.content.ContextCompat;
import com.turbr00t.idm.R;
import i.d43;
import i.k02;
import i.ll0;
import i.ml0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class FloatingActionButton extends AppCompatImageButton {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f18677;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Drawable f18678;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f18679;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f18680;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f18681;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f18682;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f18683;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public float f18684;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f18685;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public float f18686;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public boolean f18687;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f18688;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f18689;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public float f18690;

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18689 = -1;
        m11198(context, attributeSet);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f18689 = -1;
        m11198(context, attributeSet);
    }

    private void setBackgroundCompat(Drawable drawable) {
        setBackground(drawable);
    }

    public int getColorDisabled() {
        return this.f18683;
    }

    public int getColorNormal() {
        return this.f18680;
    }

    public int getColorPressed() {
        return this.f18681;
    }

    public int getFABType() {
        return this.f18689;
    }

    public TextView getLabelView() {
        return (TextView) getTag(R.id.fab_label);
    }

    public int getSize() {
        return this.f18679;
    }

    public String getTitle() {
        return this.f18682;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int i4 = this.f18685;
        setMeasuredDimension(i4, i4);
    }

    public void setColorDisabled(int i2) {
        if (this.f18683 != i2) {
            this.f18683 = i2;
            mo7549(getContext());
        }
    }

    public void setColorDisabledResId(int i2) {
        setColorDisabled(ContextCompat.getColor(getContext(), i2));
    }

    public void setColorNormal(int i2) {
        if (this.f18680 != i2) {
            this.f18680 = i2;
            mo7549(getContext());
        }
    }

    public void setColorNormalResId(int i2) {
        setColorNormal(ContextCompat.getColor(getContext(), i2));
    }

    public void setColorPressed(int i2) {
        if (this.f18681 != i2) {
            this.f18681 = i2;
            mo7549(getContext());
        }
    }

    public void setColorPressedResId(int i2) {
        setColorPressed(ContextCompat.getColor(getContext(), i2));
    }

    public void setIcon(int i2) {
        if (this.f18677 != i2) {
            this.f18677 = i2;
            this.f18678 = null;
            mo7549(getContext());
        }
    }

    public void setIconDrawable(Drawable drawable) {
        if (this.f18678 != drawable) {
            this.f18677 = 0;
            this.f18678 = drawable;
            mo7549(getContext());
        }
    }

    public void setStrokeVisible(boolean z) {
        if (this.f18687 != z) {
            this.f18687 = z;
            mo7549(getContext());
        }
    }

    public void setTitle(String str) {
        this.f18682 = str;
        TextView labelView = getLabelView();
        if (labelView != null) {
            labelView.setText(str);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i2) {
        TextView labelView = getLabelView();
        if (labelView != null) {
            labelView.setVisibility(i2);
        }
        super.setVisibility(i2);
    }

    /* renamed from: ۦۖۢ */
    public void mo7549(Context context) {
        Drawable colorDrawable;
        float dimension = context.getResources().getDimension(R.dimen.fab_stroke_width);
        float f = dimension / 2.0f;
        try {
            colorDrawable = ContextCompat.getDrawable(context, this.f18679 == 0 ? R.drawable.fab_bg_normal : R.drawable.fab_bg_mini);
        } catch (Throwable th) {
            th.printStackTrace();
            colorDrawable = new ColorDrawable(0);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, m11197(dimension, this.f18683));
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, m11197(dimension, this.f18681));
        stateListDrawable.addState(new int[0], m11197(dimension, this.f18680));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        paint.setAntiAlias(true);
        paint.setStrokeWidth(dimension);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16777216);
        paint.setAlpha(5);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{colorDrawable, stateListDrawable, shapeDrawable, mo7550(context)});
        int dimension2 = ((int) (this.f18690 - context.getResources().getDimension(this.f18679 == 1 ? R.dimen.fab_icon_size_mini : R.dimen.fab_icon_size))) / 2;
        float f2 = this.f18686;
        int i2 = (int) f2;
        float f3 = this.f18684;
        int i3 = (int) (f2 - f3);
        int i4 = (int) (f2 + f3);
        layerDrawable.setLayerInset(1, i2, i3, i2, i4);
        int i5 = (int) (i2 - f);
        layerDrawable.setLayerInset(2, i5, (int) (i3 - f), i5, (int) (i4 - f));
        int i6 = i2 + dimension2;
        layerDrawable.setLayerInset(3, i6, i3 + dimension2, i6, i4 + dimension2);
        setBackgroundCompat(layerDrawable);
    }

    /* renamed from: ۦۖۨ */
    public Drawable mo7550(Context context) {
        Drawable drawable = this.f18678;
        if (drawable != null) {
            return drawable;
        }
        int i2 = this.f18677;
        return i2 != 0 ? ContextCompat.getDrawable(context, i2) : new ColorDrawable(0);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final LayerDrawable m11197(float f, int i2) {
        Drawable drawable;
        int alpha = Color.alpha(i2);
        int rgb = Color.rgb(Color.red(i2), Color.green(i2), Color.blue(i2));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        paint.setAntiAlias(true);
        paint.setColor(rgb);
        if (this.f18687) {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
            Color.colorToHSV(rgb, r2);
            float[] fArr = {0.0f, 0.0f, Math.min(fArr[2] * 0.9f, 1.0f)};
            int HSVToColor = Color.HSVToColor(Color.alpha(rgb), fArr);
            int argb = Color.argb(Color.alpha(HSVToColor) / 2, Color.red(HSVToColor), Color.green(HSVToColor), Color.blue(HSVToColor));
            Color.colorToHSV(rgb, r1);
            float[] fArr2 = {0.0f, 0.0f, Math.min(fArr2[2] * 1.1f, 1.0f)};
            int HSVToColor2 = Color.HSVToColor(Color.alpha(rgb), fArr2);
            int argb2 = Color.argb(Color.alpha(HSVToColor2) / 2, Color.red(HSVToColor2), Color.green(HSVToColor2), Color.blue(HSVToColor2));
            Paint paint2 = shapeDrawable2.getPaint();
            paint2.setAntiAlias(true);
            paint2.setStrokeWidth(f);
            paint2.setStyle(Paint.Style.STROKE);
            shapeDrawable2.setShaderFactory(new ll0(HSVToColor2, argb2, rgb, argb, HSVToColor));
            drawable = shapeDrawable2;
        } else {
            drawable = new ColorDrawable(0);
        }
        Drawable[] drawableArr = {shapeDrawable, drawable};
        LayerDrawable layerDrawable = (alpha == 255 || !this.f18687) ? new LayerDrawable(drawableArr) : new ml0(alpha, drawableArr);
        int i3 = (int) (f / 2.0f);
        layerDrawable.setLayerInset(1, i3, i3, i3, i3);
        return layerDrawable;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m11198(Context context, AttributeSet attributeSet) {
        int i2 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k02.f8088, 0, 0);
        int i3 = obtainStyledAttributes.getInt(16, -1);
        this.f18689 = i3;
        Integer num = null;
        if (i3 == 1) {
            num = d43.m4567(context).m7867(null);
        } else if (i3 == 2) {
            num = d43.m4567(context).m7868(null);
        } else if (i3 == 3) {
            num = d43.m4567(context).m7865(null);
        }
        this.f18680 = num != null ? num.intValue() : obtainStyledAttributes.getColor(10, ContextCompat.getColor(context, R.color.default_normal));
        this.f18681 = num != null ? num.intValue() : obtainStyledAttributes.getColor(11, ContextCompat.getColor(context, R.color.default_pressed));
        this.f18683 = obtainStyledAttributes.getColor(9, ContextCompat.getColor(context, R.color.default_disabled));
        this.f18679 = obtainStyledAttributes.getInt(13, -1);
        this.f18677 = obtainStyledAttributes.getResourceId(12, 0);
        this.f18682 = obtainStyledAttributes.getString(15);
        this.f18687 = obtainStyledAttributes.getBoolean(14, true);
        this.f18688 = obtainStyledAttributes.getResourceId(8, 0);
        obtainStyledAttributes.recycle();
        int i4 = this.f18679;
        if (i4 == -1) {
            Configuration configuration = context.getResources().getConfiguration();
            if (Math.max(configuration.screenWidthDp, configuration.screenHeightDp) < 470) {
                this.f18679 = 1;
                i2 = 1;
            } else {
                this.f18679 = 0;
            }
        } else {
            i2 = i4;
        }
        this.f18690 = context.getResources().getDimension(i2 == 0 ? R.dimen.fab_size_normal : R.dimen.fab_size_mini);
        this.f18686 = context.getResources().getDimension(R.dimen.fab_shadow_radius);
        this.f18684 = context.getResources().getDimension(R.dimen.fab_shadow_offset);
        this.f18685 = (int) ((this.f18686 * 2.0f) + this.f18690);
        mo7549(context);
    }
}
