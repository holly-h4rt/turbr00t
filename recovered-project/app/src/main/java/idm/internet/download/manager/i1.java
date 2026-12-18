package idm.internet.download.manager;

import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import i.kr0;
import i.t80;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18185;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(MainActivity.a aVar, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f18185 = aVar;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        MainActivity.a aVar = this.f18185;
        try {
            for (DownloadInfo downloadInfo : aVar.f17957.f18151.values()) {
                if (downloadInfo.isSchedulable(aVar.getActivity().getApplicationContext())) {
                    t80.m9252().m9279(1, downloadInfo.getUUID());
                    downloadInfo.setScheduled(true);
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        MainActivity.a aVar = this.f18185;
        try {
            if (aVar.f17948.equals(HomeTabInfo.SCHEDULED_FILES_FRAG_POS)) {
                MainActivity mainActivity = (MainActivity) aVar.getActivity();
                int i2 = MainActivity.f17890;
                mainActivity.m10780();
            }
        } catch (Throwable unused) {
        }
        aVar.m10806(false, true);
        super.onPostExecute(r4);
    }
}
