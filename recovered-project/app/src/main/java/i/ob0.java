package i;

import android.app.Activity;
import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ob0 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10646;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ tb0 f10647;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ob0(tb0 tb0Var, Activity activity, int i2) {
        super(activity, false, -1);
        this.f10646 = i2;
        this.f10647 = tb0Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        String string;
        int i2 = this.f10646;
        tb0 tb0Var = this.f10647;
        if (i2 != 0) {
            DownloadInfo downloadInfo = tb0Var.f13942;
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
            Downloader downloader = ((ub0) tb0Var.f13947).f14548;
            DownloadInfo resetDynamicData = downloadInfo.resetDynamicData(false, false);
            downloader.getApplicationContext();
            resetDynamicData.setName(d43.m4506(downloadInfo, false));
            try {
                if (tb0Var.f13943.isChecked() && tb0Var.f13948.isChecked()) {
                    t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), tb0Var.f13946.isChecked());
                }
            } catch (Exception unused2) {
            }
            if (t80.m9252().m9257().m7422(downloadInfo, tb0Var.f13950)) {
                return null;
            }
            string = downloader.getString(R.string.some_error_occurred);
        } else {
            DownloadInfo downloadInfo2 = tb0Var.f13942;
            try {
                t80.m9252().m9258(downloadInfo2.getUUID());
            } catch (Throwable unused3) {
            }
            try {
                if (tb0Var.f13943.isChecked() && tb0Var.f13948.isChecked() && (!d43.m4749(downloadInfo2.getUser()) || !d43.m4749(downloadInfo2.getPass()))) {
                    t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo2.getUri()), downloadInfo2.getUser(), downloadInfo2.getPass(), tb0Var.f13946.isChecked());
                }
            } catch (Exception unused4) {
            }
            if (t80.m9252().m9257().m7422(downloadInfo2, tb0Var.f13950)) {
                return null;
            }
            string = ((ub0) tb0Var.f13947).f14548.getString(R.string.some_error_occurred);
        }
        jk.m6318(string);
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r6) {
        Context applicationContext;
        String string;
        int i2 = this.f10646;
        tb0 tb0Var = this.f10647;
        super.onPostExecute(r6);
        DownloadInfo downloadInfo = tb0Var.f13942;
        ub0 ub0Var = (ub0) tb0Var.f13947;
        if (i2 != 0) {
            if (!d43.m4567(ub0Var.f14548.getApplicationContext()).f11030) {
                applicationContext = ub0Var.f14548.getApplicationContext();
                string = ub0Var.f14548.getString(R.string.added_file, downloadInfo.getName());
                d43.m4244(applicationContext, string, 1);
            }
        } else if (!d43.m4567(ub0Var.f14548.getApplicationContext()).f11030) {
            applicationContext = ub0Var.f14548.getApplicationContext();
            string = ub0Var.f14548.getString(R.string.added_file, downloadInfo.getName());
            d43.m4244(applicationContext, string, 1);
        }
        idm.internet.download.manager.a.m10855(ub0Var.f14548.getApplicationContext(), downloadInfo, false);
        tb0Var.f13944.dismiss();
    }
}
