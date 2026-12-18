package idm.internet.download.manager;

import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import i.d43;
import i.kr0;
import i.t80;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v0 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ int f18324;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ int f18325;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ int f18326;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ boolean f18327;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f18328;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f18329;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f18330;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ w0 f18331;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(w0 w0Var, FragmentActivity fragmentActivity, boolean z, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4) {
        super(fragmentActivity);
        this.f18331 = w0Var;
        this.f18327 = z;
        this.f18328 = z2;
        this.f18330 = z3;
        this.f18329 = z4;
        this.f18324 = i2;
        this.f18325 = i3;
        this.f18326 = i4;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        w0 w0Var = this.f18331;
        try {
            for (DownloadInfo downloadInfo : w0Var.f18344.f17957.f18151.values()) {
                if (!downloadInfo.isBlob() && !downloadInfo.isMergeStateAny(true, true) && !downloadInfo.isDecryptStateAny()) {
                    downloadInfo.setWifiOnly(this.f18327).setProxy(this.f18328).setRetry(this.f18330).setMoveFile(this.f18329);
                    downloadInfo.setDownLimit(this.f18324);
                    if (w0Var.f18347.get()) {
                        int i2 = w0Var.f18345.get();
                        int i3 = this.f18325;
                        if (i2 != i3) {
                            downloadInfo.setThreadCountUser(i3);
                        }
                    }
                    if (downloadInfo.isTorrent() && d43.f4106.get()) {
                        downloadInfo.setUpLimit(this.f18326);
                    }
                    t80.m9252().m9257().m7419(downloadInfo);
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        MainActivity.a aVar = this.f18331.f18344;
        aVar.m10806(false, true);
        super.onPostExecute(r4);
        d43.m4244(aVar.getActivity(), aVar.getString(R.string.download_settings_changed), 1);
    }
}
