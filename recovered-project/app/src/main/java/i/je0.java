package i;

import acr.browser.lightning.activity.BrowserLauncherInternal;
import acr.browser.lightning.activity.IncognitoBrowserNewTabLauncherInternal;
import acr.browser.lightning.activity.NormalBrowserNewTabLauncherInternal;
import acr.browser.lightning.app.BrowserApp;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import com.aspsine.multithreaddownload.core.TileInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.AppSettingInfo;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.IDMTileServiceQuaternary;
import idm.internet.download.manager.IDMTileServiceSecondary;
import idm.internet.download.manager.IDMTileServiceTertiary;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class je0 extends TileService {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public TileInfo f7727;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public a01 f7728;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final j8 f7729 = new j8(this, 5);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ie0 f7730;

    /* JADX WARN: Code restructure failed: missing block: B:36:0x012f, code lost:
    
        if (r6.mo3308() != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x015f, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x015d, code lost:
    
        if (r6.mo3308() != false) goto L38;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001e. Please report as an issue. */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m6245(je0 je0Var, int i2) {
        String m4429;
        try {
            Tile qsTile = je0Var.getQsTile();
            int i3 = 0;
            qsTile.setSubtitle(d43.m4429(je0Var.f7727.getSubtitle(), je0Var.mo6248()));
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            switch (i2) {
                case 1:
                    qsTile.setLabel(d43.m4429(je0Var.f7727.getLabel(), je0Var.getString(R.string.start_all)));
                    qsTile.setIcon(je0Var.f7727.createIcon(je0Var));
                    a01 a01Var = je0Var.f7728;
                    if (a01Var != null) {
                        break;
                    }
                    qsTile.setState(1 << i3);
                    qsTile.updateTile();
                    return;
                case 2:
                    qsTile.setLabel(d43.m4429(je0Var.f7727.getLabel(), je0Var.getString(R.string.start_scheduled)));
                    qsTile.setIcon(je0Var.f7727.createIcon(je0Var));
                    a01 a01Var2 = je0Var.f7728;
                    if (a01Var2 != null) {
                        break;
                    }
                    qsTile.setState(1 << i3);
                    qsTile.updateTile();
                    return;
                case 3:
                    boolean m7605 = d43.m4566(je0Var).m7605("idm_pref_smart_download", false);
                    if (m7605 && !rz0.m9012(je0Var)) {
                        rz0.m9082(je0Var, new Intent(je0Var, (Class<?>) DownloadService.class));
                    }
                    qsTile.setLabel(d43.m4429(je0Var.f7727.getLabel(), je0Var.getString(R.string.smart_download)));
                    qsTile.setIcon(je0Var.f7727.createIcon(je0Var));
                    qsTile.setState(1 << (m7605 ? 1 : 0));
                    qsTile.updateTile();
                    return;
                case 4:
                case 5:
                default:
                    m4429 = d43.m4429(je0Var.f7727.getLabel(), je0Var.getString(i2 == 4 ? R.string.download_from_clipboard : R.string.my_app_name));
                    qsTile.setLabel(m4429);
                    qsTile.setIcon(je0Var.f7727.createIcon(je0Var));
                    qsTile.setState(1);
                    qsTile.updateTile();
                    return;
                case 6:
                case 7:
                case 13:
                    m4429 = d43.m4429(je0Var.f7727.getLabel(), je0Var.getString(R.string.browser));
                    qsTile.setLabel(m4429);
                    qsTile.setIcon(je0Var.f7727.createIcon(je0Var));
                    qsTile.setState(1);
                    qsTile.updateTile();
                    return;
                case 8:
                case 9:
                case 14:
                    m4429 = d43.m4429(je0Var.f7727.getLabel(), je0Var.getString(R.string.incognito));
                    qsTile.setLabel(m4429);
                    qsTile.setIcon(je0Var.f7727.createIcon(je0Var));
                    qsTile.setState(1);
                    qsTile.updateTile();
                    return;
                case 10:
                case 11:
                case 12:
                    m4429 = d43.m4429(je0Var.f7727.getLabel(), je0Var.getString(i2 == 11 ? R.string.exit_app : i2 == 12 ? R.string.exit_service : R.string.exit_app_and_service));
                    qsTile.setLabel(m4429);
                    qsTile.setIcon(je0Var.f7727.createIcon(je0Var));
                    qsTile.setState(1);
                    qsTile.updateTile();
                    return;
                case 15:
                    m4429 = d43.m4429(je0Var.f7727.getLabel(), je0Var.getString(R.string.read_webpage_aloud));
                    qsTile.setLabel(m4429);
                    qsTile.setIcon(je0Var.f7727.createIcon(je0Var));
                    qsTile.setState(1);
                    qsTile.updateTile();
                    return;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        Context applicationContext;
        boolean z;
        Intent intent;
        String str;
        Intent putExtra;
        Intent putExtra2;
        Intent intent2;
        Intent putExtra3;
        Intent putExtra4;
        try {
            switch (mo6249()) {
                case 1:
                    applicationContext = getApplicationContext();
                    Tile qsTile = getQsTile();
                    z = qsTile == null || qsTile.getState() != 2;
                    kr2 kr2Var = DownloadService.f17625;
                    intent = new Intent(applicationContext, (Class<?>) DownloadService.class);
                    str = "com.turbr00t.idm:action_toggle_all";
                    putExtra = intent.setAction(str).putExtra("com.turbr00t.idm:extra_toggle_start", z);
                    rz0.m9082(applicationContext, putExtra);
                    break;
                case 2:
                    applicationContext = getApplicationContext();
                    Tile qsTile2 = getQsTile();
                    z = qsTile2 == null || qsTile2.getState() != 2;
                    kr2 kr2Var2 = DownloadService.f17625;
                    intent = new Intent(applicationContext, (Class<?>) DownloadService.class);
                    str = "com.turbr00t.idm:action_toggle_scheduled";
                    putExtra = intent.setAction(str).putExtra("com.turbr00t.idm:extra_toggle_start", z);
                    rz0.m9082(applicationContext, putExtra);
                    break;
                case 3:
                    boolean z2 = !d43.m4566(this).m7605("idm_pref_smart_download", false);
                    d43.m4566(this).m7591("idm_pref_smart_download", z2);
                    applicationContext = getApplicationContext();
                    kr2 kr2Var3 = DownloadService.f17625;
                    putExtra = new Intent(applicationContext, (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_toggle_smart_download").putExtra("extra_data", z2);
                    rz0.m9082(applicationContext, putExtra);
                    break;
                case 4:
                    putExtra2 = rz0.m8974(getApplicationContext()).addFlags(268435456).putExtra("extra_url_list_from_clipboard", true);
                    rz0.m9068(this, putExtra2);
                    break;
                case 5:
                    intent2 = new Intent(this, (Class<?>) MainActivity.class);
                    putExtra2 = intent2.addFlags(268435456);
                    rz0.m9068(this, putExtra2);
                    break;
                case 6:
                    putExtra3 = new Intent(this, (Class<?>) BrowserLauncherInternal.class).putExtra("extra_data", "MainActivity");
                    putExtra2 = putExtra3.addFlags(268435456).putExtra("extra_called_from_within_app", true);
                    rz0.m9068(this, putExtra2);
                    break;
                case 7:
                    putExtra4 = new Intent(this, (Class<?>) BrowserLauncherInternal.class).putExtra("extra_data", "MainActivity");
                    putExtra3 = putExtra4.putExtra("extra_url_list_from_clipboard", true);
                    putExtra2 = putExtra3.addFlags(268435456).putExtra("extra_called_from_within_app", true);
                    rz0.m9068(this, putExtra2);
                    break;
                case 8:
                    putExtra3 = new Intent(this, (Class<?>) BrowserLauncherInternal.class).putExtra("extra_data", "IncognitoActivity");
                    putExtra2 = putExtra3.addFlags(268435456).putExtra("extra_called_from_within_app", true);
                    rz0.m9068(this, putExtra2);
                    break;
                case 9:
                    putExtra4 = new Intent(this, (Class<?>) BrowserLauncherInternal.class).putExtra("extra_data", "IncognitoActivity");
                    putExtra3 = putExtra4.putExtra("extra_url_list_from_clipboard", true);
                    putExtra2 = putExtra3.addFlags(268435456).putExtra("extra_called_from_within_app", true);
                    rz0.m9068(this, putExtra2);
                    break;
                case 10:
                    DownloadService.m10574(this, true, null);
                    break;
                case 11:
                    sendBroadcast(new Intent("com.turbr00t.idm:action_service_stopped").setPackage(getPackageName()).putExtra("close_app", true));
                    break;
                case 12:
                    DownloadService.m10574(this, false, null);
                    break;
                case 13:
                    putExtra3 = new Intent(this, (Class<?>) NormalBrowserNewTabLauncherInternal.class);
                    putExtra2 = putExtra3.addFlags(268435456).putExtra("extra_called_from_within_app", true);
                    rz0.m9068(this, putExtra2);
                    break;
                case 14:
                    putExtra3 = new Intent(this, (Class<?>) IncognitoBrowserNewTabLauncherInternal.class);
                    putExtra2 = putExtra3.addFlags(268435456).putExtra("extra_called_from_within_app", true);
                    rz0.m9068(this, putExtra2);
                    break;
                case 15:
                    putExtra2 = rz0.m8974(getApplicationContext()).addFlags(268435456).putExtra("extra_read_aloud_url_from_clipboard", true);
                    rz0.m9068(this, putExtra2);
                    break;
                default:
                    Bundle bundle = new Bundle();
                    AppSettingInfo appSettingInfo = new AppSettingInfo();
                    if (this instanceof IDMTileServiceQuaternary) {
                        appSettingInfo.f17542 = 6;
                    } else if (this instanceof IDMTileServiceTertiary) {
                        appSettingInfo.f17542 = 5;
                    } else if (this instanceof IDMTileServiceSecondary) {
                        appSettingInfo.f17542 = 4;
                    } else {
                        appSettingInfo.f17542 = 3;
                    }
                    bundle.putParcelable("ext_app_setting", appSettingInfo);
                    intent2 = new Intent(this, (Class<?>) IDMSettingsActivity.class).putExtra(":android:show_fragment", IDMSettingsActivity.f17843).putExtra(":android:show_fragment_args", bundle);
                    putExtra2 = intent2.addFlags(268435456);
                    rz0.m9068(this, putExtra2);
                    break;
            }
            m6247(false);
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        BrowserApp.initApp(getApplication(), getApplicationContext());
        try {
            d43.m4734(this, this.f7729, new IntentFilter("com.turbr00t.idm:action_tile_update"));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (mo6249() == 16) {
                rz0.m9083(this, getClass(), false);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // android.service.quicksettings.TileService, android.app.Service
    public final void onDestroy() {
        try {
            ie0 ie0Var = this.f7730;
            if (ie0Var != null) {
                unbindService(ie0Var);
                this.f7730 = null;
            }
        } catch (Throwable unused) {
        }
        try {
            unregisterReceiver(this.f7729);
        } catch (Throwable unused2) {
        }
        super.onDestroy();
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        m6247(false);
    }

    @Override // android.service.quicksettings.TileService
    public final void onTileAdded() {
        m6247(false);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public abstract int mo6246();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m6247(boolean z) {
        try {
            int mo6249 = mo6249();
            if (rz0.m9012(this)) {
                try {
                    int i2 = 0;
                    if (this.f7730 == null) {
                        this.f7730 = new ie0(this, i2);
                    }
                    Intent intent = new Intent();
                    intent.setClassName(getPackageName(), DownloadService.class.getName());
                    bindService(intent, this.f7730, 0);
                } catch (Throwable unused) {
                }
            }
            h3 h3Var = new h3(mo6249, 2, this);
            if (this.f7727 == null || z) {
                p7.m8078().m8122(new j3(this, mo6249, h3Var, 7));
            } else {
                h3Var.run();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public abstract String mo6248();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public abstract int mo6249();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public abstract String mo6250();
}
