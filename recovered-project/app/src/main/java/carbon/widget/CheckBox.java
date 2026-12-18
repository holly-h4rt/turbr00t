package carbon.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;
import i.a02;
import i.bq;
import i.d43;
import i.ox0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CheckBox extends AppCompatCheckBox {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f1738;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final bq f1739;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f1740;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ColorStateList f1741;

    public CheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CheckBox(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        int i3;
        ColorStateList colorStateList;
        Integer m7879;
        this.f1740 = false;
        if (isInEditMode()) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a02.f2465, i2, 0);
        bq bqVar = new bq(context, com.turbr00t.idm.R.raw.carbon_checkbox_checked, com.turbr00t.idm.R.raw.carbon_checkbox_unchecked, com.turbr00t.idm.R.raw.carbon_checkbox_filled, new PointF(-0.09f, 0.11f));
        this.f1739 = bqVar;
        setButtonDrawable(context.getResources().getDrawable(R.color.transparent));
        setCompoundDrawablesWithIntrinsicBounds(bqVar, (Drawable) null, (Drawable) null, (Drawable) null);
        Integer m7844 = d43.m4567(context).m7844(null);
        if (m7844 != null) {
            i3 = m7844.intValue();
        } else {
            if (attributeSet != null && !d43.m4749(attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "carbon_checkColor"))) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
                this.f1741 = colorStateList;
                if (colorStateList != null) {
                    bqVar.m3812(colorStateList);
                }
                m7879 = d43.m4567(context).m7879(null);
                if (m7879 == null) {
                    this.f1738 = m7879.intValue();
                    setTextColor(m7879.intValue());
                } else {
                    this.f1738 = getTextColors().getDefaultColor();
                }
                setCheckedImmediate(isChecked());
                obtainStyledAttributes.recycle();
            }
            i3 = d43.m4716(context) ? -8336444 : -8497214;
        }
        colorStateList = ColorStateList.valueOf(i3);
        this.f1741 = colorStateList;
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
        bq bqVar = this.f1739;
        bqVar.f3358 = z;
        bqVar.f3372 = System.currentTimeMillis() - 200;
        bqVar.invalidateSelf();
    }

    public final void setCheckedProgrammatically(boolean z) {
        this.f1740 = true;
        setChecked(z);
        this.f1740 = false;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2623(boolean z, int i2) {
        try {
            super.setEnabled(z);
            bq bqVar = this.f1739;
            if (z) {
                ColorStateList colorStateList = this.f1741;
                if (colorStateList != null) {
                    bqVar.m3812(colorStateList);
                }
                setTextColor(this.f1738);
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

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2624(int i2) {
        try {
            ColorStateList valueOf = ColorStateList.valueOf(i2);
            this.f1741 = valueOf;
            if (valueOf != null) {
                this.f1739.m3812(valueOf);
            }
            setCheckedImmediate(isChecked());
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m2625() {
        return getVisibility() == 0 && !isChecked();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2626(Context context, boolean z) {
        int m4259;
        try {
            super.setEnabled(z);
            bq bqVar = this.f1739;
            if (z) {
                ColorStateList colorStateList = this.f1741;
                if (colorStateList != null) {
                    bqVar.m3812(colorStateList);
                }
                m4259 = this.f1738;
            } else {
                ox0 m4567 = d43.m4567(context);
                getContext();
                m4259 = d43.m4259(d43.m4567(context).m7877(null), m4567.m7837(getParent()), d43.m4567(context).f11018);
                bqVar.m3812(ColorStateList.valueOf(m4259));
            }
            setTextColor(m4259);
            setCheckedImmediate(isChecked());
        } catch (Exception unused) {
        }
    }
}
