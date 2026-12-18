package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.view.View;
import androidx.media3.ui.PlayerControlView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class bk implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3302;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f3303;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f3304;

    public /* synthetic */ bk(int i2, int i3, Object obj) {
        this.f3302 = i3;
        this.f3304 = obj;
        this.f3303 = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f3302;
        int i3 = this.f3303;
        Object obj = this.f3304;
        if (i2 == 0) {
            ((BrowserActivity) obj).lambda$addPageToHomeScreen$119(i3, view);
            return;
        }
        k9 k9Var = (k9) obj;
        PlayerControlView playerControlView = (PlayerControlView) k9Var.f8277;
        if (i3 != 0) {
            playerControlView.setPlaybackSpeed(((float[]) k9Var.f8278)[i3]);
        }
        playerControlView.f1321.dismiss();
    }
}
