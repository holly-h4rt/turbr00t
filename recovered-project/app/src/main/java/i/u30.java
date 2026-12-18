package i;

import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class u30 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14403;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Activity f14404;

    public /* synthetic */ u30(Activity activity, int i2) {
        this.f14403 = i2;
        this.f14404 = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f14403;
        Activity activity = this.f14404;
        if (i2 != 0) {
            MultiPostSocialMediaDownloadDialog.lambda$showDialog$1(activity, view);
            return;
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        activity.startActivityForResult(Intent.createChooser(intent, activity.getString(R.string.select_image)), 147);
    }
}
