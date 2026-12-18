package idm.internet.download.manager;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.kr0;
import i.mz;
import i.t80;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o0 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18223;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f18224;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Context f18225;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(FragmentActivity fragmentActivity, DownloadInfo downloadInfo, boolean z, Context context) {
        super(fragmentActivity);
        this.f18223 = downloadInfo;
        this.f18224 = z;
        this.f18225 = context;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        mz m9257 = t80.m9252().m9257();
        DownloadInfo downloadInfo = this.f18223;
        m9257.m7425(downloadInfo);
        if (!this.f18224) {
            return null;
        }
        DownloadService.m10560(this.f18225, downloadInfo, false);
        return null;
    }
}
