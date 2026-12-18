package idm.internet.download.manager;

import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.kr0;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n0 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ boolean f18218;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18219;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(MainActivity.a aVar, FragmentActivity fragmentActivity, boolean z) {
        super(fragmentActivity);
        this.f18219 = aVar;
        this.f18218 = z;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        MainActivity.a aVar = this.f18219;
        try {
            ArrayList arrayList = new ArrayList();
            for (DownloadInfo downloadInfo : aVar.f17957.f18151.values()) {
                if (!downloadInfo.isFinished() && !downloadInfo.isBlob() && !downloadInfo.isMergeStateAny(true, true) && !downloadInfo.isDecryptStateAny()) {
                    arrayList.add(downloadInfo);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            if (this.f18218) {
                DownloadService.m10553(aVar.getActivity().getApplicationContext(), arrayList, aVar.f17954);
            } else {
                DownloadService.m10554(aVar.getActivity().getApplicationContext(), arrayList, false, aVar.f17954);
            }
            arrayList.clear();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        this.f18219.m10806(false, true);
        super.onPostExecute(r4);
    }
}
