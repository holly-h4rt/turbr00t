package i;

import acr.browser.lightning.fragment.GeneralSettingsFragment;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class zq0 implements ki1, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17436;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ GeneralSettingsFragment f17437;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f17438;

    public /* synthetic */ zq0(GeneralSettingsFragment generalSettingsFragment, boolean z, int i2) {
        this.f17436 = i2;
        this.f17437 = generalSettingsFragment;
        this.f17438 = z;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        this.f17437.lambda$searchUrlPicker$1(this.f17438, mi1Var, m30Var);
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$suggestionsDialog$7;
        boolean lambda$reverseImageSearchDialog$13;
        boolean lambda$searchDialog$5;
        int i3 = this.f17436;
        GeneralSettingsFragment generalSettingsFragment = this.f17437;
        boolean z = this.f17438;
        if (i3 == 0) {
            lambda$suggestionsDialog$7 = generalSettingsFragment.lambda$suggestionsDialog$7(z, mi1Var, view, i2, charSequence);
            return lambda$suggestionsDialog$7;
        }
        if (i3 != 2) {
            lambda$searchDialog$5 = generalSettingsFragment.lambda$searchDialog$5(z, mi1Var, view, i2, charSequence);
            return lambda$searchDialog$5;
        }
        lambda$reverseImageSearchDialog$13 = generalSettingsFragment.lambda$reverseImageSearchDialog$13(z, mi1Var, view, i2, charSequence);
        return lambda$reverseImageSearchDialog$13;
    }
}
