package idm.internet.download.manager;

import android.content.Context;
import android.content.res.Resources;
import android.preference.Preference;
import android.util.AttributeSet;
import android.view.View;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.LTextView;
import com.turbr00t.idm.R;
import i.d43;
import i.lx1;
import i.rz0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class EPreference extends Preference implements lx1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Resources.Theme f17768;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f17769;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public EImageView f17770;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ETextView f17771;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public View f17772;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public LTextView f17773;

    public EPreference(Context context) {
        super(context);
        this.f17769 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    public EPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17769 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    public EPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17769 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    public EPreference(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f17769 = false;
        setLayoutResource(R.layout.preference_layout);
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
        this.f17772 = view;
        this.f17770 = (EImageView) view.findViewById(android.R.id.icon);
        this.f17771 = (ETextView) view.findViewById(android.R.id.title);
        this.f17773 = (LTextView) view.findViewById(android.R.id.summary);
        this.f17771.setSingleLine(false);
        if (d43.m4567(getContext()).m7923()) {
            Integer m7838 = d43.m4567(getContext()).m7838(null);
            Integer m7877 = d43.m4567(getContext()).m7877(null);
            int i2 = d43.m4567(getContext()).f11018;
            int m4259 = d43.m4259(m7877, m7838, i2);
            int m4510 = d43.m4510(m7877, m7838, i2);
            this.f17770.m3236(isEnabled(), m4259);
            this.f17771.setEnabled(isEnabled(), m4259);
            this.f17773.setEnabled(isEnabled(), m4510);
        }
        if (this.f17769) {
            this.f17769 = false;
            rz0.m9017(this.f17768, this.f17772);
        }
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
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        try {
            if (d43.m4567(getContext()).m7923()) {
                Integer m7838 = d43.m4567(getContext()).m7838(null);
                Integer m7877 = d43.m4567(getContext()).m7877(null);
                int i2 = d43.m4567(getContext()).f11018;
                int m4259 = d43.m4259(m7877, m7838, i2);
                int m4510 = d43.m4510(m7877, m7838, i2);
                this.f17770.m3236(z, m4259);
                this.f17771.setEnabled(z, m4259);
                this.f17773.setEnabled(z, m4510);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // i.lx1
    /* renamed from: ۦۖ۫ */
    public final void mo7044(Resources.Theme theme) {
        View view = this.f17772;
        if (view != null) {
            this.f17769 = false;
            rz0.m9017(theme, view);
        } else {
            this.f17769 = true;
            this.f17768 = theme;
        }
    }
}
