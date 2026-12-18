package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.Downloader;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vu1 implements DialogInterface.OnDismissListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f15439;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15440;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f15441;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f15442;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f15443;

    public /* synthetic */ vu1(Object obj, KeyEvent.Callback callback, Object obj2, Object obj3, int i2) {
        this.f15440 = i2;
        this.f15441 = obj;
        this.f15443 = callback;
        this.f15442 = obj2;
        this.f15439 = obj3;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.f15440;
        Object obj = this.f15439;
        Object obj2 = this.f15442;
        KeyEvent.Callback callback = this.f15443;
        Object obj3 = this.f15441;
        if (i2 == 0) {
            ((PasswordManagerActivity) obj3).lambda$showSetupOrChangePinDialog$16((MaterialEditText) callback, (MaterialEditText) obj2, (mi1) obj, dialogInterface);
            return;
        }
        if (i2 == 1) {
            ((PasswordManagerActivity) obj3).lambda$showEncryptedExportPasswordDialog$45((MaterialEditText) callback, (MaterialEditText) obj2, (mi1) obj, dialogInterface);
            return;
        }
        ib ibVar = (ib) obj3;
        DownloadInfo downloadInfo = (DownloadInfo) obj2;
        z80 z80Var = (z80) obj;
        AtomicBoolean atomicBoolean = ibVar.f7159;
        ((Downloader) callback).getLifecycle().mo5098(ibVar.f7152);
        hb hbVar = ibVar.f7148;
        if (hbVar != null) {
            hbVar.m5789();
            ibVar.f7148 = null;
        }
        pu puVar = (pu) ibVar.f7158.getAndSet(null);
        if (puVar != null) {
            puVar.m8258();
        }
        ibVar.f7154.shutdownNow();
        ibVar.O = true;
        if (!atomicBoolean.get() && !ibVar.f7156) {
            idm.internet.download.manager.a.m10855(ibVar.f7144, downloadInfo, true);
        }
        atomicBoolean.get();
        Downloader downloader = (Downloader) z80Var.f17183;
        downloader.f17712 = null;
        downloader.finish();
    }
}
