package i;

import android.app.Activity;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ie1 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f7231;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ fe1 f7232;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7233;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f7234;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f7235;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ List f7236;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ie1(fe1 fe1Var, Activity activity, DownloadInfo downloadInfo, List list, mi1 mi1Var, mi1 mi1Var2, int i2) {
        super(activity, false, -1);
        this.f7233 = i2;
        this.f7232 = fe1Var;
        this.f7234 = downloadInfo;
        this.f7236 = list;
        this.f7235 = mi1Var;
        this.f7231 = mi1Var2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        List list = this.f7236;
        DownloadInfo downloadInfo = this.f7234;
        fe1 fe1Var = this.f7232;
        mz m9257 = t80.m9252().m9257();
        zi2 zi2Var = fe1Var.f5540;
        m9257.m7447(zi2Var.f17336, downloadInfo, list);
        DownloadService.m10557(((je1) fe1Var.f5568).f7775.getApplicationContext(), zi2Var.f17336, Boolean.valueOf(downloadInfo.isSystemDownload()));
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r3) {
        mi1 mi1Var = this.f7231;
        mi1 mi1Var2 = this.f7235;
        super.onPostExecute(r3);
        mi1Var2.dismiss();
        mi1Var.dismiss();
    }
}
