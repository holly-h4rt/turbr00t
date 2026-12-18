package i;

import acr.browser.lightning.browser.BrowserPresenter;
import acr.browser.lightning.utils.ClosedTabInfo;
import acr.browser.lightning.view.JSInterface;
import android.content.Context;
import android.content.Intent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import carbon.widget.CheckBox;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7472;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f7473;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f7474;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f7475;

    public /* synthetic */ j(androidx.fragment.app.z zVar, androidx.fragment.app.z zVar2, boolean z, aa aaVar) {
        this.f7472 = 3;
        this.f7475 = zVar;
        this.f7474 = zVar2;
        this.f7473 = z;
    }

    public /* synthetic */ j(Object obj, Object obj2, boolean z, int i2) {
        this.f7472 = i2;
        this.f7475 = obj;
        this.f7474 = obj2;
        this.f7473 = z;
    }

    public /* synthetic */ j(Object obj, boolean z, Object obj2, int i2) {
        this.f7472 = i2;
        this.f7475 = obj;
        this.f7473 = z;
        this.f7474 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f7472;
        Object obj = this.f7474;
        boolean z = this.f7473;
        Object obj2 = this.f7475;
        switch (i2) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                int measuredHeight = ((FrameLayout) obj2).getMeasuredHeight();
                if (measuredHeight > 0) {
                    bottomSheetBehavior.setPeekHeight(measuredHeight);
                    if (!z) {
                        return;
                    }
                } else if (!z) {
                    return;
                }
                bottomSheetBehavior.setState(3);
                return;
            case 1:
                BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) obj2;
                lf lfVar = (lf) obj;
                int i3 = BackupRestoreActivity.f18095;
                if (backupRestoreActivity.isFinishing()) {
                    return;
                }
                if (z) {
                    new ei1(backupRestoreActivity).title(R.string.pm_export_warning_title).content(R.string.browser_passwords_raw_backup_warning).positiveText(R.string.action_yes).negativeText(R.string.action_cancel).onPositive(new bi1(lfVar, 4)).show();
                    return;
                } else {
                    lfVar.mo5474(false);
                    return;
                }
            case 2:
                ((BrowserPresenter) obj2).lambda$deleteTab$1((ClosedTabInfo) obj, z);
                return;
            case 3:
                Fragment fragment = ((androidx.fragment.app.z) obj2).f1204;
                Fragment fragment2 = ((androidx.fragment.app.z) obj).f1204;
                tp0 tp0Var = mp0.f9741;
                fragment.getClass();
                fragment2.getClass();
                if (z) {
                    fragment2.getEnterTransitionCallback();
                    return;
                } else {
                    fragment.getEnterTransitionCallback();
                    return;
                }
            case 4:
                DownloadService downloadService = (DownloadService) obj2;
                Throwable th = (Throwable) obj;
                kr2 kr2Var = DownloadService.f17625;
                if (f30.m5290(downloadService, true)) {
                    d43.m4535(downloadService.getApplicationContext(), 200L);
                }
                if (z && d43.m4567(downloadService.getApplicationContext()).f11378) {
                    return;
                }
                d43.m4243(downloadService.getApplicationContext(), th);
                return;
            case 5:
                Context context = (Context) obj2;
                Runnable runnable = (Runnable) obj;
                kr2 kr2Var2 = DownloadService.f17625;
                try {
                    context.sendBroadcast(new Intent("com.turbr00t.idm:action_exit_service_tile").setPackage(context.getPackageName()));
                    if (z) {
                        context.sendBroadcast(new Intent("com.turbr00t.idm:action_service_stopped").setPackage(context.getPackageName()).putExtra("close_app", true));
                    }
                    if (runnable == null) {
                        return;
                    }
                } catch (RuntimeException unused) {
                    if (runnable == null) {
                        return;
                    }
                } catch (Throwable th2) {
                    if (runnable != null) {
                        runnable.run();
                    }
                    throw th2;
                }
                runnable.run();
                return;
            case 6:
                ((JSInterface) obj2).lambda$openStartPageNews$29((String) obj, z);
                return;
            case 7:
                UserScriptListActivity userScriptListActivity = (UserScriptListActivity) obj2;
                List list = (List) obj;
                int i4 = UserScriptListActivity.f18279;
                try {
                    if (k13.m6389(userScriptListActivity.getApplicationContext()).m6454(list, z)) {
                        return;
                    } else {
                        throw new Exception(userScriptListActivity.getString(R.string.userscripts_save_failed));
                    }
                } catch (Exception e) {
                    d43.m4243(userScriptListActivity, e);
                    return;
                }
            default:
                w13 w13Var = (w13) obj2;
                CheckBox checkBox = (CheckBox) obj;
                boolean z2 = !z;
                if (w13Var.f15524 != z2) {
                    w13Var.f15524 = z2;
                    w13Var.notifyItemRangeChanged(0, w13Var.getItemCount());
                }
                checkBox.setEnabled(z2);
                return;
        }
    }
}
