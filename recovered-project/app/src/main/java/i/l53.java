package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.content.DialogInterface;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class l53 implements DialogInterface.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8812;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ VideoPlayerOverlay f8813;

    public /* synthetic */ l53(VideoPlayerOverlay videoPlayerOverlay, int i2) {
        this.f8812 = i2;
        this.f8813 = videoPlayerOverlay;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.f8812;
        VideoPlayerOverlay videoPlayerOverlay = this.f8813;
        if (i2 == 0) {
            videoPlayerOverlay.lambda$showVideoDetailsDialog$73(dialogInterface);
            return;
        }
        if (i2 == 1) {
            videoPlayerOverlay.lambda$showJumpToTimeDialog$94(dialogInterface);
        } else if (i2 != 2) {
            videoPlayerOverlay.lambda$showSubtitleDelayDialog$55(dialogInterface);
        } else {
            videoPlayerOverlay.lambda$showCustomSpeedDialog$60(dialogInterface);
        }
    }
}
