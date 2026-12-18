package acr.browser.lightning.view;

import acr.browser.lightning.view.IDMDownloadListener;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.kr0;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f513;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f514;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ kr0 f515;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ mi1 f516;

    public /* synthetic */ j(kr0 kr0Var, DownloadInfo downloadInfo, mi1 mi1Var, int i2) {
        this.f513 = i2;
        this.f515 = kr0Var;
        this.f514 = downloadInfo;
        this.f516 = mi1Var;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f513;
        mi1 mi1Var2 = this.f516;
        DownloadInfo downloadInfo = this.f514;
        kr0 kr0Var = this.f515;
        if (i2 != 0) {
            ((IDMDownloadListener.AnonymousClass11.AnonymousClass2) kr0Var).lambda$onPostExecute$8(downloadInfo, mi1Var2, mi1Var, m30Var);
        } else {
            ((IDMDownloadListener.AnonymousClass10.AnonymousClass1) kr0Var).lambda$onPostExecute$8(downloadInfo, mi1Var2, mi1Var, m30Var);
        }
    }
}
