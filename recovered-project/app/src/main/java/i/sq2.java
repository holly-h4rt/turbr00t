package i;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;
import idm.internet.download.manager.TorrentDetails;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sq2 extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13583;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TorrentDetails f13584;

    public /* synthetic */ sq2(TorrentDetails torrentDetails, int i2) {
        this.f13583 = i2;
        this.f13584 = torrentDetails;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        TorrentDetails torrentDetails = this.f13584;
        int i2 = TorrentDetails.f18018;
        torrentDetails.m10838();
    }
}
