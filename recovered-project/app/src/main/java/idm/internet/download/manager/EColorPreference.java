package idm.internet.download.manager;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.preference.Preference;
import android.util.AttributeSet;
import android.view.View;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.LTextView;
import i.as;
import i.bs;
import i.cs;
import i.d43;
import i.f02;
import i.lx1;
import i.rz0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class EColorPreference extends Preference implements cs, lx1 {
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f17735;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public View f17736;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public Resources.Theme f17737;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public EImageView f17738;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ETextView f17739;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public View f17740;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public LTextView f17741;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f17742;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f17743;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f17744;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f17745;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f17746;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int[] f17747;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public boolean f17748;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f17749;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f17750;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f17751;

    public EColorPreference(Context context) {
        super(context);
        this.f17750 = false;
        m10712(null);
    }

    public EColorPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17750 = false;
        m10712(attributeSet);
    }

    public EColorPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17750 = false;
        m10712(attributeSet);
    }

    public EColorPreference(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f17750 = false;
        m10712(attributeSet);
    }

    @Override // android.preference.Preference
    public final boolean getPersistedBoolean(boolean z) {
        try {
            return d43.m4566(getContext()).m7605(getKey(), z);
        } catch (Throwable unused) {
            return z;
        }
    }

    @Override // android.preference.Preference
    public final float getPersistedFloat(float f) {
        try {
            return d43.m4566(getContext()).m7607(getKey(), f);
        } catch (Throwable unused) {
            return f;
        }
    }

    @Override // android.preference.Preference
    public final int getPersistedInt(int i2) {
        try {
            return d43.m4566(getContext()).m7600(i2, getKey());
        } catch (Throwable unused) {
            return i2;
        }
    }

    @Override // android.preference.Preference
    public final long getPersistedLong(long j) {
        try {
            return d43.m4566(getContext()).m7599(j, getKey());
        } catch (Throwable unused) {
            return j;
        }
    }

    @Override // android.preference.Preference
    public final String getPersistedString(String str) {
        try {
            return d43.m4566(getContext()).m7603(getKey(), str);
        } catch (Throwable unused) {
            return str;
        }
    }

    @Override // android.preference.Preference
    public final void onAttachedToActivity() {
        super.onAttachedToActivity();
        if (this.f17751) {
            bs bsVar = (bs) ((Activity) getContext()).getFragmentManager().findFragmentByTag("color_" + getKey());
            if (bsVar != null) {
                bsVar.f3389 = this;
            }
        }
    }

    @Override // android.preference.Preference
    public final void onBindView(View view) {
        super.onBindView(view);
        this.f17736 = view;
        this.f17738 = (EImageView) view.findViewById(R.id.icon);
        this.f17739 = (ETextView) view.findViewById(R.id.title);
        this.f17741 = (LTextView) view.findViewById(R.id.summary);
        this.f17740 = view.findViewById(com.turbr00t.idm.R.id.colorView);
        this.f17739.setSingleLine(false);
        if (d43.m4567(getContext()).m7923()) {
            Integer m7838 = d43.m4567(getContext()).m7838(null);
            Integer m7877 = d43.m4567(getContext()).m7877(null);
            int i2 = d43.m4567(getContext()).f11018;
            int m4259 = d43.m4259(m7877, m7838, i2);
            int m4510 = d43.m4510(m7877, m7838, i2);
            this.f17738.m3236(isEnabled(), m4259);
            this.f17739.setEnabled(isEnabled(), m4259);
            this.f17741.setEnabled(isEnabled(), m4510);
        }
        int m10711 = m10711(getPersistedString(this.f17735));
        this.f17741.setText(d43.m4568(m10711));
        m10710(m10711);
        ColorPanelView colorPanelView = (ColorPanelView) view.findViewById(com.turbr00t.idm.R.id.cpv_preference_preview_color_panel);
        if (colorPanelView != null) {
            colorPanelView.setColor(m10711);
        }
        if (this.f17750) {
            this.f17750 = false;
            rz0.m9017(this.f17737, this.f17736);
        }
    }

    @Override // android.preference.Preference
    public final void onClick() {
        super.onClick();
        int m10711 = m10711(getPersistedString(this.f17735));
        if (this.f17751) {
            as m3822 = bs.m3822();
            m3822.f2829 = this.f17745;
            m3822.f2830 = this.f17742;
            m3822.f2821 = this.f17743;
            m3822.f2831 = this.f17747;
            m3822.f2827 = this.f17744;
            m3822.f2828 = this.f17748;
            m3822.f2823 = this.f17749;
            m3822.f2825 = this.f17746;
            m3822.f2824 = m10711;
            bs m3546 = m3822.m3546();
            m3546.f3389 = this;
            m3546.show(((Activity) getContext()).getFragmentManager(), "color_" + getKey());
        }
    }

    @Override // i.cs
    public final void onColorSelected(int i2, int i3) {
        String m4568 = d43.m4568(i3);
        this.f17741.setText(m4568);
        m10710(i3);
        persistString(m4568);
        notifyChanged();
        callChangeListener(m4568);
    }

    @Override // i.cs
    public final void onDialogCancelClicked(int i2) {
    }

    @Override // i.cs
    public final void onDialogDismissed(int i2) {
    }

    @Override // android.preference.Preference
    public final Object onGetDefaultValue(TypedArray typedArray, int i2) {
        try {
            this.f17735 = typedArray.getString(i2);
        } catch (Throwable unused) {
        }
        return this.f17735;
    }

    @Override // android.preference.Preference
    public final boolean persistBoolean(boolean z) {
        try {
            return d43.m4566(getContext()).m7591(getKey(), z);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.preference.Preference
    public final boolean persistFloat(float f) {
        try {
            return d43.m4566(getContext()).m7597(getKey(), f);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.preference.Preference
    public final boolean persistInt(int i2) {
        try {
            return d43.m4566(getContext()).m7594(i2, getKey());
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.preference.Preference
    public final boolean persistLong(long j) {
        try {
            return d43.m4566(getContext()).m7598(j, getKey());
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.preference.Preference
    public final boolean persistString(String str) {
        try {
            return d43.m4566(getContext()).m7590(getKey(), str);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.preference.Preference
    public final void setDefaultValue(Object obj) {
        String valueOf;
        super.setDefaultValue(obj);
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    valueOf = String.valueOf(obj);
                    this.f17735 = valueOf;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        valueOf = "";
        this.f17735 = valueOf;
    }

    @Override // android.preference.Preference
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        try {
            if (d43.m4567(getContext()).m7923()) {
                Integer m7838 = d43.m4567(getContext()).m7838(null);
                Integer m7877 = d43.m4567(getContext()).m7877(null);
                int i2 = d43.m4567(getContext()).f11018;
                int m4259 = d43.m4259(m7877, m7838, i2);
                int m4510 = d43.m4510(m7877, m7838, i2);
                this.f17738.m3236(z, m4259);
                this.f17739.setEnabled(z, m4259);
                this.f17741.setEnabled(z, m4510);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10710(int i2) {
        View view = this.f17740;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        int m4383 = d43.m4383(getContext(), 36);
        gradientDrawable.setSize(m4383, m4383);
        gradientDrawable.setColor(i2);
        Integer m7838 = d43.m4567(getContext()).m7838(null);
        gradientDrawable.setStroke(1, (Color.alpha(i2) != 0 || m7838 == null ? !d43.m4712(i2, false) : !d43.m4712(m7838.intValue(), false)) ? -16777216 : -1);
        view.setBackgroundDrawable(gradientDrawable);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005b -> B:14:0x005d). Please report as a decompilation issue!!! */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m10711(String str) {
        int i2;
        try {
            if (!d43.m4749(str)) {
                return Color.parseColor(str);
            }
        } catch (Throwable unused) {
        }
        if (!d43.m4749(this.getKey())) {
            if (this.getKey().equals("idm_pref_overlay_text_color")) {
                i2 = -1;
            } else if (this.getKey().equals("idm_pref_background_color_overlay")) {
                i2 = this.getContext().getResources().getColor(com.turbr00t.idm.R.color.overlayBackground);
            } else if (this.getKey().equals("idm_pref_progressbar_color_overlay")) {
                i2 = this.getContext().getResources().getColor(com.turbr00t.idm.R.color.overlayProgressbar);
            }
            return i2;
        }
        i2 = -16777216;
        return i2;
    }

    @Override // i.lx1
    /* renamed from: ۦۖ۫ */
    public final void mo7044(Resources.Theme theme) {
        View view = this.f17736;
        if (view != null) {
            this.f17750 = false;
            rz0.m9017(theme, view);
        } else {
            this.f17750 = true;
            this.f17737 = theme;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m10712(AttributeSet attributeSet) {
        setLayoutResource(com.turbr00t.idm.R.layout.color_preference_layout);
        setPersistent(true);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f02.f5299);
        this.f17751 = obtainStyledAttributes.getBoolean(9, true);
        this.f17745 = obtainStyledAttributes.getInt(5, 1);
        this.f17743 = obtainStyledAttributes.getInt(3, 1);
        this.f17744 = obtainStyledAttributes.getBoolean(1, true);
        this.f17748 = obtainStyledAttributes.getBoolean(0, true);
        this.f17749 = obtainStyledAttributes.getBoolean(7, false);
        this.f17746 = obtainStyledAttributes.getBoolean(8, true);
        this.O = obtainStyledAttributes.getInt(6, 0);
        int resourceId = obtainStyledAttributes.getResourceId(2, 0);
        this.f17742 = obtainStyledAttributes.getResourceId(4, com.turbr00t.idm.R.string.cpv_default_title);
        if (resourceId != 0) {
            this.f17747 = getContext().getResources().getIntArray(resourceId);
        } else {
            this.f17747 = bs.f3385;
        }
        int i2 = this.f17743;
        int i3 = this.O;
        setWidgetLayoutResource(i2 == 1 ? i3 == 1 ? com.turbr00t.idm.R.layout.cpv_preference_circle_large : com.turbr00t.idm.R.layout.cpv_preference_circle : i3 == 1 ? com.turbr00t.idm.R.layout.cpv_preference_square_large : com.turbr00t.idm.R.layout.cpv_preference_square);
        obtainStyledAttributes.recycle();
    }
}
