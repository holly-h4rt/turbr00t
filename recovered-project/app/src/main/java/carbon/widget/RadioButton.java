package carbon.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import i.a02;
import i.bq;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RadioButton extends AppCompatRadioButton {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f1742;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final bq f1743;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ColorStateList f1744;

    public RadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RadioButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        int i3;
        ColorStateList colorStateList;
        Integer m7879;
        if (isInEditMode()) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a02.f2464, i2, 0);
        bq bqVar = new bq(context, com.turbr00t.idm.R.raw.carbon_radiobutton_checked, com.turbr00t.idm.R.raw.carbon_radiobutton_unchecked, com.turbr00t.idm.R.raw.carbon_radiobutton_filled, new PointF(0.0f, 0.0f));
        this.f1743 = bqVar;
        setButtonDrawable(context.getResources().getDrawable(R.color.transparent));
        setCompoundDrawablesWithIntrinsicBounds(bqVar, (Drawable) null, (Drawable) null, (Drawable) null);
        Integer m7844 = d43.m4567(context).m7844(null);
        if (m7844 != null) {
            i3 = m7844.intValue();
        } else {
            if (attributeSet != null && !d43.m4749(attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "carbon_radioColor"))) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
                this.f1744 = colorStateList;
                if (colorStateList != null) {
                    bqVar.m3812(colorStateList);
                }
                m7879 = d43.m4567(context).m7879(null);
                if (m7879 == null) {
                    this.f1742 = m7879.intValue();
                    setTextColor(m7879.intValue());
                } else {
                    this.f1742 = getTextColors().getDefaultColor();
                }
                setCheckedImmediate(isChecked());
                obtainStyledAttributes.recycle();
            }
            i3 = d43.m4716(context) ? -8336444 : -8497214;
        }
        colorStateList = ColorStateList.valueOf(i3);
        this.f1744 = colorStateList;
        if (colorStateList != null) {
        }
        m7879 = d43.m4567(context).m7879(null);
        if (m7879 == null) {
        }
        setCheckedImmediate(isChecked());
        obtainStyledAttributes.recycle();
    }

    public void setCheckedImmediate(boolean z) {
        super.setChecked(z);
        bq bqVar = this.f1743;
        bqVar.f3358 = z;
        bqVar.f3372 = System.currentTimeMillis() - 200;
        bqVar.invalidateSelf();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2627(boolean z, int i2) {
        try {
            super.setEnabled(z);
            bq bqVar = this.f1743;
            if (z) {
                ColorStateList colorStateList = this.f1744;
                if (colorStateList != null) {
                    bqVar.m3812(colorStateList);
                }
                setTextColor(this.f1742);
            } else {
                ColorStateList valueOf = ColorStateList.valueOf(i2);
                if (valueOf != null) {
                    bqVar.m3812(valueOf);
                }
                setTextColor(i2);
            }
            setCheckedImmediate(isChecked());
        } catch (Exception unused) {
        }
    }
}
