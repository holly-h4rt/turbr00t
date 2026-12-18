package i;

import android.app.Activity;
import com.aspsine.multithreaddownload.DownloadInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ce1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3685;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ fe1 f3686;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ce1(fe1 fe1Var, Activity activity, int i2) {
        super(activity, false, -1);
        this.f3685 = i2;
        this.f3686 = fe1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        if (r8.f5566.get() != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if (r8.f5566.get() != false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.aspsine.multithreaddownload.DownloadInfo] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.aspsine.multithreaddownload.DownloadInfo] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        DownloadInfo downloadInfo = this.f3685;
        fe1 fe1Var = this.f3686;
        if (downloadInfo == 0) {
            downloadInfo = fe1Var.f5563;
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
            if (fe1Var.f5573.isChecked()) {
                downloadInfo = downloadInfo;
            }
            t80.m9252().m9257().m7422(downloadInfo, fe1Var.f5575);
            return null;
        }
        downloadInfo = fe1Var.f5563;
        try {
            t80.m9252().m9258(downloadInfo.getUUID());
        } catch (Throwable unused2) {
        }
        DownloadInfo resetDynamicData = downloadInfo.resetDynamicData(false, fe1Var.f5567);
        ((ge1) fe1Var.f5568).f6144.getApplicationContext();
        resetDynamicData.setName(d43.m4506(downloadInfo, false));
        if (fe1Var.f5573.isChecked()) {
            downloadInfo = downloadInfo;
        }
        t80.m9252().m9257().m7422(downloadInfo, fe1Var.f5575);
        return null;
        t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), fe1Var.f5564.isChecked());
        t80.m9252().m9257().m7422(downloadInfo, fe1Var.f5575);
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r2) {
        fe1 fe1Var = this.f3686;
        super.onPostExecute(r2);
        fe1Var.f5574.dismiss();
    }
}
