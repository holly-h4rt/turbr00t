package i;

import android.app.Activity;
import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class za0 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17214;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f17215;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ v7 f17216;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f17217;

    public /* synthetic */ za0(v7 v7Var, DownloadInfo downloadInfo, boolean z, int i2) {
        this.f17214 = i2;
        this.f17216 = v7Var;
        this.f17215 = downloadInfo;
        this.f17217 = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Activity activity;
        int i2 = this.f17214;
        DownloadInfo downloadInfo = this.f17215;
        v7 v7Var = this.f17216;
        if (i2 != 0) {
            activity = (MainActivity) v7Var;
            int i3 = MainActivity.f17890;
        } else {
            activity = (Downloader) v7Var;
            int i4 = Downloader.f17708;
        }
        idm.internet.download.manager.a.m10876(activity, false, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getCookies(), downloadInfo.getUserAgent(), null, downloadInfo.getAdditionalHeadersMap(), this.f17217, false, null, downloadInfo.isSecureUri(), downloadInfo.isProxy());
    }
}
