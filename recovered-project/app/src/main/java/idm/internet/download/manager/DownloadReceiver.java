package idm.internet.download.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.preference.PreferenceManager;
import i.rz0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DownloadReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            try {
                if ("android.intent.action.BOOT_COMPLETED".equals(intent.getAction())) {
                    if (PreferenceManager.getDefaultSharedPreferences(context).getBoolean("idm_pref_smart_download", false)) {
                        rz0.m9082(context, new Intent(context, (Class<?>) DownloadService.class));
                    }
                    rz0.m9056(context);
                    Process.killProcess(Process.myPid());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
