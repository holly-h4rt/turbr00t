package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import android.content.Intent;
import android.widget.EditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class p4 implements y2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11490;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ EditText f11491;

    public /* synthetic */ p4(EditText editText, int i2) {
        this.f11490 = i2;
        this.f11491 = editText;
    }

    @Override // i.y2
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        boolean lambda$showAddOrEditFiltersDialog$10;
        int i4 = this.f11490;
        EditText editText = this.f11491;
        if (i4 == 0) {
            lambda$showAddOrEditFiltersDialog$10 = AdblockerSourceManagementActivity.lambda$showAddOrEditFiltersDialog$10(editText, i2, i3, intent);
            return lambda$showAddOrEditFiltersDialog$10;
        }
        if (i2 != 140) {
            return false;
        }
        if (i3 == -1) {
            String stringExtra = intent.getStringExtra("result");
            if (!d43.m4749(stringExtra)) {
                editText.setText(stringExtra);
                editText.setSelection(editText.length());
            }
        }
        return true;
    }
}
