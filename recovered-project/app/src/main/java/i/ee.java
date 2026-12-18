package i;

import acr.browser.lightning.activity.PageResourceListActivity;
import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import acr.browser.lightning.view.EWebView;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ee implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f4998;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4999;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f5000;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f5001;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f5002;

    public /* synthetic */ ee(Uploader uploader, TransportContext transportContext, int i2, Runnable runnable) {
        this.f4999 = 5;
        this.f5002 = uploader;
        this.f5001 = transportContext;
        this.f5000 = i2;
        this.f4998 = runnable;
    }

    public /* synthetic */ ee(Object obj, int i2, Object obj2, Object obj3, int i3) {
        this.f4999 = i3;
        this.f5002 = obj;
        this.f5000 = i2;
        this.f5001 = obj2;
        this.f4998 = obj3;
    }

    public /* synthetic */ ee(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f4999 = i3;
        this.f5002 = obj;
        this.f5001 = obj2;
        this.f4998 = obj3;
        this.f5000 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f4999;
        if (i2 == 0) {
            BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) this.f5002;
            cr crVar = (cr) this.f5001;
            mi1 mi1Var = (mi1) this.f4998;
            int i3 = this.f5000;
            int i4 = BackupRestoreActivity.f18095;
            crVar.mo4056(new te(backupRestoreActivity, mi1Var, i3, crVar));
            return;
        }
        if (i2 == 1) {
            ((EWebView) this.f5002).lambda$stageStartPageClipboardImage$2((Uri[]) this.f5001, (String) this.f4998, this.f5000);
            return;
        }
        if (i2 == 2) {
            FolderPicker folderPicker = (FolderPicker) this.f5002;
            int i5 = this.f5000;
            AtomicLong atomicLong = (AtomicLong) this.f5001;
            Intent intent = (Intent) this.f4998;
            if (i5 != folderPicker.f17818 || folderPicker.isFinishing() || folderPicker.isDestroyed()) {
                return;
            }
            try {
                FolderPicker.m10721(folderPicker, atomicLong.get(), folderPicker.f17819);
                folderPicker.setResult(-1, intent);
                folderPicker.finish();
                return;
            } catch (Exception e) {
                d43.m4315(folderPicker, e.getMessage(), 1);
                return;
            }
        }
        Object obj = this.f5002;
        if (i2 == 3) {
            ((PageResourceListActivity) obj).lambda$showInfo$12((ai) this.f5001, (View) this.f4998, this.f5000);
            return;
        }
        if (i2 == 4) {
            ((PasswordAutofillManager) obj).lambda$scheduleCredentialCacheLoad$9((Context) this.f5001, (String) this.f4998, this.f5000);
            return;
        }
        if (i2 == 5) {
            ((Uploader) obj).lambda$upload$1((TransportContext) this.f5001, this.f5000, (Runnable) this.f4998);
            return;
        }
        lz2 lz2Var = (lz2) obj;
        int i6 = this.f5000;
        EWebView eWebView = (EWebView) this.f5001;
        String str = (String) this.f4998;
        if (!lz2Var.f9250 && lz2Var.f9260.get() == i6 && eWebView == lz2Var.f9245) {
            try {
                eWebView.evaluateJavascript(str, null);
            } catch (Throwable unused) {
            }
        }
    }
}
