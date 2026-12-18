package i;

import android.app.Activity;
import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xb0 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16176;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ tb0 f16177;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb0(tb0 tb0Var, Activity activity, int i2) {
        super(activity, false, -1);
        this.f16176 = i2;
        this.f16177 = tb0Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        DownloadInfo downloadInfo;
        String string;
        Context applicationContext;
        int i2 = this.f16176;
        tb0 tb0Var = this.f16177;
        if (i2 == 0) {
            downloadInfo = tb0Var.f13942;
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
            Downloader downloader = ((bc0) tb0Var.f13947).f3147;
            downloader.getApplicationContext();
            downloadInfo.setName(d43.m4506(downloadInfo, false));
            try {
                if (tb0Var.f13943.isChecked() && tb0Var.f13948.isChecked()) {
                    t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), tb0Var.f13946.isChecked());
                }
            } catch (Exception unused2) {
            }
            if (t80.m9252().m9257().m7422(downloadInfo, tb0Var.f13950)) {
                applicationContext = downloader.getApplicationContext();
                DownloadService.m10560(applicationContext, downloadInfo, false);
                return null;
            }
            string = downloader.getString(R.string.some_error_occurred);
            jk.m6318(string);
            return null;
        }
        downloadInfo = tb0Var.f13942;
        try {
            t80.m9252().m9258(downloadInfo.getUUID());
        } catch (Throwable unused3) {
        }
        try {
            if (tb0Var.f13943.isChecked() && tb0Var.f13948.isChecked() && (!d43.m4749(downloadInfo.getUser()) || !d43.m4749(downloadInfo.getPass()))) {
                t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), tb0Var.f13946.isChecked());
            }
        } catch (Exception unused4) {
        }
        boolean m7422 = t80.m9252().m9257().m7422(downloadInfo, tb0Var.f13950);
        Downloader downloader2 = ((bc0) tb0Var.f13947).f3147;
        if (m7422) {
            applicationContext = downloader2.getApplicationContext();
            DownloadService.m10560(applicationContext, downloadInfo, false);
            return null;
        }
        string = downloader2.getString(R.string.some_error_occurred);
        jk.m6318(string);
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        Context applicationContext;
        String string;
        int i2 = this.f16176;
        tb0 tb0Var = this.f16177;
        super.onPostExecute(r4);
        bc0 bc0Var = (bc0) tb0Var.f13947;
        boolean z = d43.m4567(bc0Var.f3147.getApplicationContext()).f11030;
        if (i2 != 0) {
            if (!z) {
                applicationContext = bc0Var.f3147.getApplicationContext();
                string = bc0Var.f3147.getString(R.string.downloading_file, tb0Var.f13942.getName());
                d43.m4244(applicationContext, string, 1);
            }
        } else if (!z) {
            applicationContext = bc0Var.f3147.getApplicationContext();
            string = bc0Var.f3147.getString(R.string.downloading_file, tb0Var.f13942.getName());
            d43.m4244(applicationContext, string, 1);
        }
        tb0Var.f13944.dismiss();
    }
}
