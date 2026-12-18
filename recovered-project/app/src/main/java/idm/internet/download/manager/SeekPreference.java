package idm.internet.download.manager;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ESeekBar;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.LTextView;
import com.turbr00t.idm.R;
import i.d43;
import i.j02;
import i.lx1;
import i.mi1;
import i.n2;
import i.rz0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SeekPreference extends Preference implements SeekBar.OnSeekBarChangeListener, lx1 {

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final /* synthetic */ int f17991 = 0;
    public View O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f17992;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f17993;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f17994;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f17995;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f17996;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f17997;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f17998;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean f17999;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public ESeekBar f18000;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public ETextView f18001;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public ETextView f18002;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public EImageView f18003;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public Resources.Theme f18004;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public LTextView f18005;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public String f18006;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f18007;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f18008;

    public SeekPreference(Context context) {
        super(context);
        this.f17992 = false;
        this.f17993 = false;
        this.f18007 = false;
        this.f18008 = false;
        this.f17999 = false;
        m10830(null);
    }

    public SeekPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17992 = false;
        this.f17993 = false;
        this.f18007 = false;
        this.f18008 = false;
        this.f17999 = false;
        m10830(attributeSet);
    }

    public SeekPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17992 = false;
        this.f17993 = false;
        this.f18007 = false;
        this.f18008 = false;
        this.f17999 = false;
        m10830(attributeSet);
    }

    public SeekPreference(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f17992 = false;
        this.f17993 = false;
        this.f18007 = false;
        this.f18008 = false;
        this.f17999 = false;
        m10830(attributeSet);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m10828(SeekPreference seekPreference, View view, mi1 mi1Var) {
        try {
            int min = (int) Math.min(d43.m4247(mi1Var.f9660.getText(), seekPreference.f17995), 2147483647L);
            if (seekPreference.f18007) {
                min = d43.m4602(min, seekPreference.f18008);
            } else {
                int i2 = seekPreference.f17998;
                if (i2 > 1) {
                    min /= i2;
                } else if (!seekPreference.f17993 && min <= seekPreference.f17996) {
                    min--;
                }
            }
            int i3 = seekPreference.f17995;
            if (min < i3) {
                min = i3;
            }
            int i4 = seekPreference.f17996;
            if (min > i4) {
                min = i4;
            }
            if (seekPreference.f17994 != min) {
                seekPreference.f17994 = min;
                seekPreference.m10829();
                seekPreference.f18000.setProgress(seekPreference.f17994);
                seekPreference.persistInt(seekPreference.f17994);
                seekPreference.notifyChanged();
                seekPreference.callChangeListener(Integer.valueOf(seekPreference.f17994));
            }
        } catch (Throwable th) {
            d43.m4315(view.getContext(), th.getMessage(), 1);
        }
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
        this.O = view;
        int persistedInt = getPersistedInt(this.f17994);
        this.f17994 = persistedInt;
        int i2 = this.f17995;
        if (persistedInt < i2) {
            this.f17994 = i2;
            persistedInt = i2;
        }
        int i3 = this.f17996;
        if (persistedInt > i3) {
            this.f17994 = i3;
        }
        this.f18002 = (ETextView) view.findViewById(R.id.seekbar_value);
        this.f18000 = (ESeekBar) view.findViewById(R.id.seekbar);
        this.f18003 = (EImageView) view.findViewById(R.id.set_value);
        this.f18000.setMax(this.f17996);
        this.f18000.setOnSeekBarChangeListener(this);
        this.f18000.setProgress(this.f17994);
        m10829();
        this.f18001 = (ETextView) view.findViewById(android.R.id.title);
        this.f18005 = (LTextView) view.findViewById(android.R.id.summary);
        this.f18001.setSingleLine(false);
        if (d43.m4567(getContext()).m7923()) {
            Integer m7838 = d43.m4567(getContext()).m7838(null);
            Integer m7877 = d43.m4567(getContext()).m7877(null);
            int i4 = d43.m4567(getContext()).f11018;
            int m4259 = d43.m4259(m7877, m7838, i4);
            int m4510 = d43.m4510(m7877, m7838, i4);
            this.f18001.setEnabled(isEnabled(), m4259);
            this.f18005.setEnabled(isEnabled(), m4510);
            this.f18002.setEnabled(isEnabled(), m4510);
            this.f18003.m3236(isEnabled(), m4259);
        }
        this.f18003.setOnClickListener(new n2(this, 21));
        if (this.f17999) {
            this.f17999 = false;
            rz0.m9017(this.f18004, this.O);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        if (z) {
            int i3 = this.f17995;
            if (i2 < i3) {
                i2 = i3;
            }
            int i4 = this.f17996;
            if (i2 > i4) {
                i2 = i4;
            }
            if (this.f17994 != i2) {
                this.f17994 = i2;
                m10829();
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        persistInt(this.f17994);
        notifyChanged();
        callChangeListener(Integer.valueOf(this.f17994));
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
                this.f18001.setEnabled(z, m4259);
                this.f18005.setEnabled(z, m4510);
                this.f18002.setEnabled(z, m4510);
                this.f18003.m3236(z, m4259);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m10829() {
        ETextView eTextView;
        StringBuilder sb;
        String valueOf;
        String valueOf2;
        ETextView eTextView2;
        String str;
        if (this.f18007) {
            eTextView2 = this.f18002;
            str = d43.m4618(getContext(), this.f17994, this.f18008);
        } else {
            if (TextUtils.isEmpty(this.f18006) || this.f17994 > this.f17995) {
                int i2 = this.f17998;
                String str2 = this.f17997;
                if (i2 > 1) {
                    boolean m4749 = d43.m4749(str2);
                    eTextView = this.f18002;
                    if (m4749) {
                        sb = new StringBuilder();
                        valueOf2 = String.valueOf(this.f17998 * this.f17994);
                    } else {
                        sb = new StringBuilder();
                        valueOf = String.valueOf(this.f17998 * this.f17994);
                        sb.append(valueOf);
                        sb.append(" ");
                        valueOf2 = this.f17997;
                    }
                } else {
                    boolean m47492 = d43.m4749(str2);
                    eTextView = this.f18002;
                    if (m47492) {
                        sb = new StringBuilder();
                        boolean z = this.f17993;
                        int i3 = this.f17994;
                        if (!z) {
                            i3++;
                        }
                        valueOf2 = String.valueOf(i3);
                    } else {
                        sb = new StringBuilder();
                        boolean z2 = this.f17993;
                        int i4 = this.f17994;
                        if (!z2) {
                            i4++;
                        }
                        valueOf = String.valueOf(i4);
                        sb.append(valueOf);
                        sb.append(" ");
                        valueOf2 = this.f17997;
                    }
                }
                sb.append(valueOf2);
                sb.append(m10831());
                eTextView.setText(sb.toString());
                return;
            }
            eTextView2 = this.f18002;
            str = this.f18006;
        }
        eTextView2.setText(str);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m10830(AttributeSet attributeSet) {
        setLayoutResource(R.layout.seekbar_view_layout);
        if (attributeSet == null) {
            this.f17994 = 1;
            this.f17995 = 0;
            this.f17996 = 100;
            this.f17998 = 1;
            this.f17992 = false;
            this.f17993 = false;
            this.f17997 = "";
            this.f18007 = false;
            this.f18008 = false;
            return;
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j02.f7486);
        try {
            this.f17995 = obtainStyledAttributes.getInt(2, 0);
            this.f17996 = obtainStyledAttributes.getInt(1, 100);
            this.f17998 = obtainStyledAttributes.getInt(7, 1);
            this.f17992 = obtainStyledAttributes.getBoolean(4, false);
            this.f17993 = obtainStyledAttributes.getBoolean(3, false);
            this.f17997 = obtainStyledAttributes.getString(6);
            this.f18007 = obtainStyledAttributes.getBoolean(5, false);
            this.f18008 = obtainStyledAttributes.getBoolean(8, false);
            this.f18006 = obtainStyledAttributes.getString(0);
            this.f17994 = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "defaultValue", 1);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @Override // i.lx1
    /* renamed from: ۦۖ۫ */
    public final void mo7044(Resources.Theme theme) {
        View view = this.O;
        if (view != null) {
            this.f17999 = false;
            rz0.m9017(theme, view);
        } else {
            this.f17999 = true;
            this.f18004 = theme;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String m10831() {
        if (!this.f17992 || this.f17996 <= 0) {
            return "";
        }
        return " (" + d43.m4731((this.f17994 / this.f17996) * 100.0d) + "%)";
    }
}
