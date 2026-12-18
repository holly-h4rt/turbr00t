package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.content.Intent;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class j53 implements li1, y2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7604;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ VideoPlayerOverlay f7605;

    public /* synthetic */ j53(VideoPlayerOverlay videoPlayerOverlay, int i2) {
        this.f7604 = i2;
        this.f7605 = videoPlayerOverlay;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        boolean lambda$init$4;
        lambda$init$4 = this.f7605.lambda$init$4(i2, i3, intent);
        return lambda$init$4;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f7604;
        VideoPlayerOverlay videoPlayerOverlay = this.f7605;
        if (i2 == 0) {
            videoPlayerOverlay.lambda$loadSubtitleFromUri$36(mi1Var, m30Var);
            return;
        }
        if (i2 == 1) {
            videoPlayerOverlay.lambda$showVideoDetailsDialog$72(mi1Var, m30Var);
        } else if (i2 != 2) {
            videoPlayerOverlay.lambda$showCustomSpeedDialog$58(mi1Var, m30Var);
        } else {
            videoPlayerOverlay.lambda$showJumpToTimeDialog$92(mi1Var, m30Var);
        }
    }
}
