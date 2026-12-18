package i;

import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.Downloader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class xa0 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16158;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Downloader f16159;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f16160;

    public /* synthetic */ xa0(Downloader downloader, DownloadInfo downloadInfo, int i2) {
        this.f16158 = i2;
        this.f16159 = downloader;
        this.f16160 = downloadInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f16158;
        DownloadInfo downloadInfo = this.f16160;
        if (i2 == 0) {
            int i3 = Downloader.f17708;
            idm.internet.download.manager.a.m10890(this.f16159, downloadInfo, null, null);
            return;
        }
        int i4 = Downloader.f17708;
        idm.internet.download.manager.a.m10876(this.f16159, false, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getCookies(), downloadInfo.getUserAgent(), null, downloadInfo.getAdditionalHeadersMap(), false, true, null, downloadInfo.isSecureUri(), downloadInfo.isProxy());
    }
}
