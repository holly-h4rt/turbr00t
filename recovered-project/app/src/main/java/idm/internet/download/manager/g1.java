package idm.internet.download.manager;

import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.kr0;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18176;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(MainActivity.a aVar, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f18176 = aVar;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        MainActivity.a aVar = this.f18176;
        try {
            for (DownloadInfo downloadInfo : aVar.f17957.f18151.values()) {
                if (downloadInfo.isTorrent() && !downloadInfo.isPausingOrCanceling()) {
                    DownloadService.m10559(aVar.getActivity(), downloadInfo, "com.turbr00t.idm:action_torrent_force_recheck");
                    if (aVar.f17957.f18151.size() > 1) {
                        SystemClock.sleep(100L);
                    }
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        this.f18176.m10806(false, true);
        super.onPostExecute(r4);
    }
}
