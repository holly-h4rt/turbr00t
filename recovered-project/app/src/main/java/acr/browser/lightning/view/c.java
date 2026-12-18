package acr.browser.lightning.view;

import acr.browser.lightning.view.IDMDownloadListener;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.kr0;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f489;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f490;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ kr0 f491;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ mi1 f492;

    public /* synthetic */ c(kr0 kr0Var, DownloadInfo downloadInfo, mi1 mi1Var, int i2) {
        this.f489 = i2;
        this.f491 = kr0Var;
        this.f490 = downloadInfo;
        this.f492 = mi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f489;
        mi1 mi1Var = this.f492;
        DownloadInfo downloadInfo = this.f490;
        kr0 kr0Var = this.f491;
        if (i2 != 0) {
            ((IDMDownloadListener.AnonymousClass11.AnonymousClass2) kr0Var).lambda$onPostExecute$0(downloadInfo, mi1Var);
        } else {
            ((IDMDownloadListener.AnonymousClass10.AnonymousClass1) kr0Var).lambda$onPostExecute$0(downloadInfo, mi1Var);
        }
    }
}
