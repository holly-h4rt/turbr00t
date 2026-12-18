package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.view.View;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class wi implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15784;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f15785;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f15786;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f15787;

    public /* synthetic */ wi(BrowserActivity browserActivity, MaterialEditText materialEditText, StringBuilder sb, int i2) {
        this.f15784 = i2;
        this.f15785 = browserActivity;
        this.f15787 = materialEditText;
        this.f15786 = sb;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f15784;
        StringBuilder sb = this.f15786;
        MaterialEditText materialEditText = this.f15787;
        BrowserActivity browserActivity = this.f15785;
        if (i2 != 0) {
            browserActivity.lambda$showAddDialog$191(materialEditText, sb, view);
        } else {
            browserActivity.lambda$showMultiLinkDialog$36(materialEditText, sb, view);
        }
    }
}
