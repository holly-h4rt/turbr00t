package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import i.b23;
import i.ed1;
import i.uv2;
import i.x8;
import java.io.File;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        int i2;
        int i3;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                b23.m3647(context, new x8(1), new ed1(this, 10), true);
                return;
            }
            if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    return;
                }
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    ed1 ed1Var = new ed1(this, 10);
                    try {
                        b23.O(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        ed1Var.mo3848(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        ed1Var.mo3848(7, e);
                        return;
                    }
                }
                if (!"DELETE_SKIP_FILE".equals(string)) {
                    return;
                }
                new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                i3 = 11;
            } else {
                if (!"androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                    if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                        return;
                    }
                    String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
                    ed1 ed1Var2 = new ed1(this, 10);
                    if ("DROP_SHADER_CACHE".equals(string2)) {
                        i2 = uv2.m9556(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir()) ? 14 : 15;
                    } else {
                        i2 = 16;
                    }
                    ed1Var2.mo3848(i2, null);
                    return;
                }
                Process.sendSignal(Process.myPid(), 10);
                i3 = 12;
            }
            setResultCode(i3);
        }
    }
}
