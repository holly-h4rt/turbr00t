package idm.internet.download.manager;

import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.d43;
import i.kr0;
import i.rz0;
import i.t80;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z0 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ a1 f18368;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(a1 a1Var, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f18368 = a1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        MainActivity.a aVar = this.f18368.f18050;
        try {
            ArrayList arrayList = new ArrayList();
            for (DownloadInfo downloadInfo : aVar.f17957.f18151.values()) {
                if (!downloadInfo.isBlob() && !downloadInfo.isTorrent() && !downloadInfo.isSplitFileType() && !downloadInfo.isMpd()) {
                    downloadInfo.resetDynamicData(true, true);
                    t80.m9252().m9281(Arrays.asList(downloadInfo.getUUID()));
                    d43.m4405(aVar.getActivity().getApplicationContext(), downloadInfo, true);
                    try {
                        t80.m9252().m9258(downloadInfo.getUUID());
                    } catch (Throwable unused) {
                    }
                    rz0.m9051(aVar.getActivity().getApplicationContext(), downloadInfo);
                    arrayList.add(downloadInfo);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            DownloadService.m10554(aVar.getActivity().getApplicationContext(), arrayList, true, aVar.f17954);
            arrayList.clear();
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        this.f18368.f18050.m10806(false, true);
        super.onPostExecute(r4);
    }
}
