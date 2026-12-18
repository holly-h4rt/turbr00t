package i;

import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.utils.VpnHelper;
import acr.browser.lightning.view.LightningWebClient;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.os.Process;
import android.webkit.CookieManager;
import butterknife.internal.DebouncingOnClickListener;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import idm.internet.download.manager.CheckAppVersion;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.backup.AppActionBackupService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class e5 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4849;

    public /* synthetic */ e5(int i2) {
        this.f4849 = i2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m5077() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4849) {
            case 0:
                AlarmManagerSchedulerBroadcastReceiver.m2778();
                return;
            case 1:
                return;
            case 2:
                BookmarkManager.m1346();
                return;
            case 3:
                Pattern pattern = CheckAppVersion.f17577;
                return;
            case 4:
                DebouncingOnClickListener.enabled = true;
                return;
            case 5:
                try {
                    synchronized (DownloadService.f17628) {
                        ConcurrentHashMap concurrentHashMap = DownloadService.f17630;
                        if (concurrentHashMap.isEmpty()) {
                            DownloadService.f17636.set(false);
                        } else {
                            ArrayList<? extends Parcelable> arrayList = new ArrayList<>((Collection<? extends Object>) concurrentHashMap.values());
                            concurrentHashMap.clear();
                            DownloadService.f17636.set(false);
                            Intent intent = new Intent("com.turbr00t.idm:action_userscript_download_event");
                            intent.setPackage(d43.f4112.getPackageName());
                            intent.putParcelableArrayListExtra("events", arrayList);
                            d43.f4112.sendBroadcast(intent);
                        }
                    }
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            case 6:
                int i2 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                return;
            case 7:
                try {
                    CustomDNSInfo m7870 = d43.m4567(d43.f4112).m7870();
                    if (m7870 != null && m7870.isDisconnectOnExit()) {
                        VpnHelper.getInstance().stopVpn(d43.f4112, null, false);
                    }
                } catch (Throwable unused) {
                }
                boolean m10909 = AppActionBackupService.m10909(d43.f4112, 2);
                Context context = d43.f4112;
                if (context != null && rz0.f13208 <= 0) {
                    if (m10909) {
                        return;
                    }
                    if (rz0.m9015(context, false, context.getPackageName() + ":CheckAppVersion", context.getPackageName() + ":ActionBackup")) {
                        return;
                    }
                }
                Process.killProcess(Process.myPid());
                return;
            case 8:
                rz0.f13203.set(false);
                CookieManager.getInstance().flush();
                return;
            case 9:
                if (rz0.f13208 == 0 && rz0.f13201.get()) {
                    rz0.m9061(false);
                    rz0.m9011();
                    return;
                }
                return;
            case 10:
                try {
                    rz0.m9031(null, null, false);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 11:
                rz0.m8961();
                return;
            case 12:
                LightningWebClient.m2013();
                return;
            case 13:
                LightningWebClient.m2042();
                return;
            case 14:
                LightningWebClient.m2008();
                return;
            default:
                PreviewBottomSheet.lambda$openExternalAppSnackBar$26();
                return;
        }
    }
}
