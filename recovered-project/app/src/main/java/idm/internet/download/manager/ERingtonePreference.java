package idm.internet.download.manager;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import i.fe0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ERingtonePreference extends EPreference {

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ int f17774 = 0;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public String f17775;

    public ERingtonePreference(Context context) {
        super(context);
        setOnPreferenceClickListener(new fe0(0, this, context));
    }

    public ERingtonePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnPreferenceClickListener(new fe0(0, this, context));
    }

    public ERingtonePreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        setOnPreferenceClickListener(new fe0(0, this, context));
    }

    public ERingtonePreference(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        setOnPreferenceClickListener(new fe0(0, this, context));
    }

    @Override // android.preference.Preference
    public final Object onGetDefaultValue(TypedArray typedArray, int i2) {
        String string = typedArray.getString(i2);
        this.f17775 = string;
        return string;
    }

    @Override // android.preference.Preference
    public final void setDefaultValue(Object obj) {
        super.setDefaultValue(obj);
        this.f17775 = obj instanceof String ? obj.toString() : null;
    }
}
