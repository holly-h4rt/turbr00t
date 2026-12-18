package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class m53 implements View.OnLayoutChangeListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ VideoPlayerOverlay f9406;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f9407;

    public /* synthetic */ m53(VideoPlayerOverlay videoPlayerOverlay, int i2) {
        this.f9407 = i2;
        this.f9406 = videoPlayerOverlay;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.f9407;
        VideoPlayerOverlay videoPlayerOverlay = this.f9406;
        if (i10 == 0) {
            videoPlayerOverlay.lambda$prepareSubtitleRenderer$56(view, i2, i3, i4, i5, i6, i7, i8, i9);
            return;
        }
        if (i10 == 1) {
            videoPlayerOverlay.lambda$init$27(view, i2, i3, i4, i5, i6, i7, i8, i9);
        } else if (i10 != 2) {
            videoPlayerOverlay.lambda$init$29(view, i2, i3, i4, i5, i6, i7, i8, i9);
        } else {
            videoPlayerOverlay.lambda$init$28(view, i2, i3, i4, i5, i6, i7, i8, i9);
        }
    }
}
