package i;

import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class sc1 implements n9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f13426;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f13427;

    public /* synthetic */ sc1(MainActivity mainActivity, int i2) {
        this.f13427 = i2;
        this.f13426 = mainActivity;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f13427;
        MainActivity mainActivity = this.f13426;
        if (i2 != 0) {
            int i3 = MainActivity.f17890;
            mainActivity.m10799((DownloadInfo) obj, new AtomicBoolean(true), null, null);
            return;
        }
        String str = (String) obj;
        int i4 = MainActivity.f17890;
        if (d43.m4749(str)) {
            d43.m4315(mainActivity.getApplicationContext(), mainActivity.getString(R.string.torrent_file_invalid), 1);
            return;
        }
        DownloadInfo dir = new DownloadInfo(true).setDir(d43.m4505(mainActivity.getApplicationContext(), d43.m4567(mainActivity.getApplicationContext()).m7897(), 8, false));
        dir.setWifiOnly(d43.m4561(mainActivity.getApplicationContext(), false).f11001).setUri(str).setRetry(d43.m4561(mainActivity.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(mainActivity.getApplicationContext(), false).f11026).setProxy(false).setThreadnum(d43.m4561(mainActivity.getApplicationContext(), false).f11066, true).setDefaultLimits(mainActivity.getApplicationContext());
        Torrent torrent = new Torrent();
        torrent.setSequential(d43.m4567(mainActivity.getApplicationContext()).f11080);
        dir.setTorrent(torrent);
        mainActivity.m10799(dir, new AtomicBoolean(true), null, null);
    }
}
