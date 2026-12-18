package i;

import android.app.Activity;
import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class he1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6604;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ fe1 f6605;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ he1(fe1 fe1Var, Activity activity, int i2) {
        super(activity, false, -1);
        this.f6604 = i2;
        this.f6605 = fe1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        DownloadInfo downloadInfo;
        Context applicationContext;
        int i2 = this.f6604;
        fe1 fe1Var = this.f6605;
        if (i2 != 0) {
            downloadInfo = fe1Var.f5563;
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
            MainActivity mainActivity = ((je1) fe1Var.f5568).f7775;
            mainActivity.getApplicationContext();
            downloadInfo.setName(d43.m4506(downloadInfo, false));
            try {
                if (fe1Var.f5573.isChecked() && fe1Var.f5566.get()) {
                    t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), fe1Var.f5564.isChecked());
                }
            } catch (Exception unused2) {
            }
            t80.m9252().m9257().m7422(downloadInfo, fe1Var.f5575);
            applicationContext = mainActivity.getApplicationContext();
        } else {
            downloadInfo = fe1Var.f5563;
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused3) {
            }
            try {
                if (fe1Var.f5573.isChecked() && fe1Var.f5566.get()) {
                    t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), fe1Var.f5564.isChecked());
                }
            } catch (Exception unused4) {
            }
            t80.m9252().m9257().m7422(downloadInfo, fe1Var.f5575);
            applicationContext = ((je1) fe1Var.f5568).f7775.getApplicationContext();
        }
        DownloadService.m10560(applicationContext, downloadInfo, false);
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r2) {
        fe1 fe1Var = this.f6605;
        super.onPostExecute(r2);
        fe1Var.f5574.dismiss();
    }
}
