package i;

import android.view.View;
import com.google.android.material.datepicker.MaterialDatePicker;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh1 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15781;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialDatePicker f15782;

    public /* synthetic */ wh1(MaterialDatePicker materialDatePicker, int i2) {
        this.f15781 = i2;
        this.f15782 = materialDatePicker;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f15781;
        MaterialDatePicker materialDatePicker = this.f15782;
        if (i2 == 0) {
            MaterialDatePicker.m3017(materialDatePicker, view);
        } else if (i2 != 1) {
            materialDatePicker.onNegativeButtonClick(view);
        } else {
            materialDatePicker.onPositiveButtonClick(view);
        }
    }
}
