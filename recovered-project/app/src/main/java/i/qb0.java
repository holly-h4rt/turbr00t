package i;

import android.app.Activity;
import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qb0 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12160;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f12161;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ t80 f12162;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qb0(t80 t80Var, Activity activity, mi1 mi1Var, int i2) {
        super(activity, false, -1);
        this.f12160 = i2;
        this.f12162 = t80Var;
        this.f12161 = mi1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f12160;
        t80 t80Var = this.f12162;
        if (i2 != 0) {
            mz m9257 = t80.m9252().m9257();
            tb0 tb0Var = (tb0) t80Var.f13864;
            m9257.m7447(tb0Var.f13919.f17336, tb0Var.f13942, tb0Var.f13950);
            return null;
        }
        tb0 tb0Var2 = (tb0) t80Var.f13864;
        ub0 ub0Var = (ub0) tb0Var2.f13947;
        DownloadInfo downloadInfo = tb0Var2.f13942;
        downloadInfo.resetDynamicData(false, false);
        mi1 mi1Var = this.f12161;
        if (mi1Var.m7286() == 2) {
            t80.m9252().m9257().m7369(downloadInfo.getDir(), downloadInfo.getName());
        }
        if (mi1Var.m7286() == 2 || d43.m4520(downloadInfo)) {
            d43.m4405(ub0Var.f14548.getApplicationContext(), downloadInfo, true);
        }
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
        if (!t80.m9252().m9257().m7422(downloadInfo, tb0Var2.f13950)) {
            jk.m6318(ub0Var.f14548.getString(R.string.some_error_occurred));
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r5) {
        Context applicationContext;
        String string;
        int i2 = this.f12160;
        mi1 mi1Var = this.f12161;
        t80 t80Var = this.f12162;
        super.onPostExecute(r5);
        tb0 tb0Var = (tb0) t80Var.f13864;
        boolean z = d43.m4567(((ub0) tb0Var.f13947).f14548.getApplicationContext()).f11030;
        if (i2 != 0) {
            if (!z) {
                applicationContext = ((ub0) tb0Var.f13947).f14548.getApplicationContext();
                string = ((ub0) tb0Var.f13947).f14548.getString(R.string.added_file, tb0Var.f13942.getName());
                d43.m4244(applicationContext, string, 1);
            }
        } else if (!z) {
            applicationContext = ((ub0) tb0Var.f13947).f14548.getApplicationContext();
            string = ((ub0) tb0Var.f13947).f14548.getString(R.string.added_file, tb0Var.f13942.getName());
            d43.m4244(applicationContext, string, 1);
        }
        idm.internet.download.manager.a.m10855(((ub0) tb0Var.f13947).f14548.getApplicationContext(), tb0Var.f13942, false);
        mi1Var.dismiss();
        tb0Var.f13945.dismiss();
    }
}
