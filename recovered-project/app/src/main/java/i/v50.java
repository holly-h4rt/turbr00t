package i;

import android.app.Activity;
import com.aspsine.multithreaddownload.DownloadInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v50 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f14988;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ c01 f14989;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f14990;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f14991;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Activity f14992;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Runnable f14993;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v50(c01 c01Var, DownloadInfo downloadInfo, boolean z, Runnable runnable, Activity activity, mi1 mi1Var, c01 c01Var2) {
        super(c01Var);
        this.f14990 = downloadInfo;
        this.f14991 = z;
        this.f14993 = runnable;
        this.f14992 = activity;
        this.f14988 = mi1Var;
        this.f14989 = c01Var2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        DownloadInfo downloadInfo = this.f14990;
        d43.m4227(downloadInfo);
        t80.m9252().m9257().m7425(downloadInfo);
        return null;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        Runnable runnable;
        if (this.f14991 && (runnable = this.f14993) != null) {
            runnable.run();
        }
        idm.internet.download.manager.a.m10855(this.f14992.getApplicationContext(), this.f14990, true);
        idm.internet.download.manager.a.m10848(this.f14988, this.f14989);
    }
}
