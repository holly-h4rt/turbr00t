package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class i53 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7032;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f7033;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ScrollView f7034;

    public /* synthetic */ i53(LinearLayout linearLayout, ScrollView scrollView, int i2) {
        this.f7032 = i2;
        this.f7033 = linearLayout;
        this.f7034 = scrollView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f7032;
        ScrollView scrollView = this.f7034;
        LinearLayout linearLayout = this.f7033;
        if (i2 == 0) {
            VideoPlayerOverlay.lambda$showSpeedSelector$64(linearLayout, scrollView);
            return;
        }
        if (i2 == 1) {
            VideoPlayerOverlay.lambda$showAspectRatioSelector$67(linearLayout, scrollView);
        } else if (i2 != 2) {
            VideoPlayerOverlay.lambda$showVisualBoostSelector$87(linearLayout, scrollView);
        } else {
            VideoPlayerOverlay.lambda$showSubtitleSelector$51(linearLayout, scrollView);
        }
    }
}
