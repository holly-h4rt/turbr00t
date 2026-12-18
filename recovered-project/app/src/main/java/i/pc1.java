package i;

import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class pc1 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11630;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f11631;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f11632;

    public /* synthetic */ pc1(MainActivity mainActivity, DownloadInfo downloadInfo, int i2) {
        this.f11630 = i2;
        this.f11631 = mainActivity;
        this.f11632 = downloadInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f11630;
        DownloadInfo downloadInfo = this.f11632;
        if (i2 == 0) {
            int i3 = MainActivity.f17890;
            idm.internet.download.manager.a.m10890(this.f11631.getActivity2(), downloadInfo, null, null);
            return;
        }
        int i4 = MainActivity.f17890;
        idm.internet.download.manager.a.m10876(this.f11631, false, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getCookies(), downloadInfo.getUserAgent(), null, downloadInfo.getAdditionalHeadersMap(), false, true, null, downloadInfo.isSecureUri(), downloadInfo.isProxy());
    }
}
