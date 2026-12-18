package i;

import android.app.Activity;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ac0 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2663;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f2664;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ zb0 f2665;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ac0(zb0 zb0Var, Activity activity, mi1 mi1Var, int i2) {
        super(activity, false, -1);
        this.f2663 = i2;
        this.f2665 = zb0Var;
        this.f2664 = mi1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f2663;
        zb0 zb0Var = this.f2665;
        if (i2 != 0) {
            mz m9257 = t80.m9252().m9257();
            tb0 tb0Var = zb0Var.f17231;
            m9257.m7447(tb0Var.f13919.f17336, tb0Var.f13942, tb0Var.f13950);
            DownloadService.m10557(((bc0) tb0Var.f13947).f3147.getApplicationContext(), tb0Var.f13919.f17336, null);
        } else {
            tb0 tb0Var2 = zb0Var.f17231;
            DownloadInfo resetDynamicData = tb0Var2.f13942.resetDynamicData(false, false);
            bc0 bc0Var = (bc0) tb0Var2.f13947;
            bc0Var.f3147.getApplicationContext();
            DownloadInfo downloadInfo = tb0Var2.f13942;
            resetDynamicData.setName(d43.m4506(downloadInfo, true));
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
            try {
                if (tb0Var2.f13943.isChecked() && tb0Var2.f13948.isChecked()) {
                    t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), tb0Var2.f13946.isChecked());
                }
            } catch (Exception unused2) {
            }
            boolean m7422 = t80.m9252().m9257().m7422(downloadInfo, tb0Var2.f13950);
            Downloader downloader = bc0Var.f3147;
            if (m7422) {
                DownloadService.m10560(downloader.getApplicationContext(), downloadInfo, false);
            } else {
                jk.m6318(downloader.getString(R.string.some_error_occurred));
            }
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r6) {
        int i2 = this.f2663;
        mi1 mi1Var = this.f2664;
        zb0 zb0Var = this.f2665;
        super.onPostExecute(r6);
        tb0 tb0Var = zb0Var.f17231;
        boolean z = d43.m4567(((bc0) tb0Var.f13947).f3147.getApplicationContext()).f11030;
        if (i2 != 0) {
            if (!z) {
                d43.m4244(((bc0) tb0Var.f13947).f3147.getApplicationContext(), ((bc0) tb0Var.f13947).f3147.getString(R.string.downloading_file, tb0Var.f13942.getName()), 1);
            }
            idm.internet.download.manager.a.m10855(((bc0) tb0Var.f13947).f3147.getApplicationContext(), tb0Var.f13942, false);
        } else if (!z) {
            d43.m4244(((bc0) tb0Var.f13947).f3147.getApplicationContext(), ((bc0) tb0Var.f13947).f3147.getString(R.string.downloading_file, tb0Var.f13942.getName()), 1);
        }
        mi1Var.dismiss();
        tb0Var.f13945.dismiss();
    }
}
