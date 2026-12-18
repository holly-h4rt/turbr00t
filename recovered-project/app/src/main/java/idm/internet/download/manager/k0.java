package idm.internet.download.manager;

import com.aspsine.multithreaddownload.DownloadInfo;
import i.bb1;
import i.d43;
import i.t80;
import idm.internet.download.manager.MainActivity;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k0 extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ boolean f18199;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18200;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18201;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(MainActivity.a aVar, MainActivity mainActivity, boolean z, DownloadInfo downloadInfo) {
        super(mainActivity);
        this.f18201 = aVar;
        this.f18199 = z;
        this.f18200 = downloadInfo;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        MainActivity.a aVar = this.f18201;
        DownloadInfo downloadInfo = this.f18200;
        boolean z = this.f18199;
        if (z) {
            downloadInfo.resetDynamicData(true, z);
            t80.m9252().m9281(Arrays.asList(downloadInfo.getUUID()));
            d43.m4405(aVar.getActivity(), downloadInfo, true);
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
        }
        DownloadService.m10560(aVar.getActivity(), downloadInfo, false);
        return null;
    }

    @Override // i.bb1
    public final /* bridge */ /* synthetic */ void onSuccess2(Object obj) {
    }
}
