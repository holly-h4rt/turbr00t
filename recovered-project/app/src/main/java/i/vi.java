package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.view.View;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class vi implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15260;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f15261;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f15262;

    public /* synthetic */ vi(BrowserActivity browserActivity, MaterialEditText materialEditText, int i2) {
        this.f15260 = i2;
        this.f15261 = browserActivity;
        this.f15262 = materialEditText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f15260;
        MaterialEditText materialEditText = this.f15262;
        BrowserActivity browserActivity = this.f15261;
        if (i2 == 0) {
            browserActivity.lambda$showMultiLinkDialog$35(materialEditText, view);
        } else if (i2 != 1) {
            browserActivity.lambda$showAddDialog$193(materialEditText, view);
        } else {
            browserActivity.lambda$showAddDialog$192(materialEditText, view);
        }
    }
}
