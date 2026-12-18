package idm.internet.download.manager;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.preference.Preference;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.LTextView;
import com.turbr00t.idm.R;
import i.d43;
import i.lx1;
import i.n2;
import i.rz0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ESwitchPreference extends Preference implements Preference.OnPreferenceClickListener, View.OnClickListener, lx1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Preference.OnPreferenceClickListener f17776;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Preference.OnPreferenceChangeListener f17777;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f17778;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ESwitch f17779;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public EImageView f17780;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public LTextView f17781;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ETextView f17782;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public Boolean f17783;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f17784;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f17785;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public CharSequence f17786;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public n2 f17787;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public View f17788;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public Resources.Theme f17789;

    public ESwitchPreference(Context context) {
        super(context);
        this.f17785 = false;
        this.f17783 = null;
        setLayoutResource(R.layout.switch_view_layout);
        super.setOnPreferenceClickListener(this);
    }

    public ESwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17785 = false;
        this.f17783 = null;
        setLayoutResource(R.layout.switch_view_layout);
        super.setOnPreferenceClickListener(this);
    }

    public ESwitchPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17785 = false;
        this.f17783 = null;
        setLayoutResource(R.layout.switch_view_layout);
        super.setOnPreferenceClickListener(this);
    }

    public ESwitchPreference(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f17785 = false;
        this.f17783 = null;
        setLayoutResource(R.layout.switch_view_layout);
        super.setOnPreferenceClickListener(this);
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
    public final void onBindView(View view) {
        super.onBindView(view);
        this.f17788 = view;
        this.f17779 = (ESwitch) view.findViewById(R.id.switchWidget);
        this.f17780 = (EImageView) view.findViewById(android.R.id.icon);
        this.f17782 = (ETextView) view.findViewById(android.R.id.title);
        this.f17781 = (LTextView) view.findViewById(android.R.id.summary);
        this.f17779.setOnClickListener(this);
        EImageView eImageView = (EImageView) view.findViewById(R.id.action);
        if (eImageView != null) {
            if (this.f17787 != null) {
                TypedValue typedValue = new TypedValue();
                if (view.getContext().getTheme().resolveAttribute(this.f17784, typedValue, true)) {
                    eImageView.setImageResource(typedValue.resourceId);
                }
                eImageView.setContentDescription(this.f17786);
                eImageView.setOnClickListener(this.f17787);
                eImageView.setVisibility(0);
            } else {
                eImageView.setVisibility(8);
            }
        }
        Boolean bool = this.f17783;
        ESwitch eSwitch = this.f17779;
        if (bool != null) {
            eSwitch.setChecked(bool.booleanValue());
            this.f17783 = null;
        } else {
            eSwitch.setChecked(getPersistedBoolean(this.f17778));
        }
        this.f17782.setSingleLine(false);
        notifyDependencyChange(shouldDisableDependents());
        if (d43.m4567(getContext()).m7923()) {
            Integer m7838 = d43.m4567(getContext()).m7838(null);
            Integer m7877 = d43.m4567(getContext()).m7877(null);
            int i2 = d43.m4567(getContext()).f11018;
            int m4259 = d43.m4259(m7877, m7838, i2);
            int m4510 = d43.m4510(m7877, m7838, i2);
            this.f17779.m3243(m4510, isEnabled());
            this.f17780.m3236(isEnabled(), m4259);
            this.f17782.setEnabled(isEnabled(), m4259);
            this.f17781.setEnabled(isEnabled(), m4510);
        }
        if (this.f17785) {
            this.f17785 = false;
            rz0.m9017(this.f17789, this.f17788);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f17779.setChecked(((ESwitch) view).isChecked());
        Preference.OnPreferenceClickListener onPreferenceClickListener = this.f17776;
        if (onPreferenceClickListener == null || !onPreferenceClickListener.onPreferenceClick(this)) {
            boolean isChecked = this.f17779.isChecked();
            notifyChanged();
            persistBoolean(isChecked);
            notifyDependencyChange(m10717(isChecked));
            Preference.OnPreferenceChangeListener onPreferenceChangeListener = this.f17777;
            if (onPreferenceChangeListener != null) {
                onPreferenceChangeListener.onPreferenceChange(this, Boolean.valueOf(this.f17779.isChecked()));
            }
        }
    }

    @Override // android.preference.Preference
    public final Object onGetDefaultValue(TypedArray typedArray, int i2) {
        boolean z = typedArray.getBoolean(i2, false);
        this.f17778 = z;
        return Boolean.valueOf(z);
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        this.f17779.setChecked(!r3.isChecked());
        Preference.OnPreferenceClickListener onPreferenceClickListener = this.f17776;
        if (onPreferenceClickListener == null || !onPreferenceClickListener.onPreferenceClick(this)) {
            boolean isChecked = this.f17779.isChecked();
            notifyChanged();
            persistBoolean(isChecked);
            notifyDependencyChange(m10717(isChecked));
            Preference.OnPreferenceChangeListener onPreferenceChangeListener = this.f17777;
            if (onPreferenceChangeListener != null) {
                onPreferenceChangeListener.onPreferenceChange(this, Boolean.valueOf(this.f17779.isChecked()));
            }
        }
        return true;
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
        super.setDefaultValue(obj);
        this.f17778 = (obj == null || !(obj instanceof Boolean)) ? false : ((Boolean) obj).booleanValue();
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
                this.f17779.m3243(m4510, z);
                this.f17780.m3236(z, m4259);
                this.f17782.setEnabled(z, m4259);
                this.f17781.setEnabled(z, m4510);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.preference.Preference
    public final void setOnPreferenceChangeListener(Preference.OnPreferenceChangeListener onPreferenceChangeListener) {
        this.f17777 = onPreferenceChangeListener;
    }

    @Override // android.preference.Preference
    public final void setOnPreferenceClickListener(Preference.OnPreferenceClickListener onPreferenceClickListener) {
        this.f17776 = onPreferenceClickListener;
    }

    @Override // android.preference.Preference
    public final boolean shouldDisableDependents() {
        ESwitch eSwitch = this.f17779;
        return eSwitch == null ? super.shouldDisableDependents() : m10717(eSwitch.isChecked());
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m10717(boolean z) {
        if (getKey().equals("use_random_port")) {
            if (!z || !isEnabled()) {
                return false;
            }
        } else if (z && isEnabled()) {
            return false;
        }
        return true;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10718(boolean z) {
        ESwitch eSwitch = this.f17779;
        if (eSwitch == null) {
            this.f17783 = Boolean.valueOf(z);
            return;
        }
        eSwitch.setChecked(z);
        notifyChanged();
        persistBoolean(z);
        notifyDependencyChange(m10717(z));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m10719() {
        ESwitch eSwitch = this.f17779;
        return eSwitch == null ? getPersistedBoolean(this.f17778) : eSwitch.isChecked();
    }

    @Override // i.lx1
    /* renamed from: ۦۖ۫ */
    public final void mo7044(Resources.Theme theme) {
        View view = this.f17788;
        if (view != null) {
            this.f17785 = false;
            rz0.m9017(theme, view);
        } else {
            this.f17785 = true;
            this.f17789 = theme;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m10720(String str, n2 n2Var) {
        this.f17784 = R.attr.shareIcon;
        this.f17786 = str;
        this.f17787 = n2Var;
        notifyChanged();
    }
}
