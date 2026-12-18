package com.jaredrummler.android.colorpicker;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.preference.Preference;
import android.util.AttributeSet;
import android.view.View;
import com.turbr00t.idm.R;
import i.as;
import i.bs;
import i.cs;
import i.f02;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ColorPreference extends Preference implements cs {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f2271;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f2272;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f2273;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f2274;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f2275;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f2276;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f2277;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f2278;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int[] f2279;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f2280;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f2281;

    public ColorPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2274 = -16777216;
        m3231(attributeSet);
    }

    public ColorPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2274 = -16777216;
        m3231(attributeSet);
    }

    @Override // android.preference.Preference
    public final void onAttachedToActivity() {
        super.onAttachedToActivity();
        if (this.f2275) {
            bs bsVar = (bs) ((Activity) getContext()).getFragmentManager().findFragmentByTag("color_" + getKey());
            if (bsVar != null) {
                bsVar.f3389 = this;
            }
        }
    }

    @Override // android.preference.Preference
    public final void onBindView(View view) {
        super.onBindView(view);
        ColorPanelView colorPanelView = (ColorPanelView) view.findViewById(R.id.cpv_preference_preview_color_panel);
        if (colorPanelView != null) {
            colorPanelView.setColor(this.f2274);
        }
    }

    @Override // android.preference.Preference
    public final void onClick() {
        super.onClick();
        if (this.f2275) {
            as m3822 = bs.m3822();
            m3822.f2829 = this.f2277;
            m3822.f2830 = this.f2278;
            m3822.f2821 = this.f2276;
            m3822.f2831 = this.f2279;
            m3822.f2827 = this.f2271;
            m3822.f2828 = this.f2272;
            m3822.f2823 = this.f2273;
            m3822.f2825 = this.f2280;
            m3822.f2824 = this.f2274;
            bs m3546 = m3822.m3546();
            m3546.f3389 = this;
            m3546.show(((Activity) getContext()).getFragmentManager(), "color_" + getKey());
        }
    }

    @Override // i.cs
    public final void onColorSelected(int i2, int i3) {
        this.f2274 = i3;
        persistInt(i3);
        notifyChanged();
        callChangeListener(Integer.valueOf(i3));
    }

    @Override // i.cs
    public final void onDialogCancelClicked(int i2) {
    }

    @Override // i.cs
    public final void onDialogDismissed(int i2) {
    }

    @Override // android.preference.Preference
    public final Object onGetDefaultValue(TypedArray typedArray, int i2) {
        return Integer.valueOf(typedArray.getInteger(i2, -16777216));
    }

    @Override // android.preference.Preference
    public final void onSetInitialValue(boolean z, Object obj) {
        if (z) {
            this.f2274 = getPersistedInt(-16777216);
            return;
        }
        int intValue = ((Integer) obj).intValue();
        this.f2274 = intValue;
        persistInt(intValue);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3231(AttributeSet attributeSet) {
        setPersistent(true);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f02.f5299);
        this.f2275 = obtainStyledAttributes.getBoolean(9, true);
        this.f2277 = obtainStyledAttributes.getInt(5, 1);
        this.f2276 = obtainStyledAttributes.getInt(3, 1);
        this.f2271 = obtainStyledAttributes.getBoolean(1, true);
        this.f2272 = obtainStyledAttributes.getBoolean(0, true);
        this.f2273 = obtainStyledAttributes.getBoolean(7, false);
        this.f2280 = obtainStyledAttributes.getBoolean(8, true);
        this.f2281 = obtainStyledAttributes.getInt(6, 0);
        int resourceId = obtainStyledAttributes.getResourceId(2, 0);
        this.f2278 = obtainStyledAttributes.getResourceId(4, R.string.cpv_default_title);
        if (resourceId != 0) {
            this.f2279 = getContext().getResources().getIntArray(resourceId);
        } else {
            this.f2279 = bs.f3385;
        }
        int i2 = this.f2276;
        int i3 = this.f2281;
        setWidgetLayoutResource(i2 == 1 ? i3 == 1 ? R.layout.cpv_preference_circle_large : R.layout.cpv_preference_circle : i3 == 1 ? R.layout.cpv_preference_square_large : R.layout.cpv_preference_square);
        obtainStyledAttributes.recycle();
    }
}
