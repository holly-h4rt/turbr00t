package idm.internet.download.manager;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.preference.ListPreference;
import android.preference.PreferenceManager;
import android.util.AttributeSet;
import android.view.View;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.LTextView;
import com.turbr00t.idm.R;
import i.d43;
import i.ei1;
import i.lx1;
import i.mi1;
import i.rz0;
import i.xd0;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class EListPreference extends ListPreference implements lx1 {

    /* renamed from: ۥۡ۬ۗ */
    public View f17761;

    /* renamed from: ۦۖۖ */
    public Resources.Theme f17762;

    /* renamed from: ۦۖۗ */
    public boolean f17763;

    /* renamed from: ۦۖۘ */
    public mi1 f17764;

    /* renamed from: ۦۖۙ */
    public EImageView f17765;

    /* renamed from: ۦۖۜ */
    public LTextView f17766;

    /* renamed from: ۦۖ۟ */
    public ETextView f17767;

    public EListPreference(Context context) {
        super(context);
        this.f17763 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    public EListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17763 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    public EListPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17763 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    public EListPreference(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f17763 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    @Override // android.preference.DialogPreference
    public final Dialog getDialog() {
        return this.f17764;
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
        this.f17761 = view;
        this.f17765 = (EImageView) view.findViewById(android.R.id.icon);
        this.f17767 = (ETextView) view.findViewById(android.R.id.title);
        this.f17766 = (LTextView) view.findViewById(android.R.id.summary);
        this.f17767.setSingleLine(false);
        if (d43.m4567(getContext()).m7923()) {
            Integer m7838 = d43.m4567(getContext()).m7838(null);
            Integer m7877 = d43.m4567(getContext()).m7877(null);
            int i2 = d43.m4567(getContext()).f11018;
            int m4259 = d43.m4259(m7877, m7838, i2);
            int m4510 = d43.m4510(m7877, m7838, i2);
            this.f17765.m3236(isEnabled(), m4259);
            this.f17767.setEnabled(isEnabled(), m4259);
            this.f17766.setEnabled(isEnabled(), m4510);
        }
        if (this.f17763) {
            this.f17763 = false;
            rz0.m9017(this.f17762, this.f17761);
        }
    }

    @Override // android.preference.ListPreference, android.preference.Preference
    public final void onSetInitialValue(boolean z, Object obj) {
        setValue(getPersistedString((String) obj));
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
                this.f17765.m3236(z, m4259);
                this.f17767.setEnabled(z, m4259);
                this.f17766.setEnabled(z, m4510);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.preference.DialogPreference
    public final void showDialog(Bundle bundle) {
        ei1 content = new ei1(getContext()).title(d43.m4425(getDialogTitle(), getTitle())).icon(getDialogIcon()).positiveText(getPositiveButtonText()).negativeText(getNegativeButtonText()).items(getEntries()).itemsCallbackSingleChoice(findIndexOfValue(getValue()), new xd0(this)).onPositive(new xd0(this)).dismissListener(this).content(getDialogMessage());
        PreferenceManager preferenceManager = getPreferenceManager();
        try {
            Method declaredMethod = preferenceManager.getClass().getDeclaredMethod("registerOnActivityDestroyListener", PreferenceManager.OnActivityDestroyListener.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(preferenceManager, this);
        } catch (Throwable unused) {
        }
        mi1 build = content.build();
        this.f17764 = build;
        if (bundle != null) {
            build.onRestoreInstanceState(bundle);
        }
        this.f17764.show();
    }

    @Override // i.lx1
    /* renamed from: ۦۖ۫ */
    public final void mo7044(Resources.Theme theme) {
        View view = this.f17761;
        if (view != null) {
            this.f17763 = false;
            rz0.m9017(theme, view);
        } else {
            this.f17763 = true;
            this.f17762 = theme;
        }
    }
}
