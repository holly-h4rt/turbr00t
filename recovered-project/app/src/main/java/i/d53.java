package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class d53 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4234;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ VideoPlayerOverlay f4235;

    public /* synthetic */ d53(VideoPlayerOverlay videoPlayerOverlay, int i2) {
        this.f4234 = i2;
        this.f4235 = videoPlayerOverlay;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f4234;
        VideoPlayerOverlay videoPlayerOverlay = this.f4235;
        switch (i2) {
            case 0:
                videoPlayerOverlay.lambda$new$0();
                return;
            case 1:
                videoPlayerOverlay.lambda$new$1();
                return;
            case 2:
                videoPlayerOverlay.hideCenterTextNow();
                return;
            case 3:
                videoPlayerOverlay.lambda$new$97();
                return;
            case 4:
                videoPlayerOverlay.lambda$new$98();
                return;
            case 5:
                videoPlayerOverlay.lambda$onHostConfigurationChanged$30();
                return;
            case 6:
                videoPlayerOverlay.lambda$updateActionFeedbackPosition$96();
                return;
            case 7:
                videoPlayerOverlay.reflowTopBar();
                return;
            case 8:
                videoPlayerOverlay.lambda$rotateScreen$90();
                return;
            case 9:
                videoPlayerOverlay.lambda$triggerDownloadForUrl$70();
                return;
            case 10:
                videoPlayerOverlay.updateInsetsLayout();
                return;
            case 11:
                videoPlayerOverlay.lambda$triggerDownload$68();
                return;
            case 12:
                videoPlayerOverlay.restartAutoHide();
                return;
            case 13:
                videoPlayerOverlay.lambda$openEqualizer$84();
                return;
            case 14:
                videoPlayerOverlay.lambda$applyPersistedOverlayValues$77();
                return;
            case 15:
                videoPlayerOverlay.lambda$applyPersistedOverlayValues$78();
                return;
            case 16:
                videoPlayerOverlay.updateToolbarInsetsAndClampPersistedPosition();
                return;
            case 17:
                videoPlayerOverlay.continueLongPressSeek();
                return;
            default:
                videoPlayerOverlay.lambda$ensureEqualizer$76();
                return;
        }
    }
}
