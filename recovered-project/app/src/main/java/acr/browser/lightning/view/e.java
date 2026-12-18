package acr.browser.lightning.view;

import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.ServiceWorkerDownloadBridge;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.li1;
import i.m30;
import i.mi1;
import i.xg0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f501;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f502;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ xg0 f503;

    public /* synthetic */ e(xg0 xg0Var, Object obj, int i2) {
        this.f501 = i2;
        this.f503 = xg0Var;
        this.f502 = obj;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f501;
        Object obj = this.f502;
        xg0 xg0Var = this.f503;
        if (i2 == 0) {
            ((IDMDownloadListener.AnonymousClass10.AnonymousClass1) xg0Var).lambda$onPostExecute$2((mi1) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 1) {
            ((IDMDownloadListener.AnonymousClass11.AnonymousClass2) xg0Var).lambda$onPostExecute$2((mi1) obj, mi1Var, m30Var);
        } else if (i2 != 2) {
            ((IDMDownloadListener.SaveBlobTask) xg0Var).lambda$new$0((ServiceWorkerDownloadBridge.Prepared) obj, mi1Var, m30Var);
        } else {
            ((IDMDownloadListener.Connect) xg0Var).lambda$onPostExecute$2((DownloadInfo) obj, mi1Var, m30Var);
        }
    }
}
