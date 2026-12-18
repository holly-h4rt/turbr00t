package i;

import android.app.Activity;
import com.aspsine.multithreaddownload.DownloadInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ee1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5004;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f5005;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ed1 f5006;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ee1(ed1 ed1Var, Activity activity, mi1 mi1Var, int i2) {
        super(activity, false, -1);
        this.f5004 = i2;
        this.f5006 = ed1Var;
        this.f5005 = mi1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f5004;
        ed1 ed1Var = this.f5006;
        if (i2 != 0) {
            mz m9257 = t80.m9252().m9257();
            fe1 fe1Var = (fe1) ed1Var.f4996;
            m9257.m7447(fe1Var.f5540.f17336, fe1Var.f5563, fe1Var.f5575);
        } else {
            fe1 fe1Var2 = (fe1) ed1Var.f4996;
            DownloadInfo resetDynamicData = fe1Var2.f5563.resetDynamicData(false, fe1Var2.f5567);
            ((ge1) fe1Var2.f5568).f6144.getApplicationContext();
            DownloadInfo downloadInfo = fe1Var2.f5563;
            resetDynamicData.setName(d43.m4506(downloadInfo, true));
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
            try {
                if (fe1Var2.f5573.isChecked() && fe1Var2.f5566.get()) {
                    t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), fe1Var2.f5564.isChecked());
                }
            } catch (Exception unused2) {
            }
            t80.m9252().m9257().m7422(downloadInfo, fe1Var2.f5575);
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r3) {
        ed1 ed1Var = this.f5006;
        mi1 mi1Var = this.f5005;
        super.onPostExecute(r3);
        mi1Var.dismiss();
        ((fe1) ed1Var.f4996).f5572.dismiss();
    }
}
