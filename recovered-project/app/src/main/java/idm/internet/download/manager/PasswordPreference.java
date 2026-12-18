package idm.internet.download.manager;

import android.content.Context;
import android.util.AttributeSet;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class PasswordPreference extends EEditTextPreference {
    public PasswordPreference(Context context) {
        super(context);
    }

    public PasswordPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PasswordPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public PasswordPreference(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
    }

    @Override // idm.internet.download.manager.EEditTextPreference, android.preference.Preference
    public final String getPersistedString(String str) {
        try {
            return d43.m4413(d43.m4566(getContext()).m7603(getKey(), str));
        } catch (Throwable unused) {
            return d43.m4413(str);
        }
    }

    @Override // idm.internet.download.manager.EEditTextPreference, android.preference.EditTextPreference, android.preference.Preference
    public final void onSetInitialValue(boolean z, Object obj) {
        setText(getPersistedString((String) obj));
    }

    @Override // idm.internet.download.manager.EEditTextPreference, android.preference.Preference
    public final boolean persistString(String str) {
        try {
            return d43.m4566(getContext()).m7590(getKey(), d43.m4437(str));
        } catch (Throwable unused) {
            return false;
        }
    }
}
