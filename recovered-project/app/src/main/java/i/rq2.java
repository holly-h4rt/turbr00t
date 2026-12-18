package i;

import android.content.Context;
import android.content.Intent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.TorrentDetails;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class rq2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13000;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TorrentDetails f13001;

    public /* synthetic */ rq2(TorrentDetails torrentDetails, int i2) {
        this.f13000 = i2;
        this.f13001 = torrentDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f13000;
        TorrentDetails torrentDetails = this.f13001;
        if (i2 != 0) {
            if (i2 == 1) {
                DownloadInfo downloadInfo = torrentDetails.f18019;
                if (downloadInfo != null) {
                    d43.m4406(downloadInfo.getJsonPathRaw());
                    return;
                }
                return;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    int i3 = TorrentDetails.f18018;
                    try {
                        torrentDetails.m10836();
                        u73 u73Var = torrentDetails.f18022;
                        Fragment fragment = (Fragment) u73Var.f14480.get(torrentDetails.f18023.getCurrentItem());
                        if (fragment instanceof xq2) {
                            ((xq2) fragment).mo3829(torrentDetails.f18019);
                            return;
                        }
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                if (torrentDetails.f18028 != null) {
                    try {
                        DownloadInfo m10840 = torrentDetails.m10840();
                        if (m10840 != null && m10840.isTorrent()) {
                            torrentDetails.f18019.copy(m10840, false);
                        } else {
                            if (torrentDetails.f18019.isPausedOrFinished()) {
                                torrentDetails.m10836();
                                return;
                            }
                            torrentDetails.f18019.torrentPause();
                        }
                        torrentDetails.m10838();
                        return;
                    } catch (RemoteException e) {
                        if (torrentDetails.f18019.isPausedOrFinished()) {
                            torrentDetails.m10836();
                        } else {
                            torrentDetails.f18019.torrentPause();
                            torrentDetails.m10838();
                        }
                        if (!(e instanceof DeadObjectException) || !rz0.m9012(torrentDetails.getApplicationContext())) {
                            return;
                        }
                    } catch (Throwable unused2) {
                        if (torrentDetails.f18019.isPausedOrFinished()) {
                            torrentDetails.m10836();
                            return;
                        }
                        torrentDetails.f18019.torrentPause();
                    }
                } else {
                    if (!rz0.m9012(torrentDetails.getApplicationContext())) {
                        return;
                    }
                    if (torrentDetails.f18019.isPausedOrFinished()) {
                        torrentDetails.m10836();
                    } else {
                        torrentDetails.f18019.torrentPause();
                        torrentDetails.m10838();
                    }
                }
                torrentDetails.m10837();
                return;
            }
            int i4 = TorrentDetails.f18018;
            try {
                u73 u73Var2 = torrentDetails.f18022;
                torrentDetails.f18034.setVisible(((Fragment) u73Var2.f14480.get(torrentDetails.f18023.getCurrentItem())) instanceof wr2);
                if (d43.m4567(torrentDetails.getApplicationContext()).f11075 || !torrentDetails.f18019.isFinished()) {
                    boolean isInProgressTorrent = torrentDetails.f18019.isInProgressTorrent();
                    MenuItem menuItem = torrentDetails.f18029;
                    if (isInProgressTorrent) {
                        if (menuItem != null && menuItem.isVisible()) {
                            torrentDetails.f18029.setVisible(false);
                        }
                        MenuItem menuItem2 = torrentDetails.f18030;
                        if (menuItem2 == null || menuItem2.isVisible()) {
                            return;
                        }
                        torrentDetails.f18030.setVisible(true);
                        return;
                    }
                    if (menuItem != null && !menuItem.isVisible()) {
                        torrentDetails.f18029.setVisible(true);
                    }
                    MenuItem menuItem3 = torrentDetails.f18030;
                    if (menuItem3 == null || !menuItem3.isVisible()) {
                        return;
                    }
                } else {
                    if (torrentDetails.f18019.getFinished() <= 0 || torrentDetails.f18019.getTorrent().hasFiles()) {
                        MenuItem menuItem4 = torrentDetails.f18029;
                        if (menuItem4 != null && menuItem4.isVisible()) {
                            torrentDetails.f18029.setVisible(false);
                        }
                    } else {
                        MenuItem menuItem5 = torrentDetails.f18029;
                        if (menuItem5 != null && !menuItem5.isVisible()) {
                            torrentDetails.f18029.setVisible(true);
                        }
                    }
                    MenuItem menuItem6 = torrentDetails.f18030;
                    if (menuItem6 == null || !menuItem6.isVisible()) {
                        return;
                    }
                }
                torrentDetails.f18030.setVisible(false);
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        boolean isInProgressTorrent2 = torrentDetails.f18019.isInProgressTorrent();
        try {
            a01 a01Var = torrentDetails.f18028;
            if (a01Var != null) {
                isInProgressTorrent2 = a01Var.mo3312(torrentDetails.f18019.getUUID());
            }
        } catch (Throwable unused3) {
        }
        if (!isInProgressTorrent2) {
            try {
                Fragment fragment2 = (Fragment) torrentDetails.f18022.f14480.get(3);
                if (fragment2 instanceof xq2) {
                    ((xq2) fragment2).mo3829(torrentDetails.f18019);
                }
            } catch (Throwable unused4) {
            }
        }
        Context applicationContext = torrentDetails.getApplicationContext();
        DownloadInfo downloadInfo2 = torrentDetails.f18019;
        kr2 kr2Var = DownloadService.f17625;
        DownloadService.m10576(downloadInfo2.getUUID(), new Intent().putExtra("torrent_trackers", downloadInfo2.getTorrent().getNewTrackers()), applicationContext);
        torrentDetails.m10838();
    }
}
