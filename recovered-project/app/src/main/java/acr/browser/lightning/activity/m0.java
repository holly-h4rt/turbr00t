package acr.browser.lightning.activity;

import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import android.net.Uri;
import android.os.CancellationSignal;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class m0 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ long f147;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f148;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f149;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f150;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Comparable f151;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f152;

    public /* synthetic */ m0(int i2, long j, MediaController.MediaRequest mediaRequest, MediaController mediaController, String str, String str2) {
        this.f149 = i2;
        this.f150 = mediaController;
        this.f152 = mediaRequest;
        this.f151 = str;
        this.f147 = j;
        this.f148 = str2;
    }

    public /* synthetic */ m0(VideoPlayerOverlay videoPlayerOverlay, CancellationSignal cancellationSignal, Uri uri, VideoPlayerOverlay.PendingSubtitleTrack pendingSubtitleTrack, long j) {
        this.f149 = 3;
        this.f150 = videoPlayerOverlay;
        this.f152 = cancellationSignal;
        this.f151 = uri;
        this.f148 = pendingSubtitleTrack;
        this.f147 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f149;
        Object obj = this.f148;
        Comparable comparable = this.f151;
        Object obj2 = this.f152;
        Object obj3 = this.f150;
        if (i2 == 0) {
            ((MediaController) obj3).lambda$waitForPipActivationReadyAndRequest$26((MediaController.MediaRequest) obj2, (String) comparable, this.f147, (String) obj);
            return;
        }
        if (i2 == 1) {
            ((MediaController) obj3).lambda$waitForPipActivationReadyAndRequest$27((MediaController.MediaRequest) obj2, (String) comparable, this.f147, (String) obj);
        } else if (i2 != 2) {
            VideoPlayerOverlay.m989((VideoPlayerOverlay) obj3, (CancellationSignal) obj2, (Uri) comparable, (VideoPlayerOverlay.PendingSubtitleTrack) obj, this.f147);
        } else {
            ((MediaController) obj3).lambda$confirmIframeActivationReadyAndRequest$29((MediaController.MediaRequest) obj2, (String) comparable, this.f147, (String) obj);
        }
    }
}
