package i;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Process;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nd1 extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10207;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f10208;

    public /* synthetic */ nd1(MainActivity mainActivity, int i2) {
        this.f10207 = i2;
        this.f10208 = mainActivity;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        int i2 = this.f10207;
        MainActivity mainActivity = this.f10208;
        if (i2 == 0) {
            mainActivity.setActivityResultListener(null);
            return;
        }
        if (i2 == 1) {
            mainActivity.f17910 = null;
            mainActivity.f17913 = null;
        } else {
            if (i2 != 2) {
                int i3 = MainActivity.f17890;
                mainActivity.m10778(true, false);
                return;
            }
            try {
                mainActivity.finishAffinity();
            } catch (Throwable unused) {
            }
            try {
                if (rz0.m9012(mainActivity.getApplicationContext())) {
                    Intent intent = new Intent(mainActivity.getApplicationContext(), (Class<?>) DownloadService.class);
                    intent.setAction("com.turbr00t.idm:action_main_app_stopped");
                    rz0.m9082(mainActivity.getApplicationContext(), intent);
                }
            } catch (Throwable unused2) {
            }
            Process.killProcess(Process.myPid());
        }
    }
}
