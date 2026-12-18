package idm.internet.download.manager;

import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.d43;
import i.kr0;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f18272;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18273;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18274;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(MainActivity.a aVar, FragmentActivity fragmentActivity, DownloadInfo downloadInfo) {
        super(fragmentActivity);
        this.f18274 = aVar;
        this.f18273 = downloadInfo;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        try {
            DownloadService.m10555(this.f18274.getActivity(), this.f18273, false, false);
            return null;
        } catch (Throwable th) {
            this.f18272 = th.getMessage();
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        MainActivity.a aVar = this.f18274;
        aVar.m10806(false, true);
        super.onPostExecute(r4);
        if (d43.m4749(this.f18272)) {
            return;
        }
        d43.m4315(aVar.getActivity(), this.f18272, 1);
    }
}
