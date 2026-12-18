package i;

import acr.browser.lightning.activity.GrabberActivity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class bs0 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3403;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ GrabberActivity f3404;

    public /* synthetic */ bs0(GrabberActivity grabberActivity, int i2) {
        this.f3403 = i2;
        this.f3404 = grabberActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f3403;
        GrabberActivity grabberActivity = this.f3404;
        if (i2 == 0) {
            grabberActivity.lambda$setupHeaderView$16(view);
            return;
        }
        if (i2 == 1) {
            grabberActivity.lambda$setupHeaderView$21(view);
            return;
        }
        if (i2 == 2) {
            grabberActivity.lambda$onCreate$2(view);
            return;
        }
        if (i2 == 3) {
            grabberActivity.lambda$onCreate$6(view);
            return;
        }
        if (i2 == 4) {
            grabberActivity.lambda$onCreate$8(view);
        } else if (i2 != 5) {
            grabberActivity.lambda$onCreate$10(view);
        } else {
            grabberActivity.lambda$onCreate$9(view);
        }
    }
}
