package i;

import android.app.Activity;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n50 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Activity f10004;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f10005;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f10006;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10007;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f10008;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ List f10009;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f10010;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ mi1 f10011;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n50(Activity activity, DownloadInfo downloadInfo, DownloadInfo downloadInfo2, List list, Activity activity2, mi1 mi1Var, mi1 mi1Var2, mi1 mi1Var3, int i2) {
        super(activity, false, -1);
        this.f10007 = i2;
        this.f10008 = downloadInfo;
        this.f10010 = downloadInfo2;
        this.f10009 = list;
        this.f10004 = activity2;
        this.f10005 = mi1Var;
        this.f10006 = mi1Var2;
        this.f10011 = mi1Var3;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f10007;
        List list = this.f10009;
        DownloadInfo downloadInfo = this.f10010;
        DownloadInfo downloadInfo2 = this.f10008;
        if (i2 != 0) {
            t80.m9252().m9257().m7447(downloadInfo2.getUUID(), downloadInfo, list);
        } else {
            t80.m9252().m9257().m7447(downloadInfo2.getUUID(), downloadInfo, list);
            DownloadService.m10557(d43.f4112, downloadInfo2.getUUID(), null);
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r6) {
        mi1 mi1Var = this.f10011;
        mi1 mi1Var2 = this.f10006;
        mi1 mi1Var3 = this.f10005;
        DownloadInfo downloadInfo = this.f10010;
        Activity activity = this.f10004;
        super.onPostExecute(r6);
        idm.internet.download.manager.a.m10855(activity.getApplicationContext(), downloadInfo, false);
        mi1Var3.dismiss();
        mi1Var2.dismiss();
        mi1Var.dismiss();
    }
}
