package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class f53 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5404;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ VideoPlayerOverlay f5405;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f5406;

    public /* synthetic */ f53(VideoPlayerOverlay videoPlayerOverlay, int i2, int i3) {
        this.f5404 = i3;
        this.f5405 = videoPlayerOverlay;
        this.f5406 = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f5404;
        int i3 = this.f5406;
        VideoPlayerOverlay videoPlayerOverlay = this.f5405;
        if (i2 == 0) {
            videoPlayerOverlay.lambda$showSpeedSelector$61(i3, view);
        } else if (i2 != 1) {
            videoPlayerOverlay.lambda$showVisualBoostSelector$85(i3, view);
        } else {
            videoPlayerOverlay.lambda$showAspectRatioSelector$65(i3, view);
        }
    }
}
