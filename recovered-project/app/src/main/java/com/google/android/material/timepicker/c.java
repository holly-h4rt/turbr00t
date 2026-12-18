package com.google.android.material.timepicker;

import com.google.android.material.button.MaterialButtonToggleGroup;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements MaterialButtonToggleGroup.OnButtonCheckedListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f2144;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2145;

    public /* synthetic */ c(Object obj, int i2) {
        this.f2145 = i2;
        this.f2144 = obj;
    }

    @Override // com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener
    public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup, int i2, boolean z) {
        int i3 = this.f2145;
        Object obj = this.f2144;
        if (i3 != 0) {
            TimePickerView.m3105((TimePickerView) obj, materialButtonToggleGroup, i2, z);
        } else {
            TimePickerTextInputPresenter.m3102((TimePickerTextInputPresenter) obj, materialButtonToggleGroup, i2, z);
        }
    }
}
