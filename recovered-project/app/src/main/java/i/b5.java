package i;

import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.fragment.AdvancedSettingsFragment;
import android.widget.EditText;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class b5 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2985;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ EditText f2986;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ EditText f2987;

    public /* synthetic */ b5(EditText editText, EditText editText2, int i2) {
        this.f2985 = i2;
        this.f2986 = editText;
        this.f2987 = editText2;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f2985;
        EditText editText = this.f2987;
        EditText editText2 = this.f2986;
        if (i2 != 0) {
            WebSiteSettingsActivity.SettingAdapter.ViewHolder.lambda$new$8(editText2, editText, mi1Var, m30Var);
        } else {
            AdvancedSettingsFragment.m1567(editText2, editText, mi1Var, m30Var);
        }
    }
}
