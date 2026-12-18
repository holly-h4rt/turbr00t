package idm.internet.download.manager;

import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.d43;
import i.kr0;
import i.rz0;
import i.t80;
import idm.internet.download.manager.MainActivity;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ s1 f18250;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s1 s1Var, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f18250 = s1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        s1 s1Var = this.f18250;
        MainActivity.a aVar = s1Var.f18265;
        DownloadInfo downloadInfo = s1Var.f18264;
        try {
            if (downloadInfo.isBlob() || downloadInfo.isTorrent() || downloadInfo.isSplitFileType() || downloadInfo.isMpd()) {
                return null;
            }
            downloadInfo.resetDynamicData(true, true);
            t80.m9252().m9281(Arrays.asList(downloadInfo.getUUID()));
            d43.m4405(aVar.getActivity().getApplicationContext(), downloadInfo, true);
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
            rz0.m9051(aVar.getActivity().getApplicationContext(), downloadInfo);
            DownloadService.m10560(aVar.getActivity().getApplicationContext(), downloadInfo, true);
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        this.f18250.f18265.m10806(false, true);
        super.onPostExecute(r4);
    }
}
