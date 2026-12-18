package idm.internet.download.manager;

import com.aspsine.multithreaddownload.DownloadInfo;
import i.bb1;
import i.d43;
import i.t80;
import idm.internet.download.manager.MainActivity;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m0 extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ boolean f18213;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f18214;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18215;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(MainActivity.a aVar, MainActivity mainActivity, boolean z, DownloadInfo downloadInfo) {
        super(mainActivity);
        this.f18215 = aVar;
        this.f18213 = z;
        this.f18214 = downloadInfo;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        MainActivity.a aVar = this.f18215;
        DownloadInfo downloadInfo = this.f18214;
        boolean z = this.f18213;
        if (z) {
            downloadInfo.resetDynamicData(true, z);
            t80.m9252().m9281(Arrays.asList(downloadInfo.getUUID()));
            d43.m4405(aVar.getActivity(), downloadInfo, true);
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
        }
        aVar.getActivity();
        DownloadService.m10560(aVar.getActivity(), downloadInfo, false);
        return null;
    }

    @Override // i.bb1
    public final /* bridge */ /* synthetic */ void onSuccess2(Object obj) {
    }
}
