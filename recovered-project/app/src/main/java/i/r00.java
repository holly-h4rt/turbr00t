package i;

import acr.browser.lightning.dialog.DataUsageDialog;
import android.widget.TextView;
import com.aspsine.multithreaddownload.core.DataUsageInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class r00 implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ TextView f12635;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ TextView f12636;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12637;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DataUsageDialog f12638;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ TextView f12639;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DataUsageInfo f12640;

    public /* synthetic */ r00(DataUsageDialog dataUsageDialog, DataUsageInfo dataUsageInfo, TextView textView, TextView textView2, TextView textView3, int i2) {
        this.f12637 = i2;
        this.f12638 = dataUsageDialog;
        this.f12640 = dataUsageInfo;
        this.f12639 = textView;
        this.f12635 = textView2;
        this.f12636 = textView3;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f12637;
        TextView textView = this.f12635;
        TextView textView2 = this.f12636;
        if (i2 == 0) {
            this.f12638.lambda$show$7(this.f12640, this.f12639, textView, textView2, mi1Var, m30Var);
            return;
        }
        DataUsageDialog dataUsageDialog = this.f12638;
        if (i2 != 1) {
            dataUsageDialog.lambda$show$10(this.f12640, this.f12639, textView, textView2, mi1Var, m30Var);
        } else {
            dataUsageDialog.lambda$show$13(this.f12640, this.f12639, textView, textView2, mi1Var, m30Var);
        }
    }
}
