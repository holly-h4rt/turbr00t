package i;

import acr.browser.lightning.view.IDMDownloadListener;
import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ax0 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2889;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ IDMDownloadListener f2890;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f2891;

    public /* synthetic */ ax0(IDMDownloadListener iDMDownloadListener, DownloadInfo downloadInfo, int i2) {
        this.f2889 = i2;
        this.f2890 = iDMDownloadListener;
        this.f2891 = downloadInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f2889;
        DownloadInfo downloadInfo = this.f2891;
        IDMDownloadListener iDMDownloadListener = this.f2890;
        if (i2 != 0) {
            iDMDownloadListener.lambda$showAddDialog$20(downloadInfo, view);
        } else {
            iDMDownloadListener.lambda$showAddDialog$17(downloadInfo, view);
        }
    }
}
