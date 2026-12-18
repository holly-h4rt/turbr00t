package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.widget.PopupWindow;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class h53 implements PopupWindow.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6477;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ VideoPlayerOverlay f6478;

    public /* synthetic */ h53(VideoPlayerOverlay videoPlayerOverlay, int i2) {
        this.f6477 = i2;
        this.f6478 = videoPlayerOverlay;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        int i2 = this.f6477;
        VideoPlayerOverlay videoPlayerOverlay = this.f6478;
        if (i2 == 0) {
            videoPlayerOverlay.lambda$showSpeedSelector$63();
            return;
        }
        if (i2 == 1) {
            videoPlayerOverlay.lambda$showAspectRatioSelector$66();
            return;
        }
        if (i2 == 2) {
            videoPlayerOverlay.lambda$showSubtitleSelector$50();
        } else if (i2 != 3) {
            videoPlayerOverlay.lambda$openEqualizer$83();
        } else {
            videoPlayerOverlay.lambda$showVisualBoostSelector$86();
        }
    }
}
