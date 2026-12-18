package i;

import android.app.Activity;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fk1 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f5646;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ String f5647;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f5648;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f5649;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Throwable f5650;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f5651;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f5652;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ jk1 f5653;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ nk1 f5654;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ boolean f5655;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ boolean f5656;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk1(jk1 jk1Var, Activity activity, boolean z, ArrayList arrayList, boolean z2, String str, boolean z3, boolean z4, boolean z5, nk1 nk1Var) {
        super(activity);
        this.f5653 = jk1Var;
        this.f5652 = z;
        this.f5651 = arrayList;
        this.f5646 = z2;
        this.f5647 = str;
        this.f5648 = z3;
        this.f5655 = z4;
        this.f5656 = z5;
        this.f5654 = nk1Var;
        this.f5649 = 0;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        Activity activity = this.f5653.f7863;
        try {
            ArrayList arrayList = new ArrayList();
            HashSet m7379 = this.f5652 ? t80.m9252().m9257().m7379() : null;
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = this.f5651.iterator();
            while (it.hasNext()) {
                ck1 ck1Var = (ck1) it.next();
                if (m7379 == null || !m7379.contains(ck1Var.f3768)) {
                    DownloadInfo downloadInfo = new DownloadInfo(true);
                    boolean z = this.f5646;
                    String str = this.f5647;
                    if (z) {
                        str = str + "/" + ck1Var.f3769;
                    }
                    DownloadInfo dir = downloadInfo.setDir(str);
                    dir.setWifiOnly(this.f5648).setUri(ck1Var.f3768).setType(ck1Var.f3758).setResume(true).setLength(ck1Var.m4010(true)).setName(ck1Var.f3762).setReferer(ck1Var.f3768).setRetry(d43.m4561(activity, false).f11024).setMaxRetries(d43.m4561(activity, false).f11026).setProxy(this.f5655).setAddedOn(currentTimeMillis).setThreadnum(d43.m4561(activity, false).f11066, true).setDefaultLimits(activity).setAdditionalFields(d43.m4459(d43.m4576("key", "iv", ck1Var.f3761, ck1Var.f3765)));
                    currentTimeMillis++;
                    dir.setName(d43.m4506(dir, false));
                    if (t80.m9252().m9257().m7415(dir, null, false)) {
                        arrayList.add(dir);
                    }
                }
            }
            if (arrayList.size() > 0) {
                if (this.f5656) {
                    DownloadService.m10554(activity, arrayList, false, R.id.date_asc);
                }
                this.f5649 = arrayList.size();
            }
        } catch (Throwable th) {
            this.f5650 = th;
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r8) {
        String string;
        Activity activity = this.f5653.f7863;
        super.onPostExecute(r8);
        int i2 = this.f5649;
        boolean z = this.f5656;
        nk1 nk1Var = this.f5654;
        int i3 = R.string.n_links_added;
        if (i2 > 0) {
            if (z) {
                i3 = R.string.n_links_downloaded;
            }
            d43.m4244(activity, activity.getString(i3, Integer.valueOf(i2)), 1);
            nk1Var.onFinish(true);
            return;
        }
        Throwable th = this.f5650;
        if (th == null || TextUtils.isEmpty(th.getMessage())) {
            if (z) {
                i3 = R.string.n_links_downloaded;
            }
            string = activity.getString(i3, 0);
        } else {
            string = this.f5650.getMessage();
        }
        d43.m4315(activity, string, 1);
        nk1Var.onFinish(false);
    }
}
