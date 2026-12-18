package i;

import acr.browser.lightning.fragment.AdvancedSettingsFragment;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class y4 implements ki1, ji1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16548;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdvancedSettingsFragment f16549;

    public /* synthetic */ y4(AdvancedSettingsFragment advancedSettingsFragment, int i2) {
        this.f16548 = i2;
        this.f16549 = advancedSettingsFragment;
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        boolean lambda$openShowMessageXBlockedPicker$4;
        lambda$openShowMessageXBlockedPicker$4 = this.f16549.lambda$openShowMessageXBlockedPicker$4(mi1Var, numArr, charSequenceArr);
        return lambda$openShowMessageXBlockedPicker$4;
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$renderPicker$9;
        boolean lambda$drmProtectionHandlePicker$11;
        boolean lambda$textEncodingPicker$10;
        boolean lambda$urlBoxPicker$12;
        int i3 = this.f16548;
        AdvancedSettingsFragment advancedSettingsFragment = this.f16549;
        if (i3 == 0) {
            lambda$renderPicker$9 = advancedSettingsFragment.lambda$renderPicker$9(mi1Var, view, i2, charSequence);
            return lambda$renderPicker$9;
        }
        if (i3 == 2) {
            lambda$drmProtectionHandlePicker$11 = advancedSettingsFragment.lambda$drmProtectionHandlePicker$11(mi1Var, view, i2, charSequence);
            return lambda$drmProtectionHandlePicker$11;
        }
        if (i3 != 3) {
            lambda$urlBoxPicker$12 = advancedSettingsFragment.lambda$urlBoxPicker$12(mi1Var, view, i2, charSequence);
            return lambda$urlBoxPicker$12;
        }
        lambda$textEncodingPicker$10 = advancedSettingsFragment.lambda$textEncodingPicker$10(mi1Var, view, i2, charSequence);
        return lambda$textEncodingPicker$10;
    }
}
