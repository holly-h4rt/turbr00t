package idm.internet.download.manager;

import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.d43;
import i.kr0;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f18321;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18322;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18323;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(MainActivity.a aVar, FragmentActivity fragmentActivity, DownloadInfo downloadInfo) {
        super(fragmentActivity);
        this.f18323 = aVar;
        this.f18322 = downloadInfo;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        try {
            DownloadService.m10555(this.f18323.getActivity(), this.f18322, true, false);
            return null;
        } catch (Throwable th) {
            this.f18321 = th.getMessage();
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        MainActivity.a aVar = this.f18323;
        aVar.m10806(false, true);
        super.onPostExecute(r4);
        if (d43.m4749(this.f18321)) {
            return;
        }
        d43.m4315(aVar.getActivity(), this.f18321, 1);
    }
}
