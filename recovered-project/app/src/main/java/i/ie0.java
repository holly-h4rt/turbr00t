package i;

import android.content.ComponentName;
import android.content.ContextWrapper;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.TorrentDetails;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ie0 implements ServiceConnection {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ContextWrapper f7229;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7230;

    public /* synthetic */ ie0(ContextWrapper contextWrapper, int i2) {
        this.f7230 = i2;
        this.f7229 = contextWrapper;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i2 = this.f7230;
        ContextWrapper contextWrapper = this.f7229;
        if (i2 == 0) {
            je0 je0Var = (je0) contextWrapper;
            try {
                je0Var.f7728 = x90.m9903(iBinder);
                je0Var.m6247(false);
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        try {
            if (i2 != 1) {
                TorrentDetails torrentDetails = (TorrentDetails) contextWrapper;
                try {
                    torrentDetails.f18028 = null;
                    torrentDetails.f18028 = x90.m9903(iBinder);
                    DownloadInfo m10840 = torrentDetails.m10840();
                    if (m10840 != null && m10840.isTorrent()) {
                        torrentDetails.f18019.copy(m10840, false);
                        torrentDetails.m10838();
                    }
                } catch (Throwable th2) {
                    d43.m4429(th2.getMessage(), th2.getClass().getName());
                    if (rz0.m9012(torrentDetails.getApplicationContext())) {
                        d43.m4315(torrentDetails.getApplicationContext(), torrentDetails.getString(R.string.some_error_occurred), 1);
                        torrentDetails.finish();
                    }
                }
            } else {
                MainActivity mainActivity = (MainActivity) contextWrapper;
                try {
                    mainActivity.f17930 = null;
                    a01 m9903 = x90.m9903(iBinder);
                    mainActivity.f17930 = m9903;
                    MainActivity.m10764(mainActivity, m9903.mo3309());
                } catch (Throwable th3) {
                    th3.getMessage();
                    if (rz0.m9012(mainActivity.getApplicationContext())) {
                        d43.m4315(mainActivity.getApplicationContext(), mainActivity.getString(R.string.some_error_occurred), 1);
                        mainActivity.finish();
                    }
                }
            }
        } catch (RemoteException unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i2 = this.f7230;
        ContextWrapper contextWrapper = this.f7229;
        if (i2 == 0) {
            je0 je0Var = (je0) contextWrapper;
            je0Var.f7728 = null;
            je0Var.m6247(false);
        } else if (i2 != 1) {
            ((TorrentDetails) contextWrapper).f18028 = null;
        } else {
            ((MainActivity) contextWrapper).f17930 = null;
        }
    }
}
