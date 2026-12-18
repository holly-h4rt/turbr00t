package idm.internet.download.manager;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.d43;
import i.kr0;
import i.kr2;
import i.rz0;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f18266;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18267;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18268;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(MainActivity.a aVar, FragmentActivity fragmentActivity, DownloadInfo downloadInfo) {
        super(fragmentActivity);
        this.f18268 = aVar;
        this.f18267 = downloadInfo;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        try {
            FragmentActivity activity = this.f18268.getActivity();
            DownloadInfo downloadInfo = this.f18267;
            kr2 kr2Var = DownloadService.f17625;
            Intent intent = new Intent(activity, (Class<?>) DownloadService.class);
            intent.setAction("com.turbr00t.idm:ACTION_DECRYPT_FILE");
            intent.putExtra("extra_download_info_uuid", downloadInfo.getUUID());
            rz0.m9082(activity, intent);
            return null;
        } catch (Throwable th) {
            this.f18266 = th.getMessage();
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        MainActivity.a aVar = this.f18268;
        aVar.m10806(false, true);
        super.onPostExecute(r4);
        if (d43.m4749(this.f18266)) {
            return;
        }
        d43.m4315(aVar.getActivity(), this.f18266, 1);
    }
}
