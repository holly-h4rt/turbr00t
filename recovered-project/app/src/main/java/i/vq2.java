package i;

import android.util.SparseArray;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.google.android.material.tabs.TabLayout;
import com.turbr00t.idm.R;
import idm.internet.download.manager.TorrentDetails;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vq2 extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ TorrentDetails f15399;

    public vq2(TorrentDetails torrentDetails) {
        this.f15399 = torrentDetails;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        TorrentDetails torrentDetails = this.f15399;
        try {
            torrentDetails.f18019 = mz.m7342(torrentDetails.getApplicationContext()).m7385(torrentDetails.f18020);
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [i.yy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [i.u73, i.gp0] */
    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        TorrentDetails torrentDetails = this.f15399;
        if (torrentDetails.destroyed()) {
            return;
        }
        torrentDetails.f18035.setVisibility(8);
        torrentDetails.f18023.setVisibility(0);
        torrentDetails.f18024.setVisibility(0);
        DownloadInfo downloadInfo = torrentDetails.f18019;
        if (downloadInfo == null || !downloadInfo.isTorrent()) {
            d43.m4315(torrentDetails.getApplicationContext(), torrentDetails.getString(R.string.some_error_occurred), 1);
            torrentDetails.finish();
            return;
        }
        u73 u73Var = torrentDetails.f18022;
        if (u73Var != null && u73Var.f14481.size() != 0) {
            torrentDetails.m10838();
            return;
        }
        ?? gp0Var = new gp0(torrentDetails.getSupportFragmentManager());
        gp0Var.f14480 = new SparseArray();
        gp0Var.f14481 = new ArrayList();
        torrentDetails.f18022 = gp0Var;
        gp0Var.m9451(new wq2(), 0, torrentDetails.getString(R.string.details).toUpperCase(torrentDetails.getResources().getConfiguration().locale));
        torrentDetails.f18022.m9451(new zr2(), 1, torrentDetails.getString(R.string.status).toUpperCase(torrentDetails.getResources().getConfiguration().locale));
        torrentDetails.f18022.m9451(new wr2(), 2, torrentDetails.getString(R.string.files).toUpperCase(torrentDetails.getResources().getConfiguration().locale));
        torrentDetails.f18022.m9451(new bs2(), 3, torrentDetails.getString(R.string.trackers).toUpperCase(torrentDetails.getResources().getConfiguration().locale));
        int i2 = 4;
        torrentDetails.f18022.m9451(new yr2(), 4, torrentDetails.getString(R.string.peers).toUpperCase(torrentDetails.getResources().getConfiguration().locale));
        torrentDetails.f18022.notifyDataSetChanged();
        torrentDetails.f18023.setAdapter(torrentDetails.f18022);
        torrentDetails.f18024.setupWithViewPager(torrentDetails.f18023);
        torrentDetails.f18023.setOffscreenPageLimit(torrentDetails.f18022.f14481.size());
        torrentDetails.m10839(torrentDetails.f18025.getMenu());
        torrentDetails.registerReceiverSafe(torrentDetails.f18027, torrentDetails.f18036);
        yy yyVar = torrentDetails.f18021;
        yy yyVar2 = yyVar;
        if (yyVar == null) {
            rq2 rq2Var = new rq2(torrentDetails, i2);
            ?? obj2 = new Object();
            obj2.f17017 = rq2Var;
            torrentDetails.f18021 = obj2;
            yyVar2 = obj2;
        }
        Timer timer = (Timer) yyVar2.f17018;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        yyVar2.f17018 = timer2;
        timer2.schedule(new fg(yyVar2, 1), 0L, 1000L);
        if (!d43.m4749(torrentDetails.f18019.getName())) {
            torrentDetails.f18025.setTitle(torrentDetails.f18019.getName());
        }
        torrentDetails.f18024.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new uq2(this));
    }

    @Override // i.xg0
    public final void onPreExecute() {
        TorrentDetails torrentDetails = this.f15399;
        torrentDetails.f18035.setVisibility(0);
        torrentDetails.f18023.setVisibility(8);
        torrentDetails.f18024.setVisibility(8);
    }
}
