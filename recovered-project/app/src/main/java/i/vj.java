package i;

import acr.browser.lightning.activity.BrowserHistoryActivity;
import android.widget.CompoundButton;
import android.widget.EditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class vj implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ EditText f15268;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15269;

    public /* synthetic */ vj(EditText editText, int i2) {
        this.f15269 = i2;
        this.f15268 = editText;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i2 = this.f15269;
        EditText editText = this.f15268;
        if (i2 == 0) {
            editText.setEnabled(z);
        } else if (i2 != 1) {
            editText.setEnabled(z);
        } else {
            BrowserHistoryActivity.m385(editText, compoundButton, z);
        }
    }
}
