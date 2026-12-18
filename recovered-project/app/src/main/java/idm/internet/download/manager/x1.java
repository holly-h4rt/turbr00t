package idm.internet.download.manager;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.d43;
import i.kr0;
import i.kr2;
import i.rz0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f18356;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ y1 f18357;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(y1 y1Var, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f18357 = y1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        y1 y1Var = this.f18357;
        try {
            FragmentActivity activity = y1Var.f18362.f18083.f18153.getActivity();
            DownloadInfo downloadInfo = y1Var.f18361;
            kr2 kr2Var = DownloadService.f17625;
            Intent intent = new Intent(activity, (Class<?>) DownloadService.class);
            intent.setAction("com.turbr00t.idm:ACTION_DECRYPT_FILE");
            intent.putExtra("extra_download_info_uuid", downloadInfo.getUUID());
            rz0.m9082(activity, intent);
            return null;
        } catch (Throwable th) {
            this.f18356 = th.getMessage();
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r5) {
        b2 b2Var = this.f18357.f18362;
        b2Var.f18083.f18153.m10806(false, true);
        super.onPostExecute(r5);
        if (d43.m4749(this.f18356)) {
            return;
        }
        d43.m4315(b2Var.f18083.f18153.getActivity(), this.f18356, 1);
    }
}
