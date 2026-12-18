package idm.internet.download.manager;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.preference.EditTextPreference;
import android.preference.PreferenceManager;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.LTextView;
import com.turbr00t.idm.R;
import i.d43;
import i.ei1;
import i.hi1;
import i.hq;
import i.lx1;
import i.mi1;
import i.mz;
import i.rz0;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class EEditTextPreference extends EditTextPreference implements lx1 {

    /* renamed from: ۥۡ۬ۗ */
    public String f17752;

    /* renamed from: ۦۖۖ */
    public View f17753;

    /* renamed from: ۦۖۗ */
    public Resources.Theme f17754;

    /* renamed from: ۦۖۘ */
    public mi1 f17755;

    /* renamed from: ۦۖۙ */
    public EImageView f17756;

    /* renamed from: ۦۖۜ */
    public LTextView f17757;

    /* renamed from: ۦۖ۟ */
    public ETextView f17758;

    /* renamed from: ۦۗ۫ */
    public boolean f17759;

    public EEditTextPreference(Context context) {
        super(context);
        this.f17759 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    public EEditTextPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17759 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    public EEditTextPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17759 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    public EEditTextPreference(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f17759 = false;
        setLayoutResource(R.layout.preference_layout);
    }

    @Override // android.preference.DialogPreference
    public final Dialog getDialog() {
        return this.f17755;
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
    public String getPersistedString(String str) {
        try {
            return d43.m4566(getContext()).m7603(getKey(), str);
        } catch (Throwable unused) {
            return str;
        }
    }

    @Override // android.preference.Preference
    public final void onBindView(View view) {
        super.onBindView(view);
        this.f17753 = view;
        this.f17756 = (EImageView) view.findViewById(android.R.id.icon);
        this.f17758 = (ETextView) view.findViewById(android.R.id.title);
        this.f17757 = (LTextView) view.findViewById(android.R.id.summary);
        this.f17758.setSingleLine(false);
        if (d43.m4567(getContext()).m7923()) {
            Integer m7838 = d43.m4567(getContext()).m7838(null);
            Integer m7877 = d43.m4567(getContext()).m7877(null);
            int i2 = d43.m4567(getContext()).f11018;
            int m4259 = d43.m4259(m7877, m7838, i2);
            int m4510 = d43.m4510(m7877, m7838, i2);
            this.f17756.m3236(isEnabled(), m4259);
            this.f17758.setEnabled(isEnabled(), m4259);
            this.f17757.setEnabled(isEnabled(), m4510);
        }
        if (this.f17759) {
            this.f17759 = false;
            rz0.m9017(this.f17754, this.f17753);
        }
    }

    @Override // android.preference.EditTextPreference, android.preference.Preference
    public void onSetInitialValue(boolean z, Object obj) {
        setText(getPersistedString((String) obj));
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
    public boolean persistString(String str) {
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
                this.f17756.m3236(z, m4259);
                this.f17758.setEnabled(z, m4259);
                this.f17757.setEnabled(z, m4510);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:2|3)|4|(2:5|6)|7|(2:8|9)|(15:11|(1:15)|18|19|20|21|(1:23)|(1:26)|27|28|29|30|(1:32)|33|34)|39|40|(2:42|(2:45|46)(1:44))|49|50) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b2, code lost:
    
        if (getKey().equals("proxyPort") != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d3, code lost:
    
        if (r1 > 0) goto L89;
     */
    @Override // android.preference.EditTextPreference, android.preference.DialogPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void showDialog(Bundle bundle) {
        int i2;
        String str;
        int i3;
        boolean z = false;
        ei1 negativeText = new ei1(getContext()).title(d43.m4425(getDialogTitle(), getTitle())).icon(getDialogIcon()).positiveText(getPositiveButtonText()).negativeText(getNegativeButtonText());
        try {
            i2 = getEditText().getInputType();
        } catch (Throwable unused) {
            i2 = 0;
        }
        ei1 inputType = negativeText.inputType(i2);
        try {
            str = d43.m4429(this.f17752, getEditText().getHint());
        } catch (Throwable unused2) {
            str = "";
        }
        ei1 content = inputType.input((CharSequence) str, (CharSequence) getPersistedString(""), true, (hi1) new hq(15)).onPositive(new mz(this, 17)).dismissListener(this).content(getDialogMessage());
        if (!d43.m4749(getKey())) {
            if (!getKey().equals("idm_pref_proxy_port") && !getKey().equals("custom_port_number")) {
            }
            i3 = 5;
            content.inputRange(0, i3);
            try {
                if (!d43.m4749(getKey())) {
                    z = getKey().equals("idm_pref_smart_download_exclude_extensions");
                }
            } catch (Exception unused3) {
            }
            if (z) {
                content.inputMatchParent(true);
            }
            PreferenceManager preferenceManager = getPreferenceManager();
            try {
                Method declaredMethod = preferenceManager.getClass().getDeclaredMethod("registerOnActivityDestroyListener", PreferenceManager.OnActivityDestroyListener.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(preferenceManager, this);
            } catch (Throwable unused4) {
            }
            mi1 build = content.build();
            this.f17755 = build;
            if (bundle != null) {
                build.onRestoreInstanceState(bundle);
            }
            this.f17755.show();
            return;
        }
        for (InputFilter inputFilter : getEditText().getFilters()) {
            if (inputFilter instanceof InputFilter.LengthFilter) {
                i3 = ((InputFilter.LengthFilter) inputFilter).getMax();
                break;
            }
        }
        i3 = 0;
    }

    @Override // i.lx1
    /* renamed from: ۦۖ۫ */
    public final void mo7044(Resources.Theme theme) {
        View view = this.f17753;
        if (view != null) {
            this.f17759 = false;
            rz0.m9017(theme, view);
        } else {
            this.f17759 = true;
            this.f17754 = theme;
        }
    }
}
