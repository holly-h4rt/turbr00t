package idm.internet.download.manager;

import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.kr0;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18172;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(MainActivity.a aVar, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f18172 = aVar;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        MainActivity.a aVar = this.f18172;
        try {
            ArrayList arrayList = new ArrayList();
            for (DownloadInfo downloadInfo : aVar.f17957.f18151.values()) {
                if (downloadInfo.isTorrent() && downloadInfo.isFinished()) {
                    arrayList.add(downloadInfo);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            DownloadService.m10554(aVar.getActivity().getApplicationContext(), arrayList, false, aVar.f17954);
            arrayList.clear();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        this.f18172.m10806(false, true);
        super.onPostExecute(r4);
    }
}
