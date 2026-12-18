package i;

import acr.browser.lightning.dialog.LightningDialogBuilder;
import android.content.DialogInterface;
import com.rengwuxian.materialedittext.MaterialAutoCompleteTextView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class v81 implements DialogInterface.OnShowListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15059;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialAutoCompleteTextView f15060;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ rh1 f15061;

    public /* synthetic */ v81(MaterialAutoCompleteTextView materialAutoCompleteTextView, rh1 rh1Var, int i2) {
        this.f15059 = i2;
        this.f15060 = materialAutoCompleteTextView;
        this.f15061 = rh1Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i2 = this.f15059;
        rh1 rh1Var = this.f15061;
        MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f15060;
        if (i2 != 0) {
            LightningDialogBuilder.lambda$showAddBookmarkDialog$11(materialAutoCompleteTextView, rh1Var, dialogInterface);
        } else {
            LightningDialogBuilder.lambda$showEditBookmarkDialog$5(materialAutoCompleteTextView, rh1Var, dialogInterface);
        }
    }
}
