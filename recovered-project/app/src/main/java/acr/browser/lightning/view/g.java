package acr.browser.lightning.view;

import acr.browser.lightning.view.IDMDownloadListener;
import android.app.Dialog;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.kr0;
import i.mi1;
import i.n9;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements n9 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ kr0 f506;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f507;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f508;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ mi1 f509;

    public /* synthetic */ g(kr0 kr0Var, DownloadInfo downloadInfo, mi1 mi1Var, int i2) {
        this.f508 = i2;
        this.f506 = kr0Var;
        this.f507 = downloadInfo;
        this.f509 = mi1Var;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f508;
        mi1 mi1Var = this.f509;
        DownloadInfo downloadInfo = this.f507;
        kr0 kr0Var = this.f506;
        if (i2 != 0) {
            ((IDMDownloadListener.AnonymousClass11.AnonymousClass2) kr0Var).lambda$onPostExecute$4(downloadInfo, mi1Var, (Dialog) obj);
        } else {
            ((IDMDownloadListener.AnonymousClass10.AnonymousClass1) kr0Var).lambda$onPostExecute$4(downloadInfo, mi1Var, (Dialog) obj);
        }
    }
}
