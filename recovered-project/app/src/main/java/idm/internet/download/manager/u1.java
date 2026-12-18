package idm.internet.download.manager;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.a01;
import i.kr0;
import i.mi1;
import i.rz0;
import i.t80;
import idm.internet.download.manager.MainActivity;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f18277;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ v1 f18278;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(v1 v1Var, FragmentActivity fragmentActivity, mi1 mi1Var) {
        super(fragmentActivity);
        this.f18278 = v1Var;
        this.f18277 = mi1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        v1 v1Var = this.f18278;
        try {
            DownloadInfo downloadInfo = v1Var.f18332;
            MainActivity.a aVar = v1Var.f18333;
            boolean isInProgressTorrentWithoutQueued = downloadInfo.isInProgressTorrentWithoutQueued();
            mi1 mi1Var = this.f18277;
            boolean z = false;
            if (isInProgressTorrentWithoutQueued || (downloadInfo.isSystemDownload() && !downloadInfo.isFinished())) {
                Context applicationContext = aVar.getActivity().getApplicationContext();
                List asList = Arrays.asList(downloadInfo);
                if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
                    z = true;
                }
                DownloadService.m10562(applicationContext, asList, z);
                SystemClock.sleep(2000L);
            } else {
                a01 a01Var = aVar.getActivity() instanceof MainActivity ? ((MainActivity) aVar.getActivity()).f17930 : null;
                Context applicationContext2 = aVar.getActivity().getApplicationContext();
                List asList2 = Arrays.asList(downloadInfo);
                if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
                    z = true;
                }
                if (!DownloadService.m10546(applicationContext2, a01Var, asList2, z).isEmpty()) {
                    t80.m9252().m9257().m7370(Arrays.asList(downloadInfo.getUUID()));
                    if (!TextUtils.isEmpty(downloadInfo.getHash())) {
                        HashMap hashMap = new HashMap(1);
                        hashMap.put(downloadInfo.getUUID(), downloadInfo.getHash());
                        DownloadService.m10567(aVar.getActivity().getApplicationContext(), hashMap);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r3) {
        v1 v1Var = this.f18278;
        DownloadInfo downloadInfo = v1Var.f18332;
        MainActivity.a aVar = v1Var.f18333;
        super.onPostExecute(r3);
        try {
            if (aVar.getActivity() instanceof MainActivity) {
                MainActivity.m10765((MainActivity) aVar.getActivity(), downloadInfo);
            }
            rz0.m9051(aVar.getActivity(), downloadInfo);
        } catch (Exception unused) {
        }
    }
}
