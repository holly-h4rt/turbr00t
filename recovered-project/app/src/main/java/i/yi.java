package i;

import acr.browser.lightning.bottomsheets.TranslationBottomSheet;
import android.view.View;
import android.widget.AdapterView;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class yi implements AdapterView.OnItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16767;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f16768;

    public /* synthetic */ yi(MaterialBetterSpinner materialBetterSpinner, int i2) {
        this.f16767 = i2;
        this.f16768 = materialBetterSpinner;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        int i3 = this.f16767;
        MaterialBetterSpinner materialBetterSpinner = this.f16768;
        if (i3 == 0) {
            materialBetterSpinner.setSelectedIndex(i2);
            return;
        }
        if (i3 == 1) {
            materialBetterSpinner.setSelectedIndex(i2);
            return;
        }
        if (i3 == 2) {
            materialBetterSpinner.setSelectedIndex(i2);
            return;
        }
        if (i3 != 3 && i3 != 4) {
            if (i3 == 5) {
                TranslationBottomSheet.m1284(materialBetterSpinner, adapterView, view, i2, j);
                return;
            }
            int i4 = UserScriptLogActivity.f18282;
        }
        materialBetterSpinner.setSelectedIndex(i2);
    }
}
